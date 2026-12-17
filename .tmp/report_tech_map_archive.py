import argparse
import json
import shutil
import sys
import xml.etree.ElementTree as ET
import zipfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'scripts'))
from sync_tcm_tech_map_excel import SPECS

p = argparse.ArgumentParser()
p.add_argument('run')
p.add_argument('--audit', type=Path, required=True)
a = p.parse_args()
root = Path(__file__).resolve().parents[1]
report_dir = root / 'target' / a.run
allure_dir = root / 'target' / (a.run + '-allure')
xml = ET.parse(report_dir / 'testng-results.xml').getroot()
ids = {s[3]: 'TC-TM-XLSX-' + s[0] for s in SPECS}
results = []
configs = []
lines = ['# ' + a.run, '', 'Джерело: фактичний TestNG XML та Allure цього виконання.', '',
         '| TC / конфігурація | Метод | Статус | ms |', '|---|---|---|---|']
for cls in xml.findall('.//class'):
    for m in cls.findall('test-method'):
        name, status = m.get('name'), m.get('status')
        error = (m.findtext('exception/message') or '').strip()
        if m.get('is-config') == 'true':
            if status != 'PASS' or name == 'cleanupExportData':
                configs.append(dict(className=cls.get('name'), method=name, status=status, error=error))
            continue
        if name not in ids:
            continue
        result = dict(testCaseId=ids[name], status='SKIPPED' if status == 'SKIP' else status,
                      durationMs=int(m.get('duration-ms', '0')),
                      executedAt=m.get('started-at').split(' ')[0])
        if error:
            result['errorMessage'] = error
        results.append(result)
        lines.append(f"| {ids[name]} | {name} | {status} | {result['durationMs']} |")
assert len(results) == 8, results
lines += ['', '## Configuration / cleanup', '', '```json', json.dumps(configs, ensure_ascii=False, indent=2), '```']
for r in results:
    if r.get('errorMessage'):
        lines += ['', '## ' + r['testCaseId'], '', '```text', r['errorMessage'], '```']
payload = dict(projectId=1, remoteRunId=a.run, runName=a.run, environment='dev',
               suite='tech-map-excel-export', results=results)
payload_path = root / '.tmp' / (a.run + '-tcm-results.json')
payload_path.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
lines += ['', '## TCM import payload', '', '```json', json.dumps(payload, ensure_ascii=False, indent=2), '```',
          '', '## Докази Allure', '']
allowed = ('TC-TM-XLSX-', 'Оригінальний XLSX', 'XLSX —', 'Архівний XLSX',
           'GET архівних карт', 'GET списку', 'Власні тестові дані', 'Підсумок cleanup', 'Запит експорту')
evidence = a.audit / (a.run + '-evidence')
evidence.mkdir(parents=True, exist_ok=True)
seen = set()
def walk(obj):
    if isinstance(obj, list):
        for x in obj:
            walk(x)
    elif isinstance(obj, dict):
        for att in obj.get('attachments', []):
            name, source = att.get('name', ''), att.get('source', '')
            if source in seen or not name.startswith(allowed):
                continue
            assert Path(source).name == source
            source_path = allure_dir / source
            if not source_path.exists():
                continue
            seen.add(source)
            shutil.copyfile(source_path, evidence / source)
            detail = ''
            if source_path.suffix == '.xlsx':
                with zipfile.ZipFile(source_path) as z:
                    sheet = ET.fromstring(z.read('xl/worksheets/sheet1.xml'))
                    rows = sheet.findall('{*}sheetData/{*}row')
                    detail = f' — {max(0, len(rows)-1)} рядків даних'
            lines.append(f'- [{name}]({evidence.name}/{source}){detail}')
        for key, value in obj.items():
            if key != 'attachments':
                walk(value)
for f in allure_dir.glob('*.json'):
    walk(json.loads(f.read_text(encoding='utf-8')))
a.audit.mkdir(parents=True, exist_ok=True)
(a.audit / (a.run + '-results.md')).write_text('\n'.join(lines) + '\n', encoding='utf-8')
print(json.dumps(dict(run=a.run, actual=xml.attrib, configs=configs, attachments=len(seen), payload=str(payload_path)), ensure_ascii=False))
