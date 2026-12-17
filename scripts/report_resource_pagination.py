"""Collect actual CPMA-6646 results, safe workbook/screenshots and tracked cleanup evidence."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

from analyze_resource_export_duplicates import read_workbook

ROOT = Path(__file__).resolve().parents[1]


def nodes(root):
    yield root
    for key in ('steps', 'befores', 'afters'):
        for child in root.get(key, []):
            yield from nodes(child)


def collect(run, audit, environment='dev', remote_run_id=None):
    run_id = remote_run_id or run.name.replace('resource-pagination-', 'resource-pagination-dev-', 1)
    allure = run/'allure-results'
    audit.mkdir(parents=True, exist_ok=True)
    evidence = audit/'evidence'
    evidence.mkdir(exist_ok=True)
    results = [json.loads(p.read_text(encoding='utf-8')) for p in allure.glob('*-result.json')]
    containers = [json.loads(p.read_text(encoding='utf-8')) for p in allure.glob('*-container.json')]
    records, workbooks, controls, cleanup = [], [], [], []
    workbook_ids, control_ids = {}, {}
    for result in results:
        match = re.search(r'TC-RES-XLS-ID-(?:API|UI)-\d+', result.get('name', ''))
        assert match, result.get('name')
        tid = match.group()
        records.append(dict(testCaseId=tid,
            status={'passed':'PASS', 'failed':'FAIL', 'broken':'BLOCKED', 'skipped':'SKIPPED'}[result['status']],
            durationMs=result['stop']-result['start'],
            executedAt=datetime.fromtimestamp(result['start']/1000, timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),
            errorMessage=result.get('statusDetails', {}).get('message')))
        for node in nodes(result):
            for attachment in node.get('attachments', []):
                source = allure/attachment['source']
                if source.suffix in ('.png', '.xlsx'):
                    destination = evidence/(tid+'-'+source.name)
                    shutil.copy2(source, destination)
                    if source.suffix == '.xlsx':
                        rows = read_workbook(destination)
                        ids = [rid for _,rid,_ in rows]
                        workbook_ids[tid] = set(ids)
                        positions = {}
                        for row, rid, _ in rows:
                            positions.setdefault(rid, []).append(row)
                        workbooks.append(dict(testId=tid, file=str(destination.relative_to(ROOT)),
                            rows=len(ids), uniqueIds=len(set(ids)), sortedById=ids==sorted(ids),
                            duplicate6346=positions.get(6346, []),
                            duplicates={k:v for k,v in positions.items() if len(v)>1}))
                if attachment['name'] == 'Control catalogue IDs':
                    ids = source.read_text(encoding='utf-8').split(',')
                    control_ids.setdefault(tid, []).append({int(rid) for rid in ids})
                    control_file = evidence/(tid+'-control-'+str(len(control_ids[tid]))+'.md')
                    control_file.write_text('# Control catalogue IDs\n\n```json\n'
                        + json.dumps([int(rid) for rid in ids]) + '\n```\n', encoding='utf-8')
                    controls.append(dict(testId=tid, count=len(ids), unique=len(set(ids)),
                                         file=str(control_file.relative_to(ROOT))))
                if attachment['name'].startswith('Control catalogue unavailable'):
                    (evidence/(tid+'-control-unavailable.md')).write_text('# Control reference unavailable\n\n'
                        + source.read_text(encoding='utf-8'), encoding='utf-8')
    for root in results + containers:
        for node in nodes(root):
            if node.get('name') == 'cleanupExportResources':
                verified = [int(a['name'].split()[-1]) for child in nodes(node)
                            for a in child.get('attachments', []) if a['name'].startswith('Cleanup verified resource ')]
                cleanup.append(dict(status=node.get('status'), verifiedResourceIds=verified))
    assert len(records)==4 and len({r['testCaseId'] for r in records})==4, records
    assert len(cleanup)==2 and all(c['status']=='passed' and len(c['verifiedResourceIds'])==2 for c in cleanup), cleanup
    xml = ET.parse(audit/'surefire-reports/testng-results.xml').getroot()
    configuration_failures = [dict(name=n.get('name'), status=n.get('status')) for n in xml.iter('test-method')
                              if n.get('is-config')=='true' and n.get('status')=='FAIL']
    for workbook in workbooks:
        tid = workbook['testId']
        if tid in control_ids:
            workbook['controlComparisons'] = [dict(exactSetEquality=workbook_ids[tid]==ids,
                missingIds=sorted(ids-workbook_ids[tid]), unexpectedIds=sorted(workbook_ids[tid]-ids))
                for ids in control_ids[tid]]
    summary = dict(runId=run_id, environment=environment, results=records, workbooks=workbooks,
                   controlCatalogues=controls, cleanup=cleanup, configurationFailures=configuration_failures,
                   counts=dict(Counter(r['status'] for r in records)))
    (audit/'results.md').write_text('# Actual TestNG/Allure results\n\n```json\n'
        + json.dumps(summary, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    execution_date=min(r['executedAt'] for r in records).split('T')[0]
    payload = dict(projectId=1, featureId=187, runName='CPMA-6646 resource pagination — '+environment+' ADMIN '+execution_date,
                   environment=environment, remoteRunId=run_id, importSource='RUNNER_FALLBACK',
                   suite='resource-excel-export', buildName=run_id, results=records)
    (run/'tcm-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(counts=summary['counts'], workbooks=workbooks, cleanup=cleanup)), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--run', type=Path, default=ROOT/'target/resource-pagination-20261215-r1')
    p.add_argument('--audit', type=Path, default=ROOT/'docs/audits/2026-12-15/resource-pagination-20261215-r1')
    p.add_argument('--import-environment', choices=['production', 'stage'])
    p.add_argument('--environment', default='dev')
    p.add_argument('--run-id')
    args = p.parse_args()
    if args.import_environment:
        import sync_tcm_product_weight as sync
        sync.AUDIT = args.audit
        sync.import_results(args.import_environment, args.run/'tcm-payload.json', 'REQ-RES-EXPORT-ID')
        for path in args.audit.glob('*-tcm-*-run.json'):
            data = json.loads(path.read_text(encoding='utf-8'))
            path.with_suffix('.md').write_text('# Verified actual run\n\n```json\n'
                + json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
            path.unlink()
    else:
        collect(args.run.resolve(), args.audit.resolve(), args.environment, args.run_id)
