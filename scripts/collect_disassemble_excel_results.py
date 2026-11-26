"""Preserve this execution's TestNG/Allure evidence and build its TCM import payload."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET


def nodes(node):
    yield node
    for key in ('steps', 'befores', 'afters'):
        for child in node.get(key, []):
            yield from nodes(child)


def collect(run_dir, audit, label, remote_id):
    xml_path = run_dir / 'testng/testng-results.xml'
    root = ET.parse(xml_path).getroot()
    target = audit / label
    target.mkdir(parents=True, exist_ok=True)
    shutil.copy2(xml_path, target / 'testng-results.xml')
    shutil.copytree(run_dir / 'allure', target / 'allure', dirs_exist_ok=True)
    results, screenshots, workbooks, cleanups = [], [], [], []
    for path in sorted((target / 'allure').glob('*-result.json')):
        result = json.loads(path.read_text(encoding='utf-8'))
        match = re.search(r'TC-DIS-XLSX-(?:API|UI)-\d+', result['name'])
        if match:
            results.append(dict(testCaseId=match.group(), method=result.get('fullName'),
                status={'passed': 'PASS', 'failed': 'FAIL', 'broken': 'BLOCKED', 'skipped': 'SKIPPED'}[result['status']],
                durationMs=result['stop']-result['start'],
                # This audit is 24 November 2026: Europe/Kyiv is UTC+02:00.
                executedAt=datetime.fromtimestamp(result['start']/1000, timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),
                errorMessage=result.get('statusDetails', {}).get('message'), evidence=f'{label}/allure/{path.name}'))
        for node in nodes(result):
            for attachment in node.get('attachments', []):
                item = dict(test=result['name'], name=attachment['name'], path=f"{label}/allure/{attachment['source']}")
                if attachment['source'].endswith('.png'): screenshots.append(item)
                if attachment['source'].endswith('.xlsx'): workbooks.append(item)
    for path in sorted((target / 'allure').glob('*-container.json')):
        container = json.loads(path.read_text(encoding='utf-8'))
        for node in nodes(container):
            if node.get('name') in ('cleanup', 'cleanupExcelData', 'globalTeardown'):
                cleanups.append(dict(container=f'{label}/allure/{path.name}', name=node['name'],
                    status=node.get('status'), details=node.get('statusDetails'),
                    archivedLocations=[a['source'] for step in nodes(node) for a in step.get('attachments', [])
                        if a['name'] == 'Archived test location']))
    config_failures = []
    for method in root.findall('.//test-method'):
        if method.get('is-config') == 'true' and method.get('status') != 'PASS':
            message = method.find('exception/message')
            config_failures.append(dict(name=method.get('name'), status=method.get('status'),
                message=''.join(message.itertext()).strip() if message is not None else ''))
    assert len(results) == len({r['testCaseId'] for r in results}), 'Repeated result IDs require separate executions'
    summary = dict(testngTotals=root.attrib, counts=dict(Counter(r['status'] for r in results)),
        results=results, configurationFailures=config_failures, cleanup=cleanups,
        screenshots=screenshots, workbooks=workbooks,
        completeness=[m.attrib for c in root.findall('.//class')
            if c.get('name', '').endswith('RegressionSuiteCompletenessTest')
            for m in c.findall('test-method') if m.get('is-config') != 'true'])
    (audit / f'{label}-results.json').write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
    if results:
        payload = dict(remoteRunId=remote_id, runName='Розбір — Excel — dev — ' + remote_id,
            environment='dev', suite='disassemble-excel-export', buildName=remote_id,
            results=[{k:v for k,v in r.items() if k not in ('method', 'evidence')} for r in results])
        (audit / f'{label}-run-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(label=label, totals=root.attrib, counts=summary['counts'],
        configurationFailures=config_failures, cleanup=[{k:v for k,v in c.items() if k in ('name','status')} for c in cleanups],
        completeness=summary['completeness'], screenshots=len(screenshots), workbooks=len(workbooks))))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run-dir', type=Path, required=True)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--label', required=True)
    parser.add_argument('--remote-id', required=True)
    args = parser.parse_args()
    collect(args.run_dir, args.audit, args.label, args.remote_id)
