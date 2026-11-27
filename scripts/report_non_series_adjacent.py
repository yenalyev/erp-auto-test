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
METHODS = {}
for relative in ['functional/non_series_production/NonSeriesAdjacentApiTest.java','functional/non_series_production/NonSeriesTransferApiTest.java','ui/NonSeriesTransferUiTest.java']:
 source=(ROOT/'src/test/java/com/erp/tests'/relative).read_text(encoding='utf-8')
 for match in re.finditer(r'@TestCaseId\("([^"]+)"\)(.*?)(?:public void|public final void)\s+(\w+)\s*\(',source,re.S):
  METHODS[match[3]]=match[1]

def report(run_id):
 directory=ROOT/'target'/run_id
 source_xml=directory/'surefire-reports/testng-results.xml'
 tree=ET.parse(source_xml).getroot()
 if not any(c.get('name') in METHODS for c in tree.findall('.//test-method')) and (AUDIT/(run_id+'-testng.xml')).exists():
  source_xml=AUDIT/(run_id+'-testng.xml');tree=ET.parse(source_xml).getroot()
 results=[]; configs=[]; evidence=[]
 destination=AUDIT/(run_id+'-evidence')
 destination.mkdir(parents=True,exist_ok=True)
 owned=[]
 for file in (directory/'allure-results').glob('*-attachment.txt'):
  raw=file.read_text(encoding='utf-8',errors='replace')
  if '\n\n' not in raw:continue
  try: data=json.loads(raw.split('\n\n',1)[1])
  except (ValueError,IndexError):continue
  if isinstance(data,dict) and data.get('id') and (str(data.get('product','')).startswith('nsp-transfer-') or str(data.get('name','')).startswith('nsp-transfer-') or 'sender' in data and any(str((data.get(k)or{}).get('name','')).startswith('nsp-transfer-') for k in ['sender','recipient'])):owned.append(data)
 (AUDIT/(run_id+'-owned-responses.json')).write_text(json.dumps(owned,ensure_ascii=False,indent=2),encoding='utf-8')
 for case in tree.findall('.//test-method'):
  if case.get('is-config')=='true':
   if case.get('status')!='PASS':configs.append(dict(method=case.get('name'),status=case.get('status'),message=(case.findtext('exception/message')or'').strip()))
   continue
  method=case.get('name')
  if method not in METHODS:continue
  status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[case.get('status')]
  message=(case.findtext('exception/message')or'').strip()
  # This execution's TestNG clock is EET/EEST (Europe/Kyiv); preserve its local ISO time.
  raw_time=case.get('started-at','')
  assert raw_time.endswith((' EET',' EEST')),raw_time
  executed=datetime.fromisoformat(raw_time.split(' ')[0]).isoformat()
  results.append(dict(testCaseId=METHODS[method],status=status,durationMs=int(case.get('duration-ms','0')),
    executedAt=executed,errorMessage=message[:10000] or None))
 for file in (directory/'allure-results').glob('*-result.json'):
  data=json.loads(file.read_text(encoding='utf-8'))
  if not any(c in data.get('fullName','') for c in ['NonSeriesTransfer','NonSeriesAdjacent']):continue
  def visit(item):
   http_pair=any(a.get('name')=='HTTP Request' and any(path in (directory/'allure-results'/a['source']).read_text(encoding='utf-8',errors='replace') for path in ['/resources-viewer/relocations','/defects','/non-series-production','/batches/inspect']) for a in item.get('attachments',[]))
   for attachment in item.get('attachments',[]):
    name=attachment.get('name','')
    if (http_pair and attachment.get('name') in ['HTTP Request','HTTP Response']) or attachment.get('type')=='image/png' or any(s in name for s in ['Stock snapshot','Concurrent request intervals','NSP transfer cleanup','recovery manifest','Metadata-only','Adjacent concurrent','NSP adjacent','actual export']):
     path=directory/'allure-results'/attachment['source']
     if path.exists():
      shutil.copy2(path,destination/path.name)
      evidence.append(dict(test=data.get('name'),name=name,file=str((destination/path.name).relative_to(AUDIT))))
   for step in item.get('steps',[]):visit(step)
  visit(data)
 # Cleanup belongs to TestNG configuration containers, not test-result JSON.
 for file in (directory/'allure-results').glob('*-container.json'):
  container=json.loads(file.read_text(encoding='utf-8'))
  def cleanup_visit(item):
   for attachment in item.get('attachments',[]):
    if any(term in attachment.get('name','') for term in ['NSP transfer cleanup','NSP adjacent dependency cleanup','recovery manifest']):
     path=directory/'allure-results'/attachment['source']
     if path.exists():
      shutil.copy2(path,destination/path.name)
      evidence.append(dict(test='configuration cleanup',name=attachment['name'],file=str((destination/path.name).relative_to(AUDIT))))
   for child in item.get('steps',[]):cleanup_visit(child)
  for after in container.get('afters',[]):cleanup_visit(after)
 payload=dict(remoteRunId=run_id,runName=run_id,buildName='CPMA-1066',environment='dev',suite='non-series-transfer',featureId=32,results=results)
 (AUDIT/(run_id+'-tcm-import.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 if source_xml.resolve()!=(AUDIT/(run_id+'-testng.xml')).resolve():shutil.copy2(source_xml,AUDIT/(run_id+'-testng.xml'))
 summary=dict(runId=run_id,counts={s:sum(r['status']==s for r in results) for s in ['PASS','FAIL','SKIPPED']},
  configurationFailures=configs,results=results,evidence=evidence)
 (AUDIT/(run_id+'-results.json')).write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(runId=run_id,counts=summary['counts'],configurationFailures=len(configs),evidence=len(evidence)),ensure_ascii=True))
 return summary

if __name__=='__main__':
 parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('run_ids',nargs='+');args=parser.parse_args()
 for run in args.run_ids:report(run)
