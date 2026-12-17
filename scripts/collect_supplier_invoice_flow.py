"""Collect actual Allure/TestNG results; preserve each execution and prepare TCM import without publishing."""
import argparse,collections,json,re,shutil,xml.etree.ElementTree as ET
from datetime import datetime,timedelta,timezone
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-08/supplier-invoice-flow'
def collect(prefix,run_id,suite,case_prefix='TC-',extra_evidence_prefixes=(),include_fixture_evidence=False):
 source=ROOT/'target'/f'{prefix}-allure';xml=ROOT/'target'/f'{prefix}-surefire/testng-results.xml'
 root=ET.parse(xml).getroot(); records=[]; details=[]
 dest=AUDIT/run_id;dest.mkdir(parents=True,exist_ok=True)
 for path in sorted(source.glob('*-result.json')):
  result=json.loads(path.read_text(encoding='utf-8'));name=result.get('name','')
  match=re.search(r'\[(TC-[^\]]+)\]',name)
  if not match: continue
  tid=match.group(1)
  if not tid.startswith(case_prefix):continue
  status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}.get(result['status'])
  assert status,result['status']
  message=result.get('statusDetails',{}).get('message') or ''
  trace=result.get('statusDetails',{}).get('trace') or ''
  if prefix=='sif-r1' and ('Допустимі формати' in message or 'SupplierInvoiceFlowFixture.category' in trace):
   message='TEST ERROR у первинній підготовці: '+message
  if prefix=='sif-r2' and tid in ['TC-SIF-API-005','TC-SIF-API-007','TC-SIF-API-009'] and status=='FAIL':
   message='TEST ERROR: у match payload пропущено enter=false; виправлено за реальним UI контрактом. '+message
  if prefix=='sif-r3' and tid=='TC-SIF-API-007' and status=='FAIL':
   message='TEST ERROR: receiptCovered є загальним обчисленим покриттям і має змінитися 5→3; стабільні поля match незмінні. '+message
  record=dict(testCaseId=tid,status=status,durationMs=result['stop']-result['start'],
   # This audit is restricted to December 2026: Europe/Kyiv is UTC+02:00.
   executedAt=datetime.fromtimestamp(result['start']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),
   errorMessage=message[:3500] or None)
  records.append(record);links=[];steps=[]
  def walk(item,depth=0):
   for attachment in item.get('attachments',[]):
    original=source/attachment['source']
    if not original.exists():continue
    kind=attachment.get('type','');label=attachment['name']
    if kind=='image/png' or original.suffix in ['.xlsx','.xls']:
     target=dest/original.name;shutil.copy2(original,target);links.append(f'[{label}]({run_id}/{target.name})')
    elif label.startswith(('Cleanup','Supplier flow cleanup','Concurrent invoice','Duplicate creation','Receive resource','Create invoice','SUPPLIER_','Equipment receipt','KIT_')+tuple(extra_evidence_prefixes)):
     target=dest/(original.stem+'.md')
     target.write_text('# '+label+'\n\n```\n'+original.read_text(encoding='utf-8',errors='replace')+'\n```\n',encoding='utf-8');links.append(f'[{label}]({run_id}/{target.name})')
   for step in item.get('steps',[]):
    steps.append(dict(name=step['name'],status=step.get('status')));walk(step,depth+1)
  walk(result)
  if include_fixture_evidence:
   for container_path in source.glob('*-container.json'):
    container=json.loads(container_path.read_text(encoding='utf-8'))
    if result.get('uuid') not in container.get('children',[]): continue
    for fixture in container.get('afters',[]):
     steps.append(dict(name='After fixture: '+fixture['name'],status=fixture.get('status')))
     walk(fixture)
  details.append(dict(testCaseId=tid,name=name,status=status,error=message,trace=trace[:5000],steps=steps,evidence=links))
 configs=[]
 for method in root.findall('.//test-method'):
  if method.get('is-config')=='true' and method.get('status')!='PASS':
   configs.append(dict(name=method.get('name'),status=method.get('status'),error=method.findtext('exception/message','').strip()))
 counts=dict(collections.Counter(r['status'] for r in records))
 payload=dict(projectId=1,remoteRunId=run_id,runName=run_id,environment='dev',suite=suite,results=records)
 payload_path=ROOT/'.tmp'/f'{run_id}-tcm-payload.json';payload_path.write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 output='# '+run_id+' — фактичне виконання\n\n'
 output+=f'TestNG: `{root.attrib}`. Allure test counts: `{counts}`. Configuration failures: {len(configs)}.\n\n'
 for item in details:
  output+=f"## {item['testCaseId']} — {item['status']}\n\n{item['name']}\n\n"
  if item['error']:output+='```\n'+item['error']+'\n```\n\n'
  output+='\n'.join('- '+link for link in item['evidence'])+'\n\n'
 output+='## Деталі та конфігурації\n\n```json\n'+json.dumps(dict(testng=root.attrib,counts=counts,configurationFailures=configs,tests=details),ensure_ascii=False,indent=2)+'\n```\n'
 (AUDIT/f'{run_id}-evidence.md').write_text(output,encoding='utf-8')
 print(json.dumps(dict(runId=run_id,counts=counts,configurationFailures=len(configs),payload=str(payload_path))))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('prefix');p.add_argument('run_id');p.add_argument('--suite',default='supplier-invoices');p.add_argument('--case-prefix',default='TC-');a=p.parse_args();collect(a.prefix,a.run_id,a.suite,a.case_prefix)
