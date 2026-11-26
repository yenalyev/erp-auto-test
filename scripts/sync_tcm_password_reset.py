"""Idempotent password reset REQ/AC/TC sync and import of actual TestNG results.

Uses the approved endpoints directly because installed MCP configs point elsewhere.
Secrets are read from local config and never included in output or artifacts.
"""
import argparse
import json
import sys
import tomllib
import urllib.error
import urllib.parse
import urllib.request
import xml.etree.ElementTree as ET
from datetime import datetime, timezone, timedelta
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "docs/audits/2026-11-24/password-reset-dev-20261124-01"
FEATURE = "REQ-ADM-USERS-RESET"
DOC = ROOT / "docs/REQ-ADM-USERS-RESET.md"
PREFIX = "/api/ai/projects/1"
AC = {
    "AC-01": "На картці наявного користувача актор із правом зміни користувачів може підтвердити скидання пароля. Скасування не виконує запит і залишає пароль чинним.",
    "AC-02": "Скидання повертає непорожній тимчасовий пароль для вибраного користувача без символів l, I, 1, O, 0.",
    "AC-03": "Після скидання старий пароль не працює. Тимчасовий пароль примусово веде до заміни до доступу в ERP. Невідповідне підтвердження відхиляється. Після заміни новий пароль працює, старий і тимчасовий — ні.",
    "AC-04": "Повторне скидання анулює попередній тимчасовий пароль. Конкурентні скидання залишають рівно один чинний тимчасовий пароль без зміни контрольного користувача; конфлікт може отримати контрольовану відмову.",
    "AC-05": "Без права зміни користувачів кнопку не видно і прямий API заборонено; анонімний запит відхилено. Відмова не змінює пароль. Невідомий ID дає контрольовану клієнтську помилку без впливу на наявні профілі.",
    "AC-06": "Скидання не змінює профіль, права та іншого користувача. UI показує логін і маскований тимчасовий пароль із показом/приховуванням. Закритий діалог із секретом не відновлюється після reload.",
}
CASES = [
    ("TC-USR-RESET-001", "AC-02", "Алфавіт тимчасового пароля та ізоляція профілю і grants", "generatedAlphabetAndIsolation",
     "Створити ціль і контрольний профіль із постійними паролями; надати цілі users.read; зберегти профілі та grants. Виконати 24 POST reset-password без body; звірити ID/логін і кожний пароль, повторні GET і вхід контрольного користувача.",
     "Кожний пароль непорожній і без l,I,1,O,0; профілі, grants і контрольний пароль незмінні. Вибірка не доводить всі майбутні генерації."),
    ("TC-USR-RESET-002", "AC-03", "Обов'язкова заміна й одноразовість тимчасового пароля", "mandatoryChangeAndSingleUse",
     "Скинути пароль через POST без body; спробувати старий. У новій сесії ввійти тимчасовим, перевірити UPDATE_PASSWORD і недоступність ERP, відхилення mismatch; встановити власний. У нових сесіях повторити старий/тимчасовий/новий.",
     "Старий і спожитий тимчасовий паролі відхилені; до заміни ERP me=401; mismatch відхилений; новий пароль дає me=200 для цілі."),
    ("TC-USR-RESET-003", "AC-04", "Повторне скидання анулює попередній тимчасовий пароль", "secondResetInvalidatesFirstTemporaryPassword",
     "Двічі скинути пароль одного ізольованого користувача; в окремих browser contexts спробувати обидва результати.",
     "Паролі різні; перший відхилений, другий вимагає обов'язкової заміни без ERP-сесії."),
    ("TC-USR-RESET-004", "AC-05", "API забороняє reset читачеві й анонімному клієнту", "readOnlyAndAnonymousCannotReset",
     "Створити ціль і актора тільки з users.read; надіслати POST як читач і ANONYMOUS; повторити GET профілю й вхід поточним паролем цілі.",
     "Читач отримує 403 без пароля, анонімний — 401; профіль і пароль цілі незмінні."),
    ("TC-USR-RESET-005", "AC-05", "Невідомий користувач не змінює наявний профіль", "unknownUserDoesNotChangeExistingUser",
     "Зберегти контрольний профіль; як ADMIN надіслати reset на випадковий UUID, перечитати профіль і ввійти чинним паролем.",
     "Контрольований HTTP 4xx без credentials; контрольний профіль і пароль незмінні."),
    ("TC-USR-RESET-006", "AC-04", "Конкурентні скидання залишають один чинний пароль", "concurrentResetsLeaveOneUsableCredential",
     "Створити ціль і контроль; прогріти два незалежні API-клієнти. Випустити reset запити з barrier; зберегти початок/кінець. Перевірити кожний успішний credential новою сесією; перечитати обидва профілі й перевірити пароль контролю.",
     "HTTP-інтервали перекриваються; щонайменше один успіх і лише контрольовані конфлікти; рівно один повернутий credential веде до UPDATE_PASSWORD. ERP до заміни недоступна, профілі й контрольний пароль незмінні."),
    ("TC-UI-USR-RESET-001", "AC-01", "Скидання з форми користувача та перший вхід", "resetFromUserFormAndCompleteFirstLogin",
     "Як ADMIN відкрити створену картку, натиснути Скинути пароль і підтвердити. Перевірити POST без body, логін, маскування й показ/приховування. Закрити та reload. Увійти отриманим паролем, встановити свій і перевірити тимчасовий/новий у нових сесіях.",
     "POST=200, credentials цілі; пароль масковано, перемикач відповідає результату; закритий секрет не відновлюється. Вхід вимагає заміни до ERP; потім тимчасовий відхилений, новий працює."),
    ("TC-UI-USR-RESET-002", "AC-01", "Скасування reset зберігає поточний пароль", "cancelDoesNotSendResetOrChangePassword",
     "Відкрити створену картку як ADMIN, відкрити підтвердження і скасувати. Перезавантажити; перевірити перехоплені запити, профіль і вхід старим паролем.",
     "Reset POST не відправлено; профіль незмінний і поточний пароль працює."),
    ("TC-UI-USR-RESET-003", "AC-05", "Читач users.read не бачить кнопку reset", "readOnlyUserHasNoResetButton",
     "Створити читача лише з users.read, увійти ним і відкрити картку іншого ізольованого користувача.",
     "Картка доступна для читання, кнопка Скинути пароль відсутня."),
]


def save(name, data):
    OUT.mkdir(parents=True, exist_ok=True)
    (OUT / name).write_text("# Дані TCM\n\n```json\n" + json.dumps(data, ensure_ascii=False, indent=2) + "\n```\n", encoding="utf-8")


def sync(client, label):
    before = {"feature": client.get_optional(PREFIX + "/features/" + FEATURE), "cases": {}}
    for case in CASES:
        before["cases"][case[0]] = client.get_optional(PREFIX + "/test-cases/" + case[0])
    save(label + "-before.md", before)
    payload = dict(featureId=FEATURE, parentFeatureId="REQ-ADM-USERS", module="ADM",
                   title="Скинути пароль на формі користувача", priority="HIGH",
                   description="Одноразовий тимчасовий пароль без l,I,1,O,0 та обов'язкова заміна після входу.",
                   documentation=DOC.read_text(encoding="utf-8"))
    feature_path = PREFIX + "/features/" + FEATURE
    client.request("PUT" if before["feature"] else "POST", feature_path if before["feature"] else PREFIX + "/features", payload)
    feature = client.request("GET", feature_path)
    ac_ids = {}
    for key, text in AC.items():
        existing = next((a for a in feature.get("acceptanceCriteria", []) if a["acId"] == key), None)
        body = dict(featureId=FEATURE, text=text)
        if existing:
            result = client.request("PUT", PREFIX + "/acceptance-criteria/" + str(existing["id"]), body)
        else:
            result = client.request("POST", PREFIX + "/acceptance-criteria", dict(body, acKey=key))
        ac_ids[key] = result["id"]
    checks = {}
    for test_id, ac, title, method, action, expected in CASES:
        ui = test_id.startswith("TC-UI-")
        source = "src/test/java/com/erp/tests/" + ("ui/UserPasswordResetUiTest.java" if ui else "functional/access/UserPasswordResetApiTest.java")
        body = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=ac_ids[ac], title=title,
                    description=f"Автотест: {source}#{method}. Scope ERP: dev; credentials не зберігати в доказах.",
                    preconditions="ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
                    testData="Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
                    expectedResult=expected, status="ACTIVE", priority="HIGH", severity="MAJOR",
                    testType="UI" if ui else "FUNCTIONAL", tags="password-reset,automated,dev",
                    apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
                    steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                           dict(stepOrder=2, actionText="Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.", expectedText="Створені профілі disabled, активні grants відсутні.")])
        path = PREFIX + "/test-cases/" + test_id
        client.request("PUT" if before["cases"][test_id] else "POST", path if before["cases"][test_id] else PREFIX + "/test-cases", body)
        current = client.request("GET", path)
        assert current["featureId"] == FEATURE and current["acId"] == ac
        for field in ["title", "expectedResult", "status", "apiAutomationIds", "uiAutomationIds"]:
            assert current.get(field, []) == body[field], (test_id, field)
        assert len(current["steps"]) == 2
        checks[test_id] = current
    verified = client.request("GET", feature_path)
    assert verified["documentation"] == payload["documentation"]
    assert {a["acId"]:a["text"] for a in verified["acceptanceCriteria"]} == AC
    save(label + "-verified.md", dict(endpoint=client.base_url, feature=verified, cases=checks, verified=True))
    print(label, "verified feature", verified["id"], "AC", len(AC), "TC", len(checks), flush=True)
    return verified


def results_from_xml(path, expected_count):
    root = ET.parse(path).getroot()
    methods = {}
    for case in CASES:
        methods[case[3]] = case[0]
    methods.update(usersListLanding="TC-UI-USR-001", viewUserDetail="TC-UI-USR-005",
                   editUserFirstName="TC-UI-USR-006", sidebarNavigationToUsers="TC-UI-USR-008")
    results = []
    configs = []
    for method in root.findall(".//test-method"):
        if method.get("is-config") == "true":
            if method.get("status") != "PASS": configs.append(dict(method=method.get("name"), status=method.get("status")))
            continue
        if method.get("name") not in methods: continue
        status = {"PASS":"PASS", "FAIL":"FAIL", "SKIP":"SKIPPED"}[method.get("status")]
        message = method.findtext("exception/message")
        timestamp = method.get("finished-at").replace("Z", "+00:00")
        timestamp = timestamp.replace(" EEST", "+03:00").replace(" EET", "+02:00")
        executed = datetime.fromisoformat(timestamp)
        # This audit is dated 2026-11-24: Kyiv is EET (UTC+02); Windows Python has no tzdata.
        executed_local = executed.astimezone(timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat()
        results.append(dict(testCaseId=methods[method.get("name")], status=status,
                            durationMs=int(method.get("duration-ms", "0")), errorMessage=message,
                            executedAt=executed_local))
    assert len(results) == expected_count, (len(results), [r["testCaseId"] for r in results])
    return results, configs


def main():
    sys.stdout.reconfigure(encoding="utf-8")
    args = argparse.ArgumentParser()
    args.add_argument("--results", type=Path)
    args.add_argument("--run-id", default="password-reset-dev-20261124-01")
    args.add_argument("--only", choices=["prod","stage"])
    args.add_argument("--expected-count", type=int, default=13)
    args.add_argument("--verify-current", action="store_true")
    options = args.parse_args()
    cfg = tomllib.loads((Path.home()/".codex/config.toml").read_text(encoding="utf-8"))
    for label, base, server in [("prod", "http://tcm.local", "tcm-ai-prod"), ("stage", "http://localhost:18100", "tcm-ai")]:
        if options.only and options.only != label: continue
        try:
            client = TcmClient(base, cfg["mcp_servers"][server]["env"]["TCM_AI_TOKEN"])
            if options.verify_current:
                current = {}
                for test_id in [c[0] for c in CASES] + ["TC-UI-USR-001", "TC-UI-USR-005", "TC-UI-USR-006", "TC-UI-USR-008"]:
                    case = client.request("GET", PREFIX + "/test-cases/" + test_id)
                    assert case["executionStatus"] == "PASS", (test_id, case["executionStatus"])
                    assert case["automation"]
                    current[test_id] = {field:case.get(field) for field in ["id","testId","featureId","acId","automation","apiAutomationIds","uiAutomationIds","executionStatus","executionStatusAt"]}
                feature = client.request("GET", PREFIX + "/features/" + FEATURE)
                assert feature["documentation"] == DOC.read_text(encoding="utf-8")
                save(label + "-final-state.md", dict(endpoint=base, featureId=feature["id"], cases=current, verified=True))
                print(label, "final state verified: 13 PASS with automation links", flush=True)
            elif options.results:
                results, configs = results_from_xml(options.results, options.expected_count)
                feature_cases = {case[0] for case in CASES}
                for scope, business_id, subset in [
                    ("feature", FEATURE, [r for r in results if r["testCaseId"] in feature_cases]),
                    ("regression", "REQ-ADM-USERS", [r for r in results if r["testCaseId"] not in feature_cases])
                ]:
                    if not subset: continue
                    owner = client.request("GET", PREFIX + "/features/" + business_id)
                    body = dict(remoteRunId=options.run_id + "-" + scope,
                                runName="Скидання пароля — ERP dev — " + scope,
                                featureId=owner["id"], environment="dev", suite="users", results=subset)
                    save(options.run_id + "-" + label + "-" + scope + "-import.md", dict(request=body, configurationFailures=configs))
                    try:
                        imported = client.request("POST", PREFIX + "/test-runs/import", body)
                    except RuntimeError as error:
                        if label != "stage" or "HTTP 405" not in str(error): raise
                        # Stage version exposes result publication only via the runner API.
                        env = {}
                        for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
                            key, sep, value = line.partition("=")
                            if sep and not key.strip().startswith("#"): env[key.strip()] = value.strip().strip("\"'")
                        # Resolve/commit the new feature plan before import's REQUIRES_NEW run resolver.
                        # Otherwise stage creates a plan inside the outer transaction and cannot see it.
                        suite_request = urllib.request.Request(base + "/api/autotest/suites/features/" + str(owner["id"]),
                            headers={"X-TCM-Api-Token":env["TCM_AUTOTEST_TOKEN"]})
                        with urllib.request.urlopen(suite_request, timeout=30) as response: suite = json.load(response)
                        assert {r["testCaseId"] for r in subset}.issubset(set(suite["automationTestIds"]))
                        request = urllib.request.Request(base + "/api/autotest/runs", method="POST",
                            data=json.dumps(body, ensure_ascii=False).encode("utf-8"),
                            headers={"X-TCM-Api-Token":env["TCM_AUTOTEST_TOKEN"], "Content-Type":"application/json; charset=utf-8"})
                        try:
                            with urllib.request.urlopen(request, timeout=30) as response: imported = json.load(response)
                        except urllib.error.HTTPError as failure:
                            raise RuntimeError("Stage runner HTTP " + str(failure.code) + ": "
                                               + failure.read().decode("utf-8", errors="replace")) from None
                    assert imported["matched"] == len(subset) and not imported.get("unmatched") and not imported.get("outOfScope"), imported
                    run = client.request("GET", PREFIX + "/test-runs/" + str(imported["runId"]))
                    assert run["environment"] == "dev"
                    assert {r["testId"]:r["status"] for r in run["items"]} == {r["testCaseId"]:r["status"] for r in subset}
                    save(options.run_id + "-" + label + "-" + scope + "-run-verified.md", dict(endpoint=base, imported=imported, run=run, configurationFailures=configs, verified=True))
                    print(label, scope, "verified run", imported["runId"], "results", len(subset), flush=True)
            else:
                sync(client, label)
        except Exception as error:
            save(label + "-blocked.md", dict(endpoint=base, error=str(error)))
            print(label, "BLOCKED", type(error).__name__, str(error)[:500], flush=True)


if __name__ == "__main__": main()
