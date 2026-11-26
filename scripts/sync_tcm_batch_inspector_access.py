"""Mirror reviewed production definitions and actual results to the agreed local TCM."""
import json
import tomllib
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / "docs/audits/2026-10-28"

def main():
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
    client = TcmClient("http://localhost:18100", config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
    payload = json.loads((ROOT / "target/batch-inspector-access-tcm-definitions.json").read_text(encoding="utf-8"))
    base = "/api/ai/projects/1"
    path = base + "/features/REQ-WMS-012"
    before = client.request("GET", path)
    expected = payload["feature"]
    fields = {key: expected[key] for key in ("title", "description", "documentation")}
    client.request("PUT", path, fields)
    ac = next(item for item in before["acceptanceCriteria"] if item["acId"] == "AC-04")
    text = next(item["text"] for item in expected["acceptanceCriteria"] if item["acId"] == "AC-04")
    client.request("PUT", base + "/acceptance-criteria/" + str(ac["id"]), {"text": text})
    after = client.request("GET", path)
    assert all(after[key] == value for key, value in fields.items())
    assert next(item["text"] for item in after["acceptanceCriteria"] if item["acId"] == "AC-04") == text
    verified = []
    for case in payload["cases"]:
        casepath = base + "/test-cases/" + case["testId"]
        current = client.get_optional(casepath)
        keys = ("title", "description", "priority", "severity", "status", "testType", "preconditions",
                "expectedResult", "tags", "apiAutomationIds", "uiAutomationIds", "steps")
        body = {key: case[key] for key in keys if case.get(key) is not None}
        body.update(featureId="REQ-WMS-012", acKey="AC-04", testId=case["testId"])
        client.request("PUT" if current else "POST", casepath if current else base + "/test-cases", body)
        saved = client.request("GET", casepath)
        for key in ("title", "description", "expectedResult", "apiAutomationIds", "uiAutomationIds"):
            assert saved[key] == body[key], (case["testId"], key)
        assert saved["automation"] and saved["acId"] == "AC-04"
        verified.append(case["testId"])
    lines = ["# Local TCM — Інспектор партій", "", "Endpoint: http://localhost:18100; project 1.",
             "REQ-WMS-012 та AC-04: зміни перевірено повторним GET.", ""]
    lines += [f"- [{testid}](http://localhost:18100/test-cases/by-test-id/{testid}) — automation=true, AC та поля перевірено GET." for testid in verified]
    runfile = ROOT / "target/batch-inspector-access-tcm-run.json"
    if runfile.exists():
        body = json.loads(runfile.read_text(encoding="utf-8"))
        body.pop("projectId", None)
        body["featureId"] = after["id"]
        try:
            result = client.request("POST", base + "/test-runs/import", body)
        except RuntimeError as error:
            if "HTTP 405" not in str(error): raise
            # Older local TCM exposes import through its dedicated autotest writer.
            values = {}
            for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
                key, separator, value = line.partition("=")
                if separator and not key.lstrip().startswith("#"):
                    values[key.strip()] = value.strip().strip("\"'")
            headers = {"X-TCM-Api-Token": values["TCM_AUTOTEST_TOKEN"], "Content-Type": "application/json; charset=utf-8"}
            request = urllib.request.Request(client.base_url + "/api/autotest/suites/features/" + str(after["id"]), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response: suite = json.load(response)
            assert {item["testCaseId"] for item in body["results"]}.issubset(suite["automationTestIds"])
            body["testPlanId"] = suite["testPlanId"]
            body.pop("featureId", None)
            request = urllib.request.Request(client.base_url + "/api/autotest/runs", method="POST",
                    data=json.dumps(body, ensure_ascii=False).encode("utf-8"), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response: result = json.load(response)
        assert result["matched"] == len(body["results"]) and not result["unmatched"] and not result["outOfScope"]
        runid = result.get("runId") or result.get("id")
        saved = client.request("GET", base + "/test-runs/" + str(runid))
        items = saved.get("items", saved.get("results", []))
        assert len(items) == len(body["results"])
        for expected in body["results"]:
            assert any(item.get("testCaseId", item.get("testId", item.get("automationTestId"))) == expected["testCaseId"]
                       and item["status"] == expected["status"] for item in items), expected
        (ROOT / "target/batch-inspector-access-local-run-readback.json").write_text(json.dumps(saved, ensure_ascii=False, indent=2), encoding="utf-8")
        lines += ["", f"Прогін [{runid}](http://localhost:18100/test-runs/{runid}) — {len(items)} статусів перевірено GET; readback збережено в target/batch-inspector-access-local-run-readback.json."]
    (AUDIT / "batch-inspector-access-local-tcm.md").write_text("\n".join(lines) + "\n", encoding="utf-8")
    print("Local TCM definitions verified:", ", ".join(verified))

if __name__ == "__main__":
    main()
