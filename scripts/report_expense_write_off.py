"""Copy actual TestNG/Allure evidence and produce an idempotent stage import payload."""
from collections import Counter
from datetime import datetime
from zoneinfo import ZoneInfo
from pathlib import Path
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_expense_write_off import CASES

def build(run, output, fixture_dir=None):
    output.mkdir(parents=True,exist_ok=True)
    evidence=output/run.name;evidence.mkdir(exist_ok=True)
    xml=run/'surefire-reports/testng-results.xml'
    root=ET.parse(xml).getroot();shutil.copy2(xml,evidence/'testng-results.xml')
    configurations=[]
    methods={method:suffix for suffix,ac,method,title in CASES}
    actual=[]
    for m in root.iter('test-method'):
        status=m.get('status');error=m.find('exception/message')
        message=''.join(error.itertext()).strip() if error is not None else None
        if m.get('is-config')=='true':
            if status=='FAIL':configurations.append(dict(method=m.get('name'),message=message))
            continue
        if m.get('name') not in methods:continue
        actual.append(dict(testCaseId='TC-EXP-'+methods[m.get('name')],status='SKIPPED' if status=='SKIP' else status,
                           durationMs=int(m.get('duration-ms','0')),errorMessage=message,
                           executedAt=m.get('started-at','')[:19]))
    screenshots=[]
    for path in (run/'allure-results').glob('*-result.json'):
        data=json.loads(path.read_text(encoding='utf-8'))
        attachments=[]
        def collect(item):
            attachments.extend(item.get('attachments',[]))
            for step in item.get('steps',[]):collect(step)
        collect(data)
        for a in attachments:
            if a.get('type')=='image/png':
                source=run/'allure-results'/a['source'];shutil.copy2(source,evidence/source.name);screenshots.append(str(evidence/source.name))
            if a.get('name')=='Concurrent client windows':shutil.copy2(run/'allure-results'/a['source'],evidence/a['source'])
    for path in (fixture_dir or run).glob('expense-owned-*.json'):shutil.copy2(path,evidence/path.name)
    workbook=(fixture_dir or run)/'expense-filtered.xlsx'
    if workbook.exists():shutil.copy2(workbook,evidence/workbook.name)
    missing={'TC-EXP-'+x[0] for x in CASES}-{x['testCaseId'] for x in actual}
    summary=dict(environment='dev',baseUrl='https://dev.cukerochka.sbs',backendUrl='https://dev.cukerochka.sbs/server',
                 run=run.name,counts=dict(Counter(x['status'] for x in actual)),configurationFailures=configurations,
                 results=actual,missing=sorted(missing),screenshots=screenshots,
                 tcmImport=dict(projectId=1,remoteRunId=run.name,environment='dev',suite='expense-write-off',
                                runName='Списання витрат — '+run.name,results=actual))
    (output/(run.name+'-results.json')).write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(run=run.name,counts=summary['counts'],configurationFailures=len(configurations),missing=sorted(missing),screenshots=len(screenshots))))
    return summary

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--run',type=Path,required=True);p.add_argument('--output',type=Path,required=True)
    p.add_argument('--fixture-dir',type=Path)
    a=p.parse_args();build(a.run,a.output,a.fixture_dir)
