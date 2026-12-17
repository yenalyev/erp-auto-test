"""Sync the three explicitly requested follow-up UI cases, keeping prior executions intact."""
import argparse
import json
from pathlib import Path

import sync_tcm_manual_invoice_edit as core
import collect_manual_invoice_edit as collector

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-11/manual-invoice-edit-ui-followup-r1'
SPECS = [
    ('UI-008', 'AC-09', 'Видалення рядка з чернетки й згенерованої накладної', 'deletingInvoiceRowPersistsOnlyRemainingResources',
     'Для DRAFT і GENERATED: три рядки → edit → видалити середній кнопкою → Save → GET/reload/edit; видалити решту рядків, перевірити disabled Save, cancel.',
     'Збережено тільки два початкові сусідні рядки з точними кількостями; той самий id/статус/номер; порожнє збереження заблоковане; cancel залишає збережені два рядки; сусід/запаси/id журналу незмінні.'),
    ('UI-009', 'AC-09', 'Скасування редагування чернетки відкидає всі незбережені зміни', 'cancellingDraftEditDiscardsAllUnsavedChanges',
     'DRAFT із трьома рядками й поверненням → edit → змінити issuer/amount, вимкнути повернення, видалити рядок → cancel → журнал/reload/edit; записати запити браузера.',
     'GET і повторна форма дорівнюють початковому snapshot; жодного POST/PUT/PATCH/DELETE накладних; нових id немає, сусід і запаси незмінні.'),
    ('UI-010', 'AC-09', 'Календар зберігає дати видачі й повернення при редагуванні', 'calendarEditsPersistIssueAndReturnDates',
     'Для DRAFT і GENERATED: edit → календар видачі, dropdown місяця, день попереднього місяця → перевірити типове повернення → окремий календар повернення, інша дата → Save → PUT/GET/reload/edit.',
     'Дата повернення спочатку слідує видачі; точні обрані дати у ISO payload, GET та формі після reload; номер/статус/рядки/сусід/запаси/id журналу незмінні.'),
]


def configure():
    core.AUDIT = AUDIT
    core.SPECS = SPECS
    collector.AUDIT = AUDIT


def verify(environment, attempt):
    c = core.transport.client(environment)
    base = '/api/ai/projects/1'
    feature = c.request('GET', base + '/features/' + core.FEATURE)
    cases = c.request('GET', base + '/test-cases?featureId=' + core.FEATURE + '&limit=100')
    expected = {}
    for execution in attempt.split(','):
        payload = json.loads((ROOT / f'target/manual-invoice-edit-{execution}-import.json').read_text(encoding='utf-8'))
        expected.update({r['testCaseId']: r['status'] for r in payload['results']})
    actual = {r['testId']: r['executionStatus'] for r in cases if r['testId'] in expected}
    assert actual == expected
    assert feature['documentation'] == (ROOT / 'docs/REQ-REL-MANUAL-INVOICE.md').read_text(encoding='utf-8')
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-09')
    assert all('TC-MAN-INV-' + spec[0] in ac['testIds'] for spec in SPECS)
    core.dump(f"tcm-{environment}-final-{attempt.replace(',', '-')}.md", dict(endpoint=c.base_url, feature=feature, cases=cases,
              expectedActualResults=expected, verified=True))
    print(json.dumps(dict(environment=environment, checked=len(expected), verified=True)), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', choices=['production', 'stage'])
    p.add_argument('--collect', metavar='ATTEMPT')
    p.add_argument('--import-results', type=Path)
    p.add_argument('--verify', metavar='ATTEMPT')
    args = p.parse_args()
    configure()
    if args.collect:
        collector.collect(args.collect)
    elif args.verify:
        verify(args.environment, args.verify)
    elif args.import_results:
        core.import_actual(args.environment, args.import_results)
    else:
        assert args.environment
        core.sync(args.environment)
