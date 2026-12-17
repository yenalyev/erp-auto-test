"""Collect accepted cancellation UI behavior and its API regression, preserving execution history."""
import json
import collect_equipment_service_request_results as core

def read(path):
    return json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

if __name__=='__main__':
    baseline=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-rejection-r1'
    core.AUDIT=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-cancellation-r1'
    core.RUN_DATE='20261217';core.RUNS=[('cancellation-r1','REQ-EQU-SREQ')]
    core.collect()
    current=read(core.AUDIT/'execution-summary.md')
    assert set(current['latest'])=={'TC-EQU-SREQ-API-003','TC-EQU-SREQ-UI-005'}
    prior=read(baseline/'combined-latest-results.md')
    latest={k:dict(v,provenance='previous invocation',baselineEvidence=str((baseline/'combined-latest-results.md').relative_to(core.ROOT))) for k,v in prior['latest'].items()}
    latest.update({k:dict(v,provenance='accepted cancellation UI/API retest') for k,v in current['latest'].items()})
    assert set(latest)=={c['id'] for c in read(core.AUDIT/'contract.md')['cases']}
    counts={s:sum(v['status']==s for v in latest.values()) for s in ['PASS','FAIL','SKIPPED']}
    core.md('combined-latest-results',dict(latest=latest,excluded=prior.get('excluded',{}),counts=counts))
    print('Combined current feature results:',counts)
