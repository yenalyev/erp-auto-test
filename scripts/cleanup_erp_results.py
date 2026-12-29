"""Seven-day retention for generated Windows ERP results. Preview unless --scheduled."""
import argparse
from collections import Counter
from datetime import datetime, timedelta
import json
import os
from pathlib import Path
import re
import stat
import time


ROOT = Path.home() / "IdeaProjects" / "erp-auto-test" / "target"
REGISTRY = Path.home() / ".erp-local-resources"
AGE = 7 * 86400
UUID = r"[0-9a-f]{8}(?:-[0-9a-f]{4}){3}-[0-9a-f]{12}"
RUN = re.compile(UUID)
ALLURE = re.compile(UUID + r"-(?:container\.json|result\.json|attachment(?:\.[a-zA-Z0-9]{1,10})?)")
REPORT_DIR = re.compile(r"surefire(?:-\d+|-reports)?|failsafe-reports|test-output")
REPORT = re.compile(r"TEST-[\w.$ -]+\.xml|testng-(?:results|failed)\.xml|emailable-report\.html|"
                    r"[\w.$-]+Tests?\.txt|[\d:T_.-]+-jvmRun\d+\.dump(?:stream)?")
LOGS = {"maven.log", "backend.log", "frontend.log", "keycloak.log", "postgres.log", "tests.log"}
EXCLUDE = {"src", "backups", "backup", "archive", "archives", "secrets", "credentials",
           "fixtures", "node_modules", "venv", "test-classes", "classes",
           "generated-sources", "generated-test-sources", "__pycache__"}
SKIP = (stat.FILE_ATTRIBUTE_READONLY | stat.FILE_ATTRIBUTE_HIDDEN | stat.FILE_ATTRIBUTE_SYSTEM |
        stat.FILE_ATTRIBUTE_OFFLINE | stat.FILE_ATTRIBUTE_ENCRYPTED | stat.FILE_ATTRIBUTE_REPARSE_POINT)


def old(info, cutoff):
    return max(info.st_mtime, getattr(info, "st_birthtime", info.st_ctime)) < cutoff


def protected_runs(registry, cutoff):
    policy = registry / "policy.json"
    pins = json.loads(policy.read_text("utf-8"))["pins"] if policy.exists() else []
    protected = {key[4:] for key in pins if key.startswith("run:")}
    for record in (registry / "runs").glob("*.json"):
        data = json.loads(record.read_text("utf-8"))
        if data["state"] == "active" or data["lastUsed"] >= cutoff:
            protected.add(record.stem)
    return protected


def cleanup(root, registry, now, apply=False):
    cutoff = now - AGE
    if not root.is_absolute() or root.resolve(strict=True) != root or not root.is_dir():
        raise ValueError("Unexpected or redirected ERP target")
    protected = protected_runs(registry, cutoff)
    counts = Counter(eligible=0, removed=0, bytes=0, errors=0)

    def visit(folder, reports=False, completed=False):
        if folder.resolve(strict=True) != folder or not folder.is_relative_to(root):
            raise ValueError("Redirected result directory")
        if folder.name in protected:
            counts["protected"] += 1
            return
        if RUN.fullmatch(folder.name):
            summary = folder / "summary.json"
            progress = folder / "progress.json"
            if not summary.is_file() or not old(summary.stat(), cutoff) or (
                    progress.exists() and progress.stat().st_mtime > summary.stat().st_mtime):
                counts["protected"] += 1
                return
            completed = True
        worker = (completed and RUN.fullmatch(folder.parent.name)
                  and re.fullmatch(r"worker-\d+", folder.name))
        reports = reports or REPORT_DIR.fullmatch(folder.name)
        children = []
        with os.scandir(folder) as entries:
            for entry in entries:
                name = entry.name
                if name.startswith("."):
                    continue
                try:
                    info = entry.stat(follow_symlinks=False)
                    if getattr(info, "st_file_attributes", 0) & SKIP:
                        continue
                    if stat.S_ISDIR(info.st_mode):
                        # Newly created runs cannot expire before their seventh day.
                        if name.lower() not in EXCLUDE and getattr(info, "st_birthtime", 0) < cutoff:
                            children.append(folder / name)
                        continue
                    if not stat.S_ISREG(info.st_mode) or not old(info, cutoff):
                        continue
                    if not (ALLURE.fullmatch(name) or (reports and REPORT.fullmatch(name))
                            or (worker and name in LOGS)):
                        continue
                    counts["eligible"] += 1
                    if apply:
                        os.unlink(entry.path)
                        counts["removed"] += 1
                    counts["bytes"] += info.st_size
                except FileNotFoundError:
                    continue
                except OSError:
                    counts["errors"] += 1
        for child in children:
            try:
                visit(child, reports, completed)
            except FileNotFoundError:
                continue
            except OSError:
                counts["errors"] += 1

    visit(root)
    return dict(counts)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--scheduled", action="store_true")
    args = parser.parse_args()
    now = datetime.now()
    if os.name != "nt" or ROOT.drive.upper() != "C:":
        raise RuntimeError("Only the local ERP target on C: is supported")
    if not args.scheduled:
        print(json.dumps(cleanup(ROOT, REGISTRY, time.time())))
        return 0

    home = Path(os.environ["LOCALAPPDATA"]) / "ERP-TestResults"
    if home.resolve(strict=True) != home or Path(__file__).resolve().parent != home:
        raise RuntimeError("Run the installed copy only")
    # A logon trigger catches missed daily starts. Do not repeat a successful pass.
    marker = home / "last-success.txt"
    period = (now - timedelta(hours=3, minutes=30)).date().isoformat()
    if marker.exists() and marker.read_text("ascii") == period:
        return 0
    result = {"started": now.isoformat(timespec="seconds"), "days": 7, "target": str(ROOT)}
    try:
        result.update(cleanup(ROOT, REGISTRY, now.timestamp(), apply=True))
    except Exception as exc:
        result.update(errors=1, failure=str(exc))
    result["finished"] = datetime.now().isoformat(timespec="seconds")
    with (home / "cleanup.jsonl").open("a", encoding="utf-8") as log:
        log.write(json.dumps(result) + "\n")
    if result["errors"]:
        return 1
    marker.write_text(period, encoding="ascii")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
