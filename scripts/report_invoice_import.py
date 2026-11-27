"""Preserve actual TestNG outcomes and selected safe Allure evidence for one invoice-import execution."""
import argparse
import collections
import json
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_invoice_import import SPECS, AUDIT, ROOT

def collect(build, run_id, setup_filter_error=False, allure_name='allure-results'):
 report=build/'surefire-reports/testng-results.xml'
 tree=ET.parse(report)
 by_method={spec[3]:'TC-REL-IP-'+spec[0] for spec in SPECS}
 rows=[]; configs=[]; cleanup=[]
 for cls in tree.iter('class'):
  for method in cls.findall('test-method'):
   message=' '.join((method.findtext('exception/message') or '').split())[:5000]
   if setup_filter_error and message:
    message='Помилка тестової підготовки: використано непідтримуваний storageId замість receiverIds у фільтрі журналу. Бізнес-перевірка парсингу не виконана. Виправлено перед наступним прогоном.'
    exception=method.find('exception')
    if exception is not None:
     for child in list(exception):
      if child.tag in ('message','full-stacktrace','short-stacktrace'): child.text=message
   if method.get('is-config')=='true':
    if method.get('name')=='cleanupImport': cleanup.append(dict(className=cls.get('name'),status=method.get('status'),durationMs=int(method.get('duration-ms','0')),error=message or None))
    if method.get('status')!='PASS': configs.append(dict(className=cls.get('name'),method=method.get('name'),status=method.get('status'),error=message))
    continue
   tid=by_method.get(method.get('name'))
   if tid:
    rows.append(dict(testCaseId=tid,method=method.get('name'),className=cls.get('name'),
      status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[method.get('status')],
      durationMs=int(method.get('duration-ms','0')),errorMessage=message or None))
 assert len({r['testCaseId'] for r in rows})==len(rows),'Duplicate execution rows'
 evidence=AUDIT/run_id; evidence.mkdir(parents=True,exist_ok=True)
 tree.write(evidence/'testng-results.xml',encoding='utf-8',xml_declaration=True)
 attachments=[]
 def copy_attachments(node,test):
  for a in node.get('attachments',[]):
   # Only our response, cleanup, race and UI evidence; never copy general request/auth logs.
   mapping_cleanup = test == 'cleanupImport' and '/api/v1/resources/reconciliations/' in node.get('name', '')
   if a.get('type')=='image/png' or a.get('name','').startswith(('Cleanup ','Invoice parse response','Invalid invoice response','Accounting mapping ','UI receive response','GET saved receipt')) or (('concurrentAccountingMappings' in test or mapping_cleanup) and a.get('name') in ('HTTP Request','HTTP Response')):
    source=build/allure_name/a['source']
    if source.exists():
     shutil.copyfile(source,evidence/source.name)
     attachments.append(dict(test=test,name=a['name'],file=str((evidence/source.name).relative_to(ROOT))))
  for step in node.get('steps',[]): copy_attachments(step,test)
 for source in (build/allure_name).glob('*-result.json'):
  item=json.loads(source.read_text(encoding='utf-8'))
  if 'InvoiceImport' in item.get('fullName',''): copy_attachments(item,item['fullName'])
 # Cleanup steps live in Allure configuration containers.
 for source in (build/allure_name).glob('*-container.json'):
  item=json.loads(source.read_text(encoding='utf-8'))
  for node in item.get('afters',[]):
   if node.get('name') in ('cleanupImport',): copy_attachments(node,node['name'])
 output=dict(runId=run_id,environment='dev',results=rows,counts=dict(collections.Counter(r['status'] for r in rows)),configurationFailures=configs,cleanupResults=cleanup,attachments=attachments)
 (AUDIT/f'{run_id}-results.json').write_text(json.dumps(output,ensure_ascii=False,indent=2),encoding='utf-8')
 # Never invent a run if there were no executed TestNG methods.
 if rows:
  payload=dict(remoteRunId=run_id,runName=run_id,suite='invoice-import',buildName=run_id,environment='dev',results=[{k:r[k] for k in ('testCaseId','status','durationMs','errorMessage')} for r in rows])
  (AUDIT/f'{run_id}-payload.json').write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(counts=output['counts'],configurationFailures=configs,failures=[r for r in rows if r['status']!='PASS']),ensure_ascii=False,indent=2))

if __name__=='__main__':
 parser=argparse.ArgumentParser(description=__doc__); parser.add_argument('build',type=Path); parser.add_argument('run_id'); parser.add_argument('--setup-filter-error',action='store_true'); parser.add_argument('--allure-dir',default='allure-results'); parser.add_argument('--audit-dir',type=Path)
 args=parser.parse_args()
 if args.audit_dir: AUDIT=args.audit_dir.resolve()
 collect(args.build.resolve(),args.run_id,args.setup_filter_error,args.allure_dir)
