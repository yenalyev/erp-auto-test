"""Extract only observed Allure/TestNG results and non-sensitive feature evidence."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--run', required=True)
    parser.add_argument('--allure-dir', type=Path)
    parser.add_argument('--expected-count', type=int, default=6)
    parser.add_argument('--suite', default='production-alternative-batches')
    args = parser.parse_args()
    output = args.output.resolve()
    allure = args.allure_dir.resolve() if args.allure_dir else output / 'allure-results'
    assert output.is_relative_to(ROOT / 'target')
    payload = json.loads(re.search(r'```json\n(.*?)\n```',
        (AUDIT / 'alternative-batches-tcm-payload.md').read_text(encoding='utf-8'), re.S)[1])
    methods = {c['description'].split(';')[0].split('#')[-1]: c['testId'] for c in payload['cases']}
    evidence = AUDIT / (args.run + '-evidence')
    evidence.mkdir(exist_ok=True)
    results = []
    lines = ['# ' + args.run, '', 'ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.', '']

    def attachments(node):
        for attachment in node.get('attachments', []):
            if (attachment.get('type') == 'image/png' or 'batch comparison' in attachment['name']
                    or attachment['name'] in ('Alternative batch cleanup', 'Concurrent production responses and overlap',
                                              'Concurrent UI production requests and overlap',
                                              'Batch inspector actual response', 'UI recovery after planned 400',
                                              'Production save request', 'Production save response')):
                source = allure / attachment['source']
                if source.is_file():
                    target = evidence / source.name
                    shutil.copy2(source, target)
                    lines.append(f"- [{attachment['name']}]({evidence.name}/{target.name})")
        for key in ('steps', 'befores', 'afters'):
            for child in node.get(key, []):
                attachments(child)

    for file in sorted(allure.glob('*-result.json')):
        result = json.loads(file.read_text(encoding='utf-8'))
        method = result.get('fullName', '').rsplit('.', 1)[-1]
        if method not in methods:
            continue
        status = {'passed': 'PASS', 'failed': 'FAIL', 'broken': 'FAIL', 'skipped': 'SKIPPED'}[result['status']]
        message = result.get('statusDetails', {}).get('message')
        results.append(dict(testCaseId=methods[method], status=status,
            durationMs=result['stop'] - result['start'],
            # This audit is bound to 2026-10-27: Kyiv UTC+02, also verified in Maven timestamps.
            executedAt=datetime.fromtimestamp(result['start'] / 1000, timezone(timedelta(hours=2))).isoformat(timespec='seconds')[:19],
            errorMessage=message if status != 'PASS' else None))
        lines.extend([f"## {methods[method]} — {status}", '', f"`{method}`", ''])
        if message:
            lines.extend(['```text', message, '```', ''])
        attachments(result)
        lines.append('')
    assert len(results) == args.expected_count and len({r['testCaseId'] for r in results}) == args.expected_count, 'Unexpected actual test result count'
    xml_path = output / 'surefire-reports/testng-results.xml'
    tree = ET.parse(xml_path)
    config_failures = [m for m in tree.findall('.//test-method') if m.get('is-config') == 'true' and m.get('status') == 'FAIL']
    lines.extend(['## Підсумок', '', str(dict(Counter(r['status'] for r in results))), '',
                  f'Configuration failures: {len(config_failures)}.', ''])
    for failure in config_failures:
        lines.extend([f"- {failure.get('name')}: {failure.findtext('exception/message', '').strip()}", ''])
    shutil.copy2(xml_path, evidence / 'testng-results.xml')
    for file in allure.glob('*-container.json'):
        attachments(json.loads(file.read_text(encoding='utf-8')))
    body = dict(projectId=1, featureId=118, environment='dev', remoteRunId=args.run,
        runName='Виготовлення за день: альтернативні групи та автоматична партія',
        suite=args.suite, buildName='Maven / erp-auto-test', results=results)
    lines.extend(['## TCM import', '', '```json', json.dumps(body, ensure_ascii=False, indent=2), '```', ''])
    destination = AUDIT / (args.run + '.md')
    destination.write_text('\n'.join(lines), encoding='utf-8')
    print(json.dumps({'report': str(destination), 'counts': dict(Counter(r['status'] for r in results)),
                      'configurationFailures': len(config_failures), 'results': results}, ensure_ascii=False))


if __name__ == '__main__':
    main()
