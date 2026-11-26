"""Preserve actual TestNG/Allure evidence and import the same execution into local TCM."""
import argparse
from datetime import datetime
import json
import os
from pathlib import Path
import re
import shutil
import tomllib
import urllib.request
import urllib.error
import xml.etree.ElementTree as ET
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'

def results(run, allure_path=None, execution_id=None, test_ids=None):
    execution_id = execution_id or run.name
    allure_path = allure_path or run/'allure-results'
    root = ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    configs = [n.get('name') + ': ' + (n.findtext('exception/message') or '') for n in root.findall('.//test-method')
               if n.get('is-config') == 'true' and n.get('status') == 'FAIL']
    records = []
    for source in [ROOT/'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesHistoryCommentApiTest.java',
                   ROOT/'src/test/java/com/erp/tests/ui/NonSeriesHistoryCommentUiTest.java']:
        for test_id, method in re.findall(r'@TestCaseId\("([^"]+)"\).*?public void (\w+)\(', source.read_text(encoding='utf-8'), re.S):
            if test_ids and test_id not in test_ids:
                continue
            nodes = [n for n in root.findall('.//test-method') if n.get('name') == method and n.get('is-config') != 'true']
            assert len(nodes) == 1, (test_id, method, len(nodes))
            node = nodes[0]
            records.append(dict(testCaseId=test_id, status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[node.get('status')],
                durationMs=int(node.get('duration-ms')), executedAt=datetime.fromisoformat(node.get('started-at')[:19]).isoformat(),
                errorMessage=(node.findtext('exception/message') or '').strip()[:3500] or None))
    assert len(records) == (len(test_ids) if test_ids else 5)
    shutil.copyfile(run/'surefire-reports/testng-results.xml', AUDIT/f'{execution_id}-testng.xml')
    evidence = AUDIT/f'{execution_id}-evidence'
    evidence.mkdir(exist_ok=True)
    attachments = []
    def collect(steps):
        for step in steps:
            attachments.extend(step.get('attachments', []))
            collect(step.get('steps', []))
    for file in allure_path.glob('*-result.json'):
        result = json.loads(file.read_text(encoding='utf-8'))
        if 'NonSeriesHistoryComment' not in result.get('fullName', ''):
            continue
        shutil.copyfile(file, evidence/file.name)
        attachments.extend(result.get('attachments', []))
        collect(result.get('steps', []))
    # Cleanup occurs after the test; preserve its lifecycle attachments too.
    cleanup = []
    for file in allure_path.glob('*-container.json'):
        container = json.loads(file.read_text(encoding='utf-8'))
        for after in container.get('afters', []):
            if after.get('name') == 'cleanupCommentData':
                cleanup.append({'status':after['status'], 'attachments':after.get('attachments', [])})
                attachments.extend(after.get('attachments', []))
                collect(after.get('steps', []))
        shutil.copyfile(file, evidence/file.name)
    for a in attachments:
        file = allure_path/a['source']
        if file.exists():
            shutil.copyfile(file, evidence/file.name)
    # Keep screenshots including lifecycle captures; HTTP transcripts use the framework redactor.
    for file in allure_path.glob('*-attachment.png'):
        shutil.copyfile(file, evidence/file.name)
    payload = dict(projectId=1, remoteRunId=execution_id, environment='dev', suite='operation-history-non-series-comment',
                   runName='Історія операцій — коментар несерійного використання — dev', results=records)
    output = dict(runDirectory=str(run), counts={s:sum(r['status']==s for r in records) for s in ('PASS','FAIL','SKIPPED')},
                  configurationFailures=configs, cleanup=cleanup, tcmImport=payload)
    path = AUDIT/f'{execution_id}-results.json'
    path.write_text(json.dumps(output,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps({'path':str(path),'counts':output['counts'],'configFailures':len(configs),'cleanup':cleanup}))

def import_local(path):
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    source = json.loads(path.read_text(encoding='utf-8'))
    assert not source['configurationFailures'], 'Resolve lifecycle/cleanup failures before publication'
    feature = client.request('GET','/api/ai/projects/1/features/REQ-OPER-HIST')
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId']=='AC-20')
    body = dict(source['tcmImport'],acId=ac['id'])
    try:
        imported = client.request('POST','/api/ai/projects/1/test-runs/import',body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, sep, value = line.partition('=')
            if sep and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token':token,'Content-Type':'application/json; charset=utf-8'}
        request = urllib.request.Request(client.base_url+f"/api/autotest/suites/ac/{ac['id']}",headers=headers)
        with urllib.request.urlopen(request,timeout=90) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in body['results']}.issubset(set(suite['automationTestIds']))
        request = urllib.request.Request(client.base_url+'/api/autotest/runs',method='POST',
            data=json.dumps(body,ensure_ascii=False).encode('utf-8'),headers=headers)
        try:
            with urllib.request.urlopen(request,timeout=90) as response:
                imported = json.load(response)
        except urllib.error.HTTPError as error:
            raise RuntimeError(f'Local TCM run import HTTP {error.code}: '+error.read().decode('utf-8',errors='replace')) from None
    assert imported['matched']==len(body['results']) and not imported['unmatched'] and not imported['outOfScope']
    run = client.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
    assert run['environment']=='dev' and run['status']=='COMPLETED'
    assert {i['testId']:i['status'] for i in run['items']}=={r['testCaseId']:r['status'] for r in body['results']}
    output = dict(baseUrl=client.base_url,importResponse=imported,run=run,result='SUCCESS')
    (AUDIT/f"{body['remoteRunId']}-tcm-local-run.json").write_text(json.dumps(output,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps({'runId':imported['runId'],'verified':True}))

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--results',type=Path)
    parser.add_argument('--allure-results',type=Path)
    parser.add_argument('--execution-id')
    parser.add_argument('--test-id',action='append')
    parser.add_argument('--import-local',type=Path)
    args=parser.parse_args()
    if args.results:
        results(args.results, args.allure_results, args.execution_id, args.test_id)
    elif args.import_local:
        import_local(args.import_local)
    else:
        parser.error('Choose --results or --import-local')
