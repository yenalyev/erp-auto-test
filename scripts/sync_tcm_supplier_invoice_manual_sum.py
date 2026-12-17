"""Maintain the 2026-12-14 manual-sum AC and executable cases, preserving existing IDs."""
import argparse
import json
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import urllib.request
import sync_tcm_supplier_invoice_fields as fields

AUDIT = fields.flow.ROOT / 'docs/audits/2026-12-14/supplier-invoice-manual-sum'
SPECS = [
 ('API-017', 'Ручна сума має пріоритет над ціною', 'manualSumIsPersistedInsteadOfRecalculated',
  'Multipart create amount=2, unitPrice=10.25, manualSum=99.99; повторний GET та контрольна накладна.',
  'sum=manualSum=99.99, amount=2, unitPrice=10.25; сусідні дані незмінні.'),
 ('API-021', 'Ручна сума без ціни зберігається при створенні та редагуванні', 'manualSumWithoutPriceSurvivesCreateAndFullEdit',
  'Створити без ціни з manualSum=99.99; GET; реальний повний snapshot PUT з id/version, новою кількістю; потім перше введення та зміна ціни, кожного разу GET.',
  'До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні.'),
 ('API-022', 'Автоматична сума оновлюється до ручного введення', 'automaticSumUpdatesUntilManualOverrideIsSaved',
  'Create 2×10.25 без manualSum; GET; snapshot PUT amount=3; GET; manualSum=99.99; GET; PUT amount=4/price=5 з відновленим snapshot.',
  'sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний.'),
 ('API-023', 'Редагування суми перевідкритої позиції без ціни зберігає зіставлення', 'positionsManualSumWithoutPricePreservesCoverageAndSibling',
  'Накладна з надходження з двома рядками й без ціни; reopen; positions snapshot з manualSum=99.99 для першого; повторний GET.',
  'sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні.'),
 ('UI-009', 'Ручна сума замінює автоматичну та переживає зміни й повторне відкриття', 'manualSumCanBeEnteredAndSurvivesSaveAndReopen',
  'Реальна форма 2×10.25 → manual 99.99 → amount=3/price=5 → save; реєстр → картка → редагування → amount=4/price=7 → save; GET.',
  'Поле editable; ручна сума 99.99 на всіх кроках, у картці та GET; manualSum=99.99 після save/reopen.'),
 ('UI-012', 'Створення й редагування ручної суми без ціни', 'manualSumWithoutPricePersistsAcrossUiCreateAndEdit',
  'Реальна форма UNKNOWN без ціни: sum=99.99 → save → картка → редагування; змінити кількість, вперше ввести ціну 10.25 та знову очистити її, sum залишається 99.99; потім sum=88.88 → save → повторне відкриття й GET.',
  '99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні.'),
 ('UI-013', 'UI автоматично перераховує суму до ручного введення', 'automaticSumRecalculatesThroughUiAndAfterReopen',
  'Реальна форма: amount=2, price=10.25, sum не вводити; amount=3 → save; картка → редагування → amount=4 → save; GET.',
  'Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі.'),
 ('UI-014', 'Редактор позицій дозволяє ввести суму без ціни', 'positionsDialogSavesManualSumWithoutPrice',
  'API arrange закритої позиції з надходження без ціни; картка → перевідкрити з причиною → Редагувати позиції → sum=99.99 → save → reload → знову редактор; GET.',
  '99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольна накладна, covered=2 та stock=2 незмінні.'),
]

def configure():
    fields.AUDIT = AUDIT
    fields.configure()
    replacements = {suffix for suffix, *_ in SPECS}
    fields.flow.SPECS[:] = [s for s in fields.flow.SPECS if s[0] not in replacements]
    fields.flow.SPECS.extend((s, 'AC-10', *rest) for s, *rest in SPECS)
    fields.flow.configure()
    core = fields.flow.core
    managed = {'TC-SIF-' + suffix for suffix, *_ in SPECS}
    managed.add('TC-SIF-API-020')
    managed.add('TC-SIF-API-008')
    core.ACCEPTANCE_CRITERIA[:] = [ac for ac in core.ACCEPTANCE_CRITERIA if ac[0] in {'AC-08', 'AC-09', 'AC-10'}]
    core.CASES[:] = [case for case in core.CASES if case['testId'] in managed]
    race = next(case for case in core.CASES if case['testId']=='TC-SIF-API-020')
    race['expectedResult'] += ' Ручні суми 99.99/88.88 зберігаються разом із кодом переможця без змішування; незалежні накладні зберігають кожна свою суму.'
    race['steps'][0]['actionText'] += ' Обидва конкурентні payload містять різні manualSum=99.99/88.88; перевірити sum та manualSum переможця разом із кодом.'
    access = next(case for case in core.CASES if case['testId']=='TC-SIF-API-008')
    access['expectedResult'] += ' Повний PUT snapshot із manualSum=99.99 також відхилений для anonymous/scoped owner без зміни даних.'
    access['steps'][0]['actionText'] += ' Anonymous і scoped owner також надсилають повний PUT snapshot із manualSum=99.99.'
    core.FEATURE_DESCRIPTION += ' Уточнення 2026-12-14: ручна сума без ціни, пріоритет після повторного відкриття, автоматичний fallback.'

def sync(environment, planned):
    configure()
    core = fields.flow.core
    client = fields.flow.transport.client(environment)
    before = client.request('GET', '/api/ai/projects/1/features/' + fields.flow.FEATURE)
    def read_case(case):
        return client.get_optional('/api/ai/projects/1/test-cases/' + case['testId'])
    with ThreadPoolExecutor(max_workers=4) as pool:
        previous = dict(zip((case['testId'] for case in core.CASES), pool.map(read_case, core.CASES)))
    for case in core.CASES:
        if planned and previous[case['testId']] is None:
            case.update(status='DRAFT', apiAutomationIds=[], uiAutomationIds=[])
    prefix = '/api/ai/projects/1'
    feature_payload = dict(title=core.FEATURE_TITLE, description=core.FEATURE_DESCRIPTION,
        documentation=core.DOCUMENTATION_PATH.read_text(encoding='utf-8'), module=core.FEATURE_MODULE,
        priority=core.FEATURE_PRIORITY, status='ACTIVE')
    report = dict(updatedFeature=False, updatedCriteria=[], writtenCases=[])
    if any(before.get(key)!=value for key,value in feature_payload.items()):
        client.request('PUT', prefix+'/features/'+fields.flow.FEATURE, feature_payload)
        report['updatedFeature'] = True
    acs = {a['acId']:a for a in before['acceptanceCriteria']}
    for key,text in core.ACCEPTANCE_CRITERIA:
        if acs[key]['text'] != text:
            client.request('PUT',prefix+'/acceptance-criteria/'+str(acs[key]['id']),dict(text=text))
            report['updatedCriteria'].append(key)
    for case in core.CASES:
        old = previous[case['testId']]
        keys = ['title','description','preconditions','expectedResult','priority','severity','status','testType',
                'tags','apiAutomationIds','uiAutomationIds']
        old_steps = [{k:step.get(k) for k in ['stepOrder','actionText','expectedText']} for step in (old or {}).get('steps',[])]
        if old is None or any(old.get(k)!=case.get(k) for k in keys) or old_steps!=case['steps'] or old['acId']!=case['acKey']:
            payload = dict(case,acceptanceCriterionId=acs[case['acKey']]['id'])
            client.request('PUT' if old else 'POST',prefix+'/test-cases/'+case['testId'] if old else prefix+'/test-cases',payload)
            report['writtenCases'].append(case['testId'])
    feature = client.request('GET', '/api/ai/projects/1/features/' + fields.flow.FEATURE)
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    assert {a['acId']: a['id'] for a in feature['acceptanceCriteria']} == {a['acId']: a['id'] for a in before['acceptanceCriteria']}
    assert all(next(a['text'] for a in feature['acceptanceCriteria'] if a['acId']==key)==text for key,text in core.ACCEPTANCE_CRITERIA)
    with ThreadPoolExecutor(max_workers=4) as pool:
        cases = list(pool.map(read_case, core.CASES))
    for expected,actual in zip(core.CASES,cases):
        for key in ['title','description','preconditions','expectedResult','priority','severity','status','testType',
                    'tags','apiAutomationIds','uiAutomationIds']:
            assert actual.get(key) == expected[key], (expected['testId'], key)
        assert [{k:step.get(k) for k in ['stepOrder','actionText','expectedText']} for step in actual['steps']] == expected['steps']
        assert actual['featureId'] == fields.flow.FEATURE and actual['acId'] == expected['acKey']
        if previous[expected['testId']]:
            assert actual['id'] == previous[expected['testId']]['id']
    stage = 'planned' if planned else 'implemented'
    (AUDIT / f'tcm-{environment}-{stage}-definitions.md').write_text('# TCM readback\n\n```json\n' +
        json.dumps(dict(endpoint=client.base_url,feature=feature,cases=cases,verification=report,verified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url,featureDbId=feature['id'],cases=len(cases),verified=True)))

def import_results(environment, payload_path):
    client = fields.flow.transport.client(environment)
    payload = json.loads(payload_path.read_text(encoding='utf-8'))
    feature = client.request('GET','/api/ai/projects/1/features/'+fields.flow.FEATURE)
    payload['featureId'] = feature['id']
    try:
        imported = client.request('POST','/api/ai/projects/1/test-runs/import',payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        values = {}
        for line in (fields.flow.ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key,sep,value = line.partition('=')
            if sep and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('\"\'')
        headers = {'X-TCM-Api-Token':values['TCM_AUTOTEST_TOKEN'],'Content-Type':'application/json; charset=utf-8'}
        request = urllib.request.Request(client.base_url+f"/api/autotest/suites/features/{feature['id']}",headers=headers)
        with urllib.request.urlopen(request,timeout=30) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in payload['results']}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(client.base_url+'/api/autotest/runs',method='POST',
            data=json.dumps(payload,ensure_ascii=False).encode('utf-8'),headers=headers)
        with urllib.request.urlopen(request,timeout=60) as response:
            imported = json.load(response)
    assert imported['matched']==len(payload['results']) and not imported['unmatched'] and not imported.get('outOfScope'), imported
    run = client.request('GET','/api/ai/projects/1/test-runs/'+str(imported['runId']))
    assert run['environment']=='dev'
    assert {r['testId']:r['status'] for r in run['items']} == {r['testCaseId']:r['status'] for r in payload['results']}
    summaries = client.request('GET','/api/ai/projects/1/test-cases?featureId='+fields.flow.FEATURE+'&limit=200')
    by_id = {case['testId']:case for case in summaries}
    assert {r['testCaseId'] for r in payload['results']}.issubset(by_id)
    cases = [by_id[r['testCaseId']] for r in payload['results']]
    assert all(actual['executionStatus']==expected['status'] for actual,expected in zip(cases,payload['results']))
    (AUDIT/f"{payload['remoteRunId']}-tcm-{environment}-run.md").write_text('# TCM run readback\n\n```json\n'+
        json.dumps(dict(endpoint=client.base_url,imported=imported,run=run,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url,runId=imported['runId'],matched=imported['matched'],readbackVerified=True)))

if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    p.add_argument('--planned', action='store_true')
    p.add_argument('--import-results', type=Path)
    args = p.parse_args()
    AUDIT.mkdir(parents=True, exist_ok=True)
    if args.import_results:
        import_results(args.environment, args.import_results)
    else:
        sync(args.environment, args.planned)
