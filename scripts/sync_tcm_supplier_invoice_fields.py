"""Maintain the 2026-12-11 manual-sum contract in both explicit TCM environments."""
import argparse
import json
from pathlib import Path
import sync_tcm_supplier_invoice_flow as flow

AUDIT = flow.ROOT / 'docs/audits/2026-12-11/supplier-invoice-fields'
SPECS = [
 ('API-020','AC-09','Конкурентні правки реквізитів не втрачають дані',
  'concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices',
  'Два прогріті клієнти, barrier, одна версія positions, різні коди одного рядка; потім одночасні правки двох різних накладних; GET усіх записів.',
  'HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні.'),
 ('API-016','AC-09','Код, одиниця документа, сорт та десяткова ціна зберігаються',
  'documentFieldsAndDecimalPricePersistWithoutChangingCatalogue',
  'Створити чернетку з двома рядками; код 00070196896, од. ящ., сорт ІІ / А, ціна 1057800.50; повторний GET накладної, каталогу й залишків.',
  'Точні значення збережені; початкові нулі та Unicode не втрачені; контрольний рядок, каталог і запаси незмінні.'),
 ('API-017','AC-10','Введена сума зберігається незалежно від кількості й ціни',
  'manualSumIsPersistedInsteadOfRecalculated',
  'Multipart create: lines[0] amount=2, unitPrice=10.25, sum=99.99; повторний GET. Окрема контрольна накладна до/після.',
  'Після GET sum=99.99, а не 20.50; контрольна накладна, каталог і залишки незмінні.'),
 ('API-018','AC-09','Редагування документарних полів зберігає зв’язки й сусідню накладну',
  'editingDocumentFieldsPreservesMatchedReceiptAndSibling',
  'Receive 4; invoice from receipt; reopen; positions із збереженими id/kind/amount, новим кодом/одиницею й очищеним сортом; GET усіх сутностей.',
  'Код/одиниця оновлені, сорт порожній; price, match ID/amount, covered=4 та stock=4 незмінні; sibling invoice незмінна.'),
 ('API-019','AC-09','Необов’язкові поля та нульова ціна підтримуються',
  'optionalDocumentFieldsAndZeroPriceRemainValid',
  'Створити два рядки: без нових реквізитів/ціни та з unitPrice=0; повторний GET.',
  'Без реквізитів збереження дозволене, поля порожні; нульова ціна збережена як 0; каталог і запаси незмінні.'),
 ('UI-009','AC-10','Ручне введення суми у формі та повторне відкриття',
  'manualSumCanBeEnteredAndSurvivesSaveAndReopen',
  'Реальна форма UNKNOWN: заповнити всі п’ять полів; amount=2, price=10.25, ручна sum=99.99; змінити amount=3 і price=5; save draft; відкрити з реєстру.',
  'Сума доступна для редагування й залишається 99.99 у формі, GET та картці; решта реквізитів точні. Відомий ризик: доступний код показує розраховану суму в div.'),
 ('UI-010','AC-09','Картка та UI-редагування документарних реквізитів',
  'documentFieldsRenderAndCanBeEditedThroughPositionsDialog',
  'API arrange закритої накладної з надходження й контрольної накладної; картка показує код/од./сорт/ціну; reopen → Редагувати позиції → змінити код/од., очистити сорт → save → reload; GET.',
  'Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні.'),
 ('UI-011','AC-09','UI зберігає накладну з порожніми необов’язковими реквізитами',
  'blankOptionalDocumentFieldsCanBeSavedThroughUi',
  'Реальна форма UNKNOWN: назва й кількість; код/од./сорт/ціна порожні; save draft; GET та повторне відкриття.',
  'Збереження дозволене; реквізити порожні, ціна відсутня; у відповідних колонках картки прочерки; каталог і запаси незмінні.'),
]

def configure():
    flow.AUDIT = AUDIT
    flow.SPECS.extend(SPECS)
    AUDIT.mkdir(parents=True, exist_ok=True)

def sync(environment, planned=False):
    flow.configure()
    managed={'TC-SIF-'+s[0] for s in SPECS}
    # Preserve all existing contract and case IDs; write only the affected AC/cases.
    flow.core.ACCEPTANCE_CRITERIA=[ac for ac in flow.core.ACCEPTANCE_CRITERIA if ac[0] in {'AC-09','AC-10'}]
    flow.core.CASES=[case for case in flow.core.CASES if case['testId'] in managed]
    flow.core.FEATURE_DESCRIPTION += ' Доповнення 2026-12-11: реквізити рядків та сума, що вводиться вручну.'
    if planned:
        for case in flow.core.CASES:
            case.update(status='DRAFT', apiAutomationIds=[], uiAutomationIds=[])
    client=flow.transport.client(environment)
    report=flow.core.sync(client)
    feature=client.request('GET','/api/ai/projects/1/features/'+flow.FEATURE)
    assert feature['documentation']==flow.core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    actual_acs={ac['acId']:ac['text'] for ac in feature['acceptanceCriteria']}
    assert all(actual_acs[k]==v for k,v in flow.core.ACCEPTANCE_CRITERIA)
    assert all('AC-%02d'%i in actual_acs for i in range(1,11))
    cases=[]
    for expected in flow.core.CASES:
        actual=client.request('GET','/api/ai/projects/1/test-cases/'+expected['testId'])
        for field in ['title','description','expectedResult','status','apiAutomationIds','uiAutomationIds']:
            assert actual.get(field)==expected[field],(expected['testId'],field)
        assert actual['featureId']==flow.FEATURE and actual['acId']==expected['acKey']
        cases.append(actual)
    (AUDIT/f'tcm-{environment}-definitions.md').write_text('# TCM definitions readback\n\n```json\n'+
        json.dumps(dict(endpoint=client.base_url,feature=feature,cases=cases,verification=report,verified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url,featureDbId=feature['id'],cases=len(cases),verified=True)),flush=True)

def import_results(environment, payload_path):
    # Operational payload/readback JSON stays in .tmp; durable report evidence is Markdown.
    flow.transport.AUDIT=flow.ROOT/'.tmp'
    flow.transport.import_results(environment,payload_path,flow.FEATURE)
    payload=json.loads(payload_path.read_text(encoding='utf-8'))
    name=f"{payload['remoteRunId']}-tcm-{environment}-run"
    readback=json.loads((flow.transport.AUDIT/(name+'.json')).read_text(encoding='utf-8'))
    (AUDIT/(name+'.md')).write_text('# TCM run readback\n\n```json\n'+
        json.dumps(readback,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    parser.add_argument('--planned', action='store_true')
    parser.add_argument('--import-results', type=Path)
    parser.add_argument('--audit-dir', type=Path, default=AUDIT,
                        help='Readback directory for this execution; preserves earlier audits.')
    args = parser.parse_args()
    AUDIT = args.audit_dir.resolve()
    configure()
    if args.import_results:
        import_results(args.environment,args.import_results)
    else:
        sync(args.environment,args.planned)
