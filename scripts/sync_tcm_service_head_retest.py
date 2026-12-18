"""Narrow role retest: retain historical results and update exactly two case definitions."""
import argparse
import json
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import sync_tcm_service_categories as core

core.AUDIT=core.ROOT/'docs/audits/2026-12-17/CPMA-6637-service-head-r1'
core.CASES=[c for c in core.CASES if c[0] in ['API-007','UI-001']]
RUN='cpma-6637-service-head-r1'

def read(name):
 return json.loads((core.AUDIT/(name+'.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

def report():
 actual=read(RUN+'-actual-results');framework=read('cpma-6637-service-head-framework-r1-actual-results')
 assert actual['counts']=={'PASS':2} and not actual['configurationFailures']
 assert len(actual['cleanup'])==2 and all(r['status']=='PASS' for r in actual['cleanup'])
 assert not framework['configurationFailures'] and all(r['status']=='PASS' for r in framework['rows'])
 assert next(r for r in framework['rows'] if r['method']=='allRunnableErpTestsAreRegisteredInRegressionSuite')['status']=='PASS'
 envs={env:read(env+'-final-verified') for env in ['production','stage']}
 artifacts=actual['artifacts'];role_artifacts=[a for a in artifacts if a['name']=='Location head role and grants']
 assert len(role_artifacts)==2
 roles=[json.loads((core.ROOT/a['path']).read_text(encoding='utf-8')) for a in role_artifacts]
 for evidence in roles:
  assert evidence['role']['name']=='Керівник локації'
  assert len(evidence['grants'])==1 and evidence['grants'][0]['scopeKind']=='LOCATION'
  assert evidence['grants'][0].get('permissionKey') is None
  assert any(p['key']=='equipment.update' and p['granted'] for p in evidence['serviceEffective'])
  assert not any(p['key']=='equipment.update' and p['granted'] for p in evidence['physicalEffective'])
 text='''# CPMA-6637: ретест ролі «Керівник локації (служби)»

**Дефект №2 не підтвердився для запитаної ролі.** На ERP dev штатна роль «Керівник локації», призначена на створену службу, успішно створює категорію через API та UI. Попередня відмова 403 отримана для іншого актора: окремі read/decide permissions без цієї ролі. Попередній висновок помилково переносив цю відмову на керівника служби; цей висновок відкликано, історичний FAIL збережено.

Дата: 17.12.2026 Europe/Kyiv. Frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; фактичні endpoints підтверджені в runner log. Scope — повторна перевірка пункту №2, решта дефектів фічі не ретестувалася.

## Роль і передумови

- Користувача створено через `UserFixture.createBusinessActor(BUSINESS_UNIT_OWNER, [serviceA])`.
- API підтвердив рівно один grant: штатна роль «Керівник локації», scope LOCATION, ID лише власної динамічної служби A.
- Жодних вручну доданих permission keys; definition фактичної ролі й effective permissions збережені.
- На службі A `equipment.update=true`, це право входить до штатної ролі. На фізичній локації майна та службі B `equipment.update=false`.
- Дані готує ADMIN; усі бізнес-дії перевірки виконує керівник служби, UI використовує його сесію і workspace A.

## AC → TC → автотест → результат

| AC / обсяг | TC / метод | Фактичний результат |
|---|---|---|
| AC-01, керівник служби; суміжна CRUD/assignment регресія | TC-EQU-SCAT-API-007 / `ServiceCategoryApiTest.serviceLocationHeadCanMaintainOwnCategories` | **PASS**: create=201, rename=200, assign/clear=200, delete=204; повторні GET категорії та майна, незмінні бізнес-поля/контроль. |
| AC-01, UI керівника служби | TC-EQU-SCAT-UI-001 / `ServiceCategoryUiTest.createSearchAndZeroCount` | **PASS**: реальна кнопка Додати→назва→Зберегти, рядок з кількістю 0, пошук; GET persistence й незалежний довідник B. |

**Результат ретесту: 2 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. Cleanup: **2/2 PASS**; tracked actors деактивовані, власні категорії та отримання прибрані, моделі й локації архівовані; повторні GET виконані fixture cleanup. Історичні прогони не змінені.

Широке початкове формулювання «будь-який співробітник служби» цим ретестом не доведене: перевірена саме запитана штатна роль керівника. Вимогу не переписували під реалізацію. Наявність `equipment.update` у керівника є реальною властивістю ролі, тому попередній штучний сценарій «керівник без цього права» не відповідав перевіреній ролі.

'''
 text+=f"Framework після змін: **{framework['counts'].get('PASS',0)} PASS / 0 FAIL / 0 SKIP**, зокрема `RegressionSuiteCompletenessTest` — PASS.\n\n"
 text+='## Докази та TCM\n\n'
 for artifact in artifacts:
  if artifact['name']=='Location head role and grants' or ('TC-EQU-SCAT-UI-001' in artifact['name'] and artifact['type']=='image/png'):
   local=Path(artifact['path']).relative_to(core.AUDIT.relative_to(core.ROOT))
   text+=f"- [{artifact['name']}]({str(local).replace(chr(92),'/')})\n"
 text+=f"- [Фактичні TestNG/Allure результати]({RUN}-actual-results.md)\n"
 text+='- [API автотест](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java)\n'
 text+='- [UI автотест](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java)\n'
 for env,data in envs.items():
  assert data['readbackVerified'] and all(c['executionStatus']=='PASS' for c in data['cases'])
  text+=f"- **{env}**: [REQ/AC]({data['endpoint']}/features/{data['feature']['id']}), [прогін]({data['endpoint']}/test-runs/{data['run']['id']}) — 2 PASS, повторний GET підтверджено.\n"
  for case in data['cases']:text+=f"  - [{case['testId']}]({data['endpoint']}/test-cases/{case['id']}) — автоматизація, рольова передумова і PASS підтверджені.\n"
 text+='\nРоботу агента за запитом ретесту завершено. Стан продукту в цьому scope — PASS; решта попередніх дефектів залишається поза цим ретестом.\n'
 (core.AUDIT/'report.md').write_text(text,encoding='utf-8')
 original=core.ROOT/'docs/audits/2026-12-17/CPMA-6637-service-categories-r1/report.md'
 old=original.read_text(encoding='utf-8');marker='<!-- SERVICE HEAD RETEST CORRECTION -->'
 if marker not in old:
  first,rest=old.split('\n',1)
  correction='''
<!-- SERVICE HEAD RETEST CORRECTION -->
> **Уточнення після рольового ретесту:** пункт №2 не підтвердився для штатної ролі «Керівник локації (служби)»: API та UI — 2 PASS. Попередній 403 був для іншого актора без цієї ролі. Висновок щодо керівника служби відкликано; історичні результати нижче збережені. [Ретест, рольові докази й TCM](../CPMA-6637-service-head-r1/report.md). Інші чотири групи дефектів цим ретестом не перевірялися.

'''
  original.write_text(first+'\n'+correction+rest,encoding='utf-8')
 print('Role retest report and original finding correction saved',flush=True)

def execute(label,mode):
 c=core.client(label)
 ids=['TC-EQU-SCAT-API-007','TC-EQU-SCAT-UI-001']
 if mode=='prepare':
  before={tid:c.request('GET',core.BASE+'/test-cases/'+tid+'/results') for tid in ids}
  core.save(label+'-execution-history-before',before)
  core.prepare(c,label)
  after={tid:c.request('GET',core.BASE+'/test-cases/'+tid+'/results') for tid in ids}
  assert before==after,'Definition update must preserve execution history'
  core.save(label+'-execution-history-preserved',after)
 elif mode=='results':core.results(c,label,RUN)
 else:
  feature=c.request('GET',core.BASE+'/features/'+core.REQ)
  assert feature['documentation']==(core.ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
  imported=json.loads((core.AUDIT/(label+'-'+RUN+'-verified.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
  run=c.request('GET',core.BASE+'/test-runs/'+str(imported['run']['id']))
  assert {r['testId']:r['status'] for r in run['items']}=={tid:'PASS' for tid in ids}
  cases=[c.request('GET',core.BASE+'/test-cases/'+tid) for tid in ids]
  assert all(row['executionStatus']=='PASS' and row['automation'] and row['featureId']==core.REQ for row in cases)
  core.save(label+'-final-verified',dict(endpoint=c.base_url,feature=feature,cases=cases,run=run,readbackVerified=True))
  print(label,'head role retest saved/read back',run['id'],flush=True)

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('mode',choices=['prepare','results','verify','report']);args=p.parse_args()
 if args.mode=='report':report()
 else:
  with ThreadPoolExecutor(max_workers=2) as pool:list(pool.map(lambda label:execute(label,args.mode),['production','stage']))
