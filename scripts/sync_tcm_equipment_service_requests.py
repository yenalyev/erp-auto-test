"""Read/merge/readback service request contract; publish only parsed execution evidence."""
import argparse
import json
import socket
import tomllib
import urllib.parse
from functools import lru_cache
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-16/equipment-service-requests-r1'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-EQU-SREQ'
socket.getaddrinfo = lru_cache(maxsize=64)(socket.getaddrinfo)

def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# TCM evidence\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def discover(client, label):
    found = {}
    for q in ['закріплення майна', 'познач', 'служб', 'SREQ']:
        result = client.request('GET', BASE + '/test-cases?' + urllib.parse.urlencode(dict(q=q, limit=1000)))
        save(label + '-search-' + str(len(found)), dict(query=q, cases=result))
        for case in result:
            found[case['testId']] = case
    features = sorted({c['featureId'] for c in found.values() if c.get('featureId')})
    selected = []
    for feature in features:
        if feature.startswith('REQ-EQU') or 'SREQ' in feature:
            full = client.request('GET', BASE + '/features/' + feature)
            save(label + '-existing-' + feature, full)
            selected.append(dict(id=feature, title=full['title']))
    print(label, json.dumps(selected, ensure_ascii=True), flush=True)

def definitions(client, label):
    data = json.loads((AUDIT / 'contract.md').read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
    path = BASE + '/features/' + FEATURE
    old = client.get_optional(path)
    save(label + '-feature-before', old)
    body = dict(title='Запит до служби на закріплення майна', description='Незалежний запит і рішення для кожної одиниці майна; позначки служб, права й сповіщення. Контракт уточнений користувачем.', documentation=(ROOT / 'docs/REQ-EQU-SREQ.md').read_text(encoding='utf-8'), priority='HIGH')
    if old:
        if any(old.get(k)!=v for k,v in body.items()):client.request('PUT', path, body)
    else:
        client.request('POST', BASE + '/features', dict(featureId=FEATURE, module='EQU', **body))
    current=client.request('GET',path)
    for ac in data['acs']:
        prior = next((a for a in current['acceptanceCriteria'] if a['acId'] == ac['key']), None)
        acbody = dict(featureId=FEATURE, acKey=ac['key'], text=ac['text'])
        if not prior or prior['text']!=ac['text']:
            client.request('PUT' if prior else 'POST', BASE + '/acceptance-criteria' + ('/' + str(prior['id']) if prior else ''), acbody)
    feature = client.request('GET', path)
    cases = []
    for case in data['cases']:
        cp = BASE + '/test-cases/' + case['id']
        previous = client.get_optional(cp)
        save(label + '-before-' + case['id'], previous)
        ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == case['ac'])
        ui = '-UI-' in case['id']
        body = dict(testId=case['id'], featureId=FEATURE, acKey=case['ac'], acceptanceCriterionId=ac['id'],
                    title=case['title'], description=case['source'], expectedResult=case['expected'],
                    preconditions='ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.',
                    testType='UI' if ui else 'FUNCTIONAL', status='ACTIVE', priority='HIGH', severity='MAJOR',
                    tags='equipment,service-request,automated', apiAutomationIds=[] if ui else [case['id']], uiAutomationIds=[case['id']] if ui else [],
                    steps=[dict(stepOrder=1, actionText=case['steps'], expectedText=case['expected']),
                           dict(stepOrder=2, actionText='Повторно прочитати змінені й контрольні сутності; перевірити cleanup.', expectedText='Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні.')])
        compare={k:v for k,v in body.items() if k not in ['testId','acKey','acceptanceCriterionId','steps']}
        changed=not previous or any(previous.get(k)!=v for k,v in compare.items())
        if previous:
            changed=changed or [(s['actionText'],s.get('expectedText')) for s in previous['steps']]!=[(s['actionText'],s.get('expectedText')) for s in body['steps']]
        if changed:client.request('PUT' if previous else 'POST', cp if previous else BASE + '/test-cases', body)
        saved = client.request('GET', cp) if changed else previous
        for key in ['title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds']:
            assert saved[key] == body[key], key
        assert saved['automation'] and saved['featureId'] == FEATURE and saved['acId'] == case['ac']
        cases.append(saved)
    retired=[]
    for case in data.get('retiredCases',[]):
        cp=BASE+'/test-cases/'+case['id']
        previous=client.request('GET',cp)
        save(label+'-retired-before-'+case['id'],previous)
        body=dict(title=case['title'],description=case['reason'],expectedResult='Поза поточним scope; успішне надсилання без обраної служби не вимагається.',
                  preconditions='Не виконується: вимогу відкладено рішенням користувача.',status='DEPRECATED',tags='equipment,service-request,deferred-requirement',
                  apiAutomationIds=[],uiAutomationIds=[],steps=[])
        if any(previous.get(k)!=v for k,v in body.items()):client.request('PUT',cp,body)
        saved=client.request('GET',cp)
        for key in body:assert saved[key]==body[key],key
        assert not saved['automation'] and saved['id']==previous['id']
        retired.append(saved)
    saved = client.request('GET', path)
    assert saved['documentation'] == (ROOT / 'docs/REQ-EQU-SREQ.md').read_text(encoding='utf-8')
    for ac in data['acs']:
        assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == ac['key']) == ac['text']
    save(label + '-definitions-verified', dict(endpoint=client.base_url, feature=saved, cases=cases,retiredCases=retired))
    print(label, 'definitions verified', saved['id'], len(cases), flush=True)

def publish(client, label):
    payloads=json.loads((AUDIT/'run-payloads.md').read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
    latest={}
    for payload in payloads:
        business=payload.get('featureBusinessId',FEATURE)
        feature=client.request('GET',BASE+'/features/'+business)
        body={k:v for k,v in payload.items() if k!='featureBusinessId'}
        body['featureId']=feature['id']
        prior=AUDIT/(label+'-'+body['remoteRunId']+'.md')
        if prior.exists():
            result=json.loads(prior.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])['imported']
        else:
            result=client.request('POST',BASE+'/test-runs/import',body)
        assert result['matched']==len(body['results']) and not result.get('unmatched') and not result.get('outOfScope'),result
        run=client.request('GET',BASE+'/test-runs/'+str(result['runId']))
        assert {i['testId']:i['status'] for i in run['items']}=={i['testCaseId']:i['status'] for i in body['results']}
        assert run['environment']=='dev'
        for r in body['results']:
            if r['testCaseId'] not in latest or r['executedAt']>=latest[r['testCaseId']]['executedAt']:latest[r['testCaseId']]=r
        save(label+'-'+body['remoteRunId'],dict(endpoint=client.base_url,imported=result,run=run,readbackVerified=True))
        print(label,'run verified',result['runId'],flush=True)
    cases=[client.request('GET',BASE+'/test-cases/'+tid) for tid in latest]
    assert all(c['executionStatus']==latest[c['testId']]['status'] for c in cases)
    save(label+'-latest-results-verified',dict(endpoint=client.base_url,cases=cases,readbackVerified=True))
    print(label,'latest case statuses verified',len(cases),flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('mode',choices=['discover','definitions','results','finalize']);p.add_argument('--environment',choices=['production','stage'],required=True);a=p.parse_args()
    c=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    key,url=('tcm-ai-prod','http://tcm.local') if a.environment=='production' else ('tcm-ai','http://localhost:18100')
    client=TcmClient(url,c['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
    if a.mode=='finalize':
        definitions(client,a.environment)
        publish(client,a.environment)
    else:
        {'discover':discover,'definitions':definitions,'results':publish}[a.mode](client,a.environment)
