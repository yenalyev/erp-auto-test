"""Preserve actual TestNG/Allure evidence and separate feature/regression TCM payloads."""
import argparse
import collections
import json
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCES = ['LowValueWriteOffFormChangesTest', 'LowValueWriteOffTest', 'LowValueWriteOffEditTest']


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--run', type=Path, required=True); p.add_argument('--audit', type=Path, required=True)
    args = p.parse_args(); run = args.run.resolve(); dest = args.audit.resolve()/run.name
    dest.mkdir(parents=True, exist_ok=True)
    tree = ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    ids = {}
    for name in SOURCES:
        source = ROOT/'src/test/java/com/erp/tests/ui'/f'{name}.java'
        for tid, method in re.findall(r'@TestCaseId\("([^"]+)"\).*?public void (\w+)\(', source.read_text(encoding='utf-8'), re.S):
            ids[(name, method)] = tid
    invocations = []; configurations = []
    for cls in tree.findall('.//class'):
        for n in cls.findall('test-method'):
            entry = dict(className=cls.get('name'), method=n.get('name'), status=n.get('status'),
                         durationMs=int(n.get('duration-ms','0')), executedAt=n.get('started-at'),
                         errorMessage=(n.findtext('exception/message') or '').strip()[:6000] or None,
                         parameters=[v.text for v in n.findall('params/param/value')])
            if n.get('is-config')=='true':
                configurations.append(entry); continue
            entry['testCaseId'] = ids[(cls.get('name').split('.')[-1],n.get('name'))]
            invocations.append(entry)
    grouped = collections.defaultdict(list)
    for row in invocations: grouped[row['testCaseId']].append(row)
    cases = []
    for tid, rows in sorted(grouped.items()):
        status = 'FAIL' if any(r['status']=='FAIL' for r in rows) else 'SKIPPED' if any(r['status']=='SKIP' for r in rows) else 'PASS'
        messages = list(dict.fromkeys(r['errorMessage'] for r in rows if r['errorMessage']))
        cases.append(dict(testCaseId=tid, status=status, durationMs=sum(r['durationMs'] for r in rows),
                          executedAt=rows[0]['executedAt'][:19], errorMessage='\n'.join(messages)[:6000] or None))
    configs_failed = [r for r in configurations if r['status']=='FAIL']
    evidence = dest/'evidence'; evidence.mkdir(exist_ok=True)
    attachments = set(); screenshots = []
    def walk(node):
        for a in node.get('attachments',[]):
            attachments.add(a['source'])
            if a.get('type')=='image/png': screenshots.append(dict(name=a['name'],file=a['source']))
        for key in ('steps','befores','afters'):
            for child in node.get(key,[]): walk(child)
    for file in (run/'allure-results').glob('*.json'):
        if not file.name.endswith(('-result.json','-container.json')): continue
        value=json.loads(file.read_text(encoding='utf-8')); walk(value)
        shutil.copyfile(file,evidence/file.name)
    for name in attachments:
        source=run/'allure-results'/name
        if source.exists(): shutil.copyfile(source,evidence/name)
    shutil.copyfile(run/'surefire-reports/testng-results.xml',dest/'testng.xml')
    for manifest in run.glob('low-value-write-off-owned*.json'): shutil.copyfile(manifest,dest/manifest.name)
    data=dict(runDirectory=str(run),executionCounts=dict(collections.Counter(r['status'] for r in invocations)),
              caseCounts=dict(collections.Counter(r['status'] for r in cases)),invocations=invocations,cases=cases,
              configurationFailures=configs_failed,cleanup=[r for r in configurations if r['method'] in ('cleanupFormChanges','cleanup','cleanupEditData')],
              screenshots=screenshots)
    (dest/'results.json').write_text(json.dumps(data,ensure_ascii=False,indent=2),encoding='utf-8')
    for scope, selection in [('feature',[c for c in cases if c['testCaseId'].startswith('TC-MSHP-FORM-')]),
                             ('regression',[c for c in cases if not c['testCaseId'].startswith('TC-MSHP-FORM-')])]:
        body=dict(projectId=1,remoteRunId=run.name+'-'+scope,environment='dev',suite='low-value-write-off-form',
                  runName='МШП — зміни форми — '+scope,results=selection)
        (dest/(scope+'-tcm-import.json')).write_text(json.dumps(body,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(run=run.name,executionCounts=data['executionCounts'],caseCounts=data['caseCounts'],
                         configurationFailures=len(configs_failed),cleanup=[r['status'] for r in data['cleanup']],screenshots=len(screenshots))))


if __name__=='__main__': main()
