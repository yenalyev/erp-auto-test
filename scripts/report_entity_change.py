"""Extract actual TestNG/Allure outcomes, including configuration and cleanup failures."""
import argparse
from collections import Counter
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-11-24/entity-change-20261124-01'


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run',type=Path)
    parser.add_argument('--test-error-ids',default='',help='Actual FAIL cases diagnosed as an agent test error')
    args=parser.parse_args()
    run=args.run.resolve()
    dest=AUDIT/run.name
    dest.mkdir(parents=True,exist_ok=True)
    xml=run/'surefire-reports/testng-results.xml'
    tree=ET.parse(xml)
    ids={}
    for source in [ROOT/'src/test/java/com/erp/tests/functional/change_request/EntityChangeRequestApiTest.java',
                   ROOT/'src/test/java/com/erp/tests/ui/EntityChangeRequestUiTest.java']:
        ids.update({method:tc for tc,method in re.findall(r'@TestCaseId\("([^"]+)"\).*?public void (\w+)\(',source.read_text(encoding='utf-8'),re.S)})
    tests=[]; configs=[]
    for cls in tree.findall('.//class'):
        for method in cls.findall('test-method'):
            row=dict(className=cls.get('name'),method=method.get('name'),status=method.get('status'),
                     durationMs=int(method.get('duration-ms','0')),executedAt=method.get('started-at'),
                     errorMessage=(method.findtext('exception/message') or '').strip()[:8000] or None)
            if method.get('is-config')=='true': configs.append(row)
            elif row['method'] in ids:
                row['testCaseId']=ids[row['method']]; tests.append(row)
    assert tests and len(tests)==len({x['testCaseId'] for x in tests})
    shutil.copyfile(xml,dest/'testng-results.xml')
    failures=[r for r in configs if r['status']=='FAIL']
    cleanup=[r for r in configs if r['method']=='cleanup']
    screenshots=[]; attachments=set()

    def collect(node):
        for item in node.get('attachments',[]):
            attachments.add(item['source'])
            if item.get('type')=='image/png': screenshots.append(dict(name=item['name'],file=item['source']))
        for key in ['steps','befores','afters']:
            for item in node.get(key,[]): collect(item)

    evidence=dest/'allure-results'; evidence.mkdir(exist_ok=True)
    for file in (run/'allure-results').glob('*.json'):
        if file.name.endswith(('-result.json','-container.json')):
            node=json.loads(file.read_text(encoding='utf-8')); collect(node)
            shutil.copyfile(file,evidence/file.name)
    for name in attachments:
        assert Path(name).name==name
        shutil.copyfile(run/'allure-results'/name,evidence/name)
    summary=dict(run=run.name,counts=dict(Counter(r['status'] for r in tests)),tests=tests,
                 configurationFailures=failures,cleanup=cleanup,screenshots=screenshots)
    (dest/'results.json').write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
    imported=[]
    test_error_ids=set(filter(None,args.test_error_ids.split(',')))
    for row in tests:
        status='SKIPPED' if row['status']=='SKIP' else row['status']
        reason=row['errorMessage']
        if row['testCaseId'] in test_error_ids and status=='FAIL':
            reason='TEST ERROR: initial resource approval payload omitted applyImage=false; fixed for the next run. Actual assertion: '+(reason or '')
            row['classification']='TEST_ERROR'
        if status=='SKIPPED' and failures:
            reason=(reason or '')+' Configuration failures: '+'; '.join(f"{r['method']}: {r['errorMessage']}" for r in failures)
        imported.append(dict(testCaseId=row['testCaseId'],status=status,durationMs=row['durationMs'],
                             executedAt=row['executedAt'][:19],errorMessage=reason))
    payload=dict(projectId=1,remoteRunId=run.name,environment='dev',suite='entity-change-requests',
                 runName='Запити на редагування — '+run.name,results=imported)
    (dest/'tcm-import.json').write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    (dest/'results.json').write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(run=run.name,counts=summary['counts'],configurationFailures=len(failures),
                         cleanup=dict(Counter(x['status'] for x in cleanup)),screenshots=len(screenshots))))


if __name__=='__main__': main()
