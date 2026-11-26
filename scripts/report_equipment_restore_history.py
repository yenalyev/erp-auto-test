"""Archive actual TestNG/Allure evidence and prepare a deduplicated TCM import payload."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from collections import Counter, defaultdict
from datetime import datetime
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'
MAPPING = dict(restorePersistsInBothHistories='TC-EQRH-API-001', repeatedCyclesPreserveHistory='TC-EQRH-API-002',
               anonymousRestoreCannotMutate='TC-EQRH-API-003', restoreDoesNotLeakAcrossLocations='TC-EQRH-API-004',
               concurrentRestoreHasOneTransition='TC-EQRH-API-005', restoreVisibleAfterReopen='TC-EQRH-UI-001')

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--run', required=True)
    args = parser.parse_args()
    run = ROOT / 'target' / args.run
    source = run / 'surefire-reports/testng-results.xml'
    tree = ET.parse(source).getroot()
    methods = []
    grouped = defaultdict(list)
    for cls in tree.findall('.//class'):
        for method in cls.findall('test-method'):
            error = method.find('exception/message')
            entry = dict(className=cls.get('name'), method=method.get('name'), status=method.get('status'),
                         config=method.get('is-config') == 'true', durationMs=int(method.get('duration-ms', '0')),
                         startedAt=method.get('started-at'), parameters=[v.text or '' for v in method.findall('params/param/value')],
                         error='' if error is None else ''.join(error.itertext()).strip())
            methods.append(entry)
            if not entry['config'] and entry['method'] in MAPPING:
                grouped[MAPPING[entry['method']]].append(entry)
    evidence = AUDIT / (args.run + '-evidence')
    evidence.mkdir(parents=True, exist_ok=True)
    shutil.copy2(source, evidence / 'testng-results.xml')
    attachment_index = []
    for path in (run / 'allure-results').glob('*-result.json'):
        result = json.loads(path.read_text(encoding='utf-8'))
        def walk(node):
            for att in node.get('attachments', []):
                if any(key in att['name'].lower() for key in ('history', 'cleanup', 'concurrent', 'tc-eqrh')):
                    source_file = run / 'allure-results' / att['source']
                    if source_file.exists():
                        shutil.copy2(source_file, evidence / source_file.name)
                        attachment_index.append(dict(test=result.get('name'), **att))
            for step in node.get('steps', []): walk(step)
        walk(result)
    # Cleanup is an after-method fixture and appears in Allure containers.
    for path in (run / 'allure-results').glob('*-container.json'):
        container = json.loads(path.read_text(encoding='utf-8'))
        for after in container.get('afters', []):
            def copy_cleanup(node):
                for att in node.get('attachments', []):
                    if 'cleanup' in att['name'].lower():
                        source_file = run / 'allure-results' / att['source']
                        if source_file.exists():
                            shutil.copy2(source_file, evidence / source_file.name)
                            attachment_index.append(dict(test='cleanup', **att))
                for step in node.get('steps', []): copy_cleanup(step)
            copy_cleanup(after)
    (evidence / 'attachments.json').write_text(json.dumps(attachment_index, ensure_ascii=False, indent=2), encoding='utf-8')
    actual = [m for m in methods if not m['config']]
    summary = dict(run=args.run, totals=dict(Counter(m['status'] for m in actual)),
                   configurationFailures=[m for m in methods if m['config'] and m['status'] != 'PASS'], methods=methods)
    (AUDIT / (args.run + '-summary.json')).write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
    results = []
    for testid, entries in grouped.items():
        statuses = {m['status'] for m in entries}
        status = 'FAIL' if 'FAIL' in statuses else 'SKIPPED' if 'SKIP' in statuses else 'PASS'
        errors = [str(m['parameters']) + ': ' + m['error'] for m in entries if m['status'] != 'PASS']
        stamp = max(m['startedAt'] for m in entries)
        stamp = re.sub(r' (?:EET|EEST|UTC)$', '', stamp)
        executed = datetime.fromisoformat(stamp)
        if executed.tzinfo:
            from zoneinfo import ZoneInfo
            executed = executed.astimezone(ZoneInfo('Europe/Kyiv')).replace(tzinfo=None)
        results.append(dict(testCaseId=testid, status=status, durationMs=sum(m['durationMs'] for m in entries),
                            executedAt=executed.isoformat(timespec='seconds'), errorMessage='\n'.join(errors)[:3500] or None))
    assert results, 'Do not publish a nonexistent execution'
    body = dict(projectId=1, remoteRunId=args.run, environment='dev', suite='equipment-restore-history',
                runName='Повернення зі списання — ' + args.run, results=results)
    (AUDIT / (args.run + '-import.json')).write_text(json.dumps(body, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(run=args.run, totals=summary['totals'], configurationFailures=len(summary['configurationFailures']),
                          results=results, attachments=len(attachment_index)), ensure_ascii=True))

if __name__ == '__main__': main()
