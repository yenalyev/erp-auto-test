"""Preserve TestNG truth, linked Allure evidence and cleanup for supplier invoice runs."""
import argparse
from collections import Counter
from datetime import datetime
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]


def walk(node):
    yield node
    for key in ('steps', 'befores', 'afters'):
        for child in node.get(key, []):
            yield from walk(child)


def write_record(path, title, value):
    path.write_text('# ' + title + '\n\n```json\n' +
                    json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def collect(output, audit, expected_ids=None):
    audit.mkdir(parents=True, exist_ok=True)
    run_id = output.name
    destination = audit / run_id
    destination.mkdir(exist_ok=True)
    methods = {}
    for relative in ('functional/invoice/SupplierInvoiceFlowApiTest.java', 'ui/SupplierInvoiceFlowUiTest.java'):
        source = (ROOT / 'src/test/java/com/erp/tests' / relative).read_text(encoding='utf-8')
        for test_id, method in re.findall(r'@TestCaseId\("(TC-SIF-[^"]+)"\)(?:(?!@TestCaseId).)*?public void (\w+)\(', source, re.S):
            methods[method] = test_id
    testng = ET.parse(output / 'surefire-reports/testng-results.xml').getroot()
    results, configs = [], []
    for cls in testng.findall('.//class'):
        for method in cls.findall('test-method'):
            item = dict(method=cls.get('name') + '#' + method.get('name'), status=method.get('status'),
                        durationMs=int(method.get('duration-ms', '0')),
                        errorMessage=(method.findtext('exception/message') or '').strip() or None)
            trace = (method.findtext('exception/full-stacktrace') or '').strip()
            if trace:
                item['errorTrace'] = trace
            if method.get('is-config') == 'true':
                configs.append(item)
            elif method.get('name') in methods:
                item['testCaseId'] = methods[method.get('name')]
                item['status'] = {'SKIP': 'SKIPPED'}.get(item['status'], item['status'])
                results.append(item)
    assert results and len(results) == len({r['testCaseId'] for r in results})
    allure_dir = output / 'allure-results'
    objects = [json.loads(p.read_text(encoding='utf-8')) for p in allure_dir.glob('*-result.json')]
    by_uuid = {}
    for result in objects:
        match = re.search(r'TC-SIF-(?:API|UI)-\d+', result.get('name', ''))
        if match:
            by_uuid[result['uuid']] = match.group()
    evidence, cleanup, timing = {}, [], {}

    def preserve(node):
        found = []
        for step in walk(node):
            for attachment in step.get('attachments', []):
                src = allure_dir / attachment['source']
                if not src.is_file():
                    continue
                label = attachment.get('name', '')
                # Fixture evidence includes scoped response bodies; generic HTTP dumps can include session headers.
                if label in ('HTTP Request', 'HTTP Response'):
                    continue
                target = destination / (src.name if src.suffix in ('.png', '.xlsx', '.xls', '.pdf') else src.stem + '.md')
                if not target.exists():
                    if src.suffix in ('.png', '.xlsx', '.xls', '.pdf'):
                        shutil.copy2(src, target)
                    else:
                        target.write_text('# ' + label + '\n\n```\n' + src.read_text(encoding='utf-8', errors='replace') + '\n```\n', encoding='utf-8')
                found.append(dict(name=label, path=target.relative_to(audit).as_posix()))
        return found

    for obj in objects:
        tc = by_uuid.get(obj['uuid'])
        if tc:
            evidence.setdefault(tc, []).extend(preserve(obj))
            # Same host-local clock as the TestNG listener; this workspace uses Europe/Kyiv.
            timing[tc] = datetime.fromtimestamp(obj['start'] / 1000).isoformat(timespec='seconds')
    for path in allure_dir.glob('*-container.json'):
        container = json.loads(path.read_text(encoding='utf-8'))
        ids = [by_uuid[c] for c in container.get('children', []) if c in by_uuid]
        if not ids:
            continue
        attachments = preserve(container)
        for tc in ids:
            evidence.setdefault(tc, []).extend(attachments)
        for node in walk(container):
            if node.get('name') in ('cleanupInvoiceFlow', 'cleanupFlow'):
                cleanup.append(dict(testCaseIds=ids, method=node['name'], status=node.get('status'),
                                    error=node.get('statusDetails', {}).get('message'),
                                    evidence=[a for a in attachments if 'cleanup' in a['name'].lower()]))
    for result in results:
        result['evidence'] = list({a['path']: a for a in evidence.get(result['testCaseId'], [])}.values())
    failures = [c for c in configs if c['status'] != 'PASS']
    selected = set(expected_ids) if expected_ids else set(methods.values())
    assert {r['testCaseId'] for r in results}.issubset(selected), 'Unexpected test outside selected run scope'
    missing = sorted(selected - {r['testCaseId'] for r in results})
    summary = dict(runId=run_id, counts=dict(Counter(r['status'] for r in results)), testngTotals=testng.attrib,
                   results=results, selectedTestCaseIds=sorted(selected), missing=missing,
                   configurationFailures=failures, cleanup=cleanup)
    write_record(audit / (run_id + '-results.md'), 'Фактичні результати TestNG та cleanup', summary)
    lines = ['# Докази прогону ' + run_id, '']
    for result in sorted(results, key=lambda r: r['testCaseId']):
        lines += ['## ' + result['testCaseId'] + ' — ' + result['status'], '', result['method'], '']
        if result['errorMessage']:
            lines += ['```', result.get('errorTrace') or result['errorMessage'], '```', '']
        lines += ['- [' + a['name'] + '](' + a['path'] + ')' for a in result['evidence']]
        lines.append('')
    (audit / (run_id + '-evidence.md')).write_text('\n'.join(lines), encoding='utf-8')
    payload = dict(projectId=1, remoteRunId=run_id, environment='dev', suite='supplier-invoices',
                   runName='CPMA-1259 — документообіг накладних — dev', buildName=run_id,
                   results=[{**{k: r[k] for k in ('testCaseId', 'status', 'durationMs', 'errorMessage')},
                             **({'executedAt': timing[r['testCaseId']]} if r['testCaseId'] in timing else {})} for r in results])
    # Machine input stays in target; reviewable text artifacts use Markdown.
    (output / 'tcm-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    write_record(audit / (run_id + '-payload.md'), 'TCM import payload', payload)
    print(json.dumps(dict(run=run_id, counts=summary['counts'], missing=missing, configFailures=len(failures),
                          cleanup=dict(Counter(c['status'] for c in cleanup)), evidence=sum(len(r['evidence']) for r in results))))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--audit-dir', type=Path, required=True)
    parser.add_argument('--test-id', action='append', help='Expected IDs for a maintained-suite group rerun')
    args = parser.parse_args()
    collect(args.output.resolve(), args.audit_dir.resolve(), args.test_id)
