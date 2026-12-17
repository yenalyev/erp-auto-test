"""Maintain sorting AC/cases and publish actual dev runs to the two approved TCM endpoints."""
import argparse
import json
import re
import tomllib
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_location_region_archive import publish

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-08/inventory-sorting-alerts-r2'
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-WMS-007'
ACS = {
    'AC-14': 'При кастомному сортуванні на сторінці «Залишки» колонки «Ресурс» і «Всього» сортують увесь список в обох напрямках без пріоритету алертів. Назви сортуються як текст, «Всього» — як число; сортування працює разом із пошуком і не змінює залишки.',
    'AC-15': 'За замовчуванням на сторінці «Залишки» алерти мають пріоритет: спочатку «0 / відсутній», потім «менше норми», потім звичайні ресурси; усередині кожної групи діє «Ресурс» A–Z. Пріоритет алертів застосовується лише до дефолтного сортування.',
    'AC-16': 'Перший клік «Всього» після відкриття сторінки задає кастомне сортування DESC для всього списку, від більшого числового значення до меншого, без пріоритету алертів.',
}
SPECS = [
    ('TC-INV-SORT-UI-001', 'AC-15', 'defaultResourceAscending', 'Дефолт: нульові та низькі алерти вище; A–Z усередині груп', 'Відкрити target без кліків; showZeroStock=false.', 'Точний порядок B/Y (0), N/Z (менше норми), A/M (без алертів); A–Z усередині груп; бейджі відповідають станам.'),
    ('TC-INV-SORT-UI-002', 'AC-14', 'resourceBothDirections', 'Кастомний Ресурс ASC/DESC без пріоритету алертів', 'Кліками заголовка обрати name,asc та name,desc.', 'Увесь список A/B/M/N/Y/Z та Z/Y/N/M/B/A незалежно від алертів; target і control незмінні.'),
    ('TC-INV-SORT-UI-003', 'AC-16', 'firstTotalClickDescending', 'Перший клік Всього: DESC без пріоритету алертів', 'Після свіжого відкриття натиснути Всього рівно один раз.', 'Запит total,desc; числовий порядок 100/10/4/2.5/0/0, алерти не підняті вгору; порядок рівних нулів не визначено.'),
    ('TC-INV-SORT-UI-004', 'AC-14', 'totalBothDirectionsAndSearch', 'Кастомний Всього ASC/DESC, алерти й пошук', 'Обрати total,asc, потім total,desc; знайти M; очистити пошук.', 'ASC 0/0/2.5/4/10/100; DESC 100/10/4/2.5/0/0; пріоритету алертів немає. Пошук M=100; очищення зберігає DESC; control Z=99.'),
]


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def clients():
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    # Explicit user authorization in this chat permits the production token at tcm.local.
    for label, server, endpoint in [('production', 'tcm-ai-prod', 'http://tcm.local'),
                                    ('stage', 'tcm-ai', 'http://localhost:18100')]:
        yield label, TcmClient(endpoint, cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])


def sync(label, client):
    path = PREFIX + '/features/' + FEATURE
    before = client.request('GET', path)
    old_cases = client.request('GET', PREFIX + '/test-cases?featureId=' + FEATURE + '&limit=200')
    save(label + '-before', dict(feature=before, cases=old_cases))
    current = {a['acId']: a for a in before['acceptanceCriteria']}
    marker = '\n\n## Сортування Ресурс і Всього — 2026-12-08\n'
    section = '\n'.join(k + ': ' + v for k, v in ACS.items())
    doc = before.get('documentation') or ''
    if marker in doc:
        previous_section = '\n'.join(k + ': ' + current[k]['text'] for k in ACS)
        assert previous_section in doc, 'Existing sorting documentation differs from its AC; inspect before replacing'
        doc = doc.replace(previous_section, section, 1)
    else:
        doc += marker + '\n' + section
    client.request('PUT', path, dict(documentation=doc))
    ids = {}
    for key, text in ACS.items():
        old = current.get(key)
        if old: assert old['featureId'] == FEATURE, 'AC id collision: ' + key
        result = client.request('PUT' if old else 'POST',
            PREFIX + (f"/acceptance-criteria/{old['id']}" if old else '/acceptance-criteria'),
            dict(featureId=FEATURE, acKey=key, text=text))
        ids[key] = result['id']
    cases = []
    for test_id, ac, method, title, action, expected in SPECS:
        source = (ROOT/'src/test/java/com/erp/tests/ui/InventorySortingUiTest.java').read_text(encoding='utf-8')
        assert f'@TestCaseId("{test_id}")' in source and f'void {method}(' in source
        case_path = PREFIX + '/test-cases/' + test_id
        old = client.get_optional(case_path)
        if old: assert old['featureId'] == FEATURE and old['acId'] == ac
        body = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=ids[ac], title=title,
            description=f'InventorySortingUiTest#{method}; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.',
            preconditions='ERP dev; ADMIN; власні root/target/control/supplier і шість ресурсів через InventorySortingFixture; cleanup із повторним GET.',
            testData='A=2.5/M=100 без алертів; N=4/Z=10 нижче порога 20; B=0/Y=0 з алертом; control Z=99; унікальний маркер.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI',
            tags='inventory,sorting,automated,dev', apiAutomationIds=[], uiAutomationIds=[test_id],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                   dict(stepOrder=2, actionText='Прочитати target і control через API; виконати tracked cleanup.', expectedText='Залишки незмінні; власні локації та ресурси active=false.')])
        client.request('PUT' if old else 'POST', case_path if old else PREFIX+'/test-cases', body)
        saved = client.request('GET', case_path)
        for field in ['title', 'description', 'preconditions', 'testData', 'expectedResult', 'uiAutomationIds', 'status', 'testType']:
            assert saved[field] == body[field], (test_id, field)
        assert saved['automation'] and saved['acId'] == ac and saved['featureId'] == FEATURE
        assert [(s['actionText'],s['expectedText']) for s in saved['steps']] == [(s['actionText'],s['expectedText']) for s in body['steps']]
        cases.append(saved)
    feature = client.request('GET', path)
    assert feature['documentation'] == doc
    for old in before['acceptanceCriteria']:
        if old['acId'] in ACS: continue
        assert any(a['acId']==old['acId'] and a['text']==old['text'] for a in feature['acceptanceCriteria'])
    for ac, text in ACS.items():
        actual = next(a for a in feature['acceptanceCriteria'] if a['acId']==ac)
        assert actual['text']==text
        assert {s[0] for s in SPECS if s[1]==ac}.issubset(actual['testIds'])
    save(label + '-contract-verified', dict(endpoint=client.base_url, feature=feature, cases=cases, readbackVerified=True))
    print(label, 'contract verified', len(cases), 'cases')


def reconcile_alert_default(label, client):
    """Scope the existing alert criterion to default sorting; preserve API behavior and case IDs."""
    path = PREFIX + '/features/REQ-ALERT'
    before = client.request('GET', path)
    old = next(a for a in before['acceptanceCriteria'] if a['acId']=='AC-03')
    case_path = PREFIX + '/test-cases/TC-UI-ALERT-002'
    old_case = client.request('GET', case_path)
    save(label+'-alert-default-before',dict(feature=before,case=old_case))
    text = ('У дефолтному порядку сторінки «Залишки» ресурси «відсутній» і «менше норми» мають пріоритет; '
            'усередині груп назви йдуть A–Z. При кастомному сортуванні за «Ресурс» або «Всього» пріоритету алертів немає '
            '(REQ-WMS-007/AC-14–16; уточнення користувача 2026-12-08). Legacy API без явного sort зберігає окрему перевірку пріоритету алертів TC-ALERT-003.')
    client.request('PUT',PREFIX+f"/acceptance-criteria/{old['id']}",dict(text=text))
    body=dict(title='Дефолт Залишків: тривожні рядки вище за звичайні',
        description='AlertStockHighlightUiTest#alertedRowsPinnedAboveNameSort; дефолтний перегляд після пошуку без кліків заголовків. Кастомне сортування без пріоритету алертів перевіряють TC-INV-SORT-UI-002/004.',
        expectedResult='За відсутності кастомного сортування red і yellow вище green і plain; це правило не застосовується після кліку заголовка сортування.')
    client.request('PUT',case_path,body)
    feature=client.request('GET',path)
    case=client.request('GET',case_path)
    assert next(a for a in feature['acceptanceCriteria'] if a['acId']=='AC-03')['text']==text
    assert all(case[k]==v for k,v in body.items())
    assert case['uiAutomationIds']==old_case['uiAutomationIds'] and case['automation']==old_case['automation']
    assert all(any(a['acId']==old_ac['acId'] and a['text']==old_ac['text'] for a in feature['acceptanceCriteria']) for old_ac in before['acceptanceCriteria'] if old_ac['acId']!='AC-03')
    save(label+'-alert-default-verified',dict(feature=feature,case=case,readbackVerified=True))
    print(label,'legacy alert criterion scoped to default; case ID/automation preserved')


def collect(run_dir):
    root = ET.parse(run_dir/'surefire-reports/testng-results.xml').getroot()
    configs = [dict(name=n.get('name'), status=n.get('status'), message=n.findtext('exception/message'))
               for n in root.findall('.//test-method') if n.get('is-config')=='true' and n.get('status')!='PASS']
    methods = {method:test_id for test_id,ac,method,title,action,expected in SPECS}
    # Maintained adjacent regression can be published separately without inventing execution.
    methods.update(dict(leafShowsOneQuantityAndBatches='TC-INV-LEAF-UI-001',
        zeroLeafDoesNotDuplicateQuantity='TC-INV-LEAF-UI-002', emptyChildPreservesParentBreakdown='TC-INV-LEAF-UI-003',
        parentBreakdownThenArchivedChildReturnsToLeaf='TC-INV-LEAF-UI-004'))
    results = []
    for node in root.findall('.//test-method'):
        if node.get('is-config')=='true' or node.get('name') not in methods: continue
        results.append(dict(testCaseId=methods[node.get('name')], status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[node.get('status')],
            durationMs=int(node.get('duration-ms','0')), executedAt=node.get('started-at')[:19],
            errorMessage=(node.findtext('exception/message') or '').strip()[:7000] or None))
    assert results, 'No executed methods; refuse to invent a run'
    payload = dict(remoteRunId=run_dir.name, environment='dev', suite='inventory-sorting' if 'sorting' in run_dir.name else 'inventory-leaf-stock',
        runName='Залишки — dev — '+run_dir.name, results=results)
    return payload, configs


if __name__ == '__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync',action='store_true')
    parser.add_argument('--run-dir',type=Path)
    parser.add_argument('--audit-dir',type=Path)
    parser.add_argument('--tcm',choices=['all','production','stage'],default='all')
    args=parser.parse_args()
    if args.audit_dir: AUDIT=args.audit_dir
    selected=[(label,c) for label,c in clients() if args.tcm in ['all',label]]
    for label,c in selected:
        if args.sync:
            sync(label,c)
            reconcile_alert_default(label,c)
    if args.run_dir:
        payload,configs=collect(args.run_dir)
        save(args.run_dir.name+'-results',dict(importPayload=payload,configurationFailures=configs))
        for label,c in selected:
            verified=publish(c,payload,FEATURE)
            save(args.run_dir.name+'-'+label+'-run-verified',verified)
            print(label,'run',verified['run']['id'],'verified')
