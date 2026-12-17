"""Sync CPMA-1257's existing automated cases and actual dev results with both TCMs."""
import argparse
import json
import re
from pathlib import Path

import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-MFG-XLSX-TECH-MAPS'
SPECS = [
    ('API-001', 'AC-02', 'Точні рядки експорту за фільтрами та порожній результат',
     'exportsExactRowsForFiltersAndEmptyResult',
     'Експортувати власні карти за назвою, продуктом, сировиною, категорією, хештегом, типом і статусом; окремо перевірити відсутність збігів за назвою, продуктом, сировиною, категорією та хештегом.',
     'Точні рядки трьох типів і обох статусів; альтернативи й дробові кількості; без збігів тільки заголовки; карти незмінні.'),
    ('API-002', 'AC-02', 'Батьківська локація експортує карти нащадка зі списку',
     'parentLocationExportsSameMatchesAsList',
     'Вибрати батьківську локацію без власних карт: дві активні карти у внучатій виробничій локації, контрольна карта поза ієрархією. Порівняти список і XLSX спочатку без текстових фільтрів, потім за назвою й продуктом.',
     'У списку та XLSX є та сама дочірня карта; сторонньої карти немає.'),
    ('API-003', 'AC-02', 'Читач експортує лише доступну йому локацію',
     'scopedReaderCanExportOwnLocationOnly',
     'Створити читача з tech-map-list.read лише на власну локацію; запитати її експорт, сторонню локацію і глобальний експорт.',
     'Свій XLSX містить точні рядки; стороння локація та глобальний експорт без права повертають 403 без attachment.'),
    ('API-004', 'AC-02', 'Архівна група експортує лише актуальну версію без історичних дублів',
     'exportsOnlyLatestVersionOfArchivedGroup',
     'Створити карту input=1.5/output=2, змінити вихід на 4. Звірити активний список/Excel та порожній архів; архівувати актуальну версію й повторити відбір та експорт обох статусів.',
     'До архівації групи немає в архіві. Після архівації там рівно один рядок актуального ID, Excel містить його статус Архівна, вхід 1.5 і вихід 4; активний відбір порожній. Історія містить обидві версії з рецептами 2 і 4; контрольні карти незмінні.'),
    ('UI-001', 'AC-01', 'Кнопка Техкарт завантажує Excel з активними UI-фільтрами',
     'techMapsButtonDownloadsFilteredWorkbook',
     'У реальному UI вибрати власну локацію, назву, продукт, сировину, категорію та хештег; натиснути Експорт в Excel. Змінити назву на відсутню й повторити завантаження.',
     'Кнопка доступна; справжнє завантаження XLSX; дев’ять заголовків, точні рядки видимої карти. Без збігів лише заголовки, URL фільтрів незмінний; незмінність GET.'),
    ('UI-002', 'AC-02', 'Експорт у батьківському workspace містить видиму дочірню карту',
     'parentLocationDownloadsVisibleChildTechMap',
     'Через бічну панель вибрати батьківський workspace без власних карт. Звірити список двох карт внучатої локації й завантажити Excel без додаткових фільтрів; повторити за назвою й продуктом.',
     'XLSX непорожній і містить точні рядки видимої карти нащадка; контрольна гілка не експортується; батьківський workspace лишається вибраним.'),
    ('UI-003', 'AC-03', 'Техкарти й Експорт даних використовують однаковий формат і рядки',
     'dataExportUsesSameWorkbookContract',
     'Завантажити XLSX зі списку, перейти у Експорт даних → Технологічні карти, завантажити глобальний файл.',
     'Рядки спільної карти однакові; глобальний файл містить усі власні карти трьох типів і обох статусів, альтернативи та дев’ять колонок; GET незмінний.'),
    ('UI-004', 'AC-02', 'UI та Excel показують одну архівну групу з актуальною версією',
     'archivedGroupDownloadsOnlyLatestVersionAfterUiEdit',
     'У рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; звірити активний список/Excel та порожній архів. Через меню рядка архівувати актуальну версію, вибрати архівний статус і завантажити Excel без зміни фільтрів.',
     'Поки актуальна версія активна, групи немає в архівному списку/Excel. Після архівації один рядок актуального ID, аркуш Тех_карти містить його назву, Архівна, вхід 1.5 і вихід 4 без історичного ID. Рецепти збережені, контрольні карти незмінні.'),
]


def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = 'REQ-MFG-001'
    core.FEATURE_TITLE = 'CPMA-1257 — Техкарти: експорт в Excel'
    core.FEATURE_DESCRIPTION = 'Експорт за активними фільтрами Техкарт; спільна генерація з Експортом даних; аркуш Тех_карти із дев’ятьма колонками.'
    core.FEATURE_MODULE = 'MFG'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-MFG-XLSX-TECH-MAPS.md'
    text = core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    core.ACCEPTANCE_CRITERIA = re.findall(r'^- \*\*(AC-\d+)\.\*\* (.+)$', text, re.M)
    assert len(core.ACCEPTANCE_CRITERIA) == 4
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        source = ('src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java' if ui else
                  'src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java')
        test_id = 'TC-TM-XLSX-' + suffix
        core.CASES.append(dict(testId=test_id, featureId=FEATURE, acKey=ac, title=title,
            description=f'{source}#{method}\n{action}', expectedResult=expected,
            jiraIssueKey='CPMA-1257', status='ACTIVE', priority='HIGH', severity='MAJOR',
            testType='UI' if ui else 'FUNCTIONAL', tags='tech-map,excel,cpma-1257,automated',
            preconditions='ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/branch/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.',
            testData='input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.',
            apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                   dict(stepOrder=2, actionText='Виконати tracked cleanup та перевірити повторним GET.',
                        expectedText='Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок.')]))


def sync(environment, audit):
    configure()
    c = transport.client(environment)
    report = core.sync(c)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + x['testId']) for x in core.CASES]
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    assert {ac['acId']: ac['text'] for ac in feature['acceptanceCriteria']} == dict(core.ACCEPTANCE_CRITERIA)
    for expected, actual in zip(core.CASES, cases):
        for field in ('title', 'description', 'expectedResult', 'steps', 'apiAutomationIds', 'uiAutomationIds', 'jiraIssueKey'):
            assert actual[field] == expected[field], (expected['testId'], field)
        assert actual['featureId'] == FEATURE and actual['acId'] == expected['acKey']
        assert actual['automation']
    audit.mkdir(parents=True, exist_ok=True)
    (audit / f'tcm-{environment}-definitions.md').write_text('# Verified TCM definitions\n\n```json\n' +
        json.dumps(dict(endpoint=c.base_url, feature=feature, cases=cases, report=report, verified=True), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureId=feature['id'], cases=len(cases), verified=True)))


def preview(environment, audit):
    configure()
    c = transport.client(environment)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.get_optional('/api/ai/projects/1/test-cases/' + x['testId']) for x in core.CASES]
    audit.mkdir(parents=True, exist_ok=True)
    (audit / f'tcm-{environment}-preview.md').write_text('# TCM update preview\n\n```json\n' +
        json.dumps(dict(endpoint=c.base_url, currentFeature=feature, currentCases=cases,
                        proposedDocumentation=core.DOCUMENTATION_PATH.read_text(encoding='utf-8'),
                        proposedCriteria=core.ACCEPTANCE_CRITERIA, proposedCases=core.CASES),
                   ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureId=feature['id'], existingCases=sum(x is not None for x in cases),
                          proposedCases=len(core.CASES), readOnly=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', required=True, choices=['production', 'stage'])
    parser.add_argument('--audit', required=True, type=Path)
    parser.add_argument('--import-results', type=Path)
    parser.add_argument('--feature', choices=[FEATURE, 'REQ-RES-EXPORT-ID'], default=FEATURE,
                        help='Result-import scope; documentation sync is always CPMA-1257')
    parser.add_argument('--preview', action='store_true')
    args = parser.parse_args()
    if args.preview:
        preview(args.environment, args.audit)
    elif args.import_results:
        args.audit.mkdir(parents=True, exist_ok=True)
        transport.AUDIT = args.audit
        transport.import_results(args.environment, args.import_results, args.feature)
    else:
        sync(args.environment, args.audit)
