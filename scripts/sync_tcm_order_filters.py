"""Idempotent order-filter contract and actual results for explicitly named TCM endpoints."""
import argparse
import json
import pathlib
import re
import tomllib
import xml.etree.ElementTree as ET
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_battalion_internal_requests import publish

ROOT = pathlib.Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-25/order-filters-r1'
FEATURE = 'REQ-ORD-FILTERS'
PREFIX = '/api/ai/projects/1'
DOC = ROOT / 'docs/REQ-ORD-FILTERS.md'
SPECS = [
    ('TC-ORD-FLT-UI-001', 'AC-01', 'idColumnMatchesPersistedOrders', 'Колонка ID відповідає збереженим замовленням'),
    ('TC-ORD-UI-002', 'AC-02', 'resourceTextSearchAndReset', 'Текстовий пошук назви ресурсу, відсутній збіг та reset'),
    ('TC-ORD-032', 'AC-02', 'apiResourceSearchReturnsExactOrders', 'API resourceSearch: точна вибірка і контрольний ресурс'),
    ('TC-ORD-FLT-UI-002', 'AC-03', 'battalionAutomaticallyIncludesDescendants', 'Вибір батальйону одразу включає дочірні локації'),
    ('TC-ORD-FLT-UI-003', 'AC-03', 'customerAndResourceFiltersIntersect', 'Отримувачі і текст назви ресурсу працюють разом'),
    ('TC-ORD-FLT-UI-004', 'AC-03', 'customerFilterHasRequestedName', 'Фільтр позначено погодженою назвою Отримувачі'),
    ('TC-ORD-FLT-API-001', 'AC-04', 'apiFiltersCannotExposeForeignBattalion', 'Фільтри не розкривають чужий батальйон'),
]


def save(name, data):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' +
        json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(client):
    document = DOC.read_text(encoding='utf-8')
    # Search current business wording and exact stable TC ids before creating anything.
    searches = {}
    for query in ['TC-ORD-FLT', 'TC-ORD-UI-002', 'TC-ORD-032']:
        searches[query] = client.request('GET', PREFIX + '/test-cases?q=' + query + '&limit=100')
    feature_path = PREFIX + '/features/' + FEATURE
    existing = client.get_optional(feature_path)
    payload = dict(featureId=FEATURE, module='ORD', parentFeatureId='REQ-ORD-FULFILL',
        title='Сторінка замовлень — ID, назва ресурсу та Отримувачі', priority='HIGH',
        description='Контракт користувача 25.11.2026 з уточненням 26.11.2026: колонка ID, текстовий пошук, фільтр Отримувачі — батальйон із дочірніми локаціями.',
        documentation=document, status='ACTIVE')
    client.request('PUT' if existing else 'POST', feature_path if existing else PREFIX + '/features', payload)
    feature = client.request('GET', feature_path)
    acs = {a['acId']: a for a in feature.get('acceptanceCriteria', [])}
    for key, text in re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', document, re.M):
        old = acs.get(key)
        path = PREFIX + '/acceptance-criteria' + ('/' + str(old['id']) if old else '')
        client.request('PUT' if old else 'POST', path, dict(featureId=FEATURE, acKey=key, text=text))
    feature = client.request('GET', feature_path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    cases = []
    for tid, ac, method, title in SPECS:
        path = PREFIX + '/test-cases/' + tid
        old = client.get_optional(path)
        ui = 'UI' in tid
        description = next(line for line in document.splitlines() if line.startswith('- **' + tid + ' ['))
        payload = dict(testId=tid, featureId=FEATURE, acceptanceCriterionId=acs[ac]['id'],
            title=title, description=description + '\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#' + method,
            expectedResult=acs[ac]['text'], status='ACTIVE', priority='HIGH', severity='MAJOR',
            testType='UI' if ui else 'FUNCTIONAL', tags='orders,filters,automated',
            preconditions='ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.',
            steps=[dict(stepOrder=1, actionText='Підготувати ізольовану ієрархію та контрольні замовлення.', expectedText='Усі створені ID відстежуються для cleanup.'),
                   dict(stepOrder=2, actionText=description, expectedText=acs[ac]['text']),
                   dict(stepOrder=3, actionText='Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.', expectedText='Повторні GET підтверджують CANCELLED / inactive.')],
            apiAutomationIds=[] if ui else [tid], uiAutomationIds=[tid] if ui else [])
        client.request('PUT' if old else 'POST', path if old else PREFIX + '/test-cases', payload)
        checked = client.request('GET', path)
        for key in ['title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds']:
            assert checked[key] == payload[key], (tid, key)
        assert checked['featureId'] == FEATURE and checked['acId'] == ac
        cases.append(checked)
    feature = client.request('GET', feature_path)
    assert feature['documentation'] == document
    return dict(feature=feature, cases=cases, searches=searches, verified=True)


def results(directory):
    path = directory / 'surefire-reports/testng-results.xml'
    tree = ET.parse(path).getroot()
    mapping = {method: tid for tid, ac, method, title in SPECS}
    items, configurations = [], []
    for method in tree.findall('.//test-method'):
        name = method.get('name')
        error = '\n'.join(''.join(e.itertext()) for e in method.findall('exception'))
        if method.get('is-config') == 'true':
            if method.get('status') != 'PASS': configurations.append(dict(method=name, status=method.get('status'), details=error))
            continue
        if name not in mapping: continue
        items.append(dict(testCaseId=mapping[name], status='SKIPPED' if method.get('status') == 'SKIP' else method.get('status'),
            durationMs=max(0, int(method.get('duration-ms', '0'))),
            executedAt=method.get('started-at')[:19],
            errorMessage=error[:10000] or None))
    return items, configurations


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--results-only', action='store_true')
    parser.add_argument('--run-dir', type=pathlib.Path)
    parser.add_argument('--run-id', default='order-filters-dev-20261125-r1')
    parser.add_argument('--audit-dir', type=pathlib.Path)
    parser.add_argument('--environment', choices=['prod', 'stage', 'both'], default='both')
    args = parser.parse_args()
    if args.audit_dir:
        AUDIT = args.audit_dir
    config = tomllib.loads((pathlib.Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    failures = []
    for label, base, server in [('prod','http://tcm.local','tcm-ai-prod'), ('stage','http://localhost:18100','tcm-ai')]:
        if args.environment != 'both' and args.environment != label:
            continue
        try:
            client = TcmClient(base, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
            if not args.results_only:
                contract = sync(client); save(label + '-contract-readback', contract)
                print(label, 'contract verified', contract['feature']['id'], len(contract['cases']), flush=True)
            if args.run_dir:
                items, configurations = results(args.run_dir)
                assert items, 'No actual test execution; refuse fabricated results'
                body = dict(remoteRunId=args.run_id, runName=args.run_id, environment='dev', suite='order-filters', results=items)
                run = publish(client, body, FEATURE)
                save(label + '-' + args.run_id, dict(payload=body, verified=run, configurationFailures=configurations))
                print(label, 'run verified', run['run']['id'], flush=True)
        except Exception as error:
            save(label + '-error', dict(endpoint=base,error=str(error)))
            print(label, type(error).__name__, str(error)[:250], flush=True)
            failures.append(label)
    if failures: raise SystemExit(1)
