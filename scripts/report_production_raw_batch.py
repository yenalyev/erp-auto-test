"""Extract only this suite's actual TestNG outcomes and UI screenshots; never infer PASS from build success."""
import argparse
import collections
import json
import pathlib
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = pathlib.Path(__file__).resolve().parents[1]
SOURCES = [
    ROOT / 'src/test/java/com/erp/tests/functional/production/ProductionRawBatchValidationApiTest.java',
    ROOT / 'src/test/java/com/erp/tests/ui/ProductionRawBatchValidationUiTest.java',
]


def collect(build):
    ids = {}
    for source in SOURCES:
        for case_id, method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void (\w+)\(', source.read_text(encoding='utf-8-sig')):
            ids[source.stem, method] = case_id
    report = build / 'surefire-reports/testng-results.xml'
    tree = ET.parse(report)
    rows, configs = {}, []
    for cls in tree.iter('class'):
        for method in cls.findall('test-method'):
            name = method.get('name')
            message = ' '.join((method.findtext('exception/message') or '').split())
            if method.get('is-config') == 'true':
                if method.get('status') != 'PASS':
                    configs.append({'class': cls.get('name'), 'method': name, 'status': method.get('status'), 'error': message[:2500]})
                continue
            case_id = ids.get((cls.get('name').split('.')[-1], name))
            if not case_id:
                continue
            rows[case_id] = {
                'testCaseId': case_id, 'method': name, 'class': cls.get('name'),
                'status': {'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[method.get('status')],
                'durationMs': int(method.get('duration-ms', '0')),
                'executedAt': method.get('started-at'), 'errorMessage': message[:7000] or None,
            }
    for (cls, method), case_id in ids.items():
        rows.setdefault(case_id, {'testCaseId': case_id, 'class': cls, 'method': method, 'status': 'NOT_RUN'})
    return {'environment': 'dev', 'frontend': 'https://dev.cukerochka.sbs',
            'sourceReport': str(report.relative_to(ROOT)), 'results': sorted(rows.values(), key=lambda x: x['testCaseId']),
            'counts': dict(collections.Counter(row['status'] for row in rows.values())), 'configurationFailures': configs}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('build', type=pathlib.Path)
    parser.add_argument('--audit', default='docs/audits/2026-10-19')
    parser.add_argument('--previous-json', type=pathlib.Path, help='Preserve executed cases from a prior full run when rerunning one case')
    args = parser.parse_args()
    build = args.build.resolve()
    audit = ROOT / args.audit
    audit.mkdir(parents=True, exist_ok=True)
    result = collect(build)
    if args.previous_json:
        previous = json.loads(args.previous_json.read_text(encoding='utf-8'))
        merged = {row['testCaseId']: row for row in previous['results']}
        for row in result['results']:
            if row['status'] != 'NOT_RUN':
                merged[row['testCaseId']] = row
        result['results'] = sorted(merged.values(), key=lambda row: row['testCaseId'])
        result['counts'] = dict(collections.Counter(row['status'] for row in result['results']))
        result['configurationFailures'] = previous['configurationFailures'] + result['configurationFailures']
        result['previousResultsFile'] = str(args.previous_json.resolve().relative_to(ROOT))
    evidence = audit / 'production-raw-batch-evidence'
    evidence.mkdir(exist_ok=True)
    screenshots = []
    diagnostics = []
    latest = {}
    for source in (build / 'allure-results').glob('*-result.json'):
        item = json.loads(source.read_text(encoding='utf-8'))
        if 'ProductionRawBatchValidation' not in item.get('fullName', ''):
            continue
        name = item['fullName']
        if item.get('start', 0) > latest.get(name, ({}, None))[0].get('start', -1):
            latest[name] = (item, source)
    for item, source in latest.values():
        for attachment in item.get('attachments', []):
            if attachment.get('type') == 'image/png':
                target = evidence / attachment['source']
                shutil.copyfile(source.parent / attachment['source'], target)
                screenshots.append({'test': item.get('fullName'), 'file': str(target.relative_to(ROOT)), 'name': attachment['name']})
            elif attachment['name'].startswith(('Conflicting UI', 'Finished batch after')):
                target = evidence / attachment['source']
                shutil.copyfile(source.parent / attachment['source'], target)
                diagnostics.append({'test': item.get('fullName'), 'file': str(target.relative_to(ROOT)), 'name': attachment['name']})
    result['screenshots'] = screenshots
    result['diagnostics'] = diagnostics
    (audit / 'production-raw-batch-dev-results.json').write_text(json.dumps(result, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    print(json.dumps({'counts': result['counts'], 'configurationFailures': result['configurationFailures'],
                      'failures': [{'id': r['testCaseId'], 'message': r.get('errorMessage', '')[:1200]} for r in result['results'] if r['status'] != 'PASS']}, ensure_ascii=False, indent=2))


if __name__ == '__main__':
    main()
