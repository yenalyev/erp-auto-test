"""Preserve actual PERSONAL test, cleanup and screenshot evidence; prepare TCM payload."""
import argparse,collections,json,shutil,xml.etree.ElementTree as ET
from datetime import datetime
from pathlib import Path
import sync_tcm_personal_provider as contract
ROOT=Path(__file__).resolve().parents[1]
def collect(attempt,suite='equipment-provider'):
 run=ROOT/'target'/attempt;source=run/'allure-results';audit=contract.AUDIT
 dest=audit/attempt;dest.mkdir(parents=True,exist_ok=True)
 xml=run/'surefire-reports/testng-results.xml';root=ET.parse(xml).getroot()
 containers=[json.loads(p.read_text(encoding='utf-8')) for p in source.glob('*-container.json')]
 mapping={s[3]:'TC-EQU-PERSONAL-'+s[0] for s in contract.SPECS};records=[];details=[]
 for path in source.glob('*-result.json'):
  result=json.loads(path.read_text(encoding='utf-8'));method=result.get('fullName','').split('.')[-1]
  if method not in mapping:continue
  tid=mapping[method];status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}[result['status']]
  message=result.get('statusDetails',{}).get('message','');evidence=[];afters=[]
  def walk(item):
   for attachment in item.get('attachments',[]):
    original=source/attachment['source'];label=attachment['name'];kind=attachment.get('type','')
    if not original.exists():continue
    if kind=='image/png':
     target=dest/original.name;shutil.copy2(original,target)
    elif label.startswith(('Kit receipt','Personal ','Cleanup','Supplier flow cleanup','Equipment receipt',
                            'EQUIPMENT_GET_BY_ID','EQUIPMENT_KIT_GET_BY_ID','KIT_SPECIFICATION_VERSION',
                            'KIT_SPECIFICATION_ARCHIVE','Equipment model catalogue readback','EQUIPMENT_MODEL_ARCHIVE')):
     target=dest/(original.stem+'.md');target.write_text('# '+label+'\n\n```\n'+original.read_text(encoding='utf-8',errors='replace')+'\n```\n',encoding='utf-8')
    else:continue
    evidence.append((label,f'{attempt}/{target.name}'))
   for step in item.get('steps',[]):walk(step)
  walk(result)
  for container in containers:
   if result['uuid'] in container.get('children',[]):
    for after in container.get('afters',[]):
     afters.append({key:after.get(key) for key in ['name','status','statusDetails']});walk(after)
  records.append(dict(testCaseId=tid,status=status,durationMs=result['stop']-result['start'],
   # This Windows runner uses the verified Europe/Kyiv system timezone;
   # astimezone uses Windows timezone rules without requiring Python tzdata.
   executedAt=datetime.fromtimestamp(result['start']/1000).astimezone().replace(tzinfo=None).isoformat(timespec='seconds'),errorMessage=message[:3500] or None))
  details.append(dict(testId=tid,method=method,status=status,error=message,parameters=result.get('parameters'),afterFixtures=afters,evidence=evidence))
 configs=[dict(name=m.get('name'),status=m.get('status'),error=m.findtext('exception/message','').strip()) for m in root.findall('.//test-method') if m.get('is-config')=='true' and m.get('status')!='PASS']
 # Each TestNG invocation is retained above. TCM has one item per business case:
 # combine DataProvider rows conservatively, with every row's status in errorMessage.
 grouped=collections.defaultdict(list)
 for record in records:grouped[record['testCaseId']].append(record)
 imports=[]
 for tid,rows in grouped.items():
  merged=dict(rows[0]);merged['durationMs']=sum(r['durationMs'] for r in rows)
  merged['status']='FAIL' if any(r['status']=='FAIL' for r in rows) else ('SKIPPED' if any(r['status']=='SKIPPED' for r in rows) else 'PASS')
  merged['errorMessage']='\n'.join(r['errorMessage'] for r in rows if r['errorMessage']) or None
  imports.append(merged)
 assert imports, 'No actual test invocations found; do not create a TCM run'
 run_date=min(record['executedAt'] for record in imports)[:10].replace('-','')
 payload=dict(projectId=1,remoteRunId=attempt+'-'+run_date,runName='Особисте при отриманні — '+attempt,environment='dev',suite=suite,results=imports)
 (run/'tcm-payload.json').write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 content=f'# {attempt} — фактичні результати\n\nTestNG: `{root.attrib}`.\n\nInvocations: `{dict(collections.Counter(r["status"] for r in records))}`; configuration failures: {len(configs)}.\n\n'
 for detail in sorted(details,key=lambda d:d['testId']):
  content+='## '+detail['testId']+' — '+detail['status']+'\n\n`'+detail['method']+'`\n\n'
  if detail['error']:content+='```\n'+detail['error']+'\n```\n\n'
  content+='Cleanup/config fixtures:\n\n```json\n'+json.dumps(detail['afterFixtures'],ensure_ascii=False,indent=2)+'\n```\n\n'
  content+='\n'.join(f'- [{label}]({path})' for label,path in detail['evidence'])+'\n\n'
 content+='## Configuration failures\n\n```json\n'+json.dumps(configs,ensure_ascii=False,indent=2)+'\n```\n'
 content+='\n## TCM import payload\n\n```json\n'+json.dumps(payload,ensure_ascii=False,indent=2)+'\n```\n'
 (audit/f'{attempt}-evidence.md').write_text(content,encoding='utf-8')
 print(json.dumps(dict(attempt=attempt,invocations=dict(collections.Counter(r['status'] for r in records)),cases=len(imports),configurationFailures=len(configs))))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('attempt');p.add_argument('--audit',type=Path);p.add_argument('--suite',default='equipment-provider');a=p.parse_args()
 if a.audit:contract.AUDIT=a.audit.resolve()
 collect(a.attempt,a.suite)
