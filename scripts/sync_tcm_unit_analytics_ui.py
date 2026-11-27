"""Read-before-write local TCM sync for existing TC-UI-UA-001..004 and actual results."""
import argparse
import json
import os
from pathlib import Path
import re
import tomllib
import urllib.request
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-27"
BASE = "/api/ai/projects/1"
CASES = AUDIT / "unit-analytics-ui-regression-20261027T142627-tcm-cases.json"


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--out", required=True)
    parser.add_argument("--results")
    options = parser.parse_args()
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
    client = TcmClient("http://localhost:18100", config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
    expected = json.loads(CASES.read_text(encoding="utf-8"))["cases"]
    doc = (ROOT / "docs/REQ-UA-UI-REGRESSION.md").read_text(encoding="utf-8")
    block = "<!-- UA-UI-REGRESSION-START -->\n" + doc + "\n<!-- UA-UI-REGRESSION-END -->"
    report = dict(endpoint=client.base_url, features=[], cases=[])
    for feature in ["REQ-UA-001", "REQ-UA-002"]:
        path = f"{BASE}/features/{feature}"
        before = client.request("GET", path)
        previous = before.get("documentation") or ""
        updated = re.sub(r"<!-- UA-UI-REGRESSION-START -->.*?<!-- UA-UI-REGRESSION-END -->",
                         lambda _: block, previous, flags=re.S) if "<!-- UA-UI-REGRESSION-START -->" in previous else previous + "\n\n" + block
        client.request("PUT", path, {"documentation": updated})
        saved = client.request("GET", path)
        assert doc in saved["documentation"]
        report["features"].append(saved)
    for case in expected:
        path = f"{BASE}/test-cases/{case['testId']}"
        before = client.request("GET", path)
        client.request("PUT", path, case)
        saved = client.request("GET", path)
        for key in ["title", "preconditions", "description", "uiAutomationIds", "steps"]:
            assert saved[key] == case[key], (case["testId"], key)
        assert saved["featureId"] == before["featureId"] and saved["acId"] == before["acId"] and saved["automation"]
        report["cases"].append(saved)
    if options.results:
        payload = json.loads(Path(options.results).read_text(encoding="utf-8"))
        scope = client.request("GET", f"{BASE}/features/REQ-UA")
        payload["featureId"] = scope["id"]
        try:
            imported = client.request("POST", f"{BASE}/test-runs/import", payload)
        except RuntimeError as error:
            if "HTTP 405" not in str(error): raise
            values = {}
            for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
                key, sep, value = line.partition("=")
                if sep and not key.lstrip().startswith("#"): values[key.strip()] = value.strip().strip("\"'")
            token = os.environ.get("TCM_AUTOTEST_TOKEN") or values["TCM_AUTOTEST_TOKEN"]
            headers = {"X-TCM-Api-Token": token, "Content-Type": "application/json; charset=utf-8"}
            request = urllib.request.Request(client.base_url + f"/api/autotest/suites/features/{scope['id']}", headers=headers)
            with urllib.request.urlopen(request, timeout=90) as response: prepared = json.load(response)
            assert {r["testCaseId"] for r in payload["results"]}.issubset(set(prepared["automationTestIds"]))
            request = urllib.request.Request(client.base_url + "/api/autotest/runs", method="POST", headers=headers,
                                             data=json.dumps(payload, ensure_ascii=False).encode("utf-8"))
            with urllib.request.urlopen(request, timeout=90) as response: imported = json.load(response)
        assert imported["matched"] == len(payload["results"]) and not imported["unmatched"] and not imported.get("outOfScope")
        run = client.request("GET", f"{BASE}/test-runs/{imported['runId']}")
        expected_status = {r["testCaseId"]: r["status"] for r in payload["results"]}
        assert {r["testId"]: r["status"] for r in run["items"]} == expected_status
        assert run["environment"] == "dev" and run["status"] == "COMPLETED"
        report["run"] = run
        report["casesAfterImport"] = [client.request("GET", f"{BASE}/test-cases/{case['testId']}") for case in expected]
        assert {r["testId"]: r["executionStatus"] for r in report["casesAfterImport"]} == expected_status
    Path(options.out).write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(dict(cases=len(report["cases"]), verified=True, runId=report.get("run", {}).get("id"))))


if __name__ == "__main__": main()
