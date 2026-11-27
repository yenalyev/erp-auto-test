"""Idempotent requirement/case sync for the production Location column; local is port 18100."""
import argparse
import json
import tomllib
import os
import urllib.request
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-28'
core.FEATURE_ID = 'REQ-MFG-LOCATION'
core.FEATURE_PARENT_ID = 'REQ-MFG-002'
core.FEATURE_TITLE = 'Виробництво — завжди показувати колонку «Локація»'
core.FEATURE_DESCRIPTION = 'Перейменувати «Локація/Організм» на «Локація», показувати колонку незалежно від вибору sidebar; дозволити явне приховування користувачем.'
core.FEATURE_MODULE = 'MFG'
core.FEATURE_PRIORITY = 'HIGH'
core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-MFG-LOCATION.md'
core.ACCEPTANCE_CRITERIA = [
    ('AC-01', 'Заголовок «Локація/Організм» перейменований на точний «Локація». Клітинка містить локацію відповідного запису.'),
    ('AC-02', 'За відсутності явного приховування колонка «Локація» видима незалежно від вибору sidebar: всі локації, батьківська або конкретна дочірня. Зміна sidebar не прибирає колонку й не змінює належність записів.'),
    ('AC-03', 'У меню «Колонки» користувач може приховати й повторно показати «Локація»; це змінює лише відображення колонки.'),
]
SPECS = [
    ('001', 'AC-01', 'Точна назва Локація та правильні клітинки', 'locationHeaderAndCellsUseAgreedName',
     'Відкрити Виробництво як ADMIN з усіма локаціями, відфільтрувати власний продукт; перевірити заголовки та два рядки.',
     'Один заголовок Локація, старого Локація/Організм немає; кожна клітинка дорівнює storage.name відповідного запису. Повторний GET записів незмінний.'),
    ('002', 'AC-02', 'Колонка видима при all → parent → A → B → all', 'locationRemainsVisibleAcrossSidebarScopes',
     'Реальними діями sidebar пройти all→parent→A→B→all; у кожному контексті перевірити точний набір власних рядків та колонку.',
     'Локація видима скрізь. Parent/all містять два власні записи; A/B — тільки свій. Локації клітинок відповідають записам; повторний GET незмінний.'),
    ('003', 'AC-03', 'Приховування та повернення Локації у трьох контекстах', 'userCanHideAndRestoreLocation',
     'DataProvider all/parent/child: Колонки→Локація вимкнути; reload, змінити sidebar, увімкнути та reload. Після навігації/reload повторно встановити Продукт за маркером.',
     'Меню містить Локація; колонка ховається й повертається. Інші заголовки й точні власні рядки зберігаються; reload/sidebar зберігають явний вибір (суміжна регресія налаштувань). Повторний GET незмінний.'),
    ('004', 'AC-03', 'Регресія: Примітки не змінюють локацію та записи', 'otherColumnTogglePreservesRowsAndLocation',
     'Всі локації, власний продукт: вимкнути й увімкнути Примітки через меню Колонки.',
     'Змінюється лише Примітки; інші колонки, зокрема локація, збережені. Точний набір рядків і повторний GET обох записів незмінні.'),
]
core.CASES = [dict(testId='TC-PROD-LOC-UI-'+suffix, featureId=core.FEATURE_ID, acKey=ac,
    title=title, description='src/test/java/com/erp/tests/ui/ProductionLocationColumnUiTest.java#'+method,
    expectedResult=expected, preconditions='ERP dev; ADMIN. Fixture створює власні parent/A/B, ресурси, техкарту й два записи. Для запитів використовуються ID створених локацій.',
    testData='Маркер prod-loc-UUID; cleanup видаляє власні записи, архівує техкарту, ресурси та A/B/parent; GET active=false.',
    priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI', tags='production,location,column,automated,dev',
    apiAutomationIds=[], uiAutomationIds=['TC-PROD-LOC-UI-'+suffix],
    steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
    for suffix,ac,title,method,action,expected in SPECS]

def payload():
    return dict(feature=dict(featureId=core.FEATURE_ID, title=core.FEATURE_TITLE,
        description=core.FEATURE_DESCRIPTION, documentation=core.DOCUMENTATION_PATH.read_text(encoding='utf-8'), priority='HIGH'),
        acceptanceCriteria=[dict(acKey=k,text=t) for k,t in core.ACCEPTANCE_CRITERIA], cases=core.CASES)

def import_local_results(client, feature_id, result_paths):
    runs=[]
    for result_path in result_paths:
        result=json.loads(Path(result_path).read_text(encoding='utf-8'))
        result['featureId']=feature_id
        try:
            imported=client.request('POST','/api/ai/projects/1/test-runs/import',result)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error): raise
            values={}
            for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                key,sep,value=line.partition('=')
                if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('\"\'')
            headers={'X-TCM-Api-Token':os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN'],
                     'Content-Type':'application/json; charset=utf-8'}
            req=urllib.request.Request(client.base_url+'/api/autotest/suites/features/'+str(feature_id),headers=headers)
            with urllib.request.urlopen(req,timeout=90) as response: prepared=json.load(response)
            assert {r['testCaseId'] for r in result['results']}.issubset(set(prepared['automationTestIds']))
            req=urllib.request.Request(client.base_url+'/api/autotest/runs',headers=headers,method='POST',data=json.dumps(result,ensure_ascii=False).encode())
            with urllib.request.urlopen(req,timeout=90) as response: imported=json.load(response)
        assert imported['matched']==len(result['results']) and not imported['unmatched'] and not imported.get('outOfScope')
        run=client.request('GET','/api/ai/projects/1/test-runs/'+str(imported['runId']))
        assert run['environment']=='dev'
        assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in result['results']}
        runs.append(run)
    return runs

if __name__ == '__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--payload',action='store_true')
    parser.add_argument('--local',action='store_true')
    parser.add_argument('--results',nargs='*',default=[])
    args=parser.parse_args()
    if args.payload: print(json.dumps(payload(),ensure_ascii=False))
    if args.local:
        cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        client=core.TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
        report=core.sync(client)
        feature=client.request('GET','/api/ai/projects/1/features/'+core.FEATURE_ID)
        cases=[client.request('GET','/api/ai/projects/1/test-cases/'+c['testId']) for c in core.CASES]
        assert feature['documentation']==payload()['feature']['documentation']
        for expected,actual in zip(core.CASES,cases):
            for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds'):
                assert actual[key]==expected[key],(expected['testId'],key)
            assert actual['featureId']==core.FEATURE_ID and actual['acId']==expected['acKey']
        AUDIT.mkdir(parents=True,exist_ok=True)
        runs=import_local_results(client,feature['id'],args.results)
        cases=[client.request('GET','/api/ai/projects/1/test-cases/'+c['testId']) for c in core.CASES]
        (AUDIT/'production-location-column-tcm-local-sync.json').write_text(json.dumps(dict(report=report,feature=feature,cases=cases,runs=runs),ensure_ascii=False,indent=2),encoding='utf-8')
        print(json.dumps(dict(endpoint=client.base_url,featureId=feature['id'],cases=len(cases),runs=[r['id'] for r in runs],readbackVerified=True)))
