"""Synchronize only the ACCOUNTING race AC/case; preserve historical execution evidence."""
import argparse
import json
from pathlib import Path

import sync_tcm_invoice_import as invoice
import sync_tcm_product_weight as shared


def sync(environment, audit):
    invoice.configure()
    core = invoice.core
    core.ACCEPTANCE_CRITERIA = [item for item in core.ACCEPTANCE_CRITERIA if item[0] == 'AC-08']
    core.CASES = [item for item in core.CASES if item['testId'] == 'TC-REL-IP-API-010']
    assert len(core.ACCEPTANCE_CRITERIA) == len(core.CASES) == 1
    client = shared.client(environment)
    path = '/api/ai/projects/1/features/' + invoice.FEATURE
    before = client.request('GET', path)
    case_before = client.request('GET', '/api/ai/projects/1/test-cases/TC-REL-IP-API-010')
    report = core.sync(client)
    after = client.request('GET', path)
    case_after = client.request('GET', '/api/ai/projects/1/test-cases/TC-REL-IP-API-010')
    assert after['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    original_acs = {a['acId']: a['text'] for a in before['acceptanceCriteria'] if a['acId'] != 'AC-08'}
    current_acs = {a['acId']: a['text'] for a in after['acceptanceCriteria']}
    assert all(current_acs[k] == v for k, v in original_acs.items())
    assert current_acs['AC-08'] == core.ACCEPTANCE_CRITERIA[0][1]
    assert case_after['id'] == case_before['id']
    assert case_after['featureId'] == invoice.FEATURE and case_after['acId'] == 'AC-08'
    assert case_after['automation'] and case_after['apiAutomationIds'] == ['TC-REL-IP-API-010']
    for key in ('title', 'description', 'expectedResult', 'steps'):
        assert case_after[key] == core.CASES[0][key]
    output = dict(endpoint=client.base_url, report=report, before=before, caseBefore=case_before,
                  feature=after, case=case_after, readbackVerified=True)
    (audit / f'tcm-{environment}-records.json').write_text(json.dumps(output, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url, featureId=after['id'], testId=case_after['testId'], readbackVerified=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    parser.add_argument('--audit-dir', type=Path, required=True)
    parser.add_argument('--import-results', type=Path)
    args = parser.parse_args()
    audit = args.audit_dir.resolve()
    audit.mkdir(parents=True, exist_ok=True)
    try:
        if args.import_results:
            shared.AUDIT = audit
            shared.import_results(args.environment, args.import_results, invoice.FEATURE)
        else:
            sync(args.environment, audit)
    except Exception as error:
        # No headers, credentials or tokens in diagnostic output.
        output = dict(environment=args.environment, action='import' if args.import_results else 'sync',
                      errorType=type(error).__name__, error=str(error), readbackVerified=False)
        (audit / f'tcm-{args.environment}-blocked.json').write_text(json.dumps(output, ensure_ascii=False, indent=2), encoding='utf-8')
        print(json.dumps(output, ensure_ascii=True))
        raise SystemExit(1)
