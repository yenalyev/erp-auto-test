"""CPMA-6682: update existing AC/cases and publish actual retest evidence to both TCMs."""
import argparse
import json
import re
import shutil
import socket
import xml.etree.ElementTree as ET
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
from functools import lru_cache
from sync_tcm_product_weight import client
from sync_tcm_location_region_archive import publish

socket.getaddrinfo = lru_cache(maxsize=32)(socket.getaddrinfo)

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/cpma-6682-r1'
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-LOG-TR'
SOURCE = 'src/test/java/com/erp/tests/ui/TransportRequestUiTest.java'
METHODS = {
    'managerCanFilterLocationBeyondFirstHundred': ('TC-TR-UI-011', 'Звідки'),
    'managerCanFilterDestinationBeyondFirstHundred': ('TC-TR-UI-012', 'Куди'),
    'managerFiltersAndStatusCountersFollowUiActions': ('TC-TR-UI-010', None),
}


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(c, env):
    feature = c.request('GET', PREFIX + '/features/' + FEATURE)
    before = {tid: c.get_optional(PREFIX + '/test-cases/' + tid) for tid, side in METHODS.values() if side}
    save(env + '-before', dict(endpoint=c.base_url, feature=feature, cases=before))
    doc = (ROOT / 'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    expected = re.search(r'^\| AC-16 \| (.+) \|$', doc, re.M).group(1)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-16')
    assert expected.startswith(ac['text']) or expected == ac['text'], 'Unexpected competing AC-16 contract'
    c.request('PUT', PREFIX + '/acceptance-criteria/' + str(ac['id']), dict(text=expected))
    c.request('PUT', PREFIX + '/features/' + FEATURE, dict(documentation=doc))
    source = (ROOT / SOURCE).read_text(encoding='utf-8')
    cases = []
    for method, (tid, side) in METHODS.items():
        if not side:
            continue
        assert '@TestCaseId("' + tid + '")' in source and 'void ' + method + '(' in source
        action = ('Створити активну локацію поза першими 100 та дві власні заявки: цільову й контрольну. '
                  'Перевірити API q та відповідний ID-фільтр під окремим керівником логістики. '
                  f'Відкрити журнал і «{side}», перевірити пошук без збігів, увести повну назву, вибрати локацію. '
                  'Перевірити цільову заявку, відсутність контрольної й лічильник 1. '
                  'Скинути фільтр, повторити пошук та перечитати обидві заявки без змін.')
        body = dict(featureId=FEATURE, acKey='AC-16', testId=tid,
                    title=f'CPMA-6682: «{side}» знаходить локацію поза першими 100 і фільтрує заявки',
                    description=action + '\nCode: ' + SOURCE + '#' + method,
                    priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI', automation=True,
                    preconditions='ERP dev; понад 100 доступних активних локацій. ADMIN готує динамічні дані; окремий актор logistics-request.manage виконує перевірку.',
                    testData='Ізольовані transport-* локації/заявки; target відсутній у size=100, присутній у q=повна назва. Tracked cleanup та GET readback.',
                    expectedResult=expected, tags='transport,logistics,location-search,CPMA-6682,automated',
                    apiAutomationIds=[], uiAutomationIds=[tid],
                    steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
        path = PREFIX + '/test-cases/' + tid
        c.request('PUT' if before[tid] else 'POST', path if before[tid] else PREFIX + '/test-cases', body)
        actual = c.request('GET', path)
        for key in ('title', 'description', 'expectedResult', 'uiAutomationIds', 'automation', 'preconditions', 'testData'):
            assert actual[key] == body[key], (tid, key)
        assert actual['acId'] == 'AC-16' and actual['featureId'] == FEATURE
        cases.append(actual)
    actual_feature = c.request('GET', PREFIX + '/features/' + FEATURE)
    assert actual_feature['documentation'] == doc
    assert next(a for a in actual_feature['acceptanceCriteria'] if a['acId'] == 'AC-16')['text'] == expected
    save(env + '-contract-readback', dict(endpoint=c.base_url, feature=actual_feature, cases=cases, verified=True))
    print(env, 'contract verified', actual_feature['id'], [x['id'] for x in cases], flush=True)


def collect(run_dir):
    tree = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    results = []
    configs = []
    for node in tree.findall('.//test-method'):
        if node.get('is-config') == 'true':
            configs.append(dict(method=node.get('name'), status=node.get('status'), error=node.findtext('exception/message')))
        elif node.get('name') in METHODS:
            results.append(dict(testCaseId=METHODS[node.get('name')][0],
                status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[node.get('status')],
                durationMs=int(node.get('duration-ms', '0')), executedAt=node.get('started-at')[:19],
                errorMessage=node.findtext('exception/message')))
    assert results and len(results) == len({x['testCaseId'] for x in results})
    attachments = []

    def visit(node):
        for attachment in node.get('attachments', []):
            name = attachment.get('name', '')
            source = run_dir / 'allure-results' / attachment['source']
            if attachment.get('type') == 'image/png':
                target = AUDIT / run_dir.name / source.name
                target.parent.mkdir(parents=True, exist_ok=True)
                shutil.copy2(source, target)
                attachments.append(dict(name=name, path=run_dir.name + '/' + source.name))
            elif (name.startswith(('LOGISTICS_', 'Cleanup ', 'TC-TR-UI-')) or name == 'Fixture identifiers'):
                attachments.append(dict(name=name, content=source.read_text(encoding='utf-8')))
        for step in node.get('steps', []):
            visit(step)

    for path in (run_dir / 'allure-results').glob('*.json'):
        if not (path.name.endswith('-result.json') or path.name.endswith('-container.json')):
            continue
        data = json.loads(path.read_text(encoding='utf-8'))
        visit(data)
        for node in data.get('befores', []) + data.get('afters', []):
            visit(node)
    payload = dict(remoteRunId=run_dir.name, environment='dev', suite='transport-requests',
                   runName='CPMA-6682 — ' + run_dir.name, results=results)
    save(run_dir.name + '-evidence', dict(payload=payload, configuration=configs, attachments=attachments))
    print('Actual results:', [(r['testCaseId'], r['status']) for r in results], flush=True)
    print('Configuration failures:', [(c['method'], c['status']) for c in configs if c['status'] != 'PASS'], flush=True)
    return payload


def finalize(c, env):
    feature = c.request('GET', PREFIX + '/features/' + FEATURE)
    snapshot = json.loads((AUDIT / (env + '-contract-readback.md')).read_text(encoding='utf-8')
                          .split('```json\n', 1)[1].rsplit('```', 1)[0])
    doc = (ROOT / 'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    # Do not overwrite documentation edited independently since this execution began.
    assert feature['documentation'] in (snapshot['feature']['documentation'], doc), 'Concurrent documentation edit; merge required'
    save(env + '-before-final-documentation', feature)
    c.request('PUT', PREFIX + '/features/' + FEATURE, dict(documentation=doc))
    actual = c.request('GET', PREFIX + '/features/' + FEATURE)
    assert actual['documentation'] == doc
    expected_ac = re.search(r'^\| AC-16 \| (.+) \|$', doc, re.M).group(1)
    assert next(a for a in actual['acceptanceCriteria'] if a['acId'] == 'AC-16')['text'] == expected_ac
    cases = [c.request('GET', PREFIX + '/test-cases/' + tid) for tid, _ in METHODS.values()]
    for case in cases:
        assert case['automation'] and case['featureId'] == FEATURE and case['acId'] == 'AC-16'
        assert case['testId'] in case['uiAutomationIds']
    runs = []
    for path in sorted(AUDIT.glob(env + '-*-run-readback.md')):
        saved = json.loads(path.read_text(encoding='utf-8').split('```json\n', 1)[1].rsplit('```', 1)[0])
        run = c.request('GET', PREFIX + '/test-runs/' + str(saved['run']['id']))
        assert run['environment'] == 'dev'
        assert {r['testId']: r['status'] for r in run['items']} == {r['testId']: r['status'] for r in saved['run']['items']}
        runs.append(run)
    save(env + '-final-readback', dict(endpoint=c.base_url, feature=actual, cases=cases, runs=runs, verified=True))
    print(env, 'final readback verified', actual['id'], 'runs', [r['id'] for r in runs], flush=True)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync', action='store_true')
    parser.add_argument('--run-dir', type=Path)
    parser.add_argument('--finalize', action='store_true')
    args = parser.parse_args()
    payload = collect(args.run_dir) if args.run_dir else None

    def work(env):
        try:
            c = client(env)
            if args.sync:
                sync(c, env)
            if payload:
                result = publish(c, payload, FEATURE)
                save(env + '-' + args.run_dir.name + '-run-readback', dict(**result, verified=True))
                print(env, 'run verified', result['run']['id'], flush=True)
            if args.finalize:
                finalize(c, env)
        except Exception as exc:
            save(env + '-blocked', dict(error=str(exc)))
            print(env, type(exc).__name__, str(exc)[:300], flush=True)

    with ThreadPoolExecutor(2) as pool:
        list(pool.map(work, ['production', 'stage']))


if __name__ == '__main__':
    main()
