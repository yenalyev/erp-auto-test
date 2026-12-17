"""Collect actual TestNG/Allure outcomes, screenshots, race and cleanup evidence; prepare TCM payload."""
import argparse,collections,json,re,shutil,xml.etree.ElementTree as ET
from datetime import datetime,timedelta,timezone
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-15/receipt-documents-01'
def classify_legacy_environment(test_id,status,message,run_id):
 missing_precondition='An actual pre-V251 file must be available for the UI migration check' in message
 initial_missing=run_id=='receipt-documents-dev-01' and '404' in message
 if test_id=='TC-REL-DOCS-UI-010' and status=='FAIL' and (missing_precondition or initial_missing):
  return 'BLOCKED',('ENVIRONMENT BLOCKED: користувач підтвердив 2026-12-16, що dev оновлюється копією бази без перенесення файлів. Відсутній доступний історичний файл — передумова AC-08. Це не дефект продукту. Початковий TestNG/Allure FAIL збережено у сирих результатах.\n'+message)
 return status,message
def collect(run_id,case_prefix='TC-REL-DOCS-',suite='receipt-documents'):
 run=ROOT/'target'/run_id;source=run/'allure-results'
 root=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
 dest=AUDIT/run_id;dest.mkdir(parents=True,exist_ok=True)
 records=[];details=[];fixtures=[]
 def evidence(item):
  links=[]
  for attachment in item.get('attachments',[]):
   original=source/attachment['source'];label=attachment['name']
   if not original.exists():continue
   if attachment.get('type')=='image/png':
    target=dest/original.name;shutil.copy2(original,target)
   elif label.startswith(('Receipt','Historical receipt','Persisted race','Owned receipt','Cleanup','Expense')):
    target=dest/(original.stem+'.md')
    target.write_text('# '+label+'\n\n```\n'+original.read_text(encoding='utf-8',errors='replace')+'\n```\n',encoding='utf-8')
   else:continue
   links.append(f'[{label}]({run_id}/{target.name})')
  for step in item.get('steps',[]):links.extend(evidence(step))
  return links
 for path in source.glob('*-result.json'):
  result=json.loads(path.read_text(encoding='utf-8'));match=re.search(r'\[(TC-[^\]]+)\]',result.get('name',''))
  if not match or not match[1].startswith(case_prefix):continue
  tid=match[1];status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}[result['status']]
  message=result.get('statusDetails',{}).get('message','')
  if run_id=='receipt-documents-dev-01' and 'same order' in message:
   message='TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.\n'+message
  if run_id in ['receipt-documents-dev-01','receipt-documents-corrected-02'] and tid in ['TC-REL-DOCS-UI-005','TC-REL-DOCS-UI-009'] and status=='FAIL':
   message='TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\n'+message
  if run_id in ['receipt-documents-dev-01','receipt-documents-corrected-02'] and tid=='TC-REL-DOCS-UI-008' and status=='FAIL':
   message='TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.\n'+message
  status,message=classify_legacy_environment(tid,status,message,run_id)
  records.append(dict(testCaseId=tid,status=status,durationMs=result['stop']-result['start'],
    executedAt=datetime.fromtimestamp(result['start']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),errorMessage=message[:3500] or None))
  details.append(dict(testCaseId=tid,name=result['name'],status=status,rawAllureStatus=result['status'],error=message,
    trace=result.get('statusDetails',{}).get('trace','')[:7000],evidence=evidence(result)))
 for path in source.glob('*-container.json'):
  container=json.loads(path.read_text(encoding='utf-8'))
  for phase in ['befores','afters']:
   for fixture in container.get(phase,[]):
    links=evidence(fixture)
    if links or fixture.get('status') not in ['passed',None]:
     fixtures.append(dict(phase=phase,name=fixture['name'],status=fixture.get('status'),error=fixture.get('statusDetails',{}).get('message'),evidence=links))
 configs=[]
 for method in root.findall('.//test-method'):
  if method.get('is-config')=='true' and method.get('status')!='PASS':
   configs.append(dict(name=method.get('name'),status=method.get('status'),error=method.findtext('exception/message','').strip()))
 counts=dict(collections.Counter(r['status'] for r in records))
 payload=dict(projectId=1,remoteRunId=run_id,runName=run_id,environment='dev',suite=suite,results=records)
 tmp=ROOT/'.tmp';tmp.mkdir(exist_ok=True);payload_path=tmp/(run_id+'-tcm-payload.json')
 payload_path.write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 output=f'# {run_id} — фактичне виконання\n\nTestNG: `{root.attrib}`. Cases: `{counts}`. Configuration failures: {len(configs)}.\n\n'
 for item in sorted(details,key=lambda x:x['testCaseId']):
  output+=f"## {item['testCaseId']} — {item['status']}\n\n{item['name']}\n\n"
  if item['error']:output+='```\n'+item['error']+'\n```\n\n'
  output+='\n'.join('- '+link for link in item['evidence'])+'\n\n'
 output+='## Cleanup та конфігурації\n\n'
 for item in fixtures:
  output+=f"{item['phase']} / {item['name']}: **{item['status']}**\n\n"
  output+='\n'.join('- '+link for link in item['evidence'])+'\n\n'
 output+='```json\n'+json.dumps(dict(testng=root.attrib,counts=counts,configurationFailures=configs,tests=details,fixtures=fixtures),ensure_ascii=False,indent=2)+'\n```\n'
 (AUDIT/(run_id+'-evidence.md')).write_text(output,encoding='utf-8')
 print(json.dumps(dict(runId=run_id,counts=counts,configurationFailures=len(configs),payload=str(payload_path))),flush=True)
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('run_id');p.add_argument('--case-prefix',default='TC-REL-DOCS-');p.add_argument('--suite',default='receipt-documents');a=p.parse_args();collect(a.run_id,a.case_prefix,a.suite)
