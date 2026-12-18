"""Idempotent business contract and verified actual execution in both explicit TCM endpoints."""
import argparse
import json
import pathlib
import re
import tomllib
import urllib.parse
import xml.etree.ElementTree as ET
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_battalion_internal_requests import publish

ROOT = pathlib.Path(__file__).resolve().parents[1]
FEATURE = 'REQ-ORD-ROTA'
PREFIX = '/api/ai/projects/1'
AUDIT = ROOT / 'docs/audits/2026-12-18/order-rota-r1'
SPECS = [
 ('TC-ORD-ROTA-API-001','AC-02','allFourRotasPersistForBothBattalions','Усі чотири роти зберігаються для двох батальйонів'),
 ('TC-ORD-ROTA-API-002','AC-03','invalidCreateDoesNotCreateOrders','Невалідна або відсутня рота не створює замовлень'),
 ('TC-ORD-ROTA-API-003','AC-04','editPersistsAndRejectsInvalidRota','Зміна роти зберігається, невалідна зміна відхиляється'),
 ('TC-ORD-ROTA-API-004','AC-05','rotaDoesNotBypassBattalionPermissions','Валідна рота не обходить права батальйону'),
 ('TC-ORD-ROTA-UI-001','AC-01','sameRequiredOptionsForBothBattalions','Однаковий обов’язковий перелік рот для двох батальйонів'),
 ('TC-ORD-ROTA-UI-002','AC-04','uiCreateEditAndReopen','UI створення, зміна роти та повторне відкриття'),
]

def save(name, value):
 AUDIT.mkdir(parents=True, exist_ok=True)
 (AUDIT/(name+'.md')).write_text('# '+name+'\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def sync(client):
 searches={}
 for q in ['Рота','rota','TC-ORD-ROTA']:
  searches[q]=client.request('GET',PREFIX+'/test-cases?q='+urllib.parse.quote(q)+'&limit=100')
 doc=(ROOT/'docs/REQ-ORD-ROTA.md').read_text(encoding='utf-8')
 path=PREFIX+'/features/'+FEATURE
 old=client.get_optional(path)
 payload=dict(featureId=FEATURE,module='ORD',parentFeatureId='REQ-ORD',title='Обов’язкова рота в замовленні батальйону',
  description='Вимога користувача 18.12.2026: обов’язкова Рота, єдиний перелік 1–4 для всіх батальйонів.',documentation=doc,priority='HIGH',status='ACTIVE')
 client.request('PUT' if old else 'POST',path if old else PREFIX+'/features',payload)
 feature=client.request('GET',path)
 acs={a['acId']:a for a in feature.get('acceptanceCriteria',[])}
 for key,text in re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$',doc,re.M):
  current=acs.get(key)
  client.request('PUT' if current else 'POST',PREFIX+'/acceptance-criteria'+('/'+str(current['id']) if current else ''),dict(featureId=FEATURE,acKey=key,text=text))
 feature=client.request('GET',path)
 acs={a['acId']:a for a in feature['acceptanceCriteria']}
 cases=[]
 for tid,ac,method,title in SPECS:
  tcpath=PREFIX+'/test-cases/'+tid
  old=client.get_optional(tcpath)
  ui='-UI-' in tid
  description=next(line for line in doc.splitlines() if line.startswith('- **'+tid+' ['))
  body=dict(testId=tid,featureId=FEATURE,acceptanceCriterionId=acs[ac]['id'],title=title,
   description=description+'\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#'+method,
   expectedResult=acs[ac]['text'],status='ACTIVE',priority='HIGH',severity='MAJOR',testType='UI' if ui else 'FUNCTIONAL',
   tags='orders,rota,automated',preconditions='ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.',
   steps=[dict(stepOrder=1,actionText='Створити ізольовані дані через OrderRotaFixture.',expectedText='Усі ID відстежуються.'),
    dict(stepOrder=2,actionText=description,expectedText=acs[ac]['text']),
    dict(stepOrder=3,actionText='Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.',expectedText='Повторний GET підтверджує cleanup.')],
   apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [])
  client.request('PUT' if old else 'POST',tcpath if old else PREFIX+'/test-cases',body)
  checked=client.request('GET',tcpath)
  for field in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']: assert checked[field]==body[field],(tid,field)
  assert checked['featureId']==FEATURE and checked['acId']==ac
  cases.append(checked)
 feature=client.request('GET',path)
 assert feature['documentation']==doc
 assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==dict(re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$',doc,re.M))
 return dict(endpoint=client.base_url,feature=feature,cases=cases,searches=searches,verified=True)

def results(directory):
 tree=ET.parse(directory/'surefire-reports/testng-results.xml').getroot()
 mapping={method:tid for tid,ac,method,title in SPECS}
 items=[]; configurations=[]
 for method in tree.findall('.//test-method'):
  error='\n'.join(''.join(e.itertext()) for e in method.findall('exception'))
  if method.get('is-config')=='true':
   if method.get('status')!='PASS': configurations.append(dict(method=method.get('name'),status=method.get('status'),details=error))
   continue
  if method.get('name') not in mapping: continue
  items.append(dict(testCaseId=mapping[method.get('name')],status='SKIPPED' if method.get('status')=='SKIP' else method.get('status'),
   durationMs=int(method.get('duration-ms','0')),executedAt=method.get('started-at')[:19],errorMessage=error[:10000] or None))
 assert len(items)==len(SPECS), 'Missing actual execution results'
 return items,configurations

if __name__=='__main__':
 parser=argparse.ArgumentParser(); parser.add_argument('--run-dir',type=pathlib.Path); parser.add_argument('--run-id',default='order-rota-dev-20261218-r1'); parser.add_argument('--results-only',action='store_true')
 args=parser.parse_args()
 config=tomllib.loads((pathlib.Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
 failures=[]
 for label,base,server in [('prod','http://tcm.local','tcm-ai-prod'),('stage','http://localhost:18100','tcm-ai')]:
  try:
   client=TcmClient(base,config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
   if not args.results_only:
    contract=sync(client);save(label+'-contract-readback',contract)
    print(label,'contract verified',contract['feature']['id'],len(contract['cases']),flush=True)
   if args.run_dir:
    items,configurations=results(args.run_dir)
    payload=dict(remoteRunId=args.run_id,runName=args.run_id,environment='dev',suite='order-rota',results=items)
    run=publish(client,payload,FEATURE)
    save(label+'-'+args.run_id,dict(payload=payload,verified=run,configurationFailures=configurations))
    print(label,'run verified',run['run']['id'],flush=True)
  except Exception as error:
   save(label+'-error',dict(endpoint=base,error=str(error))); failures.append(label)
   print(label,type(error).__name__,str(error)[:250],flush=True)
 if failures: raise SystemExit(1)
