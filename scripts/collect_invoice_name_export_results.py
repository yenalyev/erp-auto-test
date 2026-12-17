"""Preserve actual TestNG results, XLSX and screenshot evidence for invoice export runs."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_invoice_name_export import AUDIT, SPECS

def collect(output, run_id, partial=False, method_ids=None, suite='invoice-name-export'):
    root=ET.parse(output/'surefire-reports/testng-results.xml').getroot()
    methods=method_ids or {s[3]:'TC-INVNAME-EXP-'+s[0] for s in SPECS}
    results=[];configs=[]
    for c in root.findall('.//class'):
        for m in c.findall('test-method'):
            if m.get('is-config')=='true':
                configs.append(dict(clazz=c.get('name'),method=m.get('name'),status=m.get('status'),error=(m.findtext('exception/message') or '')[:1500]))
            elif m.get('name') in methods:
                results.append(dict(testCaseId=methods[m.get('name')],status={'SKIP':'SKIPPED'}.get(m.get('status'),m.get('status')),
                    durationMs=int(m.get('duration-ms',0)),errorMessage=(m.findtext('exception/message') or '').strip()[:6000]))
    assert results and len({r['testCaseId'] for r in results})==len(results)
    if not partial: assert len(results)==len(methods),(len(results),len(methods))
    dest=AUDIT/run_id;dest.mkdir(parents=True,exist_ok=True)
    shutil.copy2(output/'surefire-reports/testng-results.xml',dest/'testng-results.xml')
    attachments=[];allure=[]
    def visit(n):
        for a in n.get('attachments',[]):
            src=output/'allure-results'/a['source'];label=a.get('name','')
            if src.suffix in ['.png','.xlsx'] or label.startswith(('Invoice export','Запит експорту','UI receipt export','Cleanup invoice export','Equipment comments cleanup','Owned invoice export data','Retained completed relocation history','Journal IDs','Переміщення ')):
                if src.is_file():
                    # Keep evidence paths below the Windows legacy path limit.
                    name=re.sub(r'[^\w .-]','_',label)[:35]+'-'+src.name
                    if src.suffix == '.txt': name += '.md'
                    shutil.copy2(src,dest/name);attachments.append(dict(label=label,file=(Path(run_id)/name).as_posix()))
        for key in ['steps','befores','afters']:
            for child in n.get(key,[]):visit(child)
    for p in (output/'allure-results').glob('*.json'):
        obj=json.loads(p.read_text(encoding='utf-8'));visit(obj)
        if p.name.endswith('-result.json'):
            def step_summary(n):
                return dict(name=n.get('name'),status=n.get('status'),
                    message=n.get('statusDetails',{}).get('message','')[:1000],steps=[step_summary(s) for s in n.get('steps',[])])
            allure.append(step_summary(obj))
    payload=dict(projectId=1,remoteRunId=run_id,environment='dev',suite=suite,runName='Експорт назв з накладних в Excel — dev',results=results)
    (AUDIT/(run_id+'-tcm-payload.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    details=dict(runId=run_id,counts={s:sum(r['status']==s for r in results) for s in ['PASS','FAIL','SKIPPED']},
        results=results,configurationFailures=[c for c in configs if c['status']!='PASS'],allure=allure,evidence=attachments)
    (AUDIT/(run_id+'-evidence.md')).write_text('# Фактичні результати та докази\n\n```json\n'+json.dumps(details,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(runId=run_id,counts=details['counts'],configurationFailures=len(details['configurationFailures'])),ensure_ascii=False))

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--output',type=Path,required=True);p.add_argument('--run-id',required=True);p.add_argument('--partial',action='store_true');p.add_argument('--audit-dir',type=Path);a=p.parse_args()
    if a.audit_dir: AUDIT=a.audit_dir
    collect(a.output,a.run_id,a.partial)
