"""Preserve actual TestNG/Allure evidence and prepare an idempotent TCM import."""
import argparse
import json
import re
import shutil
import tomllib
import os
import urllib.request
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / 'docs/audits/2026-10-27'

def local_client():
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    return TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])

def preserve(run):
    manifest = json.loads((ROOT / 'scripts/battalion_relocation_access_manifest.json').read_text(encoding='utf-8'))
    root = ET.parse(run / 'surefire-reports/testng-results.xml').getroot()
    config_failures = [{'method': n.get('name'), 'status': n.get('status'),
                        'message': (n.findtext('exception/message') or '').strip()[:2500]}
                       for n in root.findall('.//test-method')
                       if n.get('is-config') == 'true' and n.get('status') == 'FAIL']
    results = []
    for case in manifest['cases']:
        method = re.search(r'BattalionRelocationAccessUiTest#(\w+)', case['description']).group(1)
        nodes = [n for n in root.findall('.//test-method')
                 if n.get('name') == method and n.get('is-config') != 'true']
        assert len(nodes) == 1, (method, len(nodes))
        n = nodes[0]
        results.append({'testCaseId': case['testId'], 'status': {'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[n.get('status')],
                        'durationMs': int(n.get('duration-ms')), 'executedAt': n.get('started-at')[:19],
                        'errorMessage': (n.findtext('exception/message') or '').strip()[:3500] or None})
    if config_failures:
        for result in results:
            if result['status'] == 'PASS':
                result['errorMessage'] = 'Test method PASS; lifecycle failure: ' + config_failures[0]['method'] + ': ' + config_failures[0]['message']
    evidence = AUDIT / (run.name + '-evidence')
    evidence.mkdir(parents=True, exist_ok=True)
    shutil.copy2(run / 'surefire-reports/testng-results.xml', evidence / 'testng-results.xml')
    screenshots = []
    proofs = []
    created_relocations = []

    def attachments(node, case_id):
        sources = {a['name']: a['source'] for a in node.get('attachments', [])}
        if {'HTTP Request', 'HTTP Response'}.issubset(sources):
            request = (run / 'allure-results' / sources['HTTP Request']).read_text(encoding='utf-8')
            response = (run / 'allure-results' / sources['HTTP Response']).read_text(encoding='utf-8')
            uri = re.search(r'Request URI:\s*(\S+)', request)
            method = re.search(r'Request method:\s*(\S+)', request, re.I)
            if uri and method and method[1] == 'POST' and '/api/v1/relocations/send' in uri[1]:
                body = re.search(r'\n\s*\n(\{.*\})\s*$', response, re.S)
                if body and response.splitlines()[0].find('200') >= 0:
                    move = json.loads(body[1])
                    created_relocations.append({'case': case_id, 'id': move['id'], 'state': move['state'],
                        'senderId': move['sender']['id'], 'recipientId': move['recipient']['id'],
                        'description': move.get('description')})
            if uri and method and method[1] == 'GET' and re.search(r'/api/v1/relocations(?:/totals)?\?', uri[1]):
                body = re.search(r'\n\s*\n([\[{].*[\]}])\s*$', response, re.S)
                name = Path(sources['HTTP Response']).stem + '.md'
                (evidence / name).write_text('# API scope response\n\nGET `' + uri[1] + '`\n\n'
                        + response.splitlines()[0] + '\n\n' + ('```json\n' + body[1] + '\n```\n' if body else ''), encoding='utf-8')
                proofs.append({'case': case_id, 'name': 'API scope ' + uri[1], 'file': name})
        if 'TC-BAT-REL-001' in case_id and {'HTTP Request', 'HTTP Response'}.issubset(sources):
            request = (run / 'allure-results' / sources['HTTP Request']).read_text(encoding='utf-8')
            response = (run / 'allure-results' / sources['HTTP Response']).read_text(encoding='utf-8')
            uri = re.search(r'Request URI:\s*(\S+)', request)
            if uri and '/api/v1/relocations?states=CREATED' in uri[1]:
                body = re.search(r'\n\s*\n(\{.*\})\s*$', response, re.S)
                if body:
                    # Retain the relevant JSON proof without request/session headers.
                    (evidence / 'TC-BAT-REL-001-api.md').write_text(
                        '# API proof — LOCATION батальйону\n\nGET `' + uri[1] + '`\n\n' +
                        response.splitlines()[0] + '\n\n```json\n' + body[1] + '\n```\n', encoding='utf-8')
        for attachment in node.get('attachments', []):
            # Preserve screenshots and status/URL evidence, without dumping arbitrary request bodies.
            if attachment.get('type') == 'image/png':
                shutil.copy2(run / 'allure-results' / attachment['source'], evidence / attachment['source'])
                screenshots.append({'case': case_id, 'name': attachment['name'], 'file': attachment['source']})
            elif any(label in attachment.get('name', '') for label in
                    ['HTTP status and URL', 'API proof', 'scope proof', 'cleanup proof', 'scenario IDs']):
                name = Path(attachment['source']).stem + '.md'
                content = (run / 'allure-results' / attachment['source']).read_text(encoding='utf-8')
                (evidence / name).write_text('# ' + attachment['name'] + '\n\n```text\n' + content + '\n```\n', encoding='utf-8')
                proofs.append({'case': case_id, 'name': attachment['name'], 'file': name})
        for step in node.get('steps', []):
            attachments(step, case_id)

    for file in (run / 'allure-results').glob('*-result.json'):
        result = json.loads(file.read_text(encoding='utf-8'))
        if 'BattalionRelocationAccessUiTest' not in result.get('fullName', ''):
            continue
        attachments(result, result['name'])
        shutil.copy2(file, evidence / file.name)
    for file in (run / 'allure-results').glob('*-container.json'):
        container = json.loads(file.read_text(encoding='utf-8'))
        for fixture in container.get('afters', []):
            if fixture.get('name') in ['cleanupScenario', 'retryCleanup']:
                attachments(fixture, 'cleanup')
    payload = {'projectId': 1, 'remoteRunId': run.name, 'environment': 'dev',
               'runName': 'Комірник LOCATION батальйону — ізоляція дочірніх переміщень — dev',
               'suite': 'battalion-relocation-access', 'results': results}
    output = {'runDirectory': str(run), 'counts': {s: sum(r['status'] == s for r in results) for s in ['PASS', 'FAIL', 'SKIPPED']},
              'configurationFailures': config_failures, 'screenshots': screenshots, 'proofs': proofs,
              'createdRelocations': created_relocations, 'tcmImport': payload}
    destination = AUDIT / (run.name + '-results.json')
    destination.write_text(json.dumps(output, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    return output

def import_local(path):
    output = json.loads(path.read_text(encoding='utf-8'))
    client = local_client()
    feature = client.request('GET', '/api/ai/projects/1/features/REQ-WMS-006')
    payload = dict(output['tcmImport'], acId=next(a['id'] for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-17'))
    try:
        result = client.request('POST', '/api/ai/projects/1/test-runs/import', payload)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error):
            raise
        # Older local TCM exposes writes on its dedicated autotest endpoint.
        values = {}
        for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, separator, value = line.partition('=')
            if separator and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('\"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(client.base_url + '/api/autotest/suites/features/' + str(feature['id']), headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in payload['results']}.issubset(suite['automationTestIds'])
        request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST',
                                         data=json.dumps(payload, ensure_ascii=False).encode('utf-8'), headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            result = json.load(response)
    assert result['matched'] == len(payload['results']) and not result['unmatched'] and not result['outOfScope']
    run = client.request('GET', '/api/ai/projects/1/test-runs/' + str(result['runId']))
    assert run['environment'] == 'dev'
    assert {i['testId']: i['status'] for i in run['items']} == {i['testCaseId']: i['status'] for i in payload['results']}
    saved = {'endpoint': client.base_url, 'importResponse': result, 'run': run}
    (AUDIT / (payload['remoteRunId'] + '-local-tcm.json')).write_text(json.dumps(saved, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    return {'endpoint': client.base_url, 'runId': result['runId'], 'verified': True}

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--run', type=Path)
    parser.add_argument('--import-local', type=Path)
    parser.add_argument('--audit-date', default='2026-10-27')
    args = parser.parse_args()
    AUDIT = ROOT / 'docs/audits' / args.audit_date
    AUDIT.mkdir(parents=True, exist_ok=True)
    print(json.dumps(import_local(args.import_local) if args.import_local else preserve(args.run), ensure_ascii=True))
