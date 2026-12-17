"""Idempotent 2FA requirements/cases sync and publication of actual TestNG results.

Uses approved TCM endpoints; installed MCP servers currently point elsewhere.
Tokens are read in memory and never written to artifacts.
"""
import argparse
import json
import sys
import tomllib
import urllib.request
import xml.etree.ElementTree as ET
from datetime import datetime
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = "REQ-ADM-USERS-2FA"
PREFIX = "/api/ai/projects/1"
DOC = ROOT / "docs/REQ-ADM-USERS-2FA.md"
OUT = None  # Selected per execution in main(); historical artifacts are never overwritten.
CASES = [
    ("TC-UI-USR-2FA-001", "AC-01", "Точний напис кнопки Скинути 2FA у профілі", "profileShowsRequested2faButtonLabel",
     "Як ADMIN відкрити Профіль створеного користувача; перевірити кнопку і точний напис.",
     "Кнопка видима з написом Скинути 2FA."),
    ("TC-UI-USR-2FA-002", "AC-02", "Скидання налаштованої 2FA й обов'язкове повторне налаштування", "resetRequiresNewAuthenticatorAndPreservesAccess",
     "Налаштувати TOTP цілі й контролю через browser OAuth CONFIGURE_TOTP. Зберегти профілі/grants; як ADMIN натиснути reset і підтвердити. Перевірити POST без body, success, наступний вхід і недоступність ERP до нового enrollment. Налаштувати новий TOTP; перевірити старий/новий код у новій сесії та чинний TOTP контролю; повторно GET профілі/grants.",
     "POST=200; нове налаштування обов'язкове до доступу ERP; старий код відхилено, новий дає вхід зі старим паролем. Профілі/grants незмінні, крім часу входу; контрольний TOTP працює."),
    ("TC-UI-USR-2FA-003", "AC-04", "Скасування не скидає налаштований TOTP", "cancellationKeepsExistingAuthenticator",
     "Налаштувати TOTP цілі; відкрити підтвердження, скасувати, reload. Перевірити кількість reset POST та вхід із поточним TOTP і повторний GET.",
     "POST не надсилається; TOTP і профіль збережено, крім часу входу."),
    ("TC-UI-USR-2FA-004", "AC-03", "Читач без users.update не бачить кнопку", "readOnlyUserCannotSeeResetButton",
     "Створити читача тільки з users.read; відкрити ним профіль іншого ізольованого користувача.",
     "Профіль доступний; кнопка reset відсутня."),
    ("TC-USR-2FA-001", "AC-04", "Повторний reset без OTP не змінює профілі й доступ", "repeatedResetWithoutOtpPreservesProfilesAndCredentials",
     "Створити ціль і контроль без TOTP; зберегти профілі та grants; двічі POST reset-mfa без body; повторно GET.",
     "Обидва POST=200, порожня відповідь; профілі/grants та контроль незмінні. Контракт наступного входу без початкового OTP цим не перевіряється."),
    ("TC-USR-2FA-002", "AC-03", "API не дозволяє скинути 2FA читачеві й анонімному клієнту", "readOnlyAndAnonymousResetAreDenied",
     "Налаштувати TOTP цілі. Як читач тільки з users.read та ANONYMOUS виконати POST; повторно GET; перевірити вхід із поточним TOTP.",
     "Читач=403, анонім=401; профіль/grants незмінні, чинний TOTP збережено."),
    ("TC-USR-2FA-003", "AC-04", "Невідомий ID повертає контрольовану помилку", "unknownUserReturnsControlledError",
     "Створити контроль; POST reset-mfa на випадковий UUID; повторно GET контроль.",
     "HTTP 4xx; контрольний профіль незмінний."),
    ("TC-USR-2FA-004", "AC-05", "Конкурентні скидання зберігають обов'язковий enrollment", "concurrentResetsKeepMandatoryEnrollment",
     "Налаштувати TOTP; зберегти профілі та grants цілі й контролю; прогріти два API-клієнти ADMIN; із barrier надіслати reset тієї самої цілі, зберегти UTC і монотонні інтервали. Наступний вхід; повторно GET профілі та grants цілі й контролю.",
     "HTTP перекриваються; щонайменше один 200, інші 200/409; HTTP 500 неприпустимий. Повторне налаштування обов'язкове до ERP; профілі та grants цілі й контролю незмінні, крім часу входу."),
]


def save(name, value):
    OUT.mkdir(parents=True, exist_ok=True)
    (OUT / name).write_text("# Дані TCM\n\n```json\n" + json.dumps(value, ensure_ascii=False, indent=2) + "\n```\n", encoding="utf-8")


def sync(client, label):
    feature_path = PREFIX + "/features/" + FEATURE
    before = client.get_optional(feature_path)
    previous_cases = {tc[0]: client.get_optional(PREFIX + "/test-cases/" + tc[0]) for tc in CASES}
    save(label + "-before.md", dict(feature=before, cases=previous_cases))
    payload = dict(featureId=FEATURE, parentFeatureId="REQ-ADM-USERS", title="Скинути 2FA у профілі користувача",
                   module="ADM", priority="HIGH", description="Адміністратор із правом керування користувачами скидає 2FA; наступний вхід вимагає повторного налаштування.",
                   documentation=DOC.read_text(encoding="utf-8"))
    client.request("PUT" if before else "POST", feature_path if before else PREFIX + "/features", payload)
    feature = client.request("GET", feature_path)
    criteria = {}
    for line in payload["documentation"].splitlines():
        if not line.startswith("- **AC-"): continue
        key, text = line.removeprefix("- **").split(".** ", 1)
        existing = next((ac for ac in feature["acceptanceCriteria"] if ac["acId"] == key), None)
        body = dict(featureId=FEATURE, text=text)
        ac = client.request("PUT", PREFIX + "/acceptance-criteria/" + str(existing["id"]), body) if existing else client.request("POST", PREFIX + "/acceptance-criteria", dict(body, acKey=key))
        criteria[key] = ac["id"]
    verified = {}
    for test_id, ac, title, method, action, expected in CASES:
        ui = test_id.startswith("TC-UI-")
        source = "src/test/java/com/erp/tests/" + ("ui/UserMfaResetUiTest.java" if ui else "functional/access/UserMfaResetApiTest.java")
        body = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=criteria[ac], title=title,
                    description=f"Автотест: {source}#{method}; suites user-2fa/users; ERP dev.",
                    preconditions="ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
                    expectedResult=expected, status="ACTIVE", priority="HIGH", severity="MAJOR", testType="UI" if ui else "FUNCTIONAL",
                    tags="2fa,mfa-reset,automated,dev", apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
                    steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                           dict(stepOrder=2, actionText="Cleanup створених профілів з повторним GET та перевіркою grants.", expectedText="Профілі disabled, активні grants відсутні.")])
        path = PREFIX + "/test-cases/" + test_id
        client.request("PUT" if previous_cases[test_id] else "POST", path if previous_cases[test_id] else PREFIX + "/test-cases", body)
        case = client.request("GET", path)
        assert case["featureId"] == FEATURE and case["acId"] == ac and case["automation"]
        for field in ("title", "expectedResult", "apiAutomationIds", "uiAutomationIds", "steps"):
            if field != "steps": assert case.get(field, []) == body[field], (test_id, field)
        assert len(case["steps"]) == 2
        verified[test_id] = case
    feature = client.request("GET", feature_path)
    assert feature["documentation"] == payload["documentation"]
    assert {a["acId"] for a in feature["acceptanceCriteria"]} == set(criteria)
    save(label + "-verified.md", dict(endpoint=client.base_url, feature=feature, cases=verified, verified=True))
    print(label, "verified REQ", feature["id"], "AC", len(criteria), "TC", len(verified), flush=True)


def publish(client, label, xml_path, run_id, scope):
    methods = {c[3]: c[0] for c in CASES}
    methods.update(usersListLanding="TC-UI-USR-001", viewUserDetail="TC-UI-USR-005", editUserFirstName="TC-UI-USR-006")
    methods.update(searchFilterByUsername="TC-UI-USR-002", sidebarNavigationToUsers="TC-UI-USR-008",
                   longLoginAndNameWrap="TC-UI-USR-TABLE-001", sortsFilteredUsersByAllFiveColumns="TC-UI-USR-TABLE-002",
                   adaptsUsersTableAcrossViewports="TC-UI-USR-TABLE-003")
    results, configs = [], []
    for method in ET.parse(xml_path).getroot().findall(".//test-method"):
        if method.get("is-config") == "true":
            if method.get("status") != "PASS": configs.append(dict(method=method.get("name"), status=method.get("status")))
        elif method.get("name") in methods:
            results.append(dict(testCaseId=methods[method.get("name")], status={"PASS":"PASS", "FAIL":"FAIL", "SKIP":"SKIPPED"}[method.get("status")],
                                durationMs=int(method.get("duration-ms", "0")), errorMessage=method.findtext("exception/message")))
    if scope != "all": results = [r for r in results if ("2FA" in r["testCaseId"]) == (scope == "feature")]
    assert results, "No actual results found"
    assert len({r["testCaseId"] for r in results}) == len(results), "Duplicate execution IDs"
    assert all("2FA" in r["testCaseId"] for r in results) or all("2FA" not in r["testCaseId"] for r in results), "Choose --scope feature/regression for mixed runs"
    owner_id = FEATURE if all("2FA" in r["testCaseId"] for r in results) else "REQ-ADM-USERS"
    owner = client.request("GET", PREFIX + "/features/" + owner_id)
    body = dict(remoteRunId=run_id, runName="Скинути 2FA — ERP dev — " + run_id, featureId=owner["id"], environment="dev", suite="user-2fa" if owner_id == FEATURE else "users", results=results)
    save(run_id + "-" + label + "-import.md", dict(request=body, configurationFailures=configs))
    try:
        imported = client.request("POST", PREFIX + "/test-runs/import", body)
    except RuntimeError as error:
        if label != "stage" or "HTTP 405" not in str(error): raise
        env = {}
        for line in (ROOT.parent / "tcm/.env").read_text(encoding="utf-8").splitlines():
            key, sep, value = line.partition("=")
            if sep and not key.strip().startswith("#"): env[key.strip()] = value.strip().strip("\"'")
        headers = {"X-TCM-Api-Token":env["TCM_AUTOTEST_TOKEN"]}
        req = urllib.request.Request(client.base_url + "/api/autotest/suites/features/" + str(owner["id"]), headers=headers)
        with urllib.request.urlopen(req, timeout=30) as response: json.load(response)
        req = urllib.request.Request(client.base_url + "/api/autotest/runs", method="POST", data=json.dumps(body, ensure_ascii=False).encode("utf-8"),
                                     headers=dict(headers, **{"Content-Type":"application/json; charset=utf-8"}))
        with urllib.request.urlopen(req, timeout=30) as response: imported = json.load(response)
    assert imported["matched"] == len(results) and not imported.get("unmatched") and not imported.get("outOfScope"), imported
    run = client.request("GET", PREFIX + "/test-runs/" + str(imported["runId"]))
    assert run["environment"] == "dev"
    assert {r["testId"]:r["status"] for r in run["items"]} == {r["testCaseId"]:r["status"] for r in results}
    save(run_id + "-" + label + "-run-verified.md", dict(endpoint=client.base_url, imported=imported, run=run, configurationFailures=configs, verified=True))
    print(label, "verified run", imported["runId"], "results", len(results), flush=True)


def main():
    global OUT
    sys.stdout.reconfigure(encoding="utf-8")
    parser = argparse.ArgumentParser()
    parser.add_argument("--results", type=Path)
    parser.add_argument("--run-id", default="user-2fa-dev-" + datetime.now().strftime("%Y%m%d-%H%M%S"))
    parser.add_argument("--output-dir", type=Path)
    parser.add_argument("--scope", choices=["all", "feature", "regression"], default="all")
    args = parser.parse_args()
    OUT = args.output_dir or ROOT / "docs/audits" / datetime.now().strftime("%Y-%m-%d") / args.run_id
    cfg = tomllib.loads((Path.home()/".codex/config.toml").read_text(encoding="utf-8"))
    failed = False
    for label, base, server in [("prod", "http://tcm.local", "tcm-ai-prod"), ("stage", "http://localhost:18100", "tcm-ai")]:
        try:
            client = TcmClient(base, cfg["mcp_servers"][server]["env"]["TCM_AI_TOKEN"])
            if args.results: publish(client, label, args.results, args.run_id, args.scope)
            else: sync(client, label)
        except Exception as error:
            failed = True
            save(args.run_id + "-" + label + "-blocked.md", dict(endpoint=base, error=str(error)))
            print(label, "BLOCKED", type(error).__name__, str(error)[:300], flush=True)
    return 1 if failed else 0


if __name__ == "__main__": sys.exit(main())
