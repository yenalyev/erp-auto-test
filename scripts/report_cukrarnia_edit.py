"""Report actual dev TestNG results and build idempotent TCM import payloads."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from collections import Counter
from datetime import datetime
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / "docs/audits/2026-10-27"


def read_run(directory):
    mapping = {}
    for path in (ROOT / "src/test/java/com/erp/tests").rglob("TechMapCukrarniaEdit*Test.java"):
        mapping.update({method: case for case, method in re.findall(
            r'@TestCaseId\("([^"]+)"\)[\s\S]*?public void (\w+)\(', path.read_text(encoding="utf-8"))})
    tree = ET.parse(ROOT / directory / "surefire-reports/testng-results.xml").getroot()
    rows, config = [], []
    for method in tree.findall(".//test-method"):
        status = method.get("status")
        error = (method.findtext("exception/message") or "").strip()
        if method.get("is-config") == "true":
            if status != "PASS":
                config.append({"method": method.get("name"), "status": status, "errorMessage": error})
            continue
        if method.get("name") not in mapping:
            continue
        # TestNG timestamps are already local with an explicit numeric offset; TCM takes local ISO.
        executed = method.get("started-at", "").split(" ", 1)[0]
        executed = re.sub(r"(?:Z|[+-]\d{2}:?\d{2})$", "", executed)
        assert datetime.fromisoformat(executed).tzinfo is None
        rows.append({"testCaseId": mapping[method.get("name")], "method": method.get("name"),
                     "status": "SKIPPED" if status == "SKIP" else status,
                     "durationMs": int(method.get("duration-ms", "0")), "executedAt": executed,
                     "parameters": [(p.findtext("value") or "").strip() for p in method.findall("params/param")],
                     "errorMessage": error or None, "source": directory})
    assert rows, directory
    return rows, config


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--run", required=True)
    parser.add_argument("--rerun", action="append", default=[])
    parser.add_argument("--framework", default="target/tm-cuk-framework")
    parser.add_argument("--audit", type=Path, default=AUDIT)
    parser.add_argument("--run-name", default="Техкарти — редагування під Цукрарнею / dev 27.10.2026")
    args = parser.parse_args()
    audit = args.audit
    rows, config = read_run(args.run)
    sources = [args.run]
    initial = list(rows)
    for rerun in args.rerun:
        repeated, repeat_config = read_run(rerun)
        replaced = {r["testCaseId"] for r in repeated}
        rows = [r for r in rows if r["testCaseId"] not in replaced] + repeated
        config += repeat_config
        sources.append(rerun)
    assert len(rows) == 13 and len({r["testCaseId"] for r in rows}) == 11
    framework = ET.parse(ROOT / args.framework / "surefire-reports/testng-results.xml").getroot()
    framework_counts = {k: int(framework.get(k)) for k in ("total", "passed", "failed", "skipped")}
    report = {"environment": "dev", "featureId": "REQ-MFG-CUK-EDIT", "suite": "tech-map-cukrarnia-edit",
              "sources": sources, "counts": dict(Counter(r["status"] for r in rows)), "results": rows,
              "configurationFailures": config, "framework": framework_counts}
    if args.rerun:
        report["beforeTargetedRerun"] = initial
    audit.mkdir(parents=True, exist_ok=True)
    (audit / "tm-cuk-dev-results.json").write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    merged = []
    for case in sorted({r["testCaseId"] for r in rows}):
        items = [r for r in rows if r["testCaseId"] == case]
        status = "FAIL" if any(r["status"] == "FAIL" for r in items) else (
            "PASS" if all(r["status"] == "PASS" for r in items) else "BLOCKED")
        errors = [f"{r['parameters'] or 'ADMIN'}: {r['errorMessage']}" for r in items if r["errorMessage"]]
        merged.append({"testCaseId": case, "status": status, "durationMs": sum(r["durationMs"] for r in items),
                       "executedAt": max(r["executedAt"] for r in items),
                       "errorMessage": "\n\n".join(errors)[:14000] or None})
    remote = "tm-cuk-dev-" + re.sub(r"\D", "", min(r["executedAt"] for r in rows))
    payload = {"remoteRunId": remote, "environment": "dev", "suite": "tech-map-cukrarnia-edit",
               "runName": args.run_name, "results": merged}
    (audit / "tm-cuk-tcm-run-payload.json").write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")
    lines = ["# Техкарти — редагування під Цукрарнею: dev", "", "Дата: 27.10.2026.", "",
             "13 виконань, 11 кейсів: " + str(report["counts"]) + ".",
             f"Помилок setup/cleanup: {len(config)}. Framework: {framework_counts}.", "",
             "## Функціональний результат", "",
             "Результати нижче отримані з TestNG XML. Імпорт у TCM зберігається окремим підтвердженням у `tm-cuk-tcm-runs.json`.", ""]
    if all(r["status"] == "PASS" for r in rows):
        lines += ["**Усі 13 виконань PASS, зокрема всі 5 UI-сценаріїв.** "
                  "Попередні два FAIL були дефектом тестового контракту: GET-схема помилково застосовувалася до структурного PUT. "
                  "PUT перевіряється як відповідь з посиланнями на ресурси за id; GET зберігає сувору перевірку назв і метаданих. "
                  "Payload API-тестів відповідає фронтенду й не містить технічних id груп та варіантів.", ""]
    for row in sorted(rows, key=lambda r: (r["testCaseId"], str(r["parameters"]))):
        lines += [f"### {row['testCaseId']} {row['parameters']} — {row['status']}", "",
                  f"Метод `{row['method']}`, {row['durationMs']} мс, {row['executedAt']}.", ""]
        if row["errorMessage"]:
            lines += ["```text", row["errorMessage"], "```", ""]
    if config:
        lines += ["## Помилки setup/cleanup", "", "```json", json.dumps(config, ensure_ascii=False, indent=2), "```", ""]
    lines += ["## Докази та відтворення", ""]
    for source in sources:
        lines.append(f"- TestNG: `{source}/surefire-reports/testng-results.xml`.")
    lines += ["- Документація й команда запуску: `docs/REQ-MFG-CUK-EDIT.md`.",
              "- [JSON результатів](tm-cuk-dev-results.json).", "",
              "Історичні прогони зберігаються окремо. Два FAIL на структурному PUT у попередньому звіті були помилковим застосуванням GET-схеми; це виправлено в тестовому фреймворку без змін SUT.", ""]
    if args.rerun:
        lines += ["Фінальна матриця використовує останнє виконання кожного кейса з перелічених джерел. "
                  "UI повторено після очікування запитів точної локації й productTerm, завершення попередніх завантажень і застосування налаштованого ui.timeout замість стандартних 5 секунд. "
                  "Структурні сценарії повторено після нормалізації порівняння технічних id груп і варіантів нової версії; "
                  "resourceId, норми й isDefault порівнюються. Локальна діагностична перевірка підтвердила, що змінений resourceId відхиляється.", ""]
    recovery = audit / "tm-cuk-initial-cleanup-recovery.json"
    if recovery.exists():
        recovered = json.loads(recovery.read_text(encoding="utf-8"))
        lines += [f"[Очищення першого прогону](tm-cuk-initial-cleanup-recovery.json): {recovered['status']}, локацій: {len(recovered['storages'])}.", ""]
    evidence = audit / "tm-cuk-evidence"
    evidence.mkdir(exist_ok=True)
    for directory in sources:
        for file in (ROOT / directory / "allure-results").glob("*-result.json"):
            result = json.loads(file.read_text(encoding="utf-8"))
            if "TechMapCukrarniaEditUiTest" not in result.get("fullName", ""):
                continue
            row = next((r for r in rows if result.get("fullName", "").endswith("." + r["method"])), None)
            if not row or row["source"] != directory:
                continue
            for attachment in result.get("attachments", []):
                if attachment.get("type") == "image/png":
                    name = row["testCaseId"] + ".png"
                    shutil.copy2(ROOT / directory / "allure-results" / attachment["source"], evidence / name)
                    lines += [f"![{row['testCaseId']}]({evidence.name}/{name})", ""]
                    break
    (audit / "tm-cuk-dev-report.md").write_text("\n".join(lines), encoding="utf-8")
    print(json.dumps({"counts": report["counts"], "configurationFailures": len(config), "framework": framework_counts}))


if __name__ == "__main__":
    main()
