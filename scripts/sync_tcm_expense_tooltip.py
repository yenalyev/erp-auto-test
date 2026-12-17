"""Additive AC-11/case sync and verified publication of actual expense suite results."""
import argparse
import json
import re
from pathlib import Path
import tomllib
from collections import defaultdict
from sync_tcm_expense_write_off import FEATURE, CASES, ACTIONS
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-16/expense-description-tooltip-r1'
PREFIX = '/api/ai/projects/1'


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.json')).write_text(json.dumps(value, ensure_ascii=False, indent=2), encoding='utf-8')


def client(label):
    cfg = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    server, endpoint = ('tcm-ai-prod', 'http://tcm.local') if label == 'prod' else ('tcm-ai', 'http://localhost:18100')
    return TcmClient(endpoint, cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])


def sync(c, label):
    path = PREFIX + '/features/' + FEATURE
    before = c.request('GET', path)
    save(label + '-feature-before', before)
    doc = (ROOT / 'docs/REQ-WMS-EXPENSE.md').read_text(encoding='utf-8')
    text = ' '.join(re.search(r'- AC-11: (.*?)(?=\n\n##)', doc, re.S)[1].split())
    heading = '## Tooltip повного опису (16.12.2026)'
    section = heading + '\n\nAC-11: ' + text + '\n\nАвтотести: TC-EXP-UI-007/008/009; ExpenseWriteOffUiTest; suite expense-write-off.\n'
    current_doc = before.get('documentation') or ''
    updated_doc = (re.sub(r'(?ms)^' + re.escape(heading) + r'\n.*?(?=^## |\Z)', lambda _: section + '\n', current_doc)
                   if heading in current_doc else current_doc.rstrip() + '\n\n' + section)
    c.request('PUT', path, {'documentation': updated_doc})
    ac = next((a for a in before['acceptanceCriteria'] if a['acId'] == 'AC-11'), None)
    c.request('PUT' if ac else 'POST', PREFIX + '/acceptance-criteria' + (f"/{ac['id']}" if ac else ''),
              dict(featureId=FEATURE, acKey='AC-11', text=text))
    feature = c.request('GET', path)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-11')
    verified = []
    for suffix, ac_key, method, title in CASES:
        if ac_key != 'AC-11':
            continue
        test_id = 'TC-EXP-' + suffix
        case_path = PREFIX + '/test-cases/' + test_id
        existing = c.get_optional(case_path)
        save(label + '-' + test_id + '-before', existing)
        body = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=ac['id'], title=title,
                    description=f'ExpenseWriteOffUiTest#{method}; suite expense-write-off; docs/REQ-WMS-EXPENSE.md AC-11.',
                    preconditions='ERP dev; ADMIN; динамічні власні локації A/B/постачальник, ресурси й операції; cleanup із повторним GET.',
                    expectedResult=text, status='ACTIVE', priority='MEDIUM', severity='MINOR', testType='UI',
                    tags='expense-write-off,description,tooltip,dev', uiAutomationIds=[test_id],
                    steps=[dict(stepOrder=i, actionText=action, expectedText=text if i == len(ACTIONS[suffix]) else 'Власні дані підготовлено; крок виконано.')
                           for i, action in enumerate(ACTIONS[suffix], 1)])
        c.request('PUT' if existing else 'POST', case_path if existing else PREFIX + '/test-cases', body)
        saved = c.request('GET', case_path)
        for key in ('title', 'description', 'preconditions', 'expectedResult', 'status', 'uiAutomationIds'):
            assert saved[key] == body[key], (label, test_id, key)
        assert saved['featureId'] == FEATURE and saved['acId'] == 'AC-11'
        assert saved['automation'] is True
        assert [{k:s.get(k) for k in ('stepOrder', 'actionText', 'expectedText')} for s in saved['steps']] == body['steps']
        verified.append(saved)
    saved = c.request('GET', path)
    assert saved['documentation'] == updated_doc
    assert next(a for a in saved['acceptanceCriteria'] if a['acId'] == 'AC-11')['text'] == text
    save(label + '-sync-verified', dict(endpoint=c.base_url, feature=saved, cases=verified))
    print(json.dumps(dict(label=label, featureId=saved['id'], cases=[x['testId'] for x in verified], verified=True)), flush=True)


def publish(c, label, result_path):
    data = json.loads(result_path.read_text(encoding='utf-8'))
    groups = defaultdict(list)
    missing = []
    for result in data['results']:
        case = c.get_optional(PREFIX + '/test-cases/' + result['testCaseId'])
        if not case:
            missing.append(result['testCaseId'])
            continue
        groups[case['featureId']].append(result)
    saved_runs = []
    for business_id, results in groups.items():
        feature = c.request('GET', PREFIX + '/features/' + business_id)
        body = dict(projectId=1, featureId=feature['id'], environment='dev', suite='expense-write-off',
                    remoteRunId=data['run'] + '-' + business_id, runName='Списання витрат — ' + data['run'], results=results)
        for result in results:
            if result['status'] == 'SKIPPED' and data['configurationFailures']:
                result['status'] = 'BLOCKED'
                result['errorMessage'] = 'Configuration failure: ' + str(data['configurationFailures'])
        imported = c.request('POST', PREFIX + '/test-runs/import', body)
        run = c.request('GET', PREFIX + f"/test-runs/{imported['runId']}")
        actual = {item['automationTestId']:item for item in run['items']}
        assert run['environment'] == 'dev'
        for result in results:
            assert actual[result['testCaseId']]['status'] == result['status'], (label, result)
        saved_runs.append(dict(featureId=business_id, imported=imported, run=run))
    save(label + '-' + data['run'] + '-runs-verified', dict(endpoint=c.base_url, runs=saved_runs, missingCases=missing))
    print(json.dumps(dict(label=label, runs=[x['run']['id'] for x in saved_runs], missingCases=missing, verified=not missing)), flush=True)


def sync_missing_regression(c, label):
    feature = c.request('GET', PREFIX + '/features/' + FEATURE)
    criteria = {a['acId']:a for a in feature['acceptanceCriteria']}
    created = []
    for suffix, ac_key, method, title in CASES:
        if ac_key == 'AC-11':
            continue
        test_id = 'TC-EXP-' + suffix
        path = PREFIX + '/test-cases/' + test_id
        current = c.get_optional(path)
        if current:
            continue
        ui = suffix.startswith('UI')
        cls = 'ExpenseWriteOffUiTest' if ui else 'ExpenseWriteOffApiTest'
        source = ROOT / ('src/test/java/com/erp/tests/ui' if ui else 'src/test/java/com/erp/tests/functional/storage') / (cls + '.java')
        assert f'void {method}(' in source.read_text(encoding='utf-8')
        body = dict(testId=test_id, title=title, featureId=FEATURE, acceptanceCriterionId=criteria[ac_key]['id'],
                    description=f'{cls}#{method}; suite expense-write-off. Відсутній запис додано за наявним автотестом і вимогою; очікування не змінено.',
                    preconditions='ERP dev; ADMIN; власні динамічні локації, ресурси й операції; cleanup лише власних ID.',
                    expectedResult=criteria[ac_key]['text'], status='ACTIVE', priority='HIGH', severity='MAJOR',
                    testType='UI' if ui else 'FUNCTIONAL', tags='expense-write-off,dev',
                    uiAutomationIds=[test_id] if ui else [], apiAutomationIds=[] if ui else [test_id],
                    steps=[dict(stepOrder=i, actionText=action, expectedText=criteria[ac_key]['text']) for i,action in enumerate(ACTIONS[suffix],1)])
        c.request('POST', PREFIX + '/test-cases', body)
        saved = c.request('GET', path)
        for key in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds'):
            assert saved[key] == body[key]
        assert saved['featureId'] == FEATURE and saved['acId'] == ac_key and saved['automation'] is True
        created.append(saved)
        save(label + '-regression-cases-created', dict(endpoint=c.base_url, cases=created))
        print(json.dumps(dict(label=label, created=test_id, verified=True)), flush=True)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--label', choices=['prod', 'stage'], required=True)
    parser.add_argument('--results', type=Path)
    parser.add_argument('--missing-regression', action='store_true')
    args = parser.parse_args()
    c = client(args.label)
    if args.missing_regression:
        sync_missing_regression(c, args.label)
    elif args.results:
        publish(c, args.label, args.results)
    else:
        sync(c, args.label)
