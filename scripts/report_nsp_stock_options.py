"""Summarize one actual NSP stock-options execution and prepare its idempotent TCM import."""
import argparse
import hashlib
import json
from pathlib import Path
import xml.etree.ElementTree as ET

from sync_tcm_nsp_stock_options import SPECS

ROOT = Path(__file__).resolve().parents[1]


def write_evidence(path, title, value):
    path.write_text('# ' + title + '\n\n```json\n' +
                    json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def report(audit, run_id):
    tree = ET.parse(audit / 'surefire/testng-results.xml').getroot()
    ids = {spec[3]: 'TC-NSP-STOCK-' + spec[0] for spec in SPECS}
    rows, configs = [], []
    for method in tree.findall('.//test-method'):
        message = (method.findtext('exception/message') or '').strip()
        if method.get('is-config') == 'true':
            configs.append(dict(method=method.get('name'), status=method.get('status'),
                                message=message or None))
            continue
        name = method.get('name')
        if name not in ids:
            raise AssertionError('Unexpected test method: ' + str(name))
        rows.append(dict(testCaseId=ids[name],
                         status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[method.get('status')],
                         durationMs=int(method.get('duration-ms', '0')),
                         executedAt=method.get('started-at').split(' ')[0],
                         errorMessage=message[:10000] or None))
    assert len(rows) == len(ids) and len({r['testCaseId'] for r in rows}) == len(ids)
    payload = dict(remoteRunId=run_id, runName=run_id, environment='dev',
                   suite='non-series-stock-options', buildName='CPMA-6671 dev retest', results=rows)
    write_evidence(audit / 'tcm-import.md', 'Actual results for TCM import', payload)

    screenshots, archived = [], {}

    def visit(node, owner, cleanup=False):
        for attachment in node.get('attachments', []):
            source = audit / 'allure' / attachment['source']
            if attachment.get('type') == 'image/png':
                screenshots.append(dict(test=owner, name=attachment['name'], file='allure/' + attachment['source']))
            if cleanup and attachment.get('name') == 'HTTP Response':
                raw = source.read_text(encoding='utf-8', errors='replace')
                # HTTP attachments contain headers followed by a JSON body. Never include headers in the report.
                for separator in ('\n\n', '\r\n\r\n'):
                    body = raw.partition(separator)[2].strip()
                    if body:
                        break
                try:
                    value = json.loads(body)
                except (ValueError, UnboundLocalError):
                    continue
                if isinstance(value, dict) and str(value.get('name', '')).startswith('nsp-stock-') and value.get('active') is False:
                    archived[str(value['id']) + ':' + value['name']] = dict(id=value['id'], name=value['name'], active=False)
        for child in node.get('steps', []):
            visit(child, owner, cleanup)

    for file in (audit / 'allure').glob('*-result.json'):
        result = json.loads(file.read_text(encoding='utf-8'))
        visit(result, result.get('fullName', result.get('name')))
    for file in (audit / 'allure').glob('*-container.json'):
        container = json.loads(file.read_text(encoding='utf-8'))
        for after in container.get('afters', []):
            if after.get('name') in ('cleanupStockData', 'cleanupOptionsData'):
                visit(after, after['name'], True)
    counts = {status: sum(row['status'] == status for row in rows) for status in ('PASS', 'FAIL', 'SKIPPED')}
    failures = [c for c in configs if c['status'] != 'PASS']
    write_evidence(audit / 'execution.md', 'Execution results and screenshots',
                   dict(testng=tree.attrib, counts=counts, configurationFailures=failures, results=rows, screenshots=screenshots))
    cleanup = [c for c in configs if c['method'] in ('cleanupStockData', 'cleanupOptionsData', 'globalTeardown')]
    write_evidence(audit / 'cleanup.md', 'Actual cleanup configurations and archived owned records',
                   dict(configurations=cleanup, archivedRecords=list(archived.values())))
    paths = [
        'src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java',
        'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesStockOptionsApiTest.java',
        'src/main/java/com/erp/fixtures/NonSeriesStockOptionsFixture.java',
        'src/main/java/com/erp/pages/NonSeriesProductionFormPage.java',
        'src/test/resources/suites/non-series-stock-options.xml',
    ]
    write_evidence(audit / 'tested-source-hashes.md', 'Tested source SHA-256',
                   {path: hashlib.sha256((ROOT / path).read_bytes()).hexdigest() for path in paths})
    print(json.dumps(dict(counts=counts, configurationFailures=len(failures),
                          archivedRecords=len(archived), screenshots=len(screenshots))))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--run-id', required=True)
    args = parser.parse_args()
    report(args.audit, args.run_id)
