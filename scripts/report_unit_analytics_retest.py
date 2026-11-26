"""Preserve the source-filter retest after a documented dev analytics refresh."""
import json
from pathlib import Path
from report_unit_analytics import preserve, ROOT, AUDIT

RUN_DIR = "target/unit-analytics-retest-20261027T140649"
SNAPSHOT = "unit-analytics-retest-20261027T140649-snapshot.json"
REFRESH = "unit-analytics-retest-20261027T140649-refresh.json"

if __name__ == "__main__":
    report = preserve("source-retest", RUN_DIR, RUN_DIR + "/allure-results")
    if report is None:
        raise SystemExit("No completed TestNG result; do not publish a run")
    report["snapshot"] = SNAPSHOT
    report["refreshEvidence"] = REFRESH
    refresh = json.loads((AUDIT / REFRESH).read_text(encoding="utf-8"))
    assert refresh["environment"] == "dev"
    assert sorted(float(row["amount"]) for row in refresh["controlRows"]) == [5, 7]
    payload_path = AUDIT / report["tcmPayload"]
    payload = json.loads(payload_path.read_text(encoding="utf-8"))
    assert len(payload["results"]) == 1 and payload["results"][0]["testCaseId"] == "TC-UA-API-001"
    assert len(report["invocations"]) == 3
    result = payload["results"][0]
    notes = ["ERP dev; historical source controls 7 from Cukrarnia and 5 outside; analytics view refreshed "
             + refresh["completedAt"] + ". Current stock is 0 after original cleanup."]
    for invocation in report["invocations"]:
        notes.append(str(invocation["parameters"]) + ": " + invocation["status"] + "; "
                     + invocation["errorMessage"][:1400])
    if report["configurationFailures"]:
        notes.append("Configuration failures: " + "; ".join(
            item["name"] + ": " + item["errorMessage"][:700] for item in report["configurationFailures"]))
    notes.append("Evidence: docs/audits/2026-10-27/" + report["prefix"] + "-results.json")
    result["errorMessage"] = "\n".join(notes)
    payload_path.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
    (AUDIT / (report["prefix"] + "-results.json")).write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    (AUDIT / "unit-analytics-source-retest-index.json").write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(dict(prefix=report["prefix"], counts=report["invocationCounts"],
                         configurationFailures=len(report["configurationFailures"]), payload=str(payload_path))))
