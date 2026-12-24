"""Direct service-assets categorization by the actual service head, separate from UI-016."""
import argparse
import json
import tomllib
from pathlib import Path
import verify_service_category_navigation as nav
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=nav.ROOT
AUDIT=ROOT/'docs/audits/2026-12-18/direct-service-assets-category-r1'
RUN='direct-service-assets-category-20261218-r1'
FRAMEWORK='direct-service-assets-category-framework-20261218-r1'
BASE=nav.BASE
TC='TC-EQU-SREQ-UI-017'
ROLE=('Бізнес-роль: керівник служби A. Технічне представлення — штатна роль «Керівник локації» '
      'з областю лише служба A, без ручних permission grants. Перевірити effective equipment.read/update '
      'на A та відсутність equipment.update на фізичних L1/L2. Попередні scoped permission actors '
      'не є доказом перевірки цієї штатної ролі.')
ACTION=('ADMIN створює динамічні A/B/L1/L2; дві позначені A віддалені одиниці, контроль B/unmarked; stock A=[]. '
        'Керівник служби через UI створює категорію у довіднику, напряму відкриває Майно служби, '
        'обирає remote → меню картки → Редагувати → Категорія служби → обирає категорію A → Зберегти. '
        'Повторний GET і відкриття форми; без переходу з Не вказано та без API assign.')
EXPECTED=('Категорія збережена; повторний GET/reopen підтверджують її. Інші поля remote, друга remote, '
          'майно B та без служби незмінні. Якщо потрібна UI-дія відсутня/disabled — FAIL, не API-обхід.')

def setup():
    nav.AUDIT=AUDIT;nav.RUN=RUN;nav.FRAMEWORK=FRAMEWORK

def definitions(c,label):
    feature=c.request('GET',BASE+'/features/REQ-EQU-SREQ')
    blocker=c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')
    existing=c.get_optional(BASE+'/test-cases/'+TC)
    search=c.request('GET',BASE+'/test-cases?q=service-assets&limit=1000')
    nav.save(label+'-before',dict(endpoint=c.base_url,feature=feature,blocker=blocker,existing=existing,search=search))
    for key,file in [('REQ-EQU-SREQ','REQ-EQU-SREQ.md'),('IMP-EQU-SREQ-REMOTE-CATEGORY','IMP-EQU-SREQ-REMOTE-CATEGORY.md')]:
        old=c.request('GET',BASE+'/features/'+key)
        doc=(ROOT/'docs'/file).read_text(encoding='utf-8')
        c.request('PUT',BASE+'/features/'+key,dict(documentation=doc))
        assert c.request('GET',BASE+'/features/'+key)['documentation']==doc
    ac=next(a for a in feature['acceptanceCriteria'] if a['acId']=='AC-10')
    text=ac['text'].split('\n\nРоль прямої перевірки:',1)[0]+'\n\nРоль прямої перевірки: '+ROLE
    c.request('PUT',BASE+'/acceptance-criteria/'+str(ac['id']),dict(featureId='REQ-EQU-SREQ',acKey='AC-10',text=text))
    body=dict(title='Керівник служби: категорія віддаленого майна безпосередньо через Майно служби',
        featureId='REQ-EQU-SREQ',acKey='AC-10',acceptanceCriterionId=ac['id'],description=ACTION+' '+ROLE+' Код: EquipmentServiceRequestUiTest#serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets.',
        expectedResult=EXPECTED,preconditions='ERP dev; '+ROLE,testType='UI',status='ACTIVE',priority='HIGH',severity='MAJOR',tags='equipment,service-request,direct-assets,service-head',apiAutomationIds=[],uiAutomationIds=[TC],
        steps=[dict(stepOrder=1,actionText=ACTION,expectedText=EXPECTED),dict(stepOrder=2,actionText='Fixture cleanup власних даних; повторні GET.',expectedText='Cleanup PASS; сторонні дані незмінні.')])
    c.request('PUT' if existing else 'POST',BASE+'/test-cases/'+TC if existing else BASE+'/test-cases',body if existing else dict(testId=TC,**body))
    saved=c.request('GET',BASE+'/test-cases/'+TC)
    assert saved['automation'] and saved['description']==body['description'] and saved['acId']=='AC-10'
    assert c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')==blocker
    verified=c.request('GET',BASE+'/features/REQ-EQU-SREQ')
    assert next(a['text'] for a in verified['acceptanceCriteria'] if a['acId']=='AC-10')==text
    nav.save(label+'-definitions-verified',dict(endpoint=c.base_url,feature=verified,case=saved,blocker=blocker))
    print(label,'direct-assets case and service-head role verified',flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('mode',choices=['definitions','collect','results','docs']);p.add_argument('--environment',choices=['production','stage']);args=p.parse_args();setup()
    if args.mode=='collect':
        nav.collect_results()
        for f in (ROOT/'target'/RUN/'allure-results').glob('*-result.json'):
            r=json.loads(f.read_text(encoding='utf-8'))
            for a in nav.collect.walk(r):
                if a['name'].startswith('Direct assets'):
                    nav.save(a['name'].lower().replace(' ','-'),dict(name=a['name'],content=(f.parent/a['source']).read_text(encoding='utf-8')))
    else:
        cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        key,url=('tcm-ai-prod','http://tcm.local') if args.environment=='production' else ('tcm-ai','http://localhost:18100')
        c=TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if args.mode=='definitions':definitions(c,args.environment)
        elif args.mode=='docs':
            verified=[]
            for key,file in [('REQ-EQU-SREQ','REQ-EQU-SREQ.md'),('IMP-EQU-SREQ-REMOTE-CATEGORY','IMP-EQU-SREQ-REMOTE-CATEGORY.md')]:
                old=c.request('GET',BASE+'/features/'+key)
                doc=(ROOT/'docs'/file).read_text(encoding='utf-8')
                c.request('PUT',BASE+'/features/'+key,dict(documentation=doc))
                saved=c.request('GET',BASE+'/features/'+key)
                assert saved['documentation']==doc and saved['acceptanceCriteria']==old['acceptanceCriteria']
                verified.append(saved)
            nav.save(args.environment+'-final-docs-verified',dict(endpoint=url,features=verified))
            print(args.environment,'final docs verified',flush=True)
        else:
            before=c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')
            nav.sync.AUDIT=AUDIT;nav.sync.publish(c,args.environment)
            assert c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-016')==before
            nav.save(args.environment+'-UI-016-preserved',dict(blocker=before,unchanged=True))
