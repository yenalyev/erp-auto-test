"""Preserve TestNG/Allure evidence and prepare idempotent TCM imports for the actual dev runs."""
import collections
import datetime
import json
import os
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-27"
METHODS = dict(unitAnalyticsTurnoverTabsLoadForPermittedUser="TC-UI-UA-001",
               monthlyTabAllLocationsScopedToOwnerTree="TC-UI-UA-002",
               byResourceTabAllLocationsScopedToOwnerTree="TC-UI-UA-003",
               stockTabShowsCurrentAmountsForAnyPeriod="TC-UI-UA-004",
               periodHeadingExplainsCukrarniaSource="TC-UI-UA-005",
               periodBattalionsSortNumerically="TC-UI-UA-006",
               stockBattalionsSortNumerically="TC-UI-UA-007",
               receivedAmountsExcludeForeignSenders="TC-UA-API-001")


def local_datetime(value):
    local, zone = value.rsplit(" ", 1)
    # TestNG records EET/EEST explicitly; do not depend on an installed Windows tzdata package.
    offset = {"EET": 2, "EEST": 3, "UTC": 0}[zone]
    return datetime.datetime.fromisoformat(local).replace(tzinfo=datetime.timezone(datetime.timedelta(hours=offset)))


def preserve(name, target, allure):
    source = ROOT / target / "surefire-reports/testng-results.xml"
    if not source.exists():
        return None
    xml = ET.parse(source).getroot()
    suite = xml.find("suite")
    started, stopped = (local_datetime(suite.get(key)) for key in ["started-at", "finished-at"])
    prefix = f"unit-analytics-{name}-{started:%Y%m%dT%H%M%S}"
    evidence = AUDIT / (prefix + "-evidence")
    evidence.mkdir(parents=True, exist_ok=True)
    shutil.copy2(source, AUDIT / (prefix + "-testng.xml"))
    methods = []
    configurations = []
    grouped = collections.defaultdict(list)
    for method in xml.findall(".//test-method"):
        data = dict(name=method.get("name"), status=method.get("status"),
                    durationMs=int(method.get("duration-ms", 0)), executedAt=method.get("started-at"),
                    errorMessage=method.findtext("exception/message", "").strip(),
                    parameters=[p.findtext("value", "") for p in method.findall("params/param")])
        if method.get("is-config"):
            if data["status"] != "PASS": configurations.append(data)
            continue
        if data["name"] not in METHODS: continue
        data["testCaseId"] = METHODS[data["name"]]
        methods.append(data)
        grouped[data["testCaseId"]].append(data)
    counts = collections.Counter(method["status"] for method in methods)
    results = []
    rank = dict(PASS=0, SKIP=1, FAIL=2)
    for test_id, invocations in grouped.items():
        worst = max(invocations, key=lambda item: rank[item["status"]])
        reason = worst["errorMessage"] or None
        if test_id == "TC-UA-API-001" and worst["status"] == "SKIP":
            setup_failures = [item for item in configurations if item["name"] == "prepareOwnMovements"]
            if setup_failures:
                reason = "BLOCKED: " + "; ".join(item["errorMessage"] for item in setup_failures) + " "
            else:
                reason = "BLOCKED: " + (reason or "Причину SKIP не надано TestNG.") + " "
            reason += f"{len(invocations)} DataProvider виконання SKIP; правильність фільтра не підтверджена. "
        if reason:
            reason += f"Докази: docs/audits/2026-10-27/{prefix}-testng.xml. "
            if any(item["name"] == "cleanupOwnMovements" for item in configurations):
                reason += "У цьому виконанні cleanup configuration FAIL; стан cleanup наведено в конфігураційних помилках і доказах цього прогону."
        results.append(dict(testCaseId=test_id, status={"SKIP": "SKIPPED"}.get(worst["status"], worst["status"]),
                            durationMs=sum(item["durationMs"] for item in invocations),
                            executedAt=local_datetime(worst["executedAt"]).replace(tzinfo=None).isoformat(), errorMessage=reason))
    payload = dict(projectId=1, featureId=93, environment="dev", suite="unit-analytics",
                   remoteRunId=prefix, runName=f"Unit analytics {name} — dev — {started:%Y-%m-%d %H:%M:%S} Kyiv",
                   buildName="Actual TestNG results; " + ("configuration failure(s): " + ",".join(item["name"] for item in configurations) if configurations else "cleanup verified"), results=results)
    (AUDIT / (prefix + "-tcm-import.json")).write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
    collected = []
    # Prefer the dedicated results directory. Shared initial results are bounded by this run's timestamps.
    for entry in os.scandir(ROOT / allure):
        if not entry.name.endswith(("-result.json", "-container.json")): continue
        if entry.stat().st_mtime < started.timestamp() - 60: continue
        data = json.loads(Path(entry.path).read_text(encoding="utf-8"))
        if not started.timestamp() * 1000 - 2000 <= data.get("start", 0) <= stopped.timestamp() * 1000 + 3000: continue
        haystack = json.dumps(data, ensure_ascii=False)
        owned_class = any(name in haystack for name in ("UnitAnalyticsCorrectionsApiTest", "UnitAnalyticsUiTest"))
        if not owned_class and not any(method in haystack for method in METHODS) and not any(case_id in haystack for case_id in METHODS.values()): continue
        shutil.copy2(entry.path, evidence / entry.name)
        def copy_attachments(node):
            if isinstance(node, dict):
                for attachment in node.get("attachments", []):
                    src = ROOT / allure / attachment["source"]
                    if src.exists():
                        shutil.copy2(src, evidence / src.name)
                        collected.append(dict(name=attachment["name"], path=str((evidence / src.name).relative_to(ROOT)).replace("\\", "/")))
                for value in node.values(): copy_attachments(value)
            elif isinstance(node, list):
                for item in node: copy_attachments(item)
        copy_attachments(data)
    report = dict(prefix=prefix, environment="dev", endpoint="https://dev.cukerochka.sbs/server",
                  totals=dict(xml.attrib), invocations=methods, configurationFailures=configurations,
                  invocationCounts=dict(counts), tcmCaseCount=len(results), evidence=collected,
                  tcmPayload=(prefix + "-tcm-import.json"))
    (AUDIT / (prefix + "-results.json")).write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(dict(prefix=prefix, counts=dict(counts), configurations=len(configurations), evidence=len(collected))))
    return report


if __name__ == "__main__":
    AUDIT.mkdir(parents=True, exist_ok=True)
    summaries = []
    for settings in [("initial", "target/unit-analytics-dev", "target/allure-results"),
                     ("cleanup-retry", "target/unit-analytics-corrections-final", "target/unit-analytics-corrections-final/allure-results"),
                     ("verified", "target/unit-analytics-verified", "target/unit-analytics-verified/allure-results")]:
        result = preserve(*settings)
        if result: summaries.append(result)
    (AUDIT / "unit-analytics-run-index.json").write_text(json.dumps(summaries, ensure_ascii=False, indent=2), encoding="utf-8")
