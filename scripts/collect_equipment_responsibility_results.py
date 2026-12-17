"""Preserve actual feature results, selected HTTP evidence, cleanup and binary UI artifacts in Markdown."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/equipment-responsibility-contract-r2'
ALLOW=('Responsible HTTP','Temporary use HTTP','Return HTTP','Candidates with locations','Filtered assets',
       'Concurrent HTTP intervals','Workbook headers','Equipment quantity cleanup','Service request cleanup',
       'Owned transfer cleanup manifest','Blocked movement','Person creation HTTP','Migration source','test-equipment-responsibility-migration.ps1 output')

def main(run):
 source=ROOT/'target'/run;dest=AUDIT/run;dest.mkdir(parents=True,exist_ok=True)
 root=ET.parse(source/'surefire-reports/testng-results.xml').getroot()
 output={'run':run,'environment':'disposable PostgreSQL / no ERP access' if 'migration' in run else 'ERP dev',
         'summary':root.attrib,'results':[],'configurationFailures':[],'cleanup':[],'evidence':[]}
 for m in root.findall('.//test-method'):
  row={k:m.get(k) for k in ['name','status','duration-ms','started-at','finished-at']}
  if m.find('exception/message') is not None:row['message']=''.join(m.find('exception/message').itertext()).strip()
  if m.get('is-config')=='true':
   if m.get('status')=='FAIL':output['configurationFailures'].append(row)
  else:output['results'].append(row)
 def visit(node):
  if 'cleanup' in node.get('name','').lower() and 'status' in node:
   output['cleanup'].append({k:node.get(k) for k in ['name','status','statusDetails'] if k in node})
  for a in node.get('attachments',[]):
   f=source/'allure-results'/a['source'];name=a.get('name','')
   if not f.exists():continue
   if f.suffix.lower() in ('.png','.xlsx'):
    (dest/'artifacts').mkdir(exist_ok=True);shutil.copyfile(f,dest/'artifacts'/f.name)
    output['evidence'].append({'name':name,'file':'artifacts/'+f.name})
   elif any(name.startswith(prefix) for prefix in ALLOW):
    output['evidence'].append({'name':name,'content':f.read_text(encoding='utf-8',errors='replace')})
  for key in ['steps','befores','afters']:
   for child in node.get(key,[]):visit(child)
 for file in (source/'allure-results').glob('*.json'):
  if file.name.endswith(('-result.json','-container.json')):visit(json.loads(file.read_text(encoding='utf-8')))
 (dest/'evidence.md').write_text('# Фактичні результати та докази\n\n```json\n'+json.dumps(output,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 print(run,output['summary'],'configuration failures:',len(output['configurationFailures']),'cleanup:',len(output['cleanup']))

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('run');main(p.parse_args().run)
