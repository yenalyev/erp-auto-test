"""Maintain the agreed invoice-name contract and publish verified dev runs to both TCMs."""
import argparse
import json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-25/resource-invoice-names-r1'
FEATURE = 'REQ-RES-INVOICE-NAMES'
SPECS = [
    ('API-001', 'AC-02', 'Глобальний пошук за назвою ресурсу та назвами накладних',
     'globalSearchReturnsCanonicalAndAccountingMatches',
     'GET catalogue: canonical name, ACCOUNTING alias у трьох регістрах, FLIGHT, відсутній збіг.',
     'Точні ID без дублів; усі ACCOUNTING назви — JSON array; FLIGHT виключений; сусіди незмінні.'),
    ('API-002', 'AC-05', 'Пошук назв накладних зберігає видимість і пагінацію',
     'scopedSearchPreservesVisibilityAndPagination',
     'Обмежена локація, alias, size=1, page=0/1; контрольна локація; canonical search.',
     'Тільки наданий ресурс, totalElements=1; недоступний sibling і контрольна локація без результатів.'),
    ('API-003', 'AC-05', 'Анонімний користувач не читає назви накладних',
     'anonymousCannotReadInvoiceAliases', 'GET resources без автентифікації за alias.',
     'HTTP 401/403 без назв; повторний ADMIN GET незмінний.'),
    ('UI-001', 'AC-01', 'Пунктирне підкреслення та tooltip усіх назв накладних',
     'namesHaveDottedUnderlineAndCompleteTooltip', 'Відкрити довідник у власній локації, навести на назву ресурсу.',
     'Computed underline/dotted/offset 3px як Тех. карта; tooltip має дві ACCOUNTING назви, без FLIGHT; plain без trigger.'),
    ('UI-002', 'AC-03', 'Збіг лише в накладних показує дрібний підпис і підсвічування',
     'aliasOnlySearchShowsSmallHighlightedSubtitle', 'Пошук за alias нижнім регістром, потім canonical+alias term.',
     'Один дозволений рядок, дві відповідні назви в підписі, два mark; менший шрифт, однаковий колір mark.'),
    ('UI-003', 'AC-03', 'Підпис У накладній: показує відповідні назви; лапки необов’язкові',
     'aliasSubtitleShowsMatchingInvoiceNames', 'Пошук тільки за назвою накладної.',
     'Підпис починається У накладній: та містить точні відповідні назви. Уточнення користувача 2026-11-25: відсутність лапок є нормою, лапки не є критерієм приймання.'),
    ('UI-004', 'AC-03', 'Збіг у назві ресурсу приховує підпис накладної',
     'canonicalNameMatchSuppressesInvoiceSubtitle', 'Пошук term, спільний для canonical та alias; name-only; очистити; невідомий term.',
     'Підпис відсутній при canonical match і порожньому пошуку, mark в назві збережено; empty state правильний.'),
    ('UI-005', 'AC-04', 'Картка через олівець показує назви накладних і після reload',
     'resourceCardDisplaysInvoiceNamesAfterReload',
     'Звірити всі назви в tooltip довідника, відкрити той самий ресурс олівцем, перезавантажити картку та відкрити сусідню картку без назв.',
     'Обидві ACCOUNTING назви видимі одразу і після reload; сусід не показує чужих назв.'),
]


def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = None
    core.FEATURE_TITLE = 'Довідник ресурсів — назви з накладних'
    core.FEATURE_DESCRIPTION = 'Tooltip назв, пошук canonical/ACCOUNTING, умовний підпис з highlight, назви в картці через олівець. Контракт користувача 2026-11-25.'
    core.FEATURE_MODULE = 'RES'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-RES-INVOICE-NAMES.md'
    core.ACCEPTANCE_CRITERIA = [
        ('AC-01', 'Назва ресурсу з назвами накладних має пунктирне нижнє підкреслення як Тех. карта на Виробництво; hover tooltip показує всі назви. Без назв — без цього стилю.'),
        ('AC-02', 'Поле пошуку шукає за назвою ресурсу і назвами в накладних; зберігає частковий регістронезалежний пошук без дублювання рядка за кількома aliases.'),
        ('AC-03', 'Якщо пошук є в назві накладної, але відсутній у назві ресурсу, під назвою показано дрібний текст У накладній: …. Збіг підсвічено як у назві. За canonical match або порожнього пошуку підпис відсутній. Уточнення користувача 2026-11-25: відсутність лапок є нормою; лапки не є критерієм приймання.'),
        ('AC-04', 'Картка ресурсу через олівець /resources/update/:id теж показує назви в накладних одразу й після reload. Маршрут явно підтверджено користувачем 2026-11-25.'),
        ('AC-05', 'Регресія: пошук зберігає область видимості локації, правильні content/count/pagination та заборону anonymous; читання не змінює ресурси й mappings.'),
    ]
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        cls = 'ResourceInvoiceNamesUiTest' if ui else 'ResourceInvoiceNamesApiTest'
        source = ('src/test/java/com/erp/tests/ui/' if ui else 'src/test/java/com/erp/tests/functional/resource/') + cls + '.java'
        test_id = 'TC-RES-INAMES-' + suffix
        core.CASES.append(dict(testId=test_id, featureId=FEATURE, acKey=ac, title=title,
            description=f'{source}#{method}\n{action}', expectedResult=expected,
            preconditions='ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.',
            testData='Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.',
            priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI' if ui else 'FUNCTIONAL',
            tags='resources,invoice-names,accounting,automated,dev',
            apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)]))


def sync(environment, audit):
    configure()
    c = transport.client(environment)
    result = core.sync(c)
    feature = c.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = [c.request('GET', '/api/ai/projects/1/test-cases/' + s['testId']) for s in core.CASES]
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    actual_acs = {a['acId']: a['text'] for a in feature['acceptanceCriteria']}
    assert all(actual_acs[k] == v for k, v in core.ACCEPTANCE_CRITERIA)
    for expected, actual in zip(core.CASES, cases):
        for field in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds', 'steps'):
            if field == 'steps':
                assert [(s['actionText'], s.get('expectedText')) for s in actual[field]] == [(s['actionText'], s.get('expectedText')) for s in expected[field]]
            else:
                assert actual.get(field) == expected[field], (expected['testId'], field)
        assert actual['featureId'] == FEATURE and actual['acId'] == expected['acKey']
    audit.mkdir(parents=True, exist_ok=True)
    (audit / f'tcm-{environment}-records.md').write_text('# TCM records readback\n\n```json\n' + json.dumps(dict(endpoint=c.base_url, sync=result, feature=feature, cases=cases, readbackVerified=True), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureId=feature['id'], cases=len(cases), readbackVerified=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    parser.add_argument('--import-results', type=Path)
    parser.add_argument('--audit-dir', type=Path, default=AUDIT)
    args = parser.parse_args()
    if args.import_results:
        transport.AUDIT = args.audit_dir
        transport.import_results(args.environment, args.import_results, FEATURE)
    else:
        sync(args.environment, args.audit_dir)
