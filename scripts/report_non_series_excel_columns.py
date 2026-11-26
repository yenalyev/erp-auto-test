"""Preserve TestNG outcomes and downloaded XLSX/screenshots for the Excel column contract."""
import argparse
from collections import Counter
from datetime import datetime, timezone, timedelta
import json
from pathlib import Path
import re
import shutil
import tomllib
import urllib.request
import xml.etree.ElementTree as ET
from zoneinfo import ZoneInfo, ZoneInfoNotFoundError
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-29"
try:
    KYIV = ZoneInfo("Europe/Kyiv")
except ZoneInfoNotFoundError:
    # This dated report is after the 2026 autumn clock change; TestNG records EET.
    KYIV = timezone(timedelta(hours=2))


def report(build, interrupted=False):
    build = build.resolve()
    tree = None if interrupted else ET.parse(build / "surefire-reports/testng-results.xml")
    methods = {}
    for source in [ROOT / "src/test/java/com/erp/tests/functional/non_series_production/NonSeriesExcelExportApiTest.java",
                   ROOT / "src/test/java/com/erp/tests/ui/NonSeriesExcelExportUiTest.java"]:
        for test_id, method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId).)*?public void (\w+)\(',
                                         source.read_text(encoding="utf-8"), re.S):
            methods[method] = test_id
    # Preserve the stable TC ID in historical results before the agreed status removal.
    methods["filtersByStatus"] = "TC-NSP-XLSX-API-003"
    results, configurations, evidence = [], [], []
    for method in tree.iter("test-method") if tree is not None else []:
        status = method.get("status")
        error = (method.findtext("exception/message") or "").strip()
        if method.get("is-config") == "true":
            if status != "PASS":
                configurations.append(dict(method=method.get("name"), status=status, message=error))
            continue
        if method.get("name") not in methods:
            continue
        executed = datetime.fromisoformat(method.get("started-at").split(" ")[0].replace("Z", "+00:00"))
        if executed.tzinfo is None:
            executed = executed.replace(tzinfo=KYIV)
        assert executed.astimezone(KYIV).date().isoformat() == AUDIT.name
        executed = executed.astimezone(KYIV).replace(tzinfo=None).isoformat()
        results.append(dict(testCaseId=methods[method.get("name")],
                            status={"PASS": "PASS", "FAIL": "FAIL", "SKIP": "SKIPPED"}[status],
                            durationMs=int(method.get("duration-ms", "0")), executedAt=executed,
                            errorMessage=error[:10000] or None))
    destination = AUDIT / (build.name + "-evidence")
    destination.mkdir(parents=True, exist_ok=True)

    def visit(item, test_id):
        for attachment in item.get("attachments", []):
            if attachment.get("type") in ["image/png", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"]:
                source = build / "allure-results" / attachment["source"]
                target = destination / (test_id + "-" + attachment["source"])
                shutil.copy2(source, target)
                evidence.append(dict(testCaseId=test_id, label=attachment["name"],
                                     file=str(target.relative_to(AUDIT))))
        for step in item.get("steps", []):
            visit(step, test_id)

    for file in (build / "allure-results").glob("*-result.json"):
        item = json.loads(file.read_text(encoding="utf-8"))
        match = re.search(r"TC-NSP-XLSX-(?:API|UI)-\d+", item.get("name", ""))
        if match:
            visit(item, match[0])
            if interrupted:
                results.append(dict(testCaseId=match[0], status={"passed":"PASS", "failed":"FAIL", "broken":"FAIL", "skipped":"SKIPPED"}[item["status"]],
                                    durationMs=item["stop"]-item["start"],
                                    executedAt=datetime.fromtimestamp(item["start"]/1000,KYIV).replace(tzinfo=None).isoformat(),
                                    errorMessage=item.get("statusDetails",{}).get("message")))
    if interrupted:
        reason = "ERP dev returned HTTP 502/503 during API cleanup and UI authentication; run stopped after confirmed outage. UI not executed; cleanup incomplete."
        configurations.append(dict(method="cleanupExportData / UI setup",status="INCOMPLETE",message=reason))
        present = {r["testCaseId"] for r in results}
        for test_id in sorted(set(methods.values())-present):
            results.append(dict(testCaseId=test_id,status="BLOCKED",errorMessage=reason))
    ids = {r["testCaseId"] for r in results}
    if not interrupted and len(results) == 1:
        assert ids == {"TC-NSP-XLSX-API-011"}
    elif not interrupted and len(results) == 5:
        assert ids == {test_id for test_id in methods.values() if "-UI-" in test_id}
    else:
        assert len(results) in (15,16), len(results)
        assert len(ids) == len(results)
    payload = dict(remoteRunId=build.name, runName=build.name, buildName="NSP Excel columns",
                   environment="dev", suite="non-series-excel-export", featureId=154, results=results)
    null_result = next((r["status"] for r in results if r["testCaseId"] == "TC-NSP-XLSX-API-011"), "NOT_RUN")
    summary = dict(runId=build.name, counts=dict(Counter(r["status"] for r in results)),
                   configurationFailures=configurations, results=results, evidence=evidence,
                   nullDescriptionResult=null_result)
    AUDIT.mkdir(parents=True, exist_ok=True)
    for suffix, data in [("results", summary), ("tcm-import", payload)]:
        (AUDIT / (build.name + "-" + suffix + ".json")).write_text(
            json.dumps(data, ensure_ascii=False, indent=2), encoding="utf-8")
    if tree is not None:
        shutil.copy2(build / "surefire-reports/testng-results.xml", AUDIT / (build.name + "-testng.xml"))
    print(json.dumps(dict(run=build.name, counts=summary["counts"], configurations=len(configurations),
                          evidence=len(evidence))))


def sync_local(run_name):
    config = tomllib.loads((Path.home()/".codex/config.toml").read_text(encoding="utf-8"))
    client = TcmClient("http://localhost:18100",config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
    feature = client.request("GET","/api/ai/projects/1/features/REQ-NSP-EXCEL")
    payload = json.loads((AUDIT/(run_name+"-tcm-import.json")).read_text(encoding="utf-8"))
    payload["featureId"] = feature["id"]
    try:
        imported = client.request("POST","/api/ai/projects/1/test-runs/import",payload)
    except RuntimeError as error:
        if "HTTP 405" not in str(error):
            raise
        values = {}
        for line in (ROOT.parent/"tcm/.env").read_text(encoding="utf-8").splitlines():
            key, separator, value = line.partition("=")
            if separator and not key.lstrip().startswith("#"):
                values[key.strip()] = value.strip().strip("\"'")
        request = urllib.request.Request(client.base_url+"/api/autotest/runs",method="POST",
            data=json.dumps(payload,ensure_ascii=False).encode("utf-8"),
            headers={"X-TCM-Api-Token":values["TCM_AUTOTEST_TOKEN"],"Content-Type":"application/json; charset=utf-8"})
        with urllib.request.urlopen(request,timeout=60) as response:
            imported = json.load(response)
    assert imported["matched"] == len(payload["results"]) and not imported["unmatched"] and not imported["outOfScope"]
    saved = client.request("GET","/api/ai/projects/1/test-runs/"+str(imported["runId"]))
    assert saved["environment"] == "dev"
    assert {i["testId"]:i["status"] for i in saved["items"]} == {i["testCaseId"]:i["status"] for i in payload["results"]}
    (AUDIT/(run_name+"-local-tcm.json")).write_text(json.dumps(dict(endpoint=client.base_url,
        importResult=imported,saved=saved),ensure_ascii=False,indent=2),encoding="utf-8")
    print(json.dumps(dict(endpoint=client.base_url,runId=imported["runId"],verified=True)))


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("build", type=Path, nargs="+")
    parser.add_argument("--audit-date", default="2026-10-29", type=lambda value: datetime.fromisoformat(value).date().isoformat(),
                        help="Execution date in Europe/Kyiv; keep historical reports in their original directory")
    parser.add_argument("--interrupted",action="store_true")
    parser.add_argument("--sync-local",action="store_true",help="Import the already preserved payload and verify saved local TCM results")
    args=parser.parse_args()
    AUDIT = ROOT / "docs/audits" / args.audit_date
    for directory in args.build:
        if args.sync_local:
            sync_local(directory.name)
        else:
            report(directory,args.interrupted)
