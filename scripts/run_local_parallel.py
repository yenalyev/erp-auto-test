"""Run the local ERP API/UI pilot on disposable Docker stacks."""

import argparse
import erp_resources as resources
from collections import Counter, defaultdict
from concurrent.futures import ThreadPoolExecutor, as_completed
from copy import deepcopy
import datetime as dt
import hashlib
import ipaddress
from itertools import islice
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
POSTGRES_INITDB_ARGS = "--locale-provider=icu --icu-locale=uk-UA"
POSTGRES_SEED_FORMAT_VERSION = 2
# Dev notification payloads and addresses are encrypted with a different key.
# Keep schema, templates and sequence positions; local tests seed their own records.
POSTGRES_SEED_TOC_FILTER = (
    r"sed -E '/ USER MAPPING /s/^/; /; "
    r"/^[0-9]+; [0-9]+ [0-9]+ TABLE DATA public "
    r"(notification|notification_recipient|notification_subscription) /s/^/; /'"
)
# Each local worker has its own ERP and identity provider. Percentages of the
# Docker VM's RAM give every JVM the same budget and can exhaust it in parallel.
LOCAL_BACKEND_JAVA_OPTIONS = "-Xms256m -Xmx1024m -XX:ActiveProcessorCount=2"
LOCAL_KEYCLOAK_HEAP = "-Xms128m -Xmx512m"
REGRESSION_JAVA_OPTIONS = "-Xms128m -Xmx768m -XX:ActiveProcessorCount=2"
REGRESSION_MAVEN_OPTIONS = "-Dfile.encoding=UTF-8 -Xms64m -Xmx256m"
PROGRESS_INTERVAL_SECONDS = 4
MEMINFO = Path("/proc/meminfo")
CONTAINER_STATS_INTERVAL_SECONDS = 90
CONTAINER_STATS_MIN_AVAILABLE_BYTES = 2 * 1024**3
REGRESSION_COUNTS = (*STATES, "ignored", "configurationFailures")
# These UI groups use their own class fixtures and have no cross-class TestNG dependencies.
RELOCATION_JOB_BOUNDARIES = (
    "RelocationBatchTechMapExportUiTest", "RelocationJournalFilterSortUITest",
    "CommercialDocumentRequiredFieldsUiTest", "CrewIssuanceUITest",
)


def historical_class_durations(root, run_history=None):
    reports = sorted(root.glob("target/regression-dev-*/surefire-reports/testng-results.xml"), reverse=True)[:3]
    if run_history is not None:
        summaries = sorted(run_history.glob("*/summary.json"), key=lambda path: path.stat().st_mtime, reverse=True)
        for path in summaries[:10]:
            try:
                summary = read_json(path)
                if summary.get("suite") != "regression":
                    continue
                if summary.get("dynamicDispatch"):
                    for job in summary.get("jobs", []):
                        index = job.get("invocation")
                        name = job.get("worker") or ""
                        if (job.get("state") in ("COMPLETED", "FAILED") and job.get("reportAvailable")
                                and isinstance(index, int) and index > 0 and re.fullmatch(r"worker-[1-5]", name)):
                            reports.append(path.parent / name / f"surefire-{index}" / "testng-results.xml")
                    continue
                for worker in summary["workers"]:
                    if (re.fullmatch(r"worker-[1-5]", worker["name"])
                            and worker["state"] in ("COMPLETED", "FAILED")
                            and worker.get("completed", 0) and not worker.get("configurationFailures")):
                        reports.append(path.parent / worker["name"] / "surefire-1" / "testng-results.xml")
            except (KeyError, OSError, ValueError, TypeError):
                continue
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


def regression_suite_xml(master, blocks):
    shard = etree.Element(master.tag, master.attrib)
    shard.extend(deepcopy(node) for node in master if node.tag != "test")
    shard.extend(deepcopy(block) for block in blocks)
    etree.indent(shard, space="    ")
    return '<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">\n' + etree.tostring(shard, encoding="unicode") + "\n"


def split_relocation_test(block):
    classes = block.find("classes")
    if classes is None or any(node.tag != "class" for node in classes):
        return [block]
    names = [node.attrib["name"] for node in classes]
    boundaries = [f"com.erp.tests.ui.{name}" for name in RELOCATION_JOB_BOUNDARIES]
    if not all(names.count(name) == 1 for name in boundaries):
        return [block]
    positions = [0, *(names.index(name) for name in boundaries), len(names)]
    if positions != sorted(set(positions)):
        return [block]
    groups = [names[start:end] for start, end in zip(positions, positions[1:])]
    if sum(len(set(group)) for group in groups) != len(set(names)):
        return [block]  # A repeated class declaration belongs in the same TestNG context.
    parts = []
    for start, end in zip(positions, positions[1:]):
        part = deepcopy(block)
        part.find("classes")[:] = list(classes)[start:end]
        parts.append(part)
    return parts


def dynamic_regression_jobs(master, blocks, durations, fallback, worker_count):
    units = []
    for block in blocks:
        name = block.attrib["name"]
        # Preserve the documented dictionary/inventory setup order even if a worker takes both.
        stage = name if name == "Dictionary API" else ("inventory" if name in ("Inventory API", "UI Inventory") else "")
        parts = split_relocation_test(block) if name == "UI Relocation" else [block]
        for part in parts:
            names = [node.attrib["name"] for node in part.findall("./classes/class")]
            units.append({"block": part, "duration": sum(durations.get(name, fallback) for name in names) or fallback,
                          "classes": len(names), "stage": stage, "separate": len(parts) > 1 or stage == "Dictionary API"})

    # Group adjacent short blocks to amortize Maven and @BeforeSuite startup.
    target = sum(unit["duration"] for unit in units) / (3 * worker_count)
    batches = []
    for unit in units:
        batch = batches[-1] if batches else []
        if (batch and not unit["separate"] and not batch[0]["separate"] and batch[0]["stage"] == unit["stage"]
                and sum(item["duration"] for item in batch) + unit["duration"] <= target):
            batch.append(unit)
        else:
            batches.append([unit])
    if len(batches) < worker_count:
        batches = [[unit] for unit in units]

    jobs = [{"id": index, "testBlocks": [unit["block"].attrib["name"] for unit in batch],
             "classDeclarations": sum(unit["classes"] for unit in batch),
             "estimatedDurationMs": sum(unit["duration"] for unit in batch),
             "suiteXml": regression_suite_xml(master, [unit["block"] for unit in batch]),
             "stage": batch[0]["stage"]} for index, batch in enumerate(batches, 1)]
    prerequisite = next((job["id"] for job in jobs if job["stage"] == "Dictionary API"), None)
    jobs.sort(key=lambda job: (job["id"] != prerequisite, -job["estimatedDurationMs"], job["id"]))
    for job in jobs:
        job["afterJob"] = prerequisite if job.pop("stage") == "inventory" else None
    return jobs


def plan_regression(root, worker_count, run_history=None, dynamic=False):
    source = (root / REGRESSION_SUITE).read_bytes()
    master = etree.fromstring(source)
    if master.tag != "suite" or master.find("suite-files") is not None or master.find("packages") is not None:
        raise ValueError("Parallel regression requires a single suite with explicit test blocks")
    durations = historical_class_durations(root, run_history)
    fallback = round(statistics.median(durations.values())) if durations else 30000
    blocks = master.findall("test")
    if len(blocks) < worker_count:
        raise ValueError("Regression has fewer test blocks than configured workers")
    classes = [tuple(node.attrib["name"] for node in block.findall("./classes/class")) for block in blocks]
    estimated = [sum(durations.get(name, fallback) for name in names) or fallback for names in classes]
    plan = {
        "suite": str(REGRESSION_SUITE.as_posix()), "suiteSha256": hashlib.sha256(source).hexdigest(),
        "testBlocks": len(blocks), "classDeclarations": sum(map(len, classes)),
        "historicallyTimedClasses": len(set(name for group in classes for name in group) & durations.keys()),
    }
    if dynamic:
        plan["jobs"] = dynamic_regression_jobs(master, blocks, durations, fallback, worker_count)
        return [{"profile": "mixed", "suites": ("regression",)} for _ in range(worker_count)], plan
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
        workers.append({
            "profile": "mixed", "suites": ("regression",), "estimatedDurationMs": load,
            "testBlocks": [blocks[index].attrib["name"] for index in indexes],
            "classDeclarations": sum(len(classes[index]) for index in indexes),
            "suiteXml": regression_suite_xml(master, [blocks[index] for index in indexes]),
        })
    return workers, plan


def framework_fingerprint():
    root = REPOSITORY
    digest = hashlib.sha256()
    inputs = [root / name for name in (".dockerignore", "Dockerfile", "pom.xml", "scripts/check_image_inputs.py")]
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


def allow_nameless_worker_profiles(realm):
    """Allow a synthetic user without name claims in a freshly provisioned worker realm."""
    provider_type = "org.keycloak.userprofile.UserProfileProvider"
    provider_id = "declarative-user-profile"
    config_key = "kc.user.profile.config"
    profiles = realm.setdefault("components", {}).setdefault(provider_type, [])
    component = next((item for item in profiles if item.get("providerId") == provider_id), None)
    if component is None:
        component = {"name": "user-profile", "providerId": provider_id}
        profiles.append(component)

    config = component.setdefault("config", {})
    configured_profile = config.get(config_key)
    if configured_profile and configured_profile[0].strip():
        profile = json.loads(configured_profile[0])
    else:
        # Keycloak 26.4.7's built-in profile when no realm override exists.
        validation_rules = {
            "username": {"length": {"min": 3, "max": 255}, "username-prohibited-characters": {},
                         "up-username-not-idn-homograph": {}},
            "email": {"email": {}, "length": {"max": 255}},
            "firstName": {"length": {"max": 255}, "person-name-prohibited-characters": {}},
            "lastName": {"length": {"max": 255}, "person-name-prohibited-characters": {}},
        }
        profile = {
            "attributes": [
                {"name": name, "displayName": "${" + name + "}",
                 "permissions": {"view": ["admin", "user"], "edit": ["admin", "user"]},
                 "validations": validations, **({"required": {"roles": ["user"]}} if name == "email" else {})}
                for name, validations in validation_rules.items()
            ],
            "groups": [{"name": "user-metadata", "displayHeader": "User metadata",
                        "displayDescription": "Attributes, which refer to user metadata"}],
        }

    for attribute in profile["attributes"]:
        if attribute["name"] in ("firstName", "lastName"):
            attribute.pop("required", None)
    config[config_key] = [json.dumps(profile)]


def write_json(path, value):
    temp = path.with_suffix(".tmp")
    temp.write_text(json.dumps(value, ensure_ascii=False, indent=2), encoding="utf-8")
    for attempt in range(6):
        try:
            temp.replace(path)
            return
        except PermissionError as failure:
            if getattr(failure, "winerror", None) not in (5, 32, 33) or attempt == 5:
                raise
            time.sleep(0.05 * 2**attempt)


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


class PreparationAborted(Exception):
    pass


def merge_discovery(output, run_id, selection, project, suite, expected, selected=None):
    """Require exactly one discovery for every scheduled Maven invocation."""
    paths = sorted(output.glob("worker-*/suite-manifest-*.json"))
    if not expected or set(paths) != set(expected) or len(paths) != len(expected):
        raise ValueError("Missing or duplicate worker manifest")
    methods, owners = {}, {}
    for path in paths:
        if path.is_symlink() or path.stat().st_size > 8388608:
            raise ValueError("Invalid worker manifest")
        data = path.read_bytes()
        if hashlib.sha256(data).hexdigest() != path.with_suffix(".json.sha256").read_text():
            raise ValueError("Worker manifest checksum mismatch")
        part = json.loads(data)
        if (part["runId"] != run_id or part["selectionId"] != selection or part["projectId"] != project
                or part["suite"] != expected[path] or part["env"] != "local-parallel"
                or part["version"] != 1 or part["parts"] != 1 or part["adapter"] != "ERP"):
            raise ValueError("Worker manifest belongs to another run")
        for method in part["methods"]:
            name, ids = method["name"], method["ids"]
            if name in methods or len(ids) != len(set(ids)) or (selected and selected.intersection(ids).intersection(owners)):
                raise ValueError("Duplicate worker method or Automation ID")
            methods[name] = method
            owners.update(dict.fromkeys(ids, name))
    if not methods or selected and (not selected.issubset(owners)
                                    or any(selected.isdisjoint(m["ids"]) for m in methods.values())):
        raise ValueError("Incomplete parallel selection")
    payload = dict(version=1, selectionId=selection, projectId=project, runId=run_id, adapter="ERP",
                   suite="local-parallel-" + suite, env="local", parts=len(paths),
                   methods=[methods[name] for name in sorted(methods)])
    data = json.dumps(payload, ensure_ascii=False, separators=(",", ":")).encode()
    if len(data) > 8388608:
        raise ValueError("Oversized aggregate")
    temp = output / "discovery.tmp"
    temp.write_bytes(data)
    with (output / "suite-manifest.json.sha256").open("x") as digest:
        digest.write(hashlib.sha256(data).hexdigest())
    temp.rename(output / "suite-manifest.json")


class Run:
    def __init__(self, args):
        self.args = args
        self.suite_name = getattr(args, "suite", "pilot")
        self.dynamic_dispatch = getattr(args, "dynamic_dispatch", False)
        self.keep_workers_on_cancel = getattr(args, "keep_workers_on_cancel", False)
        self.reuse_workers_from = getattr(args, "reuse_workers_from", None)
        self.startup_concurrency = min(args.workers, args.startup_workers)
        self.restore_jobs = getattr(args, "restore_jobs", 1)
        self.cache_database_seed = getattr(args, "cache_database_seed", False)
        self.database_seed_volume = None
        self.database_seed_state = None
        self.database_seed_seconds = None
        self.preparation_seconds = None
        self.stop_preparation = threading.Event()
        self.retention_locks = []
        self.retained_count = 0
        self.output = args.output.resolve()
        self.output.mkdir(parents=True, exist_ok=True)
        self.selection_id = getattr(args, "selection_id", None)
        self.selected_ids = None
        if getattr(args, "fixed_sha", None):
            raw = (self.output / "fixed-selection.json").read_bytes()
            if hashlib.sha256(raw).hexdigest() != args.fixed_sha:
                raise ValueError("Invalid fixed selection")
            data = json.loads(raw)
            self.selected_ids = {test["code"] for test in data["tests"]}
            if not self.selected_ids or data["id"] != self.selection_id or data["source"] != "FULL_SELECTION":
                raise ValueError("Empty or unrelated fixed selection")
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
            assignments, regression_plan = plan_regression(REPOSITORY, args.workers, self.output.parent,
                                                          dynamic=self.dynamic_dispatch)
        else:
            assignments = [{"profile": profile, "suites": suites}
                           for profile, suites in WORKER_ASSIGNMENTS[args.workers]]
            regression_plan = None
        self.regression_plan = regression_plan
        self.dynamic_jobs = regression_plan.pop("jobs", []) if self.dynamic_dispatch else []
        for job in self.dynamic_jobs:
            job["state"] = "QUEUED"
        subnet_pool = getattr(args, "worker_subnet_pool", None)
        subnets = list(islice(subnet_pool.subnets(new_prefix=28), args.workers)) if subnet_pool else []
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
                "subnet": str(subnets[index - 1]) if subnets else None,
            })
            if self.dynamic_dispatch:
                self.workers[-1].update(jobs=[], jobResults=Counter())
        if regression_plan is not None:
            plan = {
                **regression_plan,
                "workers": [{"name": worker["name"], **assignment}
                            for worker, assignment in zip(self.workers, assignments, strict=True)],
            }
            if self.dynamic_dispatch:
                plan.update(dynamicDispatch=True, jobs=self.job_snapshots())
            write_json(self.output / "regression-plan.json", plan)

    def job_snapshots(self):
        jobs = [job.copy() for job in self.dynamic_jobs]
        for job in jobs:
            job.pop("suiteXml")
        return jobs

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
                        or bool(summary.get("dynamicDispatch")) != self.dynamic_dispatch
                        or summary["aut"] != self.manifest["aut"]
                        or summary.get("framework") != self.manifest.get("framework")):
                    continue
                durations.append(summary["elapsedSeconds"])
                for worker in summary["workers"]:
                    key = tuple(worker.get("testBlocks", worker["suites"]))
                    elapsed = worker.get("testSeconds")
                    if isinstance(elapsed, (float, int)) and len(history.setdefault(key, [])) < 5:
                        history[key].append(elapsed)
            except (OSError, ValueError, KeyError, TypeError):
                continue
        return ({key: statistics.median(values) for key, values in history.items() if values},
                statistics.median(durations[:5]) if durations else None)

    def check_cancel(self):
        if self.terminating or (self.output / "cancel.requested").exists():
            raise Cancelled("Run cancelled")
        if self.stop_preparation.is_set():
            raise PreparationAborted()
        if time.monotonic() - self.started > self.args.timeout:
            raise RuntimeError("Local run timed out")

    def snapshot(self, final=False):
        with self.snapshot_lock:
            try:
                self.write_snapshot(final)
            except PermissionError as failure:
                if final or getattr(failure, "winerror", None) not in (5, 32, 33):
                    raise
                print("Progress snapshot is locked; workers will continue", flush=True)

    def write_snapshot(self, final):
        workers = []
        eta = []
        dynamic_dispatch = getattr(self, "dynamic_dispatch", False)
        for worker in self.workers:
            progress = worker["progress"]
            elapsed = time.monotonic() - worker["testStart"] if worker.get("testStart") else None
            if worker["state"] == "TESTS" and not dynamic_dispatch:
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
                "preparationSeconds": worker.get("preparationSeconds"),
                "databaseSource": worker.get("databaseSource"),
                "databasePreparationSeconds": worker.get("databasePreparationSeconds"),
                "testSeconds": worker.get("testSeconds", round(elapsed, 1) if elapsed is not None else None),
            })
            if dynamic_dispatch:
                jobs = worker["jobs"][:]
                active = worker.get("activeJob")
                workers[-1].update(jobIds=[job["id"] for job in jobs], activeJob=active["id"] if active else None,
                                   testBlocks=[block for job in jobs for block in job["testBlocks"]],
                                   classDeclarations=sum(job["classDeclarations"] for job in jobs))
            elif "testBlocks" in worker:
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
            "startupConcurrency": self.startup_concurrency, "preparationSeconds": self.preparation_seconds,
            "restoreJobs": self.restore_jobs, "databaseSeedState": self.database_seed_state,
            "databaseSeedSeconds": self.database_seed_seconds,
            "activeWorkers": sum(w["state"] == "TESTS" for w in workers),
            "etaSeconds": eta_seconds,
            "aut": self.manifest["aut"], "framework": self.manifest.get("framework"),
            "workers": workers, "metrics": metrics,
            "error": self.error, "exitCode": self.exit_code, **counts,
        }
        if dynamic_dispatch:
            snapshot.update(dynamicDispatch=True, jobs=self.job_snapshots(),
                            queuedJobs=sum(job["state"] == "QUEUED" for job in self.dynamic_jobs))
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

    def create(self, worker, service, *options, env=None, command=(), start=True, network=None):
        self.check_cancel()
        container = f"{worker['base']}-{service}"
        if options and options[0].startswith("container:"):
            network, *flags = options
        else:
            network = network or worker["base"]
            flags = options if network == "none" else ("--network-alias", service, *options)
        docker("create", "--pull=never", "--name", container, "--network", network,
               "--label", f"erp.local.run={self.args.run_id}", *flags,
               *[item for key in (env or {}) for item in ("--env", key)],
               self.images[service], *command, env=env)
        worker["containers"][service] = container
        if start:
            self.check_cancel()
            docker("start", container)
        return container

    def volume(self, worker, kind, *options):
        self.check_cancel()
        name = f"{worker['base']}-{kind}"
        docker("volume", "create", "--label", f"erp.local.run={self.args.run_id}", *options, name)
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
        self.check_cancel()
        docker("cp", str(self.args.dump), f"{postgres}:/tmp/seed.dump", timeout=120)
        self.check_cancel()
        restore_mode = "--single-transaction" if self.restore_jobs == 1 else f"--jobs={self.restore_jobs}"
        restore = (
            f"pg_restore -l /tmp/seed.dump | {POSTGRES_SEED_TOC_FILTER} > /tmp/seed.list\n"
            "options=$(pg_restore --create --schema-only --no-owner --no-acl -f - /tmp/seed.dump "
            r"| sed -n 's/^CREATE DATABASE .* WITH \(.*\);$/\1/p' | head -1)" "\n"
            'test -n "$options"\n'
            'psql -X -v ON_ERROR_STOP=1 -U tk_local -d postgres -c "CREATE DATABASE tkdb WITH $options"\n'
            "pg_restore -U tk_local -d tkdb --no-owner --no-acl --exit-on-error "
            f"{restore_mode} --use-list=/tmp/seed.list /tmp/seed.dump\n"
            "rm /tmp/seed.dump /tmp/seed.list"
        )
        self.run_database_command(worker, "restore.log", "PostgreSQL restore", "exec", postgres, "sh", "-ec", restore)

    def run_database_command(self, worker, log_name, description, *command):
        with (worker["folder"] / log_name).open("wb") as log:
            process = subprocess.Popen(["docker", *command], stdout=log, stderr=subprocess.STDOUT)
        self.children.append(process)
        deadline = time.monotonic() + 600
        while process.poll() is None:
            self.check_cancel()
            if time.monotonic() > deadline:
                raise RuntimeError(f"{description} timed out for {worker['name']}")
            time.sleep(1)
        if process.returncode:
            raise RuntimeError(f"{description} failed for {worker['name']}, see {log_name}")

    @staticmethod
    def sql(worker, query):
        return docker("exec", worker["containers"]["postgres"], "psql", "-X", "-At",
                      "-v", "ON_ERROR_STOP=1", "-U", "tk_local", "-d", "tkdb", "-c", query)

    def verify_database_schema(self, worker):
        schema = self.sql(worker, "SELECT version FROM flyway_schema_history "
                          "WHERE success AND version IS NOT NULL ORDER BY installed_rank DESC LIMIT 1")
        if schema != str(self.manifest["schemaVersion"]):
            raise RuntimeError(f"Schema V{schema} differs from the manifest")

    def start_postgres(self, worker, volume, password, network=None):
        postgres = self.create(
            worker, "postgres", "-v", f"{volume}:/var/lib/postgresql/data", network=network,
            env={"POSTGRES_DB": "postgres", "POSTGRES_USER": "tk_local",
                 "POSTGRES_PASSWORD": password, "POSTGRES_INITDB_ARGS": POSTGRES_INITDB_ARGS},
        )
        self.wait("PostgreSQL", lambda: docker(
            "exec", postgres, "pg_isready", "-h", "127.0.0.1", "-U", "tk_local", "-d", "postgres"))
        return postgres

    @staticmethod
    def set_database_password(postgres, password):
        # Passwords passed here come from token_urlsafe and only contain URL-safe characters.
        value = "NULL" if password is None else f"'{password}'"
        docker("exec", "-i", postgres, "psql", "-X", "-v", "ON_ERROR_STOP=1",
               "-U", "tk_local", "-d", "postgres", input_text=f"ALTER ROLE tk_local PASSWORD {value};\n")

    def prepare_database_seed(self):
        started = time.monotonic()
        key = hashlib.sha256(json.dumps([
            POSTGRES_SEED_FORMAT_VERSION, self.manifest["seedSha256"],
            self.manifest["schemaVersion"], self.images["postgres"],
            POSTGRES_INITDB_ARGS, POSTGRES_SEED_TOC_FILTER,
        ]).encode()).hexdigest()
        record = resources.ROOT / "seeds" / (key + ".json")
        record.parent.mkdir(parents=True, exist_ok=True)
        try:
            with resources.gate("seed-" + key, timeout=660):
                self.check_cancel()
                previous = resources.read(record, {})
                owner = previous.get("resourceRunId")
                volume = f"erp-pilot-{owner}-db-seed-pg"
                if owner and canonical_uuid(owner) and self.seed_available(volume, owner, key):
                    self.database_seed_volume = volume
                    self.database_seed_state = "CACHE_HIT"
                else:
                    self.database_seed_state = "BUILDING"
                    self.snapshot()
                    self.database_seed_volume = self.build_database_seed(key, record)
                    self.database_seed_state = "CACHE_BUILT"
                    owner = self.args.run_id
                resources.write(record, {"resourceRunId": owner, "lastUsed": time.time()})
                resources.write(resources.ROOT / "seed-use" / (owner + ".json"),
                                {"key": key, "lastUsed": time.time()})
        except Exception:
            self.database_seed_state = "CACHE_ERROR"
            raise
        finally:
            self.database_seed_seconds = round(time.monotonic() - started, 1)

    def seed_available(self, volume, owner, key):
        candidates = docker("volume", "ls", "--filter", f"label=erp.local.seed={key}",
                            "--filter", f"label=erp.local.run={owner}", "--format", "{{.Name}}")
        if volume not in candidates.splitlines():
            return False
        # Read-only probe. A failed engine call is not evidence of data corruption.
        probe = docker("run", "--rm", "--pull=never", "--network", "none", "--read-only",
                       "--mount", f"type=volume,src={volume},dst=/seed,readonly,volume-nocopy",
                       "--entrypoint", "sh", self.images["postgres"], "-c",
                       "test -s /seed/PG_VERSION && test -d /seed/base && "
                       "LC_ALL=C pg_controldata /seed 2>/dev/null | grep -q 'shut down$' && echo ready || echo invalid")
        return probe.strip() == "ready"

    def build_database_seed(self, key, record):
        folder = self.output / "database-seed"
        folder.mkdir()
        seed = {"name": "database-seed", "base": f"erp-pilot-{self.args.run_id}-db-seed", "folder": folder,
                "containers": {}, "volumes": []}
        try:
            volume = self.volume(seed, "pg", "--label", f"erp.local.seed={key}")
            postgres = self.start_postgres(seed, volume, secrets.token_urlsafe(24), network="none")
            self.restore(seed, postgres)
            self.verify_database_schema(seed)
            self.check_cancel()
            self.set_database_password(postgres, None)
            docker("stop", "--time", "30", postgres)
            if docker("inspect", "--format", "{{.State.ExitCode}}", postgres) != "0":
                raise RuntimeError("The database seed did not shut down cleanly")
            docker("rm", "-v", postgres)
            seed["containers"].clear()
            write_json(record, {"resourceRunId": self.args.run_id})
            return volume
        except Exception:
            resources = [("rm", "-fv", name) for name in seed["containers"].values()]
            resources.extend(("volume", "rm", name) for name in seed["volumes"])
            for command in resources:
                try:
                    docker(*command, timeout=30)
                except (RuntimeError, OSError, subprocess.TimeoutExpired) as failure:
                    print(f"Database seed cleanup failed: {failure}", flush=True)
            raise

    def copy_database_seed(self, worker, volume):
        self.check_cancel()
        container = f"{worker['base']}-pg-copy"
        docker("create", "--pull=never", "--name", container, "--network", "none",
               "--label", f"erp.local.run={self.args.run_id}",
               "--mount", f"type=volume,src={self.database_seed_volume},dst=/seed,readonly,volume-nocopy",
               "--mount", f"type=volume,src={volume},dst=/var/lib/postgresql/data,volume-nocopy",
               "--entrypoint", "sh", self.images["postgres"], "-ec",
               "test -s /seed/PG_VERSION && cp -a --reflink=auto /seed/. /var/lib/postgresql/data/")
        worker["containers"]["pg-copy"] = container
        self.check_cancel()
        self.run_database_command(worker, "database-copy.log", "PostgreSQL seed copy", "start", "--attach", container)
        if docker("inspect", "--format", "{{.State.ExitCode}}", container) != "0":
            raise RuntimeError(f"Database seed copy failed for {worker['name']}")
        docker("rm", "-v", container)
        del worker["containers"]["pg-copy"]

    def create_test_container(self, worker, anchor=None):
        mount = (f"type=volume,source={self.args.volume},target=/artifacts,"
                 f"volume-subpath={self.args.run_id}/{worker['name']}"
                 if self.args.volume else f"type=bind,source={worker['folder']},target=/artifacts")
        network = (f"container:{anchor}",) if anchor else ()
        return self.create(worker, "tests", *network, "--shm-size=512m", "--mount", mount,
                           "--entrypoint", "sleep", command=("infinity",))

    def prepare(self, worker):
        use_seed = self.database_seed_volume is not None
        worker["state"] = "COPY_DATABASE" if use_seed else "RESTORE_DATABASE"
        worker["databaseSource"] = "CACHE" if use_seed else "DUMP"
        self.snapshot()
        self.check_cancel()
        subnet = ("--subnet", worker["subnet"]) if worker["subnet"] else ()
        docker("network", "create", "--internal", *subnet, "--label", f"erp.local.run={self.args.run_id}", worker["base"])
        worker["network"] = True
        db_password, admin_password, client_secret = (secrets.token_urlsafe(24) for _ in range(3))
        database_started = time.monotonic()
        volume = self.volume(worker, "pg")
        if use_seed:
            self.copy_database_seed(worker, volume)
        postgres = self.start_postgres(worker, volume, db_password)
        if use_seed:
            self.set_database_password(postgres, db_password)
        else:
            self.restore(worker, postgres)
        self.check_cancel()
        self.verify_database_schema(worker)
        worker["databasePreparationSeconds"] = round(time.monotonic() - database_started, 1)
        worker["state"] = "START_ERP"
        self.snapshot()
        realm = read_json(self.args.realm)
        allow_nameless_worker_profiles(realm)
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
            env={"KC_HOSTNAME": KEYCLOAK, "KC_HTTP_ENABLED": "true",
                 "JAVA_OPTS_KC_HEAP": LOCAL_KEYCLOAK_HEAP, "JAVA_OPTS_APPEND": "-XX:ActiveProcessorCount=2"},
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
        self.check_cancel()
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
                 "TZ": "UTC", "TIME_ZONE": "Europe/Kyiv", "JAVA_TOOL_OPTIONS": LOCAL_BACKEND_JAVA_OPTIONS},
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
        worker["databaseSource"] = "RETAINED"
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
        for worker in self.workers:
            self.check_cancel()
            # The first token can expire while other stacks finish preparing.
            self.refresh_token(worker)
        marker = "qa" + secrets.token_hex(5)
        endpoint = f"{BACKEND}/api/v1/measurement-unit"

        def check(worker, expected):
            self.check_cancel()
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

    def launch(self, worker, suite, index, suite_file=None):
        self.check_cancel()
        destination = "/artifacts"
        worker.setdefault("testStart", time.monotonic())
        worker["state"] = "TESTS"
        exec_options = []
        if self.suite_name == "regression":
            exec_options = ["--env", f"JAVA_TOOL_OPTIONS={REGRESSION_JAVA_OPTIONS}",
                            "--env", f"MAVEN_OPTS={REGRESSION_MAVEN_OPTIONS}"]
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
        if self.selection_id:
            args.extend([f"-Drunner.discovery.id={self.selection_id}", f"-Dtcm.project.id={self.args.project_id}"])
        if self.selected_ids:
            original = (Path(suite_file or worker.get("suiteFile")).name
                        if suite_file or worker.get("suiteFile") else None)
            source = f"{destination}/{original}" if original else f"src/test/resources/suites/{suite}.xml"
            codes = worker["folder"] / "fixed-ids.json"
            codes.write_text(json.dumps(sorted(self.selected_ids)), encoding="utf-8")
            args.extend(["-Dsuite.failIfNoTests=false", f"-Drunner.fixed.source={source}", f"-Drunner.fixed.ids={destination}/{codes.name}"])
            suite_file = worker["folder"] / "fixed.xml"
            suite_file.write_text('<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">\n'
                                  '<suite name="Fixed worker"><listeners>'
                                  '<listener class-name="com.erp.listeners.FixedWorkerListener"/>'
                                  '<listener class-name="com.erp.listeners.RunProgressListener"/>'
                                  '<listener class-name="com.erp.listeners.TestCaseIdListener"/>'
                                  '<listener class-name="com.erp.listeners.TcmReportListener"/>'
                                  '</listeners></suite>', encoding="utf-8")
        if worker["profile"] == "api-only":
            args.append("-Dauth.browser.disabled=true")
        suite_file = suite_file or worker.get("suiteFile")
        if suite_file:
            args.append(f"-Dtest.suite.xmlFile={destination}/{Path(suite_file).name}")
        with (worker["folder"] / "maven.log").open("ab") as log:
            process = subprocess.Popen(args, stdout=log, stderr=subprocess.STDOUT)
        self.children.append(process)
        worker["testProcess"] = process
        return process

    def refresh(self, worker):
        if "jobResults" in worker:
            active = worker.get("activeJob")
            live = {}
            if active:
                try:
                    worker["liveJobProgress"] = read_json(worker["folder"] / f"progress-{active['invocation']}.json")
                except (OSError, ValueError):
                    pass  # Keep the last readable progress while the listener replaces its file.
                live = worker.get("liveJobProgress", {})
            progress = {key: worker["jobResults"][key] + live.get(key, 0) for key in REGRESSION_COUNTS}
            progress.update({key: live.get(key) for key in ("currentTest", "currentTestCaseId")})
            worker["progress"] = progress
            return
        snapshots = [read_json(file) for file in sorted(worker["folder"].glob("progress-*.json"))]
        if snapshots:
            progress = {key: sum(item.get(key, 0) for item in snapshots) for key in STATES}
            progress.update({key: snapshots[-1].get(key) for key in ("currentTest", "currentTestCaseId")})
            worker["progress"] = progress
        if "regressionResults" in worker:
            worker["progress"].update(worker["regressionResults"])

    def metrics(self):
        try:
            if MEMINFO.is_file():
                memory = MEMINFO.read_text(encoding="ascii")
            else:
                postgres = next((worker["containers"].get("postgres") for worker in self.workers
                                 if "postgres" in worker["containers"]), None)
                if postgres is None:
                    return None
                memory = docker("exec", postgres, "cat", "/proc/meminfo", timeout=5)
            mem = {key: int(value) * 1024 for key, value in re.findall(
                r"^(MemAvailable|SwapTotal|SwapFree):\s*(\d+)\s*kB$", memory, re.MULTILINE)}
            self.samples.append({"at": now(), "availableBytes": mem["MemAvailable"],
                                 "usedSwapBytes": mem["SwapTotal"] - mem["SwapFree"], "containers": []})
            del self.samples[:-120]
        except (OSError, RuntimeError, subprocess.TimeoutExpired, KeyError, ValueError):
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
        if self.dynamic_dispatch:
            self.dynamic_tests()
            return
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
                if code == 0 and not worker["progress"].get("completed") and not self.selected_ids:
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

    def launch_dynamic_job(self, worker, job):
        self.check_cancel()
        index = len(worker["jobs"]) + 1
        suite_file = worker["folder"] / f"regression-job-{job['id']}.xml"
        suite_file.write_text(job["suiteXml"], encoding="utf-8")
        job.update(state="TESTS", worker=worker["name"], invocation=index,
                   suiteFile=suite_file.relative_to(self.output).as_posix())
        worker["jobs"].append(job)
        worker["activeJob"] = job
        return self.launch(worker, "regression", index, suite_file)

    def save_dynamic_result(self, worker, job):
        try:
            report = self.read_regression_results(worker, job["invocation"])
        except (KeyError, OSError, ValueError, etree.ParseError):
            job.update(reportAvailable=False, partialProgress={key: value for key, value in
                        worker.get("liveJobProgress", {}).items() if key in STATES})
            return None
        worker["jobResults"].update(report)
        job.update(reportAvailable=True, **report)
        return report

    def finish_dynamic_job(self, worker, process_code):
        job = worker.pop("activeJob")
        report = self.save_dynamic_result(worker, job)
        if report is None or (not report["completed"] and not getattr(self, "selected_ids", None)) or (process_code and not
                (report["failed"] or report["configurationFailures"])):
            job.update(state="INFRA_ERROR", exitCode=process_code or 1,
                       error="Maven exited without a valid result; see maven.log")
            worker["retired"] = True
        elif report["configurationFailures"]:
            job.update(state="INFRA_ERROR", exitCode=process_code or 1,
                       error="TestNG setup or teardown failed; see the Surefire report")
        elif report["failed"]:
            job.update(state="FAILED", exitCode=process_code or 1)
        else:
            job.update(state="COMPLETED", exitCode=0)
        worker.pop("liveJobProgress", None)
        worker["state"] = "READY"
        self.refresh(worker)

    def dynamic_tests(self):
        processes = {}
        finished = {None}
        while True:
            self.check_cancel()
            for worker in self.workers:
                if worker["name"] in processes or worker.get("retired"):
                    continue
                job = next((job for job in self.dynamic_jobs
                            if job["state"] == "QUEUED" and job.get("afterJob") in finished), None)
                if job is None:
                    continue
                try:
                    processes[worker["name"]] = self.launch_dynamic_job(worker, job)
                except OSError as failure:
                    worker["error"] = str(failure)
                    if job["state"] != "QUEUED":
                        job.update(state="INFRA_ERROR", exitCode=1, error=worker["error"])
                        finished.add(job["id"])
                    worker.pop("activeJob", None)
                    worker["retired"] = True
            if not processes:
                break
            had_completion = False
            for worker in self.workers:
                process = processes.get(worker["name"])
                if process is None:
                    continue
                self.refresh(worker)
                code = process.poll()
                if code is not None:
                    finished.add(worker["activeJob"]["id"])
                    self.finish_dynamic_job(worker, code)
                    del processes[worker["name"]]
                    had_completion = True
            self.snapshot()
            if not had_completion:
                time.sleep(2)

        for worker in self.workers:
            broken = next((job for job in worker["jobs"] if job["state"] == "INFRA_ERROR"), None)
            failed = any(job["state"] == "FAILED" for job in worker["jobs"])
            infra = bool(broken) or worker.get("retired", False)
            worker["exitCode"] = int(infra or failed)
            worker["state"] = "INFRA_ERROR" if infra else ("FAILED" if failed else "COMPLETED")
            if broken:
                worker["error"] = broken["error"]
            if "testStart" in worker:
                worker["testSeconds"] = round(time.monotonic() - worker["testStart"], 1)
        queued = sum(job["state"] == "QUEUED" for job in self.dynamic_jobs)
        if queued:
            raise RuntimeError(f"No healthy worker is available for {queued} regression jobs")

    def finalize_dynamic_jobs(self):
        state = "CANCELLED" if self.exit_code == 130 else "ABORTED"
        for worker in self.workers:
            if worker.get("activeJob"):
                self.refresh(worker)
                job = worker.pop("activeJob")
                self.save_dynamic_result(worker, job)
                worker.pop("liveJobProgress", None)
                self.refresh(worker)
        for job in self.dynamic_jobs:
            if job["state"] in ("QUEUED", "TESTS"):
                job["state"] = state

    @staticmethod
    def read_regression_results(worker, index=1):
        root = etree.parse(worker["folder"] / f"surefire-{index}" / "testng-results.xml").getroot()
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
        if getattr(self, "selection_id", None) and self.exit_code != 130:
            expected = {}
            for worker in self.workers:
                parts = ["regression"] * len(worker["jobs"]) if self.dynamic_dispatch else worker["suites"]
                for index, name in enumerate(parts, 1):
                    expected[worker["folder"] / f"suite-manifest-{index}.json"] = name
            if self.dynamic_dispatch and len(expected) != len(self.dynamic_jobs):
                raise ValueError("Not all regression jobs were dispatched")
            merge_discovery(self.output, self.args.run_id, self.selection_id, self.args.project_id,
                            self.suite_name, expected, self.selected_ids)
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

    def prepare_worker(self, worker):
        started = time.monotonic()
        try:
            self.check_cancel()
            if "retained" in worker:
                self.attach(worker, worker["retained"])
            else:
                self.prepare(worker)
        except PreparationAborted:
            pass
        except Cancelled:
            self.stop_preparation.set()
            raise
        except Exception as failure:
            worker["state"], worker["error"] = "INFRA_ERROR", str(failure)
            self.stop_preparation.set()
            raise
        finally:
            if worker["state"] != "QUEUED":
                worker["preparationSeconds"] = round(time.monotonic() - started, 1)

    def prepare_workers(self):
        started = time.monotonic()
        try:
            # Leave the pool only after active tasks stop mutating their Docker resources.
            with ThreadPoolExecutor(max_workers=self.startup_concurrency) as executor:
                futures = [executor.submit(self.prepare_worker, worker) for worker in self.workers]
                for future in as_completed(futures):
                    future.result()
        finally:
            self.preparation_seconds = round(time.monotonic() - started, 1)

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
            if self.cache_database_seed and len(retained) < len(self.workers):
                self.prepare_database_seed()
            self.prepare_workers()
            self.check_cancel()
            self.verify_isolation()
            for worker in self.workers:
                worker.pop("tokenGrant", None)
                worker.pop("token", None)
            self.tests()
            self.check_cancel()
            self.exit_code = 0 if all(w["exitCode"] == 0 for w in self.workers) else 1
            broken = [w["name"] for w in self.workers if w["state"] == "INFRA_ERROR"]
            if broken:
                failure_kind = "Regression job failure" if self.dynamic_dispatch else "TestNG configuration failure"
                self.error = failure_kind + " in " + ", ".join(broken)
                if not any(w["progress"].get("passed") or w["progress"].get("failed") for w in self.workers):
                    self.exit_code = -1
        except Cancelled as failure:
            self.error, self.exit_code = str(failure), 130
        except Exception as failure:
            self.error, self.exit_code = str(failure), -1
        finally:
            self.phase = "COLLECT"
            try:
                self.snapshot()
            except OSError as failure:
                self.error = f"{self.error or 'Run finished'}. Could not update progress: {failure}"
            self.stop_metrics.set()
            sampler.join()
            try:
                self.cleanup(preserve=bool(
                    (self.keep_workers_on_cancel and self.exit_code == 130)
                    or (self.exit_code not in (0, 130) and resources.settings()["enabled"])
                    or ("run:" + self.args.run_id in resources.settings()["pins"])))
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
                if self.dynamic_dispatch:
                    self.finalize_dynamic_jobs()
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
    parser.add_argument("--selection-id")
    parser.add_argument("--project-id", type=int)
    parser.add_argument("--fixed-sha")
    parser.add_argument("--run-id", default=str(uuid.uuid4()))
    parser.add_argument("--workers", type=int, choices=sorted(WORKER_ASSIGNMENTS), default=2)
    parser.add_argument("--startup-workers", type=int,
                        default=os.environ.get("ERP_LOCAL_PARALLEL_STARTUP_WORKERS", "2"),
                        help="Maximum number of stacks starting at once (1-5, default: 2)")
    parser.add_argument("--cache-db-seed", dest="cache_database_seed", action="store_true",
                        help="Restore the dump once and copy the resulting PostgreSQL data into each worker volume")
    parser.add_argument("--restore-jobs", type=int, choices=(1, 2, 3, 4), default=1,
                        help="Parallel pg_restore jobs for each logical restore (default: 1)")
    parser.add_argument("--worker-subnet-pool", type=ipaddress.IPv4Network,
                        help="Optional IPv4 network split into one /28 per new worker")
    parser.add_argument("--suite", choices=("pilot", "regression"), default="pilot")
    parser.add_argument("--dynamic-dispatch", action="store_true",
                        help="Give idle regression workers the next pending TestNG job")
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
    if not 1 <= args.startup_workers <= max(WORKER_ASSIGNMENTS):
        parser.error("--startup-workers must be between 1 and 5")
    if args.worker_subnet_pool is not None and args.worker_subnet_pool.num_addresses < 16 * args.workers:
        parser.error("--worker-subnet-pool needs an IPv4 range with one /28 per worker")
    if args.timeout is None:
        args.timeout = 14400 if args.suite == "regression" else 1800
    if not canonical_uuid(args.run_id):
        parser.error("--run-id must be a canonical UUID")
    if args.dynamic_dispatch and args.suite != "regression":
        parser.error("--dynamic-dispatch requires --suite regression")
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
    return resources.managed_run(run)


if __name__ == "__main__":
    raise SystemExit(main())
