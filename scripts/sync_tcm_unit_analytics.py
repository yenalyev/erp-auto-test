"""Local TCM read-before-write/readback; production is handled through tcm-ai-prod MCP."""
import argparse
import json
from pathlib import Path
import re
import tomllib
import os
import urllib.request
import urllib.error

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = "REQ-UA-001"
PREFIX = "/api/ai/projects/1"
DOCUMENT = ROOT / "docs/REQ-UA-001-cukrarnia-corrections.md"


def expected():
    doc = DOCUMENT.read_text(encoding="utf-8")
    criteria = [{"acKey": key, "text": text} for key, text in re.findall(r"^- \*\*(AC-\d+)\.\*\* (.+)$", doc, re.M)]
    cases = []
    for case_id, title, ac, body in re.findall(r"^### (TC-[\w-]+) — (.+?) \((AC-\d+)\)\n(.*?)(?=\n### |\n## |\Z)", doc, re.M | re.S):
        class_name, method = re.search(r"Автотест: `(\w+)#(\w+)`", body).groups()
        ui = "-UI-" in case_id
        package = "ui" if ui else "functional.analytics"
        source = ROOT / f"src/test/java/com/erp/tests/{package.replace('.', '/')}/{class_name}.java"
        assert f'@TestCaseId("{case_id}")' in source.read_text(encoding="utf-8")
        cases.append(dict(testId=case_id, title=title, featureId=FEATURE, acKey=ac,
                          description=f"com.erp.tests.{package}.{class_name}#{method}; suite=unit-analytics; " +
                                      ("3 DataProvider invocations. " if not ui else "") + "docs/REQ-UA-001-cukrarnia-corrections.md",
                          status="ACTIVE", priority="HIGH", severity="MAJOR", testType="UI" if ui else "FUNCTIONAL",
                          preconditions="ERP dev; ADMIN; власні дані з UUID, гарантований cleanup і перевірка архівації.",
                          expectedResult=re.search(r"Очікується: (.+)", body).group(1),
                          steps=[dict(stepOrder=i, actionText=action) for i, action in enumerate(re.findall(r"^\d+\. (.+)$", body, re.M), 1)],
                          apiAutomationIds=[] if ui else [case_id], uiAutomationIds=[case_id] if ui else []))
    assert len(criteria) == 3 and len(cases) == 4
    return dict(documentation=doc, criteria=criteria, cases=cases)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--out", required=True)
    parser.add_argument("--results")
    parser.add_argument("--verify-only", action="store_true")
    options = parser.parse_args()
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
    client = TcmClient("http://localhost:18100", config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
    out = Path(options.out)
    out.parent.mkdir(parents=True, exist_ok=True)
    try:
        data = expected()
        path = f"{PREFIX}/features/{FEATURE}"
        before = client.request("GET", path)
        if options.verify_only:
            assert data["documentation"] in before["documentation"]
            saved_cases = []
            for case in data["cases"]:
                saved = client.request("GET", f"{PREFIX}/test-cases/{case['testId']}")
                assert saved["automation"] and saved["featureId"] == FEATURE and saved["acId"] == case["acKey"]
                assert saved["expectedResult"] == case["expectedResult"] and saved["steps"] == [
                    dict(stepOrder=step["stepOrder"], actionText=step["actionText"], expectedText=None) for step in case["steps"]]
                saved_cases.append(saved)
            runs = client.request("GET", f"{PREFIX}/test-runs?limit=50")
            out.write_text(json.dumps(dict(endpoint=client.base_url, feature=before, cases=saved_cases, recentRuns=runs),
                                      ensure_ascii=False, indent=2), encoding="utf-8")
            print(json.dumps(dict(endpoint=client.base_url, featureId=before["id"], verifiedCases=len(saved_cases))))
            return
        previous = before.get("documentation") or ""
        combined = previous if data["documentation"] in previous else previous + "\n\n" + data["documentation"]
        client.request("PUT", path, {"documentation": combined, "description":
                       "Обороти підрозділів. Постійне обмеження отримань джерелом Цукрарні, примітка заголовка, числовий порядок батальйонів. "
                       "Чинні доступ та ізоляція дерева збережені. Уточнено користувачем 2026-10-27."})
        current = client.request("GET", path)
        acs = {ac["acId"]: ac for ac in current["acceptanceCriteria"]}
        for ac in data["criteria"]:
            if ac["acKey"] in acs:
                client.request("PUT", f"{PREFIX}/acceptance-criteria/{acs[ac['acKey']]['id']}", {"text": ac["text"]})
            else:
                client.request("POST", f"{PREFIX}/acceptance-criteria", {"featureId": FEATURE, **ac})
        for case in data["cases"]:
            case_path = f"{PREFIX}/test-cases/{case['testId']}"
            old = client.get_optional(case_path)
            client.request("PUT" if old else "POST", case_path if old else f"{PREFIX}/test-cases", case)
        verified = client.request("GET", path)
        saved_cases = [client.request("GET", f"{PREFIX}/test-cases/{case['testId']}") for case in data["cases"]]
        assert data["documentation"] in verified["documentation"]
        for case, saved in zip(data["cases"], saved_cases):
            for key in ["title", "expectedResult", "featureId", "acId", "apiAutomationIds", "uiAutomationIds"]:
                assert saved[key] == (case["acKey"] if key == "acId" else case[key]), (case["testId"], key)
            assert saved["automation"]
        report = dict(endpoint=client.base_url, feature=verified, cases=saved_cases)
        if options.results:
            payload = json.loads(Path(options.results).read_text(encoding="utf-8"))
            scope = client.request("GET", f"{PREFIX}/features/REQ-UA")
            payload["featureId"] = scope["id"]
            try:
                run = client.request("POST", f"{PREFIX}/test-runs/import", payload)
            except RuntimeError as error:
                if "HTTP 405" not in str(error): raise
                values = {}
                for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
                    key, sep, value = line.partition("=")
                    if sep and not key.lstrip().startswith("#"):
                        values[key.strip()] = value.strip().strip("\"'")
                token = os.environ.get("TCM_AUTOTEST_TOKEN") or values["TCM_AUTOTEST_TOKEN"]
                headers = {"X-TCM-Api-Token": token, "Content-Type": "application/json; charset=utf-8"}
                # Commit the scope plan in its own HTTP request before the older local
                # importer starts its REQUIRES_NEW run transaction (otherwise plan is invisible).
                scope_request = urllib.request.Request(
                    client.base_url + f"/api/autotest/suites/features/{scope['id']}", headers=headers)
                with urllib.request.urlopen(scope_request, timeout=90) as response: prepared_scope = json.load(response)
                assert prepared_scope.get("testPlanId"), prepared_scope
                assert {result["testCaseId"] for result in payload["results"]}.issubset(set(prepared_scope["automationTestIds"]))
                request = urllib.request.Request(client.base_url + "/api/autotest/runs", method="POST",
                          data=json.dumps(payload, ensure_ascii=False).encode("utf-8"),
                          headers=headers)
                try:
                    with urllib.request.urlopen(request, timeout=90) as response: run = json.load(response)
                except urllib.error.HTTPError as failure:
                    detail = failure.read().decode("utf-8", errors="replace")
                    raise RuntimeError(f"Local autotest import HTTP {failure.code}: {detail}") from failure
            report["run"] = run
            run_id = run.get("id") or run.get("runId")
            report["runReadback"] = client.request("GET", f"{PREFIX}/test-runs/{run_id}")
            assert not run.get("unmatched") and not run.get("outOfScope"), run
            expected_statuses = {r["testCaseId"]: r["status"] for r in payload["results"]}
            assert {r["testId"]: r["status"] for r in report["runReadback"]["items"]} == expected_statuses
            assert report["runReadback"]["environment"] == "dev"
        out.write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
        print(json.dumps(dict(endpoint=client.base_url, featureId=verified["id"], cases=len(saved_cases), run=report.get("run")), ensure_ascii=False))
    except Exception as error:
        out.write_text(json.dumps(dict(endpoint=client.base_url, error=str(error)), ensure_ascii=False, indent=2), encoding="utf-8")
        raise


if __name__ == "__main__":
    main()
