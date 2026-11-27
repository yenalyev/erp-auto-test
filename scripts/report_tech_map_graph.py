"""Extract this graph suite's real TestNG/Allure results and retain safe evidence."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-28"


def attachments(node):
    yield from node.get("attachments", [])
    for step in node.get("steps", []):
        yield from attachments(step)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", default="target/tm-graph-dev")
    parser.add_argument("--execution", default="tech-map-graph-dev-20261028-01")
    parser.add_argument("--expected-count", type=int, default=8)
    parser.add_argument("--allure", help="Optional separate Allure directory for a targeted rerun")
    parser.add_argument("--xml", help="Archived TestNG XML, if the build directory has already been reused")
    parser.add_argument("--date", default="2026-10-28", help="Execution date in Europe/Kyiv")
    args = parser.parse_args()
    global AUDIT
    AUDIT = ROOT / "docs/audits" / args.date
    output = ROOT / args.output
    xml_path = ROOT / args.xml if args.xml else output / "surefire-reports/testng-results.xml"
    tree = ET.parse(xml_path).getroot()
    mapping = {}
    for file in [ROOT / "src/test/java/com/erp/tests/functional/tech_map/TechMapGraphApiTest.java",
                 ROOT / "src/test/java/com/erp/tests/ui/TechMapGraphUiTest.java"]:
        mapping.update({method: tc for tc, method in re.findall(
            r'@TestCaseId\("([^\"]+)"\)[\s\S]*?public void (\w+)\(', file.read_text(encoding="utf-8"))})
    allure = {}
    # Preserve execution history from before AC-03 was superseded by the user's screenshot.
    mapping["alternativeGroupElementsHaveIndigoBorder"] = "TC-TM-GRAPH-UI-005"
    allure_dir = ROOT / args.allure if args.allure else output / "allure-results"
    for path in allure_dir.glob("*-result.json"):
        result = json.loads(path.read_text(encoding="utf-8"))
        method = result.get("fullName", "").rsplit(".", 1)[-1]
        if method in mapping:
            allure[method] = result
    evidence = AUDIT / args.execution
    evidence.mkdir(parents=True, exist_ok=True)
    if xml_path.resolve() != (evidence / "testng-results.xml").resolve():
        shutil.copyfile(xml_path, evidence / "testng-results.xml")
    rows, details = [], []
    for method in tree.findall(".//test-method"):
        if method.get("is-config") == "true":
            continue
        name = method.get("name")
        assert name in mapping, name
        result = allure.get(name)
        # This dated audit runs on 28 October 2026, when Europe/Kyiv is UTC+02:00.
        # Use a fixed historical offset so Windows does not need the optional tzdata package.
        executed = (datetime.fromtimestamp(result["start"] / 1000, timezone(timedelta(hours=2))).isoformat(timespec="seconds")[:19]
                    if result else method.get("started-at", "")[:19])
        assert executed.startswith(args.date), executed
        status = {"SKIP": "SKIPPED"}.get(method.get("status"), method.get("status"))
        error = (method.findtext("exception/message") or "").strip()
        row = dict(testCaseId=mapping[name], status=status, durationMs=int(method.get("duration-ms", "0")),
                   executedAt=executed, errorMessage=error or None)
        rows.append(row)
        details.extend([f"## {mapping[name]} — {status}", "", f"Метод: `{name}`; час {executed} Europe/Kyiv; {row['durationMs']} мс.", ""])
        if error:
            details.extend(["```text", error, "```", ""])
        copied = 0
        for attachment in attachments(result or {}):
            source = allure_dir / attachment["source"]
            if attachment.get("type") == "image/png" and source.exists():
                copied += 1
                target = evidence / f"{mapping[name]}-{copied}.png"
                shutil.copyfile(source, target)
                details.extend([f"![{attachment['name']}]({args.execution}/{target.name})", ""])
    assert len(rows) == args.expected_count and len({r["testCaseId"] for r in rows}) == args.expected_count
    configs = [m for m in tree.findall(".//test-method") if m.get("is-config") == "true" and m.get("status") != "PASS"]
    cleanup = [m for m in tree.findall(".//test-method") if m.get("name") == "cleanupGraph"]
    counts = dict(Counter(row["status"] for row in rows))
    run = dict(remoteRunId=args.execution, runName=f"Техкарти: граф/дерево — dev {args.date}", environment="dev",
               suite="tech-map-graph", featureId=188, buildName="Maven Java 21", results=rows)
    (AUDIT / f"{args.execution}-run.json").write_text(json.dumps(run, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    summary = ["# Фактичні результати suite графа техкарт", "", f"Execution: {args.execution}; ERP dev.", "",
               f"Результати: {counts}. Configuration failures/skips: {len(configs)}.", "",
               f"Cleanup hooks: {[m.get('status') for m in cleanup]}.", "",
               f"[TestNG XML]({args.execution}/testng-results.xml)", "", *details]
    for config in configs:
        summary.extend([f"## Configuration {config.get('name')} — {config.get('status')}", "", "```text",
                        config.findtext("exception/message") or "", "```", ""])
    (AUDIT / f"{args.execution}-results.md").write_text("\n".join(summary), encoding="utf-8")
    print(json.dumps(dict(counts=counts, configurationIssues=len(configs), cleanup=[m.get("status") for m in cleanup])))


if __name__ == "__main__":
    main()
