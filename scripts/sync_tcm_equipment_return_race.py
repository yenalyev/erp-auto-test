"""Idempotent, read-back verified sync for the equipment return race regression."""
import argparse
import json
import socket
import sys
import tomllib
import xml.etree.ElementTree as ET
from functools import lru_cache
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/equipment-return-race-r1'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-EQU-004'
SOURCE = 'src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#'
METHODS = {
    'assignmentAndReturnShareOneHistory': 'TC-EQ-AH-API-001',
    'concurrentReturnCreatesOneHistoryEvent': 'TC-EQ-AH-API-002',
    'assignmentHistoryRespectsLocationAccess': 'TC-EQ-AH-API-003',
    'concurrentReturnsOfDifferentUnitsRemainIsolated': 'TC-EQ-AH-API-004',
    'repeatedReturnDoesNotChangeSavedHistory': 'TC-EQ-AH-API-005',
}
socket.getaddrinfo = lru_cache(maxsize=64)(socket.getaddrinfo)


def evidence(name, value):
    if name.endswith('-before') and (AUDIT / (name + '.md')).exists():
        return
    (AUDIT / (name + '.md')).write_text('# TCM evidence\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def definitions(client, label):
    path = BASE + '/features/' + FEATURE
    old = client.request('GET', path)
    evidence(label + '-feature-before', old)
    text = next(line.split('.** ', 1)[1] for line in
                (ROOT / 'docs/REQ-EQU-004-equipment-history.md').read_text(encoding='utf-8').splitlines()
                if line.startswith('- **AC-06.** '))
    ac = next(a for a in old['acceptanceCriteria'] if a['acId'] == 'AC-06')
    client.request('PUT', BASE + f"/acceptance-criteria/{ac['id']}", {'text': text})
    heading = '\n\n## Конкурентне повернення — 2026-12-17\n'
    run_ids = (702, 703) if label == 'production' else (374, 375)
    summary = (
        '\n\n### Фактичний ретест dev, 2026-12-17\n\n'
        'ERP: https://dev.cukerochka.sbs/server. API: **5 PASS / 0 FAIL / 0 SKIP**, configuration failures: 0. '
        'Framework: 193 PASS, включно з RegressionSuiteCompletenessTest. Нового запуску під час синхронізації не виконувалось.\n\n'
        '- TC-EQ-AH-API-001: PASS — звичайне закріплення/повернення, обидві історії та ізоляція.\n'
        '- TC-EQ-AH-API-002: PASS — три нові ASSIGNED одиниці 4074, 4076, 4078; HTTP A/B=400/200 у кожному раунді; '
        'клієнтське перекриття 249.084/239.6711/226.5872 ms. В обох історіях рівно один RETURNED з B, '
        'ADDED/ASSIGNED збережено, всього 3 події; AVAILABLE, currentAssignee=null, returnedAt задано. Дефект не відтворено.\n'
        '- TC-EQ-AH-API-004: PASS — різні одиниці 4080/4081, HTTP 200/200, перекриття 245.4012 ms, '
        'власні примітки A/B, історія локації +2, контрольні дані незмінні.\n'
        '- TC-EQ-AH-API-005: PASS — повтор повернення не змінює detail, примітку й обидві історії.\n'
        '- TC-EQ-AH-API-003 / REQ-OPER-HIST AC-21: PASS — scoped reader, заборона writes та anonymous reads, ізоляція.\n\n'
        'Cleanup: шість fixture manifests errors=0; 14 власних одиниць видалено з GET 404, '
        '24 власні локації archived з GET active=false; моделі archived, співробітники й категорії видалені, reader disabled.\n\n'
        f'[Прогін REQ-EQU-004]({client.base_url}/test-runs/{run_ids[0]}), '
        f'[Прогін доступу REQ-OPER-HIST]({client.base_url}/test-runs/{run_ids[1]}). '
        'Історичні FAIL від 2026-12-16 збережено окремо.\n\n'
        'Докази у erp-auto-test: `docs/audits/2026-12-17/equipment-return-race-r1/report.md`, '
        '`evidence.md`, `race-and-cleanup-summary.md`, `api-testng-results.md` у тій самій директорії.\n\n'
        'Межі: перевірено API scope AC-06; UI, міграції AC-07/08 та production rollout не запускались. '
        'Клієнтське перекриття не доводить перекриття транзакцій БД. Forgejo fetch відхилено через авторизацію; '
        'свіжість коду й SHA dev deployment не підтверджені. PASS цього ретесту не доводить повну готовність фічі.\n'
    )
    requirement = (ROOT / 'docs/REQ-EQU-004-equipment-history.md').read_text(encoding='utf-8')
    documentation = (old.get('documentation') or '').split(heading)[0] + heading + requirement + summary
    client.request('PUT', path, {'documentation': documentation})
    bodies = {
        'TC-EQ-AH-API-002': dict(
            description=SOURCE + 'concurrentReturnCreatesOneHistoryEvent. До трьох свіжих snapshot; зупинка на першому порушенні. Клієнтське перекриття не доводить перекриття транзакцій БД.',
            steps=[dict(stepOrder=1, actionText='ADMIN створює власні локації, співробітника, обладнання і контрольну одиницю. Закріпити ціль; зберегти ASSIGNED detail та обидві історії; прогріти авторизацію.', expectedText='Ціль має ADDED/ASSIGNED, активне закріплення; контрольні snapshot збережені.'),
                   dict(stepOrder=2, actionText='Через barrier одночасно PUT return з {note:A} і {note:B}. Зберегти HTTP відповіді та UTC/monotonic інтервали.', expectedText='Клієнтські інтервали перекриваються. Щонайменше один HTTP 200, інший 200 або контрольована 400/409.'),
                   dict(stepOrder=3, actionText='Повторно GET detail, історії одиниці й локації та контрольних даних. За успіху повторити до трьох разів на нових одиницях.', expectedText='Рівно один новий RETURNED в обох історіях; попередні події незмінні, примітка успішного запиту, AVAILABLE, currentAssignee=null, returnedAt задано; контрольні дані незмінні.')]),
        'TC-EQ-AH-API-004': dict(
            title='Одночасні повернення різних одиниць ізольовані',
            description=SOURCE + 'concurrentReturnsOfDifferentUnitsRemainIsolated',
            expectedResult='Обидва HTTP 200 з клієнтським перекриттям. Кожна одиниця отримує один RETURNED зі своєю приміткою A/B, історія локації +2, попередні події незмінні. Обидва закріплення закриті, AVAILABLE; контрольна одиниця й інша локація незмінні.',
            steps=[dict(stepOrder=1, actionText='Створити власні локації та три одиниці; дві закріпити за співробітником, зберегти snapshot.', expectedText='Дві ASSIGNED, третя контрольна.'),
                   dict(stepOrder=2, actionText='Через barrier повернути різні одиниці з A/B; записати інтервали; повторно прочитати detail і всі історії.', expectedText='Рівно одна подія кожній одиниці без змішування приміток; контрольні дані незмінні.')]),
        'TC-EQ-AH-API-005': dict(
            title='Повтор повернення не змінює збережений аудит',
            description=SOURCE + 'repeatedReturnDoesNotChangeSavedHistory',
            expectedResult='Перше повернення додає один RETURNED з A, закриває закріплення і встановлює AVAILABLE. Повтор B повертає 200 або контрольовану 400/409 та не змінює повний detail, історію одиниці, історію локації й іншу локацію.',
            steps=[dict(stepOrder=1, actionText='Створити і закріпити власну одиницю, повернути її з {note:A}; зберегти detail і обидві історії.', expectedText='Одна подія RETURNED, AVAILABLE, currentAssignee=null, returnedAt задано.'),
                   dict(stepOrder=2, actionText='Повторити PUT return зі старого стану з {note:B}; повторно прочитати detail та історії.', expectedText='Точна незмінність snapshot; A не перезаписано, дубля немає.')]),
    }
    saved_cases = []
    for test_id, body in bodies.items():
        case_path = BASE + '/test-cases/' + test_id
        existing = client.get_optional(case_path)
        evidence(label + '-' + test_id + '-before', existing)
        if existing is not None:
            body.setdefault('title', existing['title'])
        if existing is None:
            body.update(testId=test_id, featureId=FEATURE, acKey='AC-06', acceptanceCriterionId=ac['id'],
                        priority='HIGH', severity='MAJOR', status='ACTIVE', testType='FUNCTIONAL',
                        preconditions='ERP dev. ADMIN; fixture створює всі локації/співробітника/обладнання. Cleanup завжди: власні receipts/одиниці видалено, моделі archived, співробітник і категорія видалені, локації inactive з GET перевіркою.',
                        tags='equipment,history,assignment,concurrency,automated', apiAutomationIds=[test_id], uiAutomationIds=[])
        client.request('PUT' if existing else 'POST', case_path if existing else BASE + '/test-cases', body)
        saved = client.request('GET', case_path)
        for key in ['description', 'expectedResult', 'title']:
            if key in body:
                assert saved[key] == body[key], key
        assert saved['steps'] == body['steps']
        assert saved['automation'] and saved['featureId'] == FEATURE and saved['acId'] == 'AC-06'
        if existing:
            assert saved['expectedResult'] == existing['expectedResult']
        saved_cases.append(saved)
    feature = client.request('GET', path)
    assert feature['documentation'] == documentation
    assert next(a['text'] for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-06') == text
    evidence(label + '-definitions-verified', dict(endpoint=client.base_url, feature=feature, cases=saved_cases))
    operations_path = BASE + '/features/REQ-OPER-HIST'
    operations = client.request('GET', operations_path)
    evidence(label + '-operations-before', operations)
    operations_heading = '\n\n## API ретест доступу до історії обладнання — 2026-12-17\n'
    operations_doc = (operations.get('documentation') or '').split(operations_heading)[0] + operations_heading + (
        'TC-EQ-AH-API-003 / AC-21: PASS на ERP dev. Scoped reader бачить тільки історію доступної '
        'динамічно створеної локації; assignment writes заборонені (403), anonymous reads відхилені (401/403); '
        'стан та історії обох локацій незмінні. Reader деактивовано, локації archived з GET перевіркою. '
        f'[Фактичний прогін]({client.base_url}/test-runs/{run_ids[1]}). '
        'Докази: `docs/audits/2026-12-17/equipment-return-race-r1/`. UI AC-21 цим API прогоном не перевірявся.\n')
    client.request('PUT', operations_path, {'documentation': operations_doc})
    saved_operations = client.request('GET', operations_path)
    assert saved_operations['documentation'] == operations_doc
    assert saved_operations['acceptanceCriteria'] == operations['acceptanceCriteria']
    evidence(label + '-operations-documentation-verified', saved_operations)
    print(label, 'definitions verified', flush=True)


def results(client, label):
    xml = ET.fromstring((AUDIT / 'api-testng-results.md').read_text(encoding='utf-8').split('```xml\n')[1].split('\n```')[0])
    items = {}
    for node in xml.findall('.//test-method'):
        if node.get('is-config') == 'true' or node.get('name') not in METHODS:
            continue
        test_id = METHODS[node.get('name')]
        items[test_id] = dict(testCaseId=test_id, status=node.get('status'),
            durationMs=int(node.get('duration-ms')), executedAt=node.get('started-at')[:19],
            errorMessage=node.findtext('exception/full-stacktrace'))
    assert len(items) == 5, items
    actuals = {
        'TC-EQ-AH-API-001': 'Закріплення й повернення додають по одній події в обох історіях; примітки, співробітник і локація коректні; попередні події та контрольні дані збережено.',
        'TC-EQ-AH-API-002': 'Три раунди, equipment 4074/4076/4078: A=HTTP 400 (Майно не закріплене), B=HTTP 200; перекриття 249.084/239.6711/226.5872 ms. Кожна одиниця: рівно один RETURNED із B в обох історіях, 3 події замість дефектних 4; AVAILABLE, currentAssignee=null, returnedAt задано. Попередні події й контрольні дані незмінні. Дефект не відтворено. Перекриття транзакцій БД не вимірювалось.',
        'TC-EQ-AH-API-003': 'Scoped reader бачить тільки доступну локацію; writes 403, anonymous reads 401/403; стан та обидві історії незмінні. Reader disabled з GET підтвердженням.',
        'TC-EQ-AH-API-004': 'Різні одиниці 4080/4081 повернено одночасно: HTTP 200/200, перекриття 245.4012 ms; кожна отримала один RETURNED зі своєю A/B; локація +2, закріплення закриті; контрольна одиниця й інша локація незмінні.',
        'TC-EQ-AH-API-005': 'Перше повернення A створило один RETURNED і закрило закріплення. Повтор B не змінив повний detail, примітку A, історію одиниці, історію локації й іншу локацію.',
    }
    # TCM aggregates errorMessage only for FAIL/BLOCKED; PASS details live in feature documentation.
    evidence(label + '-actual-result-notes', actuals)
    payloads = []
    for feature_id in [FEATURE, 'REQ-OPER-HIST']:
        subset = [row for key, row in items.items() if (key == 'TC-EQ-AH-API-003') == (feature_id == 'REQ-OPER-HIST')]
        feature = client.request('GET', BASE + '/features/' + feature_id)
        body = dict(remoteRunId='equipment-return-race-dev-20261217-r1-' + feature_id.lower(),
                    runName='equipment-return-race-dev-20261217-r1 / ' + feature_id,
                    environment='dev', suite='equipment-history / equipment-assignment-api',
                    buildName='dev-deployment-sha-unverified; evidence: docs/audits/2026-12-17/equipment-return-race-r1/',
                    featureId=feature['id'], results=subset)
        payloads.append(body)
        receipt = json.loads((AUDIT / (label + '-' + feature_id + '-run-verified.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
        existing_run = client.request('GET', BASE + '/test-runs/' + str(receipt['run']['id']))
        evidence(label + '-' + feature_id + '-resync-before', existing_run)
        assert {r['testId']: (r['status'], r['executedAt']) for r in existing_run['items']} == {
            r['testCaseId']: (r['status'], r['executedAt']) for r in subset}
        imported = client.request('POST', BASE + '/test-runs/import', body)
        assert imported['runId'] == existing_run['id'], 'Resync must not create a duplicate run'
        assert imported['matched'] == len(subset) and not imported.get('unmatched') and not imported.get('outOfScope')
        saved = client.request('GET', BASE + '/test-runs/' + str(imported['runId']))
        assert saved['environment'] == 'dev'
        assert {r['testId']: r['status'] for r in saved['items']} == {r['testCaseId']: r['status'] for r in subset}
        assert {r['testId']: (r['status'], r['executedAt']) for r in saved['items']} == {
            r['testCaseId']: (r['status'], r['executedAt']) for r in subset}
        for row in subset:
            if row['status'] in ('FAIL', 'BLOCKED'):
                assert next(r['actualResult'] for r in saved['items'] if r['testId'] == row['testCaseId']) == row['errorMessage']
        cases = [client.request('GET', BASE + '/test-cases/' + r['testCaseId']) for r in subset]
        assert all(c['executionStatus'] == r['status'] for c, r in zip(cases, subset))
        evidence(label + '-' + feature_id + '-run-verified', dict(endpoint=client.base_url, imported=imported, run=saved, cases=cases))
        print(label, feature_id, 'run verified', imported['runId'], flush=True)
    evidence(label + '-run-payloads', payloads)


if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    parser = argparse.ArgumentParser()
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    parser.add_argument('--results', action='store_true')
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    server, endpoint = ('tcm-ai-prod', 'http://tcm.local') if args.environment == 'production' else ('tcm-ai', 'http://localhost:18100')
    client = TcmClient(endpoint, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
    (results if args.results else definitions)(client, args.environment)
