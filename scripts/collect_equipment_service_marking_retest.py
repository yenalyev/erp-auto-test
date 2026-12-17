"""Collect the category-independent marking and service-classification blocker checks."""
import json
import argparse
import collect_equipment_service_request_results as core

def read(path):
    return json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('--remote-category-ui',action='store_true');args=parser.parse_args()
    baseline=core.ROOT/('docs/audits/2026-12-17/equipment-service-requests-marking-r1' if args.remote_category_ui else 'docs/audits/2026-12-17/equipment-service-requests-cancellation-r1')
    core.AUDIT=core.ROOT/('docs/audits/2026-12-17/equipment-service-requests-remote-category-ui-r1' if args.remote_category_ui else 'docs/audits/2026-12-17/equipment-service-requests-marking-r1')
    core.RUN_DATE='20261217';core.RUNS=[('remote-category-ui-r1','REQ-EQU-SREQ')] if args.remote_category_ui else [('marking-r1','REQ-EQU-SREQ'),('marking-r2','REQ-EQU-SREQ')]
    core.collect()
    current=read(core.AUDIT/'execution-summary.md')
    expected={'TC-EQU-SREQ-UI-016'} if args.remote_category_ui else {'TC-EQU-SREQ-UI-003','TC-EQU-SREQ-UI-004','TC-EQU-SREQ-UI-015'}
    assert set(current['latest'])==expected
    prior=read(baseline/'combined-latest-results.md')
    latest={k:dict(v,provenance='previous invocation',baselineEvidence=str((baseline/'combined-latest-results.md').relative_to(core.ROOT))) for k,v in prior['latest'].items()}
    latest.update({k:dict(v,provenance='remote service category UI verification' if args.remote_category_ui else 'category-independent service marking retest') for k,v in current['latest'].items()})
    assert set(latest)=={c['id'] for c in read(core.AUDIT/'contract.md')['cases']}
    counts={s:sum(v['status']==s for v in latest.values()) for s in ['PASS','FAIL','SKIPPED']}
    core.md('combined-latest-results',dict(latest=latest,excluded=prior.get('excluded',{}),counts=counts))
    print('Combined current feature results:',counts)
