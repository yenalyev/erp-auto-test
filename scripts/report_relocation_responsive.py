"""Extract actual TestNG results; aggregate parameterized cases without hiding failures."""
import argparse
from collections import Counter
from datetime import datetime
from zoneinfo import ZoneInfo
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET

METHODS = dict(fullTable='001',compactActions='002',combinedRoute='003',routeWithoutNotes='004',
    mobileCards='005',expandedRowPreservesHiddenContentsAndNoteIndicator='006',
    everyInformationColumnCanBeHiddenAndChoiceSurvivesReload='007',actionMenuDismissesAndStaysInsideViewport='008',
    actionsRetainBusinessBehaviour='009',expanderAppearsOnlyForHiddenContent='010',exactModeSwitchWidths='011')

def main():
    parser=argparse.ArgumentParser()
    parser.add_argument('--xml',required=True)
    parser.add_argument('--prefix',required=True)
    parser.add_argument('--remote-run-id',required=True)
    args=parser.parse_args()
    source=Path(args.xml)
    root=ET.parse(source).getroot()
    tests=[]; configurations=[]
    for cls in root.findall('.//class'):
        if not cls.get('name','').endswith('.RelocationResponsiveUiTest'): continue
        for method in cls.findall('test-method'):
            item=dict(method=method.get('name'),status=method.get('status'),
                durationMs=int(method.get('duration-ms','0')),startedAt=method.get('started-at'),
                parameters=[p.findtext('value') for p in method.findall('params/param')],
                error=(method.findtext('exception/message') or '').strip(),
                stack=(method.findtext('exception/full-stacktrace') or '').strip())
            if method.get('is-config')=='true': configurations.append(item)
            elif method.get('name') in METHODS:
                item['testCaseId']='TC-REL-RESP-UI-'+METHODS[method.get('name')]; tests.append(item)
    assert tests, 'No actual feature invocations found'
    grouped={}
    for t in tests: grouped.setdefault(t['testCaseId'],[]).append(t)
    results=[]
    for test_id,items in sorted(grouped.items()):
        status='FAIL' if any(x['status']=='FAIL' for x in items) else 'SKIPPED' if any(x['status']=='SKIP' for x in items) else 'PASS'
        errors=[str(x['parameters'])+': '+x['error'] for x in items if x['status']!='PASS']
        executed_at=min(x['startedAt'] for x in items if x['startedAt']).split(' ')[0]
        results.append(dict(testCaseId=test_id,status=status,durationMs=sum(x['durationMs'] for x in items),executedAt=executed_at,
            errorMessage=('\n\n'.join(errors)[:24000] if errors else None)))
    payload=dict(remoteRunId=args.remote_run_id,environment='dev',suite='relocations / relocation-responsive',
        runName='Адаптивна таблиця Видано/Отримано — dev — '+args.remote_run_id,results=results)
    summary=dict(source=str(source),environment='dev',invocations=dict(Counter(t['status'] for t in tests)),
        cases=dict(Counter(t['status'] for t in results)),configurationFailures=[c for c in configurations if c['status']!='PASS'],
        tests=tests,configurations=configurations)
    prefix=Path(args.prefix); prefix.parent.mkdir(parents=True,exist_ok=True)
    Path(str(prefix)+'-results.json').write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
    Path(str(prefix)+'-tcm-payload.json').write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    shutil.copy2(source,str(prefix)+'-testng.xml')
    print(json.dumps({k:summary[k] for k in ['environment','invocations','cases','configurationFailures']},ensure_ascii=False))

if __name__=='__main__': main()
