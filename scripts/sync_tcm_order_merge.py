"""Synchronize order merge requirements, cases and actual run history."""
import argparse
import json
import re
import sys
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_production_location_column import import_local_results

ROOT=Path(__file__).resolve().parents[1]
FEATURE='REQ-ORD-MERGE'
PREFIX='/api/ai/projects/1'
SPECS=[('API-001', 'AC-05', 'adminMergesQuantitiesAndCommentsAndRejectsReplay', 'Адміністратор об’єднує кількості й коментарі без повторного споживання', 'ordersApi.merge sends {storageId,orderIds}. Real order-admin merges two NEW orders, sums decimal lines, inherits every comment once; GET verifies destination, sources terminal, control and stock unchanged. Replay of consumed IDs rejected without phantom order.', 'HTTP200; одне нове A/point1: R1=4,R2=7.5; усі коментарі по1; джерела закриті; control/stock незмінні; replay400/409 без нового запису.'), ('API-002', 'AC-01', 'handlerLocationHeadCanMerge', 'Керівник локації-обробника може об’єднувати', 'Requirement: location head of own ORDER_HUB A can merge its active orders. Exact role Керівник локації on A, no order-admin/system admin substitution. Expected200 even if deployed permissions currently deny.', 'HEAD має лише Керівник локації на власній ORDER_HUB A; merge200 та точний persisted результат без надання ролі admin.'), ('API-003', 'AC-04', 'differentRequestersAreRejectedAtomically', 'Різні замовники не об’єднуються через API', 'Different requester A/B are rejected server-side with400 even when actor may manage both. Exact states/lines/comments/count/stock unchanged.', 'HTTP400; усі джерела/коментарі/count/stock незмінні, phantom відсутній.'), ('API-004', 'AC-03', 'fewerThanTwoDistinctOrdersAreRejected', '0/1 ID і повтор того самого ID відхиляються', 'Count guards cannot be bypassed: zero IDs, one ID and duplicate same ID. Each request must fail400 without mutation or phantom order.', 'Кожен із3 body повертає400; жодної мутації або phantom.'), ('API-005', 'AC-01', 'readOnlyActorCannotMerge', 'Читач не обходить право прямим merge', 'Fresh actor has only order.read. GET succeeds, merge direct POST denied403, all owned orders/comments/count/stock unchanged.', 'GET200, merge403; усі записи й залишки незмінні.'), ('API-006', 'AC-08', 'concurrentSameSourcesCreateOneMergedOrder', 'Конкурентне об’єднання тих самих джерел', 'Conflicting race: two real merge POSTs from same source snapshot, warmed auth/barrier/client overlap. Exactly one200 and other400/409; no500 or second merged copy. Final quantities/comments/control/stock verified.', 'Підтверджене client overlap; один200 і другий400/409, не500; лише один новий запис, суми/коментарі/control/stock коректні.'), ('API-007', 'AC-08', 'concurrentDisjointPairsRemainIsolated', 'Сумісні об’єднання різних пар не змішуються', 'Compatible race: disjoint pairs of own orders merge at once. Both200 with distinct new IDs, no mixed resources/quantities, sources terminal, exactly2 new records, unchanged stock/control.', 'Client overlap, обидва200, різні new IDs, R1=4/R2=7.5 та друга пара R1=17; +2 записи, контроль і stock незмінні.'), ('API-008', 'AC-04', 'differentDestinationsAreRejectedAtomically', 'Різні точки одного замовника не об’єднуються', 'Same requester but two different owned destination fly points: server400, no orders/comments/count/stock changes. One-point constraint independent of requester check.', 'HTTP400; джерела/коментарі/count/stock без змін.'), ('API-009', 'AC-02', 'inProgressOrdersCanBeMerged', 'Замовлення В роботі також об’єднуються', 'Explicit user clarification: active states before delivery are mergeable, including IN_PROGRESS. Take both orders to work, then same real merge body expected200; do not change expected to deployed NEW-only validation.', 'Після штатного take-to-work обох, merge200 з точними сумами/коментарями та ізоляцією. NEW-only400 є дефектом за уточненням користувача.'), ('API-010', 'AC-02', 'readyOrdersCanBeMerged', 'Готово до доставки також об’єднується', 'Explicit clarification includes READY_TO_DELIVER. Arrange via real take-work/gathering/book/ready on owned locations, merge expected200; exact on-hand stock/control preserved. No fake state injection.', 'READY через штатні gathering/booking/ready; merge200, точні ресурси/коментарі, фізичний залишок і control незмінні.'), ('UI-001', 'AC-03', 'selectionThresholdTooltipAndHelp', 'Чекбокси зліва, поріг0/1/2 та точна підказка', 'Actual UI: left checkbox; disabled at0/1, exact hover tooltip, enabled at2, disabled after deselection; help accessed by user and concise merge steps mention same location, comments. No API substitutes for UI assertions.', 'Disabled0/1, точний hover tooltip; enabled2; deselect знову disabled. Довідка відкривається і має короткі кроки про одну локацію та коментарі.'), ('UI-002', 'AC-06', 'uiMergePersistsCommentsAndQuantities', 'UI об’єднання переносить коментарі та суми', 'UI selects same requester/point sources, confirms, observes real POST with storageId/orderIds, opens merged details, comments visible. GET and re-open verify exact persisted sums/comments and isolation.', 'Фактичний POST storageId/orderIds,200; GET і UI re-open підтверджують нове замовлення, коментарі, суми й ізоляцію.'), ('UI-003', 'AC-04', 'uiDifferentRequestersShowErrorWithoutMutation', 'UI показує помилку різних замовників', 'Select different requester rows in all-locations UI. Click merge displays understandable error, never sends merge POST and leaves all records/stock unchanged.', 'Зрозуміла помилка після click, merge POST відсутній; всі записи/коментарі/stock незмінні.'), ('UI-004', 'AC-01', 'handlerHeadSeesMergeControls', 'Керівник orderHub бачить керування об’єднанням', 'Location head on own ORDER_HUB A, actual UI role/session. Must see merge CTA and source checkboxes without order-admin role; expected availability per requirement even if current UI hides it.', 'У реальній HEAD сесії видно CTA і чекбокси джерел; при2 виборі кнопка enabled без order-admin grants.'), ('UI-005', 'AC-02', 'inProgressRowsRemainSelectable', 'Об’єднання замовлень «В роботі» через журнал', 'Take both orders to work. As order admin, verify both rows are visible, select them via their checkboxes, click Merge and confirm. Verify the real request and the persisted result.', 'Обидва рядки «В роботі» можна вибрати. Кнопка активується після двох виборів, підтвердження повертає HTTP 200. Повторне читання підтверджує одне об’єднане замовлення, суми та коментарі.'), ('UI-006', 'AC-02', 'readyRowsRemainSelectable', 'Об’єднання замовлень «Готово до доставки» через журнал', 'Prepare both orders using the standard booking and readiness flow. As order admin, verify both rows are visible, select them via their checkboxes, click Merge and confirm. Verify the real request and the persisted result.', 'Обидва рядки «Готово до доставки» можна вибрати. Підтвердження повертає HTTP 200. Повторне читання підтверджує одне об’єднане замовлення, суми, коментарі та незмінні фізичні залишки.'), ('UI-007', 'AC-07', 'helpDoesNotExcludeAuthorizedHandlerHead', 'Довідка про об’єднання описує обидві ролі й три дозволені стани', 'Open Orders help and read the Merge Orders section and related role guidance. Verify that status labels belong to the merge instructions.', 'Довідка про об’єднання називає адміністратора замовлень і керівника призначеної локації збору. У розділі об’єднання перелічено «Нове», «В роботі» та «Готово до доставки».')]
SPECS.append(('API-011','AC-01','handlerHeadCannotMergeOutsideGrantedLocation',
 'Керівник не об’єднує замовлення поза наданою локацією',
 'Head має grant лише на власній A. Створити два замовлення B та надіслати реальний merge {storageId:B,orderIds:[one,two]} цією HEAD сесією; звірити обидві локації повторними GET.',
 'HTTP403; джерела, коментарі, кількість записів та фізичні залишки A/B незмінні.'))

SPECS.append(('UI-008','AC-02','deliveryStartedCannotMergeThroughApiOrUi',
 'Після початку доставки merge заборонений в API та UI',
 'Уточнення23.11: штатні READY → pack(boxCount=1) → receive на власній проміжній B створюють IN_DELIVERY. POST merge зі snapshot: очікувати400/409. Повторні GET orders/parcels/stock; у UI рядок доставки видимий без checkbox, NEW сусід вибирається, merge disabled.',
 'HTTP400/409 без мутації orders/comments/parcel/stock/control. Доставка видима, не selectable; NEW сусід selectable. Cleanup завершує лише власну доставку та обнуляє власні залишки.'))

ROLE_SCENARIOS = {
 'API-002': ('Керівник призначеної локації збору може об’єднувати',
  'Requester A відокремлений від gatheringStorage H. Штатно взяти обидва джерела в роботу й призначити H. HEAD має лише Керівник локації на H, без grant на A. GET підтверджує A/H; реальний merge body storageId=A,orderIds. Перевірити результат і незмінний control/stock.',
  'HTTP200 та точні persisted суми/коментарі; право походить лише від призначеної Локації збору H.'),
 'UI-004': ('Керівник локації збору бачить об’єднання її замовлень',
  'Обидва IN_PROGRESS джерела замовника A призначені окремій Локації збору H. HEAD має лише роль на H. Відкрити реальний workspace H, переконатися у видимості обох джерел і вибрати їх через checkbox.',
  'Обидва призначені рядки видимі; є merge CTA і checkbox, після2 виборів кнопка enabled. Немає grant на requester A чи ролі order-admin.'),
 'API-011': ('Керівник лише замовника не отримує право локації збору',
  'Замовник A і призначена Локація збору H різні. Обидва джерела IN_PROGRESS на H. HEAD має лише роль на requester A, без grant на H. Прямий merge зі storageId=A; повторні GET orders/comments/count/stock.',
  'HTTP403; роль керівника лише requester не є правом керівника обробника; дані та stock незмінні.')
}
SPECS = [(suffix, ac, method, *ROLE_SCENARIOS[suffix]) if suffix in ROLE_SCENARIOS
         else (suffix, ac, method, title, action, expected)
         for suffix, ac, method, title, action, expected in SPECS]

def payload(audit):
 doc=(ROOT/'docs/REQ-ORD-MERGE.md').read_text(encoding='utf-8')
 acs=[]
 for line in doc.splitlines():
  match=re.match(r'- (AC-\d+): (.*)',line)
  if match: acs.append(dict(acKey=match[1],text=match[2]))
 assert len(acs)==8
 cases=[]
 for suffix,ac,method,title,action,expected in SPECS:
  tid='TC-ORD-MERGE-'+suffix;ui=suffix.startswith('UI')
  cases.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,description='OrderMergeTest#'+method+'; '+audit.relative_to(ROOT).as_posix()+'/report.md',
    expectedResult=expected,preconditions=('ERP dev; requester A типу LOCATION (FLY_POINT/CREW не є замовниками) та окрема призначена gatheringStorage H. HEAD лише на H для API-002/UI-004 або лише на A для API-011; без order-admin. Динамічні локації, два джерела IN_PROGRESS та control; cleanup з повторним GET.' if suffix in ROLE_SCENARIOS else 'ERP dev; власні root/requester-A/requester-B/point1/point2, R1/R2, два джерела й control; справжні ORDER_ADMIN/HEAD/read-only actors. Cleanup лише власних ID з GET.'),
    priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',
    apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],tags='order,merge,comments,rbac,concurrency,automated,dev',
    steps=[dict(stepOrder=1,actionText=action,expectedText=expected),dict(stepOrder=2,actionText='Cleanup власних активних orders/bookings та actor/resource/location; повторні GET.',expectedText='Лише власні orders terminal, ACTIVE броней немає; users enabled=false, ресурси/локації active=false. Історичні MERGED/CANCELLED залишаються.')]))
 return dict(feature=dict(featureId=FEATURE,parentFeatureId='REQ-ORD',module='ORD',title='Об’єднання активних замовлень',description='Об’єднання однієї локації/точки, права двох ролей, активні стани до доставки, коментарі та конкуренція.',documentation=doc,priority='HIGH'),acceptanceCriteria=acs,cases=cases)

def sync(client,data,audit,environment,results):
 path=PREFIX+'/features/'+FEATURE
 old=client.get_optional(path)
 before=[client.get_optional(PREFIX+'/test-cases/'+c['testId']) for c in data['cases']]
 assert all(c is None or c['featureId']==FEATURE for c in before)
 parent=client.request('GET',PREFIX+'/features/REQ-ORD')
 dest=audit/(environment+'-tcm-before.json')
 if not dest.exists():dest.write_text(json.dumps(dict(feature=old,cases=before,parent=parent),ensure_ascii=False,indent=2),encoding='utf-8')
 client.request('PUT' if old else 'POST',path if old else PREFIX+'/features',data['feature'])
 f=client.request('GET',path)
 for ac in data['acceptanceCriteria']:
  existing=next((a for a in f['acceptanceCriteria'] if a['acId']==ac['acKey']),None)
  client.request('PUT' if existing else 'POST',PREFIX+'/acceptance-criteria/'+str(existing['id']) if existing else PREFIX+'/acceptance-criteria',dict(text=ac['text']) if existing else dict(ac,featureId=FEATURE))
 f=client.request('GET',path)
 for case,existing in zip(data['cases'],before):
  ac=next(a for a in f['acceptanceCriteria'] if a['acId']==case['acKey'])
  client.request('PUT' if existing else 'POST',PREFIX+'/test-cases/'+case['testId'] if existing else PREFIX+'/test-cases',dict(case,acceptanceCriterionId=ac['id']))
 # Append only the new merge permission clarification; preserve unrelated parent criteria.
 ac=next(a for a in parent['acceptanceCriteria'] if a['acId']=='AC-11')
 marker='Уточнення об’єднання21.11.2026: '
 clarification='адміністратор замовлень та керівник призначеної Локації збору (gatheringStorage), відокремленої від замовника, можуть об’єднувати замовлення одного замовника/точки у NEW, В роботі та Готово до доставки; коментарі переносяться. Уточнення23.11.2026: після початку доставки (IN_DELIVERY) об’єднання заборонене. Це право об’єднання не надає всі інші права комплектації. Деталі REQ-ORD-MERGE.'
 text=ac['text'].split(marker)[0].rstrip()
 text+=' '+marker+clarification
 client.request('PUT',PREFIX+'/acceptance-criteria/'+str(ac['id']),dict(text=text))
 runs=import_local_results(client,f['id'],results) if environment=='local' else []
 if environment=='production':
  for rp in results:
   body=json.loads(Path(rp).read_text(encoding='utf-8'));body['featureId']=f['id']
   assert body['environment']=='dev' and all(r['testCaseId'].startswith('TC-ORD-MERGE-') for r in body['results'])
   imported=client.request('POST',PREFIX+'/test-runs/import',body)
   assert imported['matched']==len(body['results']) and not imported['unmatched'] and not imported.get('outOfScope')
   run=client.request('GET',PREFIX+'/test-runs/'+str(imported['runId']))
   assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in body['results']};runs.append(run)
 f=client.request('GET',path);cases=[client.request('GET',PREFIX+'/test-cases/'+c['testId']) for c in data['cases']]
 assert f['documentation']==data['feature']['documentation']
 for key in ('featureId','title','description','module','priority','parentFeatureId'):assert f[key]==data['feature'][key],key
 for actual,expected in zip(cases,data['cases']):
  for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds','preconditions'):assert actual[key]==expected[key],(expected['testId'],key)
  assert actual['automation'] and actual['featureId']==FEATURE and actual['acId']==expected['acKey']
 for criterion in data['acceptanceCriteria']:assert next(a for a in f['acceptanceCriteria'] if a['acId']==criterion['acKey'])['text']==criterion['text']
 p=client.request('GET',PREFIX+'/features/REQ-ORD')
 assert next(a for a in p['acceptanceCriteria'] if a['acId']=='AC-11')['text']==text
 assert {a['acId']:a['text'] for a in p['acceptanceCriteria'] if a['acId']!='AC-11'}=={a['acId']:a['text'] for a in parent['acceptanceCriteria'] if a['acId']!='AC-11'}
 (audit/(environment+'-tcm-verified.json')).write_text(json.dumps(dict(endpoint=client.base_url,feature=f,parent=p,cases=cases,runs=runs,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(environment=environment,feature=f['id'],cases=len(cases),runs=[r['id'] for r in runs],verified=True)))

if __name__=='__main__':
 sys.stdout.reconfigure(encoding='utf-8')
 p=argparse.ArgumentParser(description=__doc__);p.add_argument('--audit',type=Path,required=True);p.add_argument('--environment',choices=['local','production']);p.add_argument('--results',type=Path,nargs='*',default=[])
 args=p.parse_args();a=args.audit.resolve();a.mkdir(parents=True,exist_ok=True);data=payload(a)
 (a/'tcm-pending-payload.json').write_text(json.dumps(data,ensure_ascii=False,indent=2),encoding='utf-8')
 if args.environment:
  cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'));server='tcm-ai' if args.environment=='local' else 'tcm-ai-prod'
  base='http://localhost:18100' if args.environment=='local' else 'http://tcm.local'
  sync(TcmClient(base,cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN']),data,a,args.environment,args.results)
 else:print(json.dumps(dict(feature=FEATURE,cases=len(data['cases']),prepared=True)))
