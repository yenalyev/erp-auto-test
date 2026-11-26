"""Synchronize selective global-plan regeneration contract and actual run history."""
import argparse
import json
import re
import sys
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_production_location_column import import_local_results

ROOT=Path(__file__).resolve().parents[1]
FEATURE='REQ-GP-SELECTIVE'
PREFIX='/api/ai/projects/1'
SPECS=[
 ('API-001','AC-01','unaffectedManualChangesSurviveRecalculationAndReplay','Ручні правки незачепленої локації зберігаються після перерахунку й повтору',
  'Згенерувати GP A/B, змінити B add/remove/amount, оновити карту P S2→3, preview/GET, generate з replay snapshot, повторити generate.',
  'A P10/S30; B T99/V7/M4 без Q, той самий id/опис/період/output; control незмінний; повтор без втрат і дублів.'),
 ('API-002','AC-04','explicitConflictChoiceUpdatesAffectedLocationOnly','Явний вибір нового значення зачіпає тільки потрібний ресурс',
  'A вручну S27; нова карта потребує S30; preview конфлікту, takeGenerated=[{storageId:A,resourceId:S}], GET.',
  'Явно вибране A/S30 застосоване, незачеплена B і control повністю незмінні.'),
 ('API-003','AC-02','staleSnapshotDoesNotDestroyManualPlans','Старий snapshot відхиляється без переформування локальних планів',
  'Після structural version+1 повторити саме збережені старі assignments, без підміни порожніми.',
  'HTTP400, локальні плани й ручні правки незмінні; persisted snapshot ще посилається на стару карту.'),
 ('API-004','AC-05','readerCannotRegeneratePlans','Читач без generate не може перерахувати локальні плани',
  'Динамічний actor з global-plan.read: GET GP, прямий generate; повторний GET локальних планів.',
  'GET200, generate403, локальні плани та ручні правки незмінні; actor прибраний.'),
 ('API-005','AC-06','concurrentUnrelatedManualEditIsPreserved','Паралельна ручна правка B не губиться при перерахунку A',
  'Прогріти auth, barrier: generate та PUT B T101/M8; перевірити client overlap, контрольований409 перечитати й повторити лише відхилений запит.',
  'Обидві логічні зміни збережені: A S30, B T101/V7/M8 без Q з тим самим id, control незмінний.'),
 ('API-006','AC-06','concurrentRegenerationReplayIsIdempotent','Два одночасні перерахунки не дублюють плани і не скидають B',
  'Два generate зі спільного persisted replay через barrier, intervals, контрольований409 після GET повторити один раз.',
  'Фінально одна копія плану на кожній локації, A S30, ручні B/control незмінні, snapshot з новою картою.'),
 ('UI-001','AC-03','previewCancellationPreservesAllManualPlans','Скасування preview не змінює локальні плани',
  'API arrange/mutate; UI re-open GP, reassign нову карту, decompose/distribute, preview, cancel.',
  'Preview видимий, generate POST відсутній; усі локальні плани, ручні правки й persisted snapshot незмінні.'),
 ('UI-002','AC-04','explicitUiChoicePreservesOtherLocations','UI вибір Нове для A/S зберігає ручні правки B',
  'Відкрити wizard після structural edit, перепризначити карту, preview конфлікту S27/30, натиснути Нове й підтвердити реальний POST.',
  'Фактичний takeGenerated містить один вибір A/S; A S30, B add/remove/amount і control незмінні, snapshot з новою картою.'),
]

def payload(audit):
 doc=(ROOT/'docs/REQ-GP-SELECTIVE.md').read_text(encoding='utf-8')
 acs=[]
 for line in doc.splitlines():
  match=re.match(r'- (AC-\d+): (.*)',line)
  if match: acs.append(dict(acKey=match[1],text=match[2]))
 assert len(acs)==6
 cases=[]
 for suffix,ac,method,title,action,expected in SPECS:
  tid='TC-GP-SELECT-'+suffix;ui=suffix.startswith('UI')
  cases.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,description='GlobalPlanSelectiveRegenerationTest#'+method+'; '+audit.relative_to(ROOT).as_posix()+'/report.md',
    expectedResult=expected,preconditions='ERP dev; ADMIN; власні root/A/B/control, ресурси/карти, GP з persisted assignments; B вручну add/remove/amount. Cleanup лише власних ID з GET.',
    priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',
    apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],tags='global-plan,selective,manual-edits,automated,dev',
    steps=[dict(stepOrder=1,actionText=action,expectedText=expected),dict(stepOrder=2,actionText='Cleanup власного GP/планів/карт/ресурсів/локацій; повторні GET.',expectedText='GP404; порожні списки планів власних локацій (GET видаленого плану403/404); техкарти неактивні, ресурси й локації active=false.')]))
 return dict(feature=dict(featureId=FEATURE,parentFeatureId='REQ-GLOBAL-PLAN',module='GLOBAL',title='Глобальний план — перерахунок без втрати ручних локальних правок',description='Вибіркове переформування після зміни техкарти; збереження незачеплених локацій, явний вибір конфлікту та конкурентні правки.',documentation=doc,priority='HIGH'),acceptanceCriteria=acs,cases=cases)

def sync(client,data,audit,environment,results):
 path=PREFIX+'/features/'+FEATURE
 old=client.get_optional(path)
 before=[client.get_optional(PREFIX+'/test-cases/'+c['testId']) for c in data['cases']]
 assert all(c is None or c['featureId']==FEATURE for c in before)
 parent=client.request('GET',PREFIX+'/features/REQ-GLOBAL-PLAN')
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
 # Narrow correction of the older broad replacement statement; other parent criteria stay untouched.
 ac=next(a for a in parent['acceptanceCriteria'] if a['acId']=='AC-GP-16')
 marker='Уточнення20.11.2026: '
 clarification='перерахунок застосовує нову карту, зберігаючи ручні правки незачеплених локацій; користувач обирає область переформування або автоматично оновлюються лише зачеплені. Деталі REQ-GP-SELECTIVE.'
 text=ac['text'].split(marker)[0].rstrip()
 text=re.sub(r'Повторне формування замінює плани локацій і застосовує нову версію карти\.', 'Повторне формування застосовує нову версію карти з вибірковим оновленням локальних планів.',text)
 text+=' '+marker+clarification
 client.request('PUT',PREFIX+'/acceptance-criteria/'+str(ac['id']),dict(text=text))
 runs=import_local_results(client,f['id'],results) if environment=='local' else []
 if environment=='production':
  for rp in results:
   body=json.loads(Path(rp).read_text(encoding='utf-8'));body['featureId']=f['id']
   assert body['environment']=='dev' and all(r['testCaseId'].startswith('TC-GP-SELECT-') for r in body['results'])
   imported=client.request('POST',PREFIX+'/test-runs/import',body)
   assert imported['matched']==len(body['results']) and not imported['unmatched'] and not imported.get('outOfScope')
   run=client.request('GET',PREFIX+'/test-runs/'+str(imported['runId']))
   assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in body['results']};runs.append(run)
 f=client.request('GET',path);cases=[client.request('GET',PREFIX+'/test-cases/'+c['testId']) for c in data['cases']]
 assert f['documentation']==data['feature']['documentation']
 for actual,expected in zip(cases,data['cases']):
  for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds','preconditions'):assert actual[key]==expected[key],(expected['testId'],key)
  assert actual['automation'] and actual['featureId']==FEATURE and actual['acId']==expected['acKey']
 for criterion in data['acceptanceCriteria']:assert next(a for a in f['acceptanceCriteria'] if a['acId']==criterion['acKey'])['text']==criterion['text']
 p=client.request('GET',PREFIX+'/features/REQ-GLOBAL-PLAN')
 assert next(a for a in p['acceptanceCriteria'] if a['acId']=='AC-GP-16')['text']==text
 assert {a['acId']:a['text'] for a in p['acceptanceCriteria'] if a['acId']!='AC-GP-16'}=={a['acId']:a['text'] for a in parent['acceptanceCriteria'] if a['acId']!='AC-GP-16'}
 (audit/(environment+'-tcm-verified.json')).write_text(json.dumps(dict(endpoint=client.base_url,feature=f,parent=p,cases=cases,runs=runs,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(environment=environment,feature=f['id'],cases=len(cases),runs=[r['id'] for r in runs],verified=True)))

if __name__=='__main__':
 sys.stdout.reconfigure(encoding='utf-8')
 p=argparse.ArgumentParser(description=__doc__);p.add_argument('--audit',type=Path,required=True);p.add_argument('--environment',choices=['local','production']);p.add_argument('--results',type=Path,nargs='*',default=[])
 args=p.parse_args();a=args.audit.resolve();a.mkdir(parents=True,exist_ok=True);data=payload(a)
 (a/'tcm-pending-payload.json').write_text(json.dumps(data,ensure_ascii=False,indent=2),encoding='utf-8')
 if args.environment:
  cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'));server='tcm-ai' if args.environment=='local' else 'tcm-ai-prod'
  base='http://localhost:18100' if args.environment=='local' else 'http://tcm.lab'
  sync(TcmClient(base,cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN']),data,a,args.environment,args.results)
 else:print(json.dumps(dict(feature=FEATURE,cases=len(data['cases']),prepared=True)))
