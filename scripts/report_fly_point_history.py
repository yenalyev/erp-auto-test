"""Preserve actual TestNG results and selected sanitized Allure evidence as Markdown/PNG."""
import argparse
import json
import re
import shutil
from pathlib import Path
from xml.etree import ElementTree as ET


def collect(run_dir, audit_dir, tag):
    source = run_dir / 'surefire' / 'testng-results.xml'
    if not source.exists():
        source = run_dir / 'surefire-reports' / 'testng-results.xml'
    root = ET.parse(source).getroot()
    audit_dir.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(source, audit_dir / (tag + '-testng.xml'))
    methods = []
    for clazz in root.findall('.//class'):
        for method in clazz.findall('test-method'):
            methods.append(dict(className=clazz.get('name'), method=method.get('name'),
                configuration=method.get('is-config') == 'true', status=method.get('status'),
                durationMs=method.get('duration-ms'),
                message=(method.findtext('exception/message') or '').strip()))
    summary = dict(counts=root.attrib, methods=methods)
    (audit_dir / (tag + '-results.md')).write_text('# ' + tag + ' — фактичні результати\n\n```json\n'
        + json.dumps(summary, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    evidence = audit_dir / tag
    evidence.mkdir(exist_ok=True)
    allure = run_dir / 'allure'
    if not allure.exists():
        allure = run_dir / 'allure-results'
    for result in allure.glob('*-result.json'):
        test = json.loads(result.read_text(encoding='utf-8'))
        match = re.match(r'\[([A-Z\d-]+)\]', test['name'])
        if match:
            key = match.group(1)
        else:
            # A supported -Dtest rerun has no suite TestCaseIdListener; use source metadata.
            clazz, _, method = test.get('fullName', '').rpartition('.')
            source = Path(__file__).resolve().parents[1] / 'src/test/java' / (clazz.replace('.', '/') + '.java')
            if not source.exists():
                continue
            ids = {name: case for case, name in re.findall(
                r'@TestCaseId\((?:value\s*=\s*)?"([A-Z\d-]+)"[^;]*?public\s+void\s+(\w+)\(',
                source.read_text(encoding='utf-8'))}
            key = ids.get(method)
            if not key:
                continue
        attachments = []

        def visit(node):
            for attachment in node.get('attachments', []):
                if (attachment['type'] == 'image/png' or
                    attachment['name'].startswith(('Історія точки', 'Інтервали', 'Стан запитів',
                                                   'Результати конкурентної видачі', 'Власне джерело',
                                                   'Cleanup джерела', 'Журнал власного списання', 'Денні залишки',
                                                   'Час очікування поправок', 'Знімки власного залишку',
                                                   'Початковий знімок власного залишку', 'Стан поправок власного залишку'))):
                    attachments.append(attachment)
            for step in node.get('steps', []):
                visit(step)

        visit(test)
        links = []
        for index, attachment in enumerate(attachments, 1):
            original = allure / attachment['source']
            suffix = '.png' if attachment['type'] == 'image/png' else '.md'
            name = f'{key}-{index:02d}{suffix}'
            if suffix == '.png':
                shutil.copyfile(original, evidence / name)
            else:
                text = original.read_text(encoding='utf-8')
                language = 'json' if attachment['type'] == 'application/json' else 'text'
                (evidence / name).write_text('# ' + attachment['name'] + '\n\n```' + language
                    + '\n' + text + '\n```\n', encoding='utf-8')
            links.append(f'- {attachment["name"]}: [{name}]({name}).')
        (evidence / (key + '.md')).write_text('# ' + key + '\n\nФактичний Allure status: '
            + test['status'] + '.\n\n' + '\n'.join(links) + '\n', encoding='utf-8')
    print(tag, root.attrib)
    for method in methods:
        if not method['configuration'] or method['status'] != 'PASS' or 'cleanup' in method['method'].lower():
            print(method['method'], method['status'], method['message'][:1200])


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run-dir', required=True, type=Path)
    parser.add_argument('--audit-dir', required=True, type=Path)
    parser.add_argument('--tag', required=True)
    args = parser.parse_args()
    collect(args.run_dir, args.audit_dir, args.tag)
