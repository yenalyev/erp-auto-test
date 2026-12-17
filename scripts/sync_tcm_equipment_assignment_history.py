"""Narrow, verified sync of the existing assignment-history contract and actual runs."""
import argparse
import json
import socket
import tomllib
from functools import lru_cache
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-16/equipment-assignment-history-r1'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-EQU-004'
# Cache DNS within this process; Windows mDNS lookup can take seconds per request.
socket.getaddrinfo = lru_cache(maxsize=64)(socket.getaddrinfo)


def evidence(name, value):
    (AUDIT / (name + '.md')).write_text(
        '# TCM evidence\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n',
        encoding='utf-8')


def definitions(client, label):
    doc = (ROOT / 'docs/REQ-EQU-004-equipment-history.md').read_text(encoding='utf-8')
    path = BASE + '/features/' + FEATURE
    old = client.request('GET', path)
    evidence(label + '-feature-before-sync', old)
    heading = '\n\n## CPMA-1235 — перевірка контракту 2026-12-16\n'
    documentation = (old.get('documentation') or '').split(heading)[0] + heading + doc
    client.request('PUT', path, dict(documentation=documentation))
    for line in doc.splitlines():
        if not line.startswith('- **AC-'):
            continue
        key, text = line[4:].split('.** ', 1)
        current = client.request('GET', path)
        ac = next((a for a in current['acceptanceCriteria'] if a['acId'] == key), None)
        body = dict(featureId=FEATURE, acKey=key, text=text)
        client.request('PUT' if ac else 'POST', BASE + '/acceptance-criteria' + (f"/{ac['id']}" if ac else ''), body)
        saved = client.request('GET', path)
        assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == key) == text
    feature = client.request('GET', path)
    assert feature['documentation'] == documentation
    verified = []
    sources = {
        'TC-EQ-AH-API-001': 'src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentAndReturnShareOneHistory',
        'TC-EQ-AH-API-002': 'src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#concurrentReturnCreatesOneHistoryEvent',
        'TC-EQ-AH-UI-001': 'src/test/java/com/erp/tests/ui/EquipmentAssignmentHistoryUiTest.java#unitDialogShowsOneHistoryTable',
        'TC-EQ-AH-UI-002': 'src/test/java/com/erp/tests/ui/EquipmentAssignmentHistoryUiTest.java#operationsEquipmentTabShowsAssignmentAndReturn',
        'TC-EQ-AH-MIG-001': 'src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#backfillPreservesEveryAssignmentExactlyOnce; scripts/test-equipment-assignment-backfill.ps1 -Revision <backend-SHA>',
    }
    for test_id, source in sources.items():
        case_path = BASE + '/test-cases/' + test_id
        old_case = client.request('GET', case_path)
        # Preserve the business expectations and scope of every existing case.
        description = (old_case.get('description') or '').split('\n\nAutomation source:')[0]
        body = dict(title=old_case['title'], description=description + '\n\nAutomation source: ' + source)
        client.request('PUT', case_path, body)
        saved = client.request('GET', case_path)
        assert saved['description'] == body['description'] and saved['automation'] is True
        assert saved['expectedResult'] == old_case['expectedResult']
        assert saved['acId'] == old_case['acId'] and saved['featureId'] == old_case['featureId']
        verified.append(saved)
    case_path = BASE + '/test-cases/TC-EQ-AH-MIG-002'
    old_case = client.get_optional(case_path)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-08')
    body = dict(testId='TC-EQ-AH-MIG-002', featureId=FEATURE, acKey='AC-08', acceptanceCriterionId=ac['id'],
                title='V249 видаляє legacy таблицю без зміни єдиної історії',
                description='src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#dropPreservesUnifiedHistoryAndSiblings; scripts/test-equipment-assignment-drop.ps1 -Revision <backend-SHA>. Перевіряє DROP окремо від повноти V228; production rollout не відтворюється.',
                expectedResult='Після V249 таблиця equipment_assignment відсутня; усі рядки єдиної історії, обладнання та співробітників точно дорівнюють snapshot перед DROP. Повтор V249 безпечний.',
                preconditions='Тимчасовий PostgreSQL 17.0, без мережі й volumes; синтетичний fixture; оригінальні V228 та V249 із явно вказаної ревізії. Контейнер --rm. Production prerequisite перевіряється окремо.',
                priority='HIGH', severity='MAJOR', status='ACTIVE', testType='REGRESSION',
                tags='equipment,assignment-history,migration,automated', apiAutomationIds=['TC-EQ-AH-MIG-002'], uiAutomationIds=[],
                steps=[dict(stepOrder=1, actionText='Створити синтетичну legacy БД, застосувати V228, зберегти фактичну історію та сусідні дані.', expectedText='Snapshot відображає фактичні дані; повноту backfill оцінює окремий TC-EQ-AH-MIG-001.'),
                       dict(stepOrder=2, actionText='Застосувати V249 двічі й після кожного запуску порівняти повні набори рядків.', expectedText='Старої таблиці немає, snapshot не змінено, обидва виклики успішні.')])
    client.request('PUT' if old_case else 'POST', case_path if old_case else BASE + '/test-cases', body)
    saved = client.request('GET', case_path)
    for key in ['title', 'description', 'expectedResult', 'status', 'apiAutomationIds', 'uiAutomationIds']:
        assert saved[key] == body[key], key
    assert saved['automation'] and saved['acId'] == 'AC-08' and saved['featureId'] == FEATURE
    assert [(s['actionText'], s['expectedText']) for s in saved['steps']] == [(s['actionText'], s['expectedText']) for s in body['steps']]
    verified.append(saved)
    case_path = BASE + '/test-cases/TC-EQ-AH-API-003'
    old_case = client.get_optional(case_path)
    operations = client.request('GET', BASE + '/features/REQ-OPER-HIST')
    ac = next(a for a in operations['acceptanceCriteria'] if a['acId'] == 'AC-21')
    body = dict(testId='TC-EQ-AH-API-003', featureId='REQ-OPER-HIST', acKey='AC-21', acceptanceCriterionId=ac['id'],
                title='Історія закріплень доступна лише в межах прав на локацію',
                description='src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentHistoryRespectsLocationAccess. Власний reader, дві незалежні fixture локації; прямі запити через ApiExecutor.',
                expectedResult='Reader з equipment.read тільки на source бачить її ADDED/ASSIGNED/RETURNED без подій ізольованої локації; прямі assignment writes повертають 403. Anonymous reads повертають 401/403. Стан та обидві історії незмінні.',
                preconditions='ERP dev; ADMIN створює дві незалежні fixture і reader з equipment.read/location.read тільки на source. Cleanup: actor disabled, усі власні локації archived з повторними GET.',
                priority='HIGH', severity='MAJOR', status='ACTIVE', testType='SECURITY',
                tags='equipment,assignment-history,access,automated', apiAutomationIds=['TC-EQ-AH-API-003'], uiAutomationIds=[],
                steps=[dict(stepOrder=1, actionText='Створити закріплення/повернення в доступній та ізольованій локаціях; надати reader read тільки на першу.', expectedText='Ефективні права підтверджені.'),
                       dict(stepOrder=2, actionText='Reader GET історії без parentStorageId та GET власної одиниці; спроби POST assignment і PUT return; anonymous GET обох endpoint.', expectedText='Тільки доступна історія; writes 403; anonymous 401/403.'),
                       dict(stepOrder=3, actionText='ADMIN повторно читає обидві одиниці й історії після відмов.', expectedText='Точна незмінність snapshot обох локацій.')])
    client.request('PUT' if old_case else 'POST', case_path if old_case else BASE + '/test-cases', body)
    saved = client.request('GET', case_path)
    for key in ['title', 'description', 'expectedResult', 'status', 'apiAutomationIds', 'uiAutomationIds']:
        assert saved[key] == body[key], key
    assert saved['automation'] and saved['acId'] == 'AC-21' and saved['featureId'] == 'REQ-OPER-HIST'
    verified.append(saved)
    evidence(label + '-definitions-verified', dict(endpoint=client.base_url, feature=client.request('GET', path), cases=verified))
    print(label, 'definitions verified', len(verified), flush=True)


def publish(client, label):
    payloads = json.loads((AUDIT / 'run-payloads.md').read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
    for body in payloads:
        feature = client.request('GET', BASE + '/features/' + body.pop('featureBusinessId'))
        body['featureId'] = feature['id']
        # Reusing the same remoteRunId is safe if publication needs a retry.
        result = client.request('POST', BASE + '/test-runs/import', body)
        assert result['matched'] == len(body['results']) and not result.get('unmatched') and not result.get('outOfScope'), result
        saved = client.request('GET', BASE + '/test-runs/' + str(result['runId']))
        assert saved['environment'] == body['environment']
        assert {r['testId']: r['status'] for r in saved['items']} == {r['testCaseId']: r['status'] for r in body['results']}
        cases = [client.request('GET', BASE + '/test-cases/' + r['testCaseId']) for r in body['results']]
        assert all(a['executionStatus'] == e['status'] for a, e in zip(cases, body['results']))
        evidence(label + '-' + body['remoteRunId'], dict(endpoint=client.base_url, imported=result, run=saved, cases=cases, readbackVerified=True))
        print(label, 'run verified', result['runId'], flush=True)


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--results', action='store_true')
    parser.add_argument('--environment', choices=['production', 'stage'], required=True)
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    label = args.environment
    server, endpoint = ('tcm-ai-prod', 'http://tcm.local') if label == 'production' else ('tcm-ai', 'http://localhost:18100')
    client = TcmClient(endpoint, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
    (publish if args.results else definitions)(client, label)
