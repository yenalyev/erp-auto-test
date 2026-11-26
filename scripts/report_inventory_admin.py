"""Preserve actual dev results, screenshots and configuration failures from a single run."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_inventory_admin import payload

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--run', type=Path, required=True)
parser.add_argument('--output', type=Path, required=True)
parser.add_argument('--utc-offset', required=True, help='Kyiv offset at execution, e.g. +03:00 before 2026-10-25')
args = parser.parse_args()
sign = -1 if args.utc_offset.startswith('-') else 1
hours, minutes = map(int, args.utc_offset[1:].split(':'))
zone = timezone(sign * timedelta(hours=hours, minutes=minutes))
testng = args.run / 'surefire-reports/testng-results.xml'
tree = ET.parse(testng).getroot()
config = [dict(name=m.get('name'), status=m.get('status'),
               error=''.join(m.find('exception/message').itertext()).strip()
               if m.find('exception/message') is not None else '')
          for m in tree.iter('test-method') if m.get('is-config') == 'true' and m.get('status') == 'FAIL']
cases = payload()['cases']
expected = {c['testId'] for c in cases}
actual = {}
allure = args.run / 'allure-results'
for path in allure.glob('*-result.json'):
    value = json.loads(path.read_text(encoding='utf-8'))
    ids = {label['value'] for label in value.get('labels', []) if label['name'] == 'testCaseId'} & expected
    for test_id in ids:
        assert test_id not in actual, f'Duplicate actual execution: {test_id}'
        actual[test_id] = value
assert set(actual) == expected, f'Missing results: {expected-set(actual)}'
args.output.mkdir(parents=True, exist_ok=True)
evidence = args.output / 'inventory-admin-evidence'
evidence.mkdir(exist_ok=True)
shutil.copy2(testng, evidence / 'testng-results.xml')
results = []
screens = []
for test_id, value in sorted(actual.items()):
    status = dict(passed='PASS', failed='FAIL', broken='FAIL', skipped='SKIPPED')[value['status']]
    results.append(dict(testCaseId=test_id, status=status, durationMs=value['stop']-value['start'],
        executedAt=datetime.fromtimestamp(value['start']/1000, zone).replace(tzinfo=None).isoformat(),
        errorMessage=value.get('statusDetails', {}).get('message') if status != 'PASS' else None))
    attachments = list(value.get('attachments', []))
    def collect(steps):
        for step in steps:
            attachments.extend(step.get('attachments', []))
            collect(step.get('steps', []))
    collect(value.get('steps', []))
    for i, attachment in enumerate(a for a in attachments if a.get('type') == 'image/png'):
        destination = evidence / f'{test_id}-{i}.png'
        shutil.copy2(allure / attachment['source'], destination)
        screens.append(dict(testId=test_id, path=str(destination)))
counts = dict(Counter(row['status'] for row in results))
report = dict(environment='dev', timezone='Europe/Kyiv', utcOffset=args.utc_offset, runDirectory=str(args.run),
    counts=counts, configurationFailures=config, screenshots=screens,
    tcmImport=dict(projectId=1, remoteRunId=args.run.name, environment='dev', suite='inventory-admin',
        runName='Інвентаризація для адміна / dev', results=results))
(args.output/'inventory-admin-dev-results.json').write_text(json.dumps(report, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
executed_date = datetime.fromisoformat(min(row['executedAt'] for row in results)).strftime('%d.%m.%Y')
lines = [f'# Інвентаризація для адміна — dev, {executed_date}', '',
    f"Результат: {counts.get('PASS', 0)} PASS / {counts.get('FAIL', 0)} FAIL / {counts.get('SKIPPED', 0)} SKIP.",
    f'Configuration/cleanup failures: {len(config)}. Скріншотів: {len(screens)}.', '',
    'Набір `inventory-admin`: 2 API + 6 UI, дві окремі ролі з глобальним scope ALL.',
    'Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_admin_dev.ps1`.',
    f'Каталог виконання: `{args.run.as_posix()}`.', '', '## Фактичні результати', '']
for row in results:
    lines.append(f"- {row['testCaseId']}: **{row['status']}** ({row['durationMs']} ms).")
    if row['errorMessage']:
        lines.extend(['', '```text', row['errorMessage'], '```', ''])
if config:
    lines.extend(['', '## Помилки конфігурації або cleanup', ''])
    for failure in config:
        lines.extend([f"- {failure['name']}: {failure['status']}", '', '```text', failure['error'], '```'])
lines.extend(['', '## Артефакти', '',
    '- [Вимоги, 3 AC та 8 кейсів](../../REQ-INV-ADMIN.md).',
    '- [Машинні результати](inventory-admin-dev-results.json).',
    '- [TestNG](inventory-admin-evidence/testng-results.xml).',
    '- Скріншоти — `inventory-admin-evidence/`; повні HTTP attachments — Allure каталогу виконання.', ''])
(args.output/'inventory-admin-dev-report.md').write_text('\n'.join(lines), encoding='utf-8')
print(json.dumps(dict(counts=counts, configurationFailures=len(config), screenshots=len(screens))))
