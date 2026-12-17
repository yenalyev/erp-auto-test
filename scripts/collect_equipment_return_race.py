"""Preserve actual TestNG results and selected, credential-free scenario evidence."""
import json
import re
import xml.etree.ElementTree as ET
from pathlib import Path

from sync_tcm_equipment_return_race import ROOT, AUDIT, METHODS

TARGET = ROOT / 'target/equipment-return-race-r1'
EVIDENCE = AUDIT / 'evidence'
EVIDENCE.mkdir(exist_ok=True)
for scope in ['framework', 'api']:
    source = TARGET / scope / 'testng-results.xml'
    xml = ET.parse(source).getroot()
    (AUDIT / (scope + '-testng-results.md')).write_text(
        '# Actual TestNG results\n\n```xml\n' + source.read_text(encoding='utf-8') + '\n```\n', encoding='utf-8')
    print(scope, xml.attrib)
    for method in xml.findall('.//test-method'):
        if method.get('is-config') == 'true' and method.get('status') != 'PASS':
            print('CONFIGURATION', method.get('name'), method.get('status'))

index = ['# Actual API evidence', '', '| TC | Method | Status | Duration ms |', '|---|---|---|---|']
xml = ET.parse(TARGET / 'api/testng-results.xml').getroot()
for method in xml.findall('.//test-method'):
    if method.get('is-config') != 'true' and method.get('name') in METHODS:
        index.append(f"| {METHODS[method.get('name')]} | {method.get('name')} | {method.get('status')} | {method.get('duration-ms')} |")

prefixes = ('Equipment ', 'Location ', 'Assignment return overlap', 'Different unit return overlap')
seen = set()
overlaps = []
cleanup = []
for path in sorted((TARGET / 'api-allure').glob('*.json')):
    if not (path.name.endswith('-result.json') or path.name.endswith('-container.json')):
        continue
    document = json.loads(path.read_text(encoding='utf-8'))
    def visit(node):
        if isinstance(node, dict):
            for attachment in node.get('attachments', []):
                source = attachment['source']
                name = attachment['name']
                if source in seen or not name.startswith(prefixes):
                    continue
                seen.add(source)
                data = (path.parent / source).read_text(encoding='utf-8')
                dest = source + '.md'
                (EVIDENCE / dest).write_text('# ' + name + '\n\n```text\n' + data + '\n```\n', encoding='utf-8')
                index.append(f'\n- [{name}](evidence/{dest})')
                if 'return overlap' in name:
                    attempts = re.findall(r'equipmentId=(\d+), note=([^,]+), status=(\d+), started=(\d+), finished=(\d+)', data)
                    assert len(attempts) == 2
                    overlap_ms = (min(int(a[4]) for a in attempts) - max(int(a[3]) for a in attempts)) / 1e6
                    assert overlap_ms > 0
                    overlaps.append(dict(name=name, equipmentIds=[a[0] for a in attempts],
                        notes=[a[1] for a in attempts], statuses=[int(a[2]) for a in attempts],
                        overlapMs=overlap_ms, evidence='evidence/' + dest))
                if name == 'Equipment comments cleanup':
                    assert 'errors=0' in data
                    cleanup.append(data)
            for value in node.values():
                visit(value)
        elif isinstance(node, list):
            for value in node:
                visit(value)
    visit(document)
(AUDIT / 'evidence.md').write_text('\n'.join(index) + '\n', encoding='utf-8')
print('Preserved selected evidence attachments:', len(seen))
assert len(overlaps) == 4 and len(cleanup) == 6
(AUDIT / 'race-and-cleanup-summary.md').write_text('# Verified overlap and cleanup\n\n```json\n' +
    json.dumps(dict(overlaps=overlaps, cleanup=cleanup), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
for path in AUDIT.glob('*-console.md'):
    text = path.read_text(encoding='utf-8-sig')
    text = re.sub(r'JSESSIONID: [^)\r\n]+', 'JSESSIONID: [REDACTED]', text)
    path.write_text(text, encoding='utf-8')
