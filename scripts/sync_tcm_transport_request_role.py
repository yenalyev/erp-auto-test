"""Maintain named keeper user-role AC/cases and publish actual dev executions."""
import argparse
import json
import re
import shutil
import socket
import sys
import xml.etree.ElementTree as ET
from concurrent.futures import ThreadPoolExecutor
from functools import lru_cache
from pathlib import Path
from sync_tcm_product_weight import client
from sync_tcm_location_region_archive import publish

sys.stdout.reconfigure(encoding='utf-8')
socket.getaddrinfo = lru_cache(maxsize=32)(socket.getaddrinfo)
ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/transport-request-user-role-r1'
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-LOG-TR'
SOURCE = 'src/test/java/com/erp/tests/ui/TransportRequestRoleTest.java'
SPECS = [
 ('001','AC-21','namedRoleCreatesRequestViaApi','Названа роль комірника дозволяє створення через API',
  'Призначити саме Комірник: заявки на транспорт без прямого permission grant; POST повного валідного payload та GET створеної заявки.',
  '200; GET містить автора-комірника, NEW, from/to і вантаж; інші заявки, залишки та переміщення незмінні.'),
 ('002','AC-22','keeperWithoutRoleCannotCreateViaApi','Без ролі валідний POST заявки відхилено',
  'Ідентичний комірник на тій самій RELOCATIONS локації, без транспортної ролі або альтернативного create grant; надіслати той самий повний payload.',
  '403; жодної нової/зміненої заявки, залишки та переміщення незмінні.'),
 ('003','AC-23','revocationAndRestorationControlApiCreation','Відкликання та повернення користувацької ролі контролюють API',
  'Створити заявку і зберегти payload; відкликати лише названу роль; replay POST у тій самій API-сесії; повернути роль і повторити POST. Контрольний комірник без ролі.',
  'З роллю 200, після відкликання 403 без змін, після повернення 200; контрольний користувач далі отримує403.'),
 ('004','AC-21','namedRoleCreatesRequestThroughUi','Комірник із роллю надсилає заявку через реальний UI',
  'Sidebar→Мої заявки→Створити; вибрати власні from/to, дату/час, ресурс/600шт, submit; повторний GET та ізоляція.',
  'Заявка збережена, автор-комірник, NEW, правильні маршрут/вантаж; сусідні заявки та залишки незмінні.'),
 ('005','AC-22','keeperWithoutRoleCannotOpenCreateUi','Без ролі UI і прямий URL не дозволяють створення',
  'Відкрити робочий простір комірника без ролі, перевірити меню; перейти прямим URL створення; API replay валідного payload.',
  'Транспортного пункту й активного submit немає; API403, нових заявок і змін немає.'),
 ('006','AC-23','revokedRoleCannotSubmitAlreadyOpenedForm','Відкликання ролі блокує submit уже відкритої форми',
  'Із роллю заповнити реальну валідну форму; ADMIN відкликає лише роль; натиснути submit, перевірити403/помилку, reload. У finally повернути роль.',
  'POST403, UI показує помилку, жодної нової заявки або побічних змін; після reload транспортний пункт приховано.')
]


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def sync(c, env):
    feature = c.request('GET', PREFIX + '/features/' + FEATURE)
    existing = c.request('GET', PREFIX + '/test-cases?featureId=' + FEATURE + '&limit=100')
    before = {suffix: c.get_optional(PREFIX + '/test-cases/TC-TR-ROLE-UI-' + suffix) for suffix, *_ in SPECS}
    save(env + '-before', dict(endpoint=c.base_url, feature=feature, cases=before, search=existing))
    doc = (ROOT / 'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    criteria = {key: text for key, text in re.findall(r'^\| (AC-2[123]) \| (.+) \|$', doc, re.M)}
    assert len(criteria) == 3
    for key, text in criteria.items():
        old = next((a for a in feature['acceptanceCriteria'] if a['acId'] == key), None)
        if old:
            c.request('PUT', PREFIX + '/acceptance-criteria/' + str(old['id']), dict(text=text))
        else:
            c.request('POST', PREFIX + '/acceptance-criteria', dict(featureId=FEATURE, acKey=key, text=text))
    section = '\n\n## Роль користувача «Комірник: заявки на транспорт» (уточнено 18.12.2026)\n\n' + '\n'.join(f'- **{key}:** {text}' for key, text in criteria.items())
    section += '\n\nУточнення користувача замінює попередній scope ролі локації. Історичні прогони 772/774 та444/445 не підтверджують результати нового контракту. Suite transport-request-role; ' + SOURCE + '; стабільні TC-TR-ROLE-UI-001…006. Прямі create grants не використовуються.\n'
    current = feature.get('documentation') or ''
    marker = '\n\n## Роль користувача «Комірник: заявки на транспорт» (уточнено 18.12.2026)'
    documentation = current.split('\n\n## Окрема роль локації «Замовлення транспорту» (18.12.2026)', 1)[0].split(marker, 1)[0] + section
    c.request('PUT', PREFIX + '/features/' + FEATURE, dict(documentation=documentation))
    source = (ROOT / SOURCE).read_text(encoding='utf-8')
    cases = []
    for suffix, ac, method, title, action, expected in SPECS:
        tid = 'TC-TR-ROLE-UI-' + suffix
        assert '@TestCaseId("' + tid + '")' in source and 'void ' + method + '(' in source
        body = dict(featureId=FEATURE, acKey=ac, testId=tid, title=title,
            description=action + '\nCode: ' + SOURCE + '#' + method + '; suite=transport-request-role',
            preconditions='ERP dev. Два окремі комірники на однаковій динамічній локації RELOCATIONS. Одному призначено роль Комірник: заявки на транспорт. Прямі create grants та альтернативні дозволи створення відсутні.',
            testData='Власні transport-* from/to/control/external, ресурс та користувачі. Cleanup: terminal cancel заявок, zero stock, деактивація ресурсу/користувачів, архівація локацій; repeated GET.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI', automation=True,
            tags='transport,user-role,keeper,dev,automated', apiAutomationIds=[], uiAutomationIds=[tid],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
        path = PREFIX + '/test-cases/' + tid
        c.request('PUT' if before[suffix] else 'POST', path if before[suffix] else PREFIX + '/test-cases', body)
        actual = c.request('GET', path)
        for key in ('title', 'description', 'expectedResult', 'automation', 'uiAutomationIds', 'preconditions', 'testData'):
            assert actual[key] == body[key], (tid, key)
        assert actual['featureId'] == FEATURE and actual['acId'] == ac
        cases.append(actual)
    actual = c.request('GET', PREFIX + '/features/' + FEATURE)
    assert actual['documentation'] == documentation
    assert all(next(a for a in actual['acceptanceCriteria'] if a['acId'] == key)['text'] == text for key, text in criteria.items())
    save(env + '-contract-readback', dict(endpoint=c.base_url, feature=actual, cases=cases, verified=True))
    print(env, 'contract verified', actual['id'], 'cases', len(cases), flush=True)


def collect(run_dir):
    root = ET.parse(run_dir / 'surefire-reports/testng-results.xml').getroot()
    methods = {s[2]: 'TC-TR-ROLE-UI-' + s[0] for s in SPECS}
    results = []
    configs = []
    for n in root.findall('.//test-method'):
        if n.get('is-config') == 'true':
            configs.append(dict(method=n.get('name'), status=n.get('status'), error=n.findtext('exception/message')))
        elif n.get('name') in methods:
            results.append(dict(testCaseId=methods[n.get('name')], status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[n.get('status')],
                durationMs=int(n.get('duration-ms', '0')), executedAt=n.get('started-at')[:19], errorMessage=n.findtext('exception/message')))
    assert results and len(results) == len({r['testCaseId'] for r in results})
    attachments = []

    def visit(node):
        for a in node.get('attachments', []):
            source = run_dir / 'allure-results' / a['source']
            if a.get('type') == 'image/png':
                target = AUDIT / run_dir.name / source.name
                target.parent.mkdir(parents=True, exist_ok=True); shutil.copy2(source, target)
                attachments.append(dict(name=a['name'], path=run_dir.name + '/' + source.name))
            elif a.get('name', '').startswith(('Transport role', 'LOGISTICS_', 'Cleanup ', 'Fixture identifiers')):
                attachments.append(dict(name=a['name'], content=source.read_text(encoding='utf-8')))
        for step in node.get('steps', []): visit(step)

    for path in (run_dir / 'allure-results').glob('*.json'):
        if path.name.endswith(('-result.json', '-container.json')):
            data = json.loads(path.read_text(encoding='utf-8')); visit(data)
            for node in data.get('befores', []) + data.get('afters', []): visit(node)
    payload = dict(remoteRunId=run_dir.name, suite='transport-request-role', environment='dev', runName='Комірник: заявки на транспорт — ' + run_dir.name, results=results)
    save(run_dir.name + '-evidence', dict(payload=payload, configuration=configs, attachments=attachments))
    print('Actual results', [(r['testCaseId'], r['status']) for r in results], 'config failures', [(c['method'], c['status']) for c in configs if c['status'] != 'PASS'], flush=True)
    return payload


def finalize(c, env):
    before = c.request('GET', PREFIX + '/features/' + FEATURE)
    marker = '\n\n## Роль користувача «Комірник: заявки на транспорт» (уточнено 18.12.2026)'
    local = (ROOT / 'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    assert marker in local, 'Final scope/result section missing'
    documentation = (before.get('documentation') or '').split(marker, 1)[0] + marker + local.split(marker, 1)[1]
    c.request('PUT', PREFIX + '/features/' + FEATURE, dict(documentation=documentation))
    actual = c.request('GET', PREFIX + '/features/' + FEATURE)
    assert actual['documentation'] == documentation
    criteria = dict(re.findall(r'^\| (AC-2[123]) \| (.+) \|$', local, re.M))
    assert all(next(a for a in actual['acceptanceCriteria'] if a['acId'] == key)['text'] == text for key, text in criteria.items())
    cases = [c.request('GET', PREFIX + '/test-cases/TC-TR-ROLE-UI-' + suffix) for suffix, *_ in SPECS]
    assert all(case['automation'] and case['featureId'] == FEATURE and case['testId'] in case['uiAutomationIds'] for case in cases)
    runs = []
    for path in sorted(AUDIT.glob(env + '-*-run-readback.md')):
        saved = json.loads(path.read_text(encoding='utf-8').split('```json\n', 1)[1].rsplit('```', 1)[0])
        run = c.request('GET', PREFIX + '/test-runs/' + str(saved['run']['id']))
        assert run['environment'] == 'dev'
        assert {r['testId']: r['status'] for r in run['items']} == {r['testId']: r['status'] for r in saved['run']['items']}
        runs.append(run)
    if runs:
        latest_status = {}
        for run in sorted(runs, key=lambda run: run['id']):
            latest_status.update({item['testId']: item['status'] for item in run['items']})
        assert all(case['executionStatus'] == latest_status[case['testId']] for case in cases)
    save(env + '-final-readback', dict(endpoint=c.base_url, feature=actual, cases=cases, runs=runs, verified=True))
    print(env, 'final readback verified', actual['id'], 'runs', [r['id'] for r in runs], flush=True)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync', action='store_true'); parser.add_argument('--run-dir', type=Path)
    parser.add_argument('--finalize', action='store_true')
    args = parser.parse_args(); payload = collect(args.run_dir) if args.run_dir else None

    def work(env):
        try:
            c = client(env)
            if args.sync: sync(c, env)
            if payload:
                result = publish(c, payload, FEATURE)
                save(env + '-' + args.run_dir.name + '-run-readback', dict(**result, verified=True))
                print(env, 'run verified', result['run']['id'], flush=True)
            if args.finalize: finalize(c, env)
        except Exception as exc:
            save(env + '-blocked', dict(error=str(exc))); print(env, type(exc).__name__, str(exc)[:300], flush=True)
            raise
    with ThreadPoolExecutor(2) as p: list(p.map(work, ('production', 'stage')))


if __name__ == '__main__': main()
