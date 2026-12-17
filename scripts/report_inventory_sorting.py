"""Preserve TestNG, sorting requests, cleanup readbacks and UI screenshots in Markdown."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path


def collect(run_dir: Path, audit_dir: Path):
    root = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    lines = [f'# Execution evidence — {run_dir.name}', '',
             f'TestNG: total={root.get("total")}, passed={root.get("passed")}, '
             f'failed={root.get("failed")}, skipped={root.get("skipped")}.', '',
             '| Method | Configuration | Status | Duration ms |', '|---|---|---|---|']
    for method in root.findall('.//test-method'):
        lines.append(f'| {method.get("name")} | {method.get("is-config", "false")} | '
                     f'{method.get("status")} | {method.get("duration-ms")} |')
        message = method.findtext('exception/message')
        if message:
            lines.extend(['', '```text', message.strip(), '```', ''])
    allure = run_dir / 'allure-results'
    media = audit_dir / run_dir.name
    media.mkdir(parents=True, exist_ok=True)
    seen = set()

    def attachments(node):
        for attachment in node.get('attachments', []):
            source = attachment['source']
            if source in seen:
                continue
            seen.add(source)
            name = attachment['name']
            path = allure / source
            if attachment.get('type') == 'image/png':
                shutil.copyfile(path, media / source)
                lines.extend(['', f'![{name}]({run_dir.name}/{source})', ''])
            elif name == 'Sort request and response':
                value = json.loads(path.read_text(encoding='utf-8'))
                lines.extend(['', f'### {name}', '', '```json',
                              json.dumps(value, ensure_ascii=False, indent=2), '```', ''])
            elif name.startswith('Sorting cleanup location') or name.startswith('Sorting owned location'):
                lines.extend(['', f'- {name}: {path.read_text(encoding="utf-8")}'])
        for child in node.get('steps', []):
            attachments(child)

    for path in sorted(allure.glob('*-result.json')):
        result = json.loads(path.read_text(encoding='utf-8'))
        lines.extend(['', f'## {result.get("name")} — {result.get("status")}', ''])
        attachments(result)
    for path in sorted(allure.glob('*-container.json')):
        container = json.loads(path.read_text(encoding='utf-8'))
        for fixture in container.get('befores', []) + container.get('afters', []):
            if fixture.get('name', '').startswith('cleanup'):
                lines.extend(['', f'## {fixture["name"]} — {fixture.get("status")}', ''])
                attachments(fixture)
    audit_dir.mkdir(parents=True, exist_ok=True)
    (audit_dir / (run_dir.name + '-evidence.md')).write_text('\n'.join(lines) + '\n', encoding='utf-8')
    shutil.copyfile(run_dir / 'surefire-reports/testng-results.xml', audit_dir / (run_dir.name + '-testng.xml'))
    print(run_dir.name, {key: root.get(key) for key in ['total', 'passed', 'failed', 'skipped']})


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run-dir', type=Path, action='append', required=True)
    parser.add_argument('--audit-dir', type=Path, required=True)
    args = parser.parse_args()
    for directory in args.run_dir:
        collect(directory, args.audit_dir)
