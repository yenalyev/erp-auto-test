"""Idempotent location-region archive contract/case sync and actual TestNG result import.

Uses the explicit supported endpoints, never the stale MCP endpoint configuration.
Tokens are read in memory and never included in evidence. Text evidence is Markdown.
"""
from __future__ import annotations
import argparse
from datetime import datetime
import json
import os
from pathlib import Path
import re
import shutil
import tomllib
import xml.etree.ElementTree as ET
import urllib.request

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-24/location-region-archive-r1'
FEATURE = 'REQ-LOC-REGION-ARCHIVE'
PREFIX = '/api/ai/projects/1'
DOC = ROOT / 'docs/REQ-LOC-REGION-ARCHIVE.md'


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n'
        + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def desired():
    document = DOC.read_text(encoding='utf-8')
    criteria = [dict(acKey=key, text=text, featureId=FEATURE)
                for key, text in re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', document, re.M)]
    cases = []
    for test_id, acs, cls, method, detail in re.findall(
            r'^- \*\*(TC-LRA-(?:API|UI)-\d+) \[([^\]]+)\]:\*\* `(\w+)#(\w+)` — (.+)$', document, re.M):
        ui = '-UI-' in test_id
        source = ROOT / f'src/test/java/com/erp/tests/{"ui" if ui else "functional/storage"}/{cls}.java'
        code = source.read_text(encoding='utf-8')
        assert f'@TestCaseId("{test_id}")' in code and f'void {method}(' in code
        cases.append(dict(testId=test_id, featureId=FEATURE, acKey=acs.split(',')[0].strip(),
            title=detail.split(';')[0][:200], description=f'{cls}#{method}; AC={acs}; suite=location-region-archive.\n{detail}',
            preconditions='ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.',
            testData='Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.',
            expectedResult=detail, steps=[dict(stepOrder=1, actionText=detail, expectedText=detail)],
            status='ACTIVE', priority='HIGH', severity='MAJOR', testType='UI' if ui else 'FUNCTIONAL',
            tags='locations,regions,archive,dev,automated', automation=True,
            apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else []))
    assert len(criteria) == 10 and len(cases) == 16
    return dict(feature=dict(featureId=FEATURE, parentFeatureId='REQ-STR', module='STR',
        title='Регіони локації та перевірки перед ручним архівуванням', priority='HIGH',
        description='Усі ролі регіонів у картці, контрольоване архівування, атомарні відмови, історія та права. Відкриті А–Д не погоджені.',
        documentation=document), criteria=criteria, cases=cases)


def clients():
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    for label, server, url in [('stage', 'tcm-ai', 'http://localhost:18100'),
                               ('prod', 'tcm-ai-prod', 'http://tcm.local')]:
        yield label, TcmClient(url, cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])


def sync(client, data):
    # Read parent and existing objects before mutation; search the feature scope to avoid duplicate cases.
    assert client.request('GET', PREFIX+'/features/REQ-STR')['featureId'] == 'REQ-STR'
    path = PREFIX+'/features/'+FEATURE
    current = client.get_optional(path)
    client.request('PUT' if current else 'POST', path if current else PREFIX+'/features', data['feature'])
    feature = client.request('GET', path)
    for ac in data['criteria']:
        old = next((a for a in feature['acceptanceCriteria'] if a['acId'] == ac['acKey']), None)
        client.request('PUT' if old else 'POST', PREFIX+f"/acceptance-criteria/{old['id']}" if old
                       else PREFIX+'/acceptance-criteria', ac)
    feature = client.request('GET', path)
    ac_ids = {a['acId']: a['id'] for a in feature['acceptanceCriteria']}
    saved_cases = []
    for case in data['cases']:
        path_case = PREFIX+'/test-cases/'+case['testId']
        old = client.get_optional(path_case)
        wanted = dict(case, acceptanceCriterionId=ac_ids[case['acKey']])
        client.request('PUT' if old else 'POST', path_case if old else PREFIX+'/test-cases', wanted)
        saved = client.request('GET', path_case)
        for key in ['title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds']:
            assert saved[key] == wanted[key], (case['testId'], key)
        assert saved['automation'] and saved['featureId'] == FEATURE and saved['acId'] == case['acKey']
        saved_cases.append(saved)
    feature = client.request('GET', path)
    assert feature['documentation'] == data['feature']['documentation']
    assert {a['acId']: a['text'] for a in feature['acceptanceCriteria']} == {a['acKey']: a['text'] for a in data['criteria']}
    return dict(endpoint=client.base_url, feature=feature, cases=saved_cases, verified=True)


def collect(run_dir):
    root = ET.parse(run_dir/'surefire-reports/testng-results.xml').getroot()
    cases = desired()['cases']
    results, instances = [], []
    configs = [dict(method=n.get('name'), status=n.get('status'), message=(n.findtext('exception/message') or '')[:3000])
               for n in root.findall('.//test-method') if n.get('is-config') == 'true' and n.get('status') != 'PASS']
    for case in cases:
        method = re.search(r'#(\w+);', case['description']).group(1)
        nodes = [n for n in root.findall('.//test-method') if n.get('name') == method and n.get('is-config') != 'true']
        if not nodes: continue
        statuses = [n.get('status') for n in nodes]
        status = 'FAIL' if 'FAIL' in statuses else 'SKIPPED' if 'SKIP' in statuses else 'PASS'
        errors = '\n'.join((n.findtext('exception/message') or '').strip() for n in nodes if n.get('status') != 'PASS')
        if status == 'SKIPPED' and configs: errors += '\nConfiguration errors: '+json.dumps(configs, ensure_ascii=False)
        results.append(dict(testCaseId=case['testId'], status=status,
            durationMs=sum(int(n.get('duration-ms', '0')) for n in nodes),
            executedAt=(nodes[0].get('started-at') or datetime.now().isoformat())[:19], errorMessage=errors[:7000] or None))
        instances.extend(dict(testId=case['testId'], method=method, status=n.get('status'),
            params=[p.findtext('value') for p in n.findall('./params/param')],
            message=(n.findtext('exception/message') or '').strip()[:5000]) for n in nodes)
    assert results, 'No actual feature test execution; do not invent a TCM run'
    return dict(remoteRunId=run_dir.name, environment='dev', suite='location-region-archive',
        runName='Регіони та архівування локацій — dev — '+run_dir.name, results=results), instances, configs


def publish(client, payload, feature_key):
    feature = client.request('GET', PREFIX+'/features/'+feature_key)
    body = dict(payload, featureId=feature['id'])
    try:
        imported = client.request('POST', PREFIX+'/test-runs/import', body)
    except RuntimeError as exc:
        if client.base_url != 'http://localhost:18100' or 'HTTP 405' not in str(exc): raise
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, sep, value = line.partition('=')
            if sep and not key.lstrip().startswith('#'): values[key.strip()] = value.strip().strip('"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(client.base_url+f"/api/autotest/suites/features/{feature['id']}", headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response: scope = json.load(response)
        assert {r['testCaseId'] for r in body['results']}.issubset(scope['automationTestIds'])
        request = urllib.request.Request(client.base_url+'/api/autotest/runs', method='POST', headers=headers,
            data=json.dumps(body, ensure_ascii=False).encode('utf-8'))
        with urllib.request.urlopen(request, timeout=60) as response: imported = json.load(response)
    run_id = imported.get('runId') or imported.get('run', {}).get('id') or imported.get('id')
    verified = client.request('GET', PREFIX+f'/test-runs/{run_id}')
    assert verified['environment'] == 'dev'
    assert not imported.get('unmatched') and not imported.get('outOfScope')
    assert {r['testId']: r['status'] for r in verified['items']} == {r['testCaseId']: r['status'] for r in body['results']}
    # Read the linked cases too, to prove imported execution statuses persisted.
    case_statuses = []
    for result in body['results']:
        case = client.request('GET', PREFIX+'/test-cases/'+result['testCaseId'])
        assert case['executionStatus'] == result['status'], result['testCaseId']
        case_statuses.append(dict(testId=case['testId'], executionStatus=case['executionStatus']))
    return dict(endpoint=client.base_url, run=verified, importResponse=imported, caseStatuses=case_statuses)


def main():
    global AUDIT
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit-dir', type=Path, help='Separate evidence directory; preserve earlier executions')
    parser.add_argument('--sync', action='store_true')
    parser.add_argument('--run-dir', type=Path)
    parser.add_argument('--regression', action='store_true')
    parser.add_argument('--tcm', choices=['all', 'stage', 'prod'], default='all')
    args = parser.parse_args()
    if args.audit_dir:
        AUDIT = args.audit_dir
    selected_clients = [(label, client) for label, client in clients() if args.tcm in ('all', label)]
    if args.sync:
        for label, client in selected_clients:
            try:
                result = sync(client, desired())
                save(label+'-contract-readback', result)
                print(label, 'contract verified', len(result['cases']), 'cases')
            except Exception as exc:
                save(label+'-sync-blocked', dict(endpoint=client.base_url, error=str(exc)))
                print(label, type(exc).__name__, str(exc)[:180])
    if args.run_dir:
        payload, instances, configs = collect(args.run_dir)
        if args.regression:
            root = ET.parse(args.run_dir/'surefire-reports/testng-results.xml').getroot()
            methods = {'testDeactivateStorageHidesFromActiveNames':'TC-STR-006',
                       'testUnarchiveStorageRestoresActiveNames':'TC-STR-007',
                       'testDeactivatedNameCanBeReusedForNewStorage':'TC-STR-008'}
            payload['results'] = [dict(testCaseId=methods[n.get('name')],
                status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')],
                durationMs=int(n.get('duration-ms','0')), executedAt=n.get('started-at')[:19],
                errorMessage=(n.findtext('exception/message') or '').strip() or None)
                for n in root.findall('.//test-method') if n.get('name') in methods and n.get('is-config') != 'true']
            assert len(payload['results']) == 3
            payload['remoteRunId'] += '-regression'
            payload['runName'] += ' — суміжна регресія локацій'
        save(payload['remoteRunId']+'-results', dict(importPayload=payload, instances=instances, configurationFailures=configs))
        for label, client in selected_clients:
            try:
                verified = publish(client, payload, 'REQ-STR' if args.regression else FEATURE)
                suffix = '-regression' if args.regression else ''
                save(args.run_dir.name+suffix+'-'+label+'-run-verified', verified)
                print(label, 'run verified', verified['run']['id'])
            except Exception as exc:
                save(payload['remoteRunId']+'-'+label+'-run-blocked', dict(endpoint=client.base_url, error=str(exc), payload=payload))
                print(label, type(exc).__name__, str(exc)[:180])


if __name__ == '__main__': main()
