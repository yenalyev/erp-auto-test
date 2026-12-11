"""Sync existing adjacent export contract after addition of the agreed invoice-name column."""
import argparse
import json
from sync_tcm_invoice_name_export import AUDIT
import sync_tcm_relocation_export_columns as adjacent
import sync_tcm_product_weight as transport

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--environment',choices=['production','stage'],required=True);a=p.parse_args()
    c=transport.client(a.environment)
    # Capture the existing objects before the idempotent sync; no deletion of cases.
    before=c.get_optional('/api/ai/projects/1/features/REQ-REL-COL')
    cases_before=[c.get_optional('/api/ai/projects/1/test-cases/'+s['testId']) for s in adjacent.core.CASES]
    result=adjacent.core.sync(c)
    feature=adjacent.verify(c)
    (AUDIT/f'adjacent-tcm-{a.environment}-records.md').write_text('# Adjacent contract readback\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,before=before,casesBefore=cases_before,sync=result,feature=feature,readbackVerified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url,featureId=feature['id'],cases=len(adjacent.core.CASES),readbackVerified=True)))
    transport.AUDIT=AUDIT
    transport.import_results(a.environment,AUDIT/'invoice-name-export-adjacent-20261207-tcm-payload.json','REQ-REL-COL')
