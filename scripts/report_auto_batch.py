"""Collect the latest actual TestNG result for the batch-number plan, excluding configuration methods."""
import argparse
import collections
import json
import pathlib
import re
import xml.etree.ElementTree as ET

ROOT = pathlib.Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-16"


def collect(report_paths):
    sources = [
        ROOT / "src/test/java/com/erp/tests/ui/ProductionBatchRecipeConsistencyUiTest.java",
        ROOT / "src/test/java/com/erp/tests/ui/DisassembleBatchNumberUiTest.java",
        ROOT / "src/test/java/com/erp/tests/functional/production/ProductionBatchRecipeConsistencyTest.java",
    ]
    ids = {}
    for source in sources:
        for test_id, method in re.findall(
            r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void (\w+)\(',
            source.read_text(encoding="utf-8-sig"),
        ):
            ids[(source.stem, method)] = test_id
    result = {}
    for report in report_paths:
        tree = ET.parse(report)
        for cls in tree.iter("class"):
            for method in cls.findall("test-method"):
                if method.get("is-config") == "true":
                    continue
                test_id = ids.get((cls.get("name").split(".")[-1], method.get("name")))
                if not test_id:
                    continue
                status = {"PASS": "PASS", "FAIL": "FAIL", "SKIP": "SKIPPED"}[method.get("status")]
                message = " ".join((method.findtext("exception/message") or "").split())[:1200] if status != "PASS" else None
                result[test_id] = {
                    "testCaseId": test_id,
                    "method": method.get("name"),
                    "class": cls.get("name"),
                    "status": status,
                    "durationMs": int(method.get("duration-ms", "0")),
                    "executedAt": method.get("started-at", "").split()[0],
                    "errorMessage": message,
                    "sourceReport": str(pathlib.Path(report).relative_to(ROOT)),
                }
    return sorted(result.values(), key=lambda row: row["testCaseId"])


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("reports", nargs="+")
    args = parser.parse_args()
    rows = collect([ROOT / path for path in args.reports])
    summary = {"environment": "dev", "results": rows, "counts": dict(collections.Counter(r["status"] for r in rows))}
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / "auto-batch-dev-results.json").write_text(json.dumps(summary, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"count": len(rows), "counts": summary["counts"], "failures": [
        {"testCaseId": r["testCaseId"], "status": r["status"], "message": (r["errorMessage"] or "")[:250]}
        for r in rows if r["status"] != "PASS"
    ]}, ensure_ascii=False, indent=2))
