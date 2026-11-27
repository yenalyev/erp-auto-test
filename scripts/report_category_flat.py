"""Preserve sanitized TestNG outcomes and selector screenshots/geometry for a run."""
import json
import shutil
import sys
import xml.etree.ElementTree as ET
from pathlib import Path
from collections import Counter

METHODS = dict(zip(('resourcesAreFlat', 'techMapsAreFlat', 'productionIsFlat', 'relocationsAreFlat',
                    'resourceSelection', 'techMapSelection', 'productionSelection', 'relocationSelection'),
                   (f'TC-CAT-FLAT-UI-{i:03d}' for i in range(1, 9))))
ROOT = Path(__file__).resolve().parent.parent

def main():
    run_id = sys.argv[1]
    run = ROOT / 'target' / run_id
    audit = ROOT / 'docs/audits/2026-10-29'
    evidence = audit / f'{run_id}-evidence'
    evidence.mkdir(parents=True, exist_ok=True)
    xml = ET.parse(run / 'surefire-reports/testng-results.xml').getroot()
    tests, configs = [], []
    for method in xml.findall('.//test-method'):
        name = method.get('name')
        item = dict(method=name, status=method.get('status'), durationMs=int(method.get('duration-ms', '0')),
                    startedAt=method.get('started-at'), parameters=[p.text for p in method.findall('./params/param/value')])
        exc = method.find('./exception')
        if exc is not None:
            item['error'] = (exc.findtext('message') or '').strip()[:8000]
        if method.get('is-config') == 'true':
            if item['status'] != 'PASS': configs.append(item)
        else:
            item['testId'] = METHODS.get(name)
            tests.append(item)
    def attachments(node):
        for attachment in node.get('attachments', []): yield attachment
        for step in node.get('steps', []): yield from attachments(step)
    saved = []
    for source in sorted((run / 'allure-results').glob('*.json')):
        if not (source.name.endswith('-result.json') or source.name.endswith('-container.json')): continue
        result = json.loads(source.read_text(encoding='utf-8'))
        for attachment in attachments(result):
            if attachment.get('type') == 'image/png' or 'geometry' in attachment.get('name', '') or 'Flat category' in attachment.get('name', '') or 'Filtered GET' in attachment.get('name', ''):
                file = run / 'allure-results' / attachment['source']
                if file.exists():
                    shutil.copy2(file, evidence / file.name)
                    saved.append(dict(name=attachment['name'], file=file.name, result=result.get('name')))
        for config in result.get('afters', []) + result.get('befores', []):
            for attachment in attachments(config):
                if 'Flat category' in attachment.get('name', ''):
                    file = run / 'allure-results' / attachment['source']
                    if file.exists():
                        shutil.copy2(file, evidence / file.name)
                        saved.append(dict(name=attachment['name'], file=file.name, result=config.get('name')))
    report = dict(runId=run_id, tests=tests, counts=dict(Counter(t['status'] for t in tests)),
                  configurationFailures=configs, evidence=saved)
    path = audit / f'{run_id}-results.json'
    path.write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding='utf-8')
    cases = {}
    for test in tests:
        if test.get('testId'): cases.setdefault(test['testId'], []).append(test)
    if cases:
        results = []
        for test_id, invocations in sorted(cases.items()):
            status = 'FAIL' if any(t['status'] == 'FAIL' for t in invocations) else 'SKIPPED' if any(t['status'] == 'SKIP' for t in invocations) else 'PASS'
            errors = [' / '.join(t['parameters']) + ': ' + t.get('error', '') for t in invocations if t['status'] != 'PASS']
            results.append(dict(testCaseId=test_id, status=status, durationMs=sum(t['durationMs'] for t in invocations),
                                executedAt=invocations[-1]['startedAt'].split(' ')[0],
                                errorMessage=('\n'.join(errors)[:10000] or None)))
        payload = dict(projectId=1, remoteRunId=run_id, runName=run_id, environment='dev', suite='category-filters',
                       buildName='erp-auto-test', results=results)
        (audit / f'{run_id}-tcm-import.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(runId=run_id, counts=report['counts'], configurationFailures=len(configs), evidence=len(saved)), ensure_ascii=False))

if __name__ == '__main__': main()
