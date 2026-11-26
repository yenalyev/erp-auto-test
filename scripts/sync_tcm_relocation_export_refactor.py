"""Read, upsert and verify existing export requirements in the two explicit TCM environments."""
import argparse
import json
import re
import tomllib
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'

def configure(feature, document, title, link_code):
    core.FEATURE_ID = feature
    core.FEATURE_PARENT_ID = 'REQ-EDIT_REL'
    core.FEATURE_TITLE = title
    core.FEATURE_DESCRIPTION = 'Єдиний формат експорту; опціональні партії й техкарти, агрегація за замовчуванням. Контракт від 27.10.2026.'
    core.FEATURE_MODULE = 'REL'
    core.DOCUMENTATION_PATH = ROOT / document
    content = core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    core.ACCEPTANCE_CRITERIA = re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', content, re.M)
    core.CASES = []
    for test_id, title, ac, body in re.findall(r'^### (TC-[A-Z0-9-]+) — (.+?) \[(AC-\d+)\]\n(.*?)(?=^### |^## |\Z)', content, re.M | re.S):
        ui = '-UI-' in test_id or test_id in ('TC-REL-XLS-005','TC-REL-XLS-006','TC-REL-XLS-009')
        new = test_id in ('TC-REL-XLS-007','TC-REL-XLS-008','TC-REL-XLS-009','TC-REL-COL-UI-003')
        automated = link_code or not new
        expected = re.search(r'^Очікування: (.+)$', body, re.M)[1]
        actions = re.findall(r'^\d+\. (.+)$',body,re.M)
        if test_id.startswith('TC-REL-COL-'):
            source = 'src/test/java/com/erp/tests/' + ('ui/RelocationExportColumnsUiTest.java' if ui else 'functional/analytics/RelocationExportColumnsApiTest.java')
        else:
            source = 'src/test/java/com/erp/tests/' + ('ui/RelocationBatchTechMapExportUiTest.java' if ui else 'functional/relocation/RelocationBatchTechMapExportTest.java')
        if automated:
            assert '@TestCaseId("'+test_id+'")' in (ROOT/source).read_text(encoding='utf-8')
        description = body.strip() + ('\n\nАвтотест: ['+source+']('+source+')' if automated else '\n\nПлан автоматизації: '+source)
        core.CASES.append(dict(testId=test_id,featureId=feature,acKey=ac,title=title,
            description=description,expectedResult=expected,preconditions='ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.',
            testData='Див. '+document,priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',
            tags='relocation,excel,refactor,dev',
            apiAutomationIds=[test_id] if automated and not ui else [],uiAutomationIds=[test_id] if automated and ui else [],
            steps=[dict(stepOrder=i,actionText=a,expectedText=expected if i==len(actions) else '') for i,a in enumerate(actions,1)]))

def verify(client):
    feature = client.request('GET','/api/ai/projects/1/features/'+core.FEATURE_ID)
    assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    actual = {a['acId']:a['text'] for a in feature['acceptanceCriteria']}
    for key,value in core.ACCEPTANCE_CRITERIA: assert actual[key]==value
    for case in core.CASES:
        current=client.request('GET','/api/ai/projects/1/test-cases/'+case['testId'])
        for field in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds','testType','status'):
            assert current.get(field)==case[field],(case['testId'],field)
        assert current['featureId']==core.FEATURE_ID and current['acId']==case['acKey']
        assert [(s['actionText'],s.get('expectedText') or '') for s in current['steps']]==[(s['actionText'],s['expectedText']) for s in case['steps']]
    return feature

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment',choices=('prod','local'),required=True)
    parser.add_argument('--link-code',action='store_true')
    parser.add_argument('--results',type=Path)
    parser.add_argument('--results-only',action='store_true',help='Verify saved documentation/cases, then import another actual execution')
    parser.add_argument('--output-prefix',default='relocation-export-refactor',help='Keep each retest synchronization audit separate')
    parser.add_argument('--run-name',default='Рефакторинг експорту — dev — 27.10.2026')
    args=parser.parse_args()
    config=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    server='tcm-ai-prod' if args.environment=='prod' else 'tcm-ai'
    endpoint='http://tcm.lab' if args.environment=='prod' else 'http://localhost:18100'
    if args.environment=='prod': assert config['mcp_servers'][server]['env']['TCM_BASE_URL']==endpoint
    client=core.TcmClient(endpoint,config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
    reports=[]
    for feature,path,title in [('REQ-EDIT_REL-011','docs/REQ-REL-EXPORT-REFACTOR.md','Єдиний Excel-експорт переміщень: партії й техкарти'),
                                ('REQ-REL-COL','docs/REQ-REL-COL.md','Експорт даних — Переміщення: порядок колонок, групи та kind')]:
        configure(feature,path,title,args.link_code)
        report=({'baseUrl':endpoint,'verification':{'featureId':feature}} if args.results_only else core.sync(client))
        feature_data=verify(client)
        report['featureDbId']=feature_data['id']
        if args.results:
            all_results=json.loads(args.results.read_text(encoding='utf-8'))
            results=[r for r in all_results['results'] if r['testCaseId'] in {c['testId'] for c in core.CASES}]
            if not any(r['status'] in ('PASS','FAIL','SKIPPED') for r in results):
                report['notImportedReason']='No selected tests of this feature executed in this run; no execution run fabricated.'
                reports.append(report)
                print(endpoint,feature,'documentation verified; no selected execution to import')
                continue
            payload=dict(projectId=1,featureId=feature_data['id'],environment='dev',remoteRunId=all_results['remoteRunId']+'-'+feature,
                runName=args.run_name,suite='relocation-export-columns',
                buildName='Java 21 Chrome; configurationFailures='+str(len(all_results.get('configurationFailures',[])))+'; '+all_results['remoteRunId'],results=results)
            # Persist the auto-plan before the import transaction reads it (local TCM requirement).
            values={}
            envfile=ROOT.parent/'tcm/.env'
            if envfile.exists():
                for line in envfile.read_text(encoding='utf-8').splitlines():
                    key,sep,value=line.partition('=')
                    if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('"\'')
            import urllib.request
            try: imported=client.request('POST','/api/ai/projects/1/test-runs/import',payload)
            except RuntimeError as error:
                if args.environment!='local' or 'HTTP 405' not in str(error): raise
                headers={'X-TCM-Api-Token':values['TCM_AUTOTEST_TOKEN'],'Content-Type':'application/json; charset=utf-8'}
                with urllib.request.urlopen(urllib.request.Request(endpoint+f"/api/autotest/suites/features/{feature_data['id']}",headers=headers),timeout=60) as response: json.load(response)
                with urllib.request.urlopen(urllib.request.Request(endpoint+'/api/autotest/runs',method='POST',data=json.dumps(payload).encode(),headers=headers),timeout=60) as response: imported=json.load(response)
            run=client.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
            assert run['environment']=='dev'
            actual={r['testId']:r['status'] for r in run['items']}
            supplied={r['testCaseId']:r['status'] for r in results}
            assert all(actual.get(test_id)==status for test_id,status in supplied.items())
            assert all(status=='NOT_RUN' for test_id,status in actual.items() if test_id not in supplied)
            report['import']=imported
            report['run']=run
        reports.append(report)
        print(endpoint,feature,'verified',len(core.CASES),'cases')
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/f'{args.output_prefix}-tcm-{args.environment}.json').write_text(json.dumps(reports,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
