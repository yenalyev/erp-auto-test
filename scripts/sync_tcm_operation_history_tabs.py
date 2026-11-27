"""Prepare history-tabs payload, synchronize stage TCM and build/import actual dev results.

Production writes use tcm-ai-prod MCP. Stage endpoint is explicitly localhost:18100.
"""
from __future__ import annotations
import argparse
from datetime import datetime
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import tomllib
import xml.etree.ElementTree as ET
import urllib.request

from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_commercial_document_required_fields import verify_case

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-OPER-HIST-TABS'
PARENT = 'REQ-OPER-HIST'
AUDIT = ROOT / 'docs/audits/2026-10-28'


def payload():
    doc = (ROOT / f'docs/{FEATURE}.md').read_text(encoding='utf-8')
    criteria = [dict(projectId=1, featureId=FEATURE, acKey=key, text=text)
                for key, text in re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', doc, re.M)]
    cases = []
    for test_id, title, ac, body in re.findall(
            r'^### (TC-HIST-TABS-UI-\d+) — (.+?) \[(AC-\d+)\]\n(.*?)(?=^### |^## |\Z)', doc, re.M | re.S):
        cls, method = re.search(r'Автотест: `(\w+)#(\w+)`', body).groups()
        source = (ROOT / f'src/test/java/com/erp/tests/ui/{cls}.java').read_text(encoding='utf-8')
        assert f'@TestCaseId("{test_id}")' in source and f'void {method}(' in source
        expected = re.search(r'^Очікування: (.+)$', body, re.M).group(1)
        actions = re.findall(r'^\d+\. (.+)$', body, re.M)
        cases.append(dict(projectId=1, featureId=FEATURE, acKey=ac, testId=test_id, title=title,
            description=f'{cls}#{method}; suite='+('operation-history-export' if test_id.endswith(('-021', '-022', '-023')) else 'operation-history-tabs')+f'; docs/{FEATURE}.md.\n'+body.strip(),
            preconditions=('ERP dev; Chrome; реальні JSON API, видима таблиця й Excel Download без mocks. Ізольований користувач SUBTREE P без ADMIN, effective permissions P/A/B/D=true, C=false.' if test_id.endswith('-022') else ('ERP dev; Chrome; реальні API, UI Download та XLSX без mocks. Ізольований користувач LOCATION P, потім SUBTREE P; isAdmin=false, effective permissions перевірено. JDBC/SSH не потрібні.' if test_id.endswith('-021') else 'ERP dev; Chrome; реальні сесії й Access API, без mocks. ADMIN створює лише власні дані; тести 009–020 використовують ізольовані actors або керівника A+B згідно кроків. JDBC/SSH не потрібні.')),
            testData=('Власна P із дозволеним ресурсом 7 одиниць, дочірні A/B і стороння C із різними ресурсами по 3. Два LOCATION XLSX (API/UI) та SUBTREE API XLSX для A+B. Cleanup користувача, грантів, отримань, ресурсів і 4 локацій з readback.' if test_id.endswith('-021') else ('Власна P з дочірніми A/B і стороння C з різними ресурсами по 3 та обладнанням. C — негативний контроль. Реальні LOCATION/SUBTREE/ALL grants, без зміни існуючих користувачів. Cleanup користувачів, грантів, отримань, складських рядків, ресурсів і локацій з readback.'
                      if 'Access' in cls else 'Власна STORAGE, два унікальні ресурси по 3 одиниці, окремі отримання та обладнання від постачальника для 002–006; порожня STORAGE для 007. Cleanup: delete отримань, inventory row removal, deactivate ресурсів, archive власної STORAGE. Для 001/008 дані не створюються.')
            ),
            expectedResult=expected, status='ACTIVE', priority='CRITICAL' if test_id.endswith('-020') else 'HIGH',
            severity='CRITICAL' if test_id.endswith('-020') else 'MAJOR', testType='UI',
            tags='history,tabs,resources,equipment,automated,dev'+(',rbac,known-defect' if test_id.endswith('-020') else ''), apiAutomationIds=[], uiAutomationIds=[test_id],
            steps=[dict(stepOrder=i, actionText=action, expectedText=expected)
                   for i, action in enumerate(actions, 1)]))
    assert len(criteria) == 16 and len(cases) == 28
    location_case = next(case for case in cases if case['testId'].endswith('-020'))
    location_case['description'] = location_case['description'].replace('suite=operation-history-tabs', 'suite=operation-history-resource-export')
    location_case['preconditions'] = 'ERP dev; Chrome; реальні API та UI, без mocks. Окремий користувач без ролей має рівно п’ять LOCATION-грантів лише на P.'
    location_case['testData'] = 'Окремі динамічні P/A/B/C, незалежні від інших методів. A/B/C: різні ресурси по 3. P спочатку порожня, потім власне отримання 7. Cleanup з GET readback.'
    location_case['tags'] = 'history,tabs,resources,equipment,automated,dev,rbac,regression,location'
    next(case for case in cases if case['testId'].endswith('-022'))['testData'] = 'Власні P=7, діти A/B=3+3, онук D під A=11, стороння C=3. SUBTREE P. Три XLSX: явно перелічені P+A+B+D (контроль), storage=P через API, storage=P через UI. Cleanup 5 локацій, ресурсів, отримань, користувачів і грантів із readback.'
    next(case for case in cases if case['testId'].endswith('-022'))['description'] += (
        '\nРесурсний набір: operation-history-resource-export (019/021/022). Перевірити кожне із чотирьох effective permissions на P/A/B/D та відсутність на C. Спільний Allure JSON порівняння збережено перед assert.')
    equipment_case = next(case for case in cases if case['testId'].endswith('-023'))
    equipment_case['preconditions'] = 'ERP dev; Chrome; реальні API, таблиця та equipment/resource XLSX. SUBTREE P без ADMIN; P/A/B/D=true, C=false. Новий контракт Excel обладнання від 28.10.2026.'
    equipment_case['testData'] = 'П’ять власних локацій P/A/B/D/C. По одній ADDED обладнання; ресурсні отримання — негативні контроли. API та UI XLSX із сімома полями. Cleanup користувачів, грантів, отримань, ресурсів та локацій із readback.'
    for case in cases:
        if int(case['testId'].rsplit('-', 1)[1]) >= 24:
            case['preconditions'] = 'ERP dev; Chrome; ADMIN готує лише динамічні локації. Ізольований користувач без ADMIN із LOCATION P; реальні API та UI. Тільки 026 використовує контрольований HTTP503 для UI fault injection.'
            case['testData'] = 'Власна ієрархія P/A/B/D і стороння C; у 028 окрема fixture й переміщення A→C/C→A. Cleanup власних даних із GET readback. Тестові локації й користувачів створює фікстура.'
            case['description'] = case['description'].replace('suite=operation-history-tabs', 'suite=operation-history-equipment-export')
    assert all(isinstance(case['testData'], str) for case in cases)
    return dict(feature=dict(projectId=1, featureId=FEATURE, parentFeatureId=PARENT, module='OPER-HIST',
        title='Історія операцій — таби «Ресурси», «Обладнання»', priority='HIGH',
        description='Окремі таби історії ресурсів та обладнання: розділення таблиць і карток, перемикання, пошук, період, порожні стани та клавіатура. UX-припущення явно позначено в документації.',
        documentation=doc), criteria=criteria, cases=cases)


def stage_client():
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    return TcmClient('http://localhost:18100', cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    token = os.environ.get('TCM_AI_TOKEN') or cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']
    return TcmClient('http://localhost:18100', token)


def sync_stage():
    client, data = stage_client(), payload()
    prefix = '/api/ai/projects/1'
    assert client.request('GET', f'{prefix}/features/{PARENT}')['featureId'] == PARENT
    path = f'{prefix}/features/{FEATURE}'
    current = client.get_optional(path)
    if current is None or any(current.get(key) != data['feature'][key]
                              for key in ('title', 'description', 'documentation', 'parentFeatureId', 'priority')):
        client.request('PUT' if current else 'POST', path if current else f'{prefix}/features', data['feature'])
    feature = client.request('GET', path)
    for criterion in data['criteria']:
        current = next((a for a in feature['acceptanceCriteria'] if a['acId'] == criterion['acKey']), None)
        if current is None or current['text'] != criterion['text']:
            client.request('PUT' if current else 'POST', f"{prefix}/acceptance-criteria/{current['id']}" if current
                           else f'{prefix}/acceptance-criteria', criterion)
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    for case in data['cases']:
        path_case = f"{prefix}/test-cases/{case['testId']}"
        current = client.get_optional(path_case)
        try:
            assert current is not None
            verify_case(current, case)
        except AssertionError:
            client.request('PUT' if current else 'POST', path_case if current else f'{prefix}/test-cases',
                           dict(case, acceptanceCriterionId=acs[case['acKey']]['id']))
            verify_case(client.request('GET', path_case), case)
    feature = client.request('GET', path)
    assert feature['documentation'] == data['feature']['documentation']
    assert feature['parentFeatureId'] == PARENT
    for criterion in data['criteria']:
        assert acs[criterion['acKey']]['text'] == criterion['text']
    return dict(baseUrl=client.base_url, featureId=FEATURE, featureDbId=feature['id'], criteriaVerified=len(data['criteria']),
        casesVerified=len(data['cases']), automationLinksVerified=len(data['cases']),
        documentationSha256=hashlib.sha256(feature['documentation'].encode()).hexdigest(), result='SUCCESS')


def results(run_dir: Path, test_ids=None, cleanup_recovery: Path | None = None):
    data = payload()
    if test_ids:
        data['cases'] = [c for c in data['cases'] if c['testId'] in test_ids]
        assert {c['testId'] for c in data['cases']} == set(test_ids), 'Unknown test IDs'
    root = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    configuration_failures = [dict(method=n.get('name'), error=(n.findtext('exception/message') or '').strip())
                              for n in root.findall('.//test-method')
                              if n.get('is-config') == 'true' and n.get('status') == 'FAIL']
    if configuration_failures:
        assert cleanup_recovery, 'Failed lifecycle/cleanup must be resolved before publication'
        recovery = json.loads(cleanup_recovery.read_text(encoding='utf-8'))
        assert recovery['result'] == 'SUCCESS' and recovery['environment'] == 'dev'
        manifest = json.loads((ROOT / recovery['sourceManifest']).read_text(encoding='utf-8'))
        assert Path(manifest['sourceBuild']).resolve() == run_dir.resolve(), 'Recovery must belong to this exact run'
        assert {x['method'] for x in configuration_failures} == {'cleanupAccessData'}, 'Only verified artifact cleanup can be recovered'
        for kind, field in (('storage', 'storages'), ('resource', 'resources'), ('equipment', 'equipment'), ('user', 'users')):
            checks = [x for x in recovery['checks'] if x['kind'] == kind]
            assert {str(x['id']) for x in checks} == {str(x['id']) for x in manifest[field]}, (kind, 'Every created ID must be verified')
            for check in checks:
                if kind in ('storage', 'resource'):
                    assert check['active'] is False
                elif kind == 'user':
                    assert check['enabled'] is False and check['grants'] == 0
                else:
                    assert check.get('deleted') is True or check.get('status') == 'RETIRED'
    records = []
    for case in data['cases']:
        method = re.search(r'OperationHistoryTabs(?:Access)?UiTest#(\w+)', case['description']).group(1)
        nodes = [n for n in root.findall('.//test-method') if n.get('name') == method and n.get('is-config') != 'true']
        assert len(nodes) == 1, (method, len(nodes))
        n = nodes[0]
        status = {'PASS':'PASS', 'FAIL':'FAIL', 'SKIP':'SKIPPED'}[n.get('status')]
        message = (n.findtext('exception/message') or '').strip()
        if case['testId'].endswith('-020') and 'LOCATION parent must not expose child resource' in message:
            message = ('LOCATION grant on parent P leaks ungranted child resources A/B in API and UI. '
                       'Effective permissions on A/B are false; direct child resource request returns 403.\n' + message[:1700])
        if case['testId'].endswith('-022') and 'SUBTREE parent API XLSX must match' in message:
            message = ('SUBTREE parent Excel differs from the validated JSON/UI snapshot and explicit-descendants export. '
                       'See saved parent API/UI XLSX and control workbook for missing descendant operations.\n' + message[:1700])
        records.append(dict(testCaseId=case['testId'], status=status, durationMs=int(n.get('duration-ms')),
            # TestNG records JVM-local time with an EET/EEST suffix; TCM expects local ISO without offset.
            executedAt=datetime.fromisoformat(n.get('started-at')[:19]).isoformat(timespec='seconds'),
            errorMessage=message[:2500] if message else None))
    remote = run_dir.name
    target = AUDIT / f'{remote}-testng.xml'
    shutil.copyfile(run_dir / 'surefire-reports/testng-results.xml', target)
    evidence = AUDIT / f'{remote}-evidence'
    evidence.mkdir(exist_ok=True)
    screenshot_index = []
    for file in (run_dir / 'allure-results').glob('*-result.json'):
        allure_case = json.loads(file.read_text(encoding='utf-8'))
        if not allure_case.get('name', '').startswith('[TC-HIST-TABS-UI-'):
            continue
        screenshot_index.extend(dict(test=allure_case['name'], name=a['name'],
                                     path=str(evidence/a['source']))
                                for a in allure_case.get('attachments', []) if a.get('type') == 'image/png')
    for file in (run_dir / 'allure-results').glob('*-attachment.png'):
        shutil.copyfile(file, evidence/file.name)
    counts = {s: sum(r['status'] == s for r in records) for s in ('PASS', 'FAIL', 'SKIPPED')}
    suite = ('operation-history-equipment-export' if test_ids and any(int(i.rsplit('-', 1)[1]) >= 24 for i in test_ids)
             else 'operation-history-export' if test_ids and set(test_ids).issubset({'TC-HIST-TABS-UI-021', 'TC-HIST-TABS-UI-022', 'TC-HIST-TABS-UI-023'}) else 'operation-history-tabs')
    if root.find("./suite[@name='Resource history Excel scope']") is not None:
        suite = 'operation-history-resource-export'
    return dict(featureId=FEATURE, runDirectory=str(run_dir), counts=counts, results=records,
        configurationFailures=configuration_failures, cleanupRecovery=str(cleanup_recovery) if cleanup_recovery else None, screenshots=screenshot_index,
        tcmImport=dict(projectId=1, remoteRunId=remote, environment='dev', runName='Історія операцій — Excel scope — dev' if suite == 'operation-history-export' else 'Історія операцій — таби — dev',
                       suite=suite, results=records))


def import_stage(path: Path):
    client = stage_client()
    feature = client.request('GET', f'/api/ai/projects/1/features/{FEATURE}')
    body = json.loads(path.read_text(encoding='utf-8'))['tcmImport']
    scope = ({'acId': next(a['id'] for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-10')}
             if {r['testCaseId'] for r in body['results']} == {'TC-HIST-TABS-UI-021'} else {'featureId': feature['id']})
    body = dict(body, **scope)
    try:
        imported = client.request('POST', '/api/ai/projects/1/test-runs/import', body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, sep, value = line.partition('=')
            if sep and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('\"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token':token, 'Content-Type':'application/json; charset=utf-8'}
        headers = {'X-TCM-Api-Token': os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN'],
                   'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{feature['id']}", headers=headers)
        with urllib.request.urlopen(request, timeout=90) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in body['results']}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(f'{client.base_url}/api/autotest/runs', method='POST',
            data=json.dumps(body, ensure_ascii=False).encode('utf-8'), headers=headers)
        with urllib.request.urlopen(request, timeout=90) as response:
            imported = json.load(response)
    assert imported['matched'] == len(body['results']) and not imported['unmatched'] and not imported['outOfScope']
    run = client.request('GET', f"/api/ai/projects/1/test-runs/{imported['runId']}")
    assert run['environment'] == 'dev' and run['status'] == 'COMPLETED'
    assert {i['testId']:i['status'] for i in run['items']} == {i['testCaseId']:i['status'] for i in body['results']}
    return dict(baseUrl=client.base_url, importResponse=imported, run=run, result='SUCCESS')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--payload', type=Path)
    parser.add_argument('--sync-stage', action='store_true')
    parser.add_argument('--results', type=Path)
    parser.add_argument('--test-id', action='append', help='Publish only these actually executed test IDs; repeat for multiple IDs')
    parser.add_argument('--cleanup-recovery', type=Path, help='Verified exact-run cleanup readback; original FAIL/configuration records remain unchanged')
    parser.add_argument('--import-stage', type=Path)
    parser.add_argument('--report', type=Path)
    args = parser.parse_args()
    output = payload() if args.payload else sync_stage() if args.sync_stage else results(args.results, args.test_id, args.cleanup_recovery) if args.results else import_stage(args.import_stage)
    destination = args.payload or args.report
    if destination:
        destination.parent.mkdir(parents=True, exist_ok=True)
        destination.write_text(json.dumps(output, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    print(json.dumps({k:v for k,v in output.items() if k in ('baseUrl','featureDbId','counts','result')}))
