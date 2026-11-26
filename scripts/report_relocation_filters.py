#!/usr/bin/env python3
"""Build an execution summary and TCM import payload from actual TestNG XML only."""
import argparse
from collections import Counter
from datetime import datetime
import json
from pathlib import Path
import xml.etree.ElementTree as ET

from sync_tcm_relocation_filters import METHODS


def summarize(report: Path, remote_run_id: str, feature_db_id: int):
    root = ET.parse(report).getroot()
    names = {
        name: f"TC-REL-FLT-{layer}-{index:03}"
        for layer, methods in METHODS.items()
        for index, name in enumerate(methods, 1)
    }
    executions, configurations = [], []
    for test_class in root.findall(".//class"):
        if test_class.attrib.get("name", "").split(".")[-1] not in (
            "RelocationFiltersApiTest", "RelocationFiltersUiTest"
        ):
            continue
        for method in test_class.findall("test-method"):
            item = dict(
                method=method.attrib["name"], status=method.attrib.get("status"),
                durationMs=int(method.attrib.get("duration-ms", 0)),
                startedAt=method.attrib.get("started-at"),
                parameters=[(node.text or "").strip() for node in method.findall("./params/param/value")],
                message=(method.findtext("./exception/message") or "").strip()[:3000],
            )
            if method.attrib.get("is-config") == "true":
                if item["status"] == "FAIL": configurations.append(item)
            elif item["method"] in names:
                item["testId"] = names[item["method"]]
                executions.append(item)
    if len(executions) != 47:
        raise RuntimeError(f"Expected 47 actual executions, got {len(executions)}")
    results = []
    for test_id in sorted(set(names.values())):
        group = [item for item in executions if item["testId"] == test_id]
        if not group: raise RuntimeError(f"No execution for {test_id}")
        status = "FAIL" if any(item["status"] == "FAIL" for item in group) else (
            "PASS" if all(item["status"] == "PASS" for item in group) else "BLOCKED"
        )
        errors = [f"{item['parameters'] or item['method']}: {item['message']}"
                  for item in group if item["status"] != "PASS"]
        results.append(dict(testCaseId=test_id, status=status,
                            durationMs=sum(item["durationMs"] for item in group),
                            errorMessage="\n".join(errors)[:5000] if errors else None))
    return dict(
        source=str(report), generatedAt=datetime.now().astimezone().isoformat(),
        counts=dict(Counter(item["status"] for item in executions)),
        configurationFailures=configurations, executions=executions,
        tcmImport=dict(projectId=1, featureId=feature_db_id, environment="dev",
                       runName="Relocation filters — ERP dev", suite="relocation-filters",
                       remoteRunId=remote_run_id, results=results),
    )


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("testng_xml", type=Path)
    parser.add_argument("--remote-run-id", required=True)
    parser.add_argument("--feature-db-id", type=int, required=True)
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    summary = summarize(args.testng_xml, args.remote_run_id, args.feature_db_id)
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(summary, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(json.dumps(dict(counts=summary["counts"], configurationFailures=len(summary["configurationFailures"]),
                         cases=len(summary["tcmImport"]["results"])), ensure_ascii=False))
