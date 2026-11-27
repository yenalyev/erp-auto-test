"""Preserve actual TC-UI-UA-001..004 results without reusing old failure classifications."""
import json
from pathlib import Path
from report_unit_analytics import preserve, AUDIT

RUN = "target/unit-analytics-ui-regression-20261027T142627"

if __name__ == "__main__":
    report = preserve("ui-scope-retest", RUN, RUN + "/allure-results")
    if report is None: raise SystemExit("No completed TestNG run")
    expected_ids = {f"TC-UI-UA-00{number}" for number in range(1, 5)}
    assert len(report["invocations"]) == 4 and {row["testCaseId"] for row in report["invocations"]} == expected_ids
    payload_file = AUDIT / report["tcmPayload"]
    payload = json.loads(payload_file.read_text(encoding="utf-8"))
    payload["suite"] = "unit-analytics-ui-regression"
    by_id = {row["testCaseId"]: row for row in report["invocations"]}
    for result in payload["results"]:
        invocation = by_id[result["testCaseId"]]
        notes = "ERP dev; isolated non-admin analytics reader with unit-analytics.read GLOBAL and one owner SUBTREE. "
        notes += "Actual TestNG status=" + invocation["status"] + ". "
        if invocation["errorMessage"]: notes += invocation["errorMessage"][:3500]
        if report["configurationFailures"]:
            notes += " Configuration failures: " + "; ".join(row["name"] + ": " + row["errorMessage"][:600]
                                                          for row in report["configurationFailures"])
        notes += " Evidence: docs/audits/2026-10-27/" + report["prefix"] + "-results.json"
        result["errorMessage"] = notes
    payload_file.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
    (AUDIT / "unit-analytics-ui-scope-retest-index.json").write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(dict(prefix=report["prefix"], counts=report["invocationCounts"],
                         configurations=len(report["configurationFailures"]), payload=report["tcmPayload"])))
