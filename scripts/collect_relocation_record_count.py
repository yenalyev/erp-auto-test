"""Collect actual journal count executions, cleanup and TCM payload without inventing PASS."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from collections import Counter
from datetime import datetime
from pathlib import Path

parser = argparse.ArgumentParser()
parser.add_argument('--build', required=True, type=Path)
parser.add_argument('--run-id', required=True)
args = parser.parse_args()
root = Path(__file__).resolve().parents[1]
audit = root / 'docs/audits/2026-12-15/relocation-record-count-r1'
build = args.build.resolve()
tree = ET.parse(build / 'surefire-reports/testng-results.xml').getroot()
cls = 'com.erp.tests.ui.RelocationRecordCountUiTest'
methods = [method for c in tree.iter('class') if c.get('name') == cls
           for method in c.findall('test-method') if method.get('is-config') != 'true']
mapping = {'countsMovementsAcrossTabs': '001', 'filtersUpdateCountAndEmptySelectionShowsZero': '002',
           'countCoversAllPagesAndSurvivesReload': '003'}
assert len(methods) == 6, f'Expected 6 real invocations; got {len(methods)}'
configs = [m for m in tree.iter('test-method') if m.get('is-config') == 'true' and m.get('status') != 'PASS']
cleanup = [m for m in tree.iter('test-method') if m.get('name') == 'cleanupCountData']
assert len(cleanup) == 1
allure = []
for path in (build / 'allure-results').glob('*-result.json'):
    item = json.loads(path.read_text(encoding='utf-8'))
    if item.get('fullName', '').startswith(cls + '.'):
        allure.append(item)
assert len(allure) == 6, f'Expected 6 Allure results; got {len(allure)}'
screenshots = []
text_evidence = []
def attachments(node):
    for item in node.get('attachments', []):
        if item.get('name') in ['Owned count fixture', 'Retained immutable filter-test history']:
            text_evidence.append(dict(name=item['name'], content=(build / 'allure-results' / item['source']).read_text(encoding='utf-8')))
        if item.get('type') == 'image/png':
            folder = audit / (args.run_id + '-allure-screenshots')
            folder.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(build / 'allure-results' / item['source'], folder / item['source'])
            screenshots.append(dict(name=item['name'], path=str((folder / item['source']).relative_to(audit))))
    for step in node.get('steps', []): attachments(step)
for item in allure: attachments(item)
for path in (build / 'allure-results').glob('*-container.json'):
    item = json.loads(path.read_text(encoding='utf-8'))
    for node in item.get('befores', []) + item.get('afters', []):
        if node.get('name') in ['baseTestClassSetup', 'cleanupCountData']: attachments(node)
results = []
actual = []
for method, suffix in mapping.items():
    invocations = [m for m in methods if m.get('name') == method]
    statuses = [m.get('status') for m in invocations]
    assert all(x in ['PASS', 'FAIL', 'SKIP'] for x in statuses)
    status = 'FAIL' if 'FAIL' in statuses else 'SKIPPED' if 'SKIP' in statuses else 'PASS'
    errors = [(m.findtext('exception/message') or '').strip() for m in invocations if m.get('status') != 'PASS']
    errors = list(dict.fromkeys(errors))
    results.append(dict(testCaseId='TC-REL-COUNT-UI-' + suffix, status=status,
        durationMs=sum(int(m.get('duration-ms', 0)) for m in invocations),
        executedAt=min(m.get('started-at') for m in invocations)[:19],
        errorMessage='\n'.join(errors)[:16000] or None,
        comment=f'Actual dev invocations: {dict(Counter(statuses))}; cleanup={cleanup[0].get("status")}; evidence docs/audits/2026-12-15/relocation-record-count-r1'))
    actual.extend(dict(name=m.get('name'), status=m.get('status'), parameters=[p.findtext('value') for p in m.findall('params/param')],
                       error=m.findtext('exception/message')) for m in invocations)
summary = dict(environment='dev', endpoint='https://dev.cukerochka.sbs', invocationCounts=dict(Counter(m.get('status') for m in methods)),
    caseCounts=dict(Counter(r['status'] for r in results)), cleanup=cleanup[0].get('status'),
    configurationFailures=[dict(name=m.get('name'), status=m.get('status'), error=m.findtext('exception/message')) for m in configs],
    actual=actual, screenshots=screenshots, textEvidence=text_evidence, results=results)
payload = dict(remoteRunId=args.run_id, runName='Relocation record count dev — ' + args.run_id,
               environment='dev', suite='relocation-record-count', results=results)
(build / 'tcm-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
(audit / (args.run_id + '-results.md')).write_text('# Actual execution\n\n```json\n' + json.dumps(summary, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
shutil.copyfile(build / 'surefire-reports/testng-results.xml', audit / (args.run_id + '-testng-results.xml'))
print(json.dumps({key: summary[key] for key in ['invocationCounts', 'caseCounts', 'cleanup', 'configurationFailures']}))
