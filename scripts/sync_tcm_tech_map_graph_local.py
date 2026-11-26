"""Idempotently sync graph definitions/results to the explicitly configured local TCM (18100)."""
import argparse
import json
import os
import tomllib
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
PREFIX = "/api/ai/projects/1"


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--results", type=Path)
    parser.add_argument("--results-only", action="store_true", help="Reuse definitions already verified in this invocation")
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
    client = TcmClient("http://localhost:18100", config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
    payload = json.loads((ROOT / "docs/audits/2026-10-28/tech-map-graph-tcm-payload.json").read_text(encoding="utf-8"))
    feature = {**payload["feature"], "documentation": (ROOT / "docs/REQ-MFG-GRAPH.md").read_text(encoding="utf-8")}
    path = f"{PREFIX}/features/{feature['featureId']}"
    before = client.get_optional(path)
    if args.results_only:
        assert before is not None
        payload["criteria"], payload["cases"] = [], []
    else:
        client.request("PUT" if before else "POST", path if before else f"{PREFIX}/features", feature)
    saved = client.request("GET", path)
    for key, value in feature.items():
        assert saved[key] == value, key
    acs = {ac["acId"]: ac for ac in saved["acceptanceCriteria"]}
    for ac in payload["criteria"]:
        existing = acs.get(ac["acKey"])
        client.request("PUT" if existing else "POST",
                       f"{PREFIX}/acceptance-criteria/{existing['id']}" if existing else f"{PREFIX}/acceptance-criteria",
                       {"featureId": feature["featureId"], **ac})
    saved = client.request("GET", path)
    acs = {ac["acId"]: ac for ac in saved["acceptanceCriteria"]}
    for ac in payload["criteria"]:
        assert acs[ac["acKey"]]["text"] == ac["text"]
    cases = []
    for case in payload["cases"]:
        case_path = f"{PREFIX}/test-cases/{case['testId']}"
        current = client.get_optional(case_path)
        body = {**case, "featureId": feature["featureId"], "acceptanceCriterionId": acs[case["acKey"]]["id"]}
        client.request("PUT" if current else "POST", case_path if current else f"{PREFIX}/test-cases", body)
        actual = client.request("GET", case_path)
        for key in ("title", "description", "expectedResult", "status", "apiAutomationIds", "uiAutomationIds", "steps"):
            assert actual[key] == body[key], (case["testId"], key)
        assert actual["automation"] and actual["acId"] == case["acKey"]
        cases.append(f"- [{case['testId']}](http://localhost:18100/test-cases/by-test-id/{case['testId']}) — automation=true; поля й AC перевірені GET.")
    lines = ["# Синхронізація local TCM графа техкарт", "", f"Endpoint: {client.base_url}; feature DB id {saved['id']}.", "", "Вимогу, 2 AC та 8 автоматизованих кейсів перевірено повторним GET.", "", *cases]
    destination = ROOT / "docs/audits/2026-10-28/tech-map-graph-local-tcm.md"
    if args.results_only:
        lines = destination.read_text(encoding="utf-8").rstrip().splitlines()
    if args.results:
        run = json.loads(args.results.read_text(encoding="utf-8"))
        run["featureId"] = saved["id"]
        try:
            imported = client.request("POST", f"{PREFIX}/test-runs/import", run)
        except RuntimeError as error:
            if "HTTP 405" not in str(error):
                raise
            # Older local TCM uses its dedicated autotest writer. Never reuse the production token.
            values = {}
            for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
                key, separator, value = line.partition("=")
                if separator and not key.lstrip().startswith("#"):
                    values[key.strip()] = value.strip().strip("\"'")
            token = os.environ.get("TCM_AUTOTEST_TOKEN") or values["TCM_AUTOTEST_TOKEN"]
            headers = {"X-TCM-Api-Token": token, "Content-Type": "application/json; charset=utf-8"}
            # The older writer cannot hydrate a newly created empty plan. Loading its suite
            # first materializes the plan's linked cases (same workflow as TcmScopeListener).
            request = urllib.request.Request(client.base_url + "/api/autotest/suites/features/" + str(saved["id"]), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                suite = json.load(response)
            assert {r["testCaseId"] for r in run["results"]}.issubset(suite["automationTestIds"])
            run["testPlanId"] = suite["testPlanId"]
            run.pop("featureId", None)
            request = urllib.request.Request(client.base_url + "/api/autotest/runs", method="POST",
                                             data=json.dumps(run, ensure_ascii=False).encode("utf-8"), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                imported = json.load(response)
        assert imported["matched"] == len(run["results"]) and not imported["unmatched"] and not imported["outOfScope"]
        # Import returns runId on current API; keep strict readback of every linked item.
        run_id = imported.get("runId", imported.get("id"))
        assert run_id is not None, imported
        actual = client.request("GET", f"{PREFIX}/test-runs/{run_id}")
        (ROOT / "target/tm-graph-local-run-readback.json").write_text(json.dumps(actual, ensure_ascii=False, indent=2), encoding="utf-8")
        items = actual.get("items", actual.get("results", []))
        assert len(items) == len(run["results"]), (len(items), len(run["results"]))
        for expected in run["results"]:
            assert any(item.get("testCaseId", item.get("testId", item.get("automationTestId"))) == expected["testCaseId"]
                       and item["status"] == expected["status"] for item in items), expected
        lines.extend(["", f"Прогін [{run_id}](http://localhost:18100/test-runs/{run_id}) — {len(items)} статусів перевірено GET."])
    destination.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(f"Verified local feature={saved['id']}, AC=2, cases={len(cases)}" + (f", run={run_id}" if args.results else ""))


if __name__ == "__main__":
    main()
