"""Extract actual TestNG PDF results and retain failure screenshots for TCM/reporting."""
import argparse
import json
import re
import shutil
import subprocess
import xml.etree.ElementTree as ET
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--test-output", default="target/tech-map-pdf-dev-final")
    parser.add_argument("--additional-test-output", action="append", default=[])
    parser.add_argument("--framework-test-output")
    args = parser.parse_args()
    xml_path = ROOT / args.test_output / "surefire-reports/testng-results.xml"
    trees = [ET.parse(xml_path).getroot()] + [ET.parse(ROOT / path / "surefire-reports/testng-results.xml").getroot()
                                             for path in args.additional_test_output]
    mapping = {}
    for source in [ROOT / "src/test/java/com/erp/tests/functional/tech_map/TechMapPdfApiTest.java",
                   ROOT / "src/test/java/com/erp/tests/ui/TechMapPdfUiTest.java"]:
        mapping.update({method: test_id for test_id, method in re.findall(
            r'@TestCaseId\("([^"]+)"\)[\s\S]*?public void (\w+)\(', source.read_text(encoding="utf-8"))})
    rows = []
    for method in [m for tree in trees for m in tree.findall(".//test-method")]:
        if method.get("is-config") == "true":
            continue
        name = method.get("name")
        assert name in mapping, name
        error = (method.findtext("exception/message") or "").strip()
        # TestNG reports local Kyiv time with EEST/UTC label; import expects local ISO without offset.
        executed = method.get("started-at", "").rsplit(" ", 1)[0]
        rows.append(dict(testCaseId=mapping[name], method=name, status=method.get("status"),
                         durationMs=int(method.get("duration-ms", "0")), executedAt=executed,
                         errorMessage=error or None))
    # Later explicit reruns supersede the same case from an earlier complete suite.
    rows = list({row["testCaseId"]: row for row in rows}.values())
    assert len(rows) == len(mapping) and len({row["testCaseId"] for row in rows}) == len(mapping)
    latest = {}
    allure_dir = ROOT / "target/allure-results"
    try:
        matches = subprocess.run(["rg", "-l", "TechMapPdf(Api|Ui)Test", str(allure_dir),
                                  "-g", "*-result.json"], capture_output=True, text=True, check=False)
        if matches.returncode not in (0, 1):
            raise RuntimeError(matches.stderr)
        paths = [Path(line) for line in matches.stdout.splitlines() if line]
    except FileNotFoundError:
        paths = allure_dir.glob("*-result.json")
    for path in paths:
        try:
            result = json.loads(path.read_text(encoding="utf-8"))
        except (ValueError, OSError):
            continue
        name = result.get("fullName", "").rsplit(".", 1)[-1]
        if name in mapping and (name not in latest or result.get("start", 0) > latest[name].get("start", 0)):
            latest[name] = result
    audit = ROOT / "docs/audits/2026-10-16"
    evidence = audit / "tech-map-pdf-evidence"
    evidence.mkdir(parents=True, exist_ok=True)
    for row in rows:
        result = latest.get(row["method"], {})
        images = [a for a in result.get("attachments", []) if a.get("type") == "image/png"]
        if row["status"] == "FAIL" and images:
            source = ROOT / "target/allure-results" / images[-1]["source"]
            target = evidence / f"{row['testCaseId']}.png"
            shutil.copyfile(source, target)
            row["screenshot"] = str(target.relative_to(audit)).replace("\\", "/")
        elif row["status"] == "PASS":
            stale = evidence / f"{row['testCaseId']}.png"
            if stale.exists():
                stale.unlink()
    configurations = [m for tree in trees for m in tree.findall(".//test-method")
                      if m.get("is-config") == "true" and m.get("status") != "PASS"]
    report = dict(environment="dev", suite="tech-map-pdf", total=len(rows),
                  counts=dict(Counter(r["status"] for r in rows)), configurationFailures=len(configurations),
                  sources=[args.test_output, *args.additional_test_output], results=rows)
    if args.framework_test_output:
        framework = ET.parse(ROOT / args.framework_test_output / "surefire-reports/testng-results.xml").getroot()
        report["framework"] = {key: int(framework.get(key, "0")) for key in ("total", "passed", "failed", "skipped")}
    (audit / "tech-map-pdf-dev-results.json").write_text(json.dumps(report, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    lines = ["# Прогін PDF техкарт на dev", "", "Дата: 16 жовтня 2026 року. ERP: https://dev.cukerochka.sbs.", "",
             f"Результат: {len(rows)} тестів; " + "; ".join(f"{key}: {count}" for key, count in report["counts"].items()) + ".", "",
             f"Помилки setup/cleanup: {len(configurations)}.", "",
             "Підсумок об'єднує надані TestNG XML. Для повторених ID враховано останній результат.", "",
             "Джерела TestNG: " + ", ".join(f"`{path}/surefire-reports/testng-results.xml`" for path in report["sources"]) + ".", "",
             "## Виявлені проблеми", ""]
    failed = [row for row in rows if row["status"] == "FAIL"]
    for row in failed:
        lines.append(f"- {row['testCaseId']}: {row['method']} — FAIL. Фактична помилка та доказ наведені нижче.")
    if not failed:
        lines.append("У виконаних сценаріях помилок не виявлено.")
    lines.extend(["", "## Результати", ""])
    for row in rows:
        lines.append(f"- {row['testCaseId']} — {row['status']} ({row['durationMs']} мс).")
        if row["errorMessage"]:
            lines.extend(["", "```text", row["errorMessage"], "```", ""])
        if row.get("screenshot"):
            lines.extend([f"![{row['testCaseId']}]({row['screenshot']})", ""])
    if report.get("framework"):
        summary = report["framework"]
        lines.extend(["", "## Перевірка фреймворку", "",
                      f"{summary['passed']}/{summary['total']} PASS; FAIL={summary['failed']}, SKIP={summary['skipped']}. Перевірено JSON+file multipart, таймаути/маскування та включення нових класів у regression.", ""])
    lines.extend(["", "## TCM", "", "[REQ-MFG-PDF](http://tcm.lab/projects/1?feature=157): документація, 8 AC, 25 ACTIVE кейсів з automation=true. Фактичний Test Run імпортується окремо через MCP; статуси FAIL зберігаються.", "",
                  "## Відтворення", "", "```powershell",
                  "mvn test '-Denv=dev' '-Dsuite=tech-map-pdf' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dtest.output.directory=target/tech-map-pdf-dev-final'",
                  "```", "", "Джерело: фактичний TestNG XML поточного прогону; FAIL зберігаються як FAIL. Тести перевіряють очікувану поведінку й не змінюють продукт.", ""])
    (audit / "tech-map-pdf-dev-report.md").write_text("\n".join(lines), encoding="utf-8")
    print(json.dumps({key: value for key, value in report.items() if key != "results"}, ensure_ascii=False))


if __name__ == "__main__":
    main()
