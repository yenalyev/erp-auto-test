"""Sync only the NSP description contract/cases; preserve other feature content and run history."""
import argparse
import json
import tomllib
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_production_location_column import import_local_results

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-NON-SER-MAN'
SOURCE = 'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesAdjacentApiTest.java'
SECTION = '## AC-18: редагування лише опису після використання результату'
EXPECTED = ('HTTP 200; повторний GET містить новий description. Решта полів виробництва, кількість10, '
            'UUID і номер партії, усі партії/залишки результату та сировини A/B/C незмінні. '
            'Запис браку або прийнятого переміщення незмінний; контроль C залишається порожнім.')
SPECS = [
    ('013', 'Опис після видачі й приймання4 із виробництва10',
     'descriptionRemainsEditableAfterPartialTransfer', 'Видати4 з A на B і прийняти; перевірити A6/B4.'),
    ('014', 'Опис після складського браку2 із виробництва10',
     'descriptionRemainsEditableAfterDefect', 'Зареєструвати STORAGE брак2 на A; перевірити A8/B0 і брак2.'),
    ('021', 'Опис без використання: збереження, повтор і очищення',
     'descriptionEditReplayAndClearWithoutConsumption', 'Результат не використовувати; A10/B0. Повторити PUT, потім очистити description.'),
    ('022', 'Конкурентні правка опису та видача4 зберігають обидві зміни',
     'concurrentDescriptionAndTransferPreserveBothChanges', 'Прогріти сесію. Зі спільного snapshot через barrier виконати PUT опису та send4; підтвердити перекриття й прийняти4.'),
    ('023', 'Конкурентні правка опису та брак2 зберігають обидві зміни',
     'concurrentDescriptionAndDefectPreserveBothChanges', 'Прогріти сесію. Зі спільного snapshot через barrier виконати PUT опису та STORAGE defect2; підтвердити перекриття.'),
]


def payload():
    ac = next(line.removeprefix('- AC-18: ') for line in
              (ROOT / 'docs/REQ-NSP-ADJACENT.md').read_text(encoding='utf-8').splitlines()
              if line.startswith('- AC-18: '))
    cases = []
    for suffix, title, method, mutation in SPECS:
        concurrent = suffix in ('022', '023')
        expected = EXPECTED if not concurrent else (
            'Обидва запити HTTP200; GET містить новий опис, незмінне виробництво10/UUID/рецепт, '
            + ('A6/B4 і прийняте переміщення4' if suffix == '022' else 'A8/B0 і збережений брак2')
            + '; raw A80/B0/C0, результат C0. Відсутні lost update і подвійне списання. '
              'Перекриття клієнтських запитів не доводить перекриття транзакцій БД.')
        tid = 'TC-NSP-ADJ-API-' + suffix
        cases.append(dict(testId=tid, featureId=FEATURE, acKey='AC-18', title=title,
            description=SOURCE + '#' + method, expectedResult=expected,
            preconditions='ERP dev; ADMIN; fixture створює динамічні A/B/C, ізольовану сировину100 та NSP10 з витратою2/од. Сировина після виробництва80.',
            testData='Маркер nsp-transfer-UUID; cleanup: брак/повернення переміщень → виробництво → надходження → архівація ресурсів/локацій з GET.',
            priority='HIGH', severity='MAJOR', status='ACTIVE', testType='REGRESSION',
            tags='non-series,description,AC-18,automated,dev', apiAutomationIds=[tid], uiAutomationIds=[],
            steps=[dict(stepOrder=1, actionText='Створити ізольоване NSP10 із сировиною2/од.', expectedText='A10, raw80, власний UUID партії.'),
                   dict(stepOrder=2, actionText=mutation, expectedText='Збережені власні ID та всі успішні операції для cleanup.'),
                   dict(stepOrder=3, actionText='GET snapshot; PUT поточного клієнта STOCK з незмінними полями й лише новим description; повторно GET виробництва, браку/руху, запасів та партій.', expectedText=expected)]))
    return dict(featureId=FEATURE, acceptanceCriterion=dict(acKey='AC-18', text=ac),
                documentationSection=SECTION + '\n\n' + ac + '\n\n' +
                    'Автотести: TC-NSP-ADJ-API-013/014; контроль повтору/очищення021; сумісні перегони022/023. '
                    'Запуск: scripts/run_non_series_transfer_dev.ps1 -Groups nsp-description. '
                    'Права: цей scope ADMIN; окрему рольову матрицю й UI не повторює.\n', cases=cases)


def sync_local(audit, result_paths):
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    data = payload()
    path = '/api/ai/projects/1/features/' + FEATURE
    old = client.request('GET', path)
    ac = next(ac for ac in old['acceptanceCriteria'] if ac['acId'] == 'AC-18')
    before = dict(feature=old, cases=[client.get_optional('/api/ai/projects/1/test-cases/' + c['testId']) for c in data['cases']])
    before_path = audit / 'local-tcm-before-sync.json'
    if not before_path.exists():
        before_path.write_text(json.dumps(before, ensure_ascii=False, indent=2), encoding='utf-8')
    documentation = (old.get('documentation') or '').split(SECTION)[0].rstrip() + '\n\n' + data['documentationSection']
    client.request('PUT', path, dict(documentation=documentation))
    client.request('PUT', '/api/ai/projects/1/acceptance-criteria/' + str(ac['id']), dict(text=data['acceptanceCriterion']['text']))
    for case in data['cases']:
        cp = '/api/ai/projects/1/test-cases/' + case['testId']
        existing = client.get_optional(cp)
        client.request('PUT' if existing else 'POST', cp if existing else '/api/ai/projects/1/test-cases', case)
    feature = client.request('GET', path)
    assert feature['documentation'] == documentation
    assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-18')['text'] == data['acceptanceCriterion']['text']
    runs = import_local_results(client, feature['id'], result_paths)
    cases = [client.request('GET', '/api/ai/projects/1/test-cases/' + c['testId']) for c in data['cases']]
    for actual, expected in zip(cases, data['cases']):
        for key in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds', 'steps'):
            assert actual[key] == expected[key], (expected['testId'], key)
        assert actual['featureId'] == FEATURE and actual['acId'] == 'AC-18' and actual['automation']
    latest = {}
    for rp in result_paths:
        for row in json.loads(Path(rp).read_text(encoding='utf-8'))['results']:
            latest[row['testCaseId']] = row['status']
    for tid, status in latest.items():
        actual = client.request('GET', '/api/ai/projects/1/test-cases/' + tid)
        assert actual['executionStatus'] == status, tid
    (audit / ('local-tcm-final.json' if runs else 'local-tcm-prepared.json')).write_text(json.dumps(
        dict(endpoint=client.base_url, feature=feature, cases=cases, runs=runs, readbackVerified=True),
        ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url, featureId=feature['id'], cases=len(cases), runs=[r['id'] for r in runs], readbackVerified=True)))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--local', action='store_true')
    parser.add_argument('--results', nargs='*', default=[])
    args = parser.parse_args()
    args.audit.mkdir(parents=True, exist_ok=True)
    (args.audit / 'tcm-pending-payload.json').write_text(json.dumps(payload(), ensure_ascii=False, indent=2), encoding='utf-8')
    if args.local:
        sync_local(args.audit, args.results)
