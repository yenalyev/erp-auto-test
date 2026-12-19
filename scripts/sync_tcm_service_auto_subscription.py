"""Synchronize confirmed service-manager subscription coverage on explicit TCM endpoints."""
import argparse
import json
import sys
import xml.etree.ElementTree as ET
from concurrent.futures import ThreadPoolExecutor
from urllib.parse import quote
import sync_tcm_service_categories as core

ROOT = core.ROOT
AUDIT = ROOT / 'docs/audits/2026-12-19/service-auto-subscription-r1'
BASE = '/api/ai/projects/1'
sys.stdout.reconfigure(encoding='utf-8')
FEATURE = 'REQ-NOTIF'
SOURCE = 'src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java'
CASES = [
    ('001', 'serviceManagerIsSubscribedOnFirstLogin', 'Менеджер служби автоматично підписаний після першого входу',
     'Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → ADMIN snapshot persisted підписок ще до API binding/повторної авторизації → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.',
     'Шість подій Запити на службу мають рівно одну WEB_PUSH підписку тільки на A; для менеджера B тільки B. Немає ручного POST підписок, ролі Керівник локації чи permission grants. Контроль B незмінний.'),
    ('002', 'newUserWithoutServiceRoleIsNotSubscribed', 'Новий користувач без ролей не отримує підписку на запити служби',
     'Створити контрольного користувача, прочитати його підписки. Створити новий профіль без access grants, виконати перший browser login та повторні GET /notifications/my.',
     'WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; повторний GET дає той самий результат, підписки контрольного користувача незмінні.'),
    ('003', 'physicalLocationHeadIsNotSubscribedToServiceRequests', 'Керівник фізичної локації без доступу до служб не отримує підписку служби',
     'Створити власні parent, служби A/B та фізичну локацію без SERVICE. Створити профіль, призначити лише Керівник локації на фізичну локацію до першого входу. Увійти браузером та повторно прочитати персональні підписки.',
     'WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Доступ до служб A/B не надано.'),
    ('004', 'repeatedLoginKeepsTwoServiceSubscriptionsUnique', 'Дві служби та повторний вхід зберігають точні підписки без дублів',
     'Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → ADMIN snapshot ще до API binding → GET → evict session → новий browser login → GET та ADMIN readback.',
     'По одній WEB_PUSH підписці на кожну з шести подій, у кожній рівно A/B без повторів та зайвих локацій. Отримувач один; grants незмінні.'),
    ('005', 'concurrentServiceGrantsPreserveBothScopes', 'Конкурентні grants керівника на A/B зберігають обидві області підписок',
     'Новий користувач без ролей проходить перший login. Прогріти ADMIN auth; barrier → два одночасні POST grants штатного Менеджер служби на A/B. Зберегти HTTP timings/responses і перевірити overlap, grants, GET персональних та ADMIN підписок.',
     'Обидва POST 200, збережено два штатні grants без прямих permission keys. Шість підписок рівно з A/B та без дублів. Контрольний користувач без ролей незмінний. Клієнтське перекриття не доводить перекриття БД.'),
    ('006', 'newRequestReachesOnlyItsServiceHeadWithoutManualSubscription', 'Новий запит доставляється тільки своєму керівнику без ручної підписки',
     'Нові користувачі з двома штатними ролями Керівник локації + Менеджер служби на власній A/B проходять перший login. ADMIN створює реальний запит на A з власним майном фізичної локації. 15с зберігати всі відповіді destructive browser endpoint; повторний GET request/equipment/control.',
     'A отримав рівно одне повідомлення з request_id; B — нуль. Request NEW, майно й контроль незмінні. Ручних підписок немає. PASS доставки не замінює перевірку persisted підписки TC-001.'),
    ('007', 'serviceLocationHeadWithoutManagerDoesNotTriggerSubscription', 'Керівник локації на службі без Менеджер служби не запускає автопідписку',
     'Новий профіль → тільки Керівник локації на SERVICE A без Менеджер служби → перший browser login → персональні та ADMIN GET підписок і grants.',
     'WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Менеджер служби не призначений.')
]
AC15 = 'Новий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». «Керівник локації» на службі без «Менеджер служби» також не запускає цю автопідписку. Створення користувача не змінює підписки контрольного користувача.'
AC14 = 'Новий користувач зі штатною роллю «Менеджер служби» на службі автоматично отримує WEB_PUSH підписки підсистеми «Запити на службу» для своєї служби без ручного POST підписки; допустиме створення під час першого входу. Власна служба не включає сторонні служби, батьківську або фізичну локацію. Новий запит до A доставляється користувачу служби A з ролями Керівник локації + Менеджер служби, але не B.'
AC16 = 'Повторний вхід зберігає одного WEB_PUSH отримувача й одну підписку на кожну подію, з точним об’єднанням власних служб без дублів. Сумісне конкурентне призначення «Менеджер служби» на A/B вже створеному користувачу зберігає обидва grants та обидві служби в підписках; контрольний користувач незмінний.'
CRITERIA = {'AC-14': AC14, 'AC-15': AC15, 'AC-16': AC16}

def ac_for(suffix):
    return 'AC-15' if suffix in ['002', '003', '007'] else 'AC-16' if suffix in ['004', '005'] else 'AC-14'

def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def discover(label):
    c = core.client(label)
    results = {q: c.request('GET', BASE + '/test-cases?q=' + quote(q) + '&limit=200')
               for q in ['автоматична підписка', 'Запити на службу', 'REQ-EQU-SREQ']}
    features = {key: c.get_optional(BASE + '/features/' + key) for key in ['REQ-EQU-SREQ', 'REQ-NOTIF']}
    save(label + '-discovery', dict(endpoint=c.base_url, search=results, features=features))
    for q, rows in results.items():
        print(label, q, len(rows), 'cases; details saved', flush=True)
    print(label, 'feature and AC readback saved', flush=True)

def sync(label):
    c = core.client(label)
    feature = c.request('GET', BASE + '/features/' + FEATURE)
    before = {suffix: c.get_optional(BASE + '/test-cases/TC-NOTIF-SERVICE-AUTO-' + suffix) for suffix, *_ in CASES}
    save(label + '-before', dict(endpoint=c.base_url, feature=feature, cases=before))
    for key, text in CRITERIA.items():
        ac = next((a for a in feature['acceptanceCriteria'] if a['acId'] == key), None)
        if ac:
            if ac['text'] != text:
                c.request('PUT', BASE + '/acceptance-criteria/' + str(ac['id']), dict(text=text))
        else:
            c.request('POST', BASE + '/acceptance-criteria', dict(featureId=FEATURE, acKey=key, text=text))
    marker = '\n\n## Автопідписка служб: незалежні негативні перевірки — 19.12.2026'
    section = '\n\n## Автопідписка служб: погоджений контракт — 19.12.2026\n\nОстаннє явне уточнення користувача: прив’язка автопідписки до Менеджер служби є правильною поведінкою. Воно замінює попереднє очікування автопідписки від Керівник локації. Допустиме створення підписки під час першого входу. Основні тести: тільки Менеджер служби; доставка: обидві штатні ролі. Ручні permission grants не додаються. Прогін dev-r3 виконував попередній контракт і є лише історією; його FAIL не є дефектом нового контракту.\n\n'
    section += '\n\n'.join(key + ': ' + text for key, text in CRITERIA.items()) + '\n\nКоди подій: equipment_service_request_created/cancelled/accepted/rejected/comment/comment_location. Історичні прогони 820/821 (prod) та 492/493 (stage) перевіряли лише негативні сценарії й не доводять позитивний контракт.\n'
    doc = (feature.get('documentation') or '').split(marker)[0].split('\n\n## Автопідписка служб: погоджений контракт — 19.12.2026')[0] + section
    c.request('PUT', BASE + '/features/' + FEATURE, dict(documentation=doc))
    saved_cases = []
    for suffix, method, title, action, expected in CASES:
        tid = 'TC-NOTIF-SERVICE-AUTO-' + suffix
        source = (ROOT / SOURCE).read_text(encoding='utf-8')
        assert '@TestCaseId("' + tid + '")' in source and 'void ' + method + '(' in source
        body = dict(featureId=FEATURE, acKey=ac_for(suffix), testId=tid, title=title,
            description=action + '\nКод: ' + SOURCE + '#' + method,
            preconditions='ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.',
            testData='Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='FUNCTIONAL', automation=True,
            tags='notifications,service,auto-subscription,dev', apiAutomationIds=[tid], uiAutomationIds=[],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                   dict(stepOrder=2, actionText='Деактивувати лише створені профілі та локації, перевірити повторним GET.', expectedText='Власні профілі disabled, усі створені локації archived.')])
        path = BASE + '/test-cases/' + tid
        c.request('PUT' if before[suffix] else 'POST', path if before[suffix] else BASE + '/test-cases', body)
        saved = c.request('GET', path)
        for k in ['title', 'description', 'expectedResult', 'automation', 'apiAutomationIds', 'steps']:
            assert saved[k] == body[k], (tid, k)
        assert saved['featureId'] == FEATURE and saved['acId'] == ac_for(suffix)
        saved_cases.append(saved)
    saved_feature = c.request('GET', BASE + '/features/' + FEATURE)
    assert saved_feature['documentation'] == doc
    for key, text in CRITERIA.items():
        assert next(a for a in saved_feature['acceptanceCriteria'] if a['acId'] == key)['text'] == text
    save(label + '-contract-readback', dict(endpoint=c.base_url, feature=saved_feature, cases=saved_cases, verified=True))
    print(label, 'confirmed manager contract and seven cases verified', flush=True)

def publish(label, run_id, expected_ids=None):
    c = core.client(label)
    root = ET.parse(ROOT / 'target' / run_id / 'surefire-reports/testng-results.xml').getroot()
    names = {method: 'TC-NOTIF-SERVICE-AUTO-' + suffix for suffix, method, *_ in CASES}
    names['serviceLocationHeadIsSubscribedOnFirstLogin'] = 'TC-NOTIF-SERVICE-AUTO-001'
    names['getTemplatesContainsSeededCodes'] = 'TC-NOTIF-010'
    items = []
    configurations = []
    for n in root.findall('.//test-method'):
        if n.get('is-config') == 'true':
            if n.get('status') != 'PASS': configurations.append(dict(method=n.get('name'), status=n.get('status')))
            continue
        if n.get('name') not in names: continue
        message = (n.findtext('exception/message') or '').strip()
        items.append(dict(testCaseId=names[n.get('name')], status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')], durationMs=int(n.get('duration-ms', '0')),
            errorMessage=message[:4000] or None, executedAt=n.get('started-at').removesuffix(' EET')))
    historical = run_id == 'service-auto-subscription-dev-r3'
    required = set(expected_ids) if expected_ids else {'TC-NOTIF-SERVICE-AUTO-' + case[0] for case in CASES if not historical or case[0] != '007'}
    assert {x['testCaseId'] for x in items}.issuperset(required), items
    if expected_ids: assert {x['testCaseId'] for x in items} == required
    feature = c.request('GET', BASE + '/features/' + FEATURE)
    body = dict(remoteRunId=run_id, runName=run_id + (' — historical location-head contract, superseded by user' if historical else ''), environment='dev', suite='service-auto-subscription', featureId=feature['id'], results=items)
    save(run_id + '-actual-results', dict(items=items, configurationFailures=configurations))
    imported = c.request('POST', BASE + '/test-runs/import', body)
    run = c.request('GET', BASE + '/test-runs/' + str(imported.get('id', imported.get('runId'))))
    assert {x['testId']: x['status'] for x in run['items']} == {x['testCaseId']: x['status'] for x in items}
    saved_cases = [c.request('GET', BASE + '/test-cases/' + x['testCaseId']) for x in items]
    for actual, expected in zip(saved_cases, items):
        assert actual['executionStatus'] == expected['status'], (actual['testId'], actual['executionStatus'], expected['status'])
    save(label + '-' + run_id + '-run-readback', dict(endpoint=c.base_url, run=run, cases=saved_cases, verified=True))
    print(label, 'run verified', run['id'], flush=True)

def collect(extra_run):
    import collections
    for run_id in dict.fromkeys([extra_run, extra_run.replace('-dev-', '-framework-')]):
        folder = ROOT / 'target' / run_id
        xml = folder / 'surefire-reports/testng-results.xml'
        if not xml.exists(): continue
        root = ET.parse(xml).getroot()
        rows, configs, cleanup = [], [], []
        for n in root.findall('.//test-method'):
            row = dict(method=n.get('name'), status=n.get('status'), durationMs=int(n.get('duration-ms', '0')),
                       message=(n.findtext('exception/message') or '').strip())
            if n.get('is-config') == 'true':
                if n.get('status') != 'PASS': configs.append(row)
                if n.get('name') == 'cleanupOwnedArtifacts': cleanup.append(row)
            else: rows.append(row)
        attachments, observations = [], []
        selected_prefixes = ('Automatic service subscriptions actual state', 'ADMIN owned WEB_PUSH service subscription readback',
                             'Concurrent role grant timings and responses', 'Notification observation', 'Owned grants',
                             'Before first login', 'Create requests', 'Equipment quantity cleanup', 'Service request cleanup',
                             'Persisted subscriptions immediately after first login')
        def walk(node, origin):
            for a in node.get('attachments', []):
                if a['name'] == 'Owned cleanup readback': attachments.append(json.loads((folder / 'allure-results' / a['source']).read_text(encoding='utf-8')))
                elif a['name'].startswith(selected_prefixes):
                    raw = (folder / 'allure-results' / a['source']).read_text(encoding='utf-8')
                    try: value = json.loads(raw)
                    except json.JSONDecodeError: value = raw
                    observations.append(dict(origin=origin, name=a['name'], value=value))
            for child in node.get('steps', []): walk(child, origin)
        for file in (folder / 'allure-results').glob('*-result.json'):
            result = json.loads(file.read_text(encoding='utf-8'))
            walk(result, result.get('name'))
        for file in (folder / 'allure-results').glob('*-container.json'):
            container = json.loads(file.read_text(encoding='utf-8'))
            for node in container.get('afters', []): walk(node, container.get('name'))
        save(run_id + '-evidence', dict(counts=dict(collections.Counter(r['status'] for r in rows)), rows=rows,
             configurationFailures=configs, cleanupHooks=cleanup, cleanupReadback=attachments, observations=observations,
             primaryFixtureCleanupSummary=dict(users=sorted({u for a in attachments for u in a['users']}),
                 locations=sorted({l for a in attachments for l in a['locations']}),
                 verified=bool(attachments) and all(not a['failures'] for a in attachments) and all(r['status']=='PASS' for r in cleanup))))
        print(run_id, dict(collections.Counter(r['status'] for r in rows)), 'config failures', len(configs), 'cleanup readbacks', len(attachments), flush=True)

def read_evidence(name):
    return json.loads((AUDIT / (name + '.md')).read_text(encoding='utf-8-sig').split('```json\n')[1].split('\n```')[0])

def finalize(label):
    c = core.client(label)
    feature = c.request('GET', BASE + '/features/' + FEATURE)
    assert feature['documentation'] == read_evidence(label + '-contract-readback')['feature']['documentation']
    for key, expected in CRITERIA.items():
        assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == key)['text'] == expected
    cases = [c.request('GET', BASE + '/test-cases/TC-NOTIF-SERVICE-AUTO-' + suffix) for suffix, *_ in CASES]
    for case, spec in zip(cases, CASES):
        assert case['executionStatus'] == 'PASS' and case['automation'] and case['status'] == 'ACTIVE'
        assert case['featureId'] == FEATURE and case['acId'] == ac_for(spec[0])
    runs = []
    for run_id, count in [('service-auto-subscription-dev-r4', 8), ('service-auto-subscription-dev-r5', 2)]:
        actual = read_evidence(run_id + '-evidence')
        assert actual['counts'] == {'PASS': count} and not actual['configurationFailures']
        assert actual['primaryFixtureCleanupSummary']['verified']
        saved = read_evidence(label + '-' + run_id + '-run-readback')['run']
        run = c.request('GET', BASE + '/test-runs/' + str(saved['id']))
        assert run['environment'] == 'dev' and run['status'] == 'COMPLETED'
        assert [(i['testId'], i['status'], i['executedAt']) for i in run['items']] == [(i['testId'], i['status'], i['executedAt']) for i in saved['items']]
        runs.append(run)
    precision = read_evidence('service-auto-subscription-dev-r5-evidence')
    first = [o for o in precision['observations'] if o['name'].startswith('Persisted subscriptions immediately after first login')]
    assert len(first) == 3 and all(len(o['value']) == 6 for o in first)
    framework = read_evidence('service-auto-subscription-framework-r5-evidence')
    assert framework['counts'] == {'PASS': 193} and not framework['configurationFailures']
    assert next(r for r in framework['rows'] if r['method'] == 'allRunnableErpTestsAreRegisteredInRegressionSuite')['status'] == 'PASS'
    save(label + '-final-readback', dict(endpoint=c.base_url, feature=feature, cases=cases, runs=runs,
         firstLoginSnapshotsVerified=3, frameworkPass=193, cleanupVerified=True, verified=True))
    print(label, 'final verified: seven active cases PASS, runs', [r['id'] for r in runs], flush=True)

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('mode', choices=['discover', 'sync', 'publish', 'collect', 'finalize'], default='discover', nargs='?')
    parser.add_argument('--run-id', default='service-auto-subscription-dev-r1')
    parser.add_argument('--audit-dir')
    parser.add_argument('--test-ids', nargs='+')
    args = parser.parse_args()
    if args.audit_dir: AUDIT = ROOT / args.audit_dir
    if args.mode == 'collect':
        collect(args.run_id)
        sys.exit(0)
    with ThreadPoolExecutor(2) as pool:
        work = discover if args.mode == 'discover' else sync if args.mode == 'sync' else finalize if args.mode == 'finalize' else lambda label: publish(label, args.run_id, args.test_ids)
        list(pool.map(work, ['production', 'stage']))
