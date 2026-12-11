"""Collect actual entity-change TestNG/Allure evidence and optionally publish to exact TCM endpoints."""
import argparse
from collections import Counter
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

from sync_tcm_resource_request_row import clients, FEATURE
from sync_tcm_location_region_archive import publish

ROOT = Path(__file__).resolve().parents[1]


def save(path, title, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text('# ' + title + '\n\n```json\n' +
                    json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def mappings():
    result = {}
    for relative in ['functional/change_request/EntityChangeRequestApiTest.java',
                     'ui/EntityChangeRequestUiTest.java', 'ui/ResourceRequestRowUiTest.java']:
        code = (ROOT / 'src/test/java/com/erp/tests' / relative).read_text(encoding='utf-8')
        for test_id, method in re.findall(
                r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void\s+(\w+)\(', code):
            result[method] = test_id
    assert len(result) == 25, len(result)
    return result


def collect(run_dir, audit):
    root = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    methods = mappings()
    configs = [dict(method=n.get('name'), signature=n.get('signature'), status=n.get('status'),
                    message=(n.findtext('exception/message') or '').strip()[:7000])
               for n in root.findall('.//test-method')
               if n.get('is-config') == 'true' and n.get('status') != 'PASS']
    cleanup = [dict(method=n.get('name'), status=n.get('status'))
               for n in root.findall('.//test-method')
               if n.get('is-config') == 'true' and n.get('name') == 'cleanup']
    instances, grouped = [], {}
    for node in root.findall('.//test-method'):
        if node.get('is-config') == 'true':
            continue
        method = node.get('name')
        assert method in methods, 'Unexpected test method: ' + str(method)
        status = {'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[node.get('status')]
        error = (node.findtext('exception/message') or '').strip()
        if status == 'SKIPPED' and configs:
            error += '\nConfiguration failures: ' + json.dumps(configs, ensure_ascii=False)
        entry = dict(testCaseId=methods[method], status=status,
                     durationMs=int(node.get('duration-ms', '0')),
                     executedAt=node.get('started-at', '')[:19], errorMessage=error[:7000] or None)
        instances.append(dict(entry, method=method,
                              parameters=[p.findtext('value') for p in node.findall('./params/param')]))
        previous = grouped.get(entry['testCaseId'])
        if previous:
            previous['durationMs'] += entry['durationMs']
            if {'PASS': 0, 'SKIPPED': 1, 'FAIL': 2}[status] > {'PASS': 0, 'SKIPPED': 1, 'FAIL': 2}[previous['status']]:
                previous.update(status=status, errorMessage=entry['errorMessage'])
        else:
            grouped[entry['testCaseId']] = dict(entry)
    assert instances, 'No actual execution; do not invent a TCM run'
    payload = dict(remoteRunId=run_dir.name, environment='dev', suite='entity-change-requests',
                   runName='Запити на створення/редагування — dev — ' + run_dir.name,
                   results=list(grouped.values()))
    summary = dict(payload=payload, instances=instances, configurationFailures=configs,
                   instanceTotals=dict(Counter(x['status'] for x in instances)), cleanup=cleanup)
    save(audit / 'actual-results.md', 'Фактичні результати ' + run_dir.name, summary)
    audit.mkdir(parents=True, exist_ok=True)
    shutil.copy2(run_dir / 'surefire-reports/testng-results.xml', audit / 'testng-results.xml')
    return payload, summary


def evidence(run_dir, audit):
    source = run_dir / 'allure-results'
    documents = [json.loads(p.read_text(encoding='utf-8')) for p in source.glob('*.json')]
    known_methods = mappings()
    results = [d for d in documents if d.get('fullName', '').startswith('com.erp.tests.')
               and d.get('fullName', '').rsplit('.', 1)[-1] in known_methods]
    containers = [d for d in documents if 'children' in d]
    destination = audit / 'evidence'
    destination.mkdir(parents=True, exist_ok=True)
    lines = ['# Allure: HTTP, UI та cleanup\n',
             'HTTP-вкладення вже пройшли SafeHttpDiagnosticsFilter / HttpSecretRedactor.\n']
    copied = set()

    def attachments(node):
        found = list(node.get('attachments', []))
        for key in ['steps', 'befores', 'afters']:
            for child in node.get(key, []):
                found.extend(attachments(child))
        return found

    for index, result in enumerate(sorted(results, key=lambda d: d.get('start', 0)), 1):
        lines.append('\n## ' + result['name'] + ' — ' + result.get('status', '?') + '\n')
        nodes = [result] + [c for c in containers if result['uuid'] in c['children']]
        for node in nodes:
            for attachment in attachments(node):
                name = attachment['source']
                path = source / name
                if not path.is_file():
                    raise FileNotFoundError(path)
                output = name if path.suffix == '.png' else name + '.md'
                if output not in copied:
                    if path.suffix == '.png':
                        shutil.copy2(path, destination / output)
                    else:
                        (destination / output).write_text('# ' + attachment.get('name', 'Attachment') +
                            '\n\n```text\n' + path.read_text(encoding='utf-8') + '\n```\n', encoding='utf-8')
                    copied.add(output)
                label = attachment.get('name', name).replace('[', '(').replace(']', ')')
                lines.append('- [' + label + '](evidence/' + output + ')')
    (audit / 'evidence-index.md').write_text('\n'.join(lines) + '\n', encoding='utf-8')
    return dict(allureResults=len(results), preservedAttachments=len(copied),
                screenshots=sum(p.endswith('.png') for p in copied))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run-dir', type=Path, required=True)
    parser.add_argument('--audit-dir', type=Path, required=True)
    parser.add_argument('--publish', action='store_true')
    parser.add_argument('--tcm', choices=['all', 'production', 'stage'], default='all')
    args = parser.parse_args()
    payload, summary = collect(args.run_dir, args.audit_dir)
    preserved = evidence(args.run_dir, args.audit_dir)
    print(json.dumps(dict(run=args.run_dir.name, totals=summary['instanceTotals'],
                          configurationFailures=len(summary['configurationFailures']),
                          cleanup=dict(Counter(x['status'] for x in summary['cleanup'])), **preserved)))
    if args.publish:
        failed = False
        for label, client in clients():
            if args.tcm not in ('all', label):
                continue
            try:
                saved = publish(client, payload, FEATURE)
                save(args.audit_dir / (label + '-run-readback.md'), 'TCM execution readback', saved)
                print(label, 'verified run', saved['run']['id'], flush=True)
            except Exception as error:
                failed = True
                save(args.audit_dir / (label + '-publication-blocked.md'), 'TCM publication blocked',
                     dict(endpoint=client.base_url, error=str(error)))
                print(label, type(error).__name__, str(error)[:250], flush=True)
        if failed:
            raise SystemExit(1)


if __name__ == '__main__':
    main()
