"""Synchronize agreed selector visibility AC/cases and actual dev executions at explicit TCM endpoints."""
import argparse
from concurrent.futures import ThreadPoolExecutor
from functools import lru_cache
import json
from pathlib import Path
import re
import socket
import xml.etree.ElementTree as ET
from sync_tcm_product_weight import client
from sync_tcm_location_region_archive import publish

socket.getaddrinfo=lru_cache(maxsize=32)(socket.getaddrinfo)
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/transport-request-visibility-r1'
DOC=ROOT/'docs/REQ-LOG-TR.md'
PREFIX='/api/ai/projects/1'
FEATURE='REQ-LOG-TR'

def save(name,value):
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/(name+'.md')).write_text('# '+name+'\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def specs():
    return re.findall(r'^- \*\*(TC-TR-VIS-(API|UI)-\d+) \[([^\]]+)\]:\*\* `(\w+)#(\w+)` — (.+)$',DOC.read_text(encoding='utf-8'),re.M)

def contract(env,cases=False):
    c=client(env);path=PREFIX+'/features/'+FEATURE
    before=c.request('GET',path)
    oldcases=c.request('GET',PREFIX+'/test-cases?featureId='+FEATURE+'&limit=200')
    if not (AUDIT/(env+'-before.md')).exists():save(env+'-before',dict(endpoint=c.base_url,feature=before,cases=oldcases))
    doc=DOC.read_text(encoding='utf-8')
    acs=dict(re.findall(r'^\| (AC-\d+) \| (.+?) \|$',doc,re.M))
    for key in ('AC-04','AC-19','AC-20','AC-24'):
        old=next((a for a in before['acceptanceCriteria'] if a['acId']==key),None)
        body=dict(featureId=FEATURE,acKey=key,text=acs[key])
        c.request('PUT' if old else 'POST',PREFIX+'/acceptance-criteria/'+str(old['id']) if old else PREFIX+'/acceptance-criteria',body)
    c.request('PUT',path,dict(documentation=doc))
    verified=[]
    if cases:
        for tid,kind,links,cls,method,detail in specs():
            relative='src/test/java/com/erp/tests/'+('ui/' if kind=='UI' else 'functional/logistics/')+cls+'.java'
            source=(ROOT/relative).read_text(encoding='utf-8')
            assert '@TestCaseId("'+tid+'")' in source and 'void '+method+'(' in source
            for suite in ('regression','transport-request-visibility','transport-requests'):
                assert cls in (ROOT/'src/test/resources/suites'/f'{suite}.xml').read_text(encoding='utf-8')
            # A case states only the behavior its method checks, not the whole linked AC.
            expected=detail
            payload=dict(featureId=FEATURE,acKey=links.split(',')[0].strip(),testId=tid,title=detail[:200],
                description=detail+'\nAC: '+links+'\nCode: '+relative+'#'+method+'\nSuite: transport-request-visibility',
                preconditions='ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.',
                testData='Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.',
                expectedResult=expected,status='ACTIVE',priority='HIGH',severity='MAJOR',automation=True,
                testType='UI' if kind=='UI' else 'FUNCTIONAL',tags='transport,logistics,visibility,regions,automated',
                apiAutomationIds=[tid] if kind=='API' else [],uiAutomationIds=[tid] if kind=='UI' else [],
                steps=[dict(stepOrder=1,actionText='Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.',expectedText='Передумови доступу відповідають власним ID та регіонам.'),
                       dict(stepOrder=2,actionText=detail,expectedText=expected),
                       dict(stepOrder=3,actionText='Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.',expectedText='Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion.')])
            p=PREFIX+'/test-cases/'+tid;old=c.get_optional(p)
            keys=('title','description','preconditions','testData','expectedResult','status','priority','severity','testType','tags','apiAutomationIds','uiAutomationIds')
            if old is None or old.get('acId')!=payload['acKey'] or any(old.get(k)!=payload[k] for k in keys):
                c.request('PUT' if old else 'POST',p if old else PREFIX+'/test-cases',payload)
            actual=c.request('GET',p)
            assert actual['automation'] and actual['acId']==payload['acKey'] and actual['featureId']==FEATURE
            assert all(actual[k]==payload[k] for k in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds'))
            verified.append(actual)
    after=c.request('GET',path)
    assert after['documentation']==doc
    assert all(next(a for a in after['acceptanceCriteria'] if a['acId']==key)['text']==acs[key] for key in ('AC-04','AC-19','AC-20','AC-24'))
    for a in before['acceptanceCriteria']:
        if a['acId'] not in ('AC-04','AC-19','AC-20','AC-24'):
            saved=next(x for x in after['acceptanceCriteria'] if x['acId']==a['acId'])
            assert saved['id']==a['id'] and saved['text']==a['text'],a['acId']
    save(env+('-cases' if cases else '-contract')+'-readback',dict(endpoint=c.base_url,feature=after,cases=verified,verified=True))
    print(env,'AC verified; cases',len(verified),flush=True)

def results(env,run):
    tree=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    mapping={method:tid for tid,kind,links,cls,method,detail in specs()}
    mapping.update(concurrentCreatesHaveUniqueNumbersAndNoStockEffects='TC-TR-API-009',missingFieldsAreHighlightedWithoutSubmitting='TC-TR-UI-001')
    configs=[dict(method=n.get('name'),status=n.get('status'),message=n.findtext('exception/message')) for n in tree.findall('.//test-method') if n.get('is-config')=='true' and n.get('status')!='PASS']
    rows=[]
    for n in tree.findall('.//test-method'):
        if n.get('is-config')=='true' or n.get('name') not in mapping:continue
        message=n.findtext('exception/message') or ''
        if run.name=='transport-request-visibility-dev-r2' and mapping[n.get('name')] in ('TC-TR-VIS-UI-003','TC-TR-VIS-UI-004'):
            message='TEST ERROR: location popover focus restoration cancelled cargo lookup; helper corrected and these cases rerun separately. '+message
        rows.append(dict(testCaseId=mapping[n.get('name')],status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')],durationMs=int(n.get('duration-ms','0')),
            executedAt=n.get('started-at')[:19],errorMessage=message+('\nConfiguration failures: '+json.dumps(configs,ensure_ascii=False) if n.get('status')=='SKIP' else '') or None))
    assert rows and len(rows)==len({r['testCaseId'] for r in rows})
    payload=dict(remoteRunId=run.name,environment='dev',suite='transport-request-visibility',runName='Видимість логістичних селекторів — '+run.name,results=rows)
    save(run.name+'-actual-results',dict(payload=payload,configurationFailures=configs))
    verified=publish(client(env),payload,FEATURE)
    save(env+'-'+run.name+'-run-readback',dict(**verified,verified=True))
    print(env,'run',verified['run']['id'],'verified',flush=True)

def finalize(env):
    latest={}
    for path in sorted(AUDIT.glob('*-actual-results.md')):
        text=path.read_text(encoding='utf-8');saved=json.loads(text[text.index('{'):text.rindex('}')+1])
        latest.update({r['testCaseId']:r['status'] for r in saved['payload']['results']})
    assert set(latest)=={s[0] for s in specs()}|{'TC-TR-API-009','TC-TR-UI-001'}
    c=client(env);cases=[]
    for tid,kind,links,cls,method,detail in specs():
        case=c.request('GET',PREFIX+'/test-cases/'+tid)
        assert case['executionStatus']==latest[tid] and case['automation']
        assert case['featureId']==FEATURE and case['expectedResult']==detail
        assert '#'+method in case['description'];cases.append(case)
    for tid in ('TC-TR-API-009','TC-TR-UI-001'):
        case=c.request('GET',PREFIX+'/test-cases/'+tid)
        assert case['executionStatus']==latest[tid] and case['automation'];cases.append(case)
    feature=c.request('GET',PREFIX+'/features/'+FEATURE)
    doc=DOC.read_text(encoding='utf-8')
    c.request('PUT',PREFIX+'/features/'+FEATURE,dict(documentation=doc))
    after=c.request('GET',PREFIX+'/features/'+FEATURE)
    assert after['documentation']==doc and after['acceptanceCriteria']==feature['acceptanceCriteria']
    save(env+'-final-readback',dict(endpoint=c.base_url,feature=after,cases=cases,latestExecutionStatuses=latest,verified=True))
    print(env,'final statuses',dict((status,list(latest.values()).count(status)) for status in set(latest.values())),flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--audit-dir',type=Path);p.add_argument('--contract',action='store_true');p.add_argument('--cases',action='store_true');p.add_argument('--run-dir',type=Path);p.add_argument('--finalize',action='store_true');a=p.parse_args()
    if a.audit_dir:AUDIT=a.audit_dir
    def work(env):
        try:
            if a.contract or a.cases:contract(env,a.cases)
            if a.run_dir:results(env,a.run_dir)
            if a.finalize:finalize(env)
        except Exception as e:
            save(env+'-blocked',dict(error=str(e)));raise
    list(ThreadPoolExecutor(2).map(work,['production','stage']))
