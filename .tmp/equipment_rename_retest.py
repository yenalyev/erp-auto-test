"""Collect this execution's public evidence and sync actual results to both TCMs."""
from pathlib import Path
from collections import Counter
import json
import re
import shutil
import sys
import tomllib
import xml.etree.ElementTree as ET
from datetime import datetime, timezone, timedelta

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / 'scripts'))
import sync_tcm_equipment_terminology as definition
from sync_tcm_relocation_batch_accounting import TcmClient

RUN = sys.argv[2] if len(sys.argv) > 2 else 'equipment-rename-retest-20261208-01'
OUT = ROOT / 'target' / RUN
AUDIT = ROOT / 'docs/audits/2026-12-08'
EVIDENCE = AUDIT / (RUN + '-evidence')
PREFIX = '/api/ai/projects/1'

def save(path, value):
    path.write_text(json.dumps(value, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')

def attachments(node):
    yield from node.get('attachments', [])
    for step in node.get('steps', []):
        yield from attachments(step)

def collect():
    EVIDENCE.mkdir(parents=True, exist_ok=True)
    tree = ET.parse(OUT / 'surefire-reports/testng-results.xml').getroot()
    methods = tree.findall('.//test-method')
    configurations = [dict(m.attrib) for m in methods if m.get('is-config') == 'true']
    rows = []
    for path in (OUT / 'allure-results').glob('*-result.json'):
        value = json.loads(path.read_text(encoding='utf-8'))
        match = re.search(r'TC-(?:EQU-NAME-(?:UI|API)|EQ-HINT-UI)-\d+', value['name'])
        if not match:
            continue
        case = match.group()
        assert value['status'] in ('passed', 'failed', 'broken', 'skipped')
        status = {'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}[value['status']]
        rows.append(dict(testCaseId=case, status=status,
                         durationMs=value['stop']-value['start'],
                         executedAt=datetime.fromtimestamp(value['start']/1000, timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(),
                         errorMessage=value.get('statusDetails', {}).get('message')))
        shutil.copy2(path, EVIDENCE / path.name)
        for attachment in attachments(value):
            source = OUT / 'allure-results' / attachment['source']
            if source.is_file():
                shutil.copy2(source, EVIDENCE / source.name)
    cleanup = []
    for path in (OUT / 'allure-results').glob('*-container.json'):
        value = json.loads(path.read_text(encoding='utf-8'))
        for method in value.get('afters', []):
            if 'cleanup' in method.get('name', '').lower():
                cleanup.append(dict(name=method['name'], status=method.get('status'), source=path.name))
                shutil.copy2(path, EVIDENCE / path.name)
                for attachment in attachments(method):
                    source = OUT / 'allure-results' / attachment['source']
                    if source.is_file():
                        shutil.copy2(source, EVIDENCE / source.name)
    shutil.copy2(OUT / 'surefire-reports/testng-results.xml', EVIDENCE / 'testng-results.xml')
    framework = ET.parse(OUT / 'framework-reports/testng-results.xml').getroot()
    shutil.copy2(OUT / 'framework-reports/testng-results.xml', EVIDENCE / 'framework-testng-results.xml')
    complete = [dict(m.attrib) for m in framework.findall('.//class')
                if m.get('name', '').endswith('RegressionSuiteCompletenessTest')]
    data = dict(runId=RUN, environment='dev', summary=dict(Counter(r['status'] for r in rows)),
                results=sorted(rows, key=lambda r:r['testCaseId']), testng=dict(tree.attrib),
                configurationFailures=[c for c in configurations if c['status'] != 'PASS'],
                cleanup=cleanup, framework=dict(framework.attrib), regressionCompleteness=complete)
    assert len(rows) == 16 and len({r['testCaseId'] for r in rows}) == 16
    save(AUDIT / (RUN + '-results.json'), data)
    print(json.dumps({k:data[k] for k in ('summary', 'configurationFailures', 'framework')}, ensure_ascii=False))

def publish():
    data = json.loads((AUDIT / (RUN + '-results.json')).read_text(encoding='utf-8'))
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    for label, base, key in [('prod','http://tcm.local','tcm-ai-prod'),('stage','http://localhost:18100','tcm-ai')]:
        client = TcmClient(base, cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        save(AUDIT / (RUN + '-' + label + '-sync.json'), definition.core.sync(client))
        runs = []
        for business, id_prefix in [('REQ-EQU-NAME','TC-EQU-NAME-'),('REQ-EQU-HINT','TC-EQ-HINT-UI-')]:
            feature = client.request('GET', PREFIX + '/features/' + business)
            rows = [r for r in data['results'] if r['testCaseId'].startswith(id_prefix)]
            assert len(rows) == 8
            body = dict(projectId=1,featureId=feature['id'],remoteRunId=RUN+'-'+business,
                        runName='Майно: ретест 08.12.2026 — '+business, environment='dev',
                        suite='equipment-terminology',buildName='Maven Java 21',results=rows)
            imported = client.request('POST', PREFIX + '/test-runs/import', body)
            assert imported['matched'] == 8 and not imported['unmatched'] and not imported['outOfScope']
            run = client.request('GET', PREFIX + '/test-runs/' + str(imported['runId']))
            assert run['environment'] == 'dev'
            assert {r['testId']:r['status'] for r in run['items']} == {r['testCaseId']:r['status'] for r in rows}
            cases = [client.request('GET', PREFIX+'/test-cases/'+r['testCaseId']) for r in rows]
            runs.append(dict(featureId=business,featureDbId=feature['id'],importResponse=imported,run=run,cases=cases))
            print(label,business,imported['runId'],dict(Counter(r['status'] for r in rows)))
        save(AUDIT / (RUN + '-' + label + '-runs.json'), dict(baseUrl=base,runs=runs))

def finalize():
    data = json.loads((AUDIT / (RUN + '-results.json')).read_text(encoding='utf-8'))
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    for label, base, key in [('prod','http://tcm.local','tcm-ai-prod'),('stage','http://localhost:18100','tcm-ai')]:
        client = TcmClient(base, cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        documentation = (ROOT/'docs/REQ-EQU-NAME.md').read_text(encoding='utf-8')
        old = client.request('GET', PREFIX+'/features/REQ-EQU-NAME')
        updated = client.request('PUT', PREFIX+'/features/REQ-EQU-NAME', dict(documentation=documentation))
        assert client.request('GET', PREFIX+'/features/REQ-EQU-NAME')['documentation'] == documentation
        path = AUDIT / ('equipment-rename-retest-' + label + '-runs.json')
        saved = json.loads(path.read_text(encoding='utf-8'))
        for entry in saved['runs']:
            id_prefix = 'TC-EQU-NAME-' if entry['featureId']=='REQ-EQU-NAME' else 'TC-EQ-HINT-UI-'
            rows = [r for r in data['results'] if r['testCaseId'].startswith(id_prefix)]
            body = dict(projectId=1,featureId=entry['featureDbId'],remoteRunId=RUN+'-'+entry['featureId'],
                        runName='Майно: ретест 08.12.2026 — '+entry['featureId'],environment='dev',
                        suite='equipment-terminology',buildName='Maven Java 21',results=rows)
            result = client.request('POST', PREFIX+'/test-runs/import', body)
            assert result['runId'] == entry['importResponse']['runId']
            entry['importResponse'] = result
            entry['run'] = client.request('GET', PREFIX+'/test-runs/'+str(result['runId']))
            assert {r['testId']:r['status'] for r in entry['run']['items']} == {r['testCaseId']:r['status'] for r in rows}
        saved['documentationReadbackVerified'] = True
        save(path, saved)
        print(label, 'final documentation and actual timestamps verified', flush=True)

if __name__ == '__main__':
    {'collect':collect,'publish':publish,'finalize':finalize}[sys.argv[1]]()
