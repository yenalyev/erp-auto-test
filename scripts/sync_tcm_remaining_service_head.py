"""Retest remaining CPMA-6637 defects with standard location-head role; preserve all history."""
import argparse
import json
from concurrent.futures import ThreadPoolExecutor
import sync_tcm_service_categories as core

core.AUDIT=core.ROOT/'docs/audits/2026-12-17/CPMA-6637-remaining-head-r1'
SELECTED={'API-005','API-006','UI-003','UI-009','UI-010','UI-011','UI-012','UI-014'}
core.CASES=[case for case in core.CASES if case[0] in SELECTED]
RUN='cpma-6637-remaining-head-r1'

def read(name):
 return json.loads((core.AUDIT/(name+'.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

def report():
 from pathlib import Path
 import zipfile
 import xml.etree.ElementTree as ET
 actual=read(RUN+'-actual-results');framework=read('cpma-6637-remaining-head-framework-r1-actual-results')
 assert actual['counts']=={'PASS':2,'FAIL':6} and not actual['configurationFailures']
 assert len(actual['cleanup'])==8 and all(row['status']=='PASS' for row in actual['cleanup'])
 assert framework['counts']=={'PASS':193} and not framework['configurationFailures']
 assert next(row for row in framework['rows'] if row['method']=='allRunnableErpTestsAreRegisteredInRegressionSuite')['status']=='PASS'
 artifacts=actual['artifacts'];roles=[a for a in artifacts if a['name']=='Location head role and grants'];assert len(roles)==8
 for item in roles:
  proof=json.loads((core.ROOT/item['path']).read_text(encoding='utf-8'))
  assert proof['role']['name']=='Керівник локації' and proof['role']['system']
  assert len(proof['grants'])==1 and proof['grants'][0]['scopeKind']=='LOCATION'
  assert proof['grants'][0].get('permissionKey') is None
 def artifact(name):return next(a for a in artifacts if a['name']==name)
 def proof(name):return json.loads((core.ROOT/artifact(name)['path']).read_text(encoding='utf-8'))
 responses=proof('Foreign service category access responses')
 assert responses[0]['status']==200 and all(r['status'] in [403,404] for r in responses[1:])
 columns=proof('Service category columns and filters')
 assert 'Категорія служби' not in columns['headers']
 assert not any('Усі категорії служби' in text for text in columns['comboboxes'])
 drilldown=proof('Category count drilldown')
 assert '/equipment/service/assets' not in drilldown['url'] and not drilldown['remoteVisible']
 assert drilldown['category']['equipmentCount']==1
 ns={'s':'http://schemas.openxmlformats.org/spreadsheetml/2006/main'}
 with zipfile.ZipFile(core.ROOT/artifact('CPMA-6637 downloaded Excel')['path']) as book:
  shared=ET.fromstring(book.read('xl/sharedStrings.xml'))
  strings=[''.join(t.text or '' for t in row.findall('.//s:t',ns)) for row in shared.findall('s:si',ns)]
  row=ET.fromstring(book.read('xl/worksheets/sheet1.xml')).find('s:sheetData/s:row',ns)
  headers=[]
  for cell in row.findall('s:c',ns):
   value=cell.find('s:v',ns)
   headers.append(strings[int(value.text)] if cell.get('t')=='s' else ''.join(cell.itertext()))
 assert 'Категорія служби' not in headers
 core.save('confirmed-ui-and-export-evidence',dict(columns=columns,drilldown=drilldown,exportHeaders=headers,foreignServiceResponses=responses))
 environments={label:read(label+'-final-verified') for label in ['production','stage']}
 latest={row['testId']:row for row in actual['rows']}
 text='''# CPMA-6637: підтверджені проблеми під роллю керівника служби

**Під штатною роллю «Керівник локації (служби)» підтверджено всі чотири решти груп проблем.** Ретест ERP dev: **2 PASS / 6 FAIL / 0 SKIP**, configuration failures=0; cleanup **8/8 PASS**. Framework після змін: **193 PASS / 0 FAIL / 0 SKIP**, зокрема `RegressionSuiteCompletenessTest`.

Дата: 17.12.2026, Europe/Kyiv. Frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; фактичні endpoints підтверджені runner log. Production ERP не використовувався. Роботу агента завершено з доведеними дефектами, стан продукту в перевіреному scope — FAIL.

## Роль і ізоляція

У кожному з восьми сценаріїв API підтвердив системну роль «Керівник локації» й рівно один LOCATION grant на динамічно створену локацію. Жодних вручну доданих permission keys. ADMIN лише готує дані та читає контрольний стан; усі перевірювані дії виконує керівник локації/служби.

Для перевірки API/GUI ізоляції роль призначена на B або звичайну фізичну локацію без equipment.read/update на A. Для вітрини/Excel/переходу — на службу A, без equipment.update фізичної target та служби B. Role definitions, grants та effective permissions збережені. Parent/control/service локації, обладнання, категорії й актори створені fixtures лише для цього запуску; cleanup повторно прочитав порожні довідники, прибране майно/отримання, архівовані моделі/локації та деактивованих користувачів. Configuration failures відсутні.

## Оновлений список підтверджених проблем

### 1. Керівник іншої служби або локації читає чужий довідник через API

Кроки: створити категорію у A; надати користувачеві штатну роль лише на B або звичайну локацію; GET `/services/{A}/categories`.

Expected: 403/404, категорії A приховані. Actual: **200** з назвами, кількістю та іншими полями категорій A. Перевірено обидва типи актора. Мутації чужої категорії (rename/delete/assign, чужий ID у власному path) повернули **403/404**; контрольні GET не виявили змін. Вплив: розкривається внутрішня класифікація чужої служби. AC-13; API-005/006 — FAIL. UI-012/014 — PASS: у власному UI чужі категорії не показуються.

### 2. У вітрині керівника служби немає категорійної колонки, бейджа та фільтра

Кроки: ADMIN готує позначене A майно з категорією; керівник A перейменовує категорію в UI й відкриває Майно служби.

Expected: актуальний бейдж категорії, колонка «Категорія служби» після загальної категорії, відповідний категорійний фільтр. Actual: GET підтверджує нову назву, але рядок майна не показує її; колонка й dropdown відсутні. Обидва controls перевірені незалежними assert, headers/comboboxes збережені. Вплив: користувач не бачить і не фільтрує внутрішню розмітку у вітрині. AC-04/11; UI-003/009 — FAIL.

### 3. Excel вітрини керівника служби не містить категорії служби

Кроки: відкрити вітрину з категоризованим майном → реальна кнопка «Експорт в Excel» → прочитати завантажений XLSX.

Expected: заголовок «Категорія служби» і значення категорії відповідного інвентарного номера. Actual: серед заголовків такого поля немає; файл успішно завантажений і прочитаний POI, оригінал XLSX збережений. Вплив: внутрішня класифікація відсутня у звіті. AC-15; UI-011 — FAIL.

### 4. Перехід за кількістю відкриває фізичне майно замість вітрини служби

Кроки: у довіднику A категорія має count=1 для віддаленого позначеного майна; керівник A натискає число.

Expected: категорійно відфільтрована вітрина Майно служби з цією одиницею. Actual: `/equipment?serviceCategory={id}`; після завантаження таблиці віддалене позначене майно не показано. URL, remoteVisible=false та count=1 збережені одним доказом; обладнання за GET не змінилося. Вплив: перехід не дозволяє знайти позначене майно поза фізичною локацією служби. AC-11; UI-010 — FAIL.

## Відкликана попередня проблема №2

Заборона створення категорій для керівника служби **не є підтвердженою проблемою**. Попередній окремий ретест штатної ролі дав 2 PASS (API CRUD/assignment та UI create/search); у її definition вже є equipment.update на службі. Старий 403 отримано для іншого актора без цієї ролі. [Рольовий ретест і виправлення висновку](../CPMA-6637-service-head-r1/report.md). Первинні вимоги не змінювалися під результати; широке формулювання про будь-якого співробітника цими ретестами не доведене.

## AC → TC → метод → фактичний результат

TC у таблиці мають префікс TC-EQU-SCAT-. Первинні ID/AC та історія збережені.

| AC у цьому ретесті | TC | Метод | Результат |
|---|---|---|---|
'''
 for suffix,ac,method,title in core.CASES:
  current='AC-11' if suffix=='UI-009' else ac
  text+=f"| {current} | {suffix} | `{method}` | **{latest['TC-EQU-SCAT-'+suffix]['status']}** |\n"
 text+='''
AC-13: прямий API — FAIL, UI ізоляція — PASS; це не взаємовиключні результати. AC-04/11/15 — FAIL на доведених дефектах. Застосування/комбінування категорійного фільтра заблоковане відсутніми controls; значення категорії в Excel не перевіряється далі через відсутній заголовок. Новий прогін не підтверджує ADMIN AC-14: UI-009 зберігає цей первинний зв’язок для попереднього ADMIN доказу, у поточному role scope перевірено AC-11. Інші AC та повна ERP-регресія не входили в цей ретест. Наявність очікуваних FAIL не є помилкою тестового фреймворку.

## Докази й синхронізація TCM

'''
 wanted=['Foreign service category access responses','Forbidden category directory','Service category columns and filters','Category count drilldown','CPMA-6637 downloaded Excel']
 for name in wanted:
  item=artifact(name);local=Path(item['path']).relative_to(core.AUDIT.relative_to(core.ROOT))
  text+=f"- [{name}]({str(local).replace(chr(92),'/')})\n"
 for item in artifacts:
  if item['type']=='image/png' and any(key in item['name'] for key in ['columns and filters','drilldown destination','renamed service category','export service assets']):
   local=Path(item['path']).relative_to(core.AUDIT.relative_to(core.ROOT));text+=f"- [{item['name']}]({str(local).replace(chr(92),'/')})\n"
 text+=f"- [Повні результати, role proofs, cleanup та всі скріншоти]({RUN}-actual-results.md)\n"
 text+='- [Розібрані headers, URL та API відповіді](confirmed-ui-and-export-evidence.md)\n'
 text+='- [API автотести](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java), [UI автотести](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java)\n'
 for label,data in environments.items():
  assert data['readbackVerified']
  text+=f"- **{label}**: [REQ/AC]({data['endpoint']}/features/{data['feature']['id']}), [новий прогін]({data['endpoint']}/test-runs/{data['run']['id']}) — 2 PASS / 6 FAIL.\n"
  for case in data['cases']:text+=f"  - [{case['testId']}]({data['endpoint']}/test-cases/{case['id']}) — {case['executionStatus']}; role scope й автоматизацію повторно прочитано.\n"
  text+=f"  - [Фінальний readback]({label}-final-verified.md); історія не змінювалася при оновленні передумов.\n"
 (core.AUDIT/'report.md').write_text(text,encoding='utf-8')
 (core.AUDIT/'confirmed-problems.md').write_text('# CPMA-6637: актуальні підтверджені проблеми\n\n'+text.split('## Оновлений список підтверджених проблем\n\n')[1].split('## Відкликана попередня проблема')[0]+'\nПопередній пункт про створення категорії керівником відкликано. [Ретест, всі докази й TCM](report.md).\n',encoding='utf-8')
 parent=core.ROOT/'docs/audits/2026-12-17/CPMA-6637-service-categories-r1/report.md'
 old=parent.read_text(encoding='utf-8');marker='<!-- REMAINING HEAD RETEST SUMMARY -->'
 if marker not in old:
  first,rest=old.split('\n',1)
  banner='\n'+marker+'\n> **Актуальний список після ретесту штатної ролі:** підтверджено 4 групи проблем (API чужого довідника, вітрина, Excel, перехід за кількістю). 8 перевірок: 2 PASS / 6 FAIL, cleanup 8/8. Пункт про створення категорії керівником відкликано. [Оновлений підсумок і докази](../CPMA-6637-remaining-head-r1/report.md). Нижче збережена історія первинного аудиту.\n\n'
  parent.write_text(first+'\n'+banner+rest,encoding='utf-8')
 print('Remaining role retest report saved; 4 confirmed groups, 8 cases, original summary updated',flush=True)

def execute(label,mode):
 c=core.client(label);ids=['TC-EQU-SCAT-'+suffix for suffix in sorted(SELECTED)]
 if mode=='prepare':
  histories={tid:c.request('GET',core.BASE+'/test-cases/'+tid+'/results') for tid in ids}
  core.save(label+'-history-before',histories)
  core.prepare(c,label)
  after={tid:c.request('GET',core.BASE+'/test-cases/'+tid+'/results') for tid in ids}
  assert histories==after,'Metadata updates changed execution history'
  core.save(label+'-history-preserved',after)
 elif mode=='results':core.results(c,label,RUN)
 else:
  actual=read(RUN+'-actual-results');assert not actual['configurationFailures']
  expected={row['testId']:row['status'] for row in actual['rows']};assert set(expected)==set(ids)
  saved=read(label+'-'+RUN+'-verified')['run'];run=c.request('GET',core.BASE+'/test-runs/'+str(saved['id']))
  assert {item['testId']:item['status'] for item in run['items']}==expected
  feature=c.request('GET',core.BASE+'/features/'+core.REQ)
  assert feature['documentation']==(core.ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
  cases=[c.request('GET',core.BASE+'/test-cases/'+tid) for tid in ids]
  for case in cases:
   assert case['executionStatus']==expected[case['testId']]
   assert case['automation'] and case['featureId']==core.REQ
   assert 'Керівник локації' in case['preconditions']
  core.save(label+'-final-verified',dict(endpoint=c.base_url,feature=feature,cases=cases,run=run,readbackVerified=True))
  print(label,'remaining head-role run and cases verified',run['id'],flush=True)

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('mode',choices=['prepare','results','verify','report']);p.add_argument('--environment',choices=['production','stage']);args=p.parse_args()
 if args.mode=='report':report()
 else:
  labels=[args.environment] if args.environment else ['production','stage']
  with ThreadPoolExecutor(max_workers=2) as pool:list(pool.map(lambda label:execute(label,args.mode),labels))
