"""Extract actual TestNG results, configurations and Allure evidence for one leaf-stock run."""
import argparse
from collections import Counter
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--testng', type=Path, required=True)
parser.add_argument('--allure', type=Path, required=True)
parser.add_argument('--run-id', required=True)
args = parser.parse_args()
audit = ROOT / 'docs/audits/2026-10-29'
destination = audit / 'leaf-stock-evidence' / args.run_id
destination.mkdir(parents=True, exist_ok=True)
source = (ROOT / 'src/test/java/com/erp/tests/ui/InventoryLeafStockUiTest.java').read_text(encoding='utf-8')
ids = dict((method, test_id) for test_id, method in re.findall(
    r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId).)*?public void (\w+)\(', source, re.S))
assert len(ids) == 4
root = ET.parse(args.testng).getroot()
shutil.copy2(args.testng, destination / 'testng-results.xml')
results, configurations = [], []
for method in root.iter('test-method'):
    record = dict(name=method.get('name'), status=method.get('status'), durationMs=int(method.get('duration-ms', '0')))
    exception = method.findtext('exception/message', '').strip()
    if exception:
        record['error'] = exception
    if method.get('is-config') == 'true':
        configurations.append(record)
    elif method.get('name') in ids:
        results.append(dict(record, testCaseId=ids[method.get('name')], executedAt=method.get('started-at', '')[:19].replace(' ', 'T')))
assert len(results) == 4
for path in args.allure.iterdir():
    if path.is_file():
        shutil.copy2(path, destination / path.name)
summary = dict(runId=args.run_id, environment='dev', counts=dict(Counter(r['status'] for r in results)),
    results=results, configurationFailures=[r for r in configurations if r['status'] == 'FAIL'],
    cleanup=[r for r in configurations if r['name'] == 'cleanupLeafStock'],
    evidence=str(destination.relative_to(ROOT)).replace('\\', '/'))
(audit / f'{args.run_id}-results.json').write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
body = dict(remoteRunId=args.run_id, environment='dev', suite='inventory-leaf-stock',
    runName=f'{args.run_id} — leaf location stock', buildName='erp-auto-test; '+summary['evidence'], featureId=62, results=[])
for record in results:
    result = dict(testCaseId=record['testCaseId'], status='SKIPPED' if record['status'] == 'SKIP' else record['status'],
        durationMs=record['durationMs'], executedAt=record['executedAt'])
    if record.get('error') or summary['configurationFailures']:
        result['errorMessage'] = (record.get('error', '') + '\nConfiguration failures: ' + str(summary['configurationFailures']))[:3500]
    body['results'].append(result)
(audit / f'{args.run_id}-tcm-import.json').write_text(json.dumps(body, ensure_ascii=False, indent=2), encoding='utf-8')
print(json.dumps(dict(counts=summary['counts'], configurationFailures=len(summary['configurationFailures']),
    results=[dict(testCaseId=r['testCaseId'],status=r['status']) for r in results]), ensure_ascii=True))
