"""Adjacent NSP TCM payload and local sync; production uses MCP."""
import argparse, json, re, tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_production_location_column import import_local_results
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-29'
SPECS=[
 ('001','AC-14','Складський брак NSP: редагування й скасування'),
 ('002','AC-14','Брак після приймання: списання й відновлення'),
 ('003','AC-14','Брак переміщення можливий лише після приймання'),
 ('004','AC-14','Інша партія не компенсує витрату доставленої'),
 ('005','AC-15','Правка видачі 6→4→7 з точним UUID'),
 ('006','AC-15','Змішані рядки й заміна партії у видачі'),
 ('007','AC-15','Перенаправлення й захист завершеної видачі'),
 ('008','AC-16','Застаріла інвентаризація після видачі NSP'),
 ('009','AC-16','Застаріле видалення рядка після приймання NSP'),
 ('010','AC-15','Конкурентні брак і видача не витрачають результат двічі'),
 ('011','AC-15','Конкурентні правка й приймання зберігають баланс'),
 ('012','AC-17','Інспектор NSP: виробництво, сировина, рух і залишки'),
 ('013','AC-18','Зміна опису після часткового переміщення дозволена'),
 ('014','AC-18','Зміна опису після браку дозволена'),
 ('015','AC-19','Вкладене несерійне виробництво й фактичний рецепт'),
 ('016','AC-20','Серійні техкарти й замовлення відхиляють NSP'),
 ('017','AC-20','Regular/nonSeries/both у каталозі й autocomplete'),
 ('018','AC-17','Різні рецепти партій не змішуються у viewer'),
 ('019','AC-09','Excel після руху зберігає output/usage без статусу'),
 ('020','AC-10','Обмежений scope: продукт доступний виробнику й отримувачу')]

def payload():
 data=json.loads((AUDIT/'nsp-adjacent-contract.json').read_text(encoding='utf-8'))
 source=(ROOT/'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesAdjacentApiTest.java').read_text(encoding='utf-8')
 matches={m[1]:(m[2],m[3]) for m in re.finditer(r'@TestCaseId\("(TC-NSP-ADJ-API-\d+)"\)\s*@Description\("(.*?)"\)\s*public void (\w+)\(',source,re.S)}
 cases=[]
 for suffix,ac,title in SPECS:
  tid='TC-NSP-ADJ-API-'+suffix
  description,method=matches[tid]
  cases.append(dict(testId=tid,featureId='REQ-NON-SER-MAN',acKey=ac,title=title,
   description='src/test/java/com/erp/tests/functional/non_series_production/NonSeriesAdjacentApiTest.java#'+method+'\n'+description,
   expectedResult=description,preconditions='ERP dev. ADMIN, власні динамічні A/B/C, raw100→80, справжній NSP10 з UUID. ID локацій беруться з відповідей API підготовки.',
   testData='Маркер nsp-transfer-UUID; tracking усіх успіхів; cleanup write-off→defect→reverse transfer→production→receipt→archive із GET.',
   priority='HIGH',severity='MAJOR',status='ACTIVE',testType='FUNCTIONAL',tags='non-series,adjacent,CPMA-1066,automated,dev',
   apiAutomationIds=[tid],uiAutomationIds=[],steps=[dict(stepOrder=1,actionText=description,expectedText=description)]))
 ui=(ROOT/'src/test/java/com/erp/tests/ui/NonSeriesTransferUiTest.java').read_text(encoding='utf-8')
 for m in re.finditer(r'@TestCaseId\("(TC-NSP-ADJ-UI-\d+)"\)\s*@Description\("(.*?)"\)\s*public void (\w+)\(',ui,re.S):
  tid,description,method=m.groups()
  ac='AC-15' if tid.endswith('001') else 'AC-14' if tid.endswith('002') else 'AC-17'
  title={'001':'UI: редагування видачі зі збереженням партії несерійного виробу','002':'UI: брак отриманого NSP з партією','003':'UI: інспектор несерійного виробництва'}[tid[-3:]]
  cases.append(dict(testId=tid,featureId='REQ-NON-SER-MAN',acKey=ac,title=title,
   description='src/test/java/com/erp/tests/ui/NonSeriesTransferUiTest.java#'+method+'\n'+description,
   expectedResult=description,preconditions='ERP dev, ADMIN, власні A/B/C, справжній NSP10. API готує дані, предмет перевірки виконано UI.',
   testData='Маркер nsp-transfer-UUID; key screenshots Allure; dependency-ordered cleanup.',priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI',
   tags='non-series,adjacent,CPMA-1066,automated,dev',apiAutomationIds=[],uiAutomationIds=[tid],steps=[dict(stepOrder=1,actionText=description,expectedText=description)]))
 data['cases']=cases
 return data

def local(result_paths):
 cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
 client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
 data=payload();path='/api/ai/projects/1/features/REQ-NON-SER-MAN'
 old=client.request('GET',path)
 client.request('PUT',path,dict(documentation=data['feature']['documentation']))
 for ac in data['acceptanceCriteria']:
  existing=next((x for x in old['acceptanceCriteria'] if x['acId']==ac['acKey']),None)
  if existing:client.request('PUT','/api/ai/projects/1/acceptance-criteria/'+str(existing['id']),dict(text=ac['text']))
  else:client.request('POST','/api/ai/projects/1/acceptance-criteria',dict(featureId='REQ-NON-SER-MAN',**ac))
 cases=[]
 for case in data['cases']:
  cp='/api/ai/projects/1/test-cases/'+case['testId'];existing=client.get_optional(cp)
  client.request('PUT' if existing else 'POST',cp if existing else '/api/ai/projects/1/test-cases',case)
  actual=client.request('GET',cp)
  for key in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']:assert actual[key]==case[key],(case['testId'],key)
  cases.append(actual)
 feature=client.request('GET',path);assert feature['documentation']==data['feature']['documentation']
 runs=import_local_results(client,feature['id'],result_paths)
 expected_latest={}
 for path in result_paths:
  for row in json.loads(Path(path).read_text(encoding='utf-8'))['results']:expected_latest[row['testCaseId']]=row['status']
 latest=[]
 for tid,status in expected_latest.items():
  actual=client.request('GET','/api/ai/projects/1/test-cases/'+tid)
  assert actual['executionStatus']==status,(tid,actual['executionStatus'],status)
  latest.append(actual)
 (AUDIT/'nsp-adjacent-local-tcm.json').write_text(json.dumps(dict(endpoint=client.base_url,feature=feature,cases=cases,latestCases=latest,runs=runs,verified=True),ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(endpoint=client.base_url,cases=len(cases),runs=[x['id'] for x in runs],readbackVerified=True)))

if __name__=='__main__':
 parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('--payload',action='store_true');parser.add_argument('--local',action='store_true');parser.add_argument('--results',nargs='*',default=[])
 args=parser.parse_args()
 if args.payload:print(json.dumps(payload(),ensure_ascii=False))
 if args.local:local(args.results)
