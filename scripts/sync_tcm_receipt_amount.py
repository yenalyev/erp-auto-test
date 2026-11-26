"""Maintain receipt separator AC/cases on explicit TCM endpoints; preserve existing content."""
import argparse
import json
import tomllib
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-25/receipt-amount-r1'
FEATURE = 'REQ-EDIT_REL-008'
ACS = {
    'AC-08': 'У формі отримання поле «Сума» приймає посимвольне введення з крапкою та комою як десятковим роздільником. Числове значення документа й партії зберігається без зміни, включно з 0,01 та 0,00.',
    'AC-09': 'Поле «Сума» приймає копіпаст значень із крапкою та комою через буфер обміну, включно із заміною виділеного значення та вставленням дробової частини. Після збереження числове значення документа й партії відповідає введеному.',
    'AC-10': 'Суми з обома роздільниками коректно входять до підсумку без множення на кількість; очищення перераховує підсумок, а порожні суми не створюють підсумку. Зміна формату введення не пошкоджує валідну суму чи сторонні залишки.'
}
SPECS = [
 ('001','AC-08','Посимвольне введення суми з крапкою','typeDot','1234.56; 0.01; 0.00; кожне значення окремо зберегти'),
 ('002','AC-08','Посимвольне введення суми з комою','typeComma','1234,56; 0,01; 0,00; кожне значення окремо зберегти'),
 ('003','AC-09','Копіпаст суми з крапкою через буфер обміну','pasteDot','Ctrl+C/Ctrl+V: 1234.56; 0.01; 0.00; кожне значення окремо зберегти'),
 ('004','AC-09','Копіпаст суми з комою через буфер обміну','pasteComma','Ctrl+C/Ctrl+V: 1234,56; 0,01; 0,00; кожне значення окремо зберегти'),
 ('005','AC-10','Підсумок змішаних роздільників і очищення','mixedSeparatorsRecalculateAndClearTotal','1200,10 + 300.20 = 1500.30; очистити перший рядок, потім другий'),
 ('006','AC-09','Копіпаст замінює виділення та додає дробову частину','pasteReplacesSelectionAndAppendsFraction','Замінити 999.99 на 12,34; окремо дописати ,34 через Ctrl+V після 12'),
 ('007','AC-10','Нечисловий копіпаст не пошкоджує валідну суму','invalidPastePreservesValidAmount','Ввести 12,34; виділити все і вставити abc; сума й підсумок залишаються 12.34')
]

def client(environment):
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    server, url = ('tcm-ai-prod','http://tcm.local') if environment == 'production' else ('tcm-ai','http://localhost:18100')
    return TcmClient(url,cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])

def sync(environment):
    c = client(environment)
    path = '/api/ai/projects/1/features/' + FEATURE
    before = c.request('GET',path)
    addition = '\n\n## Крапка, кома та копіпаст суми (2026-11-25)\n\n' + '\n'.join(f'- {key}: {text}' for key,text in ACS.items())
    doc = before.get('documentation') or ''
    marker = '\n\n## Крапка, кома та копіпаст суми (2026-11-25)'
    if marker in doc:
        start = doc.index(marker)
        end = doc.find('\n\n## ', start + len(marker))
        doc = doc[:start] + addition + (doc[end:] if end >= 0 else '')
    else:
        doc += addition
    c.request('PUT',path,{'documentation':doc})
    existing = {a['acId']:a for a in before['acceptanceCriteria']}
    ids = {}
    for key,text in ACS.items():
        if key in existing:
            a = c.request('PUT',f"/api/ai/projects/1/acceptance-criteria/{existing[key]['id']}",{'text':text})
        else:
            a = c.request('POST','/api/ai/projects/1/acceptance-criteria',{'featureId':FEATURE,'acKey':key,'text':text})
        ids[key] = a['id']
    checks = []
    for suffix,ac,title,method,action in SPECS:
        test_id = 'TC-REL-AMOUNT-UI-' + suffix
        case_path = '/api/ai/projects/1/test-cases/' + test_id
        old = c.get_optional(case_path)
        expected = ('Повторний GET: paidAmount документа й партії дорівнює введеній сумі; кількість 3; delta залишку +3; контрольний склад=7, sender=100, сторонній ресурс=11.'
                    if suffix in ['001','002','003','004'] else action + '; сторонні залишки незмінні.')
        body = dict(testId=test_id,featureId=FEATURE,acceptanceCriterionId=ids[ac],title=title,
            description='src/test/java/com/erp/tests/ui/RelocationAmountSeparatorsUiTest.java#'+method,
            preconditions='ERP dev; ADMIN; власні parent/sender/recipient/control/supplier та два ресурси через ReceivedDateFixture; tracked cleanup і GET active=false.',
            testData=action,expectedResult=expected,priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI',
            tags='relocation,receipt,amount,separators,clipboard,automated',apiAutomationIds=[],uiAutomationIds=[test_id],
            steps=[dict(stepOrder=1,actionText='Відкрити Отримання; обрати власного постачальника й ресурс; кількість 3.',expectedText='Форма готова; сума опціональна.'),
                   dict(stepOrder=2,actionText=action,expectedText=expected)])
        c.request('PUT' if old else 'POST',case_path if old else '/api/ai/projects/1/test-cases',body)
        actual = c.request('GET',case_path)
        for field in ['title','description','expectedResult','uiAutomationIds']:
            assert actual[field] == body[field],(test_id,field)
        assert actual['acId'] == ac and actual['featureId'] == FEATURE and actual['automation']
        checks.append(actual)
    feature = c.request('GET',path)
    assert feature['documentation'] == doc
    assert all(any(a['acId']==k and a['text']==v for a in feature['acceptanceCriteria']) for k,v in ACS.items())
    assert all(any(a['acId']==old['acId'] and a['text']==old['text'] for a in feature['acceptanceCriteria']) for old in before['acceptanceCriteria'] if old['acId'] not in ACS)
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/f'tcm-{environment}.json').write_text(json.dumps(dict(endpoint=c.base_url,before=before,feature=feature,cases=checks,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url,featureDbId=feature['id'],cases=[x['testId'] for x in checks],readbackVerified=True)))

def import_results(environment, payload_path):
    c = client(environment)
    payload = json.loads(payload_path.read_text(encoding='utf-8'))
    feature = c.request('GET','/api/ai/projects/1/features/'+FEATURE)
    payload['featureId'] = feature['id']
    try:
        result = c.request('POST','/api/ai/projects/1/test-runs/import',payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error): raise
        # Compatibility with TCM releases exposing import only through autotest API.
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key,sep,value = line.partition('=')
            if sep and not key.lstrip().startswith('#'): values[key.strip()] = value.strip().strip('\"\'')
        headers = {'X-TCM-Api-Token':values['TCM_AUTOTEST_TOKEN'],'Content-Type':'application/json; charset=utf-8'}
        # Older stage creates the feature plan inside the import transaction; its
        # REQUIRES_NEW run resolver cannot see that uncommitted plan. Prepare it
        # through the maintained suite endpoint before importing any results.
        suite_request = urllib.request.Request(c.base_url+f"/api/autotest/suites/features/{feature['id']}",headers=headers)
        with urllib.request.urlopen(suite_request,timeout=30) as response: suite = json.load(response)
        assert {r['testCaseId'] for r in payload['results']}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(c.base_url+'/api/autotest/runs',method='POST',
            data=json.dumps(payload,ensure_ascii=False).encode('utf-8'),
            headers=headers)
        with urllib.request.urlopen(request,timeout=60) as response: result = json.load(response)
    assert result['matched'] == len(payload['results']) and not result['unmatched'] and not result.get('outOfScope'),result
    run = c.request('GET',f"/api/ai/projects/1/test-runs/{result['runId']}")
    expected = {r['testCaseId']:r['status'] for r in payload['results']}
    assert run['environment'] == 'dev'
    assert {r['testId']:r['status'] for r in run['items']} == expected
    cases = [c.request('GET','/api/ai/projects/1/test-cases/'+k) for k in expected]
    assert all(case['executionStatus'] == expected[case['testId']] for case in cases)
    (AUDIT/f"{payload['remoteRunId']}-tcm-{environment}-run.json").write_text(
        json.dumps(dict(endpoint=c.base_url,imported=result,run=run,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url,runId=result['runId'],matched=result['matched'],readbackVerified=True)))

if __name__ == '__main__':
    p=argparse.ArgumentParser(); p.add_argument('environment',choices=['production','stage'])
    p.add_argument('--import-results',type=Path); args=p.parse_args()
    if args.import_results: import_results(args.environment,args.import_results)
    else: sync(args.environment)
