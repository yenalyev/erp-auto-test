"""Maintain invoice edit coverage on explicit TCM endpoints; preserve existing ACs/cases."""
import argparse
import json
from pathlib import Path

import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-11/manual-invoice-edit-r1'
FEATURE = 'REQ-REL-MANUAL-INVOICE'
SPECS = [
    ('API-007', 'AC-10', 'Редагування згенерованої накладної оновлює обидва PDF', 'generatedEditKeepsNumberAndRegeneratesBothDocuments',
     'Згенерувати з поверненням; зберегти PDF; PUT нових дат, осіб, іншого ресурсу й 3.625; GET накладної, журналу, обох PDF і сусіда.',
     'Той самий id, GENERATED і номер; нові реквізити/рядок у GET та PDF; старих даних немає; запас і сусід незмінні.'),
    ('API-008', 'AC-10', 'Редагування вимикає та повторно додає зворотню накладну', 'generatedEditRemovesAndRecreatesReturnDocument',
     'GENERATED з поверненням → PUT returnRequired=false → GET і return/pdf → PUT true з новою особою → GET обох документів.',
     'Повернення очищено, PDF 404; повторне ввімкнення створює новий PDF під тим самим номером -П; номер видачі й запас незмінні.'),
    ('API-009', 'AC-11', 'Невалідне редагування не змінює дані чи документи', 'invalidEditsPreserveSnapshotDocumentsAndSibling',
     'Зберегти GENERATED snapshot і PDF; PUT: понад запас, нуль, порожні й дубльовані рядки, null дата, особа 256; повторити GET/PDF після кожного; PUT рівно запас.',
     'Невалідні PUT 400, snapshot/PDF/сусід/запас незмінні; рівно 8 збережено без нового номера.'),
    ('API-010', 'AC-11', 'Редагування ізольовано правами локації', 'editingCannotCrossAssignedLocationScope',
     'Створений actor з read/update на власну локацію оновлює власний DRAFT; PUT чужого id зі своїм storageId; PUT чужого storageId; ADMIN GET обох.',
     'Власна зміна збережена; чужий id 403/404, чужий scope 403; чужий документ, сусід та запаси незмінні.'),
    ('API-011', 'AC-12', 'Конкурентні редагування зберігають цілісний snapshot і PDF', 'concurrentEditsKeepOneCompleteSnapshotAndMatchingDocuments',
     'Згенерувати два документи; прогріти auth/GET; barrier PUT різних id, потім barrier PUT одного id з двох payload; зберегти інтервали; GET і обидва PDF.',
     'HTTP overlap>0; різні id успішні незалежно; для одного id 200 або контрольований 409, хоча б один 200; snapshot і PDF одного успішного payload, номери/сусід/запаси незмінні.'),
    ('UI-006', 'AC-09', 'Редагування GENERATED із журналу, скасування й повторне відкриття', 'generatedInvoiceCanBeEditedAndCancelledWithoutChangingNumber',
     'Журнал → редагувати GENERATED → змінити issuer/amount понад запас → cancel; повторити, змінити issuer/return/resource/amount → Save → GET → reload → edit.',
     'Форма заповнена snapshot; Save disabled понад запас; cancel без змін; один PUT, той самий id/номер/GENERATED; нові дані після reload; список id/сусід/запаси незмінні.'),
    ('UI-007', 'AC-09', 'Редагування DRAFT замінює й додає рядки без дубля', 'draftEditReplacesAndAddsResourcesWithoutCreatingAnotherInvoice',
     'Журнал → редагувати DRAFT → змінити issuer, замінити ресурс, додати другий рядок → Save → GET → reload → edit.',
     'Той самий DRAFT id без номера; рівно два нові ресурси з кількостями 2.5/4.75, старий відсутній; після reload два рядки; сусід і запаси незмінні.'),
]


def dump(name, data):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / name).write_text('# TCM evidence\n\n```json\n' + json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(environment):
    c = transport.client(environment)
    base = '/api/ai/projects/1'
    path = base + '/features/' + FEATURE
    before = c.request('GET', path)
    previous = {row['acId']: row for row in before['acceptanceCriteria']}
    cases_before = {suffix: c.get_optional(base + '/test-cases/TC-MAN-INV-' + suffix)
                    for suffix, *_ in SPECS}
    dump(f'tcm-{environment}-before.md', dict(endpoint=c.base_url, feature=before, cases=cases_before))
    doc = (ROOT / 'docs/REQ-REL-MANUAL-INVOICE.md').read_text(encoding='utf-8')
    c.request('PUT', path, dict(documentation=doc))
    for line in doc.splitlines():
        if not line.startswith('- **AC-'):
            continue
        key = line.split('**')[1].split('.')[0]
        if key not in {'AC-09', 'AC-10', 'AC-11', 'AC-12'}:
            continue
        payload = dict(featureId=FEATURE, acKey=key, text=line.split('**', 2)[2].strip())
        if key in previous:
            c.request('PUT', base + '/acceptance-criteria/' + str(previous[key]['id']), dict(text=payload['text']))
        else:
            c.request('POST', base + '/acceptance-criteria', payload)
    expected_cases = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        tid = 'TC-MAN-INV-' + suffix
        source = ('src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java' if ui else
                  'src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java')
        payload = dict(testId=tid, featureId=FEATURE, acKey=ac, title=title,
                       description=source + '#' + method, expectedResult=expected,
                       preconditions='ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.',
                       priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI' if ui else 'FUNCTIONAL',
                       tags='manual-invoice,editing,automated,dev',
                       apiAutomationIds=[] if ui else [tid], uiAutomationIds=[tid] if ui else [],
                       steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
        if cases_before[suffix]:
            c.request('PUT', base + '/test-cases/' + tid, payload)
        else:
            c.request('POST', base + '/test-cases', payload)
        expected_cases.append(payload)
    saved = c.request('GET', path)
    assert saved['documentation'] == doc
    assert saved['parentFeatureId'] == before['parentFeatureId']
    saved_acs = {row['acId']: row for row in saved['acceptanceCriteria']}
    assert all(saved_acs[key]['text'] == value['text'] for key, value in previous.items()
               if key not in {'AC-09', 'AC-10', 'AC-11', 'AC-12'})
    cases = [c.request('GET', base + '/test-cases/' + case['testId']) for case in expected_cases]
    for expected, actual in zip(expected_cases, cases):
        for key in ['title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds']:
            assert actual.get(key) == expected[key], (actual['testId'], key)
        assert actual['featureId'] == FEATURE and actual['acId'] == expected['acKey']
        assert actual['automation'] is True
    dump(f'tcm-{environment}-definitions.md', dict(endpoint=c.base_url, feature=saved, cases=cases, readbackVerified=True))
    print(json.dumps(dict(environment=environment, endpoint=c.base_url, featureDbId=saved['id'], cases=len(cases), verified=True)))


def import_actual(environment, payload_path):
    c = transport.client(environment)
    base = '/api/ai/projects/1'
    feature = c.request('GET', base + '/features/' + FEATURE)
    payload = json.loads(payload_path.read_text(encoding='utf-8'))
    payload['featureId'] = feature['id']
    try:
        imported = c.request('POST', base + '/test-runs/import', payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        transport.AUDIT = AUDIT
        transport.import_results(environment, payload_path, FEATURE)
        return
    assert imported['matched'] == len(payload['results']) and not imported['unmatched'] and not imported.get('outOfScope'), imported
    run = c.request('GET', base + '/test-runs/' + str(imported['runId']))
    assert run['environment'] == 'dev'
    assert {r['testId']: r['status'] for r in run['items']} == {r['testCaseId']: r['status'] for r in payload['results']}
    dump(f"{payload['remoteRunId']}-tcm-{environment}-run.md", dict(endpoint=c.base_url, imported=imported, run=run, readbackVerified=True))
    print(json.dumps(dict(environment=environment, runId=imported['runId'], matched=imported['matched'], verified=True)), flush=True)


def verify_final(environment):
    c = transport.client(environment)
    base = '/api/ai/projects/1'
    feature = c.request('GET', base + '/features/' + FEATURE)
    cases = c.request('GET', base + '/test-cases?featureId=' + FEATURE + '&limit=100')
    latest = {}
    for attempt in ['r1', 'r2', 'r3']:
        payload = json.loads((ROOT / f'target/manual-invoice-edit-{attempt}-import.json').read_text(encoding='utf-8'))
        latest.update({row['testCaseId']: dict(row, sourceAttempt=attempt) for row in payload['results']})
    actual = {row['testId']: row['executionStatus'] for row in cases if row['testId'] in latest}
    assert len(latest) == 18 and actual == {key: row['status'] for key, row in latest.items()}
    assert all(status == 'PASS' for status in actual.values())
    doc = (ROOT / 'docs/REQ-REL-MANUAL-INVOICE.md').read_text(encoding='utf-8')
    assert feature['documentation'] == doc
    expected_acs = {line.split('**')[1].split('.')[0]: line.split('**', 2)[2].strip()
                    for line in doc.splitlines() if line.startswith('- **AC-')}
    acs = {row['acId']: row for row in feature['acceptanceCriteria']}
    for key in ['AC-09', 'AC-10', 'AC-11', 'AC-12']:
        assert acs[key]['text'] == expected_acs[key]
    for suffix, key, *_ in SPECS:
        assert 'TC-MAN-INV-' + suffix in acs[key]['testIds']
    dump(f'tcm-{environment}-final-verification.md', dict(endpoint=c.base_url, featureDbId=feature['id'],
         feature=feature, cases=cases, latestExecution=latest, allLatestPass=True, verified=True))
    print(json.dumps(dict(environment=environment, featureDbId=feature['id'], latestPass=len(actual), verified=True)), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', required=True, choices=['production', 'stage'])
    p.add_argument('--import-results', type=Path)
    p.add_argument('--verify-final', action='store_true')
    args = p.parse_args()
    if args.verify_final:
        verify_final(args.environment)
    elif args.import_results:
        import_actual(args.environment, args.import_results)
    else:
        sync(args.environment)
