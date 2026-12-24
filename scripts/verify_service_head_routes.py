"""Repeat both category routes using actual service-head role grants, preserving history."""
import argparse
import json
import tomllib
from pathlib import Path
import verify_service_category_navigation as nav
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=nav.ROOT;BASE=nav.BASE
AUDIT=ROOT/'docs/audits/2026-12-18/service-head-category-routes-r1'
RUN='service-head-category-routes-20261218-r1'
RETRY='service-head-direct-category-20261218-r2'
FRAMEWORK='service-head-category-routes-framework-20261218-r2'

def definitions(c,label):
    feature=c.request('GET',BASE+'/features/REQ-EQU-SREQ')
    cases=[c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-'+n) for n in ['016','017']]
    nav.save(label+'-before',dict(endpoint=c.base_url,feature=feature,cases=cases))
    old=cases[0]
    role='Керівник служби A: штатна роль «Керівник локації» scoped лише на A, рівно один role grant, без ручних permission keys; effective equipment.read/update A=true та equipment.update L1/L2=false.'
    action='ERP dev. ADMIN створює A/B/L1/L2, дві позначені A віддалені одиниці без категорії та контроль B/unmarked; stock A=[]. '+role+' У просторі A через UI створити категорію, перевірити обидві remote в Майні служби, повернутись до Категорій майна та натиснути Не вказано: 2 одиниці.'
    expected='Перехід відкриває список обох позначених A віддалених одиниць без категорії; кількість відповідає лічильнику. B/unmarked виключені, дані незмінні. Пряме призначення через Майно служби перевіряє UI-017; його PASS не закриває дефект цього переходу.'
    body={k:old.get(k) for k in ['testType','status','priority','severity','tags','apiAutomationIds','uiAutomationIds']}
    body.update(featureId='REQ-EQU-SREQ',acKey='AC-10',title='Керівник служби: перехід з лічильника Не вказано до віддаленого майна',description=action+' Код: EquipmentServiceRequestUiTest#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Докази: docs/audits/2026-12-18/service-head-category-routes-r1/.',preconditions=role+' Лише позначене віддалене майно; stock A порожній; динамічні локації.',expectedResult=expected,steps=[dict(stepOrder=1,actionText=action,expectedText=expected),dict(stepOrder=2,actionText='Fixture cleanup та повторний GET архівації/видалення власних даних.',expectedText='Cleanup PASS; сторонні дані незмінні.')])
    c.request('PUT',BASE+'/test-cases/'+old['testId'],body)
    saved=c.request('GET',BASE+'/test-cases/'+old['testId'])
    assert saved['description']==body['description'] and saved['expectedResult']==expected
    for k in ['id','automation','uiAutomationIds','executionStatus']:assert saved[k]==old[k],k
    assert c.request('GET',BASE+'/test-cases/'+cases[1]['testId'])==cases[1]
    for key,file in [('REQ-EQU-SREQ','REQ-EQU-SREQ.md'),('IMP-EQU-SREQ-REMOTE-CATEGORY','IMP-EQU-SREQ-REMOTE-CATEGORY.md')]:
        before=c.request('GET',BASE+'/features/'+key)
        doc=(ROOT/'docs'/file).read_text(encoding='utf-8')
        c.request('PUT',BASE+'/features/'+key,dict(documentation=doc))
        after=c.request('GET',BASE+'/features/'+key)
        assert after['documentation']==doc and after['acceptanceCriteria']==before['acceptanceCriteria']
    nav.save(label+'-definitions-verified',dict(endpoint=c.base_url,cases=[saved,cases[1]],feature=c.request('GET',BASE+'/features/REQ-EQU-SREQ')))
    print(label,'service-head UI-016 scope and docs verified',flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('mode',choices=['definitions','collect','results']);p.add_argument('--environment',choices=['production','stage']);a=p.parse_args()
    nav.AUDIT=AUDIT;nav.RUN=RUN;nav.FRAMEWORK=FRAMEWORK
    if a.mode=='collect':
        nav.collect_results()
        nav.collect.RUNS=[(RUN,'REQ-EQU-SREQ'),(RETRY,'REQ-EQU-SREQ')]
        nav.collect.RESULT_NOTES[(RUN,'TC-EQU-SREQ-UI-017')]='TEST FLOW TIMEOUT: form closed after UI category selection before explicit save click; test timed out waiting for equipment-form-submit, GET persistence not reached. Not proof of a category API defect. Diagnostic retest: '+RETRY
        nav.collect.collect()
        roles=[]
        for f in [p for name in [RUN,RETRY] for p in (ROOT/'target'/name/'allure-results').glob('*-result.json')]:
            r=json.loads(f.read_text(encoding='utf-8'))
            for att in nav.collect.walk(r):
                if att['name'] in ['Location head role and grants','Role prerequisites']:
                    data=json.loads((f.parent/att['source']).read_text(encoding='utf-8'))
                    roles.append(dict(run=f.parent.parent.name,test=r['name'],evidence=att['name'],data=data))
                if att['name'].startswith('Direct assets') or att['name']=='Remote category navigation readback':
                    nav.save(f.parent.parent.name+'-'+att['name'].lower().replace(' ','-'),dict(name=att['name'],content=(f.parent/att['source']).read_text(encoding='utf-8')))
        nav.save('role-readback',roles)
        import shutil
        for name in [RETRY,'service-head-category-routes-framework-20261218-r1']:
            src=ROOT/'target'/name/'surefire-reports/testng-results.xml'
            if src.exists():
                dest=AUDIT/name;dest.mkdir(exist_ok=True);shutil.copy2(src,dest/src.name)
    else:
        assert a.environment
        cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        key,url=('tcm-ai-prod','http://tcm.local') if a.environment=='production' else ('tcm-ai','http://localhost:18100')
        c=TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if a.mode=='definitions':definitions(c,a.environment)
        else:
            ids=[815,816] if a.environment=='production' else [487,488]
            before=[c.request('GET',BASE+'/test-runs/'+str(i)) for i in ids]
            nav.sync.AUDIT=AUDIT;nav.sync.publish(c,a.environment)
            after=[c.request('GET',BASE+'/test-runs/'+str(i)) for i in ids]
            assert before==after
            nav.save(a.environment+'-history-preserved',dict(endpoint=url,ids=ids,unchanged=True,runs=after))
