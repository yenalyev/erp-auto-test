"""Preserve actual TestNG/Allure results and evidence for one inventory help execution."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--allure', type=Path, required=True)
parser.add_argument('--testng', type=Path, required=True)
parser.add_argument('--output', type=Path, required=True)
parser.add_argument('--remote-run-id', required=True)
args = parser.parse_args()
root = ET.parse(args.testng).getroot()
configs = [dict(name=m.get('name'), status=m.get('status'), message=m.findtext('exception/message'))
           for m in root.iter('test-method') if m.get('is-config') == 'true' and m.get('status') == 'FAIL']
expected = {f'TC-INV-HELP-UI-{n:03}' for n in range(1, 7)}
selected = {}
for path in args.allure.glob('*-result.json'):
    result = json.loads(path.read_text(encoding='utf-8'))
    ids = [l['value'] for l in result.get('labels', []) if l['name'] == 'testCaseId' and l['value'] in expected]
    for test_id in ids:
        assert test_id not in selected, f'Duplicate actual execution {test_id}'
        selected[test_id] = result
assert set(selected) == expected, f'Missing executions: {expected-set(selected)}'
evidence = args.output.parent/(args.output.stem.removesuffix('-results')+'-evidence')
evidence.mkdir(parents=True, exist_ok=True)
shutil.copy2(args.testng, evidence/'testng-results.xml')
results, screenshots = [], []
for test_id, result in sorted(selected.items()):
    status = {'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}[result['status']]
    message = result.get('statusDetails', {}).get('message') if status != 'PASS' else None
    results.append(dict(testCaseId=test_id, status=status, durationMs=result['stop']-result['start'],
        executedAt=datetime.fromtimestamp(result['start']/1000, timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(),
        errorMessage=message[:1800] if message else None))
    shutil.copy2(next(p for p in args.allure.glob('*-result.json') if json.loads(p.read_text(encoding='utf-8')) == result), evidence/f'{test_id}-allure.json')
    def attachments(node):
        yield from node.get('attachments', [])
        for step in node.get('steps', []): yield from attachments(step)
    for n, attachment in enumerate(attachments(result)):
        if attachment.get('type') not in ('image/png', 'text/plain'): continue
        if attachment['type'] == 'text/plain' and 'visible text' not in attachment.get('name', ''): continue
        extension = '.png' if attachment['type'] == 'image/png' else '.txt'
        name = test_id+f'-{n}'+extension
        shutil.copy2(args.allure/attachment['source'], evidence/name)
        if extension == '.png': screenshots.append(dict(testId=test_id,path=str(evidence/name),name=attachment['name']))
report = dict(environment='dev', frontend='https://dev.cukerochka.sbs', backend='https://dev.cukerochka.sbs/server',
    timezone='Europe/Kyiv', utcOffset='+02:00', configurationFailures=configs,
    counts=dict(Counter(r['status'] for r in results)), screenshots=screenshots,
    testngCounts=dict(root.attrib), tcmImport=dict(projectId=1, remoteRunId=args.remote_run_id, environment='dev',
        suite='inventory-request-help',runName='Довідка для інвентаризації / dev',results=results))
report['cleanup'] = [dict(name=m.get('name'), status=m.get('status')) for m in root.iter('test-method')
    if m.get('name') in ('cleanupOwnedLocations', 'verifyIsolation')]
report['ownedLocations'] = []
for path in args.allure.glob('*-container.json'):
    container = json.loads(path.read_text(encoding='utf-8'))
    for fixture in container.get('befores', []):
        for attachment in fixture.get('attachments', []):
            if attachment.get('name') == 'Owned locations':
                report['ownedLocations'].append((args.allure/attachment['source']).read_text(encoding='utf-8'))
args.output.write_text(json.dumps(report, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
print(json.dumps(dict(counts=report['counts'], configurationFailures=len(configs), screenshots=len(screenshots))))
