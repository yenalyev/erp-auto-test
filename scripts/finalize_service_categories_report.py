"""Build the reviewable CPMA-6637 report from verified, persisted execution evidence."""
import json
from collections import Counter
from pathlib import Path
from sync_tcm_service_categories import ROOT,AUDIT,CASES,RUNS

def read(name):
 return json.loads((AUDIT/(name+'.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

latest={};executions=[];artifacts=[];cleanup=[]
for run in RUNS:
 data=read(run+'-actual-results');assert not data['configurationFailures'];assert all(r['status']=='PASS' for r in data['cleanup'])
 executions.append(data);artifacts.extend(data['artifacts']);cleanup.extend(data['cleanup'])
 for row in data['rows']:latest[row['testId']]=dict(row,run=run)
feature={tid:row for tid,row in latest.items() if tid.startswith('TC-EQU-SCAT-')}
regression={tid:row for tid,row in latest.items() if tid.startswith('TC-EQU-SREQ-')}
assert len(feature)==24 and Counter(r['status'] for r in feature.values())=={'PASS':17,'FAIL':7}
assert len(regression)==3 and all(r['status']=='PASS' for r in regression.values())
assert len(cleanup)==32
framework=read('cpma-6637-framework-r4-actual-results');assert framework['counts']=={'PASS':193}
assert next(r for r in framework['rows'] if r['method']=='allRunnableErpTestsAreRegisteredInRegressionSuite')['status']=='PASS'
tcm={env:read(env+'-final-sync-verified') for env in ['production','stage']}
assert all(v['readbackVerified'] and len(v['cases'])==27 and len(v['runs'])==7 for v in tcm.values())

def artifact_link(fragment,run=None):
 candidates=[a for a in artifacts if fragment in a['name'] and (not run or '/'+run+'/' in a['path'])]
 assert candidates,fragment
 a=candidates[-1];return '['+fragment+']('+str(Path(a['path']).relative_to(AUDIT.relative_to(ROOT))).replace('\\','/')+')'

summary={
 'featureLatest':dict(Counter(r['status'] for r in feature.values())),
 'regressionLatest':dict(Counter(r['status'] for r in regression.values())),
 'historicalExecutions':dict(Counter(r['status'] for data in executions for r in data['rows'])),
 'cleanupPassed':len(cleanup),'configurationFailures':0,'framework':framework['counts'],
 'latest':latest,'tcm':{env:dict(endpoint=v['endpoint'],featureId=v['feature']['id'],runs=v['runs']) for env,v in tcm.items()},
}
(AUDIT/'combined-latest-results.md').write_text('# CPMA-6637 latest actual results\n\n```json\n'+json.dumps(summary,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

text='''
## Фактичний підсумок

Роботу агента завершено з виявленими дефектами. Продукт **не пройшов приймання**: останні результати 24 кейсів CPMA-6637 — **17 PASS / 7 FAIL / 0 SKIP**. Суміжна регресія — **3 PASS**. П’ять груп дефектів наведені нижче. Підсумок AC: **9 PASS / 6 FAIL**; окремі гілки фільтрації не виконані через відсутні елементи UI, це не повне підтвердження фічі.

Остаточний framework: **193 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. Загалом було 32 ERP-виконання (21 PASS, 11 FAIL) з початковими спробами та окремими повторними перевірками; ці історичні результати збережені, не замінені на зелені. У всіх ERP-прогонах **0 configuration failures** та **32/32 PASS cleanup hooks**, без SKIP. Підготовка/очищення — лише власні динамічні сутності; повторні GET підтвердили порожні довідники, видалені отримання/майно, архівовані моделі, деактивованих акторів та локації. Фізичні бізнес-поля й незалежні контрольні сутності звірялися у сценаріях.

## Фактичні прогони

| Виконання | PASS / FAIL / SKIP | Доказ |
|---|---|---|
'''
for data in executions+[framework]:
 counts=data['counts'];text+=f"| `{data['run']}` | {counts.get('PASS',0)} / {counts.get('FAIL',0)} / {counts.get('SKIP',0)} | [{data['run']}-actual-results.md]({data['run']}-actual-results.md) |\n"
text+='''
Початковий `dev-r1` містив три UI bulk-сценарії з майном поза фізичною локацією служби. Вони не дійшли до редактора через відсутність рядків у звичайному `/equipment` workspace служби. `bulk-r2` перевірив ті самі бізнес-дії на майні, фізично розташованому у службі: 3 PASS. Це не доводить, що remote-flow виправлено; невдалий count drilldown та початкові спроби збережені як докази обмеження. У `UI-004` початковий FAIL був помилкою тесту: шукали `dialog`, тоді як підтвердження є `alertdialog`. Виправлено селектор, `confirm-r2` — PASS; це не дефект продукту.

Додатковий `supplement-r1` перевірив inline порожню/дубльовану назву з кирилицею, UI-ізоляцію служби Б, race призначення категорії зі зняттям позначки та три суміжні регресійні сценарії. Усі 6 PASS. Клієнтські інтервали конкурентних запитів перекриваються; перекриття транзакцій БД не доведено. Одиничний barrier-сценарій зняття позначки є спостереженням цього прогону, а не доказом відсутності всіх можливих перегонів.

Початковий remote `UI-006` стартував о 17:01:13, на 11 секунд пізніше за PASS фізичного bulk у `bulk-r2`. TCM правильно зберігав пізніший FAIL як поточний статус цього TC. `bulk-r3` — окремий фінальний запуск поточного сценарію після завершення обох попередніх виконань; PASS опублікований з його фактичним часом, без ручної зміни timestamp чи стирання remote FAIL.

Після явного уточнення користувача додано `API-010`, прогін `service-ownership-r1`: **PASS**. Співробітник А з equipment.read/update лише на А та без equipment.update фізичної локації призначив свою категорію позначеному А майну. Категорія Б відхилена; дія співробітника Б зі своєю категорією пропустила майно А без змін. Зняття лише категорії зберегло позначку А, глобальну категорію й контрольне майно Б. Це підтверджує уточнену бізнес-дію від імені служби, а не лише від ADMIN. Вимоги та TCM доповнені цим уточненням без зміни попередніх AC.

## AC → TC → результат і межі

TC у таблиці мають префікс `TC-EQU-SCAT-`; повні методи й останній прогін — у наступній таблиці.

| AC | TC | Фактичний висновок / доказ / невиконане |
|---|---|---|
| AC-01 | API-001, API-007, UI-001 | **FAIL** доступу будь-якого співробітника: API-007 → 403; ADMIN create/list/search/0 → PASS. Створення/перейменування/видалення звичайним співробітником далі не перевірені після відмови create. |
| AC-02 | API-001, API-008, UI-002, UI-013 | **PASS**: create/rename дублі, blank create, точні UI помилки, cancel; конкурентна унікальність назв; inline кириличний дубль. |
| AC-03 | API-001 | **PASS** однакова назва A/B, повторні GET, незалежні довідники. |
| AC-04 | API-002, UI-003 | **FAIL** UI: GET показує нову назву, але рядок вітрини не містить бейджа категорії. |
| AC-05 | API-002, UI-004 | **PASS** confirm/cancel/delete; GET null, майно/позначка збережені. Скрін підтверджує N=1. |
| AC-06 | UI-005 | **PASS** empty delete без підтвердження, контрольний запис незмінний. |
| AC-07 | API-003, API-010, UI-006 | **PASS** API для віддаленого майна від ADMIN та співробітника своєї служби без update фізичної локації; чужа категорія відхилена, Б не змінює майно А. UI для фізичного майна служби: 2/3, warning до save, інвентарний номер пропущеного, GET. Remote UI bulk у початковому прогоні заблокований робочим списком. |
| AC-08 | UI-007 | **PASS** default keep при save provider зберігає дві різні категорії. |
| AC-09 | API-003, UI-007 | **PASS** явне clear, повторний GET позначених/контрольної одиниць. |
| AC-10 | UI-008, UI-013 | **PASS** inline create/autoselect/assign; blank/duplicate/cancel. UI на фізичному майні служби; remote bulk обмежений як AC-07. |
| AC-11 | UI-003, UI-009, UI-010 | **FAIL**: колонка/бейдж відсутні; drilldown веде на інший екран. Категорійний фільтр і його комбінації не виконані: UI-009 зупинився на відсутній колонці; скрін показує відсутність відповідного dropdown. Збіг count з результатом UI фільтра не перевірений. |
| AC-12 | API-004, API-009 | **PASS** sequential remove/remark не повертає категорію; конкурентний unmark/assign залишає service/category null. |
| AC-13 | API-005, API-006, UI-012, UI-014 | **FAIL** API privacy: location editor та B editor читають A (200). UI ізоляція — PASS. Запити mutation виконані; загальний negative assert зупинився на першому неочікуваному list=200, ізоляція даних підтверджена GET. |
| AC-14 | UI-009 | **FAIL** ADMIN не бачить категорійної колонки; скрін фіксує відсутність відповідного фільтра. Застосування фільтра не виконане. |
| AC-15 | UI-011 | **FAIL** реально завантажений XLSX не має колонки «Категорія служби». Перевірка значення конкретної одиниці заблокована відсутністю колонки. |

## Останній результат кожного автотесту

| TC | AC / метод | Результат / прогін | Production / stage TCM |
|---|---|---|---|
'''
for suffix,ac,method,title in CASES:
 tid='TC-EQU-SCAT-'+suffix;row=feature[tid]
 links=[]
 for env in ['production','stage']:
  v=tcm[env];case=next(c for c in v['cases'] if c['testId']==tid);links.append(f"[{env}]({v['endpoint']}/test-cases/{case['id']})")
 text+=f"| {tid} | {ac} / `{method}` | **{row['status']}** / `{row['run']}` | {' / '.join(links)} |\n"
text+='''
Суміжна регресія `TC-EQU-SREQ-API-010/011/012` — 3 PASS: права списання, зняття позначки лише дозволеним актором і лічильники/фільтр фізичної локації. Це не перевірка категорійного фільтра. Первинні REQ/AC/TC зв’язки цих кейсів збережені.

## П’ять груп дефектів

1. **API розкриває довідник чужої служби** (AC-13, major). Кроки: A має категорію; створити location editor або B editor без прав на A; GET `/services/{A}/categories`. Expected: 403/404, назв немає. Actual: 200 з назвою/кількістю категорій A. Вплив: витік внутрішньої класифікації. Тести API-005/006; category-list readback та role prerequisites у Allure.
2. **Звичайний співробітник своєї служби не може створити категорію** (AC-01, major). Кроки: actor має equipment.read і service-request.decide на A, без equipment.update; POST `{name}` у A. Expected за CPMA-6637: 201, доступ будь-якому співробітнику. Actual: 403. Вплив: внутрішня класифікація залежить від права фізичного редагування обладнання. Тест API-007. Рольова передумова в тесті явна; прив’язка «співробітник служби» відтворена scoped читанням/роботою із запитами у службі.
3. **Вітрина не показує категорію служби** (AC-04/11/14, major). Кроки: позначити й категоризувати майно, перейменувати категорію, відкрити Майно служби як ADMIN. Expected: колонка після загальної категорії, актуальний бейдж і категорійний фільтр. Actual: категорія збережена в GET, але колонки/бейджа/відповідного фільтра на екрані немає. Вплив: користувач не бачить внутрішню розмітку й не може виконати категорійний пошук. Тести UI-003/009.
4. **Excel вітрини не містить категорію служби** (AC-15, major). Кроки: відкрити вітрину з категоризованим майном → Експорт в Excel → прочитати XLSX. Expected: заголовок «Категорія служби» та відповідне значення. Actual: такого заголовка немає серед 13 колонок. Вплив: розмітка відсутня у звіті. Тест UI-011; workbook і headers збережені.
5. **Кількість у довіднику веде не на Майно служби** (AC-11, major). Кроки: позначити віддалене майно, призначити категорію, натиснути count=1. Expected: `/equipment/service/assets` з відповідним фільтром і позначеною одиницею. Actual: `/equipment?serviceCategory={id}`, робочий список фізичного майна служби не показує віддалену одиницю. Вплив: drilldown та remote bulk категоризація недоступні. Тест UI-010; початкові UI-006/007/008 блокувалися відсутніми рядками. Попередній суміжний `TC-EQU-SREQ-UI-016` знайдений у TCM, його історія не змінювалась і сам тест у цьому виклику не запускався.

## Докази

'''
for fragment,run in [('TC-EQU-SCAT-UI-009 — actual service assets columns and filters','cpma-6637-dev-r1'),('TC-EQU-SCAT-UI-003 — renamed service category in assets','cpma-6637-dev-r1'),('TC-EQU-SCAT-UI-010 — count drilldown destination','cpma-6637-dev-r1'),('CPMA-6637 downloaded Excel','cpma-6637-dev-r1'),('Workbook headers','cpma-6637-dev-r1'),('TC-EQU-SCAT-UI-006 — mixed eligibility before save','cpma-6637-bulk-r2'),('TC-EQU-SCAT-UI-004 — used category confirmation','cpma-6637-confirm-r2'),('Foreign service cannot categorize marked A equipment','cpma-6637-service-ownership-r1')]:
 text+='- '+artifact_link(fragment,run)+'\n'
text+='\nПовні статуси, конфігураційні результати, cleanup hooks і перелік скопійованих доказів — у `*-actual-results.md`. Авторизаційні логи не копіювалися. Компіляція виконувалась у незалежних каталогах target; чисті додаткові прогони використовували готові класи через surefire:test. Загальний regression ERP не запускався: тестовий scope обмежено фічею та трьома суміжними сценаріями.\n'
text+='\n## TCM — підтверджене збереження\n\n'
for env,v in tcm.items():
 text+=f"- **{env}**: [REQ-EQU-SCAT]({v['endpoint']}/features/{v['feature']['id']}) — документація, усі 15 AC та 24 automated ACTIVE кейси перевірені повторним GET.\n"
 for run,rid in v['runs'].items():text+=f"  - [{run}]({v['endpoint']}/test-runs/{rid})\n"
 text+=f"  - [Фінальний readback]({env}-final-sync-verified.md): 27 фактичних статусів, зв’язки 24 основних і 3 суміжних кейсів, 7 записів прогонів.\n"
text+='''
Stage/production TCM містять результати **ERP dev**. Шість фактичних ERP-виконань подані як 7 TCM-записів на середовище: суміжні SREQ-кейси одного supplement-прогону імпортовані окремо у свій первинний feature scope. Початковий mixed-scope імпорт зі skippedOutOfScope=3 виявлений перевіркою, три результати перенесені окремим записом; вони не загублені й не приписані іншій вимозі. Після виправлення форматування executedAt використано LocalDateTime за контрактом TCM; стенд відхилив попередній payload з offset до створення прогону. Ці технічні спроби не є ERP-прогонами. Повторна синхронізація вже імпортованих результатів виконувала GET без нового POST; історію збережено.

Підсумковий статус роботи агента: **завершено з дефектами**. Статус продукту: **FAIL**, 6 AC не прийняті; невиконані залежні перевірки перелічені в матриці. SUT і сторонні робочі зміни не редагувалися, зовнішні баг-тікети не створювалися.
'''
path=AUDIT/'report.md';plan=AUDIT/'plan-and-source.md'
if not plan.exists():plan.write_text(path.read_text(encoding='utf-8').split('\n<!-- FINAL RESULTS -->')[0],encoding='utf-8')
original=plan.read_text(encoding='utf-8')
source=original.split('## Джерела й актуальність реалізації\n',1)[1].split('## Покриття до запуску',1)[0]
links='''
## Тестові активи та джерела

- [API тести](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java)
- [UI тести](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java)
- [Вимоги CPMA-6637](../../../REQ-EQU-SCAT.md)
- [План до запуску, середовище та історія підготовки](plan-and-source.md)

ERP endpoint перевірений: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Дата 17.12.2026, Europe/Kyiv. Production ERP не тестувався.

## Джерела й актуальність реалізації

'''
path.write_text('# CPMA-6637: Категорії служби для позначеного майна\n'+text+links+source,encoding='utf-8')
print('Verified report written:',len(feature),'feature cases;',len(cleanup),'cleanup hooks; 7 runs in each TCM')
