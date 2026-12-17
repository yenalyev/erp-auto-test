"""Retest existing invoice-name export cases; preserve IDs and unrelated contract."""
import argparse
import json
from pathlib import Path
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-08/invoice-export-null-name'
FEATURE = 'REQ-INVNAME-EXPORT'
IDS = ['TC-INVNAME-EXP-API-001', 'TC-INVNAME-EXP-API-003',
       'TC-INVNAME-EXP-UI-001', 'TC-INVNAME-EXP-UI-002']


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / name).write_text('# TCM readback\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(environment):
    c = transport.client(environment)
    path = '/api/ai/projects/1/'
    feature = c.request('GET', path + 'features/' + FEATURE)
    cases = [c.request('GET', path + 'test-cases/' + tid) for tid in IDS]
    save(f'tcm-{environment}-before.md', dict(endpoint=c.base_url, feature=feature, cases=cases))
    documentation = (ROOT / 'docs/REQ-INVNAME-EXPORT.md').read_text(encoding='utf-8')
    c.request('PUT', path + 'features/' + FEATURE, dict(documentation=documentation))
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-01')
    text = ('XLSX переміщень з Видати/Отримати і Експорт даних містить Назва в накладній: '
            'точне значення свого отримання/партії, без назви клітинка порожня; кількості збережені. '
            'Обидва export endpoints повертають HTTP 200 у звичайному і попартійному режимах '
            '(include_batches=false/true), включно з відсутньою назвою і в рядку, і в партії. '
            'UI: Отримано → По партійно; Експорт даних → Переміщення → Включити партії та техкарти.')
    c.request('PUT', path + 'acceptance-criteria/' + str(ac['id']), dict(text=text))
    for case in cases:
        if case['testId'] != 'TC-INVNAME-EXP-UI-001':
            continue
        action = ('Власна динамічна локація з трьома отриманнями одного ресурсу: дві різні назви '
                  'і відсутня назва. Видати/Отримати → Отримано → сьогодні. Завантажити звичайний XLSX; '
                  'відкрити стрілку експорту → По партійно. Перевірити GET та фактичні файли; '
                  'повторний GET даних після експорту.')
        expected = ('Обидва режими повертають HTTP 200 і завантажують XLSX. Рівно одна колонка '
                    'Назва в накладній; правильні Unicode назви і порожня клітинка для отримання без назви, '
                    'кількості 1/2/3. Отримання і контрольна локація незмінні.')
        update = dict(title='Отримано завантажує назви й порожні значення у звичайному та попартійному XLSX',
                      expectedResult=expected, steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
        c.request('PUT', path + 'test-cases/' + case['testId'], update)
    saved = c.request('GET', path + 'features/' + FEATURE)
    assert saved['documentation'] == documentation
    assert next(a for a in saved['acceptanceCriteria'] if a['acId'] == 'AC-01')['text'] == text
    actual = [c.request('GET', path + 'test-cases/' + tid) for tid in IDS]
    assert actual[2]['expectedResult'] == expected
    for before, after in zip(cases, actual):
        for field in ['featureId', 'acId', 'apiAutomationIds', 'uiAutomationIds']:
            assert before[field] == after[field]
    save(f'tcm-{environment}-records.md', dict(endpoint=c.base_url, feature=saved, cases=actual, readbackVerified=True))
    print(json.dumps(dict(endpoint=c.base_url, featureId=saved['id'], cases=len(actual), readbackVerified=True)))


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    p.add_argument('--import-results', type=Path)
    a = p.parse_args()
    if a.import_results:
        transport.AUDIT = AUDIT
        transport.import_results(a.environment, a.import_results, FEATURE)
    else:
        sync(a.environment)
