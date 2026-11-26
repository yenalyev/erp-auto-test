"""Build REQ-FPV coverage; stage via local API, production via tcm-ai-prod connector."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import tomllib
import urllib.request

from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_commercial_document_required_fields import verify_case

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-21'
FEATURE = 'REQ-FPV'


def payload():
    doc = (ROOT/'docs/REQ-FPV-fly-point-relocation-visibility.md').read_text(encoding='utf-8')
    source = (ROOT/'src/test/java/com/erp/tests/ui/FlyPointRelocationVisibilityUiTest.java').read_text(encoding='utf-8')
    criteria = [dict(featureId=FEATURE, acKey=k, text=t) for k, t in
                re.findall(r'^- (AC-\d+)\. (.+)$', doc, re.M)]
    cases = []
    for test_id, title, body in re.findall(r'^### (TC-FPV-\d+) — ([^\n]+)\n\n(.*?)(?=^### |^## |\Z)', doc, re.M | re.S):
        assert f'@TestCaseId("{test_id}")' in source
        acs = re.findall(r'AC-\d+', body)
        expected = body.split('Очікування: ', 1)[1].strip()
        actions = [
            ('Увійти вказаним користувачем і вибрати локацію: '+body.split('Очікування: ')[0],
             'Активні рівно «Екіпажі: облік» + «Керівник локації» на призначених локаціях; без глобальних прав.'),
            ('Відкрити «В дорозі» або «Видано» згідно зі сценарієм; відфільтрувати власний ресурс.',
             'Фактична відповідь сторінки журналу HTTP 200; UI завершив завантаження.'),
            ('Повторити фактичні query parameters UI через API із сесією цього користувача.',
             'HTTP 200; точна множина дозволених ID, page.totalElements дорівнює розміру повного списку.'),
            ('Перевірити кожен з A1/B1/A2/B2 у UI та API; перевірити кількість рядків і відсутність чужих записів.', expected),
        ]
        if test_id == 'TC-FPV-010':
            actions.append(('Повторити повну перевірку в нових контекстах A → B → A; перезавантажити сторінку в A.', expected))
        primary_ac={'TC-FPV-001':'AC-07','TC-FPV-007':'AC-05','TC-FPV-010':'AC-06'}.get(test_id,acs[0])
        cases.append(dict(projectId=1, featureId=FEATURE, acKey=primary_ac, testId=test_id, title=title,
            description='FlyPointRelocationVisibilityUiTest; UI + replay API. Критерії: '+', '.join(acs)+'. '+body,
            preconditions='ERP dev. Власні P з A/B; X сторонній; F1/F2 під P у спільній CREWS-області A/B. '
                'Нові U(A/B/F1/F2), U2(A/F1/F2), UP(P), UB(B/F1/F2), UX(X). '
                'Рівно дві ролі на кожній призначеній локації: «Екіпажі: облік», «Керівник локації», LOCATION. '
                'Адміністратор лише готує й очищає дані; JDBC/SSH не потрібні.',
            testData='Один U через UI створює F1 → F2: A1/B1 CREATED, A2/B2 FINISHED; '
                'initiatorStorageId=A/B відповідно; по 2 одиниці власного ресурсу; унікальні описи. '
                'Єдиний дозволений супутній запис — відоме початкове поповнення F1.',
            expectedResult=expected, priority='CRITICAL' if test_id in ('TC-FPV-002','TC-FPV-003','TC-FPV-005') else 'HIGH',
            severity='MAJOR', status='ACTIVE', testType='UI',
            tags='fly-point,relocation,visibility,combined-roles,rbac,ui,api,automated',
            apiAutomationIds=[], uiAutomationIds=[test_id],
            steps=[dict(stepOrder=i,actionText=a.strip(),expectedText=e.strip()) for i,(a,e) in enumerate(actions,1)]))
    assert len(criteria)==7 and len(cases)==11
    assert {c['acKey'] for c in cases}=={a['acKey'] for a in criteria}, 'Every AC needs directly linked coverage'
    return dict(feature=dict(projectId=1,featureId=FEATURE,parentFeatureId='REQ-WMS-006',module='WMS',
        title='Видимість переміщень між точками вильоту за складом-ініціатором',
        description='Переміщення бачать склад-ініціатор та батьківський батальйон; інші склади й батальйони ізольовані. '
            'Права: Екіпажі: облік + Керівник локації. 7 AC, 11 UI/API автотестів.',
        documentation=doc,priority='HIGH'), criteria=criteria,cases=cases)


def sync_stage(client):
    assert client.base_url=='http://localhost:18100'
    data=payload()
    prefix='/api/ai/projects/1'
    client.request('GET',prefix+'/features/REQ-WMS-006')
    path=prefix+'/features/'+FEATURE
    before=client.get_optional(path)
    client.request('PUT' if before else 'POST',path if before else prefix+'/features',data['feature'])
    feature=client.request('GET',path)
    acs={a['acId']:a for a in feature['acceptanceCriteria']}
    for ac in data['criteria']:
        current=acs.get(ac['acKey'])
        client.request('PUT' if current else 'POST', f"{prefix}/acceptance-criteria/{current['id']}" if current
                       else prefix+'/acceptance-criteria',ac)
    feature=client.request('GET',path)
    acs={a['acId']:a for a in feature['acceptanceCriteria']}
    for ac in data['criteria']: assert acs[ac['acKey']]['text']==ac['text']
    for case in data['cases']:
        case_path=prefix+'/test-cases/'+case['testId']
        current=client.get_optional(case_path)
        client.request('PUT' if current else 'POST',case_path if current else prefix+'/test-cases',
                       dict(case,acceptanceCriterionId=acs[case['acKey']]['id']))
        verify_case(client.request('GET',case_path),case)
    feature=client.request('GET',path)
    assert all(a['testIds'] for a in feature['acceptanceCriteria'] if a['acId'] in {c['acKey'] for c in data['criteria']})
    assert feature['documentation']==data['feature']['documentation']
    return dict(result='SUCCESS',baseUrl=client.base_url,featureDbId=feature['id'],featureId=FEATURE,
                criteriaVerified=7,casesVerified=11,automationLinksVerified=11,criteriaWithDirectCoverage=7,
                documentationSha256=hashlib.sha256(feature['documentation'].encode()).hexdigest())


def import_stage(client, results_path):
    assert client.base_url=='http://localhost:18100'
    prefix='/api/ai/projects/1'
    feature=client.request('GET',prefix+'/features/'+FEATURE)
    body=json.loads(results_path.read_text(encoding='utf-8'))['tcmImport']
    expected={c['testId'] for c in payload()['cases']}
    assert body['environment']=='dev' and {r['testCaseId'] for r in body['results']}==expected
    body=dict(body,featureId=feature['id'])
    try:
        imported=client.request('POST',prefix+'/test-runs/import',body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error): raise
        values={}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key,sep,value=line.partition('=')
            if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('"\'')
        token=os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers={'X-TCM-Api-Token':token,'Content-Type':'application/json; charset=utf-8'}
        request=urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{feature['id']}",headers=headers)
        with urllib.request.urlopen(request,timeout=60) as response: suite=json.load(response)
        assert set(suite['automationTestIds'])==expected
        request=urllib.request.Request(client.base_url+'/api/autotest/runs',method='POST',
            data=json.dumps(body,ensure_ascii=False).encode(),headers=headers)
        with urllib.request.urlopen(request,timeout=60) as response: imported=json.load(response)
    assert imported['matched']==11 and not imported['unmatched'] and not imported['outOfScope']
    run=client.request('GET',f"{prefix}/test-runs/{imported['runId']}")
    assert run['environment']=='dev' and run['status']=='COMPLETED'
    assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in body['results']}
    return dict(result='SUCCESS',baseUrl=client.base_url,importResponse=imported,run=run)


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync-stage',action='store_true')
    parser.add_argument('--documentation-only',action='store_true')
    parser.add_argument('--import-results',type=Path)
    args=parser.parse_args()
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/'fly-point-visibility-tcm-payload.json').write_text(json.dumps(payload(),ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    print('Prepared 7 AC / 11 automated cases')
    if args.sync_stage or args.import_results or args.documentation_only:
        config=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        client=TcmClient('http://localhost:18100',config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
        if args.documentation_only:
            documentation=payload()['feature']['documentation']
            path='/api/ai/projects/1/features/'+FEATURE
            client.request('PUT',path,dict(documentation=documentation))
            current=client.request('GET',path)
            assert current['documentation']==documentation
            report=dict(result='SUCCESS',baseUrl=client.base_url,featureDbId=current['id'],
                        documentationSha256=hashlib.sha256(documentation.encode()).hexdigest())
        else:
            report=import_stage(client,args.import_results) if args.import_results else sync_stage(client)
        suffix='documentation' if args.documentation_only else ('run' if args.import_results else 'sync')
        (AUDIT/f'fly-point-visibility-tcm-stage-{suffix}.json').write_text(json.dumps(report,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
        print(json.dumps({k:v for k,v in report.items() if k!='run'}))
