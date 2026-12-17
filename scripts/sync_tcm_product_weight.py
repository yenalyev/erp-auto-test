"""Maintain the agreed product-weight contract and import actual results on explicit TCM endpoints."""
import argparse
import json
import tomllib
import urllib.request
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-23/product-weight-20261123-r1'
FEATURE = 'REQ-RES-WEIGHT'
SPECS = [
    ('API-001', 'AC-05', 'Середня вага та пріоритет техкарти у каталозі й обох видах залишків',
     'averageAndPriorityAreConsistentAcrossCatalogAndInventory', 'Карта output amount=1, min=1480,max=1500; property=777; stock=3. GET resources includeFields=productWeight та multi-location/hierarchy inventory.', '1490 TECH_MAP у трьох відповідях; sibling=888, input без ваги; кількості 3/5/7 та порожня контрольна локація незмінні.'),
    ('API-002', 'AC-03', 'Остання створена карта із вагою перемагає попередню',
     'latestWeightedProductionMapWins', 'Створити карту 1000 г, перечитати ресурс; створити нову карту 1480–1500 г; повторити той самий GET.', 'Спочатку 1000, потім 1490 TECH_MAP; сусідні ресурси незмінні.'),
    ('API-003', 'AC-03', 'Новіша порожня карта не приховує попередню вагу',
     'newerMapWithoutWeightDoesNotHideEarlierWeightedMap', 'Карта 1480–1500, потім нова карта без weightSpec, property=777; каталог і обидва inventory endpoints.', '1490 TECH_MAP; новіша порожня карта пропускається, property не перемагає.'),
    ('API-004', 'AC-04', 'Fallback на властивість без карт та із картою без ваги',
     'propertyFallbackWorksWithoutMapAndWithWeightlessMap', 'Ресурс Вага, г=777; GET без карт; створити карту без ваги й отримати каталог/обидва inventory.', '777 PROPERTY на кожному кроці; сусіди та кількості незмінні.'),
    ('API-005', 'AC-04', 'Без обох джерел вага відсутня',
     'missingWeightStaysAbsent', 'Ресурс без властивості, карта без weightSpec; каталог і обидва inventory endpoints.', 'productWeight та productWeightSource відсутні/null; input не успадковує вагу output; sibling=888.'),
    ('UI-001', 'AC-02', 'Вага техкарти у Властивостях та під назвою залишків',
     'techMapWeightIsVisibleInResourcesAndInventory', 'ADMIN відкриває Ресурси, шукає власний output; переходить у Залишки та reload. Карта 1480–1500, property=777, stock=3.', 'Властивості: Вага: 1490 г без дубля Вага, г. Залишки: 1490 г під назвою, після reload теж; не множиться на 3.'),
    ('UI-002', 'AC-01', 'Fallback і відсутня вага відображаються без змішування рядків',
     'propertyFallbackAndMissingWeightRenderCorrectly', 'Карта без ваги, property=777; відкрити Ресурси та Залишки; перевірити sibling=888 та input без ваги.', 'У властивостях Вага, г: 777; у залишках 777 г, у sibling 888 г, input без рядка ваги.'),
    ('UI-003', 'AC-03', 'Остання карта із вагою на обох реальних сторінках',
     'newerWeightlessMapKeepsEarlierWeightOnBothPages', 'Карта 1480–1500, новіша порожня карта, property=777; відкрити Ресурси та Залишки.', '1490 г на обох сторінках; сусідні ресурси та залишки незмінні.'),
]


def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = None
    core.FEATURE_TITLE = 'Вага виробів у залишках та властивостях ресурсів'
    core.FEATURE_DESCRIPTION = 'Остання PRODUCTION техкарта із вагою для output, середнє min/max; fallback Вага, г. Уточнено користувачем 2026-11-23.'
    core.FEATURE_MODULE = 'RES'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-RES-WEIGHT.md'
    core.ACCEPTANCE_CRITERIA = [
        ('AC-01', 'На Залишках у рядку ресурсу показано вагу, якщо визначена: окрема колонка або під назвою. Формат техкарти 1490 г; вага одиниці не множиться на залишок.'),
        ('AC-02', 'У Ресурсах у колонці Властивості додано Вага: 1490 г, якщо джерело — техкарта виробництва; інші властивості збережені.'),
        ('AC-03', 'Джерело — остання створена техкарта виробництва ІЗ ЗАПОВНЕНОЮ ВАГОЮ для ресурсу як output. Новіші карти без ваги пропускаються. Остання явна домовленість 2026-11-23.'),
        ('AC-04', 'Якщо жодна відповідна карта не має ваги, використано властивість з точною назвою Вага, г. Техкарта із вагою має пріоритет. Без обох джерел вага відсутня.'),
        ('AC-05', 'Вага output amount=1 дорівнює середньому min/max техкарти: (1480+1500)/2=1490 г.'),
    ]
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        cls = 'ProductWeightUiTest' if ui else 'ProductWeightApiTest'
        source = ('src/test/java/com/erp/tests/ui/' if ui else 'src/test/java/com/erp/tests/functional/resource/') + cls + '.java'
        test_id = 'TC-RES-WEIGHT-' + suffix
        core.CASES.append(dict(testId=test_id, featureId=FEATURE, acKey=ac, title=title,
            description=f'{source}#{method}\n{action}', expectedResult=expected,
            preconditions='ERP dev; ADMIN; fixture створює власні root/production/control локації та три ресурси. Існуючі unit/category лише читаються.',
            testData='Власні weight-* ресурси; output amount=1; product stock=3, sibling=5, input=7. Cleanup: обнулення власних запасів, архівація карт/ресурсів/локацій, GET active=false.',
            priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI' if ui else 'FUNCTIONAL',
            tags='resources,inventory,product-weight,automated,dev',
            apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)]))


def client(environment):
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    server, endpoint = ('tcm-ai-prod', 'http://tcm.local') if environment == 'production' else ('tcm-ai', 'http://localhost:18100')
    return core.TcmClient(endpoint, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])


def sync(environment):
    configure()
    c = client(environment)
    report = core.sync(c)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + expected['testId']) for expected in core.CASES]
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    acs = {ac['acId']: ac['text'] for ac in feature['acceptanceCriteria']}
    assert all(acs[k] == v for k, v in core.ACCEPTANCE_CRITERIA)
    for expected, actual in zip(core.CASES, cases):
        for field in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds'):
            assert actual.get(field) == expected[field], (expected['testId'], field)
        assert actual['featureId'] == FEATURE and actual['acId'] == expected['acKey']
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / f'tcm-{environment}-records.json').write_text(json.dumps(dict(endpoint=c.base_url, report=report, feature=feature, cases=cases, readbackVerified=True), ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureId=feature['id'], cases=len(cases), readbackVerified=True)))


def import_results(environment, payload_path, feature_id=FEATURE):
    c = client(environment)
    payload = json.loads(payload_path.read_text(encoding='utf-8'))
    feature = c.request('GET', '/api/ai/projects/1/features/' + feature_id)
    payload['featureId'] = feature['id']
    try:
        imported = c.request('POST', '/api/ai/projects/1/test-runs/import', payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        # Older TCM releases expose result import only through the autotest API.
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, sep, value = line.partition('=')
            if sep and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('\"\'')
        token_key = 'TCM_AUTOTEST_TOKEN'
        headers = {'X-TCM-Api-Token': values[token_key], 'Content-Type': 'application/json; charset=utf-8'}
        suite_request = urllib.request.Request(c.base_url + f"/api/autotest/suites/features/{feature['id']}", headers=headers)
        with urllib.request.urlopen(suite_request, timeout=30) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in payload['results']}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(c.base_url+'/api/autotest/runs', method='POST',
            data=json.dumps(payload, ensure_ascii=False).encode('utf-8'), headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            imported = json.load(response)
    assert imported['matched'] == len(payload['results']) and not imported['unmatched'] and not imported.get('outOfScope'), imported
    run = c.request('GET', f"/api/ai/projects/1/test-runs/{imported['runId']}")
    assert run['environment'] == payload['environment']
    assert {r['testId']: r['status'] for r in run['items']} == {r['testCaseId']: r['status'] for r in payload['results']}
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + r['testCaseId']) for r in payload['results']]
    assert all(actual['executionStatus'] == expected['status'] for expected, actual in zip(payload['results'], cases))
    output = AUDIT / f"{payload['remoteRunId']}-tcm-{environment}-run.json"
    output.write_text(json.dumps(dict(endpoint=c.base_url, imported=imported, run=run, cases=cases, readbackVerified=True), ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, runId=imported['runId'], matched=imported['matched'], readbackVerified=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['production', 'stage'], default='stage')
    parser.add_argument('--import-results', type=Path)
    parser.add_argument('--feature', default=FEATURE, help='Existing feature scope for result import only')
    args = parser.parse_args()
    if args.import_results:
        import_results(args.environment, args.import_results, args.feature)
    else:
        assert args.feature == FEATURE, 'Documentation sync is restricted to the product-weight feature'
        sync(args.environment)
