"""Append verified isolated CPMA-6646 evidence without changing acceptance criteria or history."""
import argparse
import json
from pathlib import Path
from analyze_resource_export_duplicates import fenced_json
from sync_tcm_product_weight import client

ROOT=Path(__file__).resolve().parents[1]
FEATURE='REQ-RES-EXPORT-ID'
CASES=['TC-RES-XLS-ID-API-001','TC-RES-XLS-ID-API-002','TC-RES-XLS-ID-API-003','TC-RES-XLS-ID-UI-001']
MARKER='### Ізольований ретест CPMA-6646 — 16.12.2026'


def save(path,title,value):
    path.write_text('# '+title+'\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')


def sync(environment,audit,worker):
    results=fenced_json(audit/'results.md')
    comparison=fenced_json(worker/'ui-database-comparison.md')
    plans=fenced_json(worker/'http-export-plan-transition.md')
    assert results['counts']=={'PASS':4} and not results['configurationFailures']
    assert comparison['exactSetEquality'] and not comparison['missingIds'] and not comparison['unexpectedIds']
    assert plans['sameTransactionCustomToGenericObserved']
    note=(f"Ізольована копія dev, середовище {results['environment']}, runner {results['runId']}. "
          f"Штатний resource-excel-export: 4 PASS / 0 FAIL / 0 SKIP, configuration failures=0. "
          f"UI XLSX: {comparison['rows']} рядків / унікальних ID, точна рівність повному SELECT id локальної БД; "
          "повторів, пропусків та зайвих ID немає. ID й метадані активного та архівованого ресурсів збережені. "
          f"Справжній HTTP export перейшов custom → generic в одній Repeatable Read virtual transaction: {plans['transitionTransactions']}. "
          "Докази PostgreSQL auto_explain з PID/virtual transaction ID та SQL snapshot збережено; твердження підтверджене на SUT без зміни продуктового коду. "
          "Роль ADMIN, окремі PostgreSQL/Keycloak/backend/frontend, Hikari pool=2, prepareThreshold=1; чужі процеси не змінюють каталог. "
          "Початковий dev SKIP збережений в історії; новий прогін закриває блокування. "
          "Звіт: docs/audits/2026-12-16/resource-pagination-isolated-r1/report.md.")
    c=client(environment); base='/api/ai/projects/1'; path=base+'/features/'+FEATURE
    feature=c.request('GET',path)
    before={tid:c.request('GET',base+'/test-cases/'+tid)for tid in CASES}
    save(audit/f'tcm-{environment}-before.md','TCM before isolated evidence',dict(endpoint=c.base_url,feature=feature,cases=before))
    documentation=(ROOT/'docs/RESOURCE_EXCEL_ID_TEST_PLAN.md').read_text(encoding='utf-8')
    c.request('PUT',path,dict(title=feature['title'],documentation=documentation))
    expected={}
    for tid,case in before.items():
        description=(case.get('description')or'').split('\n\n'+MARKER)[0]+'\n\n'+MARKER+'\n\n'+note
        expected[tid]=description
        c.request('PUT',base+'/test-cases/'+tid,dict(title=case['title'],description=description))
    after=c.request('GET',path)
    cases={tid:c.request('GET',base+'/test-cases/'+tid)for tid in CASES}
    assert after['documentation']==documentation and after['acceptanceCriteria']==feature['acceptanceCriteria']
    for tid,case in cases.items():
        assert case['description']==expected[tid]
        for field in ('id','featureId','acId','expectedResult','steps','automation','apiAutomationIds','uiAutomationIds','executionStatus'):
            assert case.get(field)==before[tid].get(field),(tid,field)
    save(audit/f'tcm-{environment}-readback.md','Verified isolated evidence documentation',
         dict(endpoint=c.base_url,feature=after,cases=cases,readbackVerified=True))
    print(json.dumps(dict(endpoint=c.base_url,featureId=after['id'],cases={t:v['id']for t,v in cases.items()},readbackVerified=True)),flush=True)


if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment',choices=['production','stage'],required=True)
    p.add_argument('--audit',type=Path,required=True)
    p.add_argument('--worker',type=Path,required=True)
    a=p.parse_args();sync(a.environment,a.audit,a.worker)
