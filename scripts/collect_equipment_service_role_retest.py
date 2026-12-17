"""Collect only the real role retest and merge its latest statuses with the prior 35 cases."""
import json
from pathlib import Path
import collect_equipment_service_request_results as core

def read(path):
    return json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

if __name__=='__main__':
    baseline=core.ROOT/'docs/audits/2026-12-16/equipment-service-requests-completion-r1'
    core.AUDIT=core.ROOT/'docs/audits/2026-12-16/equipment-service-requests-role-retest-r1'
    core.RUNS=[('role-r1','REQ-EQU-SREQ')]
    core.collect()
    current=read(core.AUDIT/'execution-summary.md')
    expected={'TC-EQU-SREQ-API-'+suffix for suffix in ['004','006','010','011','020']}
    assert set(current['latest'])==expected
    prior=read(baseline/'combined-latest-results.md')
    latest={k:dict(v,provenance='previous invocation',baselineEvidence=str((baseline/'combined-latest-results.md').relative_to(core.ROOT))) for k,v in prior['latest'].items()}
    latest.update({k:dict(v,provenance='corrected role retest') for k,v in current['latest'].items()})
    contract=read(core.AUDIT/'contract.md')
    retired={r['id']:r for r in contract.get('retiredCases',[])}
    excluded={tid:dict(latest.pop(tid),classification='REQUIREMENT_WITHDRAWN',reason=r['reason']) for tid,r in retired.items() if tid in latest}
    assert set(latest)=={case['id'] for case in contract['cases']}
    counts={s:sum(v['status']==s for v in latest.values()) for s in ['PASS','FAIL','SKIPPED']}
    core.md('combined-latest-results',dict(latest=latest,excluded=excluded,counts=counts))
    print('Combined current feature results:',counts)
