"""Maintain CPMA-6646 acceptance criteria and existing cases on explicit TCM endpoints."""
import argparse
import json
from pathlib import Path

from sync_tcm_product_weight import client

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-RES-EXPORT-ID'
ACS = {
    'AC-02': 'CPMA-6646: Повний набір експортованих ID відповідає контрольній вибірці БД. Кожен ресурс експортується рівно один раз, без повторів, пропусків і зайвих ID; однаковий count не є достатньою перевіркою.',
    'AC-03': 'CPMA-6646: На одному незмінному snapshot результат залишається повним і унікальним при переході custom → generic plan. Пагінація має стабільний порядок за унікальним ID.',
    'AC-04': 'CPMA-6646: Активні й архівовані ресурси зберігають правильні ID, статуси та решту метаданих.',
    'AC-05': 'CPMA-6646: API/UI suite resource-excel-export проходить; перевірки унікальності не послаблені.',
}
CASE_IDS = ['TC-RES-XLS-ID-API-001', 'TC-RES-XLS-ID-API-002', 'TC-RES-XLS-ID-API-003', 'TC-RES-XLS-ID-UI-001']
MARKER = '### Ретест CPMA-6646 — 15.12.2026'
NOTE = '''AC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.
Код: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.
Нестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.
Звіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.'''


def evidence(audit, name, payload):
    audit.mkdir(parents=True, exist_ok=True)
    (audit / (name + '.md')).write_text('# TCM evidence\n\n```json\n'
        + json.dumps(payload, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(environment, audit):
    c = client(environment)
    base = '/api/ai/projects/1'
    path = base + '/features/' + FEATURE
    before = c.request('GET', path)
    cases = {tid: c.request('GET', base + '/test-cases/' + tid) for tid in CASE_IDS}
    evidence(audit, 'tcm-' + environment + '-before', dict(endpoint=c.base_url, feature=before, cases=cases))
    c.request('PUT', path, dict(title=before['title'], documentation=(ROOT/'docs/RESOURCE_EXCEL_ID_TEST_PLAN.md').read_text(encoding='utf-8')))
    acs = {ac['acId']: ac for ac in before['acceptanceCriteria']}
    for key, text in ACS.items():
        if key in acs:
            c.request('PUT', base + '/acceptance-criteria/' + str(acs[key]['id']), dict(featureId=FEATURE, text=text))
        else:
            c.request('POST', base + '/acceptance-criteria', dict(featureId=FEATURE, acKey=key, text=text))
    for tid, case in cases.items():
        description = (case.get('description') or '').split('\n\n' + MARKER)[0] + '\n\n' + MARKER + '\n\n' + NOTE
        payload = dict(title=case['title'], description=description)
        if tid in ('TC-RES-XLS-ID-API-002', 'TC-RES-XLS-ID-UI-001'):
            expected = case['expectedResult'].split('\nCPMA-6646:')[0]
            payload['expectedResult'] = expected + '\nCPMA-6646: Повний набір ID збігається з контрольним каталогом до/після завантаження; жодних повторів, пропусків або зайвих ID. Точні метадані активного та архівованого ресурсів збережені.'
        c.request('PUT', base + '/test-cases/' + tid, payload)
    after = c.request('GET', path)
    saved = {tid: c.request('GET', base + '/test-cases/' + tid) for tid in CASE_IDS}
    assert after['documentation'] == (ROOT/'docs/RESOURCE_EXCEL_ID_TEST_PLAN.md').read_text(encoding='utf-8')
    actual = {ac['acId']: ac['text'] for ac in after['acceptanceCriteria']}
    assert all(actual[k] == v for k, v in ACS.items())
    assert actual['AC-01'] == acs['AC-01']['text']
    for tid, case in saved.items():
        assert MARKER in case['description'] and NOTE in case['description']
        for field in ('id', 'automation', 'apiAutomationIds', 'uiAutomationIds', 'executionStatus', 'featureId', 'acId'):
            assert case.get(field) == cases[tid].get(field), (tid, field)
        if tid in ('TC-RES-XLS-ID-API-002', 'TC-RES-XLS-ID-UI-001'):
            assert 'Повний набір ID збігається' in case['expectedResult']
    evidence(audit, 'tcm-' + environment + '-readback', dict(endpoint=c.base_url, feature=after, cases=saved, readbackVerified=True))
    print(json.dumps(dict(endpoint=c.base_url, featureId=after['id'], cases={t: v['id'] for t,v in saved.items()}, readbackVerified=True)), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    p.add_argument('--audit', type=Path, required=True)
    args = p.parse_args()
    sync(args.environment, args.audit)
