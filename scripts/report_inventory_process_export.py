"""Collect one completed ERP run, configuration failures and durable XLSX/PNG evidence."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import hashlib
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET
from build_inventory_process_export_tcm import payload

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--run', type=Path, required=True)
parser.add_argument('--output', type=Path, required=True)
parser.add_argument('--remote-run-id', required=True)
parser.add_argument('--utc-offset', required=True, help='Kyiv UTC offset at this execution, e.g. +03:00')
parser.add_argument('--environment', choices=('dev', 'staging'), default='staging')
args = parser.parse_args()
hours, minutes = map(int, args.utc_offset[1:].split(':'))
zone = timezone((1 if args.utc_offset.startswith('+') else -1) * timedelta(hours=hours, minutes=minutes))
xml = args.run / 'surefire-reports/testng-results.xml'
root = ET.parse(xml).getroot()
failures = [dict(name=m.get('name'), status=m.get('status'),
                message=''.join(m.find('exception/message').itertext()).strip() if m.find('exception/message') is not None else '')
            for m in root.iter('test-method') if m.get('is-config') == 'true' and m.get('status') == 'FAIL']
methods = {case['testId']: case['description'].split(';', 1)[0].split('#') for case in payload()['cases']}
results = []
for test_id, (class_name, method) in methods.items():
    matches = [m for c in root.iter('class') if c.get('name').endswith('.'+class_name)
               for m in c.findall('test-method') if m.get('name') == method and m.get('is-config') != 'true']
    assert len(matches) == 1, (test_id, len(matches))
    item = matches[0]
    message = item.find('exception/message')
    raw_status = item.get('status')
    status = 'BLOCKED' if raw_status == 'SKIP' and failures else {'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[raw_status]
    timestamp = item.get('started-at')
    for abbreviation, offset in ((' EEST', '+03:00'), (' EET', '+02:00')):
        if timestamp.endswith(abbreviation):
            timestamp = timestamp.removesuffix(abbreviation) + offset
    executed = datetime.fromisoformat(timestamp.replace('Z', '+00:00'))
    assert executed.tzinfo is not None, 'Do not assume host timezone for an unqualified timestamp'
    results.append(dict(testCaseId=test_id, status=status, durationMs=int(item.get('duration-ms', '0')),
        executedAt=executed.astimezone(zone).replace(tzinfo=None).isoformat(),
        errorMessage=''.join(message.itertext()).strip() if message is not None else None))
args.output.parent.mkdir(parents=True, exist_ok=True)
evidence = args.output.parent / (args.output.stem.replace('-results', '')+'-evidence')
manifest = []
for source in sorted((args.run/'allure-results').glob('*-attachment.*')):
    if source.suffix not in ('.xlsx', '.png'):
        continue
    evidence.mkdir(parents=True, exist_ok=True)
    destination = evidence / source.name
    shutil.copy2(source, destination)
    manifest.append(dict(file=str(destination), sha256=hashlib.sha256(destination.read_bytes()).hexdigest()))
report = dict(environment=args.environment,
    baseUrl='https://' + ('stage' if args.environment == 'staging' else 'dev') + '.cukerochka.sbs',
    timezone='Europe/Kyiv', utcOffset=args.utc_offset,
    testng=str(xml), configurationFailures=failures, counts=dict(Counter(r['status'] for r in results)),
    evidence=manifest, tcmImport=dict(projectId=1, featureId=172, remoteRunId=args.remote_run_id,
        environment=args.environment, suite='inventory-process-export',
        runName='Інвентаризація — експорт в Excel / ' + args.environment, results=results))
args.output.write_text(json.dumps(report, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
print(json.dumps(dict(counts=report['counts'], configurationFailures=len(failures), evidence=len(manifest))))
