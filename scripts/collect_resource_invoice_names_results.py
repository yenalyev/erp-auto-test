"""Collect actual TestNG statuses and selected Allure evidence; never infer PASS from a process exit."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from datetime import datetime
from pathlib import Path
from sync_tcm_resource_invoice_names import AUDIT, SPECS


def collect(output, run_id, audit):
    xml = output / 'surefire-reports/testng-results.xml'
    root = ET.parse(xml).getroot()
    method_ids = {s[3]: 'TC-RES-INAMES-' + s[0] for s in SPECS}
    results = []
    configs = []
    for clazz in root.findall('.//class'):
        for method in clazz.findall('test-method'):
            if method.get('is-config') == 'true':
                configs.append(dict(className=clazz.get('name'), method=method.get('name'), status=method.get('status')))
                continue
            if method.get('name') not in method_ids:
                continue
            # TestNG emits local time in Europe/Kyiv.
            raw_stamp = method.get('started-at')
            local_stamp, zone = raw_stamp.rsplit(' ', 1)
            assert zone in ('EET', 'EEST'), ('Expected Kyiv local time', raw_stamp)
            stamp = datetime.fromisoformat(local_stamp).isoformat()
            message = method.findtext('exception/message')
            results.append(dict(testCaseId=method_ids[method.get('name')], status={'SKIP': 'SKIPPED'}.get(method.get('status'), method.get('status')),
                                durationMs=int(method.get('duration-ms', 0)), executedAt=stamp,
                                errorMessage=message.strip()[:6000] if message else None))
    assert len(results) == len(method_ids), (len(results), len(method_ids))
    assert len({r['testCaseId'] for r in results}) == len(results)
    audit.mkdir(parents=True, exist_ok=True)
    shutil.copy2(xml, audit / f'{run_id}-testng-results.xml')
    evidence = audit / run_id
    evidence.mkdir(exist_ok=True)
    records = []
    cleanup = []

    def visit(node, owner):
        for attachment in node.get('attachments', []):
            source = output / 'allure-results' / attachment['source']
            label = attachment.get('name', '')
            if source.is_file() and (source.suffix == '.png' or label.startswith(('Cleanup ', 'Owned invoice-name data', 'Actual invoice-match text', 'Resource card text', 'Текст картки'))):
                safe_label = re.sub(r'[^\w .-]', '_', label)[:110]
                dest = evidence / (safe_label + '-' + source.name)
                shutil.copy2(source, dest)
                records.append(dict(owner=owner, label=label, file=dest.relative_to(audit).as_posix()))
                if label.startswith('Cleanup '):
                    cleanup.append(dict(label=label, value=source.read_text(encoding='utf-8')))
        for key in ('steps', 'befores', 'afters'):
            for child in node.get(key, []):
                visit(child, owner)

    allure = []
    for path in (output / 'allure-results').glob('*.json'):
        data = json.loads(path.read_text(encoding='utf-8'))
        owner = data.get('fullName', data.get('name', path.name))
        visit(data, owner)
        if path.name.endswith('-result.json'):
            allure.append(dict(name=data.get('name'), fullName=data.get('fullName'), status=data.get('status')))

    payload = dict(projectId=1, remoteRunId=run_id, environment='dev', suite='resource-invoice-names',
                   runName='Довідник ресурсів — назви з накладних, dev', results=results)
    (audit / f'{run_id}-tcm-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    counts = {s: sum(r['status'] == s for r in results) for s in ['PASS', 'FAIL', 'SKIPPED']}
    details = dict(runId=run_id, counts=counts, configurationFailures=[c for c in configs if c['status'] != 'PASS'], results=results,
                   allure=allure, cleanupReadbacks=cleanup, evidence=records)
    (audit / f'{run_id}-evidence.md').write_text('# Фактичні результати та докази\n\n```json\n' + json.dumps(details, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(runId=run_id, counts=counts, configurationFailures=details['configurationFailures'], screenshots=sum(r['file'].endswith('.png') for r in records), cleanupReadbacks=len(cleanup)), ensure_ascii=False))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path, default=Path('target/resource-invoice-names-dev-20261125-r1'))
    parser.add_argument('--run-id', required=True)
    parser.add_argument('--audit-dir', type=Path, default=AUDIT)
    args = parser.parse_args()
    collect(args.output, args.run_id, args.audit_dir)
