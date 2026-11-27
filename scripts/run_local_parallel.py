"""Run the local ERP API/UI pilot on disposable Docker stacks."""

import argparse
from collections import Counter, defaultdict
from copy import deepcopy
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import re
import secrets
import shutil
import signal
import statistics
import subprocess
import sys
import tempfile
import threading
import time
from urllib.parse import urlencode
import uuid
import xml.etree.ElementTree as etree


BACKEND = "http://localhost:8080"
FRONTEND = "http://localhost:5173"
KEYCLOAK = "http://keycloak:8090"
STATES = ("total", "completed", "passed", "failed", "skipped")
FRAMEWORK_FINGERPRINT_LABEL = "com.erp.test.framework.source-sha256"
PROGRESS_INTERVAL_SECONDS = 4
CONTAINER_STATS_INTERVAL_SECONDS = 90
CONTAINER_STATS_MIN_AVAILABLE_BYTES = 2 * 1024**3
MEMINFO = Path("/proc/meminfo")
REGRESSION_JAVA_OPTIONS = "-Xms128m -Xmx768m -XX:ActiveProcessorCount=2"
REGRESSION_MAVEN_OPTIONS = "-Dfile.encoding=UTF-8 -Xms64m -Xmx256m"
WORKER_SERVICES = ("postgres", "keycloak", "tests", "backend", "frontend")
WORKER_VOLUME_MOUNTS = {
    "postgres": ("pg", "/var/lib/postgresql/data"),
    "keycloak": ("kc", "/opt/keycloak/data"),
    "backend": ("files", "/app/files"),
}
WORKER_STATE_FILE = "retained-workers.json"
WORKER_CONFIG = "/workspace/erp-auto-test/.env.local-parallel"
API_DICTIONARY_WORKERS = (
    ("api-only", ("local-parallel-api-measurement",)),
    ("api-only", ("local-parallel-api-employee",)),
)
MIXED_WORKERS = (
    ("mixed", ("local-parallel-browser-auth",)),
    ("mixed", ("local-parallel-browser-product-weight",)),
)
WORKER_ASSIGNMENTS = {
    1: (("mixed", ("local-parallel-api", "local-parallel-ui")),),
    2: (("mixed", ("local-parallel-api",)), ("mixed", ("local-parallel-ui",))),
    3: (("api-only", ("local-parallel-api-only",)), *MIXED_WORKERS),
    4: (*API_DICTIONARY_WORKERS, *MIXED_WORKERS),
    5: (*API_DICTIONARY_WORKERS, *MIXED_WORKERS, ("mixed", ("local-parallel-browser-resource-sort",))),
}
REPOSITORY = Path(__file__).resolve().parents[1]
REGRESSION_SUITE = Path("src/test/resources/suites/regression.xml")


def historical_class_durations(root):
    reports = sorted(root.glob("target/regression-dev-*/surefire-reports/testng-results.xml"), reverse=True)[:3]
    samples = defaultdict(list)
    for report in reports:
        durations = Counter()
        try:
            for test_class in etree.parse(report).getroot().iter("class"):
                durations[test_class.attrib["name"]] += sum(
                    int(method.get("duration-ms", "0")) for method in test_class.findall("test-method")
                )
        except (KeyError, OSError, ValueError, etree.ParseError):
            continue
        for name, duration in durations.items():
            if duration > 0:
                samples[name].append(duration)
    return {name: round(statistics.median(durations)) for name, durations in samples.items()}


def plan_regression(root, worker_count):
    source = (root / REGRESSION_SUITE).read_bytes()
    master = etree.fromstring(source)
    if master.tag != "suite" or master.find("suite-files") is not None or master.find("packages") is not None:
        raise ValueError("Parallel regression requires a single suite with explicit test blocks")
    durations = historical_class_durations(root)
    fallback = round(statistics.median(durations.values())) if durations else 30000
    blocks = master.findall("test")
    if len(blocks) < worker_count:
        raise ValueError("Regression has fewer test blocks than configured workers")
    classes = [tuple(node.attrib["name"] for node in block.findall("./classes/class")) for block in blocks]
    estimated = [sum(durations.get(name, fallback) for name in names) or fallback for names in classes]
    # Keep complete TestNG blocks browser-capable. API tests can provision users
    # through RuntimeIdentityFixture, whose password setup requires Playwright.
    assigned = [[] for _ in range(worker_count)]
    loads = [0] * worker_count
    for index in sorted(range(len(blocks)), key=lambda i: (-estimated[i], i)):
        chosen = min(range(worker_count), key=lambda i: (loads[i], i))
        assigned[chosen].append(index)
        loads[chosen] += estimated[index]
    if any(not indexes for indexes in assigned) or sorted(i for indexes in assigned for i in indexes) != list(range(len(blocks))):
        raise ValueError("Incomplete or duplicate TestNG block assignment")

    workers = []
    for indexes, load in zip(assigned, loads, strict=True):
        indexes.sort()
        selected = {blocks[index] for index in indexes}
        shard = etree.Element(master.tag, master.attrib)
        shard.extend(deepcopy(node) for node in master if node.tag != "test" or node in selected)
        etree.indent(shard, space="    ")
        workers.append({
            "profile": "mixed", "suites": ("regression",), "estimatedDurationMs": load,
            "testBlocks": [blocks[index].attrib["name"] for index in indexes],
            "classDeclarations": sum(len(classes[index]) for index in indexes),
            "suiteXml": '<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">\n'
                        + etree.tostring(shard, encoding="unicode") + "\n",
        })
    return workers, {
        "suite": str(REGRESSION_SUITE.as_posix()), "suiteSha256": hashlib.sha256(source).hexdigest(),
        "testBlocks": len(blocks), "classDeclarations": sum(map(len, classes)),
        "historicallyTimedClasses": len(set(name for group in classes for name in group) & durations.keys()),
    }


def framework_fingerprint():
    root = REPOSITORY
    digest = hashlib.sha256()
    inputs = [root / name for name in (".dockerignore", "Dockerfile", "pom.xml")]
    inputs.extend(path for path in (root / "src").rglob("*") if path.is_file())
    for path in sorted(inputs, key=lambda entry: entry.relative_to(root).as_posix()):
        digest.update(path.relative_to(root).as_posix().encode("utf-8") + b"\0")
        with path.open("rb") as stream:
            digest.update(hashlib.file_digest(stream, "sha256").digest())
    return digest.hexdigest()


def now():
    return dt.datetime.now(dt.timezone.utc).isoformat()


def canonical_uuid(value):
    try:
        return str(uuid.UUID(value)) == value
    except (AttributeError, TypeError, ValueError):
        return False


def read_json(path):
    return json.loads(path.read_text(encoding="utf-8"))


def write_json(path, value):
    temp = path.with_suffix(".tmp")
    temp.write_text(json.dumps(value, ensure_ascii=False, indent=2), encoding="utf-8")
    temp.replace(path)


def docker(*args, env=None, input_text=None, timeout=60):
    result = subprocess.run(
        ["docker", *args], capture_output=True, encoding="utf-8", errors="replace",
        input=input_text, timeout=timeout, env={**os.environ, **(env or {})},
    )
    if result.returncode:
        detail = result.stderr.strip().splitlines()[-1:] if not env and input_text is None else []
        if input_text is not None:
            http_error = re.search(r"curl: \(22\) The requested URL returned error: (\d{3})", result.stderr)
            if http_error:
                detail = [f"HTTP {http_error.group(1)}"]
        raise RuntimeError(f"Docker {args[0]} failed ({result.returncode})"
                           + (f": {detail[0]}" if detail else ""))
    return result.stdout.strip()


class Cancelled(Exception):
    pass


class Run:
    def __init__(self, args):
        self.args = args
        self.suite_name = getattr(args, "suite", "pilot")
        self.keep_workers_on_cancel = getattr(args, "keep_workers_on_cancel", False)
        self.reuse_workers_from = getattr(args, "reuse_workers_from", None)
        self.retention_locks = []
        self.retained_count = 0
        self.output = args.output.resolve()
        self.output.mkdir(parents=True, exist_ok=True)
        self.manifest = read_json(args.manifest)
        self.started = time.monotonic()
        self.phase = "PREFLIGHT"
        self.terminating = False
        self.children = []
        self.samples = []
        self.last_container_metrics = {}
        self.next_container_stats_at = 0.0
        self.snapshot_lock = threading.Lock()
        self.stop_metrics = threading.Event()
        self.workers = []
        self.error = None
        self.exit_code = None
        self.history, self.run_duration = self.load_history()
        if self.suite_name == "regression":
            assignments, regression_plan = plan_regression(REPOSITORY, args.workers)
        else:
            assignments = [{"profile": profile, "suites": suites}
                           for profile, suites in WORKER_ASSIGNMENTS[args.workers]]
            regression_plan = None
        self.regression_plan = regression_plan
        for index, assignment in enumerate(assignments, 1):
            name = f"worker-{index}"
            base = f"erp-pilot-{args.run_id}-{index}"
            folder = self.output / name
            folder.mkdir(exist_ok=False)
            suite_xml = assignment.pop("suiteXml", None)
            if suite_xml is not None:
                suite_file = folder / "regression.xml"
                suite_file.write_text(suite_xml, encoding="utf-8")
                assignment["suiteFile"] = suite_file.relative_to(self.output).as_posix()
            self.workers.append({
                **assignment, "name": name, "state": "QUEUED", "folder": folder,
                "base": base, "containers": {}, "volumes": [], "progress": {},
            })
        if regression_plan is not None:
            write_json(self.output / "regression-plan.json", {
                **regression_plan,
                "workers": [{"name": worker["name"], **assignment}
                            for worker, assignment in zip(self.workers, assignments, strict=True)],
            })

    def load_history(self):
        history = {}
        durations = []
        candidates = sorted(self.output.parent.glob("*/summary.json"),
                            key=lambda path: path.stat().st_mtime, reverse=True)
        for candidate in candidates[:20]:
            try:
                summary = read_json(candidate)
                if (summary["exitCode"] != 0 or summary["requestedWorkers"] != self.args.workers
                        or summary.get("suite", "pilot") != self.suite_name
                        or summary["aut"] != self.manifest["aut"]
                        or summary.get("framework") != self.manifest.get("framework")):
                    continue
                durations.append(summary["elapsedSeconds"])
                for worker in summary["workers"]:
                    key = tuple(worker.get("testBlocks", worker["suites"]))
                    if len(history.setdefault(key, [])) < 5:
                        history[key].append(worker["testSeconds"])
            except (OSError, ValueError, KeyError, TypeError):
                continue
        return ({key: statistics.median(values) for key, values in history.items() if values},
                statistics.median(durations[:5]) if durations else None)

    def check_cancel(self):
        if self.terminating or (self.output / "cancel.requested").exists():
            raise Cancelled("Run cancelled")
        if time.monotonic() - self.started > self.args.timeout:
            raise RuntimeError("Local run timed out")

    def snapshot(self, final=False):
        with self.snapshot_lock:
            self.write_snapshot(final)

    def write_snapshot(self, final):
        workers = []
        eta = []
        for worker in self.workers:
            progress = worker["progress"]
            elapsed = time.monotonic() - worker["testStart"] if worker.get("testStart") else None
            if worker["state"] == "TESTS":
                expected = self.history.get(tuple(worker.get("testBlocks", worker["suites"])))
                if expected is None and worker.get("estimatedDurationMs"):
                    expected = worker["estimatedDurationMs"] / 1000
                eta.append(int(expected - elapsed) if expected is not None and expected > elapsed else None)
            workers.append({
                "name": worker["name"], "state": worker["state"],
                "profile": worker["profile"], "suites": worker["suites"],
                **progress, "exitCode": worker.get("exitCode"), "error": worker.get("error"),
                "autVerified": worker.get("autVerified", False),
                "reusedFromRunId": worker.get("reusedFromRunId"),
                "testSeconds": worker.get("testSeconds", round(elapsed, 1) if elapsed is not None else None),
            })
            if "testBlocks" in worker:
                workers[-1].update({key: worker[key] for key in
                                    ("testBlocks", "classDeclarations", "estimatedDurationMs", "suiteFile")})
        executed = [w for w in workers if self.suite_name == "regression"
                    or w["state"] != "INFRA_ERROR" or w.get("passed") or w.get("failed")]
        counts = {key: sum(w.get(key, 0) for w in executed) for key in STATES if key != "total"}
        counts["total"] = sum(w.get("total", 0) for w in workers)
        if self.suite_name == "regression":
            counts.update({key: sum(w.get(key, 0) for w in workers)
                           for key in ("ignored", "configurationFailures")})
        run_elapsed = round(time.monotonic() - self.started)
        eta_seconds = max(eta) if eta and None not in eta else None
        if self.phase in ("PREFLIGHT", "COLLECT") and self.run_duration and self.run_duration > run_elapsed:
            eta_seconds = round(self.run_duration - run_elapsed)
        metrics = self.samples[-120:]
        if metrics and not metrics[-1]["containers"]:
            metrics[-1] = {**metrics[-1], **self.last_container_metrics}
        snapshot = {
            "runId": self.args.run_id, "suite": self.suite_name, "phase": self.phase, "updatedAt": now(),
            "elapsedSeconds": run_elapsed,
            "keepWorkersOnCancel": self.keep_workers_on_cancel,
            "reuseWorkersFrom": self.reuse_workers_from, "retainedWorkers": self.retained_count,
            "requestedWorkers": len(workers),
            "activeWorkers": sum(w["state"] == "TESTS" for w in workers),
            "etaSeconds": eta_seconds,
            "aut": self.manifest["aut"], "framework": self.manifest.get("framework"),
            "workers": workers, "metrics": metrics,
            "error": self.error, "exitCode": self.exit_code, **counts,
        }
        write_json(self.output / ("summary.json" if final else "progress.json"), snapshot)

    def validate_inputs(self):
        if self.regression_plan is not None:
            suite_sha256 = hashlib.sha256((REPOSITORY / REGRESSION_SUITE).read_bytes()).hexdigest()
            if suite_sha256 != self.regression_plan["suiteSha256"]:
                raise ValueError("The master regression suite changed after sharding")
        framework = self.manifest.get("framework") or {}
        if framework.get("sourceSha256") != framework_fingerprint():
            raise ValueError("Stale framework image. Run scripts/prepare-local-parallel-framework.ps1.")
        test_image = self.manifest["images"]["tests"]
        if framework.get("imageId") != test_image:
            raise ValueError("Framework image ID differs from the run manifest")
        labels = json.loads(docker("image", "inspect", "--format", "{{json .Config.Labels}}", test_image))
        if (labels.get(FRAMEWORK_FINGERPRINT_LABEL) != framework["sourceSha256"]
                or labels.get("org.opencontainers.image.revision") != framework.get("gitRevision")):
            raise ValueError("Framework image labels differ from the run manifest")
        for key in ("backend", "frontend"):
            product = self.manifest["aut"][key]
            if not re.fullmatch(r"[0-9a-f]{40}", product["commit"]):
                raise ValueError(f"Missing full Git SHA for {key}")
        images = {key: self.manifest["aut"][key]["imageId"] for key in ("backend", "frontend")}
        images.update(self.manifest["images"])
        for name, image in images.items():
            if (not re.fullmatch(r"sha256:[0-9a-f]{64}", image)
                    or docker("image", "inspect", "--format", "{{.Id}}", image) != image):
                raise ValueError(f"AUT_VERSION_MISMATCH: invalid image lock for {name}")
        with self.args.dump.open("rb") as stream:
            if hashlib.file_digest(stream, "sha256").hexdigest() != self.manifest["seedSha256"]:
                raise ValueError("PostgreSQL dump checksum differs from the build manifest")
        self.images = images

    def reuse_candidates(self):
        if not self.reuse_workers_from:
            return {}
        source = self.output.parent / self.reuse_workers_from
        registry = read_json(source / WORKER_STATE_FILE)
        if (registry.get("schemaVersion"), registry.get("runId"), registry.get("suite")) != (
                1, self.reuse_workers_from, "regression"):
            raise ValueError("Invalid retained regression worker registry")
        candidates = {}
        seen = set()
        planned_workers = {worker["name"] for worker in self.workers}
        for entry in registry["workers"]:
            name = entry["name"]
            owner = entry["resourceRunId"]
            if (name in seen or not re.fullmatch(r"worker-[1-5]", name) or not canonical_uuid(owner)
                    or type(entry["ready"]) is not bool or type(entry["stopped"]) is not bool):
                raise ValueError("Invalid retained worker identity")
            seen.add(name)
            if name in planned_workers and entry["ready"]:
                if not entry["stopped"]:
                    raise ValueError(f"Retained stack {name} was not fully stopped")
                candidates[name] = entry
        manifests = {}
        owners = {entry["resourceRunId"] for entry in candidates.values()} | {self.reuse_workers_from}
        for owner in sorted(owners):
            root = self.output.parent / owner
            manifest = read_json(root / "manifest.json")
            if (any(manifest[key] != self.manifest[key] for key in ("aut", "seedSha256", "schemaVersion"))
                    or any(manifest["images"][key] != self.images[key] for key in ("postgres", "keycloak"))):
                raise ValueError(f"Retained run {owner} requires the original AUT images and database seed")
            manifests[owner] = manifest
            lock = root / ".worker-reuse.lock"
            try:
                lock.mkdir()
            except FileExistsError as failure:
                raise RuntimeError(f"Retained run {owner} is already assigned to another local run") from failure
            self.retention_locks.append(lock)
        for entry in candidates.values():
            self.validate_retained_stack(entry, manifests[entry["resourceRunId"]])
        return candidates

    def validate_retained_stack(self, entry, manifest):
        owner, name = entry["resourceRunId"], entry["name"]
        base = f"erp-pilot-{owner}-{name.removeprefix('worker-')}"
        containers = {service: f"{base}-{service}" for service in WORKER_SERVICES}
        volumes = {f"{base}-{kind}" for kind, _ in WORKER_VOLUME_MOUNTS.values()}
        if entry["network"] != base or entry["containers"] != containers or set(entry["volumes"]) != volumes:
            raise ValueError(f"Retained stack {name} contains unexpected resource names")
        network = json.loads(docker(
            "network", "inspect", "--format",
            '{"id":{{json .Id}},"internal":{{json .Internal}},"owner":{{json (index .Labels "erp.local.run")}}}',
            base,
        ))
        if network["owner"] != owner or not network["internal"]:
            raise ValueError(f"Retained stack {name} does not own an isolated network")
        for volume in volumes:
            label = docker("volume", "inspect", "--format", '{{index .Labels "erp.local.run"}}', volume)
            if label != owner:
                raise ValueError(f"Retained stack {name} does not own volume {volume}")
        anchor = containers["tests"]
        anchor_id = docker("container", "inspect", "--format", "{{.Id}}", anchor)
        for service, container in containers.items():
            data = json.loads(docker(
                "container", "inspect", "--format",
                '{"image":{{json .Image}},"state":{{json .State.Status}},'
                '"owner":{{json (index .Config.Labels "erp.local.run")}},'
                '"network":{{json .HostConfig.NetworkMode}},"mounts":{{json .Mounts}}}',
                container,
            ))
            if service in ("backend", "frontend"):
                allowed_networks = {f"container:{anchor}", f"container:{anchor_id}"}
            else:
                allowed_networks = {base, network["id"]}
            expected_image = manifest["images"]["tests"] if service == "tests" else self.images[service]
            if (data["owner"] != owner or data["image"] != expected_image
                    or data["state"] not in {"created", "exited"} or data["network"] not in allowed_networks):
                raise ValueError(f"Retained {name} {service} has an unexpected owner, image, state or network")
            if service in WORKER_VOLUME_MOUNTS:
                kind, destination = WORKER_VOLUME_MOUNTS[service]
                if not any(mount["Type"] == "volume" and mount.get("Name") == f"{base}-{kind}"
                           and mount["Destination"] == destination and mount["RW"] for mount in data["mounts"]):
                    raise ValueError(f"Retained {name} {service} is missing its data volume")

    def create(self, worker, service, *options, env=None, command=(), start=True):
        container = f"{worker['base']}-{service}"
        network = options[0] if options and options[0].startswith("container:") else worker["base"]
        flags = options[1:] if network.startswith("container:") else ("--network-alias", service, *options)
        docker("create", "--pull=never", "--name", container, "--network", network,
               "--label", f"erp.local.run={self.args.run_id}", *flags,
               *[item for key in (env or {}) for item in ("--env", key)],
               self.images[service], *command, env=env)
        worker["containers"][service] = container
        if start:
            docker("start", container)
        return container

    def volume(self, worker, kind):
        name = f"{worker['base']}-{kind}"
        docker("volume", "create", "--label", f"erp.local.run={self.args.run_id}", name)
        worker["volumes"].append(name)
        return name

    def wait(self, description, operation, seconds=180):
        deadline = time.monotonic() + seconds
        while time.monotonic() < deadline:
            self.check_cancel()
            try:
                return operation()
            except (RuntimeError, subprocess.TimeoutExpired):
                time.sleep(2)
        raise RuntimeError(f"Readiness timeout: {description}")

    def restore(self, worker, postgres):
        docker("cp", str(self.args.dump), f"{postgres}:/tmp/seed.dump", timeout=120)
        restore = (
            "pg_restore -l /tmp/seed.dump | sed '/ USER MAPPING /s/^/; /' > /tmp/seed.list\n"
            "options=$(pg_restore --create --schema-only --no-owner --no-acl -f - /tmp/seed.dump "
            r"| sed -n 's/^CREATE DATABASE .* WITH \(.*\);$/\1/p' | head -1)" "\n"
            'test -n "$options"\n'
            'psql -X -v ON_ERROR_STOP=1 -U tk_local -d postgres -c "CREATE DATABASE tkdb WITH $options"\n'
            "pg_restore -U tk_local -d tkdb --no-owner --no-acl --exit-on-error "
            "--single-transaction --use-list=/tmp/seed.list /tmp/seed.dump\n"
            "rm /tmp/seed.dump /tmp/seed.list"
        )
        with (worker["folder"] / "restore.log").open("wb") as log:
            process = subprocess.Popen(["docker", "exec", postgres, "sh", "-ec", restore],
                                       stdout=log, stderr=subprocess.STDOUT)
        self.children.append(process)
        deadline = time.monotonic() + 600
        while process.poll() is None:
            self.check_cancel()
            if time.monotonic() > deadline:
                raise RuntimeError(f"PostgreSQL restore timed out for {worker['name']}")
            time.sleep(1)
        if process.returncode:
            raise RuntimeError(f"PostgreSQL restore failed for {worker['name']}, see restore.log")

    @staticmethod
    def sql(worker, query):
        return docker("exec", worker["containers"]["postgres"], "psql", "-X", "-At",
                      "-v", "ON_ERROR_STOP=1", "-U", "tk_local", "-d", "tkdb", "-c", query)

    def verify_database_schema(self, worker):
        schema = self.sql(worker, "SELECT version FROM flyway_schema_history "
                          "WHERE success AND version IS NOT NULL ORDER BY installed_rank DESC LIMIT 1")
        if schema != str(self.manifest["schemaVersion"]):
            raise RuntimeError(f"Schema V{schema} differs from the manifest")

    def create_test_container(self, worker, anchor=None):
        mount = (f"type=volume,source={self.args.volume},target=/artifacts,"
                 f"volume-subpath={self.args.run_id}/{worker['name']}"
                 if self.args.volume else f"type=bind,source={worker['folder']},target=/artifacts")
        network = (f"container:{anchor}",) if anchor else ()
        return self.create(worker, "tests", *network, "--shm-size=512m", "--mount", mount,
                           "--entrypoint", "sleep", command=("infinity",))

    def prepare(self, worker):
        worker["state"] = "RESTORE_DATABASE"
        self.snapshot()
        self.check_cancel()
        docker("network", "create", "--internal", "--label", f"erp.local.run={self.args.run_id}", worker["base"])
        worker["network"] = True
        db_password, admin_password, client_secret = (secrets.token_urlsafe(24) for _ in range(3))
        postgres = self.create(
            worker, "postgres", "-v", f"{self.volume(worker, 'pg')}:/var/lib/postgresql/data",
            env={"POSTGRES_DB": "postgres", "POSTGRES_USER": "tk_local",
                 "POSTGRES_PASSWORD": db_password, "POSTGRES_INITDB_ARGS": "--locale-provider=icu --icu-locale=uk-UA"},
        )
        self.wait("PostgreSQL", lambda: docker(
            "exec", postgres, "pg_isready", "-h", "127.0.0.1", "-U", "tk_local", "-d", "postgres"))
        self.restore(worker, postgres)
        self.verify_database_schema(worker)
        worker["state"] = "START_ERP"
        self.snapshot()
        realm = read_json(self.args.realm)
        realm_admin = next(user for user in realm["users"] if user["username"] == "admin")
        subject = str(uuid.uuid4())
        realm_admin["id"] = subject
        realm_admin["credentials"] = [{"type": "password", "value": admin_password, "temporary": False}]
        client = next(client for client in realm["clients"] if client["clientId"] == "tk-admin")
        client["secret"] = client_secret
        client["redirectUris"] = [f"{BACKEND}/login/oauth2/code/keycloak"]
        client["webOrigins"] = [FRONTEND]
        self.sql(worker, f"""INSERT INTO access_grant
            (user_id, username, role_id, scope_kind, comment, created_at, created_by)
            SELECT '{subject}', 'admin', id, 'ALL', 'Local test worker', current_timestamp, 'local-parallel'
            FROM access_role WHERE system_key IN ('system-administrator', 'full-access', 'access-manager');""")
        keycloak = self.create(
            worker, "keycloak", "-v", f"{self.volume(worker, 'kc')}:/opt/keycloak/data",
            env={"KC_HOSTNAME": KEYCLOAK, "KC_HTTP_ENABLED": "true"},
            command=("start-dev", "--import-realm", "--http-port=8090"), start=False,
        )
        with tempfile.TemporaryDirectory() as directory:
            import_dir = Path(directory) / "import"
            import_dir.mkdir()
            import_dir.chmod(0o755)
            realm_file = import_dir / "tk-realm.json"
            realm_file.write_text(json.dumps(realm), encoding="utf-8")
            realm_file.chmod(0o644)
            docker("cp", str(import_dir), f"{keycloak}:/opt/keycloak/data/")
        docker("start", keycloak)
        test_container = self.create_test_container(worker)
        self.verify_issuer(worker)
        self.create(
            worker, "backend", f"container:{test_container}", "-v",
            f"{self.volume(worker, 'files')}:/app/files",
            env={"POSTGRES_HOST": "postgres:5432", "POSTGRES_DB": "tkdb", "POSTGRES_USER": "tk_local",
                 "POSTGRES_PASSWORD": db_password, "BACKEND_URL": BACKEND, "UI_URL": FRONTEND,
                 "CORS_ORIGINS": FRONTEND, "PROFILE": "dev", "KEYCLOAK_URL": KEYCLOAK,
                 "REALM": "tk", "CLIENT_ID": "tk-admin", "CLIENT_SECRET": client_secret,
                 "ENCRYPTION_KEY": "ZHVtbXlFbmNyeXB0aW9uS2V5", "FILE_STORAGE_PATH": "/app/files",
                 "INTEGRATION_FIGHT_JOB_IMPORTFAITA_ENABLED": "false",
                 "INTEGRATION_FIGHT_JOB_SYNCTEAMS_ENABLED": "false", "TK_CHATBOT_CRON": "-",
                 "TZ": "UTC", "TIME_ZONE": "Europe/Kyiv", "JAVA_TOOL_OPTIONS": "-XX:MaxRAMPercentage=70"},
        )
        self.create(worker, "frontend", f"container:{test_container}")
        with tempfile.TemporaryDirectory() as directory:
            config = Path(directory) / ".env.local-parallel"
            config.write_text(f"db.password={db_password}\nuser.admin.password={admin_password}\n"
                              f"auth.keycloak.client.secret={client_secret}\n", encoding="utf-8")
            config.chmod(0o600)
            docker("cp", str(config), f"{test_container}:{WORKER_CONFIG}")
        self.verify_products(worker, admin_password, client_secret)

    def attach(self, worker, retained):
        worker["state"] = "REUSING_STACK"
        worker["retained"] = retained
        worker["startedRetained"] = []
        self.snapshot()
        anchor = retained["containers"]["tests"]

        def start(service):
            self.check_cancel()
            container = retained["containers"][service]
            # Record the start attempt before calling Docker so a timeout can still be unwound.
            worker["startedRetained"].append(container)
            docker("start", container, timeout=60)
            if service != "tests":
                worker["containers"][service] = container

        start("postgres")
        self.wait("retained PostgreSQL", lambda: docker(
            "exec", worker["containers"]["postgres"], "pg_isready", "-h", "127.0.0.1",
            "-U", "tk_local", "-d", "tkdb"))
        self.verify_database_schema(worker)
        start("keycloak")
        start("tests")
        test_container = self.create_test_container(worker, anchor)
        with tempfile.TemporaryDirectory() as directory:
            config = Path(directory) / ".env.local-parallel"
            docker("cp", f"{anchor}:{WORKER_CONFIG}", str(config))
            config.chmod(0o600)
            properties = dict(line.split("=", 1) for line in config.read_text(encoding="utf-8").splitlines()
                              if "=" in line)
            if any(not properties.get(key) for key in (
                    "db.password", "user.admin.password", "auth.keycloak.client.secret")):
                raise RuntimeError("Retained stack is missing local test credentials in its test container")
            docker("cp", str(config), f"{test_container}:{WORKER_CONFIG}")
        self.verify_issuer(worker)
        start("backend")
        start("frontend")
        self.verify_products(worker, properties["user.admin.password"], properties["auth.keycloak.client.secret"])
        worker["reusedFromRunId"] = retained["resourceRunId"]

    def verify_issuer(self, worker):
        discovery = self.wait("Keycloak realm", lambda: self.http(
            worker, f"{KEYCLOAK}/realms/tk/.well-known/openid-configuration"))
        if discovery["issuer"] != f"{KEYCLOAK}/realms/tk":
            raise RuntimeError("Wrong Keycloak issuer")

    def verify_products(self, worker, admin_password, client_secret):
        backend_timeout = 300 if self.args.workers >= 3 else 180
        if self.wait("ERP backend", lambda: self.http(worker, f"{BACKEND}/actuator/health"),
                     seconds=backend_timeout)["status"] != "UP":
            raise RuntimeError("ERP backend health is not UP")
        build_id = self.wait("ERP frontend", lambda: self.http(worker, f"{FRONTEND}/version.json"))["buildId"]
        actual = {name: docker("inspect", "--format", "{{.Image}}", worker["containers"][name])
                  for name in ("backend", "frontend")}
        for name, image in actual.items():
            if image != self.images[name]:
                raise RuntimeError(f"AUT_VERSION_MISMATCH {worker['name']} {name}: "
                                   f"expected {self.images[name]}, actual {image}")
        if build_id != self.manifest["aut"]["frontend"]["buildId"]:
            raise RuntimeError(f"AUT_VERSION_MISMATCH {worker['name']} frontend buildId: {build_id}")
        worker["autVerified"] = True
        worker["tokenGrant"] = urlencode({"grant_type": "password", "client_id": "tk-admin",
                                          "client_secret": client_secret, "username": "admin",
                                          "password": admin_password})
        self.refresh_token(worker)
        if not self.http(worker, f"{BACKEND}/api/v1/users/me", authenticate=True)["isAdmin"]:
            raise RuntimeError("Local test administrator has no global admin access")
        worker["state"] = "READY"
        worker["readyForReuse"] = True
        self.snapshot()

    @staticmethod
    def refresh_token(worker):
        token = docker("exec", "-i", worker["containers"]["tests"], "curl", "-fsS",
                       "--max-time", "20", "--data-binary", "@-",
                       f"{KEYCLOAK}/realms/tk/protocol/openid-connect/token", input_text=worker["tokenGrant"])
        worker["token"] = json.loads(token)["access_token"]

    @staticmethod
    def http(worker, url, authenticate=False, payload=None):
        command = ["exec"]
        auth = None
        if authenticate:
            command.append("-i")
            auth = f'header = "Authorization: Bearer {worker["token"]}"\n'
        command += [worker["containers"]["tests"], "curl", "-fsS", "--max-time", "15"]
        if authenticate:
            command += ["--config", "-"]
        if payload is not None:
            command += ["-H", "Content-Type: application/json", "-d", json.dumps(payload)]
        return json.loads(docker(*command, url, input_text=auth, timeout=20))

    def verify_isolation(self):
        if len(self.workers) < 2:
            return
        # Database restore and application startup on the next worker can outlast this worker's first token.
        for worker in self.workers:
            self.refresh_token(worker)
        marker = "qa" + secrets.token_hex(5)
        endpoint = f"{BACKEND}/api/v1/measurement-unit"

        def check(worker, expected):
            rows = self.http(worker, endpoint, authenticate=True)
            api_values = [row["shortName"] for row in rows if row["name"] == marker]
            db_values = self.sql(worker, f"SELECT short_name FROM measurement_unit WHERE name = '{marker}'").splitlines()
            if api_values != expected or db_values != expected:
                raise RuntimeError(f"API/SQL isolation proof failed for {worker['name']}")

        for worker in self.workers:
            check(worker, [])
        for index, worker in enumerate(self.workers, 1):
            self.http(worker, endpoint, True, {"name": marker, "shortName": f"{marker}-{index}"})
            for peer_index, peer in enumerate(self.workers, 1):
                check(peer, [f"{marker}-{peer_index}"] if peer_index <= index else [])
        print(f"Isolation verified through ERP API and PostgreSQL for all {len(self.workers)} workers", flush=True)

    def launch(self, worker, suite, index):
        self.check_cancel()
        destination = "/artifacts"
        worker["state"] = "TESTS"
        worker.setdefault("testStart", time.monotonic())
        exec_options = []
        if self.suite_name == "regression":
            # Maven sets its launcher heap via command-line options. Its Surefire fork
            # only picks up JAVA_TOOL_OPTIONS, leaving the POM's argLine intact.
            exec_options = [
                "--env", f"JAVA_TOOL_OPTIONS={REGRESSION_JAVA_OPTIONS}",
                "--env", f"MAVEN_OPTS={REGRESSION_MAVEN_OPTIONS}",
            ]
        args = [
            "docker", "exec", *exec_options, worker["containers"]["tests"], "sh", "-c",
            'echo "$$" > /tmp/erp-local-maven.pid && exec "$@"', "local-test-maven",
            "mvn", "-o", "-B", "surefire:test",
            "-Denv=local-parallel", f"-Dsuite={suite}", "-Duse.docker=false", "-Dssh.enabled=false",
            "-Duse.database=true", "-Ddb.url=jdbc:postgresql://postgres:5432/tkdb", "-Ddb.username=tk_local",
            f"-Dbase.url={FRONTEND}", f"-Dbackend.url={BACKEND}", f"-Dauth.keycloak.url={KEYCLOAK}",
            "-Dauth.keycloak.realm=tk", "-Dauth.keycloak.client.id=tk-admin",
            "-Duser.admin.username=admin", "-Dtcm.enabled=false", "-Dtcm.outbox.only=true",
            "-Dgoogle.sheets.enabled=false", "-Dbot.api.tests.enabled=false",
            "-Dfight.integration.enabled=false", "-Dfaita.integration.enabled=false",
            f"-Dallure.results.directory={destination}/allure-results",
            f"-Dsurefire.reportsDirectory={destination}/surefire-{index}",
            f"-Drunner.progress.file={destination}/progress-{index}.json",
            f"-Dtcm.results.file={destination}/tcm-results.jsonl", f"-Dtcm.remote.run.id={self.args.run_id}",
        ]
        if worker["profile"] == "api-only":
            args.append("-Dauth.browser.disabled=true")
        if "suiteFile" in worker:
            args.append(f"-Dtest.suite.xmlFile={destination}/{Path(worker['suiteFile']).name}")
        with (worker["folder"] / "maven.log").open("ab") as log:
            process = subprocess.Popen(args, stdout=log, stderr=subprocess.STDOUT)
        self.children.append(process)
        worker["testProcess"] = process
        return process

    def refresh(self, worker):
        snapshots = [read_json(file) for file in sorted(worker["folder"].glob("progress-*.json"))]
        if snapshots:
            progress = {key: sum(item.get(key, 0) for item in snapshots) for key in STATES}
            progress.update({key: snapshots[-1].get(key) for key in ("currentTest", "currentTestCaseId")})
            worker["progress"] = progress
        if "regressionResults" in worker:
            worker["progress"].update(worker["regressionResults"])

    def metrics(self):
        try:
            memory = MEMINFO.read_text(encoding="ascii")
            mem = {key: int(value) * 1024 for key, value in re.findall(
                r"^(MemAvailable|SwapTotal|SwapFree):\s*(\d+)\s*kB$", memory, re.MULTILINE)}
            self.samples.append({"at": now(), "availableBytes": mem["MemAvailable"],
                                 "usedSwapBytes": mem["SwapTotal"] - mem["SwapFree"], "containers": []})
            del self.samples[:-120]
        except (OSError, KeyError, ValueError):
            return None
        return mem

    def sample_container_metrics(self, mem):
        current = time.monotonic()
        if (current < self.next_container_stats_at or mem["MemAvailable"] < CONTAINER_STATS_MIN_AVAILABLE_BYTES
                or (mem["SwapTotal"] and mem["SwapFree"] * 4 <= mem["SwapTotal"])):
            return
        containers = {container: worker["name"] for worker in self.workers
                      for container in worker["containers"].copy().values()}
        if not containers:
            return
        # Throttle failed and timed-out calls as well, so Docker can recover.
        self.next_container_stats_at = current + CONTAINER_STATS_INTERVAL_SECONDS
        try:
            stats = docker("stats", "--no-stream", "--format", "{{json .}}", *containers, timeout=5)
            rows = [{**row, "worker": containers[row["Name"]]}
                    for row in map(json.loads, stats.splitlines()) if row["Name"] in containers]
            if rows:
                self.last_container_metrics = {"containers": rows, "containerStatsAt": now()}
                self.samples[-1] = {**self.samples[-1], **self.last_container_metrics}
        except (RuntimeError, subprocess.TimeoutExpired, KeyError, ValueError):
            pass

    def sample_until_stopped(self):
        while not self.stop_metrics.wait(PROGRESS_INTERVAL_SECONDS):
            memory = self.metrics()
            self.snapshot()
            if memory is not None:
                self.sample_container_metrics(memory)

    def tests(self):
        self.phase = "TESTS"
        pending = {w["name"]: iter(enumerate(w["suites"], 1)) for w in self.workers}
        processes = {w["name"]: self.launch(w, next(pending[w["name"]])[1], 1) for w in self.workers}
        while processes:
            self.check_cancel()
            for worker in self.workers:
                name = worker["name"]
                if name not in processes:
                    continue
                self.refresh(worker)
                code = processes[name].poll()
                if code is None:
                    continue
                configuration_failure = False
                if self.suite_name == "regression":
                    try:
                        report = self.read_regression_results(worker)
                        worker["regressionResults"] = report
                        worker["progress"].update(report)
                        configuration_failure = report["configurationFailures"] > 0
                        if configuration_failure or report["failed"]:
                            code = code or 1
                        if configuration_failure:
                            worker["error"] = "TestNG setup or teardown failed; see the Surefire report"
                    except (KeyError, OSError, ValueError, etree.ParseError):
                        code = code or 1
                        configuration_failure = True
                        worker["error"] = "Regression worker did not produce a valid TestNG report"
                if self.suite_name != "regression" and code == 0 and worker["progress"].get("skipped", 0):
                    worker["error"] = "Pilot suite contains skipped tests"
                    code = 1
                if code == 0 and not worker["progress"].get("completed"):
                    worker["error"] = "Pilot suite produced no test progress"
                    code = 1
                result = next(pending[name], None) if code == 0 else None
                if result:
                    processes[name] = self.launch(worker, result[1], result[0])
                    continue
                worker["exitCode"] = code
                worker["testSeconds"] = round(time.monotonic() - worker["testStart"], 1)
                if self.suite_name != "regression" and code != 0 and self.has_configuration_failure(worker):
                    configuration_failure = True
                    worker["error"] = "TestNG setup or teardown failed; see the Surefire report"
                if configuration_failure:
                    worker["state"] = "INFRA_ERROR"
                else:
                    worker["state"] = "COMPLETED" if code == 0 else "FAILED"
                del processes[name]
            self.snapshot()
            if processes:
                time.sleep(2)

    @staticmethod
    def read_regression_results(worker):
        root = etree.parse(worker["folder"] / "surefire-1" / "testng-results.xml").getroot()
        counts = {key: int(root.attrib[key]) for key in ("total", "passed", "failed", "skipped")}
        counts["completed"] = counts["passed"] + counts["failed"] + counts["skipped"]
        if counts["completed"] != counts["total"]:
            raise ValueError("TestNG report counts do not match its total")
        counts["ignored"] = int(root.get("ignored", "0"))
        counts["configurationFailures"] = len(root.findall(".//test-method[@is-config='true'][@status='FAIL']"))
        return counts

    @staticmethod
    def has_configuration_failure(worker):
        for report in worker["folder"].glob("surefire-*/testng-results.xml"):
            try:
                if etree.parse(report).find(".//test-method[@is-config='true'][@status='FAIL']") is not None:
                    return True
            except (OSError, etree.ParseError):
                continue
        return False

    def collect(self):
        allure = self.output / "target" / "allure-results"
        allure.mkdir(parents=True, exist_ok=True)
        with (self.output / "tcm-results.jsonl").open("w", encoding="utf-8") as outbox:
            for worker in self.workers:
                self.refresh(worker)
                for file in (worker["folder"] / "allure-results").glob("*"):
                    if file.is_file() and re.fullmatch(r"[\da-f-]{36}-.+", file.name):
                        if (allure / file.name).exists():
                            raise RuntimeError(f"Duplicate Allure artifact: {file.name}")
                        shutil.copyfile(file, allure / file.name)
                source = worker["folder"] / "tcm-results.jsonl"
                if source.is_file():
                    owner = None
                    for line in source.read_text(encoding="utf-8").splitlines():
                        try:
                            row = json.loads(line)
                        except ValueError:
                            owner = None
                            continue
                        if "testCaseId" not in row:
                            owner = row.get("remoteRunId")
                        else:
                            if (owner == self.args.run_id and (self.suite_name == "regression"
                                    or not (worker["state"] == "INFRA_ERROR" and row.get("status") == "SKIPPED"))):
                                outbox.write(json.dumps(row, ensure_ascii=False) + "\n")
                            owner = None
        lines = [f"run.id={self.args.run_id}"]
        for key, values in self.manifest["aut"].items():
            lines.extend(f"aut.{key}.{name}={value}" for name, value in values.items())
        lines.extend(f"framework.{key}={value}" for key, value in (self.manifest.get("framework") or {}).items())
        (allure / "environment.properties").write_text("\n".join(lines) + "\n", encoding="utf-8")

    @staticmethod
    def stop_maven(worker):
        process = worker.get("testProcess")
        if process is None or process.poll() is not None:
            return
        try:
            docker("exec", worker["containers"]["tests"], "sh", "-c",
                   'test ! -s /tmp/erp-local-maven.pid || kill -TERM "$(cat /tmp/erp-local-maven.pid)"',
                   timeout=5)
            process.wait(timeout=5)
        except (RuntimeError, subprocess.TimeoutExpired):
            pass  # Stopping the test container will terminate any remaining JVM/browser processes.

    def cleanup(self, preserve=False):
        errors = []
        registry = []

        def dispose(action, name, *options):
            try:
                docker(action, *options, name, timeout=30)
            except (RuntimeError, subprocess.TimeoutExpired):
                errors.append(name)

        for worker in reversed(self.workers):
            retained = worker.get("retained")
            previous_errors = len(errors)
            if preserve or retained is not None:
                self.stop_maven(worker)
            for service, name in reversed(list(worker["containers"].items())):
                try:
                    with (worker["folder"] / f"{service}.log").open("wb") as file:
                        subprocess.run(["docker", "logs", "--tail", "3000", name], stdout=file,
                                       stderr=subprocess.STDOUT, timeout=10, check=False)
                except (RuntimeError, OSError, subprocess.TimeoutExpired):
                    pass
                if retained is not None:
                    if service == "tests":  # Only this run owns the test sidecar.
                        dispose("rm", name, "-fv")
                elif preserve:
                    dispose("stop", name, "--time", "10")
                else:
                    dispose("rm", name, "-fv")
            if retained is not None:
                for name in reversed(worker.get("startedRetained", [])):
                    dispose("stop", name, "--time", "10")
            network = worker["base"] if worker.get("network") else None
            if preserve:
                stopped = len(errors) == previous_errors
                if retained is not None:
                    registry.append({**retained, "stopped": stopped})
                elif network or worker["containers"] or worker["volumes"]:
                    registry.append({
                        "name": worker["name"], "resourceRunId": self.args.run_id,
                        "ready": bool(worker.get("readyForReuse")), "stopped": stopped,
                        "network": network, "containers": worker["containers"], "volumes": worker["volumes"],
                    })
            elif retained is None:
                for volume in worker["volumes"]:
                    dispose("volume", volume, "rm")
                if network:
                    dispose("network", network, "rm")
        if preserve:
            write_json(self.output / WORKER_STATE_FILE, {
                "schemaVersion": 1, "runId": self.args.run_id, "suite": self.suite_name,
                "workers": sorted(registry, key=lambda entry: entry["name"]),
            })
            self.retained_count = sum(entry["ready"] and entry["stopped"] for entry in registry)
        if errors:
            raise RuntimeError("Cleanup failed: " + ", ".join(errors))

    def execute(self):
        write_json(self.output / "manifest.json", self.manifest)
        self.snapshot()
        sampler = threading.Thread(target=self.sample_until_stopped, daemon=True)
        sampler.start()
        try:
            self.validate_inputs()
            self.check_cancel()
            retained = self.reuse_candidates()
            for worker in self.workers:
                if worker["name"] in retained:
                    worker["retained"] = retained[worker["name"]]
            for worker in self.workers:
                try:
                    if "retained" in worker:
                        self.attach(worker, worker["retained"])
                    else:
                        self.prepare(worker)
                except Cancelled:
                    raise
                except Exception as failure:
                    worker["state"], worker["error"] = "INFRA_ERROR", str(failure)
                    raise
            self.verify_isolation()
            for worker in self.workers:
                worker.pop("tokenGrant", None)
                worker.pop("token", None)
            self.tests()
            self.check_cancel()
            self.exit_code = 0 if all(w["exitCode"] == 0 for w in self.workers) else 1
            broken = [w["name"] for w in self.workers if w["state"] == "INFRA_ERROR"]
            if broken:
                self.error = "TestNG configuration failure in " + ", ".join(broken)
                if not any(w["progress"].get("passed") or w["progress"].get("failed") for w in self.workers):
                    self.exit_code = -1
        except Cancelled as failure:
            self.error, self.exit_code = str(failure), 130
        except Exception as failure:
            self.error, self.exit_code = str(failure), -1
        finally:
            self.phase = "COLLECT"
            self.snapshot()
            self.stop_metrics.set()
            sampler.join()
            try:
                self.cleanup(preserve=self.keep_workers_on_cancel and self.exit_code == 130)
            except Exception as failure:
                self.error = f"{self.error or 'Run finished'}. {failure}"
                if not self.exit_code:
                    self.exit_code = -1
            finally:
                for lock in reversed(self.retention_locks):
                    try:
                        lock.rmdir()
                    except OSError:
                        self.error = f"{self.error or 'Run finished'}. Could not release worker lease {lock.parent.name}"
                        if not self.exit_code:
                            self.exit_code = -1
            for process in self.children:
                if process.poll() is None:
                    process.terminate()
            try:
                self.collect()
            except Exception as failure:
                self.error = f"{self.error or 'Run finished'}. {failure}"
                if not self.exit_code:
                    self.exit_code = -1
            for worker in self.workers:
                if worker["state"] not in ("FAILED", "INFRA_ERROR", "COMPLETED"):
                    worker["state"] = "CANCELLED" if self.exit_code == 130 else "ABORTED"
            self.phase = "DONE"
            self.snapshot(final=True)
            self.snapshot()
        if self.error:
            print(self.error, flush=True)
        return self.exit_code if self.exit_code >= 0 else 1


def main():
    if sys.argv[1:] == ["--framework-fingerprint"]:
        print(framework_fingerprint())
        return 0
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--run-id", default=str(uuid.uuid4()))
    parser.add_argument("--workers", type=int, choices=sorted(WORKER_ASSIGNMENTS), default=2)
    parser.add_argument("--suite", choices=("pilot", "regression"), default="pilot")
    parser.add_argument("--keep-workers-on-cancel", action="store_true")
    parser.add_argument("--reuse-workers-from")
    parser.add_argument("--manifest", type=Path, required=True)
    parser.add_argument("--dump", type=Path, required=True)
    parser.add_argument("--realm", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    parser.add_argument("--logs-root", default="/var/runner/logs")
    parser.add_argument("--volume", help="Runner artifact volume, already mounted at --logs-root")
    parser.add_argument("--timeout", type=int)
    args = parser.parse_args()
    if args.timeout is None:
        args.timeout = 14400 if args.suite == "regression" else 1800
    if not canonical_uuid(args.run_id):
        parser.error("--run-id must be a canonical UUID")
    if args.keep_workers_on_cancel or args.reuse_workers_from is not None:
        if args.suite != "regression":
            parser.error("--keep-workers-on-cancel and --reuse-workers-from require --suite regression")
    if args.reuse_workers_from is not None and (not canonical_uuid(args.reuse_workers_from)
                                               or args.reuse_workers_from == args.run_id):
        parser.error("--reuse-workers-from must be a distinct canonical UUID")
    if args.volume and args.output.resolve() != Path(args.logs_root).resolve() / args.run_id:
        parser.error("--output must be <logs-root>/<run-id> when a shared volume is used")
    run = Run(args)
    signal.signal(signal.SIGTERM, lambda *_: setattr(run, "terminating", True))
    signal.signal(signal.SIGINT, lambda *_: setattr(run, "terminating", True))
    return run.execute()


if __name__ == "__main__":
    raise SystemExit(main())
