"""Persist actual TestNG/Allure outcomes and safe provider evidence as Markdown."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from datetime import datetime
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]

def walk(node):
 if isinstance(node,dict):
  yield node
  for value in node.values(): yield from walk(value)
 elif isinstance(node,list):
  for value in node: yield from walk(value)

def collect(reports,allure,audit,run_id,cleanup_file=None):
 audit.mkdir(parents=True,exist_ok=True)
 tree=ET.parse(reports/'testng-results.xml').getroot()
 methods=[]; config=[]
 for cls in tree.iter('class'):
  for m in cls.findall('test-method'):
   item=dict(testClass=cls.get('name'),method=m.get('name'),status=m.get('status'),durationMs=int(m.get('duration-ms','0')),
    error=(m.findtext('exception/message') or '').strip())
   if m.get('is-config')=='true': config.append(item)
   else: methods.append(item)
 results=[];screens=[];proof=[];created={};readback={}
 for f in allure.glob('*.json'):
  r=json.loads(f.read_text(encoding='utf-8'))
  if f.name.endswith('-result.json'):
   ids=[x['value'] for x in r.get('labels',[]) if x.get('name')=='testCaseId']
   match=re.search(r'TC-LOC-PROVIDER-(?:API|UI)-\d{3}',r.get('name',''))
   tc=ids[0] if ids else match.group(0) if match else None
   if tc:
    status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}.get(r.get('status'),'NOT_RUN')
    results.append(dict(testCaseId=tc,status=status,durationMs=r.get('stop',0)-r.get('start',0),
     executedAt=datetime.fromtimestamp(r['start']/1000).isoformat(timespec='seconds'),
     errorMessage=r.get('statusDetails',{}).get('message') or None))
  for node in walk(r):
   name=node.get('name','')
   if name.startswith('API Request: ') and '/api/v1/storages' in name:
    for a in node.get('attachments',[]):
     if a.get('name')!='HTTP Response':continue
     raw=(allure/a['source']).read_text(encoding='utf-8')
     if not raw.startswith('HTTP/1.1 200'):continue
     try: body=json.loads(raw[raw.index('{'):])
     except (ValueError,json.JSONDecodeError):continue
     if not isinstance(body,dict) or not isinstance(body.get('id'),int):continue
     if name.startswith('API Request: POST ') and body.get('name','').startswith('loc-provider-'):
      created[body['id']]=dict(id=body['id'],name=body['name'],creationResponse=a['source'],createdAt=node.get('stop',0))
     elif name.startswith('API Request: GET ') and '{id}' in name:
      old=readback.get(body['id'])
      if old is None or old['readAt']<node.get('stop',0):
       readback[body['id']]=dict(active=body.get('active'),readAt=node.get('stop',0),response=a['source'])
   for a in node.get('attachments',[]):
    name=a.get('name',''); src=allure/a['source']
    if a.get('type')=='image/png' and 'TC-LOC-PROVIDER' in name:
     dest=audit/'screenshots'/a['source'];dest.parent.mkdir(exist_ok=True);shutil.copy2(src,dest)
     screens.append(dict(name=name,path='screenshots/'+dest.name))
    elif name.startswith(('Owned provider locations','Cleanup provider location','Concurrent provider intervals')):
     proof.append(dict(name=name,value=src.read_text(encoding='utf-8')))
 if cleanup_file:
  external=json.loads(cleanup_file.read_text(encoding='utf-8').split('```json\n',1)[1].split('```',1)[0])
  for entry in external:
   if entry['id'] not in created:continue
   assert entry['name']==created[entry['id']]['name']
   readback[entry['id']]=dict(active=entry['active'],readAt=entry['readAt'],response=str(cleanup_file))
 cleanup_readback=[dict(**c,finalRead=readback.get(id)) for id,c in sorted(created.items())]
 assert cleanup_readback and all(x['finalRead'] and x['finalRead']['active'] is False and x['finalRead']['readAt']>=x['createdAt'] for x in cleanup_readback),'Owned location cleanup is not proven'
 summary=dict(testng=tree.attrib,methods=methods,configurationFailures=[x for x in config if x['status']=='FAIL'],
  configurationSkips=[x for x in config if x['status']=='SKIP'],cleanup=[x for x in config if x['method'].startswith('cleanup')],
  allureResults=results,screenshots=screens,proof=proof,ownedLocationCleanup=cleanup_readback)
 (audit/(run_id+'-execution.md')).write_text('# Actual execution evidence\n\n```json\n'+json.dumps(summary,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 (audit/(run_id+'-screenshots.md')).write_text('# UI screenshots\n\n'+'\n\n'.join('## '+s['name']+'\n\n!['+s['name']+']('+s['path']+')' for s in screens),encoding='utf-8')
 assert len({r['testCaseId'] for r in results})==len(results),'Unexpected duplicate results; inspect before publishing'
 payload=dict(remoteRunId=run_id,runName='Location provider — dev '+run_id,environment='dev',suite='location-provider',results=results)
 path=ROOT/'.tmp'/(run_id+'-tcm-payload.json');path.write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(runId=run_id,testng=tree.attrib,configFailures=len(summary['configurationFailures']),configSkips=len(summary['configurationSkips']),results=len(results),screenshots=len(screens),payload=str(path))))

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--reports',type=Path,required=True);p.add_argument('--allure',type=Path,required=True);p.add_argument('--audit',type=Path,required=True);p.add_argument('--run-id',required=True)
 p.add_argument('--cleanup-readback',type=Path)
 a=p.parse_args();collect(a.reports,a.allure,a.audit,a.run_id,a.cleanup_readback)
