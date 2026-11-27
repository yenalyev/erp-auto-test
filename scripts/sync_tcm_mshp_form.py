"""Prepare or synchronize the МШП form contract; import only actual saved runs."""
import argparse
import json
import sys
import tomllib
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_production_location_column import import_local_results

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-MSHP-FORM'
PREFIX = '/api/ai/projects/1'
SOURCE = 'src/test/java/com/erp/tests/ui/LowValueWriteOffFormChangesTest.java'
CRITERIA = [
    ('AC-01', 'У створенні й редагуванні списання МШП прибрані підписи й editable controls Видав, Прийняв та обидва Звання.'),
    ('AC-02', 'Причина списання — окреме видиме обов’язкове поле. Порожнє/пробільне значення не дозволяє створення або редагування. API запит без причини відхиляється400 без зміни журналу й залишків.'),
    ('AC-03', 'Коментар перейменований на Примітки; точний label пов’язаний з текстовим полем. Збережений раніше comment відображається в ньому при редагуванні.'),
    ('AC-04', 'Реальне UI створення з причиною й примітками зберігає окремі значення; GET/reopen їх підтверджують. UI правка метаданих оновлює їх без повторного списання; контрольна локація незмінна.'),
    ('AC-05', 'Два одночасні запити без обов’язкової причини повертають400/400; запаси й журнали A/control незмінні. Перекриття перевірене на клієнті; перекриття транзакцій БД не заявляється.'),
    ('AC-06', 'Паралельні списання з валідними різними reason/comment зберігають точні метадані та баланс. Із15 сумісні3+3 дають два успіхи й9; конфліктні10+10 дають один успіх і5. Контроль B18 незмінний, GET кожного успіху, скасування повертає15.'),
]
SPECS = [
    ('UI-001', 'AC-01', 'removedPartyFieldsAreAbsent', 'Видав, Прийняв і Звання прибрані зі створення та редагування',
     'Відкрити обидві реальні форми, зробити скріншоти, перевірити labels та editable party inputs.', CRITERIA[0][1]),
    ('UI-002', 'AC-02', 'reasonIsRequired', 'Обов’язкова причина у створенні й редагуванні',
     'Знайти окреме поле за label Причина списання; підготувати валідну кількість. Для порожнього/пробільного значення перевірити відсутність mutation request та side effects; заповнити причину.', CRITERIA[1][1]),
    ('UI-003', 'AC-03', 'notesLabelReplacesComment', 'Примітки замінюють підпис Коментар',
     'У створенні й редагуванні перевірити точний label/association; повторним GET зіставити значення приміток існуючого запису.', CRITERIA[2][1]),
    ('UI-004', 'AC-04', 'reasonAndNotesPersistThroughUi', 'Причина і примітки зберігаються окремо та редагуються',
     'Після успішної обов’язковості причини створити списання1.5 із15 через UI, GET/reopen, змінити лише метадані, PUT/GET; скасувати власний запис.', CRITERIA[3][1]),
    ('API-001', 'AC-02', 'missingReasonIsRejectedAtomically', 'API не дозволяє списання без причини',
     'Надіслати реальний payload storageId/date/comment/assets без причини й actors; зіставити HTTP, журнал і запаси до/після. Неочікуваний успішний запис видалити за власним ID.', 'HTTP400; stock A15/B18 і журнали незмінні. Невідома назва API-поля причини не вигадується.'),
    ('API-002', 'AC-05', 'concurrentMissingReasonsCannotDebitStock', 'Паралельні запити без причини не списують запаси',
     'Прогріти авторизацію, через barrier одночасно POST два payload без причини, зберегти інтервали, GET журналів/залишків; прибрати всі прийняті власні записи.', CRITERIA[4][1]),
    ('API-003', 'AC-06', 'concurrentValidReasonsPreserveBalances', 'Валідні причини й баланс у сумісних та конфліктних списаннях',
     'Із запасу15 через barrier виконати сумісні3+3 та окремо конфліктні10+10 з різними reason/comment. GET кожного успіху, журналу та запасів; скасувати лише власні записи.', CRITERIA[5][1]),
]


def payload(audit):
    cases = []
    for suffix, ac, method, title, action, expected in SPECS:
        tid = 'TC-MSHP-FORM-' + suffix
        cases.append(dict(testId=tid, featureId=FEATURE, acKey=ac, title=title,
            description=SOURCE+'#'+method+'; звіт '+audit.relative_to(ROOT).as_posix()+'/report.md',
            preconditions='ERP dev; ADMIN; власні динамічні A/B/external, ресурси МШП й надходження. Записи для редагування підготовлені підтвердженим dev payload reason/comment/assets без actors.',
            testData='Маркер mshp-UUID; cleanup лише власних ID з повторними GET; suite sweep=false.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE',
            testType='UI' if suffix.startswith('UI') else 'FUNCTIONAL', tags='mshp,form,automated,dev',
            dependencies='TC-MSHP-FORM-UI-002 має пройти для обох форм' if suffix=='UI-004' else None,
            apiAutomationIds=[] if suffix.startswith('UI') else [tid],
            uiAutomationIds=[tid] if suffix.startswith('UI') else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                   dict(stepOrder=2, actionText='Cleanup власних списань, надходжень, ресурсів, локацій; GET підтвердження.', expectedText='Власні зміни прибрані; active=false у створених ресурсів/локацій.')]))
    related = [
        dict(testId='TC-MSHP-API-003', description='LowValueWriteOffTest#multiResourceWriteOffDebitsExactAmounts. Поточний dev payload містить обов’язкову reason і comment, actors прибрані з форми й не надсилаються.',
             expectedResult='HTTP200; reason/comment збережені повторним GET; дві позиції2.5/1.25, точні дельти та повне відновлення після скасування.'),
        dict(testId='TC-MSHP-UI-005', description='LowValueWriteOffTest#inventoryButtonAndFormValidation. Перед перевірками0/-1/overstock/1.5 заповнена валідна причина; скасування не змінює даних.'),
        dict(testId='TC-MSHP-UI-007', description='LowValueWriteOffTest#createWriteOffThroughUi. Справжня форма: cloth1.5, обов’язкова причина та Примітки; POST, точна дельта, журнал, cleanup.'),
    ]
    return dict(feature=dict(featureId=FEATURE, parentFeatureId='REQ-MSHP', module='MSHP',
                title='Списання МШП — зміни форми', priority='HIGH',
                description='Прибрати Видав/Прийняв/Звання, додати обов’язкову причину, перейменувати Коментар на Примітки.',
                documentation=(ROOT/'docs/REQ-MSHP-FORM.md').read_text(encoding='utf-8')),
                acceptanceCriteria=[dict(acKey=k,text=t) for k,t in CRITERIA], cases=cases, relatedCases=related,
                parentDocumentationSection='<!-- MSHP-FORM-20261120 -->\n## Зміни форми від 20.11.2026\n\nПрибрати Видав/Прийняв/Звання, додати окрему обов’язкову Причину списання, перейменувати Коментар на Примітки. Чинний dev payload reason/comment/assets без actors. REQ-MSHP-FORM містить актуальні AC і7 автокейсів. API003 перевіряє reason/comment, UI005 та UI007 заповнюють валідну причину. Ці уточнення застосовуються до поточних сценаріїв; історія попередніх виконань збережена.\n')


def sync(client, data, audit, environment, result_paths, regression_paths):
    fp = PREFIX+'/features/'+FEATURE
    old = client.get_optional(fp)
    old_cases = [client.get_optional(PREFIX+'/test-cases/'+c['testId']) for c in data['cases']]
    for c in old_cases:
        if c is not None: assert c['featureId']==FEATURE, ('Existing case belongs elsewhere',c['testId'])
    related_before=[client.request('GET',PREFIX+'/test-cases/'+c['testId']) for c in data['relatedCases']]
    assert all(c['featureId']=='REQ-MSHP' for c in related_before)
    before_path=audit/(environment+'-tcm-before.json')
    if not before_path.exists(): before_path.write_text(json.dumps(dict(feature=old,cases=old_cases,relatedCases=related_before),ensure_ascii=False,indent=2),encoding='utf-8')
    parent=client.request('GET',PREFIX+'/features/REQ-MSHP')
    parent_before=audit/(environment+'-parent-before.json')
    if not parent_before.exists(): parent_before.write_text(json.dumps(parent,ensure_ascii=False,indent=2),encoding='utf-8')
    section=data['parentDocumentationSection']
    parent_document=parent['documentation']
    if section not in parent_document:
        assert '<!-- MSHP-FORM-20261120 -->' not in parent_document, 'Different existing form section; refusing to overwrite'
        parent_document=parent_document.rstrip()+'\n\n'+section
        client.request('PUT',PREFIX+'/features/REQ-MSHP',dict(documentation=parent_document))
    client.request('PUT' if old else 'POST', fp if old else PREFIX+'/features', data['feature'])
    f = client.request('GET',fp)
    for a in data['acceptanceCriteria']:
        existing=next((v for v in f['acceptanceCriteria'] if v['acId']==a['acKey']),None)
        client.request('PUT' if existing else 'POST', PREFIX+'/acceptance-criteria/'+str(existing['id']) if existing else PREFIX+'/acceptance-criteria',
                       dict(text=a['text']) if existing else dict(a,featureId=FEATURE))
    f=client.request('GET',fp)
    for case, existing in zip(data['cases'],old_cases):
        ac=next(a for a in f['acceptanceCriteria'] if a['acId']==case['acKey'])
        client.request('PUT' if existing else 'POST', PREFIX+'/test-cases/'+case['testId'] if existing else PREFIX+'/test-cases',dict(case,acceptanceCriterionId=ac['id']))
    for change,existing in zip(data['relatedCases'],related_before):
        steps=[{k:s[k] for k in ('stepOrder','actionText','expectedText')} for s in existing['steps']]
        for step in steps:
            for key in ('actionText','expectedText'):
                step[key]=step[key].replace('з авторами/коментарем','з reason/примітками').replace('автори й коментар','reason і comment')
        if 'причин' not in steps[0]['actionText'].lower(): steps[0]['actionText']='Використати валідну причину списання. '+steps[0]['actionText']
        client.request('PUT',PREFIX+'/test-cases/'+change['testId'],dict(title=existing['title'],steps=steps,**change))
    runs=[]
    if environment=='local': runs=import_local_results(client,f['id'],result_paths)
    else:
        for rp in result_paths:
            body=json.loads(Path(rp).read_text(encoding='utf-8'));body['featureId']=f['id']
            assert body['environment']=='dev' and all(i['testCaseId'].startswith('TC-MSHP-FORM-') for i in body['results'])
            imported=client.request('POST',PREFIX+'/test-runs/import',body)
            assert imported['matched']==len(body['results']) and not imported['unmatched'] and not imported.get('outOfScope')
            run=client.request('GET',PREFIX+'/test-runs/'+str(imported['runId']))
            assert {i['testId']:i['status'] for i in run['items']}=={i['testCaseId']:i['status'] for i in body['results']}
            runs.append(run)
    regression_runs=[]
    if regression_paths:
        parent=client.request('GET',PREFIX+'/features/REQ-MSHP')
        if environment=='local': regression_runs=import_local_results(client,parent['id'],regression_paths)
        else:
            for rp in regression_paths:
                body=json.loads(Path(rp).read_text(encoding='utf-8'));body['featureId']=parent['id']
                assert body['environment']=='dev' and all(i['testCaseId'].startswith('TC-MSHP-') and not i['testCaseId'].startswith('TC-MSHP-FORM-') for i in body['results'])
                imported=client.request('POST',PREFIX+'/test-runs/import',body)
                assert imported['matched']==len(body['results']) and not imported['unmatched'] and not imported.get('outOfScope')
                run=client.request('GET',PREFIX+'/test-runs/'+str(imported['runId']))
                assert {i['testId']:i['status'] for i in run['items']}=={i['testCaseId']:i['status'] for i in body['results']}
                regression_runs.append(run)
    f=client.request('GET',fp)
    assert f['documentation']==data['feature']['documentation']
    for ac in data['acceptanceCriteria']: assert next(a for a in f['acceptanceCriteria'] if a['acId']==ac['acKey'])['text']==ac['text']
    cases=[client.request('GET',PREFIX+'/test-cases/'+c['testId']) for c in data['cases']]
    for actual,expected in zip(cases,data['cases']):
        for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds','preconditions','dependencies'):
            assert actual[key]==expected[key],(expected['testId'],key)
        assert actual['automation'] and actual['featureId']==FEATURE and actual['acId']==expected['acKey']
    related_after=[client.request('GET',PREFIX+'/test-cases/'+c['testId']) for c in data['relatedCases']]
    for change,actual in zip(data['relatedCases'],related_after):
        for key,value in change.items(): assert actual[key]==value
    parent_after=client.request('GET',PREFIX+'/features/REQ-MSHP')
    assert parent_after['documentation']==parent_document and parent_after['acceptanceCriteria']==parent['acceptanceCriteria']
    (audit/(environment+'-tcm-verified.json')).write_text(json.dumps(dict(endpoint=client.base_url,feature=f,parent=parent_after,cases=cases,relatedCases=related_after,runs=runs,regressionRuns=regression_runs,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(environment=environment,featureId=f['id'],cases=len(cases),runs=[r['id'] for r in runs],verified=True)))


if __name__=='__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--audit',type=Path,required=True)
    p.add_argument('--environment',choices=['local','production']);p.add_argument('--results',type=Path,nargs='*',default=[])
    p.add_argument('--regression-results',type=Path,nargs='*',default=[])
    args=p.parse_args();audit=args.audit.resolve();audit.mkdir(parents=True,exist_ok=True)
    data=payload(audit)
    (audit/'tcm-pending-payload.json').write_text(json.dumps(data,ensure_ascii=False,indent=2),encoding='utf-8')
    if args.environment:
        cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        server='tcm-ai' if args.environment=='local' else 'tcm-ai-prod'
        base='http://localhost:18100' if args.environment=='local' else 'http://tcm.lab'
        sync(TcmClient(base,cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN']),data,audit,args.environment,args.results,args.regression_results)
    else: print(json.dumps(dict(prepared=True,feature=FEATURE,cases=len(data['cases']))))
