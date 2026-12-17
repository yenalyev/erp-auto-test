"""Idempotent CPMA-6658 requirements/cases sync; tokens stay in memory."""
import concurrent.futures
import json
import tomllib
import socket
import functools
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17'
FEATURE = 'REQ-RVW-INVOICE'
SPECS = [
    ('API-001', 'AC-01', 'Пошук фрагмента номера, точний lookup та невідомий номер',
     'findInvoiceByNumber', 'Пошук invoice-numbers за фрагментом; lookup точного номера й унікального невідомого номера.',
     'Власний номер присутній без дублів; lookup повертає власне переміщення з правильними сторонами й статусом CREATED; невідомий номер повертає [].'),
    ('API-002', 'AC-02', 'Декомпозиція вибраних накладних та ізоляція BOM-кешу',
     'decomposeOnlyPickedInvoicesAndIsolateCache', 'Читати raw у first, first+second, знову first через relocationIds.',
     'Точні relocationId; raw=4,10,4; норма=2; контрольна накладна не входить; залишки та контрольне переміщення незмінні.'),
    ('API-003', 'AC-03', 'Накладні замінюють маршрут і період; ціль відстеження чинна',
     'invoicesOverrideRouteAndPeriodButKeepTrackingTarget', 'Накладна + невідповідні senderIds/receiverIds, період 2000; потім сторонній ресурс і відсутня ціль.',
     'Накладна повертає raw=4 всупереч маршруту/періоду; стороння й відсутня ціль не додають BOM. Категорія з відповідним постачальником дає raw=4, інший постачальник — порожній BOM. Залишки незмінні.'),
    ('API-004', 'AC-05', 'XLSX містить лише вибрану накладну та кількість складової',
     'exportContainsPickedInvoiceAndBomAmounts', 'GET export з тим самим resourceIds/relocationIds, прочитати XLSX.',
     'Один рядок: точний номер, виріб, складова raw та кількість 4; залишки незмінні.'),
    ('API-005', 'AC-05', 'Анонімний доступ до даних накладних заборонений',
     'anonymousCannotReadInvoiceData', 'ANONYMOUS: invoice-numbers, invoices, relocations, export з валідними власними параметрами.',
     'Кожен endpoint відповідає 401/403; залишки й контрольна накладна незмінні.'),
    ('API-006', 'AC-03', 'Звичайні фільтри та експорт після пошуку накладної',
     'ordinaryFiltersAndExportRemainScopedAfterInvoiceSearch', 'Після читання накладної прибрати relocationIds; задати власні sender/receiver, експортувати; задати минулий період; прибрати receiver.',
     'Звичайний режим має три власні переміщення, raw=12, XLSX з трьома точними номерами. Минулий період і відсутній receiver дають порожній журнал; залишки незмінні.'),
    ('UI-001', 'AC-04', 'UI пошук накладної показує BOM та дозволяє скинути режим',
     'searchByInvoiceShowsSelectedBomAndCanReset', 'Вибрати ресурс; відкрити Пошук по накладних, додати власний номер, Шукати; скинути режим.',
     'Реальний request містить relocationIds; таблиця має виріб і складову, сума raw=4; після reset звичайна кнопка пошуку; залишки незмінні.'),
    ('UI-002', 'AC-04', 'Невідомий номер блокує пошук, дубль не додається',
     'unknownInvoiceBlocksSearchAndDuplicateDoesNotAddRow', 'Додати власний номер двічі й невідомий номер; видалити невідомий.',
     'Власний номер один; невідомий позначений, Шукати disabled; видалення відновлює кнопку; скріншоти ключових кроків.'),
]

def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = 'REQ-RVW'
    core.FEATURE_TITLE = 'Декомпозиція ресурсів за номером накладної (CPMA-6658)'
    core.FEATURE_DESCRIPTION = 'Погоджено 2026-12-17: вибрані накладні замінюють маршрут і період; цілі відстеження та постачальник залишаються чинними.'
    core.FEATURE_MODULE = 'RVW'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-RVW-INVOICE.md'
    text = core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    core.ACCEPTANCE_CRITERIA = []
    for line in text.splitlines():
        if line.startswith('- **AC-'):
            key = line[4:9]
            core.ACCEPTANCE_CRITERIA.append((key, line.split('** ', 1)[1]))
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        test_id = 'TC-RVW-INV-' + suffix
        cls = 'com.erp.tests.ui.ResourceViewerInvoiceUiTest' if ui else 'com.erp.tests.functional.resource_viewer.ResourceViewerInvoiceApiTest'
        core.CASES.append(dict(testId=test_id, featureId=FEATURE, acKey=ac, title=title,
            description=cls+'#'+method, priority='HIGH', severity='MAJOR', status='ACTIVE',
            testType='UI' if ui else 'FUNCTIONAL',
            preconditions='ERP dev; власні локації/ресурси/техкарта, виробнича партія raw:product=2:1; три накладні 2,3,1; ADMIN arrange; '
                + ('системна роль «Відстеження ресурсів» на власній локації для UI.' if ui else 'динамічна глобальна роль Resource Viewer для API-читання.'),
            expectedResult=expected, tags='resource-viewer,invoice,CPMA-6658,automated',
            apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)]))

def sync_environment(item):
    name, base = item
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = core.TcmClient(base, cfg['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    report = core.sync(client)
    # Read each old criterion before changing its narrow invoice exception; preserve unrelated text.
    owner = client.request('GET', '/api/ai/projects/1/features/REQ-RVW-FILTER')
    exceptions = {
        'AC-03': 'У звичайному режимі без вибраних накладних початкова й кінцева дати однаково обмежують журнал і підсумки. За вибраними накладними період ігнорується (REQ-RVW-INVOICE / AC-03).',
        'AC-04': 'Без ресурсу або категорії результат порожній. Без вибраних накладних також потрібний конкретний або груповий одержувач; relocationIds вибраних накладних замінюють цю умову (REQ-RVW-INVOICE / AC-03).',
    }
    changed = []
    for ac in owner.get('acceptanceCriteria', []):
        if ac['acId'] in exceptions:
            new_text = exceptions[ac['acId']]
        elif ac['acId'] == 'AC-07':
            old = ac['text'].split(' Виняток CPMA-6658:')[0]
            new_text = old + ' Виняток CPMA-6658: у режимі вибраних накладних relocationIds замінюють область відправників та одержувачів (REQ-RVW-INVOICE / AC-03).'
        else:
            continue
        client.request('PUT', '/api/ai/projects/1/acceptance-criteria/'+str(ac['id']), {'text': new_text})
        changed.append((ac['acId'],new_text))
    readback = client.request('GET','/api/ai/projects/1/features/REQ-RVW-FILTER')
    actual = {a['acId']:a['text'] for a in readback['acceptanceCriteria']}
    assert all(actual[k] == v for k,v in changed)
    root_feature = client.request('GET','/api/ai/projects/1/features/REQ-RVW')
    root_updates = {}
    prefix = 'У звичайному режимі без вибраних накладних: '
    suffix = ' Виняток CPMA-6658: вибрані накладні замінюють маршрут і період; ресурси, категорії та постачальник залишаються чинними (REQ-RVW-INVOICE / AC-03).'
    for ac in root_feature.get('acceptanceCriteria', []):
        if ac['acId'] not in ('AC-02','AC-06'): continue
        original = ac['text'].removeprefix(prefix).split(' Виняток CPMA-6658:')[0]
        updated_text = prefix + original + suffix
        client.request('PUT','/api/ai/projects/1/acceptance-criteria/'+str(ac['id']),{'text':updated_text})
        root_updates[ac['acId']] = updated_text
    root_check = client.request('GET','/api/ai/projects/1/features/REQ-RVW')
    root_actual = {a['acId']:a['text'] for a in root_check['acceptanceCriteria']}
    assert all(root_actual[k] == v for k,v in root_updates.items())
    feature = client.request('GET','/api/ai/projects/1/features/'+FEATURE)
    cases = [client.request('GET','/api/ai/projects/1/test-cases/'+c['testId']) for c in core.CASES]
    assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    for expected, saved in zip(core.CASES,cases):
        for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds'):
            assert saved[key] == expected[key], (saved['testId'],key)
        assert saved['featureId'] == FEATURE and saved['acId'] == expected['acKey']
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/('invoice-decomposition-'+name+'-sync.json')).write_text(json.dumps(dict(report=report,feature=feature,cases=cases,filterExceptions=changed,rootExceptions=root_updates,verified=True),ensure_ascii=False,indent=2),encoding='utf-8')
    return dict(endpoint=base,featureDbId=feature['id'],cases=len(cases),verified=True)

if __name__ == '__main__':
    # .local name resolution can take seconds per request on Windows. Cache it within this sync only.
    socket.getaddrinfo = functools.lru_cache(maxsize=32)(socket.getaddrinfo)
    configure()
    with concurrent.futures.ThreadPoolExecutor() as pool:
        for result in pool.map(sync_environment,[('tcm-ai-prod','http://tcm.local'),('tcm-ai','http://localhost:18100')]):
            print(json.dumps(result,ensure_ascii=False))
