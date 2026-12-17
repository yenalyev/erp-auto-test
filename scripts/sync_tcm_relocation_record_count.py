"""Sync the agreed journal count contract and actual dev results to both explicit TCMs."""
import argparse
import json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-15/relocation-record-count-r1'
FEATURE = 'REQ-REL-RECORD-COUNT'
SPECS = [
    ('001', 'AC-01', 'Кількість переміщень поруч із підсумками', 'countsMovementsAcrossTabs',
     'Відкрити чотири вкладки; UI обрати власного відправника, одержувача й сьогодні; перевірити 1920 і 375 px.',
     'Видано/Отримано 26, В дорозі 2, Втрачено 1; кількість не множиться на 3 позиції або 10 одиниць; Всього збережено.'),
    ('002', 'AC-02', 'Фільтри, порожня вибірка й відновлення кількості', 'filtersUpdateCountAndEmptySelectionShowsZero',
     'Видано: сьогодні 26; позавчора 1; Повернено 1; Завершено 25; категорія B; виріб A; очистити категорію; майбутній день; повернути сьогодні.',
     'Кількість відповідає вибірці на кожному кроці; несумісні категорія/виріб та порожній період дають 0; відновлення дає 26.'),
    ('003', 'AC-03', 'Повна кількість при пагінації та повторному відкритті', 'countCoversAllPagesAndSurvivesReload',
     '26 переміщень: UI size=25, наступна сторінка, size=100; API size=1; reload і ті самі фільтри.',
     'Рядків 25+1, потім 26; Записів завжди 26; API totalElements=26 з одним content; після reload 26.'),
]

def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = None
    core.FEATURE_TITLE = 'Записів на сторінці Видати/Отримати'
    core.FEATURE_DESCRIPTION = 'Кількість переміщень з урахуванням періоду й фільтрів; запит користувача 2026-12-15.'
    core.FEATURE_MODULE = 'WMS'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-REL-RECORD-COUNT.md'
    doc = core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    core.ACCEPTANCE_CRITERIA = [(line.split('**')[1], line.split('**', 2)[2].strip())
                                for line in doc.splitlines() if line.startswith('- **AC-')]
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        tid = 'TC-REL-COUNT-UI-' + suffix
        core.CASES.append(dict(testId=tid, featureId=FEATURE, acKey=ac, title=title,
            description='src/test/java/com/erp/tests/ui/RelocationRecordCountUiTest.java#' + method,
            preconditions='ERP dev; ADMIN; динамічні власні root/child/control локації, категорії, три ресурси; 26 переміщень історії сьогодні та контрольні записи.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI',
            tags='relocations,record-count,automated,dev', apiAutomationIds=[], uiAutomationIds=[tid],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)]))

def sync(env):
    configure()
    c = transport.client(env)
    report = core.sync(c)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + case['testId']) for case in core.CASES]
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    assert {ac['acId']: ac['text'] for ac in feature['acceptanceCriteria']} == dict(core.ACCEPTANCE_CRITERIA)
    for expected, saved in zip(core.CASES, cases):
        for key in ['title', 'description', 'expectedResult', 'uiAutomationIds']:
            assert saved.get(key) == expected[key], (expected['testId'], key)
        assert saved['featureId'] == FEATURE and saved['acId'] == expected['acKey']
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / f'tcm-{env}-definitions.md').write_text('# TCM verified definitions\n\n```json\n' +
        json.dumps(dict(endpoint=c.base_url, feature=feature, cases=cases, report=report, verified=True), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureDbId=feature['id'], caseIds=[x['id'] for x in cases], verified=True)), flush=True)

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    parser.add_argument('--import-results', type=Path)
    args = parser.parse_args()
    if args.import_results:
        transport.AUDIT = AUDIT
        transport.import_results(args.environment, args.import_results, FEATURE)
    else:
        sync(args.environment)
