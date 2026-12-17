"""Collect completion executions separately and retain the provenance of prior case results."""
import json
from pathlib import Path
import collect_equipment_service_request_results as core

def read(path):return json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

if __name__=='__main__':
    baseline=core.AUDIT
    core.AUDIT=core.ROOT/'docs/audits/2026-12-16/equipment-service-requests-completion-r1'
    core.RUNS=[(label,'REQ-EQU-SREQ') for label in ['completion-r1','completion-r2','completion-r3','completion-r4','completion-r5','completion-r6']]+[('completion-adjacent','REQ-EQU-BULK-EDIT')]
    core.collect()
    old=read(baseline/'execution-summary.md');new=read(core.AUDIT/'execution-summary.md')
    latest={k:dict(v,provenance='previous invocation') for k,v in old['latest'].items() if k.startswith('TC-EQU-SREQ-')}
    latest.update({k:dict(v,provenance='completion invocation') for k,v in new['latest'].items() if k.startswith('TC-EQU-SREQ-')})
    retired={r['id']:r for r in read(core.AUDIT/'contract.md').get('retiredCases',[])}
    excluded={tid:dict(latest.pop(tid),classification='REQUIREMENT_WITHDRAWN',reason=r['reason']) for tid,r in retired.items() if tid in latest}
    core.md('combined-latest-results',dict(latest=latest,excluded=excluded,counts={status:sum(v['status']==status for v in latest.values()) for status in ['PASS','FAIL','SKIPPED']}))
    print('Combined current feature results:',{status:sum(v['status']==status for v in latest.values()) for status in ['PASS','FAIL','SKIPPED']})
