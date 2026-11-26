"""Preserve actual TestNG/Allure evidence and create an import payload for one NSP execution."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]


def attachments(node):
    yield from node.get('attachments', [])
    for step in node.get('steps', []):
        yield from attachments(step)


def report(run, audit, expected_tests):
    run = ROOT / run
    tree = ET.parse(run / 'surefire-reports/testng-results.xml').getroot()
    results, configs = [], []
    names = {}
    for source in (ROOT / 'src/test/java/com/erp/tests/functional/non_series_production').glob('*.java'):
        for match in re.finditer(r'@TestCaseId\("(TC-[^"]+)"\)\s*@Description\(".*?"\)\s*public void (\w+)\(', source.read_text(encoding='utf-8'), re.S):
            names[match[2]] = match[1]
    for method in tree.findall('.//test-method'):
        status = method.get('status')
        if method.get('is-config') == 'true':
            configs.append(dict(method=method.get('name'), status=status,
                                errorMessage=method.findtext('exception/message')))
            continue
        tid = names.get(method.get('name'))
        assert tid, method.attrib
        results.append(dict(testCaseId=tid, status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[status],
            durationMs=int(method.get('duration-ms')), executedAt=method.get('started-at').split(' ')[0],
            errorMessage=(method.findtext('exception/message') or '').strip() or None))
    assert len(results) == expected_tests, results
    payload = dict(remoteRunId=run.name, runName=run.name, environment='dev', suite='non-series-transfer',
                   buildName='NSP description AC-18', results=results)
    (audit / (run.name + '-tcm-import.json')).write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    summary = dict(run=run.name, counts=dict(Counter(r['status'] for r in results)),
                   testngSummary=tree.attrib, configurationFailures=[c for c in configs if c['status'] != 'PASS'],
                   cleanupMethods=[c for c in configs if c['method'].startswith('cleanup')], results=results)
    shutil.copy2(run / 'surefire-reports/testng-results.xml', audit / (run.name + '-testng.xml'))
    (audit / (run.name + '-results.json')).write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
    evidence = [f'# Докази {run.name}', '', 'Час результатів — Europe/Kyiv; ERP dev.', '']
    for file in sorted((run / 'allure-results').glob('*-result.json')):
        result = json.loads(file.read_text(encoding='utf-8'))
        evidence += ['## ' + result.get('name', ''), '', 'Статус: ' + result['status'], '']
        if result.get('statusDetails', {}).get('message'):
            evidence += ['```text', result['statusDetails']['message'], '```', '']
        for item in attachments(result):
            if item['name'].startswith(('Description-only', 'Adjacent concurrent', 'Stock snapshot', 'Owned location')):
                evidence += ['### ' + item['name'], '', '```text',
                             (run / 'allure-results' / item['source']).read_text(encoding='utf-8'), '```', '']
    cleanup_attachments = 0
    for file in sorted((run / 'allure-results').glob('*-container.json')):
        container = json.loads(file.read_text(encoding='utf-8'))
        for after in container.get('afters', []):
            for item in attachments(after):
                if item['name'].startswith(('NSP transfer cleanup', 'NSP adjacent dependency cleanup', 'NSP transfer recovery manifest')):
                    evidence += ['## ' + item['name'], '', '```text',
                                 (run / 'allure-results' / item['source']).read_text(encoding='utf-8'), '```', '']
                    cleanup_attachments += 1
    (audit / (run.name + '-evidence.md')).write_text('\n'.join(evidence), encoding='utf-8')
    print(json.dumps(dict(run=run.name, counts=summary['counts'], configurationFailures=summary['configurationFailures'],
                          cleanupMethods=len(summary['cleanupMethods']), cleanupAttachments=cleanup_attachments)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run', required=True)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--expected-tests', type=int, default=8)
    args = parser.parse_args()
    args.audit.mkdir(parents=True, exist_ok=True)
    report(args.run, args.audit, args.expected_tests)
