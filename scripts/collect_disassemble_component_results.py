"""Preserve CPMA-1277 TestNG/Allure evidence and prepare actual TCM import data."""
import json
import argparse
import shutil
from pathlib import Path
from datetime import datetime
import xml.etree.ElementTree as ET
from sync_tcm_disassemble_components import CASES

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--run-id', default='cpma-1277-dev-r1')
parser.add_argument('--framework-run', default='cpma-1277-framework-r1')
parser.add_argument('--out-subdir', default='.')
args = parser.parse_args()
ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / 'docs/audits/2026-12-17/cpma-1277-r1' / args.out_subdir
AUDIT.mkdir(parents=True, exist_ok=True)
BUILD = ROOT / 'target' / args.run_id
results = []
lines = ['# Фактичні результати CPMA-1277, dev', '']
for name, run in [('feature', BUILD), ('framework', ROOT / 'target' / args.framework_run)]:
    report = run / 'surefire-reports/testng-results.xml'
    xml = ET.parse(report).getroot()
    out = AUDIT / name
    out.mkdir(exist_ok=True)
    shutil.copy2(report, out / 'testng-results.xml')
    summary = {key: xml.get(key) for key in ['total', 'passed', 'failed', 'skipped', 'ignored']}
    configs = [(m.get('name'), m.get('status')) for m in xml.findall('.//test-method') if m.get('is-config') == 'true']
    failures = [x for x in configs if x[1] in ('FAIL', 'SKIP')]
    lines += [f'## {name}', '', f'TestNG: `{summary}`. Configuration FAIL/SKIP: `{failures}`.', '']
    if name == 'framework':
        checks = [m for c in xml.findall('.//class') if c.get('name', '').endswith('RegressionSuiteCompletenessTest')
                  for m in c.findall('test-method') if m.get('is-config') != 'true']
        lines += [f'RegressionSuiteCompletenessTest: `{[(m.get("name"), m.get("status")) for m in checks]}`.', '']
        continue
    mapped = {method: 'TC-DIS-COMP-' + suffix for suffix, method, *_ in CASES}
    mapped.update({
        'createDisassembleAdjustsStock': 'TC-DIS-001',
        'deleteDisassembleRestoresInput': 'TC-DIS-002',
        'updateDisassembleAdjustsStock': 'TC-DIS-003',
        'createDisassembleAddsProducedComponent': 'TC-DIS-004',
        'updateDisassembleRecalculatesBothStocks': 'TC-DIS-005',
        'deleteDisassembleReversesBothStocks': 'TC-DIS-006',
        'disassembleDoesNotChangeAnotherLocationStock': 'TC-DIS-007',
    })
    for method in xml.findall('.//test-method'):
        if method.get('is-config') == 'true' or method.get('name') not in mapped:
            continue
        error = (method.findtext('exception/message') or '').strip()
        result = dict(testCaseId=mapped[method.get('name')], status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[method.get('status')],
                      durationMs=int(method.get('duration-ms')), executedAt=method.get('started-at').split(' ')[0].removesuffix('Z'),
                      errorMessage=error or None)
        results.append(result)
        lines += [f'### {result["testCaseId"]}: {result["status"]}', '', method.get('name'), '']
        if error: lines += ['```text', error, '```', '']
    lines += ['## Cleanup', '', f'`{[(n,s) for n,s in configs if n in ("cleanup", "cleanupIsolatedStorage")]}`.', '']
    # Preserve business-response bodies and key invariant attachments, never auth/user requests.
    details = ['# Allure — докази бізнес-операцій', '']
    for path in sorted((run / 'allure-results').glob('*-result.json')):
        item = json.loads(path.read_text(encoding='utf-8'))
        details += ['## ' + item['name'], '', 'Allure status: `' + item['status'] + '`.', '']
        def walk(node):
            for attachment in node.get('attachments', []):
                title = attachment.get('name', '')
                if title in ('Component batch UUIDs', 'Client overlap (monotonic ns)', 'Archived owned location'):
                    content = (run / 'allure-results' / attachment['source']).read_text(encoding='utf-8')
                    details.extend([title + ':', '', '```text', content, '```', ''])
            for step in node.get('steps', []):
                title = step.get('name', '')
                if any(key in title for key in ('/disassemble', '/storage-items/batches', '/storages/inventory')):
                    details.extend(['API step: ' + title + ' — `' + step.get('status', '') + '`', ''])
                    for attachment in step.get('attachments', []):
                        if 'response' in attachment.get('name', '').lower():
                            content = (run / 'allure-results' / attachment['source']).read_text(encoding='utf-8')
                            # Only bodies are useful; session headers are not evidence for this feature.
                            content = content.split('\n\n', 1)[-1]
                            details.extend(['```text', content, '```', ''])
                walk(step)
        walk(item)
    for path in (run / 'allure-results').glob('*-container.json'):
        container = json.loads(path.read_text(encoding='utf-8'))
        for after in container.get('afters', []):
            if after.get('name') in ('cleanup', 'cleanupIsolatedStorage'):
                details += ['## Cleanup', '', 'Status: `' + after['status'] + '`.', '']
                walk(after)
    (AUDIT / 'allure-evidence.md').write_text('\n'.join(details), encoding='utf-8')
assert len(results) in (6, 13)
assert len({r['testCaseId'] for r in results}) == len(results)
(AUDIT / 'results.md').write_text('\n'.join(lines), encoding='utf-8')
payload = dict(remoteRunId=args.run_id.replace('dev-', 'dev-20261217-'), runName='CPMA-1277 — component batches — ' + args.run_id,
               environment='dev', suite='disassemble-component-batches', buildName='Forgejo develop contract 2026-12-17', results=results)
# Machine-readable import payload; the human deliverables remain Markdown.
(AUDIT / 'tcm-import.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
print(json.dumps(results, ensure_ascii=False))
