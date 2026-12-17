"""Preserve actual TestNG/Allure evidence for CPMA-1257 or its resource-export regression."""
import argparse
import json
import re
import xml.etree.ElementTree as ET
from collections import Counter
from datetime import datetime, timedelta, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]


def attachments(node):
    yield from node.get('attachments', [])
    for step in node.get('steps', []):
        yield from attachments(step)


def report(run, suite, remote_id, utc_offset):
    local_zone = timezone(timedelta(hours=utc_offset))
    sources = (
        ['functional/tech_map/TechMapExcelExportApiTest.java', 'ui/TechMapExcelExportUiTest.java']
        if suite == 'tech-map-excel-export' else
        ['functional/resource/ResourceExcelExportApiTest.java', 'ui/ResourceExcelExportUiTest.java'])
    methods = {}
    for relative in sources:
        source = ROOT / 'src/test/java/com/erp/tests' / relative
        for tid, method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void (\w+)\(', source.read_text(encoding='utf-8')):
            methods[(source.stem, method)] = tid
    tree = ET.parse(run / 'surefire-reports/testng-results.xml').getroot()
    configs, results = [], []
    for cls in tree.findall('.//class'):
        for method in cls.findall('test-method'):
            row = dict(method=method.get('name'), status=method.get('status'),
                       errorMessage=method.findtext('exception/message', '').strip() or None)
            if method.get('is-config') == 'true':
                configs.append(row)
                continue
            tid = methods[(cls.get('name').split('.')[-1], method.get('name'))]
            timestamp, _, zone = method.get('started-at').partition(' ')
            started = datetime.fromisoformat(timestamp)
            if started.tzinfo is None:
                offsets = {'EET': 2, 'EEST': 3, 'UTC': 0, 'GMT': 0}
                assert zone in offsets, f'Unsupported TestNG timezone: {zone}'
                started = started.replace(tzinfo=timezone(timedelta(hours=offsets[zone])))
            started = started.astimezone(local_zone)
            results.append(dict(testCaseId=tid, status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[row['status']],
                durationMs=int(method.get('duration-ms')), executedAt=started.replace(tzinfo=None).isoformat(),
                errorMessage=row['errorMessage']))
    assert len(results) == len(methods) and len({r['testCaseId'] for r in results}) == len(methods)
    summary = dict(environment='dev', suite=suite, remoteRunId=remote_id,
                   counts=dict(Counter(r['status'] for r in results)),
                   configurationFailures=[c for c in configs if c['status'] != 'PASS'],
                   cleanupMethods=[c for c in configs if c['method'].startswith('cleanup')], results=results)
    lines = [f'# {remote_id}: фактичні результати', '', 'ERP dev; час Europe/Kyiv.', '',
             f"Результати: {summary['counts']}. Configuration failures: {len(summary['configurationFailures'])}.", '',
             '[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)', '']
    for result in results:
        lines += [f"## {result['testCaseId']} — {result['status']}", '',
                  f"Час: {result['executedAt']}; тривалість: {result['durationMs']} мс.", '']
        if result['errorMessage']:
            lines += ['```text', result['errorMessage'], '```', '']
    lines += ['## Конфігурація та cleanup', '', '```json',
              json.dumps(dict(configurationFailures=summary['configurationFailures'], cleanupMethods=summary['cleanupMethods']), ensure_ascii=False, indent=2), '```', '']
    allowed_text = ('XLSX', 'GET списку', 'GET архівних', 'Власні тестові дані', 'Підсумок cleanup', 'Запит експорту')
    media = 0
    for file in sorted((run / 'allure-results').glob('*.json')):
        node = json.loads(file.read_text(encoding='utf-8'))
        nodes = [node] if file.name.endswith('-result.json') else node.get('befores', []) + node.get('afters', [])
        selected = []
        for item in (item for child in nodes for item in attachments(child)):
            path = run / 'allure-results' / item['source']
            if not path.is_file():
                continue
            if item.get('type') == 'image/png':
                selected += [f"![{item['name']}](allure-results/{path.name})", '']
                media += 1
            elif item.get('type') == 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet':
                selected += [f"[{item['name']}](allure-results/{path.name})", '']
                media += 1
            elif item['name'].startswith(allowed_text):
                selected += ['### ' + item['name'], '', '```text', path.read_text(encoding='utf-8'), '```', '']
        if selected:
            lines += ['## Докази: ' + node.get('name', file.name), ''] + selected
    (run / 'results.md').write_text('\n'.join(lines), encoding='utf-8')
    (run / 'summary.json').write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
    payload = dict(remoteRunId=remote_id, runName=remote_id, environment='dev', suite=suite, results=results)
    (run / 'tcm-import.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(counts=summary['counts'], configurationFailures=len(summary['configurationFailures']),
                          cleanupMethods=summary['cleanupMethods'], media=media), ensure_ascii=False))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run', type=Path, required=True)
    parser.add_argument('--suite', choices=['tech-map-excel-export', 'resource-excel-export'], default='tech-map-excel-export')
    parser.add_argument('--remote-id', required=True)
    parser.add_argument('--utc-offset', required=True, type=int, help='Europe/Kyiv offset on the execution date')
    args = parser.parse_args()
    report(args.run, args.suite, args.remote_id, args.utc_offset)
