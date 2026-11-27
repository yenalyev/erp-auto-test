"""Export actual receipt form results/screenshots without copying auth diagnostics."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from datetime import datetime, timedelta, timezone
from pathlib import Path

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--run', type=Path, required=True)
parser.add_argument('--audit', type=Path, required=True)
parser.add_argument('--number', required=True)
parser.add_argument('--kyiv-offset-hours', type=int, required=True,
                    help='Measured Europe/Kiev UTC offset for the execution date')
args = parser.parse_args()
out = args.audit/('run-'+args.number)
out.mkdir(parents=True, exist_ok=True)
root = ET.parse(args.run/'surefire-reports/testng-results.xml').getroot()
shutil.copy2(args.run/'surefire-reports/testng-results.xml', out/'testng-results.xml')


def attachments(value):
    yield from value.get('attachments', [])
    for step in value.get('steps', []):
        yield from attachments(step)


results, screenshots = [], []
for file in (args.run/'allure-results').glob('*-result.json'):
    data = json.loads(file.read_text(encoding='utf-8'))
    if not data.get('fullName', '').startswith('com.erp.tests.ui.CrewReturnUITest'):
        continue
    tid = re.search(r'TC-UI-CREW-RET-\d+', data['name']).group()
    item = dict(testCaseId=tid,
                status={'passed':'PASS', 'failed':'FAIL', 'broken':'FAIL', 'skipped':'SKIPPED'}[data['status']],
                durationMs=data['stop']-data['start'],
                executedAt=datetime.fromtimestamp(data['start']/1000,
                    timezone(timedelta(hours=args.kyiv_offset_hours))).replace(tzinfo=None).isoformat(timespec='seconds'))
    if data.get('statusDetails', {}).get('message'):
        item['errorMessage'] = data['statusDetails']['message'][:4000]
    results.append(item)
    for index, attachment in enumerate(attachments(data)):
        if attachment.get('type') == 'image/png' and attachment.get('name', '').startswith(tid):
            target = tid+'-'+str(index)+'.png'
            shutil.copy2(args.run/'allure-results'/attachment['source'], out/target)
            screenshots.append(dict(testId=tid, label=attachment['name'], file=target))
configs = [m.attrib for m in root.findall('.//test-method') if m.get('is-config') == 'true']
assert len(results) == int(root.get('total'))
body = dict(remoteRunId=args.run.name, runName='Отримання з точки вильоту без оплати готівкою — '+args.number,
            environment='dev', suite='crew-return-form', buildName=args.run.name,
            results=sorted(results, key=lambda x:x['testCaseId']))
(out/'tcm-results.json').write_text(json.dumps(body, ensure_ascii=False, indent=2), encoding='utf-8')
(out/'evidence-index.json').write_text(json.dumps(dict(summary=root.attrib, screenshots=screenshots,
    configurations=configs), ensure_ascii=False, indent=2), encoding='utf-8')
cleanup = next(m for m in configs if m['name'] == 'cleanupCrewReturnArtifacts')
lines = (args.run/'maven.log').read_text(encoding='utf-8', errors='replace').splitlines()
start = next(i for i, line in enumerate(lines) if 'DELETE' in line and '/storages/regions/' in line)
evidence = [line for line in lines[start:] if
    any(x in line for x in ['/storages/', '/resources/', 'Tests run:', 'BUILD SUCCESS', 'cleanup completed'])
    and not any(x in line.lower() for x in ['token', 'session', 'cookie', 'password'])]
(out/'cleanup-evidence.md').write_text('# Cleanup прогону '+args.number+'\n\n'
    'TestNG cleanupCrewReturnArtifacts: '+cleanup['status']+'.\n\n'
    'Метод перевіряє active=false повторним GET для власних локацій і ресурсу; '
    'GET видалених областей — 400/404.\n\n```text\n'+'\n'.join(evidence)+'\n```\n', encoding='utf-8')
print(json.dumps(dict(run=body['remoteRunId'], summary=root.attrib, screenshots=len(screenshots), cleanup=cleanup['status'])))
