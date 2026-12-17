"""Completion runs use a new evidence directory and preserve every historical run."""
import argparse
import json
import tomllib
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import sync_tcm_equipment_service_requests as core
from sync_tcm_relocation_batch_accounting import TcmClient

def verify_all(client,label):
    data=json.loads((core.AUDIT/'combined-latest-results.md').read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
    with ThreadPoolExecutor(max_workers=4) as pool:
        cases=list(pool.map(lambda tid:client.request('GET',core.BASE+'/test-cases/'+tid),sorted(data['latest'])))
    for case in cases:
        assert case['executionStatus']==data['latest'][case['testId']]['status'],case['testId']
        assert case['featureId']==core.FEATURE and case['automation'],case['testId']
    core.save(label+'-all-feature-results-verified',dict(endpoint=client.base_url,cases=cases,counts=data['counts'],readbackVerified=True))
    print(label,'all feature statuses verified',len(cases),data['counts'],flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('mode',choices=['definitions','results','finalize','verify']);p.add_argument('--environment',choices=['production','stage'],required=True);p.add_argument('--audit',default='docs/audits/2026-12-16/equipment-service-requests-completion-r1');p.add_argument('--verify-all',action='store_true');a=p.parse_args()
    core.AUDIT=(core.ROOT/a.audit).resolve()
    assert core.AUDIT.is_relative_to((core.ROOT/'docs/audits').resolve()) and core.AUDIT.is_dir()
    c=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    key,url=('tcm-ai-prod','http://tcm.local') if a.environment=='production' else ('tcm-ai','http://localhost:18100')
    client=TcmClient(url,c['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
    if a.mode in ['definitions','finalize']:core.definitions(client,a.environment)
    if a.mode in ['results','finalize']:core.publish(client,a.environment)
    if a.mode=='verify' or a.verify_all:verify_all(client,a.environment)
