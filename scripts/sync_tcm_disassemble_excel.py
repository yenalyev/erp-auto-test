"""Idempotent disassembly Excel sync to explicit production/stage TCM endpoints."""
import argparse
import json
from pathlib import Path
import tomllib
import urllib.error
import urllib.parse
import urllib.request
from sync_tcm_mshp_excel import import_run
from sync_tcm_relocation_batch_accounting import TcmClient

BASE = 'http://localhost:18100'
API = '/api/ai/projects/1'
AUDIT = Path('docs/audits/2026-11-23/disassemble-excel-dev-01')
FEATURE = 'REQ-MFG-DIS'
AC = 'AC-03'
TEXT = 'На сторінці «Виробництво» для типу робіт «Розбір» доступний експорт в Excel: дата, локація, продукт, категорія продукту, об’єм і примітки. Номер партії й техкарта не обов’язкові (уточнення користувача 23.11.2026); додаткові колонки дозволені. Експорт не розкриває даних локацій без effective disassembly.read, зокрема при змішаних storageIds. Для змішаної області дозволені 403 або 200 з точними відфільтрованими записами дозволеної локації (контракт користувача 24.11.2026).'
BLOCK = '''<!-- disassemble-excel:start -->
## Експорт Розбору в Excel

Вимога користувача від 23.11.2026: на сторінці Виробництво, тип робіт «Розбір», додати експорт в Excel.
AC-03: експорт доступний у цьому типі робіт та завантажує Excel із даними Розбору.
Перевірки: доступність кнопки; завантаження валідного XLSX з датою, локацією, продуктом, категорією, обсягом та примітками
власних записів, включно з багаторядковими примітками; виключення іншої локації та іншого ресурсу тієї ж локації;
незмінність записів і залишків після експорту. API: читач disassembly.read на власній локації;
чужа локація окремо повертає HTTP 403. Змішана область storageIds не розкриває чужі дані:
HTTP 403 або 200 із точними записами дозволеної локації. Перевіряються обидва порядки ID та повтор дозволеного ID;
після всіх запитів перевіряються незмінність даних і effective permissions, навіть коли вміст XLSX невалідний.
Користувач 23.11.2026 погодив шість достатніх колонок: номер партії й техкарта не обов’язкові; додаткові колонки дозволені.
Назви аркушів, порядок стовпців і формат порожнього експорту окремо не погоджені.
Автоматизація: DisassembleExcelExportUiTest, DisassembleExcelExportApiTest; suite disassemble-excel-export;
ADMIN та ізольований читач; ERP dev. Пагінація, категорія, порожній результат і повна матриця ролей цим scope не покриті.
<!-- disassemble-excel:end -->'''
CASES = [
    dict(testId='TC-DIS-XLSX-UI-001', title='Розбір: доступна активна кнопка експорту в Excel',
         description='src/test/java/com/erp/tests/ui/DisassembleExcelExportUiTest.java#exportIsAvailableForDisassemble',
         expectedResult='Для типу робіт Розбір відображається активна кнопка Експорт в Excel.',
         steps=[dict(actionText='Відкрити Виробництво на створеній production-локації як ADMIN.'),
                dict(actionText='Вибрати Тип робіт → Розбір та знайти створену партію.'),
                dict(actionText='Перевірити видимість та активність кнопки Експорт в Excel.')]),
    dict(testId='TC-DIS-XLSX-UI-002', title='Розбір: завантажений Excel містить дані обраної локації',
         description='src/test/java/com/erp/tests/ui/DisassembleExcelExportUiTest.java#downloadedWorkbookContainsDisassembleRecords',
         expectedResult='Браузер завантажив валідний .xlsx з двома власними записами: дата, локація, продукт, категорія продукту, числовий об’єм і багаторядкові примітки. Інша локація та інший ресурс тієї ж локації виключені; записи й залишки незмінні. Номер партії та техкарта необов’язкові; додаткові колонки дозволені.',
         steps=[dict(actionText='Створити власні parent/source/дві production-локації, ресурси, техкарти та чотири записи Розбору (2.5, 4, 7 на іншій локації, 9 іншого ресурсу). Зберегти багаторядкові примітки першого запису; перевірити GET.'),
                dict(actionText='Зберегти знімок записів і залишків обох локацій.'),
                dict(actionText='Відкрити Виробництво → Розбір на першій локації; пошук за ресурсом.'),
                dict(actionText='Натиснути Експорт в Excel та прочитати файл із browser download.'),
                dict(actionText='Зіставити дані файла з fixture та повторно прочитати записи й залишки.')]),
    dict(testId='TC-DIS-XLSX-API-001', title='Розбір: читач локації експортує відфільтровані дані',
         description='src/test/java/com/erp/tests/functional/disassemble/DisassembleExcelExportApiTest.java#scopedReaderExportsFilteredWorkbook',
         expectedResult='HTTP 200, attachment .xlsx; точні два записи, обсяги 2.5 і 4, дата та багаторядкові примітки. Чужа локація й інший ресурс відсутні. Чотири записи та залишки обох локацій незмінні.',
         steps=[dict(actionText='Підготувати чотири власні записи й ізольованого користувача з disassembly.read лише на основній локації.'),
                dict(actionText='GET export-analytics/disassemble зі storageIds, product та startDate=endDate=даті запису як читач.'),
                dict(actionText='Прочитати XLSX; зіставити всі рядки; повторити GET записів і залишків.')]),
    dict(testId='TC-DIS-XLSX-API-002', title='Розбір: експорт змішаних локацій не розкриває недоступні дані',
         description='src/test/java/com/erp/tests/functional/disassemble/DisassembleExcelExportApiTest.java#foreignAndMixedLocationExportsDoNotDiscloseData. Регресія витоку чужого запису 7 од. у змішаному XLSX; effective disassembly.read на чужій локації false. Очікування не залежить від того, чи сервер відхиляє весь запит, чи фільтрує його.',
         expectedResult='Лише B → 403. Змішані [A,B], [B,A], [A,A,B] → 403 або 200 з валідним XLSX: лише два записи A обсягом 2.5 і 4. B обсягом 7 та інший ресурс відсутні. Записи, залишки й effective permissions незмінні; перевірка snapshot виконується також при дефекті файла.',
         steps=[dict(actionText='Підготувати читача з disassembly.read лише на першій створеній локації; підтвердити effective permissions.'),
                dict(actionText='GET export-analytics/disassemble з product=назві ресурсу та storageIds=[B], [A,B], [B,A], [A,A,B].'),
                dict(actionText='Перевірити 403 для B; для змішаних — 403 або точний вміст XLSX лише A (2.5, 4), без B (7). Повторно прочитати записи, залишки та effective permissions.')])]


def client():
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    server = 'tcm-ai-prod' if BASE == 'http://tcm.local' else 'tcm-ai'
    token = config['mcp_servers'][server]['env']['TCM_AI_TOKEN']
    def request(method, path, payload=None):
        req = urllib.request.Request(BASE + path, method=method,
            data=None if payload is None else json.dumps(payload, ensure_ascii=False).encode('utf-8'),
            headers={'X-TCM-Ai-Token': token, 'Content-Type': 'application/json', 'Accept': 'application/json'})
        with urllib.request.urlopen(req, timeout=25) as response:
            raw = response.read()
            return json.loads(raw) if raw else None
    return request


def sync(results_path=None):
    request = client()
    feature_path = API + '/features/' + FEATURE
    feature = request('GET', feature_path)
    docs = feature.get('documentation') or ''
    if '<!-- disassemble-excel:start -->' in docs:
        before, rest = docs.split('<!-- disassemble-excel:start -->', 1)
        _, after = rest.split('<!-- disassemble-excel:end -->', 1)
        docs = before.rstrip() + '\n\n' + BLOCK + after
    else:
        docs = docs.rstrip() + '\n\n' + BLOCK
    request('PUT', feature_path, dict(documentation=docs))
    criterion = next((a for a in feature['acceptanceCriteria'] if a['acId'] == AC), None)
    if criterion:
        assert 'Excel' in criterion['text'], 'AC-03 occupied by another contract'
        request('PUT', API + '/acceptance-criteria/' + str(criterion['id']), dict(text=TEXT))
    else:
        criterion = request('POST', API + '/acceptance-criteria', dict(featureId=FEATURE, acKey=AC, text=TEXT))
    for case in CASES:
        path = API + '/test-cases/' + case['testId']
        try:
            request('GET', path)
            exists = True
        except urllib.error.HTTPError as error:
            if error.code not in (400, 404): raise
            exists = False
        api = '-API-' in case['testId']
        payload = dict(case, featureId=FEATURE, acKey=AC, acceptanceCriterionId=criterion['id'],
            priority='HIGH', severity='MAJOR', status='ACTIVE', testType='FUNCTIONAL' if api else 'UI',
            preconditions='dev; ADMIN для arrange; власні динамічні локації та читач; cleanup навіть при FAIL.',
            apiAutomationIds=[case['testId']] if api else [],
            uiAutomationIds=[] if api else [case['testId']], tags='production,disassemble,excel,automated')
        request('PUT' if exists else 'POST', path if exists else API + '/test-cases', payload)
    saved_feature = request('GET', feature_path)
    assert next(a for a in saved_feature['acceptanceCriteria'] if a['acId'] == AC)['text'] == TEXT
    saved_cases = [request('GET', API + '/test-cases/' + c['testId']) for c in CASES]
    for case in saved_cases:
        assert case['featureId'] == FEATURE and case['acId'] == AC
        assert case['apiAutomationIds'] + case['uiAutomationIds'] == [case['testId']]
        assert case['automation'] is True
        expected = next(c for c in CASES if c['testId'] == case['testId'])
        for key in ('title', 'description', 'expectedResult'):
            assert case[key] == expected[key], (case['testId'], key)
        assert [s['actionText'] for s in case['steps']] == [s['actionText'] for s in expected['steps']]
    assert saved_feature['documentation'] == docs
    record = dict(endpoint=BASE, feature=saved_feature, cases=saved_cases, verified=True)
    if results_path:
        payload = json.loads(Path(results_path).read_text(encoding='utf-8'))
        payload['featureId'] = saved_feature['id']
        payload.pop('acId', None)
        config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        assert payload['environment'] == 'dev'
        if BASE == 'http://localhost:18100':
            imported = import_run(TcmClient(BASE, config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']), payload)
        else:
            response = request('POST', API + '/test-runs/import', payload)
            assert response['matched'] == len(payload['results']) and not response['unmatched'] and not response['outOfScope']
            readback = request('GET', API + '/test-runs/' + str(response['runId']))
            assert readback['environment'] == 'dev'
            assert {r['testId']:r['status'] for r in readback['items']} == {r['testCaseId']:r['status'] for r in payload['results']}
            imported = dict(importResponse=response, readback=readback)
        record['run'] = imported['readback']
        record['importResponse'] = imported['importResponse']
        for result in payload['results']:
            if result.get('errorMessage'):
                saved = next(i for i in record['run']['items'] if i['testId'] == result['testCaseId'])
                assert saved['actualResult'] == result['errorMessage'], result['testCaseId']
        record['cases'] = [request('GET', API + '/test-cases/' + c['testId']) for c in CASES]
        expected_statuses = {r['testCaseId']: r['status'] for r in payload['results']}
        for case in record['cases']:
            if case['testId'] in expected_statuses:
                assert case['executionStatus'] == expected_statuses[case['testId']]
    AUDIT.mkdir(parents=True, exist_ok=True)
    label = 'prod' if BASE == 'http://tcm.local' else 'stage'
    (AUDIT / (label + '-tcm-readback.json')).write_text(json.dumps(record, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(endpoint=BASE, featureDbId=saved_feature['id'], acDbId=criterion['id'],
        cases=[c['testId'] for c in saved_cases], runId=record.get('run', {}).get('id'), verified=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--results')
    parser.add_argument('--base-url', choices=['http://tcm.local', 'http://localhost:18100'], required=True)
    parser.add_argument('--audit', type=Path, required=True)
    args = parser.parse_args()
    BASE, AUDIT = args.base_url, args.audit
    sync(args.results)
