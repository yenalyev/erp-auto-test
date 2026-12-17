"""Collect generated TestNG/Allure proof without copying session logs or credentials."""
import json
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/write-off-ux-r1'

def attachments(node):
 yield from node.get('attachments',[])
 for step in node.get('steps',[]):yield from attachments(step)

def collect(run):
 directory=ROOT/'target'/run
 xml=directory/'surefire-reports/testng-results.xml'
 if not xml.exists():return None
 tree=ET.parse(xml).getroot()
 destination=AUDIT/run;destination.mkdir(parents=True,exist_ok=True)
 shutil.copy2(xml,destination/'testng-results.xml')
 lines=['# '+run,'','Generated TestNG/Allure proof. ERP dev.','',
        f"Tests: PASS {tree.get('passed')}; FAIL {tree.get('failed')}; SKIP {tree.get('skipped')}.",'',
        '| Class / method | Result | Evidence |','|---|---|---|']
 results={};failures=[]
 for file in (directory/'allure-results').glob('*result.json'):
  data=json.loads(file.read_text(encoding='utf-8'))
  results[data.get('fullName','')]=data
 for cls in tree.findall('.//class'):
  for method in cls.findall('test-method'):
   if method.get('is-config')=='true':continue
   name=method.get('name');data=results.get(cls.get('name')+'.'+name,{})
   links=[]
   for a in attachments(data):
    source=directory/'allure-results'/a['source']
    if source.suffix not in ('.png','.xlsx') or not source.exists():continue
    shutil.copy2(source,destination/source.name)
    links.append('['+a['name'].replace('|','/')+']('+run+'/'+source.name+')')
   lines.append('| '+cls.get('name').rsplit('.',1)[-1]+'#'+name+' | '+method.get('status')+' | '+'; '.join(links)+' |')
   if method.get('status')!='PASS':
    error=method.findtext('exception/message') or 'No exception message'
    failures.extend(['','## '+name,'','```text',error.strip()[:5000],'```',''])
 lines.extend(failures)
 configs=[(m.get('name'),m.get('status')) for m in tree.findall('.//test-method') if m.get('is-config')=='true' and (m.get('status')!='PASS' or m.get('name') in ('cleanup','cleanupExpense','cleanupExportData'))]
 lines.extend(['','## Configuration and cleanup','','```json',json.dumps(configs,ensure_ascii=False,indent=2),'```',''])
 (AUDIT/(run+'-evidence.md')).write_text('\n'.join(lines),encoding='utf-8')
 return dict(run=run,passed=int(tree.get('passed')),failed=int(tree.get('failed')),skipped=int(tree.get('skipped')),configuration=configs)

if __name__=='__main__':
 all_results=[]
 for run in ('write-off-ux-r1','write-off-ux-r2','write-off-ux-r3','write-off-ux-r4','write-off-ux-framework','write-off-ux-framework-final'):
  result=collect(run)
  if result:all_results.append(result)
 (AUDIT/'results.md').write_text('# Actual execution totals\n\n```json\n'+json.dumps(all_results,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 print(json.dumps(all_results))
