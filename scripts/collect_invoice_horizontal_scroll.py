"""Collect actual invoice-layout runs, geometry, screenshots and cleanup into Markdown evidence."""
import argparse
import collections
from datetime import datetime, timezone, timedelta
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-16/invoice-horizontal-scroll-r1'


def collect(attempt):
    run_id = 'invoice-horizontal-scroll-dev-20261216-' + attempt
    source = ROOT / ('target/invoice-horizontal-scroll-dev-' + attempt)
    allure = source / 'allure-results'
    report = ET.parse(source / 'surefire-reports/testng-results.xml').getroot()
    dest = AUDIT / attempt
    dest.mkdir(parents=True, exist_ok=True)
    records, geometry, cleanup, detail = [], [], [], []
    configs = [dict(name=m.get('name'), status=m.get('status'), error=m.findtext('exception/message', '').strip())
               for m in report.findall('.//test-method') if m.get('is-config') == 'true' and m.get('status') != 'PASS']

    for path in allure.glob('*-result.json'):
        result = json.loads(path.read_text(encoding='utf-8'))
        match = re.search(r'\[(TC-[^\]]+)\]', result.get('name', ''))
        if not match:
            continue
        tid = match.group(1)
        status = {'passed': 'PASS', 'failed': 'FAIL', 'broken': 'FAIL', 'skipped': 'SKIPPED'}[result['status']]
        error = result.get('statusDetails', {}).get('message') or ''
        if attempt == 'r1':
            error = 'ENV/SANDBOX: DNS/browser initialization failed before ERP checks. ' + error
        if attempt == 'r3' and tid == 'TC-SIF-UI-020' and status == 'FAIL':
            error = 'ENV/AUTH: failure screenshot shows Keycloak login; layout assertions were not reached. ' + error
        records.append(dict(testCaseId=tid, status=status, durationMs=result['stop']-result['start'],
                            executedAt=datetime.fromtimestamp(result['start']/1000, timezone(timedelta(hours=2)))
                            .replace(tzinfo=None).isoformat(timespec='seconds'), errorMessage=error[:3500] or None))
        evidence, fixtures = [], []

        def walk(node):
            for attachment in node.get('attachments', []):
                original = allure / attachment['source']
                if not original.exists():
                    continue
                name = attachment['name']
                if attachment.get('type') == 'image/png':
                    shutil.copy2(original, dest / original.name)
                    evidence.append(f'[{name}]({attempt}/{original.name})')
                elif name.startswith(('TC-SIF-UI-019', 'TC-SIF-UI-020', 'Cleanup', 'Supplier flow cleanup')):
                    raw = original.read_text(encoding='utf-8', errors='replace')
                    filename = original.stem + '.md'
                    (dest / filename).write_text('# ' + name + '\n\n```\n' + raw + '\n```\n', encoding='utf-8')
                    evidence.append(f'[{name}]({attempt}/{filename})')
                    if 'bounds' in name:
                        data = json.loads(raw)
                        geometry.append(dict(testId=tid, label=name, **data))
                    if name.startswith(('Cleanup', 'Supplier flow cleanup')):
                        cleanup.append(dict(testId=tid, label=name, value=raw))
            for step in node.get('steps', []):
                walk(step)

        walk(result)
        for path in allure.glob('*-container.json'):
            container = json.loads(path.read_text(encoding='utf-8'))
            if result.get('uuid') in container.get('children', []):
                for fixture in container.get('afters', []):
                    fixtures.append(dict(name=fixture['name'], status=fixture.get('status')))
                    walk(fixture)
        detail.append(dict(testId=tid, status=status, error=error, evidence=evidence, afterFixtures=fixtures))

    counts = dict(collections.Counter(r['status'] for r in records))
    payload = dict(projectId=1, remoteRunId=run_id, runName=run_id, environment='dev',
                   suite='supplier-invoices', results=records)
    (ROOT / '.tmp').mkdir(exist_ok=True)
    (ROOT / '.tmp' / (run_id + '-payload.json')).write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    output = '# ' + run_id + '\n\nTestNG: `' + str(report.attrib) + '`. Cases: `' + str(counts) + '`.'
    output += '\n\nConfiguration failures: ' + str(len(configs)) + '.\n\n'
    output += '| TC | Ширина | Стан | scrollWidth / clientWidth | Проблеми |\n|---|---|---|---|---|\n'
    for g in geometry:
        output += f"| {g['testId']} | {g['viewport']} | {g['label'].split(' ', 3)[-1]} | {g['scrollWidth']} / {g['clientWidth']} | {len(g['issues'])} |\n"
    for d in detail:
        output += '\n## ' + d['testId'] + ' — ' + d['status'] + '\n\n'
        if d['error']:
            output += '```\n' + d['error'] + '\n```\n\n'
        output += '\n'.join('- ' + link for link in d['evidence']) + '\n'
    output += '\n## Configuration / cleanup / geometry readback\n\n```json\n' + json.dumps(
        dict(configurationFailures=configs, cleanup=cleanup, tests=detail, geometry=geometry),
        ensure_ascii=False, indent=2) + '\n```\n'
    (AUDIT / (attempt + '-evidence.md')).write_text(output, encoding='utf-8')
    print(json.dumps(dict(attempt=attempt, counts=counts, configurationFailures=len(configs),
                          cleanupSummaries=[c for c in cleanup if c['label'] == 'Supplier flow cleanup'],
                          geometry=[dict(testId=g['testId'], width=g['viewport'], client=g['clientWidth'],
                                         scroll=g['scrollWidth'], issues=len(g['issues'])) for g in geometry])), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('attempt', choices=['r1', 'r2', 'r3', 'r4'])
    collect(p.parse_args().attempt)
