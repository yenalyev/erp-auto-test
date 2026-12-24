"""Apply the user's 18.12.2026 decision: category directory GET is allowed, mutation is scoped."""
import argparse
import json
import re
from concurrent.futures import ThreadPoolExecutor
import sync_tcm_service_categories as core

core.AUDIT=core.ROOT/'docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1'
core.CASES=[case for case in core.CASES if case[0] in ['API-005','API-006']]
RUN='cpma-6637-api-read-contract-20261218-r1'

def read(name):
 return json.loads((core.AUDIT/(name+'.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

def prepare(c,label):
 doc=(core.ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
 ac_text=dict(re.findall(r'^\| (AC-\d+) \| (.+) \|$',doc,re.M))['AC-13']
 assert '200' in ac_text and 'дозволене' in ac_text
 feature=c.request('GET',core.BASE+'/features/'+core.REQ)
 cases={cse[0]:c.request('GET',core.BASE+'/test-cases/TC-EQU-SCAT-'+cse[0]) for cse in core.CASES}
 histories={suffix:c.request('GET',core.BASE+'/test-cases/TC-EQU-SCAT-'+suffix+'/results') for suffix in cases}
 core.save(label+'-before',dict(endpoint=c.base_url,feature=feature,cases=cases,histories=histories))
 c.request('PUT',core.BASE+'/features/'+core.REQ,dict(documentation=doc))
 criterion=next(ac for ac in feature['acceptanceCriteria'] if ac['acId']=='AC-13')
 if criterion['text']!=ac_text:c.request('PUT',core.BASE+'/acceptance-criteria/'+str(criterion['id']),dict(text=ac_text))
 for suffix,ac,method,title in core.CASES:
  tid='TC-EQU-SCAT-'+suffix;source='src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java'
  assert '@TestCaseId("'+tid+'")' in (core.ROOT/source).read_text(encoding='utf-8')
  expected='GET чужого довідника повертає 200 та точні категорії A; категорії й обладнання незмінні.'
  if suffix=='API-006':expected+=' Чужі create/rename/delete/assign та підміна ID відхиляються 403/404.'
  body=dict(title=title,description='Погодження користувача 18.12.2026: читання чужого довідника керівником служби або іншої локації через API з 200 не є багом. Попередні FAIL належать старому очікуванню 403/404 і не є актуальними дефектами. Історія збережена. Код: '+source+'#'+method,
   preconditions='ERP dev; штатний Керівник локації лише на власній фізичній локації або службі B, без grant на A та без ручних permission keys. ADMIN готує власні динамічні дані.',expectedResult=expected,
   steps=[dict(stepOrder=1,actionText='Прочитати категорії A від керівника іншої локації/служби й порівняти точний readback.',expectedText='200 та категорії A; це погоджена поведінка.'),
          dict(stepOrder=2,actionText='Перевірити незмінність A; для API-006 спробувати чужі create/rename/delete/assign та підміну ID.',expectedText=expected)])
  c.request('PUT',core.BASE+'/test-cases/'+tid,body)
  saved=c.request('GET',core.BASE+'/test-cases/'+tid)
  assert all(saved[key]==value for key,value in body.items())
  assert saved['featureId']==core.REQ and saved['acId']=='AC-13' and saved['automation']
  core.save(label+'-'+suffix+'-verified',saved)
 saved_feature=c.request('GET',core.BASE+'/features/'+core.REQ)
 assert saved_feature['documentation']==doc
 for old in feature['acceptanceCriteria']:
  new=next(a for a in saved_feature['acceptanceCriteria'] if a['acId']==old['acId'])
  assert new['id']==old['id'] and new['text']==(ac_text if old['acId']=='AC-13' else old['text'])
 after={suffix:c.request('GET',core.BASE+'/test-cases/TC-EQU-SCAT-'+suffix+'/results') for suffix in cases}
 assert histories==after
 core.save(label+'-contract-verified',dict(endpoint=c.base_url,feature=saved_feature,historyUnchanged=True,readbackVerified=True))
 print(label,'approved read contract and two cases saved/read back',flush=True)

def verify(c,label):
 imported=read(label+'-'+RUN+'-verified')['run'];run=c.request('GET',core.BASE+'/test-runs/'+str(imported['id']))
 assert {r['testId']:r['status'] for r in run['items']}=={'TC-EQU-SCAT-API-005':'PASS','TC-EQU-SCAT-API-006':'PASS'}
 cases=[c.request('GET',core.BASE+'/test-cases/TC-EQU-SCAT-'+suffix) for suffix,_,_,_ in core.CASES]
 feature=c.request('GET',core.BASE+'/features/'+core.REQ)
 expected=dict(re.findall(r'^\| (AC-\d+) \| (.+) \|$',(core.ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8'),re.M))['AC-13']
 assert '200' in expected and 'дозволене' in expected
 assert next(a for a in feature['acceptanceCriteria'] if a['acId']=='AC-13')['text']==expected
 assert feature['documentation']==(core.ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
 assert all('200' in case['expectedResult'] and case['acId']=='AC-13' for case in cases)
 core.save(label+'-final-verified',dict(endpoint=c.base_url,feature=feature,cases=cases,run=run,readbackVerified=True))
 print(label,'read contract run verified',run['id'],flush=True)

def report():
 actual=read(RUN+'-actual-results');framework=read('cpma-6637-api-read-contract-framework-20261218-r1-actual-results')
 assert actual['counts']=={'PASS':2} and not actual['configurationFailures']
 assert len(actual['cleanup'])==2 and all(row['status']=='PASS' for row in actual['cleanup'])
 assert not framework['configurationFailures'] and all(row['status']=='PASS' for row in framework['rows'])
 assert next(row for row in framework['rows'] if row['method']=='allRunnableErpTestsAreRegisteredInRegressionSuite')['status']=='PASS'
 envs={label:read(label+'-final-verified') for label in ['production','stage']}
 text='''# CPMA-6637: погоджене API-читання чужого довідника

**За явним рішенням користувача 18.12.2026 API-читання категорій служби A керівником служби B або іншої локації з кодом 200 не є багом.** Попередній висновок про витік відкликано. Очікування змінені за цим погодженням.

## Що оновлено

- У REQ-EQU-SCAT та AC-13 прямо дозволено це читання з 200. У власному UI чужі категорії не показуються; створення/перейменування/видалення/призначення чужих категорій залишається забороненим.
- TC-EQU-SCAT-API-005 перевіряє 200, точний список категорій A та незмінність даних від керівника іншої локації.
- TC-EQU-SCAT-API-006 перевіряє дозволене читання керівником B та окремо відмови 403/404 на чужі create/rename/delete/assign і підміну ID.
- Попередні FAIL з очікуванням 403/404 збережені як факти старого контракту; вони не позначають актуальні проблеми. Дозвіл читання не поширювався цим уточненням на анонімний доступ чи невизначені ролі.
- [Поточний список підтверджених проблем — 3 групи](../../2026-12-17/CPMA-6637-remaining-head-r1/confirmed-problems.md): категорія/фільтр у вітрині, Excel, перехід за кількістю. Вони не ретестувалися в межах цієї документальної зміни; їхні докази походять із попереднього рольового прогону.

## Перевірка узгоджених очікувань

Новий вузький прогін ERP **dev**: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures=0; cleanup **2/2 PASS**. Використано динамічні локації/служби/майно та штатну роль Керівник локації; ADMIN лише готує та читає контрольні дані. Фактичні endpoints — `https://dev.cukerochka.sbs` і `https://dev.cukerochka.sbs/server`.

| AC | TC | Автотест | Результат |
|---|---|---|---|
| AC-13, дозволене читання | TC-EQU-SCAT-API-005 | locationHeadCanReadServiceCategoryDirectory | PASS |
| AC-13, читання та заборона мутацій | TC-EQU-SCAT-API-006 | foreignServiceHeadCanReadButCannotMutateCategory | PASS |

Цей прогін не підтверджує UI-частину AC-13 повторно; її очікування не змінене, попередні UI-012/014 PASS збережені окремо. Повна ERP-регресія не запускалася.

'''
 text+=f"Framework після зміни тестів: **{framework['counts'].get('PASS',0)} PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest.\n\n"
 text+='## Документи, код та TCM\n\n'
 text+='- [Погоджена вимога та AC-13](../../../REQ-EQU-SCAT.md)\n'
 text+='- [Автотести](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java)\n'
 text+=f"- [Фактичні результати й докази]({RUN}-actual-results.md)\n"
 for label,data in envs.items():
  assert data['readbackVerified']
  text+=f"- **{label}**: [REQ/AC]({data['endpoint']}/features/{data['feature']['id']}), [новий прогін]({data['endpoint']}/test-runs/{data['run']['id']}) — 2 PASS, повторно прочитано.\n"
  for case in data['cases']:text+=f"  - [{case['testId']}]({data['endpoint']}/test-cases/{case['id']}) — погоджене очікування читання 200, стабільні ID/AC та автоматизація.\n"
  text+=f"  - [Readback]({label}-final-verified.md); історія результатів не змінювалась при оновленні вимог.\n"
 (core.AUDIT/'report.md').write_text(text,encoding='utf-8')
 print('Approved contract report saved; directory reading removed from confirmed problems',flush=True)

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('mode',choices=['prepare','documentation','results','verify','report']);args=p.parse_args()
 def execute(label):
  c=core.client(label)
  if args.mode=='prepare':prepare(c,label)
  elif args.mode=='documentation':
   document=(core.ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
   old=c.request('GET',core.BASE+'/features/'+core.REQ);core.save(label+'-documentation-before-refresh',old)
   if old['documentation']!=document:c.request('PUT',core.BASE+'/features/'+core.REQ,dict(documentation=document))
   saved=c.request('GET',core.BASE+'/features/'+core.REQ);assert saved['documentation']==document
   core.save(label+'-documentation-verified',saved)
  elif args.mode=='results':core.results(c,label,RUN)
  else:verify(c,label)
 if args.mode=='report':report()
 else:
  with ThreadPoolExecutor(max_workers=2) as pool:list(pool.map(execute,['production','stage']))
