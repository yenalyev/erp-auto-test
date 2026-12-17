from concurrent.futures import ThreadPoolExecutor
import json
from pathlib import Path
import sys
import tomllib
from urllib.parse import urlencode

sys.path.insert(0, "scripts")
from sync_tcm_relocation_batch_accounting import TcmClient

FEATURE = "REQ-SHIFT"
API = "/api/ai/projects/1"
FEATURE_PATH = f"{API}/features/{FEATURE}"
AUDIT = Path("docs/audits/2026-12-02/production-shift-sync")
DOC = Path("docs/REQ-SHIFT.md").read_text(encoding="utf-8")
DESCRIPTION = "Довідник виробничих змін, доступ за локацією та синхронізація годин і персоналу з плануванням на поточну дату."
AC = {key: DOC.split(f"## {key} — ", 1)[1].split("\n\n", 2)[1]
      for key in ("AC-01", "AC-02", "AC-03")}

CASES = [
    ("TC-SHIFT-001", "AC-01", "Адміністратор створює, читає та видаляє зміну", "FUNCTIONAL",
     [
         ("Створити зміну на підготовленій виробничій локації й отримати список.", "Список містить точний створений запис."),
         ("Видалити тестову зміну й перечитати список.", "Видалено лише тестову зміну. Контрольний запис збережено."),
     ]),
    ("TC-SHIFT-002", "AC-01", "Користувач без доступу до локації не може створити зміну", "SECURITY",
     [("Від імені користувача без доступу надіслати POST для тестової локації.", "ERP відхиляє створення через відсутність доступу.")]),
    ("TC-SHIFT-UI-001", "AC-01", "Відкривається вкладка «Виробнича зміна»", "UI",
     [("У розділі «Виробництво» відкрити вкладку «Виробнича зміна».", "Застосунок відкриває /shifts.")]),
    ("TC-SHIFT-UI-002", "AC-01", "Форма виготовлення вимагає виробничу зміну", "UI",
     [("Відкрити форму виготовлення на тестовій локації з однією зміною.", "Поле «Зміна» обов’язкове й підставлено єдину зміну цієї локації.")]),
    ("TC-SHIFT-SYNC-API-001", "AC-02", "API довідника блокує редагування планової та неперенесеної змін", "FUNCTIONAL",
     [
         ("Створити планову і неперенесену зміни, прочитати обидва джерела.", "Довідник містить обидві зміни, планова доступна в модулі планування."),
         ("Як адміністратор надіслати валідний PUT для кожної зміни та повторити GET.", "Обидва PUT відхилені, записи довідника й планування незмінні."),
     ]),
    ("TC-SHIFT-SYNC-UI-001", "AC-02", "На вкладці «Виробнича зміна» усі зміни доступні тільки для перегляду", "UI",
     [("Як адміністратор відкрити /shifts на тестовій локації з обома типами змін.", "Обидва рядки видимі. Редагування відсутнє або недоступне для кожного рядка.")]),
    ("TC-SHIFT-SYNC-API-002", "AC-03", "API довідника повертає сьогоднішні години та кількість працівників", "FUNCTIONAL",
     [
         ("Задати різні години сьогодні та завтра, прив’язати працівників у денному календарі.", "GET дня планування підтверджує окремі години й персонал."),
         ("Прочитати /shifts, змінити сьогоднішній розклад у плануванні та перечитати /shifts.", "Години й кількість працівників збігаються із сьогоднішнім днем у кожному читанні. Завтрашні дані й контрольна неперенесена зміна незмінні."),
     ]),
    ("TC-SHIFT-SYNC-UI-002", "AC-03", "Вкладка показує години й кількість працівників за сьогоднішнім розкладом", "UI",
     [
         ("За наявності різних розкладів сьогодні та завтра відкрити /shifts.", "Рядок планової зміни показує початок, завершення і чисельність на сьогодні."),
         ("Змінити сьогоднішні години й чисельність у плануванні та перезавантажити /shifts.", "У рядку відображаються нові години й чисельність на сьогодні."),
     ]),
]


def case_payload(spec, ac_id):
    test_id, ac_key, title, test_type, steps = spec
    is_ui = test_type == "UI"
    return dict(
        testId=test_id, featureId=FEATURE, acceptanceCriterionId=ac_id, acKey=ac_key,
        title=title, testType=test_type, status="ACTIVE",
        priority="CRITICAL" if test_id == "TC-SHIFT-001" else "HIGH", severity="MAJOR",
        description=title,
        preconditions="Доступний функціонал планування. Адміністратор має доступ до тестової виробничої локації."
        if "-SYNC-" in test_id else "Доступний ERP і виробнича локація сценарію.",
        expectedResult=steps[-1][1], automation=True, tags="production,shifts,automated",
        apiAutomationIds=[] if is_ui else [test_id], uiAutomationIds=[test_id] if is_ui else [],
        steps=[dict(stepOrder=index, actionText=action, expectedText=expected)
               for index, (action, expected) in enumerate(steps, 1)],
    )


def sync_requirements(client):
    feature = client.request("GET", FEATURE_PATH)
    if feature.get("documentation") != DOC or feature["description"] != DESCRIPTION:
        values = {key: feature[key] for key in ("featureId", "title", "parentFeatureId", "module", "priority", "status")}
        client.request("PUT", FEATURE_PATH, dict(values, description=DESCRIPTION, documentation=DOC))
    existing = {criterion["acId"]: criterion for criterion in feature["acceptanceCriteria"]}
    for key, expected in AC.items():
        criterion = existing.get(key)
        if criterion is None:
            client.request("POST", f"{API}/acceptance-criteria", dict(featureId=FEATURE, acKey=key, text=expected))
        elif criterion["text"] != expected:
            client.request("PUT", f"{API}/acceptance-criteria/{criterion['id']}", dict(featureId=FEATURE, text=expected))
    feature = client.request("GET", FEATURE_PATH)
    assert feature["documentation"] == DOC and feature["description"] == DESCRIPTION
    criteria = {criterion["acId"]: criterion for criterion in feature["acceptanceCriteria"]}
    assert all(criteria[key]["text"] == text for key, text in AC.items())
    readback = {}
    for spec in CASES:
        test_id, ac_key, *_ = spec
        case_path = f"{API}/test-cases/{test_id}"
        case = client.get_optional(case_path)
        payload = case_payload(spec, criteria[ac_key]["id"])
        if case is None:
            client.request("POST", f"{API}/test-cases", payload)
        elif not case_matches(case, payload):
            assert case["featureId"] == FEATURE
            client.request("PUT", case_path, payload)
        saved = client.request("GET", case_path)
        assert case_matches(saved, payload), (test_id, saved)
        readback[test_id] = saved["id"]
    feature = client.request("GET", FEATURE_PATH)
    for criterion in feature["acceptanceCriteria"]:
        expected_cases = {case[0] for case in CASES if case[1] == criterion["acId"]}
        assert expected_cases <= set(criterion.get("testIds") or [])
    return dict(baseUrl=client.base_url, feature=feature, caseIds=readback)


def case_matches(saved, payload):
    fields = ("title", "featureId", "status", "preconditions", "expectedResult", "testType")
    if not all(saved.get(key) == payload[key] for key in fields) or saved.get("acId") != payload["acKey"]:
        return False
    for key in ("apiAutomationIds", "uiAutomationIds"):
        if (saved.get(key) or []) != payload[key]:
            return False
    project_steps = lambda steps: [(step["actionText"], step["expectedText"]) for step in steps]
    return project_steps(saved.get("steps") or []) == project_steps(payload["steps"])


def publish(client, run_spec):
    remote_id = run_spec["remoteRunId"]
    recent = client.request("GET", f"{API}/test-runs?" + urlencode({"limit": 100}))
    if isinstance(recent, dict):
        recent = recent.get("items") or recent.get("content") or recent.get("runs") or []
    known = next((run for run in recent if run.get("remoteRunId") == remote_id
                  or (run.get("name") == run_spec["runName"] and run.get("buildName") == run_spec["buildName"])), None)
    if known is None:
        feature = client.request("GET", FEATURE_PATH)
        posted = client.request("POST", f"{API}/test-runs/import", dict(run_spec, featureId=feature["id"]))
        assert posted["matched"] == len(run_spec["results"]) and not posted["unmatched"] and not posted["outOfScope"], posted
        run_id = posted["runId"]
    else:
        run_id = known["id"]
    run = client.request("GET", f"{API}/test-runs/{run_id}")
    assert run["environment"] == "dev" and run["status"] == "COMPLETED"
    assert run.get("remoteRunId", remote_id) == remote_id
    assert run.get("buildName") in (None, run_spec["buildName"])
    assert {row["testId"]: row["status"] for row in run["items"]} == {
        row["testCaseId"]: row["status"] for row in run_spec["results"]
    }
    return dict(baseUrl=client.base_url, runId=run_id, run=run)


def main():
    config = tomllib.loads((Path.home() / ".codex/config.toml").read_text(encoding="utf-8"))["mcp_servers"]
    targets = [("stage", "http://localhost:18100", "tcm-ai"), ("production", "http://tcm.local", "tcm-ai-prod")]
    mode = sys.argv[1]

    def process(target):
        name, base, config_key = target
        client = TcmClient(base, config[config_key]["env"]["TCM_AI_TOKEN"])
        if mode == "requirements":
            result = sync_requirements(client)
        else:
            result = publish(client, json.loads(Path(sys.argv[2]).read_text(encoding="utf-8")))
        output = Path(f".tmp/production-shift-sync-{name}-{mode}.json")
        output.write_text(json.dumps(result, ensure_ascii=False, indent=2), encoding="utf-8")
        return name, result.get("caseIds") or result["runId"]

    with ThreadPoolExecutor() as worker:
        futures = [(target[0], worker.submit(process, target)) for target in targets]
        for name, future in futures:
            try:
                print(future.result(), flush=True)
            except Exception as error:
                print(name, type(error).__name__, str(error)[:2500], flush=True)


if __name__ == "__main__":
    main()
