"""Synchronize the agreed NSP stock-options contract and actual execution, without secrets in output."""
import argparse
import json
import urllib.request
from pathlib import Path
from sync_tcm_product_weight import client
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/nsp-stock-options-r2'
FEATURE = 'REQ-NSP-STOCK-OPTIONS'
SPECS = [
    ('API-001', 'AC-01', 'Точні залишки та ізоляція джерела форми',
     'formSourceKeepsExactLocalQuantitiesAndIsolation',
     'Прочитати /storage-item головної, контрольної та порожньої локацій.',
     '3 і 0.25 тільки на головній; 7 і 5 тільки на контрольній; порожня локація порожня, без дублів і змін запасів.'),
    ('UI-001', 'AC-01', 'Створення: додатні, дробові та нульові залишки у списку й пошуку',
     'listsOnlyNonZeroLocalStockIncludingFractions',
     'Журнал → Новий виріб → Додати; перевірити весь список і знайти ресурс з нульовим запасом.',
     'Рівно два ресурси із 3 та 0.25. Нульовий, чужої локації й лише каталогу відсутні; пошук нульового порожній; запаси незмінні.'),
    ('UI-002', 'AC-03', 'Повторне відкриття після переходів 0 → 0.5 → 0',
     'reopeningReflectsStockTransitions',
     'Інвентаризацією змінити власний залишок на 0.5, повторно відкрити форму; обнулити й повторити.',
     'Ресурс з’являється при 0.5 та зникає при 0; інші залишки й контрольна локація незмінні.'),
    ('UI-003', 'AC-02', 'Зміна workspace та порожня локація',
     'switchingLocationsDoesNotLeakOptionsIntoEmptyLocation',
     'У sidebar вибрати контрольну локацію, відкрити створення; повторити для порожньої.',
     'Лише два локальні ресурси 7 і 5; у порожній жодного. Каталог та інші локації не підмішуються.'),
    ('UI-004', 'AC-04', 'Редагування показує всю збережену сировину незалежно від поточного залишку',
     'editKeepsPreviouslyConsumedMaterialAtZeroStock',
     'Створити виріб із двома ресурсами: витрати 3 та 0.125, поточні залишки 0 та 0.125. Відкрити редагування, перевірити обидва рядки, змінити лише опис; повторний GET.',
     'Обидва ресурси відображаються з витратами 3 та 0.125, доступно відповідно 3 та 0.25. Опис збережено, обидва рядки й запаси незмінні.'),
    ('UI-005', 'AC-05', 'Редагування: додавання лише з додатного залишку поточної локації',
     'editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage',
     'Створити виріб із двома ресурсами, один повністю витрачений. Третій ресурс має 0.5. Редагування → Додати: перевірити точний список і пошук, вибрати третій ресурс із витратою 0.25; зберегти й повторити GET.',
     'Для додавання лише два ресурси з поточними додатними залишками 0.125 і 0.5. Раніше витрачений до 0 ресурс, чужої локації й лише каталогу відсутні. Збережено всі три рядки; списано лише нові 0.25, інші запаси незмінні.'),
    ('UI-006', 'AC-05', 'Редагування: порожній список додавання при повністю витраченій сировині',
     'editHasNoAddOptionsWhenAllLocalStockIsConsumed',
     'Створити виріб із витратою всіх 3 та 0.25 двох ресурсів; третій ресурс має 0. Відкрити редагування → Додати; перевірити повний список і пошук усіх трьох нульових ресурсів, включно з невикористаним; повторно GET рецепта та запасів.',
     'Новий рядок має порожній список і пошук. Раніше використані ресурси не стають кандидатами при поточному 0; збережений рецепт і залишки не змінюються.'),
    ('UI-007', 'AC-04', 'Редагування: точна межа витрати дорівнює поточному залишку плюс раніше використано',
     'editValidatesCurrentStockPlusPreviouslyConsumedQuantity',
     'Відкрити виріб із витратами 3 та 0.125, залишками 0 та 0.125. Для другого рядка перевірити 0.25 та 0.251, відновити 0.125; для першого перевірити 3.001 та 3. Не зберігати зміни, повторити GET рецепта й залишків.',
     '3 та 0.25 дозволено; 3.001 та 0.251 блокують збереження і показують помилку залишків. Збережений рецепт, поточні запаси та контрольна локація незмінні.'),
]


def evidence(name, payload):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# TCM evidence\n\n```json\n' +
        json.dumps(payload, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(environment):
    c = client(environment)
    # Search before creating: stable business identifiers and parent retained across environments.
    found = c.request('GET', '/api/ai/projects/1/test-cases?q=STOCK&limit=200')
    parent = c.request('GET', '/api/ai/projects/1/features/REQ-NON-SER-MAN')
    before = c.get_optional('/api/ai/projects/1/features/' + FEATURE)
    evidence('tcm-' + environment + '-before', dict(endpoint=c.base_url, search=found, parent=parent, feature=before))
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = 'REQ-NON-SER-MAN'
    core.FEATURE_TITLE = 'Несерійне виробництво: збережена сировина та додатні залишки для додавання'
    core.FEATURE_DESCRIPTION = 'Погоджено користувачем 17.12.2026: створення й додавання сировини при редагуванні — лише додатні залишки поточної локації; на редагуванні вся раніше використана сировина відображається незалежно від поточного залишку.'
    core.FEATURE_MODULE = 'NON-SER-MAN'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-NSP-STOCK-OPTIONS.md'
    core.ACCEPTANCE_CRITERIA = [
        ('AC-01', 'На створенні доступні лише додатні залишки поточної локації, включно з 0.25. Нульовий складський рядок відсутній у повному списку й пошуку.'),
        ('AC-02', 'Інші локації й ресурс лише каталогу не підмішуються; порожня локація має порожній список. Перегляд не змінює залишки.'),
        ('AC-03', 'Після переходів 0 → 0.5 → 0 повторне відкриття відповідно додає та прибирає ресурс; сусідні ресурси й контрольна локація незмінні.'),
        ('AC-04', 'Погоджено користувачем 17.12.2026: редагування показує ВСЮ раніше використану сировину та її збережені кількості, зокрема рядки з нульовим і додатним поточним залишком. Доступно=поточний залишок+витрачено на цей виріб. Правка лише опису зберігає всі рядки й не змінює запасів.'),
        ('AC-05', 'Погоджено користувачем 17.12.2026: для додавання сировини при редагуванні повний список і пошук містять лише ресурси з поточним додатним залишком цієї локації, включно з дробовим. Раніше використаний ресурс із поточним 0 залишається у збереженому рядку, але відсутній серед кандидатів нового рядка. Ресурси лише інших локацій чи каталогу відсутні. Без додатних локальних залишків список додавання порожній. Додавання зберігає попередні рядки й списує лише нову витрату; інші запаси й локації незмінні.'),
    ]
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        tid = 'TC-NSP-STOCK-' + suffix
        cls = 'NonSeriesStockOptionsUiTest' if ui else 'NonSeriesStockOptionsApiTest'
        path = ('src/test/java/com/erp/tests/ui/' if ui else 'src/test/java/com/erp/tests/functional/non_series_production/') + cls + '.java'
        core.CASES.append(dict(testId=tid, featureId=FEATURE, acKey=ac, title=title,
            description=path + '#' + method + '\nSuite: non-series-stock-options; regression.\n' + action,
            expectedResult=expected, preconditions='ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.',
            testData='main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.',
            priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI' if ui else 'FUNCTIONAL',
            tags='non-series-production,stock-options,automated,dev',
            apiAutomationIds=[] if ui else [tid], uiAutomationIds=[tid] if ui else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)]))
    report = core.sync(c)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + x['testId']) for x in core.CASES]
    if before is not None:
        assert feature['id'] == before['id']
        actual_ac_ids = {x['acId']: x['id'] for x in feature['acceptanceCriteria']}
        assert all(actual_ac_ids[x['acId']] == x['id'] for x in before['acceptanceCriteria'])
    initial_path = AUDIT / ('tcm-' + environment + '-initial.md')
    if initial_path.exists():
        raw = initial_path.read_text(encoding='utf-8')
        initial = json.loads(raw.split('```json\n', 1)[1].split('\n```', 1)[0])
        current_case_ids = {x['testId']: x['id'] for x in cases}
        assert all(current_case_ids[x['testId']] == x['id'] for x in initial['cases'])
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    assert {x['acId']: x['text'] for x in feature['acceptanceCriteria']} == dict(core.ACCEPTANCE_CRITERIA)
    for actual, expected in zip(cases, core.CASES):
        for key in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds'):
            assert actual[key] == expected[key], (actual['testId'], key)
        assert actual['featureId'] == FEATURE and actual['acId'] == expected['acKey']
        assert actual['automation'] is True
    evidence('tcm-' + environment + '-readback', dict(endpoint=c.base_url, report=report,
        feature=feature, cases=cases, readbackVerified=True))
    print(json.dumps(dict(endpoint=c.base_url, featureId=feature['id'], cases=len(cases), readbackVerified=True)), flush=True)


def import_results(environment, payload_path):
    c = client(environment)
    raw = payload_path.read_text(encoding='utf-8')
    payload = json.loads(raw.split('```json\n', 1)[1].split('\n```', 1)[0])
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    payload['featureId'] = feature['id']
    try:
        imported = c.request('POST', '/api/ai/projects/1/test-runs/import', payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        values = {}
        for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, sep, value = line.partition('=')
            if sep and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('\"\'')
        headers = {'X-TCM-Api-Token': values['TCM_AUTOTEST_TOKEN'],
                   'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(c.base_url + '/api/autotest/runs', method='POST',
            data=json.dumps(payload, ensure_ascii=False).encode('utf-8'), headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            imported = json.load(response)
    assert imported['matched'] == len(payload['results']) and not imported['unmatched'] and not imported.get('outOfScope')
    run = c.request('GET', '/api/ai/projects/1/test-runs/' + str(imported['runId']))
    assert run['environment'] == 'dev'
    assert {x['testId']: x['status'] for x in run['items']} == {
        x['testCaseId']: x['status'] for x in payload['results']}
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + x['testCaseId']) for x in payload['results']]
    for actual, expected in zip(cases, payload['results']):
        assert actual['executionStatus'] == expected['status']
    evidence('tcm-' + environment + '-run', dict(endpoint=c.base_url, imported=imported,
        run=run, cases=cases, readbackVerified=True))
    print(json.dumps(dict(endpoint=c.base_url, runId=run['id'], matched=imported['matched'], readbackVerified=True)), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', required=True, choices=['production', 'stage'])
    p.add_argument('--import-results', type=Path)
    p.add_argument('--audit', type=Path, default=AUDIT)
    args = p.parse_args()
    AUDIT = args.audit
    if args.import_results:
        import_results(args.environment, args.import_results)
    else:
        sync(args.environment)
