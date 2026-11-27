"""Preserve TestNG and selected Allure evidence; emit exact invocation/configuration statuses."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-28'

def main():
    global AUDIT
    parser = argparse.ArgumentParser()
    parser.add_argument('report', type=Path)
    parser.add_argument('--run', required=True)
    parser.add_argument('--allure', type=Path, default=ROOT / 'target/allure-results')
    parser.add_argument('--audit-dir', type=Path, default=AUDIT)
    args = parser.parse_args()
    AUDIT = args.audit_dir
    root = ET.parse(args.report).getroot()
    methods = []
    for cls in root.findall('.//class'):
        for method in cls.findall('test-method'):
            if not any(name in cls.get('name', '') for name in ('EquipmentComment', 'RegressionSuiteCompleteness', 'EquipmentModelArchiveApiTest')):
                continue
            error = method.findtext('exception/message') or ''
            methods.append(dict(className=cls.get('name'), method=method.get('name'), status=method.get('status'),
                                config=method.get('is-config') == 'true', durationMs=int(method.get('duration-ms', 0)),
                                startedAt=method.get('started-at'), parameters=[p.findtext('value') for p in method.findall('params/param')],
                                error=error.strip()))
    out = dict(run=args.run, totals=dict(root.attrib), methods=methods)
    AUDIT.mkdir(parents=True, exist_ok=True)
    destination = AUDIT / f'equipment-comments-{args.run}-testng.xml'
    if args.report.resolve() != destination.resolve(): shutil.copy2(args.report, destination)
    (AUDIT / f'equipment-comments-{args.run}-summary.json').write_text(json.dumps(out, ensure_ascii=False, indent=2), encoding='utf-8')
    evidence = AUDIT / f'equipment-comments-{args.run}-evidence'
    evidence.mkdir(exist_ok=True)
    cleanup = []
    def visit(node):
        for attachment in node.get('attachments', []):
            name = attachment.get('name', '')
            if ('history' in name.lower() and name.startswith('Equipment ')) or name.startswith('TC-EQC-') or 'comments cleanup' in name or name in ('Recovered owned equipment transit', 'Concurrent intervals'):
                source = args.allure / attachment['source']
                if source.exists():
                    shutil.copy2(source, evidence / source.name)
                    if 'comments cleanup' in name: cleanup.append(source.read_text(encoding='utf-8'))
        for child in node.get('steps', []) + node.get('befores', []) + node.get('afters', []): visit(child)
    ids = set()
    for path in args.allure.glob('*-result.json'):
        if path.stat().st_mtime < time.time() - 7200: continue
        node = json.loads(path.read_text(encoding='utf-8'))
        if 'EquipmentComment' in node.get('fullName', '') or 'EquipmentModelArchiveApiTest' in node.get('fullName', ''):
            ids.add(node['uuid']); shutil.copy2(path, evidence / path.name); visit(node)
    for path in args.allure.glob('*-container.json'):
        if path.stat().st_mtime < time.time() - 7200: continue
        node = json.loads(path.read_text(encoding='utf-8'))
        if ids.intersection(node.get('children', [])):
            shutil.copy2(path, evidence / path.name); visit(node)
    (evidence / 'cleanup.json').write_text(json.dumps(cleanup, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(totals=out['totals'], methods=[dict(method=m['method'], status=m['status'], config=m['config'],
                       parameters=m['parameters'], error=m['error'][:900]) for m in methods if not m['config'] or m['status'] != 'PASS'],
                       cleanup=cleanup), ensure_ascii=True))

if __name__ == '__main__': main()
