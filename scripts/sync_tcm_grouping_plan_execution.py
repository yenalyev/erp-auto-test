"""Contract/cases and verified dev results for grouping-location plan execution."""
from pathlib import Path
import argparse
import json
import tomllib
import urllib.parse
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-07/grouping-plan-execution-01'
FEATURE = 'REQ-PLAN-EXECUTION-GROUP'
CASES = [
    ('001', 'AC-01', 'electronicsGroupShowsExecution', 'Електроніка: ізольована групуюча локація'),
    ('002', 'AC-02', 'nonmetalsGroupShowsExecution', 'Неметали: ізольована групуюча локація'),
    ('003', 'AC-01', 'deployedElectronicsShowsExecution', 'Фактична Електроніка на dev: вибір у сайдбарі'),
    ('004', 'AC-02', 'deployedNonmetalsShowsExecution', 'Фактичні Неметали на dev: вибір у сайдбарі'),
    ('005', 'AC-03', 'switchingProductionAndGroupsKeepsNavigation', 'Перемикання виробничої локації та Електроніки'),
    ('006', 'AC-03', 'nonProducingControlHidesExecution', 'Контроль без PRODUCE/PRODUCTION_GROUP приховує вкладку'),
]

def client(label):
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    server, endpoint = ('tcm-ai-prod', 'http://tcm.local') if label == 'prod' else ('tcm-ai', 'http://localhost:18100')
    return TcmClient(endpoint, cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])

def search(label):
    c = client(label)
    found = {}
    for q in ['групуюч', 'Електроніка', 'Неметали', 'виконання плану']:
        found[q] = c.request('GET', '/api/ai/projects/1/test-cases?q='+urllib.parse.quote(q))
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT/f'{label}-search.json').write_text(json.dumps(found, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(environment=label, found=found), ensure_ascii=True))

def sync(label):
    c = client(label); base = '/api/ai/projects/1'
    path = base+'/features/'+FEATURE
    before = c.get_optional(path)
    AUDIT.mkdir(parents=True, exist_ok=True)
    snapshot = AUDIT/f'{label}-before.json'
    if not snapshot.exists(): snapshot.write_text(json.dumps(before, ensure_ascii=False, indent=2), encoding='utf-8')
    doc = (ROOT/'docs/REQ-PLAN-EXECUTION-GROUP.md').read_text(encoding='utf-8')
    body = dict(featureId=FEATURE, module='PLAN', title='Виконання плану по групуючій локації', priority='HIGH',
                description='Показувати «Виконання плану» після вибору «Електроніка» або «Неметали» в бічній панелі.', documentation=doc)
    c.request('PUT' if before else 'POST', path if before else base+'/features', body)
    feature = c.request('GET', path)
    criteria = {
        'AC-01': 'Для користувача з правом перегляду виконання плану після вибору групуючої локації «Електроніка» у бічній панелі доступне «Виконання плану» і перехід на /plan-execution.',
        'AC-02': 'Для користувача з правом перегляду виконання плану після вибору групуючої локації «Неметали» у бічній панелі доступне «Виконання плану» і перехід на /plan-execution.',
        'AC-03': 'Суміжна регресія: виробнича локація зберігає доступ до виконання плану при перемиканні з групами; листова локація без PRODUCE та PRODUCTION_GROUP не отримує цей пункт. Навігація не змінює властивості локацій.',
    }
    acs = {a['acId']:a for a in feature['acceptanceCriteria']}
    for key, text in criteria.items():
        ac = acs.get(key)
        c.request('PUT' if ac else 'POST', f"{base}/acceptance-criteria/{ac['id']}" if ac else base+'/acceptance-criteria',
                  dict(featureId=FEATURE, acKey=key, text=text))
    feature = c.request('GET', path); acs = {a['acId']:a for a in feature['acceptanceCriteria']}
    verified = []
    code = ROOT/'src/test/java/com/erp/tests/ui/GroupingPlanExecutionUiTest.java'
    for suffix, ac, method, title in CASES:
        test_id = 'TC-PLAN-GROUP-UI-'+suffix
        exists = code.exists() and f'void {method}(' in code.read_text(encoding='utf-8')
        cp = base+'/test-cases/'+test_id; old = c.get_optional(cp)
        steps = [
            'ADMIN створює власний корінь, дві батьківські локації без власних features, дочірні виробничі й контрольну локацію; для фактичних назв ID визначаються читанням API без змін цих локацій.',
            ('Вибрати контрольну локацію через workspace й відкрити «Виробничі плани».' if suffix=='006' else
             'Через реальний workspace вибрати локацію сценарію; відкрити «Виробничі плани», перевірити вкладку «Виконання плану» й перейти на неї.'),
            ('Перевірити відсутність вкладки «Виконання плану».' if suffix=='006' else
             'Перевірити /plan-execution, успішний запит execution з ID вибраної локації та відсутність 403/помилки сторінки; для 005 повторити для production → Електроніка → production.'),
            'Перечитати власні локації, перевірити незмінність; після класу архівувати лише власні ID та підтвердити active=false повторним GET.',
        ]
        payload = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=acs[ac]['id'], title=title,
                       description=f'GroupingPlanExecutionUiTest#{method}; suite plan-execution-grouping; docs/REQ-PLAN-EXECUTION-GROUP.md',
                       preconditions='ERP dev; ADMIN з чинним правом statistics_plan_exec.view. Ізольовані локації створено fixtures. Фактичні Електроніка/Неметали лише читаються.',
                       expectedResult=criteria[ac], testType='UI', priority='HIGH', severity='MAJOR',
                       status='ACTIVE' if exists else 'DRAFT', tags='plan-execution,grouping,dev', apiAutomationIds=[],
                       uiAutomationIds=[test_id] if exists else [],
                       steps=[dict(stepOrder=i, actionText=s, expectedText=criteria[ac] if i==3 else 'Крок виконано; докази в Allure та звіті.') for i,s in enumerate(steps,1)])
        c.request('PUT' if old else 'POST', cp if old else base+'/test-cases', payload)
        saved = c.request('GET', cp)
        for key in ['title','description','expectedResult','status','uiAutomationIds','steps']:
            if key!='steps': assert saved[key]==payload[key], (test_id,key)
        assert saved['featureId']==FEATURE and saved['acId']==ac
        assert saved['automation']==exists
        verified.append(dict(testId=test_id,id=saved['id'],automation=saved['automation']))
    saved = c.request('GET', path); assert saved['documentation']==doc
    for ac in saved['acceptanceCriteria']: assert ac['text']==criteria[ac['acId']]
    result = dict(baseUrl=c.base_url,featureDbId=saved['id'],criteria=len(criteria),cases=verified,verified=True)
    (AUDIT/f'{label}-sync.json').write_text(json.dumps(result, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(result))

def publish(label, payload_path):
    c=client(label); payload=json.loads(payload_path.read_text(encoding='utf-8'))
    feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
    payload['featureId']=feature['id']
    result=c.request('POST','/api/ai/projects/1/test-runs/import',payload)
    run=c.request('GET',f"/api/ai/projects/1/test-runs/{result['runId']}")
    assert run['environment']=='dev'
    expected={r['testCaseId']:r['status'] for r in payload['results']}
    actual={r['automationTestId']:r['status'] for r in run['items']}
    assert all(actual.get(key)==status for key,status in expected.items()), (actual,expected)
    (AUDIT/f'{label}-{payload["remoteRunId"]}-run.json').write_text(json.dumps(dict(result=result,run=run),ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(environment=label,runId=result['runId'],statuses=actual,verified=True),ensure_ascii=True))

def verify(label, payload_path):
    c=client(label); payload=json.loads(payload_path.read_text(encoding='utf-8'))
    saved=json.loads((AUDIT/f'{label}-{payload["remoteRunId"]}-run.json').read_text(encoding='utf-8'))
    run=c.request('GET',f"/api/ai/projects/1/test-runs/{saved['result']['runId']}")
    feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
    assert feature['documentation']==(ROOT/'docs/REQ-PLAN-EXECUTION-GROUP.md').read_text(encoding='utf-8')
    cases=[]
    for item in payload['results']:
        case=c.request('GET','/api/ai/projects/1/test-cases/'+item['testCaseId'])
        assert case['executionStatus']==item['status']
        assert case['featureId']==FEATURE and case['automation']
        assert item['testCaseId'] in case['uiAutomationIds']
        cases.append(dict(testId=case['testId'],executionStatus=case['executionStatus'],acId=case['acId'],automation=case['automation']))
    assert run['environment']=='dev' and len(run['items'])==len(payload['results'])
    out=dict(baseUrl=c.base_url,runId=saved['result']['runId'],featureDbId=feature['id'],cases=cases,verified=True)
    (AUDIT/f'{label}-final-readback.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(out))

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('action',choices=['search','sync','publish','verify']);p.add_argument('environment',choices=['prod','stage']);p.add_argument('--payload',type=Path)
    a=p.parse_args()
    if a.action=='search':search(a.environment)
    elif a.action=='sync':sync(a.environment)
    elif a.action=='publish':publish(a.environment,a.payload)
    else:verify(a.environment,a.payload)
