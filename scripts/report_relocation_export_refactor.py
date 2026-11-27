"""Archive actual TestNG outcomes and file/screenshot evidence for this feature execution."""
import argparse
from collections import Counter
from datetime import datetime, timezone, timedelta
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-27'

def attachments(item):
    yield from item.get('attachments',[])
    for step in item.get('steps',[]): yield from attachments(step)

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('build',type=Path)
    parser.add_argument('--interrupted',action='store_true',help='Archive completed Allure results; mark unstarted cases BLOCKED after verified infrastructure outage')
    args=parser.parse_args()
    build=args.build.resolve()
    tree=None if args.interrupted else ET.parse(build/'surefire-reports/testng-results.xml')
    configs=[]
    raw=[]
    for cls in tree.iter('class') if tree is not None else []:
        for method in cls.findall('test-method'):
            item=dict(className=cls.get('name'),method=method.get('name'),status=method.get('status'),
                message=(method.findtext('exception/message') or '').strip())
            if method.get('is-config')=='true':
                if item['status']!='PASS': configs.append(item)
            else: raw.append(item)
    invocations=[]
    automation_by_method={}
    for source in (ROOT/'src/test/java/com/erp/tests').rglob('*Export*Test.java'):
        content=source.read_text(encoding='utf-8')
        package=re.search(r'^package ([\w.]+);',content,re.M)
        if not package: continue
        for test_id,method in re.findall(r'@TestCaseId\("(TC-REL-[^"]+)"\)(?:(?!@TestCaseId).)*?public void (\w+)\(',content,re.S):
            automation_by_method[package[1]+'.'+source.stem+'.'+method]=test_id
    evidence=AUDIT/(build.name+'-evidence')
    evidence.mkdir(parents=True,exist_ok=True)
    for file in (build/'allure-results').glob('*-result.json'):
        result=json.loads(file.read_text(encoding='utf-8'))
        match=re.search(r'TC-REL-(?:XLS-\d+|COL-(?:API|UI)-\d+)',result.get('name',''))
        test_id=match[0] if match else automation_by_method.get(result.get('fullName'))
        if not test_id: continue
        assert test_id not in {r['testCaseId'] for r in invocations},test_id
        paths=[]
        for attachment in attachments(result):
            if attachment.get('type') in ('image/png','application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'):
                target=evidence/(test_id+'-'+attachment['source'])
                shutil.copyfile(file.parent/attachment['source'],target)
                paths.append(str(target.relative_to(ROOT)))
        utc=datetime.fromtimestamp(result['start']/1000,timezone.utc)
        try:
            from zoneinfo import ZoneInfo
            local=utc.astimezone(ZoneInfo('Europe/Kyiv'))
        except Exception:
            assert utc.date().isoformat()=='2026-10-27'
            local=utc.astimezone(timezone(timedelta(hours=2)))
        invocations.append(dict(testCaseId=test_id,status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED','unknown':'NOT_RUN'}[result['status']],
            durationMs=result['stop']-result['start'],executedAt=local.replace(tzinfo=None).isoformat(timespec='seconds'),
            errorMessage=result.get('statusDetails',{}).get('message'),attachments=paths,fullName=result.get('fullName')))
    results=[]
    for item in invocations:
        row={k:v for k,v in item.items() if k not in ('attachments','fullName')}
        if row['status'] in ('SKIPPED','NOT_RUN') and configs:
            row['status']='BLOCKED'
            row['errorMessage']='Configuration failures: '+json.dumps(configs,ensure_ascii=False)
        results.append(row)
    if args.interrupted:
        reason='Run stopped after dev API returned HTTP 503 no available server during cleanup and OAuth login. Unstarted cases were not executed.'
        configs.append(dict(className='com.erp.tests.functional.analytics.RelocationExportColumnsApiTest',
            method='cleanup',status='INCOMPLETE',message=reason))
        expected=set()
        for document in ('REQ-REL-COL.md','REQ-REL-EXPORT-REFACTOR.md'):
            expected.update(re.findall(r'^### (TC-[A-Z0-9-]+) —', (ROOT/'docs'/document).read_text(encoding='utf-8'),re.M))
        for test_id in sorted(expected-{r['testCaseId'] for r in results}):
            results.append(dict(testCaseId=test_id,status='BLOCKED',errorMessage=reason))
        raw=[dict(testCaseId=r['testCaseId'],status=r['status']) for r in invocations]
    else:
        assert len(raw)==len(invocations),(len(raw),len(invocations))
    report=dict(remoteRunId=build.name,environment='dev',backendUrl='https://dev.cukerochka.sbs/server',
        testngTotals=tree.getroot().attrib if tree is not None else None,interrupted=args.interrupted,rawMethods=raw,configurationFailures=configs,
        rawCounts=dict(Counter(r['status'] for r in raw)),caseCounts=dict(Counter(r['status'] for r in results)),
        invocations=invocations,results=results)
    AUDIT.mkdir(parents=True,exist_ok=True)
    if tree is not None: shutil.copyfile(build/'surefire-reports/testng-results.xml',AUDIT/(build.name+'-testng.xml'))
    output=AUDIT/(build.name+'-results.json')
    output.write_text(json.dumps(report,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    print(json.dumps(dict(rawCounts=report['rawCounts'],caseCounts=report['caseCounts'],configurationFailures=len(configs),output=str(output)),ensure_ascii=False))
