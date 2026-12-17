"""CPMA-1290: read-before-write definitions and verified actual TestNG imports."""
import argparse
import json
import re
import socket
import sys
import tomllib
import xml.etree.ElementTree as ET
from functools import lru_cache
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/equipment-state-cpma1290-r1'
BASE = '/api/ai/projects/1'
REQ = 'REQ-EQU-STATE'
CASES = [
    ('API-001', 'AC-01', 'stockTransitReceiptAndIssuedFilters', 'На складі → В дорозі → Видано; точні фільтри й незмінний контроль'),
    ('API-002', 'AC-02', 'repairRetireAndRestoreKeepPlace', 'Ремонт, списання й відновлення на службі та на локації'),
    ('API-003', 'AC-03', 'kitRepairRequiresTakingPartOut', 'Єдиний стан комплекту; виймання дозволяє окремий ремонт складової'),
    ('API-004', 'AC-05', 'anonymousCannotChangeState', 'Неавторизована зміна стану відхилена без побічних змін'),
    ('API-005', 'AC-05', 'concurrentKitAndPartRepairStayUniform', 'Одночасний ремонт комплекту та включеної складової зберігає єдиний стан'),
    ('UI-001', 'AC-01', 'stateLabelsAndFiltersPersist', 'UI показує нові стани та фільтрує майно після reload'),
    ('UI-002', 'AC-04', 'transitLocationShowsRouteThenRecipient', 'UI колонки Локація: напрямок у дорозі та отримувач після приймання'),
]

def save(name, obj):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# TCM evidence\n\n```json\n' + json.dumps(obj, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def prepare(t, label, implemented):
    searches = {q: t.request('GET', BASE + '/test-cases?q=' + __import__('urllib.parse', fromlist=['quote']).quote(q) + '&limit=100') for q in ['CPMA-1290', 'IN_STOCK', 'стани майна']}
    save(label + '-search', searches)
    doc = (ROOT / 'docs/REQ-EQU-STATE.md').read_text(encoding='utf-8')
    path = BASE + '/features/' + REQ
    old = t.get_optional(path)
    save(label + '-feature-before', old)
    body = dict(title='Стани майна служби — CPMA-1290', description='Погоджений опис Jira від користувача: На складі, Видано, В ремонті, Списано; єдиний стан комплекту та маршрут у дорозі.', documentation=doc, priority='HIGH')
    t.request('PUT' if old else 'POST', path if old else BASE + '/features', body if old else dict(body, featureId=REQ, module='EQU'))
    feature = t.request('GET', path)
    for key, text in re.findall(r'^\| (AC-\d+) \| (.+) \|$', doc, re.M):
        ac = next((a for a in feature['acceptanceCriteria'] if a.get('acId', a.get('acKey')) == key), None)
        t.request('PUT' if ac else 'POST', BASE + '/acceptance-criteria' + ('/' + str(ac['id']) if ac else ''), dict(text=text) if ac else dict(featureId=REQ, acKey=key, text=text))
    feature = t.request('GET', path)
    assert feature['documentation'] == doc
    save(label + '-feature-verified', feature)
    for suffix, ac, method, title in CASES:
        tid = 'TC-EQS-' + suffix
        api = suffix.startswith('API')
        file = 'src/test/java/com/erp/tests/' + ('functional/equipment/EquipmentStateApiTest.java' if api else 'ui/EquipmentStateUiTest.java')
        if implemented:
            source = (ROOT / file).read_text(encoding='utf-8')
            assert '@TestCaseId("' + tid + '")' in source and method in source
        path = BASE + '/test-cases/' + tid
        old = t.get_optional(path)
        save(label + '-' + suffix + '-before', old)
        body = dict(title=title, description=f'{REQ}/{ac}; {file}#{method}. Погоджений контракт CPMA-1290. Java автоматизація ' + ('реалізована.' if implemented else 'запланована.'), featureId=REQ, acKey=ac,
                    status='ACTIVE' if implemented else 'DRAFT', priority='HIGH', severity='MAJOR', testType='FUNCTIONAL' if api else 'UI', automation=implemented,
                    apiAutomationIds=[tid] if api and implemented else [], uiAutomationIds=[tid] if not api and implemented else [],
                    preconditions='ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.',
                    steps=[dict(stepOrder=1, actionText='Створити ізольовані дані та виконати ' + method, expectedText=title), dict(stepOrder=2, actionText='Повторно прочитати змінені сутності та контроль; виконати cleanup.', expectedText='Контроль незмінний; cleanup підтверджено GET.')], expectedResult=title)
        t.request('PUT' if old else 'POST', path if old else BASE + '/test-cases', body if old else dict(body, testId=tid))
        saved = t.request('GET', path)
        for k, v in body.items():
            if k not in ['featureId', 'acKey']: assert saved[k] == v, (tid, k)
        assert saved['featureId'] == REQ and saved['acId'] == ac
        save(label + '-' + suffix + '-verified', saved)
    print(label, 'definitions verified', flush=True)

def results(t, label, run, adjacent=False):
    tree = ET.parse(ROOT / 'target' / run / 'surefire-reports/testng-results.xml')
    methods = {m: 'TC-EQS-' + s for s, _, m, _ in CASES}
    case_features={}
    if adjacent:
        methods = {'receivesIndependentKitsAndAssignsEveryPart':'TC-KIT-RCV-API-001',
                   'restorePersistsInBothHistories':'TC-EQRH-API-001',
                   'anonymousRestoreCannotMutate':'TC-EQRH-API-003'}
        for tid in methods.values():
            saved=t.request('GET',BASE+'/test-cases/'+tid)
            assert saved['testId']==tid
            case_features[tid]=saved['featureId']
    rows = []
    for m in tree.findall('.//test-method'):
        if m.get('is-config') == 'true' or m.get('name') not in methods: continue
        error = ''.join(m.find('exception').itertext()).strip() if m.find('exception') is not None else None
        rows.append(dict(testCaseId=methods[m.get('name')], status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[m.get('status')], durationMs=int(m.get('duration-ms', '0')), errorMessage=error, executedAt=m.get('started-at').split(' ')[0]))
    assert rows, 'No actual execution'
    # TCM has one execution status per stable case; retain every parameterized result in the input evidence.
    save(run+'-raw-executions',rows)
    grouped={}
    for row in rows: grouped.setdefault(row['testCaseId'],[]).append(row)
    rows=[]
    for tid, executions in grouped.items():
        status=next((s for s in ['FAIL','BLOCKED','SKIPPED'] if any(e['status']==s for e in executions)),'PASS')
        rows.append(dict(testCaseId=tid,status=status,durationMs=sum(e['durationMs'] for e in executions),
                         errorMessage='\n'.join(e['errorMessage'] for e in executions if e['errorMessage']) or None,
                         executedAt=min(e['executedAt'] for e in executions)))
    if adjacent:
        for feature_id in sorted(set(case_features.values())):
            f=t.request('GET',BASE+'/features/'+feature_id)
            selected=[r for r in rows if case_features[r['testCaseId']]==feature_id]
            body=dict(remoteRunId=run+'-'+feature_id,runName=run+' / '+feature_id,environment='dev',suite='equipment-state-adjacent',featureId=f['id'],results=selected)
            publish(t,label,run+'-'+feature_id,body)
        return
    f = t.request('GET', BASE + '/features/' + REQ)
    body = dict(remoteRunId=run, runName=run, environment='dev', suite='equipment-state', featureId=f['id'], results=rows)
    publish(t,label,run,body)

def publish(t,label,run,body):
    rows=body['results']
    save(run + '-import-input', body)
    imported = t.request('POST', BASE + '/test-runs/import', body)
    rid = imported.get('id', imported.get('runId'))
    saved = t.request('GET', BASE + '/test-runs/' + str(rid))
    assert saved['environment']=='dev'
    assert len(saved['items']) == len(rows)
    assert sorted((i['testId'], i['status']) for i in saved['items']) == sorted((i['testCaseId'], i['status']) for i in rows)
    for item in saved['items']:
        expected=next(r for r in rows if r['testCaseId']==item['testId'])
        assert item['executedAt'].startswith(expected['executedAt'])
    save(label + '-' + run + '-verified', saved)
    cases=[]
    for row in rows:
        case=t.request('GET',BASE+'/test-cases/'+row['testCaseId'])
        assert case['executionStatus']==row['status'],(row['testCaseId'],case['executionStatus'],row['status'])
        cases.append(dict(testId=case['testId'],id=case['id'],executionStatus=case['executionStatus']))
    save(label+'-'+run+'-case-statuses-verified',cases)
    print(label, 'run', rid, 'verified', flush=True)

def adjacent_definitions(prod,stage):
    # Only the executed adjacent cases are added when their stable IDs are missing on stage.
    for tid in ['TC-KIT-RCV-API-001','TC-EQRH-API-001','TC-EQRH-API-003']:
        old=stage.get_optional(BASE+'/test-cases/'+tid)
        if old is not None: continue
        source=prod.request('GET',BASE+'/test-cases/'+tid)
        feature_id=source['featureId'];path=BASE+'/features/'+feature_id
        feature=prod.request('GET',path);existing=stage.get_optional(path)
        save('stage-adjacent-'+feature_id+'-before',existing)
        if existing is None:
            fields={k:feature[k] for k in ['featureId','title','description','documentation','module','priority'] if feature.get(k) is not None}
            stage.request('POST',BASE+'/features',fields)
        existing=stage.request('GET',path)
        for ac in feature['acceptanceCriteria']:
            key=ac.get('acId',ac.get('acKey'))
            saved=next((a for a in existing['acceptanceCriteria'] if a.get('acId',a.get('acKey'))==key),None)
            if saved is None:stage.request('POST',BASE+'/acceptance-criteria',dict(featureId=feature_id,acKey=key,text=ac['text']))
            else:assert saved['text']==ac['text'],(feature_id,key,'stage/prod contract mismatch')
        saved=stage.request('GET',path);save('stage-adjacent-'+feature_id+'-verified',saved)
        fields={k:source[k] for k in ['testId','title','description','status','priority','severity','testType','automation','apiAutomationIds','uiAutomationIds','preconditions','steps','expectedResult'] if source.get(k) is not None}
        fields.update(featureId=feature_id,acKey=source['acId'])
        save('stage-adjacent-'+tid+'-before',old)
        stage.request('POST',BASE+'/test-cases',fields)
        saved=stage.request('GET',BASE+'/test-cases/'+tid)
        for k,v in fields.items():
            if k!='acKey':assert saved[k]==v,(tid,k)
        assert saved['acId']==fields['acKey']
        save('stage-adjacent-'+tid+'-verified',saved)
        print('stage adjacent case copied and verified',tid,flush=True)

if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    socket.getaddrinfo = lru_cache(maxsize=64)(socket.getaddrinfo)
    p = argparse.ArgumentParser(); p.add_argument('mode', choices=['prepare', 'results','adjacent-definitions']); p.add_argument('--implemented', action='store_true'); p.add_argument('--adjacent', action='store_true'); p.add_argument('--run', default='equipment-state-dev-r1'); a = p.parse_args()
    cfg = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    if a.mode=='adjacent-definitions':
        adjacent_definitions(TcmClient('http://tcm.local',cfg['mcp_servers']['tcm-ai-prod']['env']['TCM_AI_TOKEN']),TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']))
        sys.exit(0)
    for label, key, url in [('production', 'tcm-ai-prod', 'http://tcm.local'), ('stage', 'tcm-ai', 'http://localhost:18100')]:
        t = TcmClient(url, cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if a.mode == 'prepare': prepare(t, label, a.implemented)
        else: results(t, label, a.run, a.adjacent)
