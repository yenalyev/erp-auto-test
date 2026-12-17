"""Preserve actual TestNG results, selected non-secret attachments and screenshots as audit evidence."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/cpma-5879-r1'

def collect(run):
 target=AUDIT/run.name;target.mkdir(parents=True,exist_ok=True)
 root=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
 rows=[]
 for cls in root.findall('.//class'):
  for n in cls.findall('test-method'):
   rows.append(dict(className=cls.get('name'),method=n.get('name'),configuration=n.get('is-config')=='true',
    status=n.get('status'),durationMs=n.get('duration-ms'),startedAt=n.get('started-at'),
    message=n.findtext('exception/message')))
 tests=[r for r in rows if not r['configuration']]
 configs=[r for r in rows if r['configuration']]
 saved=dict(run=run.name,tests=tests,totals={s:sum(r['status']==s for r in tests) for s in ['PASS','FAIL','SKIP']},
  configurationFailures=[r for r in configs if r['status']!='PASS'],cleanup=[r for r in configs if 'cleanup' in r['method'].lower()])
 (target/'results.md').write_text('# '+run.name+'\n\n```json\n'+json.dumps(saved,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 attachments=[]
 def visit(node):
  for a in node.get('attachments',[]):
   source=run/'allure-results'/a['source']
   if not source.exists():continue
   name=a['name']
   if source.suffix=='.png':
    shutil.copy2(source,target/source.name);attachments.append(dict(name=name,file=source.name))
   elif name in ['Filtered stock','Outsider response','UI selected locations response'] or name.startswith('Cleanup '):
    content=source.read_text(encoding='utf-8')
    path=target/(source.name+'.md')
    path.write_text('# '+name+'\n\n```\n'+content+'\n```\n',encoding='utf-8')
    attachments.append(dict(name=name,file=path.name))
  for key in ['steps','befores','afters']:
   for step in node.get(key,[]):visit(step)
 for p in list((run/'allure-results').glob('*-result.json')) + list((run/'allure-results').glob('*-container.json')):
  visit(json.loads(p.read_text(encoding='utf-8')))
 (target/'evidence.md').write_text('# Evidence\n\n'+'\n'.join('- ['+a['name']+']('+a['file']+')' for a in attachments)+'\n',encoding='utf-8')
 print(run.name,saved['totals'],'config failures',len(saved['configurationFailures']),'cleanup',[(r['method'],r['status']) for r in saved['cleanup']])

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('runs',nargs='+',type=Path);args=p.parse_args()
 for run in args.runs:collect(run)
