"""Archive actual UI execution, screenshots, business evidence and TCM import payload."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--run-id', required=True)
parser.add_argument('--audit', type=Path, required=True)
parser.add_argument('--framework-run')
args = parser.parse_args()
run = Path('target') / args.run_id
out = args.audit
out.mkdir(parents=True, exist_ok=True)
root = ET.parse(run / 'surefire-reports/testng-results.xml').getroot()
shutil.copy2(run / 'surefire-reports/testng-results.xml', out / 'testng-results.xml')
method_ids = {
    'uiCreatesAndReopensSeparateComponentBatches': 'TC-DIS-COMP-UI-001',
    'uiEditKeepsComponentBatchesAndRecalculatesStock': 'TC-DIS-COMP-UI-002',
    'uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing': 'TC-DIS-COMP-UI-003',
}
methods = [m for m in root.findall('.//test-method') if m.get('is-config') != 'true' and m.get('name') in method_ids]
assert methods
configs = [(m.get('name'), m.get('status')) for m in root.findall('.//test-method') if m.get('is-config') == 'true']
results = [dict(testCaseId=method_ids[method.get('name')], status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[method.get('status')],
              durationMs=int(method.get('duration-ms')), executedAt=method.get('started-at').split(' ')[0],
              errorMessage=(method.findtext('exception/message') or '').strip() or None) for method in methods]
lines = ['# UI execution — ' + args.run_id, '', 'TestNG: `' + str({k: root.get(k) for k in ('passed', 'failed', 'skipped')}) + '`.', '',
         'Configuration: `' + str(configs) + '`.', '']
for result in results:
    lines += ['## ' + result['testCaseId'] + ' — ' + result['status'], '']
    if result['errorMessage']:
        lines += ['```text', result['errorMessage'], '```', '']
evidence = ['# UI screenshots and business evidence', '']
screens = []
allure = run / 'allure-results'
def walk(node):
    for attachment in node.get('attachments', []):
        name = attachment['name']
        src = allure / attachment['source']
        if attachment.get('type') == 'image/png':
            filename = 'screenshot-' + str(len(screens) + 1) + '.png'
            shutil.copy2(src, out / filename)
            screens.append(dict(name=name, file=filename))
            evidence.extend(['## ' + name, '', '![' + name + '](' + filename + ')', ''])
        elif name in ('UI component batch numbers', 'Browser create response', 'Browser update response', 'Browser delete response', 'Component batch UUIDs', 'Archived owned location', 'Last owned shift retained on archived location', 'UI stock exact resource') or name.startswith('Залишки —'):
            evidence.extend([name + ':', '', '```text', src.read_text(encoding='utf-8'), '```', ''])
    if any(key in node.get('name', '') for key in ('/disassemble', '/storage-items/batches')):
        evidence.extend(['API step: ' + node['name'] + ' — `' + node.get('status', '') + '`.', ''])
        for attachment in node.get('attachments', []):
            if attachment['name'] == 'HTTP Response':
                body = (allure / attachment['source']).read_text(encoding='utf-8').split('\n\n', 1)[-1]
                evidence.extend(['```text', body, '```', ''])
    for step in node.get('steps', []): walk(step)
for path in allure.glob('*-result.json'):
    item = json.loads(path.read_text(encoding='utf-8'))
    method_name = item.get('fullName', '').rsplit('.', 1)[-1]
    if method_name in method_ids:
        result = next(r for r in results if r['testCaseId'] == method_ids[method_name])
        assert item['status'] in {'PASS': ['passed'], 'FAIL': ['failed', 'broken'], 'SKIPPED': ['skipped']}[result['status']]
    evidence.extend(['# ' + item.get('name', '') + ' — ' + item['status'], ''])
    walk(item)
for path in allure.glob('*-container.json'):
    item = json.loads(path.read_text(encoding='utf-8'))
    for after in item.get('afters', []):
        if after.get('name') == 'cleanup':
            evidence.extend(['## Cleanup', '', 'Allure status: `' + after['status'] + '`.', ''])
            walk(after)
(out / 'evidence.md').write_text('\n'.join(evidence), encoding='utf-8')
lines += ['[Screenshots and evidence](evidence.md)', '']
if args.framework_run:
    framework = ET.parse(Path('target') / args.framework_run / 'surefire-reports/testng-results.xml').getroot()
    shutil.copy2(Path('target') / args.framework_run / 'surefire-reports/testng-results.xml', out / 'framework-testng-results.xml')
    lines += ['Framework: `' + str({k: framework.get(k) for k in ('passed', 'failed', 'skipped')}) + '`.', '']
    complete = [(m.get('name'), m.get('status')) for c in framework.findall('.//class') if c.get('name', '').endswith('RegressionSuiteCompletenessTest') for m in c.findall('test-method') if m.get('is-config') != 'true']
    lines += ['RegressionSuiteCompletenessTest: `' + str(complete) + '`.', '']
(out / 'results.md').write_text('\n'.join(lines), encoding='utf-8')
payload = dict(remoteRunId=args.run_id + '-20261218', runName='CPMA-1277 UI — ' + args.run_id, environment='dev',
               suite='DisassembleComponentBatchUiTest', results=results)
(out / 'tcm-import.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
print(json.dumps(dict(results=results, configs=configs, screenshots=screens)))
