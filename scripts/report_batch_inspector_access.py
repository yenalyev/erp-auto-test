"""Extract actual TestNG/Allure evidence; aggregate parameterized cases for TCM."""
import json
import re
import shutil
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / "docs/audits/2026-10-28"

def main():
    runid = sys.argv[1]
    build = ROOT / "target" / runid
    xml = build / "surefire-reports/testng-results.xml"
    tree = ET.parse(xml).getroot()
    mapping = {}
    for source in [ROOT / "src/test/java/com/erp/tests/functional/inventory/BatchInspectorApiTest.java",
                   ROOT / "src/test/java/com/erp/tests/ui/BatchInspectorUiTest.java",
                   ROOT / "src/test/java/com/erp/tests/ui/BatchInspectorAccessTest.java"]:
        for case, method in re.findall(r'@TestCaseId\("([^"]+)"\).*?public void (\w+)\(', source.read_text(encoding="utf-8"), re.S):
            mapping[method] = case
    cases = {}
    lines = [f"# Batch Inspector — {runid}", "", "Source: TestNG XML; environment ERP dev.", ""]
    configs = []
    for node in tree.findall(".//test-method"):
        method = node.get("name")
        status = node.get("status")
        message = " ".join((node.findtext("exception/message") or "").split())[:1600]
        if node.get("is-config") == "true":
            if status != "PASS": configs.append((method, status, message))
            elif method == "cleanupAccessScenario": lines.append("- cleanupAccessScenario: PASS (повторні GET користувачів, grants, локацій і партії).")
            continue
        case = mapping.get(method)
        if not case:
            continue
        params = [item.text for item in node.findall("params/param/value")]
        lines.append(f"- {case} / {method} {params}: **{status}**, {node.get('duration-ms')} ms" + (f"; {message}" if message else ""))
        entry = cases.setdefault(case, {"testCaseId": case, "status": "PASS", "durationMs": 0,
                                       "executedAt": node.get("started-at", "")[:19], "errorMessage": None})
        entry["durationMs"] += int(node.get("duration-ms", "0"))
        if status == "FAIL": entry["status"] = "FAIL"
        elif status == "SKIP" and entry["status"] != "FAIL": entry["status"] = "SKIPPED"
        if message:
            entry["errorMessage"] = ((entry["errorMessage"] or "") + str(params) + ": " + message + "\n")[:3500]
    lines += ["", "## Configuration failures", ""]
    lines += [f"- {method}: {status}; {message}" for method, status, message in configs] or ["Відсутні."]
    lines += ["", f"TestNG: total={tree.get('total')}, passed={tree.get('passed')}, failed={tree.get('failed')}, skipped={tree.get('skipped')}.", "", "## Allure screenshots", ""]
    index = 0
    for resultfile in sorted((build / "allure-results").glob("*-result.json")):
        result = json.loads(resultfile.read_text(encoding="utf-8"))
        if "BatchInspector" not in result.get("fullName", ""): continue
        def visit(obj):
            nonlocal index
            for attachment in obj.get("attachments", []):
                if attachment.get("type") != "image/png": continue
                source = build / "allure-results" / attachment["source"]
                if not source.exists(): continue
                index += 1
                dest = AUDIT / f"{runid}-screenshot-{index}.png"
                shutil.copy2(source, dest)
                lines.append(f"- [{attachment.get('name', source.name)}]({dest.name}) — {result.get('name')}")
            for step in obj.get("steps", []): visit(step)
        visit(result)
    evidence = AUDIT / f"{runid}-results.md"
    evidence.write_text("\n".join(lines) + "\n", encoding="utf-8")
    if cases:
        payload = {"projectId": 1, "featureId": 137, "remoteRunId": runid,
                   "environment": "dev", "suite": "batch-inspector", "runName": "Інспектор партій: Відділ якості, Бухгалтерія та регресія",
                   "buildName": runid, "results": list(cases.values())}
        (ROOT / "target/batch-inspector-access-tcm-run.json").write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps({"total": tree.get("total"), "passed": tree.get("passed"), "failed": tree.get("failed"), "skipped": tree.get("skipped"), "configurationFailures": configs, "caseCount": len(cases), "evidence": str(evidence)}, ensure_ascii=False))

if __name__ == "__main__":
    main()
