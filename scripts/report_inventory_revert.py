"""Summarize actual TestNG/Allure executions; never infer PASS from process exit."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from collections import Counter
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
METHODS = dict((m, (tc, ac)) for tc, _, ac, _, m in re.findall(
    r'^\| (TC-INV-REVERT-(API|UI)-\d+) \| (AC-\d+) \| (\w+)#(\w+) \|',
    (ROOT/'docs/REQ-INV-REVERT.md').read_text(encoding='utf-8'), re.M))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run', type=Path)
    parser.add_argument('--output', type=Path, required=True)
    args = parser.parse_args()
    args.output.mkdir(parents=True, exist_ok=True)
    tree = ET.parse(args.run/'surefire-reports/testng-results.xml')
    methods = tree.findall('.//test-method')
    config = [dict(name=m.get('name'), status=m.get('status'),
                   error=' '.join(m.findtext('exception/message', '').split())[:2500])
              for m in methods if m.get('is-config') == 'true' and m.get('status') != 'PASS']
    records = []
    for method in methods:
        if method.get('is-config') == 'true' or method.get('name') not in METHODS:
            continue
        tc, ac = METHODS[method.get('name')]
        records.append(dict(testId=tc, ac=ac, method=method.get('name'), status=method.get('status'),
                            durationMs=int(method.get('duration-ms', 0)), executedAt=method.get('started-at'),
                            error=' '.join(method.findtext('exception/message', '').split())[:3500]))
    allure = args.run/'allure-results'
    screenshots = []
    evidence = []
    cleanup = []
    # Publish only screenshots; HTTP and user-creation step parameters remain private in target.
    for path in allure.glob('*-result.json'):
        data = json.loads(path.read_text(encoding='utf-8'))
        def visit(node):
            atts = node.get('attachments', [])
            request = next((a for a in atts if a.get('name') == 'HTTP Request'), None)
            if request and (allure/request['source']).exists():
                transcript = (allure/request['source']).read_text(encoding='utf-8')
                if any(term in transcript for term in ['/inventory', '/storages/', '/storage-items/batches', '/resource-operation-history', '/relocations']):
                    # SafeHttpDiagnosticsFilter applies HttpSecretRedactor before creating these attachments.
                    response = next((a for a in atts if a.get('name') == 'HTTP Response'), None)
                    evidence.append('```text\n'+transcript+'\n```')
                    if response and (allure/response['source']).exists():
                        evidence.append('```text\n'+(allure/response['source']).read_text(encoding='utf-8')+'\n```')
            for att in node.get('attachments', []):
                if att.get('name') in ['cleanup verified', 'Client request intervals (monotonic ns)']:
                    value = (allure/att['source']).read_text(encoding='utf-8')
                    if att['name'] == 'cleanup verified': cleanup.append(value)
                    evidence.append(att['name']+'\n\n```text\n'+value+'\n```')
                if att.get('type') == 'image/png':
                    src = allure/att['source']
                    if src.exists():
                        dest = args.output/att['source']
                        shutil.copy2(src, dest)
                        screenshots.append(dict(name=att['name'], path=dest.name))
            for step in node.get('steps', []): visit(step)
        visit(data)
    for path in allure.glob('*-container.json'):
        data = json.loads(path.read_text(encoding='utf-8'))
        for node in data.get('befores', []) + data.get('afters', []): visit(node)
    (args.output/(args.run.name+'-http-evidence.md')).write_text(
        '# Sanitized HTTP evidence — '+args.run.name+'\n\n'+'\n\n'.join(evidence)+'\n', encoding='utf-8')
    grouped = {}
    for record in records: grouped.setdefault(record['testId'], []).append(record)
    results = []
    for tc, entries in grouped.items():
        statuses = [e['status'] for e in entries]
        status = 'FAIL' if 'FAIL' in statuses else 'SKIPPED' if 'SKIP' in statuses else 'PASS'
        results.append(dict(testCaseId=tc, status=status, durationMs=sum(e['durationMs'] for e in entries),
                            executedAt=min(e['executedAt'].split(' ')[0] for e in entries if e['executedAt']),
                            errorMessage='\n'.join(e['error'] for e in entries if e['error']) or None))
    payload = dict(projectId=1, remoteRunId=args.run.name, runName='Інвентаризація: скасування — '+args.run.name,
                   environment='dev', suite='inventory-revert', buildName=args.run.name, results=results)
    report = dict(run=args.run.name, generatedAt=datetime.now(timezone.utc).isoformat(),
                  environment='dev', endpoint='https://dev.cukerochka.sbs/server',
                  totals=dict(Counter(r['status'] for r in records)), configurations=config,
                  executions=records, screenshots=screenshots, verifiedArchivedLocations=sorted(set(cleanup)))
    (args.output/(args.run.name+'-results.json')).write_text(json.dumps(report, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    (args.output/(args.run.name+'-tcm-import.json')).write_text(json.dumps(payload, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    lines = ['# Фактичне виконання '+args.run.name, '', 'ERP dev: `https://dev.cukerochka.sbs/server`.', '',
             'TestNG: '+str(report['totals'])+'. Configuration failures/skips: '+str(len(config))+'.', '']
    for record in records:
        lines += [f"- {record['testId']} → {record['method']} → **{record['status']}**, {record['durationMs']} мс."]
        if record['error']: lines += ['  Причина: '+record['error']]
    lines += ['', '## Конфігураційні результати', '']
    lines += [f"- {c['name']}: {c['status']}; {c['error']}" for c in config] or ['- Помилок немає.']
    lines += ['', '## UI-докази', '']
    lines += [f"- [{s['name']}]({s['path']})" for s in screenshots]
    (args.output/(args.run.name+'-execution.md')).write_text('\n'.join(lines)+'\n', encoding='utf-8')
    print(json.dumps(dict(run=args.run.name, totals=report['totals'], configFailures=len(config), cases=len(results))))


if __name__ == '__main__': main()
