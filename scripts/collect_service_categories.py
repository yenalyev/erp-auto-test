"""Collect actual TestNG/Allure evidence for CPMA-6637 without copying authentication logs."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path
from collections import Counter
from sync_tcm_service_categories import CASES, REGRESSION, ROOT, AUDIT

def save(name,value):
 (AUDIT/(name+'.md')).write_text('# CPMA-6637 actual execution\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def collect(run):
 directory=ROOT/'target'/run;report=directory/'surefire-reports/testng-results.xml';allure=directory/'allure-results'
 tree=ET.parse(report);ids={**REGRESSION,**{method:'TC-EQU-SCAT-'+suffix for suffix,_,method,_ in CASES},'serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate':'TC-EQU-SCAT-API-007','locationEditorCannotReadServiceCategoryDirectory':'TC-EQU-SCAT-API-005','foreignServiceCannotReadOrMutateCategory':'TC-EQU-SCAT-API-006'};rows=[];configs=[]
 for cls in tree.findall('.//class'):
  for method in cls.findall('./test-method'):
   exception=method.find('exception');message=''.join(exception.itertext()).strip() if exception is not None else None
   record=dict(className=cls.get('name'),method=method.get('name'),status=method.get('status'),durationMs=int(method.get('duration-ms','0')),startedAt=method.get('started-at'),error=message)
   if method.get('is-config')=='true':configs.append(record)
   elif method.get('name') in ids:rows.append(dict(record,testId=ids[method.get('name')]))
   else:rows.append(record)
 artifacts=[]
 def attachments(node):
  for attachment in node.get('attachments',[]):yield attachment
  for step in node.get('steps',[]):yield from attachments(step)
 for path in list(allure.glob('*-result.json'))+list(allure.glob('*-container.json')):
  data=json.loads(path.read_text(encoding='utf-8'))
  nodes=[data]+data.get('befores',[])+data.get('afters',[])
  for node in nodes:
   for attachment in attachments(node):
    name=attachment.get('name','');source=attachment.get('source');mime=attachment.get('type','')
    if not source:continue
    # Copy only screenshots, downloaded workbook, category responses and cleanup evidence.
    allowed=mime=='image/png' or 'CPMA-6637 downloaded Excel' in name or any(x in name for x in ['Service category cleanup','Service request cleanup','Equipment quantity cleanup','Conflicting HTTP intervals','Compatible HTTP intervals','Forbidden category directory','Category assignment','Category create','Category rename','Persisted category and business fields','Workbook headers','Unmark assignment race','Unmark assignment persisted','Role prerequisites','Foreign service cannot categorize','Location head role and grants','Foreign service category access responses','Service category columns and filters','Category count drilldown'])
    allowed=allowed or name=='Permitted category directory read'
    if not allowed:continue
    original=allure/source
    if not original.exists():continue
    dest=AUDIT/'evidence'/run/source;dest.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(original,dest)
    artifacts.append(dict(name=name,path=str(dest.relative_to(ROOT)).replace('\\','/'),type=mime))
 value=dict(run=run,xmlSummary=tree.getroot().attrib,counts=dict(Counter(r['status'] for r in rows)),rows=rows,configurationFailures=[c for c in configs if c['status']!='PASS'],cleanup=[c for c in configs if c['method']=='cleanup'],artifacts=artifacts)
 save(run+'-actual-results',value)
 print(run,value['counts'],'configuration failures',len(value['configurationFailures']),'cleanup hooks',len(value['cleanup']),'artifacts',len(artifacts))

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('run');p.add_argument('--audit-dir');args=p.parse_args()
 if args.audit_dir:AUDIT=ROOT/args.audit_dir;AUDIT.mkdir(parents=True,exist_ok=True)
 collect(args.run)
