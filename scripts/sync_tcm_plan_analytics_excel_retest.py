"""Read/update/read-back existing local TCM Excel cases and stable-retest guidance."""
import json
from pathlib import Path
import tomllib
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-27'
MARKER='\n\n<!-- plan-analytics-excel-stable-retest -->\n'
NOTE='Ретест на стабільній повній вибірці: -Dplan.analytics.export.requireStableDataset=true. Незмінні IDs, метадані, сім показників і totals до/після export; обидва snapshots та XLSX у Allure. Контракт: docs/PLAN_ANALYTICS_EXCEL_STABLE_RETEST.md.'

def main():
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    c=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    base='/api/ai/projects/1'
    path=base+'/features/REQ-PLAN-ANL-EXCEL'
    f=c.request('GET',path)
    doc=(f.get('documentation') or '').split(MARKER)[0]+MARKER+(ROOT/'docs/PLAN_ANALYTICS_EXCEL_STABLE_RETEST.md').read_text(encoding='utf-8')
    c.request('PUT',path,dict(documentation=doc))
    assert c.request('GET',path)['documentation']==doc
    verified=[]
    for suffix in ('001','002','003'):
        cp=base+'/test-cases/TC-PLAN-ANL-XLSX-API-'+suffix
        before=c.request('GET',cp)
        description=(before.get('description') or '').split('\n\n'+NOTE)[0]+'\n\n'+NOTE
        c.request('PUT',cp,dict(title=before['title'],description=description))
        after=c.request('GET',cp)
        assert after['description']==description
        assert after['featureId']==before['featureId'] and after['acId']==before['acId']
        assert after['apiAutomationIds']==before['apiAutomationIds'] and after['automation']
        verified.append(dict(testId=after['testId'],id=after['id'],status=after['executionStatus']))
    out=dict(baseUrl=c.base_url,featureDbId=f['id'],verified=verified)
    (AUDIT/'plan-analytics-excel-stable-tcm-local-sync.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(out))

if __name__=='__main__': main()
