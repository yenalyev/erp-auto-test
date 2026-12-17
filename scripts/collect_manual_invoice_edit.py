"""Collect actual TestNG/Allure execution, PDF/screenshots and TCM import payload."""
import json
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-11/manual-invoice-edit-r1'


def collect(attempt='r1'):
    reports = ROOT / f'target/invoice-edit-dev-{attempt}'
    allure = ROOT / f'target/invoice-edit-dev-{attempt}-allure'
    xml = ET.parse(reports / 'testng-results.xml').getroot()
    evidence = AUDIT / f'evidence-{attempt}'
    evidence.mkdir(parents=True, exist_ok=True)
    summary = ['# Actual execution ' + attempt, '',
               f"TestNG: total={xml.get('total')}; passed={xml.get('passed')}; failed={xml.get('failed')}; skipped={xml.get('skipped')}.", '']
    configs = [m for m in xml.findall('.//test-method') if m.get('is-config') == 'true' and m.get('status') != 'PASS']
    summary += ['Configuration failures/skips: ' + str(len(configs)), '']
    for m in configs:
        summary += [f"- {m.get('name')}: {m.get('status')}; {m.findtext('exception/message', '').strip()[:2000]}"]
    results = []
    for path in sorted(allure.glob('*-result.json')):
        result = json.loads(path.read_text(encoding='utf-8'))
        match = re.search(r'TC-MAN-INV-(?:API|UI)-\d+', result['name'])
        if not match:
            continue
        test_id = match.group()
        status = {'passed': 'PASS', 'failed': 'FAIL', 'broken': 'BLOCKED', 'skipped': 'SKIPPED'}.get(result['status'], 'NOT_RUN')
        message = result.get('statusDetails', {}).get('message', '')
        # The run's TestNG timestamps carry EET (Europe/Kyiv in this December run).
        # Read the recorded local time directly; Windows Python may have no IANA tzdata.
        method = result['name'].split('] ', 1)[-1]
        recorded = [m for m in xml.findall('.//test-method')
                    if m.get('is-config') != 'true' and m.get('name', '').endswith(method)]
        assert len(recorded) == 1, method
        assert recorded[0].get('started-at', '').endswith(' EET'), 'Verify run timezone before importing'
        executed = recorded[0].get('started-at')[:19]
        results.append(dict(testCaseId=test_id, status=status, durationMs=result['stop'] - result['start'],
                            executedAt=executed, errorMessage=message or None))
        summary += [f"## {test_id} — {status}", '', result['name'], '', message, '']

        def visit(node):
            for attachment in node.get('attachments', []):
                source = allure / attachment['source']
                mime = attachment.get('type', '')
                if mime in {'image/png', 'application/pdf'}:
                    name = test_id + '-' + source.name
                    shutil.copy2(source, evidence / name)
                    summary.append(f"- [{attachment['name']}](evidence-{attempt}/{name})")
                elif attachment['name'] in {'Concurrent PUT intervals', 'Client requests in ns'} or attachment['name'].endswith('invoice mutation requests'):
                    summary.extend(['', attachment['name'], '', '```text', source.read_text(encoding='utf-8'), '```', ''])
            for step in node.get('steps', []):
                visit(step)

        visit(result)
        summary.append('')
    assert len(results) == len({r['testCaseId'] for r in results}), 'Duplicate execution requires distinct run ID'
    payload = dict(remoteRunId='manual-invoice-edit-dev-20261211-' + attempt, environment='dev',
                   suite='manual-invoice', runName='Редагування накладних — dev — ' + attempt, results=results)
    (ROOT / f'target/manual-invoice-edit-{attempt}-import.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    (AUDIT / f'results-{attempt}.md').write_text('\n'.join(summary), encoding='utf-8')
    print(json.dumps(dict(attempt=attempt, cases=len(results), statuses={s: sum(r['status'] == s for r in results)
                    for s in {'PASS', 'FAIL', 'BLOCKED', 'SKIPPED'}}, configurationFailures=len(configs))))


if __name__ == '__main__':
    import sys
    collect(sys.argv[1] if len(sys.argv) > 1 else 'r1')
