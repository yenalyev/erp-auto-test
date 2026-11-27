"""Preserve TestNG/Allure results for the maintained non-series-output suite."""
import argparse
import json
import re
import shutil
from pathlib import Path
from datetime import datetime
import xml.etree.ElementTree as ET

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-29'

def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run',type=Path)
    parser.add_argument('--test-id',action='append')
    parser.add_argument('--audit-date', default='2026-10-29', type=lambda value: datetime.fromisoformat(value).date().isoformat())
    args=parser.parse_args()
    global AUDIT
    AUDIT=ROOT/'docs/audits'/args.audit_date
    AUDIT.mkdir(parents=True,exist_ok=True)
    run=args.run
    root=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    records=[]
    for source in (ROOT/'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesOutputApiTest.java', ROOT/'src/test/java/com/erp/tests/ui/NonSeriesOutputUiTest.java'):
        for testid,method in re.findall(r'@TestCaseId\("([^"]+)"\).*?public void (\w+)\(',source.read_text(encoding='utf-8'),re.S):
            if args.test_id and testid not in args.test_id: continue
            nodes=[n for n in root.findall('.//test-method') if n.get('name')==method and n.get('is-config')!='true']
            assert len(nodes)==1,(testid,method,len(nodes))
            n=nodes[0]
            records.append(dict(testCaseId=testid,status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')],durationMs=int(n.get('duration-ms')),executedAt=datetime.fromisoformat(n.get('started-at')[:19]).isoformat(),errorMessage=(n.findtext('exception/message') or '').strip()[:3500] or None))
    assert len(records)==(len(args.test_id) if args.test_id else 11)
    configs=[dict(name=n.get('name'),message=n.findtext('exception/message')) for n in root.findall('.//test-method') if n.get('is-config')=='true' and n.get('status')=='FAIL']
    evidence=AUDIT/(run.name+'-evidence'); evidence.mkdir(exist_ok=True)
    # Only framework-redacted attachments and screenshots; raw credentials are never copied.
    attachments=[]; cleanup=[]
    def walk(nodes):
        for node in nodes:
            attachments.extend(node.get('attachments',[])); walk(node.get('steps',[]))
    for f in (run/'allure-results').glob('*.json'):
        r=json.loads(f.read_text(encoding='utf-8'))
        if f.name.endswith('-result.json') and 'NonSeriesOutput' in r.get('fullName',''):
            shutil.copyfile(f,evidence/f.name); attachments.extend(r.get('attachments',[])); walk(r.get('steps',[]))
        if f.name.endswith('-container.json'):
            shutil.copyfile(f,evidence/f.name)
            for after in r.get('afters',[]):
                if after.get('name')=='cleanupOutputs': cleanup.append({'status':after.get('status'),'statusDetails':after.get('statusDetails'), 'attachments':after.get('attachments',[])})
            walk(r.get('befores',[])); walk(r.get('afters',[]))
    for a in attachments:
        f=run/'allure-results'/a['source']
        if f.exists(): shutil.copyfile(f,evidence/f.name)
    shutil.copyfile(run/'surefire-reports/testng-results.xml',AUDIT/(run.name+'-testng.xml'))
    payload=dict(projectId=1,featureId=193,remoteRunId=run.name,environment='dev',suite='non-series-output',runName='Несерійне виробництво — залишки / обладнання / без збереження — dev',results=records)
    output=dict(runDirectory=str(run.resolve()),counts={s:sum(r['status']==s for r in records) for s in ('PASS','FAIL','SKIPPED')},configurationFailures=configs,cleanup=cleanup,tcmImport=payload)
    (AUDIT/(run.name+'-results.json')).write_text(json.dumps(output,ensure_ascii=False,indent=2),encoding='utf-8')
    (AUDIT/(run.name+'-tcm-import.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(run=run.name,counts=output['counts'],configFailures=len(configs),cleanup=[c['status'] for c in cleanup])))

if __name__=='__main__': main()
