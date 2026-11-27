"""Build the Cukrarnia edit payload or publish it to the explicitly selected stage TCM.

Production is published through the tcm-ai-prod MCP connector. Tokens never enter artifacts.
"""
import argparse
import hashlib
import json
import os
import re
import tomllib
import urllib.request
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = "REQ-MFG-CUK-EDIT"
AUDIT = ROOT / "docs/audits/2026-10-27"


def payload():
    documentation = (ROOT / "docs/REQ-MFG-CUK-EDIT.md").read_text(encoding="utf-8")
    criteria = [{"acKey": key, "text": text} for key, text in re.findall(
        r"^- \*\*(AC-\d+):\*\* (.+)$", documentation, re.M)]
    cases = []
    titles = ["Завантаження карти нащадка під Цукрарнею", "Перейменування без нової версії та перенесення",
              "Нова версія з однією або двома початковими локаціями", "Відхилення нульової норми та перетину ресурсів",
              "Заборона PUT для RESOURCE_VIEWER", "Закритий режим блокує збереження форми керівника",
              "Перейменування у UI без виходу з Цукрарні", "Зміна норми у UI без виходу з Цукрарні",
              "Скасування під Цукрарнею без мутацій", "Нульова норма залишає форму з помилкою",
              "Регресія редагування у власній локації"]
    outcomes = ["200; повний склад карти нащадка, незмінна сусідня карта.",
                "Нова назва; початкові id/groupId/version, ресурси, локації та єдина версія; сусідня карта незмінна.",
                "Новий id, groupId незмінний, version+1; усі початкові локації, output та альтернативи збережено. "
                "Стара версія лише в історії; нова активна; сусідня карта незмінна. PUT відповідає окремій схемі mutation response: id обов’язкові, display metadata можуть бути null; GET має заповнені дані.",
                "400 з errors; оригінал, історія та сусідня карта незмінні.",
                "403; оригінал, історія та сусідня карта незмінні.",
                "400 з повідомленням про закрите редагування; оригінал, історія та сусідня карта незмінні.",
                "Назва збережена, id/версія/склад/локації незмінні, робочий простір — Цукрарня; сусідня карта незмінна.",
                "Збережена нова версія з нормою 3 і початковими storageIds; історія збережена; робочий простір — Цукрарня; сусідня карта незмінна.",
                "Список під Цукрарнею; немає запитів мутації, змін оригіналу, історії чи сусідньої карти.",
                "Видима помилка, форма залишається відкритою; оригінал, історія та сусідня карта незмінні.",
                "Нова назва; початкові id/версія/склад/прив'язка; власна локація залишається вибраною; сусідня карта незмінна."]
    for test_id, ac, description in re.findall(
            r"^- \*\*(TC-TM-CUK-(?:API|UI)-\d+) / (AC-\d+)(?:, AC-\d+)?\.\*\* (.+)$",
            documentation, re.M):
        ui = "-UI-" in test_id
        cases.append({"featureId": FEATURE, "acKey": ac, "testId": test_id,
                      "title": titles[len(cases)], "description": description,
                      "preconditions": "ERP dev; ADMIN, RESOURCE_VIEWER; справжня Цукрарня з TSUK_PARENT_UNITS; "
                                       "власні дочірня/внучата локації, карта з альтернативами та сусідня карта. "
                                       "Для UI режим кореня відновлюється після тесту.",
                      "testData": "Унікальний marker tm-cuk; input=1, output=1; змінена норма=3. "
                                  "API-003: одна/дві локації; API-004: zero/overlap.",
                      "expectedResult": outcomes[len(cases)],
                      "status": "ACTIVE", "priority": "HIGH", "severity": "MAJOR",
                      "testType": "UI" if ui else "FUNCTIONAL", "tags": "tech-map,cukrarnia,automated",
                      "apiAutomationIds": [] if ui else [test_id],
                      "uiAutomationIds": [test_id] if ui else [],
                      "steps": [{"stepOrder": 1, "actionText": "Створити ізольовані дані фікстури під реальною Цукрарнею.",
                                 "expectedText": "Карта та сусідня карта доступні у своїх локаціях."},
                                {"stepOrder": 2, "actionText": description, "expectedText": outcomes[len(cases)]},
                                {"stepOrder": 3, "actionText": "Прибрати власні карти/версії, ресурси й локації; відновити режим кореня.",
                                 "expectedText": "Cleanup успішний; бізнесові карти не змінено."}]})
    assert len(criteria) == 6 and len(cases) == 11, (len(criteria), len(cases))
    return {"featureId": FEATURE, "parentFeatureId": "REQ-MFG-001",
            "title": "Техкарти — редагування під Цукрарнею",
            "description": "Редагування техкарт нащадків у робочому просторі Цукрарні без переходу на локацію карти; версії, прив'язки, права й валідація.",
            "documentation": documentation, "priority": "HIGH", "module": "MFG",
            "criteria": criteria, "cases": cases}


def sync_stage(expected):
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
    token = config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"]
    client = TcmClient("http://localhost:18100", token)
    prefix = "/api/ai/projects/1"
    path = f"{prefix}/features/{FEATURE}"
    before = client.get_optional(path)
    fields = {k: v for k, v in expected.items() if k not in ("criteria", "cases")}
    # Read the parent too before creating a nested requirement.
    client.request("GET", f"{prefix}/features/REQ-MFG-001")
    client.request("PUT" if before else "POST", path if before else f"{prefix}/features", fields)
    feature = client.request("GET", path)
    criteria = {ac["acId"]: ac for ac in feature["acceptanceCriteria"]}
    for criterion in expected["criteria"]:
        old = criteria.get(criterion["acKey"])
        if old:
            client.request("PUT", f"{prefix}/acceptance-criteria/{old['id']}", {"text": criterion["text"]})
        else:
            client.request("POST", f"{prefix}/acceptance-criteria", {"featureId": FEATURE, **criterion})
    verified = []
    for case in expected["cases"]:
        case_path = f"{prefix}/test-cases/{case['testId']}"
        old = client.get_optional(case_path)
        client.request("PUT" if old else "POST", case_path if old else f"{prefix}/test-cases", case)
        actual = client.request("GET", case_path)
        for key, value in case.items():
            if key == "acKey":
                assert actual["acId"] == value
            else:
                assert actual.get(key) == value, (case["testId"], key)
        assert actual["automation"]
        verified.append({"testId": actual["testId"], "id": actual["id"], "automation": True})
    actual = client.request("GET", path)
    for key, value in fields.items():
        assert actual.get(key) == value, key
    for criterion in expected["criteria"]:
        assert next(ac for ac in actual["acceptanceCriteria"] if ac["acId"] == criterion["acKey"])["text"] == criterion["text"]
    report = {"destination": "stage TCM", "baseUrl": client.base_url, "featureId": FEATURE,
              "featureDbId": actual["id"], "documentationVerified": True,
              "documentationSha256": hashlib.sha256(fields["documentation"].encode()).hexdigest(),
              "criteriaVerified": len(expected["criteria"]), "verifiedCases": verified}
    (AUDIT / "tm-cuk-tcm-stage-sync.json").write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding="utf-8")
    print(json.dumps(report, ensure_ascii=False))


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--stage", action="store_true")
    parser.add_argument("--stage-documentation-only", action="store_true")
    parser.add_argument("--stage-run", type=Path)
    parser.add_argument("--audit", type=Path, default=AUDIT)
    args = parser.parse_args()
    AUDIT = args.audit
    AUDIT.mkdir(parents=True, exist_ok=True)
    expected = payload()
    (AUDIT / "tm-cuk-tcm-payload.json").write_text(json.dumps(expected, ensure_ascii=False, indent=2), encoding="utf-8")
    if args.stage_run or args.stage_documentation_only:
        config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))
        client = TcmClient("http://localhost:18100", config["mcp_servers"]["tcm-ai"]["env"]["TCM_AI_TOKEN"])
        path = "/api/ai/projects/1/features/" + FEATURE
        before = client.request("GET", path)
        if args.stage_documentation_only:
            client.request("PUT", path, {"documentation": expected["documentation"]})
            after = client.request("GET", path)
            assert after["documentation"] == expected["documentation"]
            for key in ("id", "title", "description", "parentFeatureId", "priority", "status", "acceptanceCriteria"):
                assert after.get(key) == before.get(key), key
            report = {"destination": "stage TCM", "featureDbId": after["id"], "documentationVerified": True,
                      "documentationSha256": hashlib.sha256(after["documentation"].encode()).hexdigest(),
                      "otherFieldsPreserved": True}
            (AUDIT / "tm-cuk-tcm-stage-documentation-sync.json").write_text(json.dumps(report, indent=2), encoding="utf-8")
            print(json.dumps(report))
        if args.stage_run:
            run = json.loads(args.stage_run.read_text(encoding="utf-8"))
            assert run["environment"] == "dev" and run["suite"] == "tech-map-cukrarnia-edit"
            body = {**run, "featureId": before["id"]}
            try:
                imported = client.request("POST", "/api/ai/projects/1/test-runs/import", body)
            except RuntimeError as error:
                if "HTTP 405" not in str(error):
                    raise
                values = {}
                for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
                    key, separator, value = line.partition("=")
                    if separator and not key.lstrip().startswith("#"):
                        values[key.strip()] = value.strip().strip("\"'")
                token = os.environ.get("TCM_AUTOTEST_TOKEN") or values["TCM_AUTOTEST_TOKEN"]
                headers = {"X-TCM-Api-Token": token, "Content-Type": "application/json; charset=utf-8"}
                request = urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{before['id']}", headers=headers)
                with urllib.request.urlopen(request, timeout=90) as response:
                    suite = json.load(response)
                assert set(suite["automationTestIds"]) == {r["testCaseId"] for r in run["results"]}
                request = urllib.request.Request(f"{client.base_url}/api/autotest/runs", method="POST",
                                                 data=json.dumps(body, ensure_ascii=False).encode("utf-8"), headers=headers)
                with urllib.request.urlopen(request, timeout=90) as response:
                    imported = json.load(response)
            assert imported["matched"] == len(run["results"]), imported
            assert not imported.get("unmatched") and not imported.get("outOfScope"), imported
            run_id = imported.get("id", imported.get("runId"))
            assert run_id, imported
            actual = client.request("GET", f"/api/ai/projects/1/test-runs/{run_id}")
            assert actual["environment"] == "dev"
            assert actual["status"] == "COMPLETED"
            statuses = {item["testId"]: item["status"] for item in actual["items"]}
            assert statuses == {item["testCaseId"]: item["status"] for item in run["results"]}, statuses
            (AUDIT / "tm-cuk-tcm-stage-run.json").write_text(json.dumps(actual, ensure_ascii=False, indent=2), encoding="utf-8")
            print(json.dumps({"imported": imported, "readbackVerified": True}, ensure_ascii=False))
    elif args.stage:
        sync_stage(expected)
    else:
        print(json.dumps(expected, ensure_ascii=False))
