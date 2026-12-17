import collections
import json
import re
import sys
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / 'scripts'))
import collect_supplier_invoice_flow as collector
import sync_tcm_supplier_invoice_manual_sum as results

AUDIT = ROOT / 'docs/audits/2026-12-16/supplier-invoices-full-20261216-r1'
PREFIX = 'supplier-invoices-full-20261216-r1'
RUN = 'supplier-invoices-full-dev-20261216-r1'
FEATURE = 'REQ-SUPPLIER-INVOICE-FLOW'
SOURCES = [ROOT / 'src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java',
           ROOT / 'src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java']
EXPECTED = {tid for path in SOURCES for tid in re.findall(r'@TestCaseId\("([^"]+)"\)', path.read_text(encoding='utf-8'))}
AUDIT.mkdir(parents=True, exist_ok=True)

def write(name, title, data):
    (AUDIT / name).write_text('# ' + title + '\n\n```json\n' + json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def prepare(environment):
    client = results.fields.flow.transport.client(environment)
    feature = client.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    cases = client.request('GET', '/api/ai/projects/1/test-cases?featureId=' + FEATURE + '&limit=200')
    by_id = {case['testId']: case for case in cases}
    # List DTO omits automation bindings; validate full objects instead.
    with ThreadPoolExecutor(max_workers=4) as pool:
        full = list(pool.map(lambda tid: client.request('GET', '/api/ai/projects/1/test-cases/' + tid), sorted(EXPECTED & by_id.keys())))
    by_id = {case['testId']: case for case in full}
    missing = sorted(EXPECTED - by_id.keys())
    automation_missing = sorted(tid for tid in EXPECTED & by_id.keys()
        if tid not in by_id[tid].get('apiAutomationIds', []) + by_id[tid].get('uiAutomationIds', []))
    write(f'tcm-{environment}-before.md', 'TCM before full execution import',
          dict(endpoint=client.base_url,feature=feature,cases=[by_id[tid] for tid in sorted(EXPECTED & by_id.keys())],
               expectedCount=len(EXPECTED),missing=missing,automationMissing=automation_missing))
    print(json.dumps(dict(endpoint=client.base_url,expected=len(EXPECTED),missing=missing,automationMissing=automation_missing)), flush=True)
    assert not missing and not automation_missing

def collect():
    collector.AUDIT = AUDIT
    collector.collect(PREFIX, RUN, 'supplier-invoices', 'TC-SIF-',
        ('Equipment', 'Create model UI', 'Identify model UI', 'Edited invoice UI',
         'Unauthorized new model', 'Concurrent document edits', 'Control receipt', 'Match'),
        include_fixture_evidence=True)
    payload_path = ROOT / '.tmp' / (RUN + '-tcm-payload.json')
    payload = json.loads(payload_path.read_text(encoding='utf-8'))
    for item in payload['results']:
        if item['status']=='FAIL' and 'provider' in (item.get('errorMessage') or ''):
            item['errorMessage'] = ('TEST DATA CONTRACT: тест надсилає застаріле provider=FUND; '
                'dev відхиляє підготовку HTTP 400, предметні перевірки не виконані. '
                'Доказ: docs/audits/2026-12-16/supplier-invoices-full-20261216-r1/provider-contract.md. '
                + item['errorMessage'])[:3500]
    payload_path.write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    source = ROOT / 'target' / (PREFIX + '-allure')
    tests = {json.loads(p.read_text(encoding='utf-8'))['uuid']: json.loads(p.read_text(encoding='utf-8'))
             for p in source.glob('*-result.json')}
    rows = []
    def walk(node, attachments):
        for item in node.get('attachments', []):
            if item['name'].startswith(('Supplier flow cleanup', 'Cleanup storage', 'Cleanup resource', 'Cleanup actor')):
                attachments.append(dict(name=item['name'], value=(source / item['source']).read_text(encoding='utf-8')))
        for step in node.get('steps', []): walk(step, attachments)
    for path in source.glob('*-container.json'):
        container = json.loads(path.read_text(encoding='utf-8'))
        for fixture in container.get('afters', []):
            if fixture['name'] not in ('cleanupFlow', 'cleanupInvoiceFlow'): continue
            attachments = []
            walk(fixture, attachments)
            rows.append(dict(tests=[tests[c]['name'] for c in container.get('children', []) if c in tests],
                             fixture=fixture['name'],status=fixture.get('status'),evidence=attachments))
    cleanup_verified = len(rows) == len(tests) == len(EXPECTED) and all(r['status']=='passed' and
        any(a['name']=='Supplier flow cleanup' and 'errors=0' in a['value'] for a in r['evidence']) and
        len([a for a in r['evidence'] if a['name'].startswith('Cleanup storage') and 'active=false' in a['value']])==3 for r in rows)
    write('cleanup.md','Full suite cleanup readback',dict(tests=len(tests),fixtures=len(rows),verified=cleanup_verified,details=rows))
    actual = collections.Counter(re.search(r'\[(TC-[^\]]+)\]',r['name']).group(1) for r in tests.values())
    missing = sorted(EXPECTED - actual.keys())
    unexpected = sorted(actual.keys() - EXPECTED)
    duplicates = {tid: count for tid,count in actual.items() if count!=1}
    write('suite-completeness.md','Full supplier-invoices execution coverage',
          dict(expected=sorted(EXPECTED),actual=sorted(actual),missing=missing,unexpected=unexpected,duplicates=duplicates))
    print(json.dumps(dict(expected=len(EXPECTED),actual=len(tests),missing=missing,unexpected=unexpected,
                          duplicates=duplicates,cleanupVerified=cleanup_verified)), flush=True)
    assert not missing and not unexpected and not duplicates

def publish(environment):
    results.AUDIT = AUDIT
    results.import_results(environment, ROOT / '.tmp' / (RUN + '-tcm-payload.json'))
    client = results.fields.flow.transport.client(environment)
    current = client.request('GET', '/api/ai/projects/1/features/' + FEATURE)
    before = json.loads((AUDIT / f'tcm-{environment}-before.md').read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
    assert current == before['feature'], 'Result import must not change business requirements'
    write(f'tcm-{environment}-requirements-verified.md', 'Requirements unchanged after import',
          dict(endpoint=client.base_url,feature=current,verified=True))

def load_md(name):
    return json.loads((AUDIT / name).read_text(encoding='utf-8').rsplit('```json\n',1)[1].split('\n```')[0])

def report():
    evidence = load_md(RUN + '-evidence.md')
    cleanup = load_md('cleanup.md')
    complete = load_md('suite-completeness.md')
    before = load_md('tcm-production-before.md')
    cases = {c['testId']:c for c in before['cases']}
    imports = {env:load_md(RUN + '-tcm-' + env + '-run.md') for env in ('production','stage')}
    assert not complete['missing'] and not complete['unexpected'] and not complete['duplicates']
    assert all(d['readbackVerified'] and len(d['run']['items'])==len(EXPECTED) for d in imports.values())
    counts = evidence['counts']
    failures = [t for t in evidence['tests'] if t['status']=='FAIL']
    provider_failures = [t for t in failures if 'provider' in t['error']]
    unexpected_failures = [t for t in failures if 'provider' not in t['error']]
    lines = ['# Повний supplier-invoices — dev, 2026-12-16','',
        'Статус роботи агента: **повний прогін виконано, фактичні результати синхронізовано й повторно прочитано в обох TCM**. '
        'Оцінка suite: **FAIL** — шість сценаріїв завершилися відмовою підготовки. PASS окремих кейсів не підтверджує весь бізнес-контракт.','',
        'ERP UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server/api/v1`. '
        'Підтримуваний `supplier-invoices.xml`, без groups/method/TCM scope фільтрів; окремий чистий build `target/supplier-invoices-full-build-20261216-r1`. '
        'Продуктовий і тестовий Java-код у цьому запуску не змінювався.','',
        f"**Фактично:** {counts.get('PASS',0)} PASS / {counts.get('FAIL',0)} FAIL / {counts.get('SKIPPED',0)} SKIP; "
        f"{len(evidence['configurationFailures'])} configuration failures. Виконано всі {len(EXPECTED)} унікальних TC (29 API + 18 UI), пропущених/зайвих/дубльованих немає.",
        '',f"TestNG: `{evidence['testng']}`. [Повні TestNG/Allure докази та UI-скріншоти]({RUN}-evidence.md), [перевірка повноти](suite-completeness.md).",'',
        '## FAIL та межі висновків','',
        f'Відмови підготовки через `provider`: **{len(provider_failures)}**. Тести надсилають `FUND`, якого немає у прочитаному Forgejo enum EquipmentProvider; '
        'dev відповідає HTTP 400 з полем items[0].provider або kits[0].provider. Це несумісні тестові дані. '
        'Предметні перевірки цих сценаріїв не досягнуті, тому поведінка продукту для них залишається непідтвердженою. '
        '[Контракт, вихідні значення й фактичний параметр запиту](provider-contract.md).','',
        'Початкові FAIL збережено без послаблення assert або заміни на PASS. Повторів цих незмінних відмов не виконували. '
        'Для предметного ретесту потрібно актуалізувати provider у API/UI тестових даних і перевірити UI locator джерела; потім запустити зачеплені сценарії окремим прогоном.','',
        '| TC | Метод | Причина / доказ |','|---|---|---|']
    for t in failures:
        reason = 'HTTP 400 у підготовці: застарілий provider=FUND' if t in provider_failures else t['error'].replace('\n',' ')[:220].replace('|','\\|')
        lines.append(f"| {t['testCaseId']} | `{t['name'].split('] ',1)[-1]}` | {reason}; [{t['status']}]({RUN}-evidence.md) |")
    lines += ['',f'Інших FAIL: {len(unexpected_failures)}. Configuration failures: {len(evidence["configurationFailures"])}. '
        'Бізнес-вимоги не переписувалися під результат. Зовнішніх баг-тікетів не створювали.','',
        '## AC → TC → метод → фактичний результат','',
        'AC наведено з наявних TCM прив’язок. Для FAIL на підготовці результат не підтверджує предметний AC. '
        'Для кожного PASS докази обмежені конкретним виконаним методом.','',
        '| AC | TC | Автотест / метод | Результат |','|---|---|---|---|']
    for t in sorted(evidence['tests'],key=lambda x:x['testCaseId']):
        tid=t['testCaseId']; cls='SupplierInvoiceFlowUiTest' if '-UI-' in tid else 'SupplierInvoiceFlowApiTest'
        lines.append(f"| {cases[tid]['acId']} | {tid} | `{cls}.{t['name'].split('] ',1)[-1]}` | [{t['status']}]({RUN}-evidence.md) |")
    lines += ['', '## Cleanup та перевірки коду','',
        f"Cleanup fixtures: {cleanup['fixtures']}/{cleanup['tests']}; перевірка всіх fixtures і GET active=false: **{cleanup['verified']}**. "
        '[Докладний readback](cleanup.md). ADMIN arrange, власні динамічні локації, ресурси, моделі, накладні й унікальні маркери; global orphan sweep вимкнено. '
        'Чернетки видаляються; внесені документи скасовуються, моделі/ресурси/локації архівуються з повторним GET; історичні записи зберігаються за чинною політикою cleanup.','',
        'Конкурентні сценарії suite використовують незалежні клієнти, barrier і перевірку HTTP overlap; перекриття транзакцій БД цим не доводиться. '
        'Suite зібрано заново: 701 main і 520 test sources. Java-код не змінювався; додатковий framework прогін не запускався. '
        '[Свіжий framework попереднього ретесту: 193 PASS](../supplier-invoice-edit-model-20261216-r1/framework-verified.md). '
        'Виконані тести: [SupplierInvoiceFlowApiTest](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java), '
        '[SupplierInvoiceFlowUiTest](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java).','',
        '## TCM','',
        'Результати опубліковано з новим стабільним remoteRunId `'+RUN+'`, ERP environment=dev. Listener reporting вимкнено, '
        'імпорт виконано явно до обох endpoints; історія попередніх прогонів збережена. Статуси збігаються з фактичними TestNG/Allure, unmatched/outOfScope=0.','',
        '| TCM | Вимога / AC | Прогін | Перевірка збереження |','|---|---|---|---|']
    for env,d in imports.items():
        feature=load_md('tcm-'+env+'-before.md')['feature']; base=d['endpoint']; rid=d['imported']['runId']
        lines.append(f"| {env} | [REQ/AC]({base}/features/{feature['id']}/detail) | [{rid}]({base}/test-runs/{rid}), {d['imported']['matched']} matched | [readback]({RUN}-tcm-{env}-run.md), [REQ незмінні](tcm-{env}-requirements-verified.md) |")
    lines += ['', 'У production перед запуском знайдено всі 47 кейсів. У stage бракувало API-021/022/023 та UI-012/013/014: '
        'перевірено точні ID (404), додано лише ці шість чинних автоматизованих визначень із production до наявного AC-10 і повторно прочитано. '
        '[Початковий lookup](tcm-stage-manual-sum-lookup.md), [створені кейси та ID](tcm-stage-missing-cases-synced.md). '
        'Після цього в обох TCM перевірено всі 47 прив’язок, без дублів: [production](tcm-production-before.md), [stage](tcm-stage-before.md).','',
        'Результат повного прогону не замінює [попередній ретест HTTP 500](../supplier-invoice-edit-model-20261216-r1/report.md); '
        'усі виконання мають окрему історію.']
    (AUDIT/'report.md').write_text('\n'.join(lines)+'\n',encoding='utf-8')
    print(json.dumps(dict(report=str(AUDIT/'report.md'),counts=counts,providerFailures=len(provider_failures),otherFailures=len(unexpected_failures),cleanupVerified=cleanup['verified'])),flush=True)

if __name__ == '__main__':
    action = sys.argv[1]
    if action == 'collect': collect()
    elif action == 'report': report()
    else:
        for environment in ('production','stage'):
            (prepare if action == 'prepare' else publish)(environment)
