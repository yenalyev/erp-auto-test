"""Preserve actual TestNG/Allure evidence; inspect downloaded XLSX without changing it."""
import argparse
from decimal import Decimal
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import tomllib
import urllib.error
import urllib.request
import xml.etree.ElementTree as ET
from zipfile import ZipFile

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
RUN = ROOT/'target/resource-id-accepted-dev-20261028-r1'
ALLURE = RUN/'allure-results'
AUDIT = ROOT/'docs/audits/2026-10-28'
PREFIX = 'resource-id-accepted-20261028'
EVIDENCE = AUDIT/(PREFIX+'-evidence')
FEATURE = 'REQ-RES-EXPORT-ID'
RUN_ID = RUN.name
HEADERS = ['Ідентифікатор', 'Назва', 'Одиниця виміру', 'Категорія', 'Тип дії', 'Тип носія', 'Завод', 'Вага, гр', 'Постачальник', 'Статус']

def nodes(root):
    yield root
    for key in ('steps', 'befores', 'afters'):
        for child in root.get(key, []): yield from nodes(child)

def workbook_rows(path):
    ns = {'s':'http://schemas.openxmlformats.org/spreadsheetml/2006/main'}
    with ZipFile(path) as book:
        shared = []
        if 'xl/sharedStrings.xml' in book.namelist():
            for si in ET.fromstring(book.read('xl/sharedStrings.xml')).findall('s:si', ns):
                shared.append(''.join(si.itertext()))
        result = []
        for row in ET.fromstring(book.read('xl/worksheets/sheet1.xml')).findall('s:sheetData/s:row', ns):
            cells = ['']*10
            for c in row.findall('s:c', ns):
                col = re.match(r'[A-Z]+', c.attrib['r']).group()
                index = 0
                for letter in col: index = index*26 + ord(letter)-64
                v = c.find('s:v', ns)
                text = v.text if v is not None else ''.join(c.find('s:is', ns).itertext()) if c.find('s:is', ns) is not None else ''
                if c.get('t') == 's': text = shared[int(text)]
                if index == 1 and c.get('t') in (None, 'n') and text:
                    number = Decimal(text)
                    if number == number.to_integral_value(): text = str(int(number))
                if index > len(cells): cells.extend(['']*(index-len(cells)))
                cells[index-1] = text or ''
            result.append(cells)
        return result

def response_body(attachment):
    raw = (ALLURE/attachment['source']).read_text(encoding='utf-8')
    return json.loads(raw[raw.index('{'):])

def build():
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    result_files = [json.loads(p.read_text(encoding='utf-8')) for p in ALLURE.glob('*-result.json')]
    containers = [json.loads(p.read_text(encoding='utf-8')) for p in ALLURE.glob('*-container.json')]
    all_roots = result_files + containers
    snapshots = {}
    fixture_ids = {'API': [], 'UI': []}
    cleanups = []
    for root in all_roots:
        for node in nodes(root):
            if node.get('name') == 'Створити активний та архівований ресурс із контрольними властивостями':
                for child in nodes(node):
                    if child.get('name','').startswith('API Request: GET /api/v1/resources/{id}'):
                        for a in child.get('attachments', []):
                            if a['name'] == 'HTTP Response':
                                body = response_body(a)
                                snapshots[str(body['id'])] = body
                                layer = 'UI' if 'TC-RES-XLS-ID-UI' in root.get('name','') else 'API'
                                fixture_ids[layer].append(str(body['id']))
            if node.get('name') == 'cleanupExportResources':
                verified = []
                for child in nodes(node):
                    for a in child.get('attachments', []):
                        if a['name'].startswith('Cleanup verified resource '):
                            verified.append(int(a['name'].split()[-1]))
                cleanups.append(dict(status=node['status'], verifiedResourceIds=verified))
    assert len(snapshots) == 4, snapshots.keys()
    assert len(cleanups) == 2 and all(c['status']=='passed' and len(c['verifiedResourceIds'])==2 for c in cleanups)
    records = []
    diagnostics = {}
    for r in result_files:
        test_id = re.search(r'TC-RES-XLS-ID-(?:API|UI)-\d+', r['name']).group()
        records.append(dict(testCaseId=test_id, status={'passed':'PASS','failed':'FAIL','broken':'BLOCKED','skipped':'SKIPPED'}[r['status']],
                            durationMs=r['stop']-r['start'],
                            # Europe/Kyiv is UTC+02 on this execution's date, 2026-10-28.
                            executedAt=datetime.fromtimestamp(r['start']/1000, timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),
                            errorMessage=r.get('statusDetails',{}).get('message')))
        for node in nodes(r):
            for a in node.get('attachments', []):
                if a['source'].endswith(('.xlsx','.png')):
                    suffix = Path(a['source']).suffix
                    name = test_id + ('-selected' if 'вибрано' in a['name'] else ('-failure' if 'failure' in a['name'] else '-final') if suffix=='.png' else '') + suffix
                    target = EVIDENCE/name
                    shutil.copyfile(ALLURE/a['source'], target)
                    if suffix == '.xlsx':
                        rows = workbook_rows(target)
                        ids = [row[0] for row in rows[1:]]
                        current = [snapshots[i] for i in fixture_ids['UI' if '-UI-' in test_id else 'API']]
                        matches = []
                        for resource in current:
                            properties = {p['name']:p['value'] for p in resource.get('properties', [])}
                            expected = [str(resource['id']),resource['name'],resource['unit']['shortName'],resource['category']['name']] + [
                                properties.get(p,'') for p in ('Тип дії','Тип носія','Завод','Вага, г','Постачальник')] + [
                                'Активний' if resource['active'] else 'Архівований']
                            actual = [row for row in rows[1:] if row[0]==str(resource['id'])]
                            assert actual == [expected], (test_id, resource['id'], actual, expected)
                            matches.append(dict(resourceId=resource['id'], active=resource['active'], rowMatches=True, row=actual[0]))
                        assert len(current)==2
                        checks = dict(headerMatchesRequirement=rows[0]==HEADERS, headers=rows[0], legacyHeadersMatch=rows[0][1:]==HEADERS[1:],
                                      rowCount=len(ids), positiveNonemptyUniqueIds=all(re.fullmatch('[1-9][0-9]*', i) for i in ids) and len(ids)==len(set(ids)),
                                      ownRows=matches, evidence=str(target.relative_to(ROOT)))
                        assert checks['legacyHeadersMatch'] and checks['positiveNonemptyUniqueIds']
                        diagnostics[test_id] = checks
    xml = ET.parse(RUN/'surefire-reports/testng-results.xml')
    configs = [dict(name=m.get('name'), status=m.get('status')) for m in xml.findall('.//test-method') if m.get('is-config')=='true' and m.get('status')!='PASS']
    assert not configs, configs
    shutil.copyfile(RUN/'surefire-reports/testng-results.xml', AUDIT/(PREFIX+'-testng.xml'))
    payload = dict(projectId=1, remoteRunId=RUN_ID, runName='Ресурси — погоджений заголовок Ідентифікатор / dev / 2026-10-28', environment='dev',
                   suite='resource-excel-export', buildName=RUN_ID, results=sorted(records,key=lambda x:x['testCaseId']))
    summary = dict(runDirectory=str(RUN), counts={s:sum(r['status']==s for r in records) for s in ('PASS','FAIL','SKIPPED')},
                   configurationFailures=configs, cleanup=cleanups, fileDiagnostics=diagnostics, tcmImport=payload,
                   note='Діагностика читає незмінені XLSX та не змінює фактичні TestNG статуси. Вимога заголовка явно погоджена користувачем.')
    (AUDIT/(PREFIX+'-results.json')).write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
    (AUDIT/(PREFIX+'-run-payload.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(counts=summary['counts'], cleanup=cleanups, fileDiagnostics=diagnostics),ensure_ascii=False))

def local_import():
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    feature = client.request('GET','/api/ai/projects/1/features/'+FEATURE)
    payload = json.loads((AUDIT/(PREFIX+'-run-payload.json')).read_text(encoding='utf-8'))
    payload['featureId'] = feature['id']
    try:
        imported = client.request('POST','/api/ai/projects/1/test-runs/import',payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error): raise
        # Materialize the plan before importing: local RunResolver uses REQUIRES_NEW.
        payload.pop('featureId', None)
        payload['acId'] = feature['acceptanceCriteria'][0]['id']
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            k, sep, value = line.partition('=')
            if sep and not k.lstrip().startswith('#'): values[k.strip()] = value.strip().strip('"\'')
        headers = {'X-TCM-Api-Token':values['TCM_AUTOTEST_TOKEN'],'Content-Type':'application/json; charset=utf-8'}
        suite_request = urllib.request.Request(client.base_url+f"/api/autotest/suites/ac/{payload['acId']}",headers=headers)
        with urllib.request.urlopen(suite_request,timeout=60) as response: suite=json.load(response)
        assert {r['testCaseId'] for r in payload['results']}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(client.base_url+'/api/autotest/runs', method='POST', data=json.dumps(payload,ensure_ascii=False).encode('utf-8'),headers=headers)
        try:
            with urllib.request.urlopen(request,timeout=60) as response: imported=json.load(response)
        except urllib.error.HTTPError as error:
            raise RuntimeError(f'Local import HTTP {error.code}: '+error.read().decode('utf-8',errors='replace')) from None
    assert imported['matched']==4 and not imported['unmatched'] and not imported['outOfScope'], imported
    run = client.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
    assert run['environment']=='dev'
    assert {i['testId']:i['status'] for i in run['items']}=={i['testCaseId']:i['status'] for i in payload['results']}
    cases = [client.request('GET','/api/ai/projects/1/test-cases/'+r['testCaseId']) for r in payload['results']]
    for expected, actual in zip(payload['results'],cases): assert actual['executionStatus']==expected['status']
    (AUDIT/(PREFIX+'-tcm-local-run.json')).write_text(json.dumps(dict(endpoint=client.base_url, imported=imported, run=run, cases=cases, verified=True),ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(localRunId=imported['runId'],verified=True)))

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--local-import',action='store_true')
    parser.add_argument('--run-dir', type=Path, default=RUN)
    parser.add_argument('--audit-prefix', default=PREFIX)
    parser.add_argument('--expected-header', default=HEADERS[0])
    args=parser.parse_args()
    RUN=args.run_dir.resolve()
    ALLURE=RUN/'allure-results'
    RUN_ID=RUN.name
    PREFIX=args.audit_prefix
    EVIDENCE=AUDIT/(PREFIX+'-evidence')
    HEADERS[0]=args.expected_header
    if args.local_import: local_import()
    else: build()
