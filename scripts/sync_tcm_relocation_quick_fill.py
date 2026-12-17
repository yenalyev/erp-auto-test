"""Read-before-write quick-fill contract, actual results and verified readback at exact TCM endpoints."""
import argparse
from functools import lru_cache
from concurrent.futures import ThreadPoolExecutor
import json
from pathlib import Path
import socket
import tomllib
import xml.etree.ElementTree as ET
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_location_region_archive import publish

# Cache successful DNS resolutions within this invocation; tcm.local lookup can take 13s.
socket.getaddrinfo = lru_cache(maxsize=32)(socket.getaddrinfo)

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/relocation-batch-quick-fill-r1'
FEATURE = 'REQ-WMS-001-01-03'
PREFIX = '/api/ai/projects/1'
CLASSES = {
 'ui/RelocationBatchQuickFillUiTest.java': [
  ('TC-REL-QF-UI-001', 'AC-10', 'maximumFillsOnlyTargetBatchAndRecalculatesTotal', 'Максимум партії: точність, повторний клік та ізоляція поля'),
  ('TC-REL-QF-UI-002', 'AC-11', 'nextBatchFillsOnlyPreviousEmptyValues', 'Наступна партія заповнює лише попередні порожні поля'),
  ('TC-REL-QF-UI-003', 'AC-12', 'collapseRemovalAndOverLimitPreserveValues', 'Згортання, зняття вибору та перевищення залишку'),
  ('TC-REL-QF-UI-004', 'AC-13', 'confirmedQuickFillPersistsExactBatchesAndStock', 'Реальна видача зберігає вибрані партії і точні залишки')],
 'functional/relocation/RelocationBatchQuickFillApiTest.java': [
  ('TC-REL-QF-API-001', 'AC-14', 'concurrentMaximumCannotDoubleSpendBatch', 'Конкурентна видача максимуму не списує партію двічі'),
  ('TC-REL-QF-API-002', 'AC-14', 'compatibleConcurrentBatchIssuesBothPersist', 'Сумісні конкурентні видачі зберігаються без втрати змін'),
  ('TC-REL-QF-API-003', 'AC-13', 'batchPayloadHonorsCreatedLocationPermissions', 'Права видачі обмежені власними динамічними локаціями')]}
ACS = {
 'AC-10': 'У видачі клік «макс» заповнює кількість вибраної партії її доступним залишком, включно з дробовим. Повторний клік не додає кількість; сусідні поля не змінюються.',
 'AC-11': 'Вибір наступної партії заповнює максимумом лише попередні порожні кількості. Нова партія залишається порожньою. Ручні 0 та дробові значення зберігаються; зняття вибору не запускає автозаповнення.',
 'AC-12': 'Загальна кількість ресурсу дорівнює сумі вибраних партій і перераховується після зміни/зняття вибору. Згортання зберігає значення; перевищення залишку блокує підтвердження.',
 'AC-13': 'Підтвердження швидко заповненої видачі зберігає точні UUID і кількості вибраних партій, списує лише їх та не змінює контрольні залишки. Чернетка не змінює склад. Прямий API-запит не обходить права на локацію відправника.',
 'AC-14': 'Конкурентні видачі не можуть двічі списати максимум тієї самої партії. Сумісні конкурентні видачі у межах залишку зберігаються без втрати змін, змішування партій чи часткового запису.'}

def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT/(name+'.md')).write_text('# '+name+'\n\n```json\n'+json.dumps(value, ensure_ascii=False, indent=2)+'\n```\n', encoding='utf-8')

def sync(label, client):
    feature = client.request('GET', PREFIX+'/features/'+FEATURE)
    cases = client.request('GET', PREFIX+'/test-cases?featureId='+FEATURE+'&limit=200')
    if not (AUDIT/(label+'-before.md')).exists():
        save(label+'-before', dict(endpoint=client.base_url, feature=feature, cases=cases))
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    for key, text in ACS.items():
        old = acs.get(key)
        assert old is None or old['text'] == text, ('Existing conflicting AC', label, key)
        value = client.request('PUT' if old else 'POST', PREFIX+
            (f"/acceptance-criteria/{old['id']}" if old else '/acceptance-criteria'),
            dict(featureId=FEATURE, acKey=key, text=text))
        acs[key] = value
    doc = feature.get('documentation') or ''
    marker = '## Швидке наповнення total партії — CPMA-6644'
    section = marker+'\n\n'+(ROOT/'docs/REQ-RELOCATION-BATCH-QUICK-FILL.md').read_text(encoding='utf-8')
    if marker not in doc: doc = doc.rstrip()+'\n\n'+section
    else: assert section in doc
    client.request('PUT', PREFIX+'/features/'+FEATURE, dict(documentation=doc))
    checked = []
    for relative, rows in CLASSES.items():
        code_path = 'src/test/java/com/erp/tests/'+relative
        code = (ROOT/code_path).read_text(encoding='utf-8')
        for tid, ac, method, title in rows:
            assert tid in code and 'void '+method+'(' in code
            current = client.get_optional(PREFIX+'/test-cases/'+tid)
            assert current is None or current['featureId'] == FEATURE
            ui = '/ui/' in code_path
            data = dict(testId=tid, featureId=FEATURE, acceptanceCriterionId=acs[ac]['id'], acKey=ac,
                title=title, description=code_path+'#'+method+'; docs/REQ-RELOCATION-BATCH-QUICK-FILL.md',
                preconditions='ERP dev; власні root/sender/recipient/control/supplier, ресурси та партії власного виробництва 100, 12.5, 3.25; підготовка ADMIN.',
                expectedResult=ACS[ac], status='ACTIVE', priority='HIGH', severity='MAJOR', testType='UI' if ui else 'FUNCTIONAL',
                automation=True, uiAutomationIds=[tid] if ui else [], apiAutomationIds=[] if ui else [tid],
                tags='relocation,batch,quick-fill,CPMA-6644,automated',
                steps=[dict(stepOrder=1, actionText=title+' — виконати '+method+' на ізольованих даних.', expectedText=ACS[ac]),
                       dict(stepOrder=2, actionText='Перевірити точні кількості, UUID, повторний GET і контрольні залишки; cleanup та GET архівації.',
                            expectedText='Сусідні сутності незмінні; власні залишки очищено, локації архівовані.')])
            client.request('PUT' if current else 'POST', PREFIX+'/test-cases/'+tid if current else PREFIX+'/test-cases', data)
            actual = client.request('GET', PREFIX+'/test-cases/'+tid)
            for key in ['title','description','expectedResult','automation','uiAutomationIds','apiAutomationIds','steps']:
                assert actual[key] == data[key], (label,tid,key)
            assert actual['acId'] == ac and actual['featureId'] == FEATURE
            checked.append(actual)
    readback = client.request('GET', PREFIX+'/features/'+FEATURE)
    assert readback['documentation'] == doc
    assert {a['acId']:a['text'] for a in readback['acceptanceCriteria'] if a['acId'] in ACS} == ACS
    assert {a['acId']:a['text'] for a in feature['acceptanceCriteria'] if a['acId'] not in ACS} == {
        a['acId']:a['text'] for a in readback['acceptanceCriteria'] if a['acId'] not in ACS}
    save(label+'-contract-readback', dict(endpoint=client.base_url, feature=readback, cases=checked, verified=True))
    print(label,'contract verified',len(checked),flush=True)

def results(run_dir):
    root = ET.parse(run_dir/'surefire-reports/testng-results.xml').getroot()
    mapping = {method:tid for rows in CLASSES.values() for tid,ac,method,title in rows}
    configs = [dict(method=n.get('name'), status=n.get('status'), message=(n.findtext('exception/message') or '').strip()[:5000])
        for n in root.findall('.//test-method') if n.get('is-config') == 'true' and n.get('status') != 'PASS']
    rows=[]
    for n in root.findall('.//test-method'):
        if n.get('is-config') == 'true' or n.get('name') not in mapping: continue
        error=(n.findtext('exception/message') or '').strip()
        if n.get('status') == 'SKIP' and configs: error+='\nConfiguration failures: '+json.dumps(configs,ensure_ascii=False)
        rows.append(dict(testCaseId=mapping[n.get('name')], status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')],
            durationMs=int(n.get('duration-ms','0')),executedAt=n.get('started-at')[:19], errorMessage=error[:7000] or None))
    assert rows and len({r['testCaseId'] for r in rows}) == len(rows)
    body=dict(remoteRunId=run_dir.name, environment='dev', suite='relocations',
        runName='Видача: швидке наповнення total партії — '+run_dir.name, results=rows)
    save(run_dir.name+'-actual-results',dict(payload=body,configurationFailures=configs,
        cleanup=[dict(method=n.get('name'),status=n.get('status')) for n in root.findall('.//test-method')
                 if n.get('is-config') == 'true' and n.get('name') == 'cleanupQuickFill']))
    return body


def sync_concurrency(label, client):
    """Refine only AC-14 and its existing cases for the explicitly requested defect retest."""
    feature = client.request('GET', PREFIX+'/features/'+FEATURE)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-14')
    cases = [client.request('GET', PREFIX+'/test-cases/'+tid) for tid in
             ['TC-REL-QF-API-001', 'TC-REL-QF-API-002']]
    if not (AUDIT/(label+'-concurrency-before.md')).exists():
        save(label+'-concurrency-before', dict(endpoint=client.base_url, feature=feature, cases=cases))
    expected = ('Два користувачі з правом видачі у незалежних сесіях одночасно надсилають максимум '
                'тієї самої партії: одна видача успішна, друга отримує контрольовану бізнес-помилку '
                'про недостатній або змінений залишок без HTTP 500. Партія списується один раз; '
                'контрольні партії незмінні. Сумісні конкурентні видачі у межах залишку зберігаються '
                'без втрати змін, змішування партій чи часткового запису.')
    client.request('PUT', PREFIX+f"/acceptance-criteria/{ac['id']}", dict(text=expected))
    marker = '## Конкурентна видача максимуму — контракт ретесту'
    documentation = feature.get('documentation') or ''
    section = marker+'\n\n'+expected+'\n\nTC-REL-QF-API-001 та TC-REL-QF-API-002; '+str(AUDIT/'report.md')+'.\n'
    if marker in documentation:
        start = documentation.index(marker)
        end = documentation.find('\n## ', start+len(marker))
        documentation = documentation[:start]+section+(documentation[end:] if end != -1 else '')
    else:
        documentation = documentation.rstrip()+'\n\n'+section
    client.request('PUT', PREFIX+'/features/'+FEATURE, dict(documentation=documentation))
    for case in cases:
        assert case['featureId'] == FEATURE and case['acId'] == 'AC-14'
        tid = case['testId']
        conflict = tid.endswith('001')
        outcome = ('Одна відповідь HTTP 200, друга 400/409/412 зі змістовною бізнес-помилкою '
                   'про залишок, без Something went wrong. Партія 100 списана рівно один раз; '
                   'партії 12.5 і 3.25 незмінні.' if conflict else
                   'Обидві відповіді HTTP 200; два GET підтверджують точні UUID та кількості 2.5 і 3.25. '
                   'Партія 12.5 зменшена рівно на 5.75, інші партії незмінні.')
        data = dict(title=case['title'], automation=True, apiAutomationIds=[tid],
                    preconditions='ERP dev; власні root/sender/recipient/control/supplier; партії 100, 12.5, 3.25. '
                    'Підготовка ADMIN; два різні створені користувачі мають право видачі на власних sender/recipient; '
                    'незалежні сесії прогріті до barrier.', expectedResult=outcome,
                    steps=[dict(stepOrder=1, actionText='Зі спільного snapshot сформувати два payload з однаковим batchUuid: '+
                                ('100 і 100.' if conflict else '2.5 і 3.25 з партії 12.5.'), expectedText='Повний клієнтський payload.'),
                           dict(stepOrder=2, actionText='Одночасно POST /server/api/v1/relocations/send?generateInvoice=false '
                                'через CyclicBarrier двома незалежними користувачами; зафіксувати перекриття.', expectedText=outcome),
                           dict(stepOrder=3, actionText='Повторний GET успішних видач, партій та контрольних залишків; '
                                'cleanup усіх прийнятих видач і GET архівації власних локацій.', expectedText='Точний облік; ізоляція; cleanup без помилок.')])
        client.request('PUT', PREFIX+'/test-cases/'+tid, data)
        actual = client.request('GET', PREFIX+'/test-cases/'+tid)
        for key, value in data.items():
            assert actual[key] == value, (label, tid, key)
    actual = client.request('GET', PREFIX+'/features/'+FEATURE)
    assert actual['documentation'] == documentation
    assert next(a for a in actual['acceptanceCriteria'] if a['acId']=='AC-14')['text'] == expected
    assert {a['acId']:a['text'] for a in feature['acceptanceCriteria'] if a['acId']!='AC-14'} == {
        a['acId']:a['text'] for a in actual['acceptanceCriteria'] if a['acId']!='AC-14'}
    save(label+'-concurrency-readback', dict(endpoint=client.base_url, feature=actual,
         cases=[client.request('GET', PREFIX+'/test-cases/'+c['testId']) for c in cases], verified=True))
    print(label, 'concurrency contract verified', flush=True)


def finalize_concurrency(label, client):
    feature = client.request('GET', PREFIX+'/features/'+FEATURE)
    cases = [client.request('GET', PREFIX+'/test-cases/'+tid) for tid in
             ['TC-REL-QF-API-001', 'TC-REL-QF-API-002', 'TC-REL-QF-API-003']]
    assert all(c['executionStatus']=='PASS' for c in cases)
    runs = []
    for suffix in ['r1','r3']:
        saved = AUDIT/(label+'-relocation-max-concurrency-dev-'+suffix+'-run-readback.md')
        original = json.loads(saved.read_text(encoding='utf-8').split('```json\n',1)[1].rsplit('```',1)[0])
        run = client.request('GET', PREFIX+f"/test-runs/{original['run']['id']}")
        assert {i['testId']:i['status'] for i in run['items']} == {
            i['testId']:i['status'] for i in original['run']['items']}
        runs.append(dict(id=run['id'], url=client.base_url+f"/test-runs/{run['id']}"))
    marker = '## Ретест CPMA-6677 — 17.12.2026'
    section = marker+'\n\n'+(
        'ERP dev. Новий ретест двома незалежними користувачами: HTTP 200 + HTTP 400 з бізнес-повідомленням '
        'про недостатній залишок; HTTP 500 не відтворено. Одноразове списання 100 і незмінність партій '
        '12.5 та 3.25 підтверджені GET. Сумісні конкурентні видачі та права на власні локації PASS. '
        'Останній результат кожного з трьох API-кейсів: 3 PASS / 0 FAIL / 0 SKIP за двома окремими '
        'прогонами. Перший прогін містить 1 FAIL через помилку нового тестового шаблону: «залишк» '
        'не розпізнавав слово «залишок»; після виправлення цільовий повтор PASS. Історичні результати '
        'збережено; це не новий сукупний прогін. Обидва tracked cleanup PASS, configuration failures 0. '
        'Framework 193 PASS; RegressionSuiteCompletenessTest PASS. Історичний дефект 500 із попереднього '
        'прогону не описує поточний результат. UI-кліки «макс», екіпажі/точки та повна ERP-регресія '
        'цим ретестом не виконувалися. Докази: '+str(AUDIT/'report.md')+'.\n\n'
        +'Прогони: '+', '.join('['+str(r['id'])+']('+r['url']+')' for r in runs)+'.\n')
    doc = feature.get('documentation') or ''
    if marker in doc:
        start=doc.index(marker);end=doc.find('\n## ',start+len(marker))
        doc=doc[:start]+section+(doc[end:] if end!=-1 else '')
    else: doc=doc.rstrip()+'\n\n'+section
    client.request('PUT', PREFIX+'/features/'+FEATURE, dict(documentation=doc))
    actual=client.request('GET', PREFIX+'/features/'+FEATURE)
    assert actual['documentation']==doc
    assert actual['acceptanceCriteria']==feature['acceptanceCriteria']
    save(label+'-concurrency-final-readback', dict(endpoint=client.base_url,feature=actual,cases=cases,runs=runs,verified=True))
    print(label,'concurrency final states verified',flush=True)

def finalize(label, client):
    feature=client.request('GET',PREFIX+'/features/'+FEATURE)
    assert {a['acId']:a['text'] for a in feature['acceptanceCriteria'] if a['acId'] in ACS} == ACS
    cases=[]
    for rows in CLASSES.values():
        for tid,ac,method,title in rows:
            case=client.request('GET',PREFIX+'/test-cases/'+tid)
            expected='FAIL' if tid=='TC-REL-QF-API-001' else 'PASS'
            assert case['executionStatus']==expected,(label,tid,case['executionStatus'])
            assert case['automation'] and case['acId']==ac and case['featureId']==FEATURE
            cases.append(case)
    runs=[]
    for suffix in ['r2','r3','r4']:
        saved=json.loads((AUDIT/(label+'-relocation-quick-fill-dev-'+suffix+'-run-readback.md')).read_text(encoding='utf-8').split('```json\n',1)[1].rsplit('```',1)[0])
        run=saved['run'];runs.append(dict(id=run['id'],url=client.base_url+'/test-runs/'+str(run['id'])))
    marker='## Перевірка CPMA-6644 — 17.12.2026'
    section=marker+'\n\n'+(
        'ERP dev. Актуальний підсумок семи кейсів за окремими прогонами: 6 PASS / 1 FAIL / 0 SKIP; '
        'новий сукупний прогін не створювався. AC-10–AC-13 підтверджені; AC-14 має FAIL: конкурентна видача '
        'максимуму повертає HTTP 500 замість контрольованої відмови. GET підтвердив одноразове списання та незмінність інших партій. '
        'Перші UI-помилки були помилками тестових передумов і очікувача відповіді; цільовий ретест збереження PASS. '
        'Cleanup останнього ретесту PASS. Невідстежену видачу 33702 попереднього UI-запуску завершено окремим recovery; '
        'усі 5 його локацій архівовані, 2 ресурси неактивні, залишки нульові, перевірено GET. '
        'Історичний configuration failure попереднього запуску збережено. Framework: 193 PASS. '
        'Окремі маршрути екіпажу/точки не виконувалися. Докази: docs/audits/2026-12-17/relocation-batch-quick-fill-r1/report.md.\n\n'
        +'Прогони: '+', '.join('['+str(r['id'])+']('+r['url']+')' for r in runs)+'.\n')
    doc=feature.get('documentation') or ''
    if marker in doc:doc=doc[:doc.index(marker)].rstrip()
    doc=doc.rstrip()+'\n\n'+section
    client.request('PUT',PREFIX+'/features/'+FEATURE,dict(documentation=doc))
    actual=client.request('GET',PREFIX+'/features/'+FEATURE)
    assert actual['documentation']==doc
    assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']} == {a['acId']:a['text'] for a in actual['acceptanceCriteria']}
    save(label+'-final-readback',dict(endpoint=client.base_url,feature=actual,cases=cases,runs=runs,verified=True))
    print(label,'final states verified: 6 PASS / 1 FAIL',flush=True)

def main():
    global AUDIT
    p=argparse.ArgumentParser();p.add_argument('--sync',action='store_true');p.add_argument('--run-dir',type=Path);p.add_argument('--finalize',action='store_true')
    p.add_argument('--concurrency-retest',action='store_true');p.add_argument('--retest-summary',action='store_true');p.add_argument('--audit-dir',type=Path);a=p.parse_args()
    if a.audit_dir: AUDIT=a.audit_dir
    config=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    payload=results(a.run_dir) if a.run_dir else None
    def execute(spec):
        label,server,url=spec;client=TcmClient(url,config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
        try:
            if a.sync:sync(label,client)
            if a.concurrency_retest:sync_concurrency(label,client)
            if payload:
                actual=publish(client,payload,FEATURE);save(label+'-'+a.run_dir.name+'-run-readback',actual)
                print(label,'run verified',actual['run']['id'],flush=True)
            if a.finalize:finalize(label,client)
            if a.retest_summary:finalize_concurrency(label,client)
        except Exception as e:
            save(label+'-blocked',dict(endpoint=url,error=str(e)));raise
    with ThreadPoolExecutor(max_workers=2) as pool:
        list(pool.map(execute,[('production','tcm-ai-prod','http://tcm.local'),('stage','tcm-ai','http://localhost:18100')]))

if __name__ == '__main__':main()
