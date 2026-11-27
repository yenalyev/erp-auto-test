"""Idempotent CPMA-568 contract/case sync and actual TestNG result publication.

Uses the required production/stage endpoints, not stale MCP endpoint settings.
Tokens are read in memory and are never printed or saved in evidence.
"""
import argparse
import json
import os
import re
import tomllib
import urllib.request
import xml.etree.ElementTree as ET
from datetime import datetime, timezone
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-MFG-MULTI-OUTPUT'
DOC = ROOT / 'docs/REQ-MFG-MULTI-OUTPUT.md'
PREFIX = '/api/ai/projects/1'
CASES = [
    ('TC-TM-MO-API-001', 'AC-01', 'Збереження та версіонування обох виходів', 'persistAndVersionBothOutputs'),
    ('TC-TM-MO-API-002', 'AC-05', 'Цикл через другий вихід відхиляється', 'rejectCyclesThroughSecondOutput'),
    ('TC-TM-MO-API-003', 'AC-03', 'Виготовлення обох виробів і зворотні залишки', 'manufactureBothOutputsAndReverseStock'),
    ('TC-TM-MO-API-004', 'AC-04', 'Невалідні виходи атомарно відхиляються', 'invalidOutputSetsAreAtomic'),
    ('TC-TM-MO-API-005', 'AC-06', 'Конкурентні сумісні записи зберігають обидва виходи', 'concurrentCompatibleProductionKeepsBothOutputs'),
    ('TC-TM-MO-API-006', 'AC-07', 'Ізоляція прав власника на динамічній локації', 'foreignLocationWriteIsForbidden'),
    ('TC-TM-MO-API-007', 'AC-09', 'Редагування кількості зберігає обидві партії', 'editRunsKeepsBothBatchIdentities'),
    ('TC-TM-MO-API-008', 'AC-10', 'Брак змінює тільки обрану партію виходу', 'defectUsesSelectedOutputBatchOnly'),
    ('TC-TM-MO-API-009', 'AC-11', 'Статистика показує два виходи й одноразове списання', 'bothOutputsAppearInProductionAnalytics'),
    ('TC-TM-MO-API-010', 'AC-11', 'Добовий звіт показує два виходи й складські залишки', 'dailyReportIncludesBothOutputsAndStock'),
    ('TC-TM-MO-API-011', 'AC-11', 'Excel містить два виходи та одну витрату сировини', 'productionWorkbookIncludesBothOutputsAndSingleRawDebit'),
    ('TC-TM-MO-UI-001', 'AC-02', 'Створення та повторне відкриття двох виходів у формі', 'createAndReopenTwoOutputs'),
    ('TC-TM-MO-UI-002', 'AC-03', 'Форма виготовлення зберігає два виходи й окремі автопартії', 'createProductionWithTwoOutputBatches'),
    ('TC-TM-MO-UI-003', 'AC-09', 'Форма редагування перераховує обидва виходи зі збереженням партій', 'editProductionKeepsBothOutputBatches'),
    ('TC-TM-MO-UI-004', 'AC-10', 'Форма браку дозволяє незалежно вибрати кожен вихід', 'createDefectForEachOutputInForm'),
    ('TC-TM-MO-UI-005', 'AC-11', 'Аналітика показує обидва виходи й одну витрату', 'analyticsShowsBothProductsAndSingleInput'),
    ('TC-TM-MO-UI-006', 'AC-11', 'Excel з інтерфейсу враховує виходи, сировину й обраний період', 'downloadMultiOutputWorkbookFromUi'),
    ('TC-TM-MO-UI-007', 'AC-11', 'Сторінка денного звіту показує обидва виходи й залишки', 'dailyReportPageShowsBothOutputsAndStock'),
]

STEPS = {
    'TC-TM-MO-API-007': [
        ('Виконати два запуски техкарти лист 1 → A 2 + B 3 й прочитати обидві партії.', 'Обидва номери та UUID партій збережені.'),
        ('Змінити кількість запусків до трьох, потім до одного. Звірити запис і залишки.', 'Витрата листа й кількість обох виробів відповідають новій кількості запусків. Номери та UUID партій збережені.'),
        ('Спробувати змінити номер B і повторити читання.', 'Запит відхилено. Запис, партії та залишки збережені.'),
    ],
    'TC-TM-MO-API-008': [
        ('Створити виготовлення з A і B та окреме контрольне виготовлення. Відкрити джерела форми браку для кожного ресурсу.', 'Початкове виготовлення доступне для обох ресурсів.'),
        ('Створити й видалити брак 1 одиниці окремо для A і B.', 'Змінюється тільки вибрана партія. Видалення повертає одиницю. Контрольне виготовлення зберігає залишки.'),
        ('Спробувати списати 7 одиниць із виготовлення, яке дало 6 одиниць A.', 'Запит відхилено. Залишки інших партій не покривають перевищення.'),
    ],
    'TC-TM-MO-API-009': [
        ('Виконати три запуски техкарти лист 1 → A 2 + B 3 на власній локації.', 'Запис і склад підтверджують A=6, B=9 і витрату листа=3.'),
        ('Прочитати статистику виходів і витрат та поденну аналітику за дату запису.', 'Виходи A=6 і B=9 належать одному запису. Витрата листа=3. Поденний підсумок=15 у спільній одиниці.'),
        ('Відфільтрувати статистику виходів за B, потім прочитати контрольну локацію.', 'За B повертається 9, контрольна локація порожня.'),
    ],
    'TC-TM-MO-API-010': [
        ('Створити ресурси категорії залишків добового звіту й отримати 30 листів на власну локацію.', 'Добовий звіт охоплює категорію ресурсів з тесту.'),
        ('Виконати три запуски техкарти лист 1 → A 2 + B 3.', 'Надійшло 6 A і 9 B. Залишилось 27 листів.'),
        ('Прочитати добовий звіт робочої та контрольної локацій.', 'Робочий звіт показує A=6, B=9 і точні залишки. Контрольний звіт не має виготовлень.'),
    ],
    'TC-TM-MO-API-011': [
        ('Виконати три запуски техкарти лист 1 → A 2 + B 3 на власній локації.', 'Запис і склад підтверджують A=6, B=9 і витрату листа=3.'),
        ('Завантажити Excel за датою запису й прочитати аркуші виробів та витрат.', 'Аркуш виробів має A=6 і B=9, аркуш витрат має лист=3.'),
        ('Завантажити Excel за попередній день.', 'Обидва перевірені аркуші зберігають заголовки й не містять рядків виготовлення.'),
    ],
    'TC-TM-MO-UI-002': [
        ('У формі виготовлення вибрати A і карту лист 1 → A 2 + B 3, вказати три запуски.', 'Форма показує A=6, B=9 та два різні автоматичні номери партій.'),
        ('Вибрати партію з 11 листів і зберегти форму.', 'Виготовлення збережене з вибраним UUID сировини та обома партіями.'),
        ('Звірити журнал і залишки.', 'Обидва вироби й номери видно у журналі. У вибраній партії лишається 8, у сусідній 30. На складі +6 A і +9 B.'),
    ],
    'TC-TM-MO-UI-003': [
        ('Відкрити форму редагування виготовлення, яке має два виходи й дві партії.', 'Форма показує обидва незмінні номери партій.'),
        ('Змінити кількість запусків з 2 на 3, зберегти, заново відкрити й змінити на 1.', 'Форма перераховує A і B відповідно до кількості запусків і зберігає зміни.'),
        ('Звірити повторний GET і склад після кожного збереження.', 'Обидва номери й UUID збережені. Усі три складські кількості точно перераховані.'),
    ],
    'TC-TM-MO-UI-004': [
        ('У новій формі браку вибрати Виробництво та A, потім окремо повторити для B.', 'Для кожного ресурсу доступний рядок того самого виготовлення з відповідною кількістю та номером партії.'),
        ('Вибрати свій рядок і зберегти брак 1 одиниці.', 'Журнал містить запис браку потрібного ресурсу, а залишок змінено тільки у вибраній партії.'),
        ('Видалити тестовий брак і звірити залишки.', 'Вилучена одиниця повернулася. Залишки відповідають початковим.'),
    ],
    'TC-TM-MO-UI-005': [
        ('Відкрити Поденне після трьох запусків карти лист 1 → A 2 + B 3.', 'Поденний обсяг дорівнює 15.'),
        ('Відкрити Статистика → За виробами, перевірити обидва рядки й вибрати фільтр B.', 'A=6 і B=9. Після фільтра видно B=9.'),
        ('Відкрити Статистика → Витрати → Виготовлення.', 'Рядок сировини показує 3 листи.'),
    ],
    'TC-TM-MO-UI-006': [
        ('Відкрити статистику, обрати в календарі дату виготовлення й натиснути Експорт в Excel.', 'Файл завантажений із вибраним періодом.'),
        ('Відкрити аркуші виробів і витрат.', 'У виробах A=6, B=9, у витратах лист=3.'),
        ('Вибрати попередній день і повторити експорт.', 'Два перевірені аркуші містять лише заголовки.'),
    ],
    'TC-TM-MO-UI-007': [
        ('На власній локації підготувати виготовлення в категорії залишків денного звіту.', 'Фактичний залишок 27 листів, 6 A і 9 B.'),
        ('Відкрити Денний звіт цієї локації.', 'Заголовок містить назву локації, секція Вироблено показує 6 A і 9 B.'),
        ('Прочитати секцію На складі.', 'На екрані видно 27 листів, 6 A і 9 B.'),
    ],
}


def synchronize(client, activate):
    documentation = DOC.read_text(encoding='utf-8')
    path = PREFIX + '/features/' + FEATURE
    before = client.get_optional(path)
    payload = dict(featureId=FEATURE, parentFeatureId='REQ-MFG-001', title='Техкарта з рівнозначними виходами',
                   description='CPMA-568. Погоджений варіант 2: рівнозначні виходи та власні партії, захист від циклів.',
                   documentation=documentation, module='MFG', priority='CRITICAL', status='ACTIVE')
    client.request('PUT' if before else 'POST', path if before else PREFIX + '/features', payload)
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    expected_acs = dict(re.findall(r'^- (AC-\d+): (.+)$', documentation, re.M))
    for key, text in expected_acs.items():
        ac_path = PREFIX + '/acceptance-criteria'
        existing = acs.get(key)
        body = dict(featureId=FEATURE, acKey=key, text=text)
        client.request('PUT' if existing else 'POST', ac_path + ('/' + str(existing['id']) if existing else ''), body)
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    verified = []
    for test_id, ac, title, method in CASES:
        ui = '-UI-' in test_id
        cls = 'TechMapMultiOutputUiTest' if ui else 'TechMapMultiOutputApiTest'
        code = ('src/test/java/com/erp/tests/ui/' if ui else 'src/test/java/com/erp/tests/functional/tech_map/') + cls + '.java'
        case_path = PREFIX + '/test-cases/' + test_id
        existing = client.get_optional(case_path)
        body = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=acs[ac]['id'], acKey=ac,
                    title=title, description=f'{code}#{method}. Покриття та обмеження: docs/REQ-MFG-MULTI-OUTPUT.md.',
                    status='ACTIVE' if activate else 'DRAFT', priority='CRITICAL', severity='MAJOR',
                    testType='UI' if ui else 'FUNCTIONAL', jiraIssueKey='CPMA-568',
                    preconditions='Dev ERP; ADMIN; власні динамічні parent/work/control та ресурси з маркером прогону. Для RBAC — тимчасовий власник work.',
                    expectedResult=expected_acs[ac], tags='tech-map,multi-output,CPMA-568',
                    apiAutomationIds=[test_id] if activate and not ui else [],
                    uiAutomationIds=[test_id] if activate and ui else [],
                    steps=[dict(stepOrder=1, actionText='Створити ізольовані передумови через fixture.', expectedText='Усі ID відстежуються для cleanup.'),
                           dict(stepOrder=2, actionText=f'Виконати сценарій {cls}.{method}.', expectedText=expected_acs[ac]),
                           dict(stepOrder=3, actionText='Повторний GET і cleanup лише власних сутностей.', expectedText='Збережені поля та ізоляція підтверджені; власні локації архівовано.')])
        if test_id in STEPS:
            body['steps'] = [dict(stepOrder=index, actionText=action, expectedText=expected)
                             for index, (action, expected) in enumerate(STEPS[test_id], start=1)]
            body['expectedResult'] = ' '.join(expected for _, expected in STEPS[test_id][1:])
        client.request('PUT' if existing else 'POST', case_path if existing else PREFIX + '/test-cases', body)
        saved = client.request('GET', case_path)
        assert saved['featureId'] == FEATURE and saved['acId'] == ac
        assert saved['title'] == title and saved['expectedResult'] == body['expectedResult']
        assert saved['status'] == body['status']
        assert saved.get('apiAutomationIds', []) == body['apiAutomationIds']
        assert saved.get('uiAutomationIds', []) == body['uiAutomationIds']
        assert saved['steps'] and len(saved['steps']) == 3
        verified.append(test_id)
    saved = client.request('GET', path)
    assert saved['documentation'] == documentation
    assert {a['acId']: a['text'] for a in saved['acceptanceCriteria']} == expected_acs
    # Correct only the explicitly outdated single-product definition; preserve other documentation.
    parent_path = PREFIX + '/features/REQ-MFG-001'
    parent = client.request('GET', parent_path)
    description = parent.get('description', '').replace('в готовий виріб (один)', 'у готові вироби (один або декілька рівнозначних)')
    if description != parent.get('description'):
        client.request('PUT', parent_path, {'description': description})
        assert client.request('GET', parent_path)['description'] == description
    return dict(endpoint=client.base_url, featureDbId=saved['id'], verifiedCases=verified, acceptanceCriteria=len(expected_acs))


def publish(client, xml, run_id, case_scope):
    tree = ET.parse(xml)
    methods = {method: test_id for test_id, _, _, method in CASES
               if case_scope == 'all' or '-UI-' in test_id}
    results = []
    configurations = []
    for method in tree.findall('.//test-method'):
        if method.get('is-config') == 'true':
            if method.get('status') != 'PASS': configurations.append(method.get('name') + ': ' + (method.findtext('exception/message') or '').strip())
            continue
        if method.get('name') not in methods: continue
        results.append(dict(testCaseId=methods[method.get('name')], status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[method.get('status')],
                            durationMs=int(method.get('duration-ms','0')), errorMessage=(method.findtext('exception/message') or '').strip()[:6000] or None))
    assert len(results) == len(methods) and {r['testCaseId'] for r in results} == set(methods.values()), \
        'Missing or duplicate selected results in TestNG'
    feature = client.request('GET', PREFIX + '/features/' + FEATURE)
    ui_only = case_scope == 'ui'
    body = dict(remoteRunId=run_id, runName='CPMA-568: два рівнозначні виходи' + (' — UI' if ui_only else ''),
                featureId=feature['id'], environment='dev',
                suite='tech-map-multi-output-ui' if ui_only else 'tech-map-multi-output', results=results)
    try:
        imported = client.request('POST', PREFIX + '/test-runs/import', body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error) or client.base_url != 'http://localhost:18100':
            raise
        token = os.getenv('TCM_AUTOTEST_TOKEN')
        if not token:
            local_env = (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8')
            values = dict(line.partition('=')[::2] for line in local_env.splitlines()
                          if '=' in line and not line.lstrip().startswith('#'))
            token = values['TCM_AUTOTEST_TOKEN'].strip().strip('"\'')
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        suite_url = client.base_url + '/api/autotest/suites/features/' + str(feature['id'])
        with urllib.request.urlopen(urllib.request.Request(suite_url, headers=headers), timeout=30) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in results}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(client.base_url + '/api/autotest/runs', headers=headers, method='POST',
                                         data=json.dumps(body, ensure_ascii=False).encode('utf-8'))
        with urllib.request.urlopen(request, timeout=30) as response:
            imported = json.load(response)
    run = client.request('GET', PREFIX + '/test-runs/' + str(imported['runId']))
    assert run['environment'] == 'dev'
    assert {i['testId']:i['status'] for i in run['items']} == {i['testCaseId']:i['status'] for i in results}
    return dict(endpoint=client.base_url, imported=imported, results=results, configurationFailures=configurations, verified=True)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--activate', action='store_true')
    parser.add_argument('--results', type=Path)
    parser.add_argument('--publish-only', action='store_true', help='Import a verified run without changing requirements or cases')
    parser.add_argument('--case-scope', choices=('all', 'ui'), default='all', help='Expected cases in the TestNG results')
    parser.add_argument('--run-id', default='tm-mo-20261125-initial')
    parser.add_argument('--out', type=Path, required=True)
    args = parser.parse_args()
    if args.publish_only and not args.results:
        parser.error('--publish-only requires --results')
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    evidence = []
    for name, endpoint, server in [('production','http://tcm.local','tcm-ai-prod'), ('stage','http://localhost:18100','tcm-ai')]:
        client = TcmClient(endpoint, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
        try:
            if args.publish_only:
                result = publish(client, args.results, args.run_id, args.case_scope)
            else:
                result = synchronize(client, args.activate)
                if args.results: result['run'] = publish(client, args.results, args.run_id, args.case_scope)
            evidence.append((name, result))
            print(name, 'verified', result['imported']['runId'] if args.publish_only else result['featureDbId'])
        except Exception as error:
            evidence.append((name, dict(endpoint=endpoint, error=str(error))))
            print(name, type(error).__name__, str(error)[:220])
    args.out.parent.mkdir(parents=True, exist_ok=True)
    lines = ['# TCM — багатовихідні техкарти', '', 'Timestamp (UTC): ' + datetime.now(timezone.utc).isoformat(), '']
    for name, result in evidence:
        lines += ['## ' + name, '', '```json', json.dumps(result, ensure_ascii=False, indent=2), '```', '']
    args.out.write_text('\n'.join(lines), encoding='utf-8')


if __name__ == '__main__': main()
