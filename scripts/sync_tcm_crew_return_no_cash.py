"""Idempotent crew receipt form contract sync and actual TestNG result import."""
import argparse
import json
import sys
import tomllib
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_production_location_column import import_local_results

ROOT = Path(__file__).resolve().parents[1]
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-CREW-TRANSFER'
AC = 'AC-25'
TEXT = ('На формі «Отримання з точки вильоту» (/relocation/create-input-crew) '
        'прибрані checkbox і підпис «Оплата готівкою»: у порожній формі, після '
        'перезавантаження та після заповнення для неприкріпленого екіпажу або '
        'точки вильоту, на широкому й вузькому екрані.')
SPECS = [
    ('005', 'cashPaymentAbsentOnEmptyForm', 'Оплата готівкою відсутня в порожній формі',
     'Відкрити через журнал форму отримання на 1440×900 і 390×900; повторно завантажити кожну форму.'),
    ('006', 'cashPaymentAbsentForUnattachedCrew', 'Оплата готівкою відсутня для неприкріпленого екіпажу',
     'Вибрати неприкріплений екіпаж, ресурс із залишком, кількість і примітки на 1440×900 і 390×900.'),
    ('007', 'cashPaymentAbsentForFlyPoint', 'Оплата готівкою відсутня для точки вильоту',
     'Вибрати точку вильоту, ресурс із залишком, кількість і примітки на 1440×900 і 390×900.'),
]


def build_payload():
    return dict(featureId=FEATURE, acceptanceCriterion=dict(acKey=AC, text=TEXT), cases=[
        dict(testId='TC-UI-CREW-RET-'+suffix, featureId=FEATURE, acKey=AC,
             title=title, description='src/test/java/com/erp/tests/ui/CrewReturnUITest.java#'+method,
             preconditions='ERP dev; власні динамічні root/warehouse/external/unit/fly-point/crew і ресурс. '
                           'API setup ADMIN; UI створений UNIT_KOMIRNIK з правами на ці локації.',
             expectedResult=TEXT, priority='MEDIUM', severity='MINOR', status='ACTIVE',
             testType='UI', tags='crew,receipt-form,no-cash,automated',
             apiAutomationIds=[], uiAutomationIds=['TC-UI-CREW-RET-'+suffix],
             steps=[dict(stepOrder=1, actionText=action, expectedText='Форма завантажена; скріншот кожного стану.'),
                    dict(stepOrder=2, actionText='Перевірити DOM checkbox, точного label і стан підтвердження.',
                         expectedText='Checkbox і label відсутні. Порожня форма не підтверджується; валідна може бути підтверджена.'),
                    dict(stepOrder=3, actionText='Cleanup лише власних ID; повторний GET.',
                         expectedText='Області видалені; локації й ресурс active=false.')])
        for suffix, method, title, action in SPECS])


def sync(client, audit, environment, payload, results):
    fp = PREFIX+'/features/'+FEATURE
    old = client.request('GET', fp)
    # Read all target records and search before mutation; never overwrite another feature's ID.
    found = client.request('GET', PREFIX+'/test-cases?q=TC-UI-CREW-RET&limit=100')
    old_cases = [client.get_optional(PREFIX+'/test-cases/'+c['testId']) for c in payload['cases']]
    related_before = [client.request('GET', PREFIX+'/test-cases/TC-UI-CREW-RET-'+suffix)
                      for suffix in ('001', '002', '003')]
    assert all(c is None or c['featureId'] == FEATURE for c in old_cases)
    assert all(c['featureId'] == FEATURE for c in related_before)
    before = audit/(environment+'-before-sync.json')
    if not before.exists():
        before.write_text(json.dumps(dict(feature=old, search=found, cases=old_cases, relatedCases=related_before), ensure_ascii=False, indent=2), encoding='utf-8')
    section = '<!-- crew-return-no-cash -->\n## Отримання без оплати готівкою\n\n'+TEXT+'\n'
    doc = old.get('documentation') or ''
    if section not in doc:
        assert '<!-- crew-return-no-cash -->' not in doc, 'Existing different contract section requires review'
        doc = doc.rstrip()+'\n\n'+section
        client.request('PUT', fp, dict(documentation=doc))
    ac = next((a for a in old['acceptanceCriteria'] if a['acId'] == AC), None)
    if ac:
        assert ac['text'] == TEXT, 'AC-25 already exists with different meaning; refusing collision'
    else:
        client.request('POST', PREFIX+'/acceptance-criteria', dict(featureId=FEATURE, acKey=AC, text=TEXT))
    feature = client.request('GET', fp)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == AC)
    for case, prior in zip(payload['cases'], old_cases):
        client.request('PUT' if prior else 'POST',
                       PREFIX+'/test-cases/'+case['testId'] if prior else PREFIX+'/test-cases',
                       dict(case, acceptanceCriterionId=ac['id']))
    related_changes = []
    for case in related_before:
        marker = '\n\nАвтоматизація crew-return-form:'
        description = (case.get('description') or '').split(marker)[0]
        description += marker+' CrewReturnUITest; ADMIN готує власні динамічні локації й джерело. '
        description += 'UI — створений UNIT_KOMIRNIK. Cleanup підтверджується повторними GET.'
        if case['testId'].endswith(('002', '003')):
            description += ' Після UI POST — GET журналу за унікальною приміткою, ресурс/кількість/отримувач/isPaidByCash=false; точні зміни залишків.'
        preserved = {key: case.get(key) for key in ('title', 'preconditions', 'testData', 'expectedResult',
            'priority', 'severity', 'status', 'testType', 'tags', 'dependencies', 'apiAutomationIds', 'uiAutomationIds')}
        preserved['steps'] = [{key: step.get(key) for key in ('stepOrder', 'actionText', 'expectedText')}
                              for step in case['steps']]
        preserved.update(description=description, featureId=FEATURE, acKey=case['acId'],
                         acceptanceCriterionId=next(a['id'] for a in old['acceptanceCriteria'] if a['acId']==case['acId']))
        client.request('PUT', PREFIX+'/test-cases/'+case['testId'], preserved)
        related_changes.append((case['testId'], description))
    runs = []
    for path in results:
        body = json.loads(path.read_text(encoding='utf-8'))
        assert body['environment'] == 'dev'
        body['featureId'] = feature['id']
        if environment == 'local':
            run = import_local_results(client, feature['id'], [path])[0]
        else:
            imported = client.request('POST', PREFIX+'/test-runs/import', body)
            assert imported['matched'] == len(body['results']) and not imported['unmatched']
            run = client.request('GET', PREFIX+'/test-runs/'+str(imported['runId']))
        assert {i['testId']:i['status'] for i in run['items']} == {i['testCaseId']:i['status'] for i in body['results']}
        runs.append(run)
    feature = client.request('GET', fp)
    assert feature['documentation'] == doc
    assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == AC)['text'] == TEXT
    for prior in old['acceptanceCriteria']:
        assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == prior['acId'])['text'] == prior['text']
    cases = [client.request('GET', PREFIX+'/test-cases/'+c['testId']) for c in payload['cases']]
    for expected, actual in zip(payload['cases'], cases):
        for key in ('title', 'description', 'expectedResult', 'uiAutomationIds', 'apiAutomationIds', 'preconditions'):
            assert actual[key] == expected[key], (actual['testId'], key)
        assert actual['automation'] and actual['featureId'] == FEATURE and actual['acId'] == AC
    related = [client.request('GET', PREFIX+'/test-cases/'+tid) for tid, _ in related_changes]
    for actual, (tid, description), prior in zip(related, related_changes, related_before):
        assert actual['testId'] == tid and actual['description'] == description
        for key in ('featureId', 'acId', 'title', 'expectedResult'):
            assert actual[key] == prior[key], (tid, key)
        for current, previous in zip(actual['steps'], prior['steps']):
            for key in ('stepOrder', 'actionText', 'expectedText'):
                assert current[key] == previous[key], (tid, key)
        assert len(actual['steps']) == len(prior['steps'])
    (audit/(environment+'-verified.json')).write_text(json.dumps(dict(endpoint=client.base_url, feature=feature,
        cases=cases, relatedCases=related, runs=runs, readbackVerified=True), ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(environment=environment, featureDbId=feature['id'], cases=[c['id'] for c in cases],
                          runs=[r['id'] for r in runs], verified=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--environment', choices=['local', 'production'])
    parser.add_argument('--results', type=Path, nargs='*', default=[])
    args = parser.parse_args()
    args.audit.mkdir(parents=True, exist_ok=True)
    payload = build_payload()
    (args.audit/'tcm-pending-payload.json').write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    if args.environment:
        cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        name = 'tcm-ai' if args.environment == 'local' else 'tcm-ai-prod'
        base = 'http://localhost:18100' if args.environment == 'local' else 'http://tcm.lab'
        sync(TcmClient(base, cfg['mcp_servers'][name]['env']['TCM_AI_TOKEN']), args.audit,
             args.environment, payload, args.results)
