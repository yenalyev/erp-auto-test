"""Idempotent contract/result sync to the two explicitly configured TCM destinations."""
import argparse
import json
import os
import pathlib
import re
import tomllib
import urllib.parse
import urllib.request
import xml.etree.ElementTree as ET
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = pathlib.Path(__file__).resolve().parent.parent
FEATURE = 'REQ-BAT-INTERNAL-REQUESTS'
PREFIX = '/api/ai/projects/1'
AUDIT = ROOT / 'docs/audits/2026-11-25/battalion-internal-requests-r1'


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def publish(client, payload, feature_key):
    feature = client.request('GET', PREFIX + '/features/' + feature_key)
    body = dict(payload, featureId=feature['id'])
    try:
        imported = client.request('POST', PREFIX + '/test-runs/import', body)
    except RuntimeError as error:
        if client.base_url != 'http://localhost:18100' or 'HTTP 405' not in str(error):
            raise
        values = {}
        for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, sep, value = line.partition('=')
            if sep and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(client.base_url + f"/api/autotest/suites/features/{feature['id']}", headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            scope = json.load(response)
        assert {r['testCaseId'] for r in body['results']}.issubset(scope['automationTestIds'])
        request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST', headers=headers,
            data=json.dumps(body, ensure_ascii=False).encode('utf-8'))
        with urllib.request.urlopen(request, timeout=60) as response:
            imported = json.load(response)
    rid = imported.get('runId') or imported.get('run', {}).get('id') or imported.get('id')
    run = client.request('GET', PREFIX + f'/test-runs/{rid}')
    assert run['environment'] == 'dev'
    assert not imported.get('unmatched') and not imported.get('outOfScope')
    assert {r['testId']: r['status'] for r in run['items']} == {r['testCaseId']: r['status'] for r in body['results']}
    cases = []
    for result in body['results']:
        case = client.request('GET', PREFIX + '/test-cases/' + result['testCaseId'])
        assert case['executionStatus'] == result['status'], result['testCaseId']
        cases.append(dict(testId=case['testId'], executionStatus=case['executionStatus']))
    return dict(endpoint=client.base_url, run=run, importResponse=imported, caseStatuses=cases)


def desired(active):
    doc = (ROOT / 'docs/REQ-BAT-INTERNAL-REQUESTS.md').read_text(encoding='utf-8')
    criteria = re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', doc, re.M)
    cases = []
    for tid, acs, cls, method, text in re.findall(
            r'^- \*\*(TC-BIR-(?:API|UI)-\d+) \[([^\]]+)\]:\*\* `(\w+)#(\w+)` — (.+)$', doc, re.M):
        ui = '-UI-' in tid
        cases.append(dict(testId=tid, featureId=FEATURE, acKey=acs.split(',')[0],
            title=text, description=f'{cls}#{method}; Покриття: {acs}. '
                'Контракт користувача; фактичні результати публікуються окремим прогоном.',
            status='ACTIVE' if active else 'DRAFT', priority='HIGH', severity='MAJOR',
            testType='UI' if ui else 'FUNCTIONAL', tags='battalion,location-requests,automated',
            preconditions='Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.',
            expectedResult=text, steps=[dict(stepOrder=1, actionText=text,
                expectedText='Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup.')],
            apiAutomationIds=[tid] if active and not ui else [],
            uiAutomationIds=[tid] if active and ui else []))
    return doc, criteria, cases


def sync(client, active):
    # Search by exact technical name and business wording before reading/upserting IDs.
    searches = {}
    for q in ['location-request', '\u0432\u043d\u0443\u0442\u0440\u0456\u0448\u043d\u0456 \u0437\u0430\u043f\u0438\u0442\u0438']:
        searches[q] = client.request('GET', PREFIX + '/test-cases?' + urllib.parse.urlencode(dict(q=q, limit=200)))
    save(('prod' if client.base_url == 'http://tcm.local' else 'stage') + '-search', searches)
    doc, criteria, cases = desired(active)
    fp = PREFIX + '/features/' + FEATURE
    old = client.get_optional(fp)
    payload = dict(featureId=FEATURE, module='WMS', title='Запити на внутрішнє переміщення батальйонів',
        description='Scoped права, межі батальйону, ресурси й залишки, кількість, коментарі та відповідь на запит.',
        documentation=doc, priority='HIGH')
    client.request('PUT' if old else 'POST', fp if old else PREFIX + '/features', payload)
    feature = client.request('GET', fp)
    for key, text in criteria:
        prior = next((a for a in feature['acceptanceCriteria'] if a['acId'] == key), None)
        body = dict(featureId=FEATURE, acKey=key, text=text)
        client.request('PUT' if prior else 'POST', PREFIX + '/acceptance-criteria/' + str(prior['id'])
            if prior else PREFIX + '/acceptance-criteria', body)
    feature = client.request('GET', fp)
    ids = {a['acId']: a['id'] for a in feature['acceptanceCriteria']}
    saved = []
    for case in cases:
        cp = PREFIX + '/test-cases/' + case['testId']
        prior = client.get_optional(cp)
        body = dict(case, acceptanceCriterionId=ids[case['acKey']])
        client.request('PUT' if prior else 'POST', cp if prior else PREFIX + '/test-cases', body)
        check = client.request('GET', cp)
        for key in ['title', 'description', 'expectedResult', 'status', 'apiAutomationIds', 'uiAutomationIds']:
            assert check[key] == body[key], (case['testId'], key)
        assert check['featureId'] == FEATURE and check['acId'] == case['acKey']
        saved.append(check)
    feature = client.request('GET', fp)
    assert feature['documentation'] == doc
    assert {a['acId']: a['text'] for a in feature['acceptanceCriteria']} == dict(criteria)
    assert {case['acId'] for case in saved} == set(dict(criteria)), 'Every AC must have a linked case'
    return dict(endpoint=client.base_url, feature=feature, cases=saved, verified=True)


def results(run_dir, regression=False):
    root = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    items = []
    cases = json.loads((ROOT / 'scripts/battalion_relocation_access_manifest.json').read_text(encoding='utf-8'))['cases'] if regression else desired(True)[2]
    for case in cases:
        method = re.search(r'#(\w+)', case['description']).group(1)
        nodes = [n for n in root.findall('.//test-method') if n.get('name') == method and n.get('is-config') != 'true']
        if not nodes:
            continue
        status = 'FAIL' if any(n.get('status') == 'FAIL' for n in nodes) else \
            'SKIPPED' if any(n.get('status') == 'SKIP' for n in nodes) else 'PASS'
        items.append(dict(testCaseId=case['testId'], status=status,
            durationMs=sum(int(n.get('duration-ms', '0')) for n in nodes),
            executedAt=nodes[0].get('started-at')[:19],
            errorMessage='\n'.join(n.findtext('exception/message') or '' for n in nodes)[:7000] or None))
    configs = [dict(method=n.get('name'), status=n.get('status'), error=n.findtext('exception/message'))
        for n in root.findall('.//test-method') if n.get('is-config') == 'true' and n.get('status') != 'PASS']
    return items, configs


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--active', action='store_true')
    parser.add_argument('--results-only', action='store_true')
    parser.add_argument('--regression', action='store_true')
    parser.add_argument('--run-dir', type=pathlib.Path)
    parser.add_argument('--run-id', default='battalion-internal-requests-dev-20261124-r1')
    args = parser.parse_args()
    if args.regression and not args.results_only:
        parser.error('--regression requires --results-only; existing requirements are not changed')
    feature_key = 'REQ-WMS-006' if args.regression else FEATURE
    config = tomllib.loads((pathlib.Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    for label, base, server in [('prod', 'http://tcm.local', 'tcm-ai-prod'), ('stage', 'http://localhost:18100', 'tcm-ai')]:
        try:
            client = TcmClient(base, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
            if args.results_only:
                synced = dict(feature=client.request('GET', PREFIX + '/features/' + feature_key))
            else:
                synced = sync(client, args.active)
                save(label + '-contract-readback', synced)
                print(label, 'contract verified', synced['feature']['id'], len(synced['cases']), flush=True)
            if args.run_dir:
                items, configs = results(args.run_dir, args.regression)
                assert items, 'No actual execution; refuse to fabricate a run'
                body = dict(remoteRunId=args.run_id, runName=args.run_id, environment='dev',
                    suite='battalion-relocation-access' if args.regression else 'battalion-internal-requests', featureId=synced['feature']['id'], results=items)
                checked = publish(client, body, feature_key)
                save(label + '-' + args.run_id, dict(payload=body, verified=checked, configurationFailures=configs))
                print(label, 'run verified', checked['run']['id'], flush=True)
        except Exception as error:
            save(label + '-sync-error', dict(endpoint=base, error=str(error)))
            print(label, type(error).__name__, str(error)[:250], flush=True)
