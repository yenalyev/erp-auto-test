"""Inventory of local ERP runs. Never infer ownership from a name alone."""
from collections import defaultdict
from contextlib import contextmanager
from datetime import datetime
from pathlib import Path
import json
import os
import re
import subprocess
import sys
import time
import uuid

ROOT = Path(os.getenv("ERP_RESOURCE_DIR") or Path.home() / ".erp-local-resources")
UUID = r"[0-9a-f]{8}(?:-[0-9a-f]{4}){3}-[0-9a-f]{12}"
OWNER = "erp.local.run"
SEED = "erp.local.seed"
GIB = 1024 ** 3
DEFAULTS = dict(enabled=False, abandonedHours=24, retainedDays=7,
                seedDays=7, copies=2, versions=3, cacheDays=7, cacheGiB=10,
                warnGiB=50, cleanupGiB=30, stopGiB=15, intervalHours=6, dailyHour=3,
                pins=[])


def read(path, default=None):
    try:
        return json.loads(path.read_text(encoding="utf8"))
    except FileNotFoundError:
        return default


def write(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)
    tmp = path.with_suffix("." + uuid.uuid4().hex + ".tmp")
    tmp.write_text(json.dumps(data, ensure_ascii=False), encoding="utf8")
    os.replace(tmp, path)


@contextmanager
def gate(name="inventory", timeout=30):
    # mkdir is atomic across the Windows checkout and the Runner bind mount.
    ROOT.mkdir(parents=True, exist_ok=True)
    lock = ROOT / (name + ".lock")
    end = time.monotonic() + timeout
    while True:
        try:
            lock.mkdir()
            break
        except FileExistsError:
            if time.monotonic() >= end:
                raise RuntimeError("ERP resource lock busy: " + name)
            time.sleep(.25)
    try:
        yield
    finally:
        lock.rmdir()


def docker(*args, timeout=90):
    result = subprocess.run(["docker", *args], timeout=timeout, capture_output=True,
                            encoding="utf8", errors="replace")
    if result.returncode:
        raise RuntimeError("Docker command failed: " + " ".join(args[:2]))
    return result.stdout.strip()


def inspect(kind, names):
    for i in range(0, len(names), 25):
        yield from json.loads(docker(kind, "inspect", *names[i:i+25]))


def epoch(date):
    return datetime.fromisoformat(date.replace("Z", "+00:00")).timestamp()


def size(value):
    m = re.fullmatch(r"([\d.]+)([kMGT]?)B", value)
    return int(float(m[1]) * 1000 ** ["", "k", "M", "G", "T"].index(m[2])) if m else 0


def sizes():
    # Only aggregate metadata, never walk inside a database volume.
    totals = {}
    section = ""
    for line in docker("system", "df", "-v", timeout=150).splitlines():
        if "space usage:" in line or line.startswith("Build cache"):
            section = line.split()[0]
        fields = line.split()
        if len(fields) == 3 and section == "Local" and fields[1].isdigit():
            totals[fields[0]] = size(fields[2])
        if section == "Images" and len(fields) >= 7 and fields[-1].isdigit():
            totals[fields[2]] = size(fields[-2])
    for row in docker("ps", "-as", "--format", "{{.Names}} {{.Size}}").splitlines():
        fields = row.split()
        if len(fields) > 1:
            totals[fields[0]] = size(fields[1])
    return totals


def inventory():
    # A short-lived, unrelated container can vanish between ls and inspect.
    try:
        return _inventory()
    except RuntimeError:
        time.sleep(.25)
        return _inventory()


def _inventory():
    groups = {}
    users = defaultdict(set)
    images = set()
    denied = set()
    for kind in ("container", "network", "volume"):
        names = docker(kind, "ls", "-aq" if kind == "container" else "-q",
                       *(["--filter", "label=" + OWNER] if kind != "container" else [])).splitlines()
        for obj in inspect(kind, names):
            name = obj["Name"].lstrip("/")
            if kind == "container":
                images.add(obj["Image"])
                for mount in obj["Mounts"]:
                    if mount["Type"] == "volume":
                        users[mount["Name"]].add(name)
            labels = (obj["Config"] if kind == "container" else obj).get("Labels") or {}
            owner = labels.get(OWNER, "")
            if not re.fullmatch(UUID, owner):
                continue
            base = "erp-pilot-" + owner + "-"
            seed = labels.get(SEED)
            if seed is not None:
                if kind != "volume" or not re.fullmatch("[a-f0-9]{64}", seed) or name != base+"db-seed-pg":
                    denied.add(owner)
                    continue
                key = "seed:" + owner
            else:
                suffix = {"container": "-(postgres|backend|frontend|tests|keycloak|pg-copy)",
                          "network": "", "volume": "-(pg|kc|files)"}[kind]
                if not re.fullmatch(base + "[1-9][0-9]*" + suffix, name):
                    denied.add(owner)
                    continue
                key = "run:" + owner
            group = groups.setdefault(key, dict(id=key, owner=owner, seed=seed, members=[],
                                                busy=False, created=0))
            if kind == "container":
                group["busy"] |= obj["State"]["Status"] not in ("exited", "created")
            elif kind == "network":
                group["busy"] |= bool(obj.get("Containers")) or not obj.get("Internal")
            else:
                group["busy"] |= obj["Driver"] != "local" or bool(obj.get("Options"))
            created = obj["CreatedAt" if kind == "volume" else "Created"]
            group["created"] = max(group["created"], epoch(created))
            group["members"].append((kind, name, obj.get("Id", name), created))
    for group in groups.values():
        group["members"].sort()
        owned = {n for kind,n,_,_ in group["members"] if kind == "container"}
        group["busy"] |= group["owner"] in denied or any(
            users[n] - owned for kind,n,_,_ in group["members"] if kind == "volume")
    return groups, images

def settings():
    policy = DEFAULTS | read(ROOT / "policy.json", {})
    policy.pop("failedHours", None)  # Legacy V48 policy files.
    return policy


def state_file(owner):
    if not re.fullmatch(UUID, owner):
        raise ValueError("Invalid resource owner")
    return ROOT / "runs" / (owner + ".json")


def live(now):
    return any(r.get("state") == "active" and now-r["lastUsed"] < 86400
               for r in (read(p) for p in (ROOT / "runs").glob("*.json")))


def pending_finish():
    """Include direct CLI runs and older checkouts that never enter runner_runs."""
    last = None
    for path in (ROOT / "runs").glob("*.json"):
        if not re.fullmatch(UUID, path.stem):
            continue
        record = read(path, {})
        if record.get("state") in ("success", "failed", "retained", "abandoned"):
            finished = (record["lastUsed"], path.stem)
            if last is None or finished > last:
                last = finished
    if last is None:
        return None
    marker = dict(lastUsed=last[0], owner=last[1])
    return marker if marker != read(ROOT / "finish-cleanup.json") else None


def managed_run(run):
    import threading
    owner = run.args.run_id
    state = state_file(owner)
    sources = {run.reuse_workers_from} if run.reuse_workers_from else set()
    if sources:
        for entry in read(run.output.parent / run.reuse_workers_from / "retained-workers.json", {}).get("workers", []):
            sources.add(entry["resourceRunId"])
    with gate(timeout=240):
        if state.exists():
            raise RuntimeError("Duplicate local run id")
        check_space(run.suite_name)
        write(state, dict(state="active", lastUsed=time.time()))
    stop = threading.Event()

    def heartbeat():
        while not stop.wait(60):
            write(state, dict(state="active", lastUsed=time.time()))

    beat = threading.Thread(target=heartbeat, daemon=True)
    beat.start()
    status = "abandoned"
    try:
        code = run.execute()
        status = ("success" if code == 0 else "retained" if code == 130 and
                  run.keep_workers_on_cancel else "failed")
        return code
    finally:
        stop.set()
        beat.join()
        with gate(timeout=240):
            for source in sources:
                path = state_file(source)
                previous = read(path)
                if previous and previous["state"] != "active":
                    write(path, previous | dict(lastUsed=time.time()))
            images = list(getattr(run, "images", {}).values())
            write(state, dict(state=status, lastUsed=time.time(), images=images))
        # The Runner has its own queue-aware scheduler. A direct invocation
        # must also work without it. Never nest the inventory lock or change
        # the test result when maintenance fails.
        if not os.getenv("ERP_IN_RUNNER"):
            try:
                result = maintain(dict(action="finished", actor="Local CLI"))
                if result.get("errors"):
                    print("ERP cleanup incomplete; see maintenance history", file=sys.stderr)
            except Exception as error:
                print(f"ERP cleanup deferred: {error}", file=sys.stderr)


def classify(groups, policy, now):
    seeds = []
    failures = []
    for item in groups.values():
        owner = item["owner"]
        seed = item["seed"]
        info = (read(ROOT / "seed-use" / (owner + ".json"), {}) if seed
                else read(state_file(owner), {}))
        last = max(item["created"], info.get("lastUsed", 0))
        age = now-last
        state = info.get("state", "unknown")
        item.update(lastUsed=int(last), eligible=False, pinned=item["id"] in policy["pins"])
        if item["busy"]:
            reason = "busy"
        elif item["pinned"]:
            reason = "pinned"
        elif seed:
            reason = "seed"
            current = read(ROOT / "seeds" / (seed + ".json"), {})
            if info.get("key") != seed:
                reason = "unknown"
            elif (ROOT / ("seed-" + seed + ".lock")).exists():
                reason = "busy"
            elif current.get("resourceRunId") != owner:
                reason = "duplicate" if any(other["seed"] == seed and
                        other["owner"] == current.get("resourceRunId") for other in groups.values()) else "unknown"
                item["eligible"] = reason == "duplicate"
            else:
                seeds.append(item)
                item["eligible"] = age >= policy["seedDays"] * 86400
        elif state == "failed":
            reason = "failed"
            failures.append((last, item["id"]))
        else:
            reason = state
            expiry = {"success": 0,
                      "retained": policy["retainedDays"]*86400,
                      "abandoned": policy["abandonedHours"]*3600}
            if state == "active" and age >= max(24, policy["abandonedHours"])*3600:
                reason = "abandoned"
            if reason in expiry:
                item["eligible"] = age >= expiry[reason]
        item["reason"] = reason
    # Keep one complete diagnostic environment. Pinned and busy runs never rotate.
    for _, key in sorted(failures, reverse=True)[1:]:
        groups[key].update(eligible=True, reason="excess")
    for old in sorted(seeds, key=lambda x: x["lastUsed"], reverse=True)[policy["copies"]:]:
        old.update(eligible=True, reason="excess")


def remove_environment(item):
    # Re-read identities and consumers under the same gate as run admission.
    current = inventory()[0].get(item["id"])
    if not current or current["busy"] or current["members"] != item["members"]:
        raise RuntimeError("Resource changed")
    for kind in ("container", "network", "volume"):
        ids = [identity for k, _, identity, _ in current["members"] if k == kind]
        if ids:
            docker(kind, "rm", *ids)

REPOS = {"erp-auto-test": r"(?:ui\d+[\w.-]*|dec\d+[\w.-]*|verify\d+|targeted-[\w.-]+|local-[\w.-]+|resource-[\w.-]+)",
         "erp-local-aut-backend": r"[0-9a-f]{40}", "erp-local-aut-frontend": r"[0-9a-f]{40}",
         "erp-local-pilot-ui": r"(?:local-)?[0-9a-f]{40}", "tcm-local-tcm": r"before-\d{8}-\d{6}"}


def image_groups(policy, used, now):
    protected = set(used)
    for p in (ROOT / "runs").glob("*.json"):
        state = read(p)
        if (state["state"] == "active" or now-state["lastUsed"] < 86400*policy["retainedDays"]
                or "run:" + p.stem in policy["pins"]):
            protected.update(state.get("images", []))
    manifest = os.getenv("RUNNER_LOCAL_PARALLEL_MANIFEST", "/var/runner/local-aut/manifest.json")
    if Path(manifest).is_file():
        protected.update(re.findall(r"sha256:[0-9a-f]{64}", Path(manifest).read_text(encoding="utf8")))
    ids = sorted(set(docker("image", "ls", "-q", "--no-trunc").splitlines()))
    by_repo = defaultdict(list)
    for img in inspect("image", ids):
        tags = img.get("RepoTags") or []
        if not tags:
            continue
        repo = tags[0].split(":")[0]
        if repo not in REPOS or not all(re.fullmatch(repo + ":" + REPOS[repo], t) for t in tags):
            continue
        stamp = epoch(img["Created"])
        key = "image:" + img["Id"].split(":")[1]
        by_repo[repo].append(dict(id=key, owner=repo, created=stamp, lastUsed=int(stamp),
                                  members=[("image", t, img["Id"], img["Created"]) for t in sorted(tags)],
                                  pinned=key in policy["pins"], busy=img["Id"] in protected))
    result = {}
    for repo, items in by_repo.items():
        def order(item):
            return max(m[1] for m in item["members"]) if repo == "tcm-local-tcm" else item["created"]
        for i, item in enumerate(sorted(items, key=order, reverse=True)):
            reason = ("pinned" if item["pinned"] else "busy" if item["busy"] else
                      "recent" if i < policy["versions"] else "old")
            result[item["id"]] = item | dict(reason=reason, eligible=reason == "old")
    return result


def remove_image(item):
    _, used = inventory()
    current = image_groups(settings(), used, time.time()).get(item["id"])
    if not current or not current["eligible"] or item["members"] != current["members"]:
        raise RuntimeError("Image changed")
    docker("image", "rm", "--no-prune", *(m[1] for m in current["members"]))


def prune_builder(policy):
    # The default builder may contain unrelated projects.
    builders = docker("buildx", "ls", "--format", "{{.Name}}").splitlines()
    if "erp-local" not in builders:
        return None
    flag = "--max-used-space" if "--max-used-space" in docker("buildx", "prune", "--help") else "--keep-storage"
    result = docker("buildx", "prune", "--builder", "erp-local", "--force",
                    "--filter", "until=" + str(policy["cacheDays"]*24) + "h",
                    flag, str(policy["cacheGiB"]) + "gb", timeout=150)
    return size(result.split()[-1]) if result else 0

LIMITS = dict(abandonedHours=720, retainedDays=365, seedDays=365,
              copies=20, versions=40, cacheDays=365, cacheGiB=1024, warnGiB=10000,
              cleanupGiB=9999, stopGiB=9998, intervalHours=168, dailyHour=23)


def validate(policy):
    if set(policy) != set(DEFAULTS) or type(policy["enabled"]) != bool:
        raise ValueError("Invalid settings")
    for field, high in LIMITS.items():
        if type(policy[field]) != int or not int(field != "dailyHour") <= policy[field] <= high:
            raise ValueError("Invalid setting: " + field)
    if not policy["warnGiB"] > policy["cleanupGiB"] > policy["stopGiB"]:
        raise ValueError("Disk thresholds out of order")
    if not isinstance(policy["pins"], list) or not all(re.fullmatch(
            "(?:(?:run|seed):" + UUID + "|image:[a-f0-9]{64})", pin) for pin in policy["pins"]):
        raise ValueError("Invalid pin")
    return policy


def scan(policy, full, *, finished=False):
    now = time.time()
    groups, used = inventory()
    classify(groups, policy, now)
    if finished:
        # Leave seeds, explicitly retained workers and other maintenance to
        # their own schedule. Avoid an expensive system df when nothing rotated.
        groups = {k: v for k, v in groups.items() if k.startswith("run:") and
                  v["eligible"] and v["reason"] in ("excess", "success")}
    if full:
        groups.update(image_groups(policy, used, now))
    costs = sizes() if groups else {}
    active = live(now)
    for key, item in groups.items():
        if active:
            item.update(eligible=False, reason="active")
        item["name"] = item["members"][0][1] if not key.startswith("run:") else item["owner"]
        item["count"] = len(item["members"])
        item["bytes"] = (costs.get(key[6:18], 0) if key.startswith("image:") else
                         sum(costs.get(m[1], 0) for m in item["members"]))
    return groups


def preview_id(groups, policy):
    import hashlib
    data = {k: (v["members"], v["eligible"]) for k, v in groups.items()}
    return hashlib.sha256(json.dumps([data, policy], sort_keys=True).encode()).hexdigest()


def journal(event):
    write(ROOT / "events" / (event["eventId"]+".json"), event)


def maintain(request):
    action = request["action"]
    with gate(timeout=180):
        policy = validate(settings())
        if action == "configure":
            incoming = dict(request["policy"])
            incoming.pop("failedHours", None)
            policy = validate(incoming)
            write(ROOT / "policy.json", policy)
            return dict(policy=policy)
        if action == "preflight":
            check_space("regression")
            return disk_info(policy)
        manual = action == "apply"
        if action not in ("preview", "apply", "interval", "startup", "daily", "pressure", "finished"):
            raise ValueError("Unknown cleanup mode")
        if action != "preview" and not manual and not policy["enabled"]:
            return dict(skipped="disabled")
        if action != "preview" and live(time.time()):
            if action == "finished":
                return dict(skipped="active")
            raise RuntimeError("Active ERP run")
        # Recheck under the gate: a CLI invocation and a scheduler tick can
        # observe the same completion. A failed pass must remain retryable.
        marker = pending_finish() if not manual and action != "preview" else None
        if action == "finished" and not marker:
            return dict(skipped="already checked")
        if action != "preview" and docker("info", "--format", "{{.OperatingSystem}}") != "Docker Desktop":
            raise RuntimeError("Only local Docker Desktop is allowed")
        full = manual or action in ("daily", "pressure", "preview")
        groups = scan(policy, full, finished=action == "finished")
        token = preview_id(groups, policy)
        if action == "preview":
            return dict(policy=policy, disk=disk_info(policy), preview=token,
                        lastCheck=read(ROOT / "schedule.json", {}).get("at"),
                        resources=[{k:v for k,v in item.items() if k!="members"} for item in groups.values()])
        eligible = {k for k,v in groups.items() if v["eligible"]}
        selected = set(request.get("selected", [])) if manual else eligible
        if manual and (token != request.get("preview") or not selected or not selected <= eligible):
            raise ValueError("Refresh cleanup preview")
        event = dict(eventId=str(uuid.uuid4()), at=int(time.time()), action=action,
                     removed=[], errors=[], bytes=0, actor=request.get("actor", "Runner"))
        journal(event)
        for key in sorted(selected):
            item = groups[key]
            try:
                if key.startswith("image:"):
                    remove_image(item)
                else:
                    remove_environment(item)
                event["removed"].extend(m[1] for m in item["members"])
                event["bytes"] += item["bytes"]
            except (RuntimeError, subprocess.TimeoutExpired) as error:
                detail = str(error) if isinstance(error, RuntimeError) else "timeout"
                event["errors"].append(key+" · "+detail[:120])
            journal(event)
        if action in ("daily", "pressure"):
            try:
                event["builderBytes"] = prune_builder(policy)
                event["bytes"] += event["builderBytes"] or 0
            except (RuntimeError, subprocess.TimeoutExpired):
                event["errors"].append("erp-local build cache")
        event["finished"] = True
        journal(event)
        if marker and not event["errors"]:
            write(ROOT / "finish-cleanup.json", marker)
        return event


def tick(request):
    now = int(time.time())
    policy = validate(settings())
    schedule = ROOT / "schedule.json"
    last = read(schedule, {})
    day = request["day"]
    daily = request["hour"] >= policy["dailyHour"] and last.get("daily") != day
    due = now-last.get("at", 0) >= policy["intervalHours"]*3600
    pressure = (disk_info(policy).get("level") in ("low", "critical") and
                now-last.get("pressure", 0) >= 3600)
    if not policy["enabled"] or live(now):
        return dict(skipped="disabled or active")
    if daily or pressure or due or request.get("startup") or request.get("finished") or pending_finish():
        mode = ("daily" if daily else "pressure" if pressure else "startup" if request.get("startup")
                else "interval" if due else "finished")
        event = maintain(dict(action=mode))
        if mode == "daily":
            last["daily"] = day
        if pressure:
            last["pressure"] = now
        if mode != "finished":
            last["at"] = now
        write(schedule, last)
        return event
    return dict(skipped="not due")


def command(request):
    if request["action"] == "tick":
        return tick(request)
    if request["action"] == "events":
        entries = []
        for path in sorted((ROOT / "events").glob("*.json")):
            value = read(path)
            if value and (value.get("finished") or time.time()-value["at"]>1800):
                if not value.get("finished"):
                    value["errors"].append("interrupted")
                entries.append(value)
                if len(entries) == 50:
                    break
        return dict(events=entries)
    if request["action"] == "ack":
        for key in request["ids"]:
            if not re.fullmatch(UUID, key):
                raise ValueError("Bad event id")
            (ROOT / "events" / (key+".json")).unlink(missing_ok=True)
        return {}
    return maintain(request)

def disk_info(policy):
    import shutil
    disk = read(ROOT / "disk.json", {})
    if os.name == "nt" and Path("D:/").exists():
        disk.update(free=shutil.disk_usage("D:/").free, at=int(time.time()))
    fresh = 0 <= time.time()-disk.get("at", 0) <= 900
    free = disk.get("free") if fresh else None
    level = "unknown" if free is None else next((k for k,b in [
        ("critical","stopGiB"), ("low","cleanupGiB"), ("warning","warnGiB")]
        if free < policy[b]*GIB), "ok")
    # Runner's overlay and Docker data share the same ext4 filesystem.
    return dict(free=free, level=level, vhd=disk.get("vhd") if fresh else None,
                dockerFree=shutil.disk_usage("/").free if os.getenv("ERP_IN_RUNNER") else None,
                at=disk.get("at"))


def check_space(suite):
    policy = validate(settings())
    if not policy["enabled"] or "regression" not in suite:
        return
    disk = disk_info(policy)
    if (disk["level"] == "critical" or
            (disk["dockerFree"] is not None and disk["dockerFree"] < policy["stopGiB"] * GIB)):
        raise RuntimeError("Regression blocked: insufficient disk space")
    if disk["level"] == "unknown" and os.getenv("ERP_IN_RUNNER"):
        raise RuntimeError("Regression blocked: Windows disk monitor is stale")


if __name__ == "__main__":
    try:
        request = json.load(sys.stdin)
        print(json.dumps(command(request)))
    except (OSError, ValueError, RuntimeError, subprocess.TimeoutExpired) as failure:
        print(str(failure)[:180], file=sys.stderr)
        sys.exit(1)
