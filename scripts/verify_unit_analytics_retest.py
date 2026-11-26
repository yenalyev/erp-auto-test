"""Read back the local source-filter retest and stable requirement/case links."""
import json
from pathlib import Path
import tomllib
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_unit_analytics import expected

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-27"

if __name__ == "__main__":
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
    client = TcmClient("http://localhost:18100", config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
    imported = json.loads((AUDIT / "unit-analytics-source-retest-local-sync.json").read_text(encoding="utf-8"))
    run = client.request("GET", f"/api/ai/projects/1/test-runs/{imported['run']['runId']}")
    case = client.request("GET", "/api/ai/projects/1/test-cases/TC-UA-API-001")
    feature = client.request("GET", "/api/ai/projects/1/features/REQ-UA-001")
    assert run["environment"] == "dev" and run["status"] == "COMPLETED"
    assert len(run["items"]) == 1 and run["items"][0]["status"] == "PASS"
    assert case["executionStatus"] == "PASS" and case["automation"]
    assert case["featureId"] == "REQ-UA-001" and case["acId"] == "AC-05"
    assert case["apiAutomationIds"] == ["TC-UA-API-001"]
    assert expected()["documentation"] in feature["documentation"]
    output = dict(endpoint=client.base_url, projectId=1, feature=feature, case=case, run=run)
    (AUDIT / "unit-analytics-source-retest-local-verified.json").write_text(json.dumps(output, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(dict(runId=run["id"], status=case["executionStatus"], verified=True)))
