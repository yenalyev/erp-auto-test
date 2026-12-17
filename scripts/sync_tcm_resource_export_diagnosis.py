"""Append verified resource-export diagnosis; preserve AC, expected results and execution history."""
import argparse
import json
from pathlib import Path

from sync_tcm_product_weight import client

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-RES-EXPORT-ID'
CASE_IDS = ['TC-RES-XLS-ID-API-002', 'TC-RES-XLS-ID-UI-001']
MARKER = '### Діагностика дублювання 15.12.2026'
NOTE = '''У двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.
Доказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.
Це діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.'''


def sync(environment, audit):
    c = client(environment)
    base = '/api/ai/projects/1'
    feature_path = base + '/features/' + FEATURE
    feature_before = c.request('GET', feature_path)
    before = {tid: c.request('GET', base + '/test-cases/' + tid) for tid in CASE_IDS}
    documentation = (ROOT / 'docs/RESOURCE_EXCEL_ID_TEST_PLAN.md').read_text(encoding='utf-8')
    descriptions = {tid: (case.get('description') or '').split('\n\n' + MARKER)[0]
                    + '\n\n' + MARKER + '\n\n' + NOTE for tid, case in before.items()}
    audit.mkdir(parents=True, exist_ok=True)
    (audit / f'tcm-{environment}-before.md').write_text('# Read before update\n\n```json\n'
        + json.dumps(dict(endpoint=c.base_url, feature=feature_before, cases=before), ensure_ascii=False, indent=2)
        + '\n```\n', encoding='utf-8')
    if feature_before.get('documentation') != documentation:
        c.request('PUT', feature_path, dict(documentation=documentation))
    for tid in CASE_IDS:
        if before[tid].get('description') != descriptions[tid]:
            c.request('PUT', base + '/test-cases/' + tid,
                      dict(title=before[tid]['title'], description=descriptions[tid]))
    feature_after = c.request('GET', feature_path)
    after = {tid: c.request('GET', base + '/test-cases/' + tid) for tid in CASE_IDS}
    assert feature_after['documentation'] == documentation
    assert feature_after['acceptanceCriteria'] == feature_before['acceptanceCriteria']
    for tid, case in after.items():
        assert case['description'] == descriptions[tid]
        for field in ('id', 'featureId', 'acId', 'expectedResult', 'steps', 'executionStatus',
                      'automation', 'apiAutomationIds', 'uiAutomationIds', 'status'):
            assert case.get(field) == before[tid].get(field), (tid, field)
        for field in set(case) | set(before[tid]):
            if field not in ('description', 'updatedAt'):
                assert case.get(field) == before[tid].get(field), (tid, field)
    (audit / f'tcm-{environment}-readback.md').write_text('# Verified diagnosis update\n\n```json\n'
        + json.dumps(dict(endpoint=c.base_url, feature=feature_after, cases=after,
                          readbackVerified=True, newRunCreated=False), ensure_ascii=False, indent=2)
        + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureId=feature_after['id'],
                         cases={tid: case['id'] for tid, case in after.items()},
                         readbackVerified=True, newRunCreated=False)), flush=True)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    parser.add_argument('--audit', type=Path, required=True)
    args = parser.parse_args()
    sync(args.environment, args.audit)
