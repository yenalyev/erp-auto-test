"""Synchronize only LOCATION history AC/case; collect actual maintained-suite evidence.

Production writes use tcm-ai-prod MCP. Local AI endpoint is explicitly :18100,
independent of the different tcm-ai MCP endpoint configured on this machine.
"""
from __future__ import annotations

import argparse
from datetime import datetime
import json
import re
import shutil
from pathlib import Path
import xml.etree.ElementTree as ET

import sync_tcm_operation_history_tabs as history

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29/history-location-access'
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-OPER-HIST-TABS'
CASE = 'TC-HIST-TABS-UI-020'


def save(name, data):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / name).write_text(json.dumps(data, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


def sync_local():
    client = history.stage_client()
    assert client.base_url == 'http://localhost:18100'
    desired = history.payload()
    feature_path = f'{PREFIX}/features/{FEATURE}'
    feature = client.request('GET', feature_path)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-09')
    wanted_ac = next(a for a in desired['criteria'] if a['acKey'] == 'AC-09')['text']
    case_path = f'{PREFIX}/test-cases/{CASE}'
    case = client.request('GET', case_path)
    assert case['featureId'] == FEATURE and case['acId'] == 'AC-09'
    save('local-before.json', dict(feature=feature, case=case))
    client.request('PUT', feature_path, dict(documentation=desired['feature']['documentation']))
    client.request('PUT', f"{PREFIX}/acceptance-criteria/{ac['id']}", dict(text=wanted_ac))
    wanted_case = next(c for c in desired['cases'] if c['testId'] == CASE)
    client.request('PUT', case_path, dict(wanted_case, acceptanceCriterionId=ac['id']))
    feature = client.request('GET', feature_path)
    case = client.request('GET', case_path)
    assert feature['documentation'] == desired['feature']['documentation']
    assert next(a['text'] for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-09') == wanted_ac
    for key in ('title', 'description', 'preconditions', 'testData', 'expectedResult', 'uiAutomationIds'):
        assert case[key] == wanted_case[key], key
    assert case['automation'] is True and case['acId'] == 'AC-09'
    save('local-readback.json', dict(feature=feature, case=case))
    return dict(baseUrl=client.base_url, featureDbId=feature['id'], acDbId=ac['id'], caseId=case['id'], result='SUCCESS')


def collect(run_dir):
    AUDIT.mkdir(parents=True, exist_ok=True)
    run_dir = run_dir.resolve()
    ids = ['TC-HIST-TABS-UI-' + suffix for suffix in ('019', '020', '021', '022')]
    root = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    configurations = [dict(method=n.get('name'), error=(n.findtext('exception/message') or '').strip())
                      for n in root.findall('.//test-method')
                      if n.get('is-config') == 'true' and n.get('status') == 'FAIL']
    records = []
    for case in history.payload()['cases']:
        if case['testId'] not in ids:
            continue
        method = re.search(r'OperationHistoryTabsAccessUiTest#(\w+)', case['description']).group(1)
        nodes = [n for n in root.findall('.//test-method')
                 if n.get('name') == method and n.get('is-config') != 'true']
        assert len(nodes) == 1, (method, len(nodes))
        node = nodes[0]
        message = (node.findtext('exception/message') or '').strip()
        if configurations:
            message += '\nConfiguration failures: ' + json.dumps(configurations, ensure_ascii=False)
        records.append(dict(testCaseId=case['testId'], status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[node.get('status')],
                            durationMs=int(node.get('duration-ms')),
                            executedAt=datetime.fromisoformat(node.get('started-at')[:19]).isoformat(timespec='seconds'),
                            errorMessage=message[:5000] or None))
    assert len(records) == len(ids)
    result = dict(counts={s: sum(r['status'] == s for r in records) for s in ('PASS', 'FAIL', 'SKIPPED')},
                  configurationFailures=configurations, runDirectory=str(run_dir), results=records,
                  cleanup=[dict(method=n.get('name'), status=n.get('status')) for n in root.findall('.//test-method')
                           if n.get('is-config') == 'true' and n.get('name') in ('cleanupAccessData', 'globalTeardown')],
                  tcmImport=dict(projectId=1, remoteRunId=run_dir.name, environment='dev',
                                 suite='operation-history-resource-export',
                                 runName='LOCATION P resource history isolation and adjacent regression — dev', results=records))
    shutil.copyfile(run_dir / 'surefire-reports/testng-results.xml', AUDIT / (run_dir.name + '-testng.xml'))
    evidence = AUDIT / (run_dir.name + '-evidence')
    evidence.mkdir(exist_ok=True)
    for source in (run_dir / 'allure-results').glob('*'):
        if source.is_file():
            shutil.copyfile(source, evidence / source.name)
    def attachments(node):
        yield from node.get('attachments', [])
        for step in node.get('steps', []):
            yield from attachments(step)
    index = ['# Evidence index', '']
    for source in sorted((run_dir / 'allure-results').glob('*-result.json')):
        case = json.loads(source.read_text(encoding='utf-8'))
        index.extend(['## ' + case['name'], ''])
        for attachment in attachments(case):
            index.append(f"- [{attachment['name']}]({evidence.name}/{attachment['source']})")
        index.append('')
    (AUDIT / (run_dir.name + '-evidence.md')).write_text('\n'.join(index), encoding='utf-8')
    save(run_dir.name + '-results.json', result)
    return dict(counts=result['counts'], configurationFailures=result['configurationFailures'], result='COLLECTED')


def verify_local(run_id):
    client = history.stage_client()
    assert client.base_url == 'http://localhost:18100'
    feature = client.request('GET', f'{PREFIX}/features/{FEATURE}')
    run = client.request('GET', f'{PREFIX}/test-runs/{run_id}')
    assert run['status'] == 'COMPLETED' and run['environment'] == 'dev'
    cases = [client.request('GET', f"{PREFIX}/test-cases/{item['testId']}") for item in run['items']]
    assert len(cases) == 4 and all(c['automation'] and c['executionStatus'] == 'PASS' for c in cases)
    assert all(i['status'] == 'PASS' for i in run['items'])
    assert feature['documentation'] == history.payload()['feature']['documentation']
    case = next(c for c in cases if c['testId'] == CASE)
    assert case['featureId'] == FEATURE and case['acId'] == 'AC-09' and case['uiAutomationIds'] == [CASE]
    save('final-local-readback.json', dict(baseUrl=client.base_url, featureId=FEATURE, featureDbId=feature['id'],
                                         documentationMatchesRepository=True, cases=cases, run=run))
    return dict(result='SUCCESS', runId=run_id, casesVerified=len(cases), documentationVerified=True)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync-local', action='store_true')
    parser.add_argument('--collect', type=Path)
    parser.add_argument('--import-local', type=Path)
    parser.add_argument('--verify-local-run', type=int)
    args = parser.parse_args()
    if args.sync_local:
        output = sync_local()
        save('local-sync.json', output)
    elif args.collect:
        output = collect(args.collect)
    elif args.import_local:
        output = history.import_stage(args.import_local)
        save(args.import_local.stem.replace('-results', '') + '-local-run.json', output)
        output = dict(result=output['result'], runId=output['run']['id'])
    elif args.verify_local_run:
        output = verify_local(args.verify_local_run)
    else:
        parser.error('Choose --sync-local, --collect, or --import-local')
    print(json.dumps(output, ensure_ascii=False))
