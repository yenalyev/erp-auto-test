"""Upsert CPMA-1272 and import verified dev results on the explicit TCM endpoints."""
import argparse
import json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-11/cpma-1272-r1'
FEATURE = 'REQ-CPMA-1272'
SPECS = [
    ('001', 'AC-01', 'Основний номер без дубльованого № від комірника', 'keeperNumberIsNotRepeated',
     'Відкрити Отримано на 1920/1280/768/375 px; перевірити три власні рядки та подробиці, повторити після reload.',
     'Основний номер видимий; дубльований підпис № від комірника відсутній; API snapshot і залишки незмінні.'),
    ('002', 'AC-02', 'OPTIONAL без бейджа зі збереженням доступу до документів', 'optionalBadgeIsHiddenAndDocumentsRemainAccessible',
     'OPTIONAL без зв’язків і з частковим покриттям: відкрити Отримано, подробиці та меню документів на чотирьох ширинах.',
     'Бейдж Опційно/Опційна відсутній у журналі; меню Деталі доступне; посилання частково зіставленої накладної збережене.'),
    ('003', 'AC-02', 'COVERED зберігає статус і посилання накладної', 'coveredBadgeAndInvoiceLinkRemainVisible',
     'Відкрити власний COVERED рядок на 1920/1280/768/375 px та його подробиці; перейти за посиланням накладної.',
     'Статус Закрито за документами та правильне посилання видимі; відкривається та сама накладна; API і stock незмінні.'),
]

def configure(automated):
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = None
    core.FEATURE_TITLE = 'CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано'
    core.FEATURE_DESCRIPTION = 'Контракт користувача 11.12.2026: не відображати № від комірника та бейдж Опційно у журналі Отримано.'
    core.FEATURE_MODULE = 'WMS'
    core.FEATURE_PRIORITY = 'MEDIUM'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-CPMA-1272.md'
    core.ACCEPTANCE_CRITERIA = [(line.split('**')[1].rstrip('.'), line.split('**', 2)[2].strip())
                               for line in core.DOCUMENTATION_PATH.read_text(encoding='utf-8').splitlines()
                               if line.startswith('- **AC-')]
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        tid = 'TC-CPMA-1272-UI-' + suffix
        core.CASES.append(dict(testId=tid, featureId=FEATURE, acKey=ac, title=title,
            description='src/test/java/com/erp/tests/ui/ReceivedJournalAppearanceUiTest.java#' + method,
            expectedResult=expected, jiraIssueKey='CPMA-1272', status='ACTIVE', priority='MEDIUM',
            severity='MINOR', testType='UI', tags='cpma-1272,received-journal,dev',
            preconditions='ADMIN; власні динамічні parent/recipient/supplier/service, два ресурси; OPTIONAL без зв’язків, OPTIONAL із частковим покриттям, COVERED.',
            apiAutomationIds=[], uiAutomationIds=[tid] if automated else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)]))

def sync(environment, automated):
    configure(automated)
    c = transport.client(environment)
    result = core.sync(c)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + x['testId']) for x in core.CASES]
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    assert {x['acId']: x['text'] for x in feature['acceptanceCriteria']} == dict(core.ACCEPTANCE_CRITERIA)
    for expected, actual in zip(core.CASES, cases):
        for field in ['title', 'description', 'expectedResult', 'uiAutomationIds']:
            assert expected[field] == actual[field], (expected['testId'], field)
        assert actual['featureId'] == FEATURE and actual['acId'] == expected['acKey']
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / f'tcm-{environment}-definitions.md').write_text('# Verified TCM definitions\n\n```json\n' +
        json.dumps(dict(endpoint=c.base_url, feature=feature, cases=cases, result=result, verified=True), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(environment=environment, featureId=feature['id'], cases=len(cases), verified=True)))

if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    p.add_argument('--automated', action='store_true')
    p.add_argument('--import-results', type=Path)
    a = p.parse_args()
    if a.import_results:
        transport.AUDIT = AUDIT
        transport.import_results(a.environment, a.import_results, FEATURE)
    else:
        sync(a.environment, a.automated)
