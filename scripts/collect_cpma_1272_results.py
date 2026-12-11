"""Collect CPMA-1272 actual TestNG/Allure results, including cleanup, without inventing PASS."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from collections import Counter
from datetime import datetime
from pathlib import Path

p = argparse.ArgumentParser()
p.add_argument('run', choices=['r1', 'r2'])
a = p.parse_args()
root = Path(__file__).resolve().parents[1]
build = root / f'target/cpma-1272-dev-{a.run}'
audit = root / 'docs/audits/2026-12-11/cpma-1272-r1'
xml_path = build / 'surefire-reports/testng-results.xml'
tree = ET.parse(xml_path).getroot()
methods = [m for c in tree.iter('class') if c.get('name') == 'com.erp.tests.ui.ReceivedJournalAppearanceUiTest'
           for m in c.findall('test-method') if m.get('is-config') != 'true']
assert len(methods) == 3
configs = [m for m in tree.iter('test-method') if m.get('is-config') == 'true' and m.get('status') != 'PASS']
results = []
allure_results = []
for file in (build / 'allure-results').glob('*-result.json'):
    d = json.loads(file.read_text(encoding='utf-8'))
    if d.get('fullName', '').startswith('com.erp.tests.ui.ReceivedJournalAppearanceUiTest.'):
        allure_results.append(d)
assert len(allure_results) == 3
for d in allure_results:
    method = next(m for m in methods if d['fullName'].endswith('.' + m.get('name')))
    status = method.get('status')
    assert status in ['PASS', 'FAIL', 'SKIP']
    # TestNG records this run in Europe/Kyiv (EET in December); retain its actual local time.
    assert method.get('started-at').endswith(' EET')
    tid = d['name'].split(']')[0].lstrip('[')
    assert tid.startswith('TC-CPMA-1272-UI-')
    results.append(dict(testCaseId=tid, status={'PASS':'PASS', 'FAIL':'FAIL', 'SKIP':'SKIPPED'}[status],
        durationMs=int(method.get('duration-ms')),
        executedAt=datetime.strptime(method.get('started-at')[:19], '%Y-%m-%dT%H:%M:%S').isoformat(),
        errorMessage=d.get('statusDetails', {}).get('message') or None))
cleanup = [m for m in tree.iter('test-method') if m.get('name') == 'cleanupOwnedData']
assert len(cleanup) == 1
cleanup_evidence = []
def collect_attachments(node):
    for attachment in node.get('attachments', []):
        if attachment.get('name', '').startswith(('Cleanup storage ', 'Cleanup resource ', 'Supplier flow cleanup')):
            cleanup_evidence.append(dict(name=attachment['name'],
                content=(build / 'allure-results' / attachment['source']).read_text(encoding='utf-8')))
    for step in node.get('steps', []):
        collect_attachments(step)
for file in (build / 'allure-results').glob('*-container.json'):
    for after in json.loads(file.read_text(encoding='utf-8')).get('afters', []):
        if after.get('name') == 'cleanupOwnedData':
            collect_attachments(after)
assert cleanup_evidence, 'Cleanup readback attachments are required'
payload = dict(remoteRunId='cpma-1272-dev-20261211-' + a.run, runName='CPMA-1272 dev ' + a.run,
    environment='dev', suite='relocations / cpma-1272', results=sorted(results, key=lambda x:x['testCaseId']))
(build / 'tcm-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
shutil.copyfile(xml_path, audit / (a.run + '-testng-results.xml'))
summary = dict(counts=dict(Counter(x['status'] for x in results)), configurationFailures=[m.attrib for m in configs],
    cleanup=cleanup[0].get('status'), cleanupEvidence=cleanup_evidence, results=payload['results'])
(audit / (a.run + '-results.md')).write_text('# Actual execution ' + a.run + '\n\n```json\n' +
    json.dumps(summary, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
print(json.dumps(dict(run=a.run, counts=summary['counts'], configurationFailures=len(configs), cleanup=summary['cleanup'])))
