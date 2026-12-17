"""Archive TestNG outcomes and selected safe Allure evidence for bulk edit runs."""
import argparse
from collections import Counter
from datetime import datetime
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--audit-dir', type=Path, required=True)
    parser.add_argument('--run-id', required=True)
    parser.add_argument('--run-name', default='Масове редагування майна: API та UI')
    parser.add_argument('--suite', default='equipment-bulk-edit')
    parser.add_argument('--framework', action='store_true')
    parser.add_argument('--failure-note', help='Verified cause added to failing results without changing their status')
    args = parser.parse_args()
    args.audit_dir.mkdir(parents=True, exist_ok=True)

    def save(name, value):
        (args.audit_dir / (name + '.md')).write_text(
            '# ' + name + '\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n',
            encoding='utf-8')

    root = ET.parse(args.output / 'surefire-reports/testng-results.xml').getroot()
    tests, configurations = [], []
    for clazz in root.findall('.//class'):
        source = ROOT / 'src/test/java' / Path(*clazz.get('name').split('.')).with_suffix('.java')
        ids = {}
        if source.exists():
            ids = {method: tid for tid, method in re.findall(
                r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public\s+void\s+(\w+)\s*\(',
                source.read_text(encoding='utf-8'))}
        for method in clazz.findall('test-method'):
            row = dict(className=clazz.get('name'), method=method.get('name'), status=method.get('status'),
                       durationMs=int(method.get('duration-ms', 0)))
            if method.get('is-config') == 'true':
                configurations.append(row)
                continue
            row.update(testCaseId=ids.get(method.get('name')), startedAt=method.get('started-at'),
                       errorMessage=(method.findtext('exception/message') or '').strip() or None)
            parameters = [param.findtext('value') for param in method.findall('params/param')]
            if parameters:
                row['parameters'] = parameters
            if not args.framework:
                assert row['testCaseId'], row
            tests.append(row)

    evidence, cleanups, allure = [], [], []
    evidence_dir = args.audit_dir / 'evidence'
    if not args.framework:
        evidence_dir.mkdir(exist_ok=True)

    def visit(node):
        for attachment in node.get('attachments', []):
            name, filename = attachment.get('name', ''), attachment['source']
            source = args.output / 'allure-results' / filename
            if not source.exists():
                continue
            is_cleanup = name == 'Equipment quantity cleanup'
            if is_cleanup:
                cleanups.append(source.read_text(encoding='utf-8'))
            if source.suffix == '.png' or is_cleanup or name == 'Bulk provider HTTP' or name.startswith((
                    'TC-EQU-BULK-', 'Client HTTP intervals')):
                target_name = re.sub(r'[^\w .-]', '_', name)[:95] + '-' + filename
                if source.suffix == '.png':
                    shutil.copy2(source, evidence_dir / target_name)
                else:
                    target_name += '.md'
                    (evidence_dir / target_name).write_text('# ' + name + '\n\n```text\n' +
                        source.read_text(encoding='utf-8') + '\n```\n', encoding='utf-8')
                evidence.append(dict(label=name, file='evidence/' + target_name))
        for key in ('steps', 'befores', 'afters'):
            for child in node.get(key, []):
                visit(child)

    for path in (args.output / 'allure-results').glob('*.json'):
        if not path.name.endswith(('-result.json', '-container.json')):
            continue
        value = json.loads(path.read_text(encoding='utf-8'))
        if not args.framework:
            visit(value)
        if path.name.endswith('-result.json'):
            allure.append(dict(name=value.get('name'), status=value.get('status')))

    summary = dict(runId=args.run_id, counts=dict(Counter(row['status'] for row in tests)),
        configurationCounts=dict(Counter(row['status'] for row in configurations)),
        configurationFailures=[row for row in configurations if row['status'] != 'PASS'], tests=tests,
        allureCounts=dict(Counter(row['status'] for row in allure)), cleanupReadbacks=cleanups, evidence=evidence)
    save('framework-summary' if args.framework else 'execution-summary', summary)
    if not args.framework:
        payload = dict(projectId=1, remoteRunId=args.run_id, environment='dev', suite=args.suite,
                       runName=args.run_name, results=[])
        by_case = {}
        for row in tests:
            # The TCM DTO expects LocalDateTime, matching TestNG's local timestamp
            # (the native XML also retains its timezone abbreviation).
            stamp = datetime.fromisoformat(row['startedAt'].split(' ')[0])
            result = dict(testCaseId=row['testCaseId'],
                status='SKIPPED' if row['status'] == 'SKIP' else row['status'], durationMs=row['durationMs'],
                executedAt=stamp.isoformat(), errorMessage=row['errorMessage'])
            if row['status'] == 'FAIL' and args.failure_note:
                result['errorMessage'] = args.failure_note + '\n\n' + (row['errorMessage'] or '')
            previous = by_case.get(row['testCaseId'])
            if previous is None:
                by_case[row['testCaseId']] = result
            else:
                # TCM stores one result per case. A later passing parameter must
                # never hide a failure or skip from another invocation.
                priority = {'PASS': 0, 'SKIPPED': 1, 'FAIL': 2}
                if priority[result['status']] > priority[previous['status']]:
                    previous['status'] = result['status']
                previous['durationMs'] += result['durationMs']
                previous['executedAt'] = min(previous['executedAt'], result['executedAt'])
                if result['errorMessage']:
                    previous['errorMessage'] = '\n\n'.join(filter(None, [
                        previous['errorMessage'], result['errorMessage']]))
        payload['results'] = list(by_case.values())
        (args.output / 'tcm-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
        save('results-payload', payload)
        (evidence_dir / 'index.md').write_text('# Докази прогону\n\n' + '\n'.join(
            '- [' + item['label'] + '](<' + item['file'].removeprefix('evidence/') + '>)' for item in evidence), encoding='utf-8')
    print(json.dumps({key: summary[key] for key in ('counts', 'configurationCounts', 'allureCounts')}, ensure_ascii=False))
    print('cleanup readbacks:', len(cleanups), '; evidence:', len(evidence))


if __name__ == '__main__':
    main()
