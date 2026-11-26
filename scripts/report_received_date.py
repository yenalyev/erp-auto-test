"""Preserve actual TestNG results, selected evidence and idempotent TCM import payload."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from datetime import datetime
from pathlib import Path
from zoneinfo import ZoneInfo

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'
METHODS = {'tsukRecipientCanAlwaysAcceptOldRelocation': 'TC-REL-DATE-017'}
for relative in ['functional/relocation/RelocationReceivedDateTest.java','ui/RelocationReceivedDateUiTest.java']:
 source=(ROOT/'src/test/java/com/erp/tests'/relative).read_text(encoding='utf-8')
 for match in re.finditer(r'@TestCaseId\("([^"]+)"\)(.*?)(?:public void|public final void)\s+(\w+)\s*\(',source,re.S):
  METHODS[match[3]]=match[1]

def report(run_id):
 directory=ROOT/'target'/run_id
 tree=ET.parse(directory/'surefire-reports/testng-results.xml').getroot()
 results=[]; configs=[]; evidence=[]
 destination=AUDIT/(run_id+'-evidence')
 destination.mkdir(parents=True,exist_ok=True)
 owned=[]
 for file in (directory/'allure-results').glob('*-attachment.txt'):
  raw=file.read_text(encoding='utf-8',errors='replace')
  if '\n\n' not in raw:continue
  try: data=json.loads(raw.split('\n\n',1)[1])
  except (ValueError,IndexError):continue
  if isinstance(data,dict) and data.get('id') and (str(data.get('product','')).startswith('receipt-') or str(data.get('name','')).startswith('receipt-') or 'sender' in data and any(str((data.get(k)or{}).get('name','')).startswith('receipt-') for k in ['sender','recipient'])):owned.append(data)
 (AUDIT/(run_id+'-owned-responses.json')).write_text(json.dumps(owned,ensure_ascii=False,indent=2),encoding='utf-8')
 for case in tree.findall('.//test-method'):
  if case.get('is-config')=='true':
   if case.get('status')!='PASS':configs.append(dict(method=case.get('name'),status=case.get('status'),message=(case.findtext('exception/message')or'').strip()))
   continue
  method=case.get('name')
  if method not in METHODS:continue
  status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[case.get('status')]
  message=(case.findtext('exception/message')or'').strip()
  executed=case.get('started-at','')
  try:
   if executed.endswith(' EET') or executed.endswith(' EEST'):
    executed=datetime.strptime(executed.rsplit(' ',1)[0], '%Y-%m-%dT%H:%M:%S').isoformat()
   else: executed=datetime.fromisoformat(executed.replace('Z','+00:00')).astimezone(ZoneInfo('Europe/Kyiv')).replace(tzinfo=None).isoformat()
  except ValueError:executed=None
  results.append(dict(testCaseId=METHODS[method],status=status,durationMs=int(case.get('duration-ms','0')),
    executedAt=executed,errorMessage=message[:10000] or None))
 for file in (directory/'allure-results').glob('*-result.json'):
  data=json.loads(file.read_text(encoding='utf-8'))
  if not any(name in data.get('fullName','') for name in ['RelocationReceivedDate','RelocationOneDayLimitTest']):continue
  def visit(item):
   for attachment in item.get('attachments',[]):
    name=attachment.get('name','')
    if attachment.get('type')=='image/png' or any(s in name for s in ['Stock snapshot','Concurrent request intervals','Receipt cleanup','Owned receipt']):
     path=directory/'allure-results'/attachment['source']
     if path.exists():
      shutil.copy2(path,destination/path.name)
      evidence.append(dict(test=data.get('name'),name=name,file=str((destination/path.name).relative_to(AUDIT))))
   for step in item.get('steps',[]):visit(step)
  visit(data)
 payload=dict(remoteRunId=run_id,runName=run_id,buildName='Current receipt without modal; Java21 Chrome',environment='dev',suite='received-date',featureId=127,results=results)
 (AUDIT/(run_id+'-tcm-import.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 shutil.copy2(directory/'surefire-reports/testng-results.xml',AUDIT/(run_id+'-testng.xml'))
 summary=dict(runId=run_id,counts={s:sum(r['status']==s for r in results) for s in ['PASS','FAIL','SKIPPED']},
  configurationFailures=configs,results=results,evidence=evidence)
 (AUDIT/(run_id+'-results.json')).write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(runId=run_id,counts=summary['counts'],configurationFailures=len(configs),evidence=len(evidence)),ensure_ascii=True))
 return summary

if __name__=='__main__':
 parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('run_ids',nargs='+');args=parser.parse_args()
 for run in args.run_ids:report(run)
