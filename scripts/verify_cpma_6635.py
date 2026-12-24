"""Read/merge/read back CPMA-6635 audit metadata and publish actual execution results.

Business expectations follow the confirmed clarifications. Existing business
IDs/history are preserved. Tokens are loaded from the local configuration and
never printed.
"""
import argparse
import json
import re
import socket
import sys
import tomllib
from functools import lru_cache
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient
import collect_equipment_service_request_results as collector

socket.getaddrinfo = lru_cache(maxsize=64)(socket.getaddrinfo)

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/cpma-6635-r1'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-EQU-SREQ'
MARKER = '\n\n## CPMA-6635 — перевірка 18.12.2026\n'


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text(
        '# CPMA-6635 evidence\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def load(name):
    return json.loads((AUDIT / (name + '.md')).read_text(encoding='utf-8')
                      .split('```json\n', 1)[1].split('\n```', 1)[0])


def methods():
    found = {}
    for folder, cls in [('functional/equipment', 'EquipmentServiceRequestApiTest'),
                        ('ui', 'EquipmentServiceRequestUiTest')]:
        path = Path('src/test/java/com/erp/tests') / folder / (cls + '.java')
        source = (ROOT / path).read_text(encoding='utf-8')
        for tid, method in re.findall(r'@TestCaseId\("([^"]+)"\)[\s\S]*?public void (\w+)\(', source):
            found[tid] = dict(path=path.as_posix(), method=method, className=cls)
    return found


def client(environment):
    cfg = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    key, url = (('tcm-ai-prod', 'http://tcm.local') if environment == 'production'
                else ('tcm-ai', 'http://localhost:18100'))
    return TcmClient(url, cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])


def read(c, label, suffix):
    feature = c.request('GET', BASE + '/features/' + FEATURE)
    cases = c.request('GET', BASE + '/test-cases?featureId=' + FEATURE + '&limit=1000')
    save(label + '-' + suffix, dict(endpoint=c.base_url, feature=feature, cases=cases))
    print(label, suffix, 'feature', feature['id'], 'cases', len(cases), flush=True)
    return feature, cases


def definitions(c, label):
    old, cases = read(c, label, 'metadata-before')
    note = (
        'ERP dev; повторна перевірка CPMA-6635. Користувач 18.12.2026 підтвердив '
        'чинність уточнень 16–17.12: окремі запити та SUPERSEDED із причиною '
        '«Прийнято службою <назва>». Застосовуються чинні REQ-EQU-SREQ/AC. '
        'Звіт: docs/audits/2026-12-18/cpma-6635-r1/report.md. '
        'План: docs/audits/2026-12-18/cpma-6635-r1/plan.md. '
        'Код Forgejo: fetch завершився Authentication failed; свіжість не підтверджена.'
    )
    # Append verification context without copying stale docs over newer TCM content.
    documentation = (old.get('documentation') or '').split(MARKER, 1)[0] + MARKER + note + '\n'
    c.request('PUT', BASE + '/features/' + FEATURE, dict(documentation=documentation))
    sources = methods()
    verified = []
    for case in cases:
        tid = case['testId']
        if tid not in sources or case['status'] != 'ACTIVE':
            continue
        previous = c.request('GET', BASE + '/test-cases/' + tid)
        save(label + '-before-' + tid, previous)
        source = sources[tid]
        description = (previous.get('description') or '').split(MARKER, 1)[0] + MARKER + (
            f"Виконуваний тест: {source['path']}#{source['method']}. "
            'Тест уже включений до equipment-service-requests і regression. '
            'Стан поточного виконання та докази публікуються окремим прогоном; '
            'історичний PASS не доводить виконання 18.12.2026.'
        )
        # This AI API requires the complete writable definition, including title.
        body = {key: previous.get(key) for key in [
            'title', 'expectedResult', 'preconditions', 'testType', 'status',
            'priority', 'severity', 'tags', 'apiAutomationIds', 'uiAutomationIds']}
        body.update(description=description, featureId=FEATURE, acKey=previous['acId'],
                    acceptanceCriterionId=next(a['id'] for a in old['acceptanceCriteria']
                                               if a['acId'] == previous['acId']),
                    steps=[{k: step.get(k) for k in ['stepOrder', 'actionText', 'expectedText']}
                           for step in previous.get('steps', [])])
        if tid == 'TC-EQU-SREQ-API-010':
            body.update(
                title='Локаційний редактор та інша служба не списують вільне або позначене майно',
                preconditions='ERP dev; ADMIN створює власні target/control, служби A/B та майно. '
                              'Керівник локації (чинна бізнес-роль) і служба B мають equipment.update/read на target. '
                              'B має equipment.service.write-off лише на B; обидва не мають decide A та service.manage target. '
                              'B не має equipment.write-off на target. Effective права перевірені GET.',
                expectedResult='Усі чотири PUT RETIRED (editor/B × free/marked A) повертають контрольовану '
                               'відмову 400/403. Повторні GET майна і контролю не змінюються. '
                               'Cleanup власних даних підтверджено GET.',
                steps=[dict(stepOrder=1, actionText='Перевірити effective права обох акторів. Кожним виконати '
                                                   'PUT /status {status:RETIRED,comment} для власних free та marked A одиниць.',
                            expectedText='Усі чотири запити відхилено; однаковий payload для обох ролей.'),
                       dict(stepOrder=2, actionText='Повторити GET кожної одиниці й контрольного майна. '
                                                   'При неочікуваному RETIRED відновити ADMIN перед tracked cleanup.',
                            expectedText='Відмови зберігають бізнес-дані; контроль незмінний; cleanup підтверджений.')])
        if tid == 'TC-EQU-SREQ-API-020':
            body['preconditions'] = (
                'ERP dev; ADMIN готує власні parent/target/control, службу A, free та marked A майно. '
                'Scoped A має equipment.service.write-off на A (повторний GET effective=true), '
                'equipment.update/read на target, але не equipment.write-off на target. '
                'Окреме право списання не замінюється decide/update. Cleanup власних одиниць із GET.'
            )
        if tid == 'TC-EQU-SREQ-UI-016':
            body['preconditions'] = (
                'ERP dev; ADMIN готує власні target/control і службу A, marked remote та own майно. '
                'Scoped A має equipment.update/read та окреме equipment.service.update на A '
                '(effective=true), лише read/location.read на target і явно не equipment.update '
                'на target/control. UI bulk призначає власну категорію без API assign.'
            )
        if tid in {'TC-EQU-SREQ-API-015', 'TC-EQU-SREQ-API-016', 'TC-EQU-SREQ-API-017', 'TC-EQU-SREQ-API-018'}:
            body['preconditions'] = (
                'ERP dev; власні динамічні target/control та A/B. Адресат локації має чинну '
                'бізнес-роль Керівник локації (location-head), один LOCATION grant на target. '
                'Scoped користувачі служб мають decide/read на своїх службах. Сесії прогріті. '
                'Destructive browser pulls накопичуються; assert доставки за request_id відокремлений '
                'від перевірки погодженого тексту. Cleanup лише власних даних із GET.'
            )
        changed = any(previous.get(key) != value for key, value in body.items()
                      if key not in {'acKey', 'acceptanceCriterionId', 'steps'})
        changed = changed or [{k: s.get(k) for k in ['stepOrder', 'actionText', 'expectedText']}
                              for s in previous.get('steps', [])] != body['steps']
        if changed:
            c.request('PUT', BASE + '/test-cases/' + tid, body)
            saved = c.request('GET', BASE + '/test-cases/' + tid)
        else:
            saved = previous
        assert saved['description'] == description
        for key in ['id', 'featureId', 'acId', 'acceptanceCriterionId',
                    'status', 'automation', 'apiAutomationIds', 'uiAutomationIds']:
            assert saved.get(key) == previous.get(key), (tid, key)
        for key in ['title', 'expectedResult', 'preconditions']:
            assert saved.get(key) == body.get(key), (tid, key)
        assert [{k: s.get(k) for k in ['stepOrder', 'actionText', 'expectedText']}
                for s in saved['steps']] == body['steps'], tid
        verified.append(saved)
        print(label, 'case verified', tid, flush=True)
    current = c.request('GET', BASE + '/features/' + FEATURE)
    assert current['documentation'] == documentation
    assert current['acceptanceCriteria'] == old['acceptanceCriteria']
    save(label + '-definitions-verified', dict(endpoint=c.base_url, feature=current,
                                               cases=verified, expectationsPreserved=True))
    print(label, 'metadata verified', len(verified), flush=True)


def collect(labels):
    collector.AUDIT = AUDIT
    collector.RUN_DATE = '20261218'
    collector.SOURCE_PREFIX = 'cpma-6635-dev-20261218-'
    collector.REMOTE_PREFIX = 'cpma-6635-dev-'
    collector.RUNS = [(label, 'REQ-EQU-BULK-EDIT' if label.startswith('adjacent') else FEATURE)
                      for label in labels]
    collector.RESULT_NOTES = {
        ('independent-r1', '*'): 'ІНФРАСТРУКТУРНЕ БЛОКУВАННЯ: DNS sandbox ERR_NAME_NOT_RESOLVED '
                                'до створення локацій та виконання тестів. 24 SKIP, 48 configuration failures '
                                '(arrange/cleanup). Повтор із мережевим доступом — independent-r2. Це не дефект ERP.',
        ('independent-r2', 'TC-EQU-SREQ-API-020'): 'ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: не надано нове окреме '
                                'equipment.service.write-off на A. Decide/update не дають цього права. '
                                '403 не доводить дефект; надано потрібне право, effective GET, повтор rbac-ui-r1.',
        ('independent-r2', 'TC-EQU-SREQ-API-016'): 'ПОМИЛКА ПЕРЕДУМОВИ: адресат мав лише пряме право '
                                'create, а контракт адресує рішення бізнес-ролі Керівник локації. '
                                'Виправлено actual location-head і розділено assert доставки/тексту; повтор notification-r1.',
        ('independent-r2', 'TC-EQU-SREQ-API-018'): 'ПОМИЛКА ПЕРЕДУМОВИ: адресат мав лише пряме право '
                                'create замість бізнес-ролі Керівник локації. Виправлено actual location-head; '
                                'повтор notification-r1. Початковий FAIL не доводить відсутності події для належного адресата.',
        ('independent-r2', 'TC-EQU-SREQ-UI-014'): 'ПОЧАТКОВЕ UI-СПОСТЕРЕЖЕННЯ: порожній дзвіночок за 20 с. '
                                'Для висновку вікно уточнено до 45 с (два UI poll по 15 с плюс асинхронна доставка), '
                                'додано фактичний subscribedToNotifications, відповіді polling і діагностичний pull '
                                'лише після невдалої UI-перевірки. Остаточний висновок — bell-r1.',
        ('adjacent-r1', 'TC-EQU-BULK-UI-002'): 'ЗАСТАРІЛИЙ ТЕСТОВИЙ ДОВІДНИК: очікував 5 radio, '
                                'але погоджена 16.12 REQ-EQU-PERSONAL додала шосте Особисте. '
                                'Це не дефект CPMA-6635. Assert оновлено до всіх 6 опцій із перевіркою '
                                'одноосібного вибору кожної; повтор adjacent-r2.',
    }
    collector.collect()
    payloads = load('run-payloads')
    for payload in payloads:
        if payload['remoteRunId'].endswith('-independent-r1'):
            payload['runName'] += ' / DNS setup blocked: 24 SKIP, 48 configuration failures'
        if payload['featureBusinessId'] == FEATURE:
            payload['suite'] = 'equipment-service-requests-selected-methods'
        elif payload['remoteRunId'].endswith('-adjacent-r2'):
            payload['suite'] = 'equipment-bulk-edit-selected-method'
        else:
            payload['suite'] = 'equipment-bulk-edit'
    save('run-payloads', payloads)


def adjacent_definitions(c, label):
    import sync_tcm_equipment_bulk_edit as bulk
    tid = 'TC-EQU-BULK-UI-002'
    old = c.request('GET', BASE + '/test-cases/' + tid)
    feature = c.request('GET', BASE + '/features/REQ-EQU-BULK-EDIT')
    save(label + '-adjacent-before-' + tid, old)
    scenario = next(s for s in bulk.SCENARIOS if s[0] == 'UI-002')
    body = {key: old.get(key) for key in ['title', 'preconditions', 'testType', 'status',
                                           'priority', 'severity', 'tags', 'apiAutomationIds', 'uiAutomationIds']}
    body.update(featureId='REQ-EQU-BULK-EDIT', acKey=old['acId'],
                acceptanceCriterionId=next(a['id'] for a in feature['acceptanceCriteria'] if a['acId'] == old['acId']),
                description=(old.get('description') or '').split(MARKER, 1)[0] + MARKER +
                            'Суміжна регресія CPMA-6635. Погоджена REQ-EQU-PERSONAL додала шосте джерело Особисте. '
                            'EquipmentBulkEditUiTest#commonProviderPrefillAndDirtyState перевіряє всі 6 опцій; '
                            'один вибір, dirty state, cancel та GET незмінності збережені.',
                expectedResult=scenario[5], steps=[dict(stepOrder=1, actionText=scenario[4], expectedText=scenario[5])])
    c.request('PUT', BASE + '/test-cases/' + tid, body)
    saved = c.request('GET', BASE + '/test-cases/' + tid)
    for key in ['title', 'preconditions', 'status', 'apiAutomationIds', 'uiAutomationIds']:
        assert saved.get(key) == old.get(key), key
    assert saved['id'] == old['id'] and saved['expectedResult'] == scenario[5] and saved['automation']
    assert saved['steps'][0]['actionText'] == scenario[4]
    assert c.request('GET', BASE + '/features/REQ-EQU-BULK-EDIT')['acceptanceCriteria'] == feature['acceptanceCriteria']
    save(label + '-adjacent-definition-verified', dict(endpoint=c.base_url, case=saved,
                                                      sourceRequirement='REQ-EQU-PERSONAL', readbackVerified=True))
    print(label, 'adjacent definition verified', saved['id'], flush=True)


def publish(c, label):
    payloads = load('run-payloads')
    latest = {}
    for payload in payloads:
        if not payload['results']:
            continue
        feature = c.request('GET', BASE + '/features/' + payload['featureBusinessId'])
        body = {k: v for k, v in payload.items() if k != 'featureBusinessId'}
        body['featureId'] = feature['id']
        # The server deduplicates retries using remoteRunId.
        result = c.request('POST', BASE + '/test-runs/import', body)
        assert result['matched'] == len(body['results']) and not result.get('unmatched') and not result.get('outOfScope'), result
        run = c.request('GET', BASE + '/test-runs/' + str(result['runId']))
        assert run['environment'] == 'dev'
        assert {i['testId']: i['status'] for i in run['items']} == {
            i['testCaseId']: i['status'] for i in body['results']}
        save(label + '-' + body['remoteRunId'], dict(endpoint=c.base_url, imported=result,
                                                   run=run, readbackVerified=True))
        for item in body['results']:
            tid = item['testCaseId']
            if tid not in latest or item['executedAt'] >= latest[tid]['executedAt']:
                latest[tid] = item
        print(label, body['remoteRunId'], 'verified run', result['runId'], flush=True)
    cases = [c.request('GET', BASE + '/test-cases/' + tid) for tid in latest]
    for case in cases:
        assert case['executionStatus'] == latest[case['testId']]['status'], case['testId']
    save(label + '-case-results-verified', dict(endpoint=c.base_url, cases=cases,
                                               latest=latest, readbackVerified=True))
    read(c, label, 'final-readback')


def progress(labels):
    for label in labels:
        folder = ROOT / 'target' / ('cpma-6635-dev-20261218-' + label)
        results = []
        for path in (folder / 'allure-results').glob('*-result.json'):
            result = json.loads(path.read_text(encoding='utf-8'))
            if re.match(r'\[TC-', result.get('name', '')):
                results.append(result)
        print(label, {status: sum(r['status'] == status for r in results)
                      for status in ['passed', 'failed', 'skipped']}, flush=True)
        for result in results:
            if result['status'] not in ['passed', 'skipped']:
                print(result['name'], result.get('statusDetails', {}).get('message', '')[:220], flush=True)


def finalize(c, label):
    state = load('execution-summary')
    latest = {tid: result for tid, result in state['latest'].items() if tid.startswith('TC-EQU-SREQ-')}
    counts = {status: sum(result['status'] == status for result in latest.values())
              for status in ['PASS', 'FAIL', 'SKIPPED']}
    assert len(latest) == 36
    runs = []
    for payload in load('run-payloads'):
        record = load(label + '-' + payload['remoteRunId'])
        assert record['readbackVerified']
        runs.append((payload['remoteRunId'], record['imported']['runId']))
    old = c.request('GET', BASE + '/features/' + FEATURE)
    heading = '# CPMA-6635 — результати 18.12.2026\n'
    base = old.get('documentation') or ''
    if base.startswith(heading):
        base = base.split('\n\n---\n\n', 1)[1]
    base = base.split(MARKER, 1)[0]
    note = (
        f"ERP **dev**: **{counts['PASS']} PASS / {counts['FAIL']} FAIL / {counts['SKIPPED']} SKIP** "
        'за останнім фактичним виконанням кожного з 36 активних кейсів; це зведення окремих прогонів. '
        'Історичні підсумки нижче не є поточним результатом. Суміжна регресія — 9 PASS, '
        'framework — 193 PASS, RegressionSuiteCompletenessTest PASS.\n\n'
        'Користувач підтвердив чинні уточнення 16–17.12: окремий запит на одиницю та SUPERSEDED '
        'із причиною. SUPERSEDED/reason і авторизоване списання пройшли; заборони керівнику '
        'локації й чужій службі перевірені реальними PUT та GET.\n\n'
        'Чотири поточні FAIL у трьох групах: тексти нових/вирішених запитів відрізняються від '
        'AC-12 (API-доставка працює); UI нового користувача з subscribedToNotifications=false '
        'не poll-ить готові повідомлення навіть за 45 с (залежні navigation/read/invalidation '
        'недосяжні); маршрут без категорії додає storageIds служби та приховує віддалене майно '
        'навіть з equipment.service.update. AC-10 і AC-12 мають невідповідності; '
        '12 інших AC пройшли перевірені сценарії.\n\n'
        'Cleanup усіх восьми прогонів з доступною мережею підтверджений хуками та GET, errors=0. '
        'Власна незворотна transfer history лишилася з RETIRED одиницею 4519 та archived моделлю/локаціями. '
        'Початковий DNS запуск: 24 SKIP і 48 configuration failures до створення даних; '
        'помилки передумов ретестовані, історія збережена. Forgejo fetch Authentication failed, '
        'свіжість cached source не підтверджена; версію dev deployment не встановлено.\n\n'
        'Звіт: docs/audits/2026-12-18/cpma-6635-r1/report.md; '
        'деталі й межі: final-verification.md; усі AC → TC → метод → результат і докази збережені.\n\n'
        'Прогони цього TCM:\n\n' + '\n'.join(
            f'- [{name}]({c.base_url}/test-runs/{run_id})' for name, run_id in runs)
    )
    documentation = heading + '\n' + note + '\n\n---\n\n' + base
    c.request('PUT', BASE + '/features/' + FEATURE, dict(documentation=documentation))
    saved = c.request('GET', BASE + '/features/' + FEATURE)
    assert saved['documentation'] == documentation and saved['acceptanceCriteria'] == old['acceptanceCriteria']
    save(label + '-final-feature-verified', dict(endpoint=c.base_url, feature=saved,
                                               counts=counts, runs=runs, readbackVerified=True))
    print(label, 'final feature verified', saved['id'], counts, flush=True)


def report():
    state = load('execution-summary')
    latest = state['latest']
    baseline = load('production-before')
    active = {c['testId'] for c in baseline['cases'] if c['status'] == 'ACTIVE'}
    feature = {tid: result for tid, result in latest.items() if tid.startswith('TC-EQU-SREQ-')}
    assert active == set(feature), ('Missing/unexpected coverage', active - set(feature), set(feature) - active)
    sources = methods()
    counts = {s: sum(t['status'] == s for t in feature.values()) for s in ['PASS', 'FAIL', 'SKIPPED']}
    ac_cases = {
        '01': ['API-001', 'UI-001'], '02': ['UI-002', 'API-005'],
        '03': ['UI-004', 'UI-015'], '04': ['API-007', 'API-013', 'API-021'],
        '05': ['API-003', 'UI-005'], '06': ['API-003', 'UI-006', 'UI-011'],
        '07': ['API-008', 'API-014', 'UI-010'],
        '08': ['API-004', 'UI-003', 'UI-008', 'UI-009', 'UI-011'],
        '09': ['API-004', 'API-017', 'UI-003', 'UI-009'],
        '10': ['API-011', 'API-012', 'UI-007', 'UI-012', 'UI-015', 'UI-016'],
        '11': ['API-010', 'API-019', 'API-020'],
        '12': ['API-009', 'API-015', 'API-016', 'API-017', 'API-018', 'UI-013', 'UI-014'],
        '13': ['API-006', 'API-010', 'API-011'],
        '14': ['API-005', 'API-007', 'API-013', 'API-014', 'API-021'],
    }
    rows = ['# CPMA-6635 — результати 18.12.2026', '',
            f"ERP **dev**: **{counts['PASS']} PASS / {counts['FAIL']} FAIL / {counts['SKIPPED']} SKIP** за останнім фактичним виконанням кожного з 36 активних кейсів. Це зведення кількох прогонів, а не результат одного suite.", '',
            'Користувач підтвердив уточнення 16–17.12: окремий запит на одиницю та SUPERSEDED із причиною. '
            'Production ERP не тестувалася. UI: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server.', '',
            '## Виконання та помилки передумов', '',
            '| Прогін | PASS / FAIL / SKIP | Configuration failures | Cleanup failures |',
            '|---|---|---|---|']
    for run in state['runs']:
        t = run['totals']
        cleanup_errors = sum(m['status'] != 'PASS' for m in run['cleanup'])
        rows.append(f"| [{run['label']}]({run['label']}-results.md) | {t['passed']} / {t['failed']} / {t['skipped']} | {len(run['configurationFailures'])} | {cleanup_errors} |")
    rows += ['', 'Початковий independent-r1 заблокований DNS sandbox до створення даних; його SKIP/configuration failures збережено. '
             '403 у першому API-020 — неповна передумова (не було equipment.service.write-off A). '
             'Перші API-016/018 використовували creator permission замість бізнес-ролі location-head. '
             'Ці помилки виправлені й перевірені окремими прогонами; історичні FAIL не приховано.', '',
             '## AC → TC → метод → результат і доказ', '',
             '| AC | TC та фактичний результат | Оцінка |', '|---|---|---|']
    for ac, suffixes in ac_cases.items():
        tests = [(suffix, feature['TC-EQU-SREQ-' + suffix]) for suffix in suffixes]
        status = 'FAIL / часткове виконання очікувань' if any(t['status'] == 'FAIL' for _, t in tests) else 'PASS перевірених сценаріїв'
        rows.append(f"| AC-{ac} | " + '; '.join(f"[{suffix}: {t['status']}]({t['label']}-results.md)" for suffix, t in tests) + f' | {status} |')
    rows += ['', 'Нижче кожен TC прив’язаний до конкретного Java-методу та фактичного прогону. Наявність TC не замінює виконання. '
             'AC-12 оцінюється окремо за доставкою, текстом, навігацією, read/invalidation та відсутністю зайвих подій; '
             'один PASS не є оцінкою всіх його підпунктів.', '',
             '| TC | Метод | Результат і доказ |', '|---|---|---|']
    screenshots = ['# CPMA-6635 — покажчик доказів', '']
    for tid, result in sorted(feature.items()):
        source = sources[tid]
        rows.append(f"| {tid} | [{source['className']}#{source['method']}](../../../../{source['path']}) | [{result['status']} / {result['label']}]({result['label']}-results.md) |")
        screenshots += [f'## {tid} — {result["status"]}', '', f"Метод: `{source['method']}`. [Результат, повідомлення й API-докази]({result['label']}-results.md).", '']
        for shot in result.get('screenshots', []):
            screenshots.append(f"- [{shot['name']}]({shot['path']})")
        screenshots.append('')
    rows += ['', '## Межі та джерела', '',
             'API-002 («не знаю яка служба» / надсилання всім) DEPRECATED за раніше погодженим відкладенням, не SKIP цього запуску. '
             'Спільні На розгляді/Частково, агрегатне збереження, порівняння категорій, обов’язкові окремі пояснення скасування/порожньої причини '
             'замінено уточненнями 16–17.12. Авторизована служба у позитивному списанні має нове окреме право equipment.service.write-off; '
             'UI-категоризація перевірена також з equipment.service.update лише на службі, без update фізичної локації.', '',
             'Конкурентні create/create, claim A/B і сумісні create перевіряють HTTP overlap, persisted GET, унікальність та контроль. '
             'HTTP overlap не доводить перекриття транзакцій БД. Повна ERP-регресія не запускалася; суміжна регресія — equipment-bulk-edit.', '',
             '[Forgejo URL/гілки/SHA/fetch](source-revisions.md): обидва fetch відхилені Authentication failed. '
             'Dirty SUT дерева не змінювалися; прочитано cached forgejo/develop, свіжість і SHA dev deployment не підтверджені. '
             'Прототип Claude недоступний через web і не використаний як доказ.', '',
             '[Покажчик скріншотів і доказів](evidence-index.md). [План](plan.md). '
             'Стан cleanup, точний перелік дефектів, framework та readback TCM наведено у final-verification.md.', '']
    (AUDIT / 'report.md').write_text('\n'.join(rows), encoding='utf-8')
    (AUDIT / 'evidence-index.md').write_text('\n'.join(screenshots), encoding='utf-8')
    print('Report written:', counts, flush=True)


if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    parser = argparse.ArgumentParser()
    parser.add_argument('mode', choices=['read', 'definitions', 'adjacent-definitions', 'collect', 'publish', 'progress', 'report', 'finalize'])
    parser.add_argument('--environment', choices=['production', 'stage'])
    parser.add_argument('--run', action='append', default=[])
    args = parser.parse_args()
    if args.mode in ['collect', 'progress']:
        assert args.run, '--run is required'
        {'collect': collect, 'progress': progress}[args.mode](args.run)
    elif args.mode == 'report':
        report()
    else:
        assert args.environment, '--environment is required'
        c = client(args.environment)
        if args.mode == 'read':
            read(c, args.environment, 'before')
        else:
            {'definitions': definitions, 'adjacent-definitions': adjacent_definitions,
             'publish': publish, 'finalize': finalize}[args.mode](c, args.environment)
