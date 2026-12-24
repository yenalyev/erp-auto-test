"""Named category count retest; keep the uncategorized UI-016 issue independent."""
import argparse
import json
import tomllib
import hashlib
from pathlib import Path
import verify_service_category_navigation as nav
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=nav.ROOT;BASE=nav.BASE
AUDIT=ROOT/'docs/audits/2026-12-18/service-head-named-category-count-r1'
RUN='service-head-named-category-count-20261218-r1'
FRAMEWORK='service-head-named-category-count-framework-20261218-r1'
TC='TC-EQU-SCAT-UI-010';FEATURE='REQ-EQU-SCAT'

def definitions(c,label):
    feature=c.request('GET',BASE+'/features/'+FEATURE)
    old=c.request('GET',BASE+'/test-cases/'+TC)
    blocker=c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')
    nav.save(label+'-before',dict(endpoint=c.base_url,feature=feature,case=old,blocker=blocker))
    action='ADMIN створює динамічні A/B/L1/L2, категорії C/D; C містить дві позначені A remote на різних L1/L2. Контроль: D, без категорії A, B, без служби. Stock A=[]. Керівник служби — штатна Керівник локації лише на A, без ручних grants; effective read/update A=true, update L1/L2=false. UI Категорії майна → лічильник 2 у C → реальний click.'
    expected='Відкривається Майно служби з serviceCategory=C. Рівно дві remote C, кількість узгоджена з довідником; D/uncategorized/B/free виключені. GET всіх одиниць до/після незмінний. Це окремо від переходу Не вказано (UI-016).'
    body={k:old.get(k) for k in ['testType','status','priority','severity','tags','apiAutomationIds','uiAutomationIds']}
    body.update(featureId=FEATURE,acKey=old['acId'],title='Керівник служби: лічильник конкретної категорії відкриває точний список віддаленого майна',description=action+' Метод ServiceCategoryUiTest#countLinkOpensServiceAssetsFilteredByCategory. Докази: docs/audits/2026-12-18/service-head-named-category-count-r1/.',preconditions='ERP dev; штатний керівник служби A; лише позначене віддалене майно; динамічні локації й cleanup з GET.',expectedResult=expected,
                steps=[dict(stepOrder=1,actionText=action,expectedText=expected),dict(stepOrder=2,actionText='Cleanup власних артефактів; повторні GET видалення/архівації.',expectedText='Cleanup PASS, сторонні дані незмінні.')])
    c.request('PUT',BASE+'/test-cases/'+TC,body)
    saved=c.request('GET',BASE+'/test-cases/'+TC)
    for k in ['description','title','expectedResult']:assert saved[k]==body[k],k
    for k in ['id','automation','uiAutomationIds','executionStatus']:assert saved[k]==old[k],k
    assert c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')==blocker
    assert c.request('GET',BASE+'/features/'+FEATURE)==feature
    nav.save(label+'-definitions-verified',dict(endpoint=c.base_url,feature=feature,case=saved,blockerUnchanged=True))
    print(label,'existing named-category case updated; UI-016 unchanged',flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('mode',choices=['definitions','collect','results']);p.add_argument('--environment',choices=['production','stage']);a=p.parse_args()
    nav.AUDIT=AUDIT;nav.RUN=RUN;nav.FRAMEWORK=FRAMEWORK
    if a.mode=='collect':
        nav.collect_results()
        nav.collect.RUNS=[(RUN,FEATURE)];nav.collect.collect()
        f=AUDIT/'run-payloads.md';payloads=json.loads(f.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
        for payload in payloads:payload['suite']='service-categories';payload['runName']='Service-head named category count / '+RUN
        nav.save('run-payloads',payloads)
        roles=[]
        for f in (ROOT/'target'/RUN/'allure-results').glob('*-result.json'):
            r=json.loads(f.read_text(encoding='utf-8'))
            for att in nav.collect.walk(r):
                content=(f.parent/att['source']).read_text(encoding='utf-8') if att['type']!='image/png' else None
                if att['name']=='Category count drilldown':nav.save('named-category-drilldown',json.loads(content))
                if att['name'] in ['Location head role and grants','Role prerequisites']:roles.append(dict(test=r['name'],evidence=att['name'],data=json.loads(content)))
        nav.save('role-readback',roles)
        path=ROOT/'src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java'
        nav.save('tested-source-hash',dict(path=str(path.relative_to(ROOT)),sha256=hashlib.sha256(path.read_bytes()).hexdigest()))
    else:
        assert a.environment
        cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        key,url=('tcm-ai-prod','http://tcm.local') if a.environment=='production' else ('tcm-ai','http://localhost:18100')
        c=TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if a.mode=='definitions':definitions(c,a.environment)
        else:
            before=c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')
            nav.sync.AUDIT=AUDIT;nav.sync.publish(c,a.environment)
            assert c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')==before
            nav.save(a.environment+'-UI-016-preserved',dict(blocker=before,unchanged=True))
            verified=[]
            for key,file in [(FEATURE,'REQ-EQU-SCAT.md'),('IMP-EQU-SREQ-REMOTE-CATEGORY','IMP-EQU-SREQ-REMOTE-CATEGORY.md')]:
                old=c.request('GET',BASE+'/features/'+key)
                doc=(ROOT/'docs'/file).read_text(encoding='utf-8')
                c.request('PUT',BASE+'/features/'+key,dict(documentation=doc))
                saved=c.request('GET',BASE+'/features/'+key)
                assert saved['documentation']==doc and saved['acceptanceCriteria']==old['acceptanceCriteria']
                verified.append(saved)
            nav.save(a.environment+'-final-docs-verified',dict(endpoint=url,features=verified))
