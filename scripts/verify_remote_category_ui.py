"""Scoped TCM read/merge/readback and evidence collection for remote category retests."""
import argparse
import json
import tomllib
import hashlib
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
import collect_equipment_service_request_results as collect
import sync_tcm_equipment_service_requests as sync

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/remote-category-ui-r2'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-EQU-SREQ'
TIDS = ['TC-EQU-SREQ-UI-016', 'TC-EQU-SREQ-UI-015', 'TC-EQU-SREQ-API-012']

def save(name, data):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# TCM readback\n\n```json\n' + json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def definitions(client, label):
    feature = client.request('GET', BASE + '/features/' + FEATURE)
    cases = [client.request('GET', BASE + '/test-cases/' + tid) for tid in TIDS]
    save(label + '-before', dict(endpoint=client.base_url, feature=feature, cases=cases))
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-10')
    marker = '\n\n### UI remote category verification 2026-12-18\n'
    note = ('Служба A з read/update на A без update фізичної локації повинна через UI '
            'призначати свою категорію позначеному віддаленому майну. Фільтр «без категорії» '
            'містить власне та віддалене майно A; майно B і без служби виключене. '
            'Збереження перевіряється повторним GET; фізичні поля й невибране майно незмінні. '
            'Лічильники та повторне відкриття повинні відображати результат; помилки не видаються за повний успіх.')
    documentation = (feature.get('documentation') or '').split(marker)[0] + marker + note
    client.request('PUT', BASE + '/features/' + FEATURE, dict(documentation=documentation))
    text = ac['text'].split(marker)[0] + marker + note
    client.request('PUT', BASE + '/acceptance-criteria/' + str(ac['id']), dict(featureId=FEATURE, acKey='AC-10', text=text))
    case = cases[0]
    description = (case.get('description') or '').split(marker)[0] + marker + note + '\nАвтотест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Докази: docs/audits/2026-12-18/remote-category-ui-r2/. Невиконані після блокера кроки не є PASS.'
    body = {k: case.get(k) for k in ['title', 'preconditions', 'testType', 'status', 'priority', 'severity', 'tags', 'apiAutomationIds', 'uiAutomationIds', 'expectedResult']}
    body.update(description=description, featureId=FEATURE, acKey='AC-10', acceptanceCriterionId=ac['id'],
                steps=[{k: s.get(k) for k in ['stepOrder', 'actionText', 'expectedText']} for s in case['steps']])
    client.request('PUT', BASE + '/test-cases/' + TIDS[0], body)
    saved = client.request('GET', BASE + '/features/' + FEATURE)
    saved_case = client.request('GET', BASE + '/test-cases/' + TIDS[0])
    assert saved['documentation'] == documentation
    assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == 'AC-10') == text
    assert saved_case['description'] == description
    for key in ['id', 'featureId', 'acId', 'automation', 'uiAutomationIds', 'executionStatus']:
        assert saved_case[key] == case[key], key
    save(label + '-definitions-verified', dict(endpoint=client.base_url, feature=saved, case=saved_case))
    print(label, 'definitions verified', flush=True)

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('mode', choices=['definitions', 'collect', 'results'])
    parser.add_argument('--environment', choices=['production', 'stage'])
    args = parser.parse_args()
    if args.mode == 'collect':
        collect.AUDIT = AUDIT
        collect.SOURCE_PREFIX = ''
        collect.RUN_DATE = '20261218'
        collect.REMOTE_PREFIX = 'remote-category-ui-dev-'
        collect.RUNS = [(name, FEATURE) for name in ['remote-category-ui-20261218-r1', 'remote-category-adjacent-20261218-r1',
            'remote-category-ui-20261218-r2', 'remote-category-adjacent-20261218-r2', 'remote-category-ui-20261218-r3']]
        for name in ['remote-category-ui-20261218-r1', 'remote-category-adjacent-20261218-r1']:
            collect.RESULT_NOTES[(name, '*')] = 'INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.'
        collect.RESULT_NOTES[('remote-category-ui-20261218-r2', '*')] = 'UI count is static: clicking two uncategorized units leaves category directory open, list wait times out. Product route blocker, not the previously observed storageIds filtering. Refined assertion/readback in r3.'
        collect.RESULT_NOTES[('remote-category-ui-20261218-r3', '*')] = 'UI count does not navigate to selectable service equipment. Category/save/reopen after remote UI save not reached. See Remote category navigation readback and screenshots.'
        collect.RESULT_NOTES[('remote-category-adjacent-20261218-r2', 'TC-EQU-SREQ-UI-015')] = 'TEST/PRODUCT ROUTE MISMATCH: /equipment now opens service dashboard in service workspace. Legacy list helper times out before category selection; not proof of category API defect. API-012 independently executed. Category assignment part unverified.'
        collect.collect()
        payload_file = AUDIT / 'run-payloads.md'
        payloads = json.loads(payload_file.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
        for payload in payloads:
            if len(payload['remoteRunId']) > 64:
                payload['remoteRunId'] = 'remote-category-dev-' + hashlib.sha256(payload['remoteRunId'].encode()).hexdigest()[:32]
        save('run-payloads', payloads)
        for name, _ in collect.RUNS:
            source = ROOT / 'target' / name
            xml = source / 'surefire-reports/testng-results.xml'
            if xml.exists():
                dest = AUDIT / name
                dest.mkdir(exist_ok=True)
                shutil.copy2(xml, dest / xml.name)
            for result in (source / 'allure-results').glob('*-result.json'):
                data = json.loads(result.read_text(encoding='utf-8'))
                for attachment in collect.walk(data):
                    if attachment['name'] == 'Remote category navigation readback':
                        save(name + '-navigation', json.loads((source / 'allure-results' / attachment['source']).read_text(encoding='utf-8')))
        framework = []
        for name in ['remote-category-framework-20261218-r1', 'remote-category-framework-20261218-r2']:
            path = ROOT / 'target' / name / 'surefire-reports/testng-results.xml'
            if path.exists():
                tree = ET.parse(path).getroot()
                framework.append(dict(run=name, totals=tree.attrib, completeness=[m.attrib for c in tree.findall('.//class') if c.get('name', '').endswith('RegressionSuiteCompletenessTest') for m in c.findall('test-method') if m.get('is-config') != 'true']))
                dest = AUDIT / name
                dest.mkdir(exist_ok=True)
                shutil.copy2(path, dest / path.name)
        java = ROOT / 'src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java'
        save('framework-and-source', dict(framework=framework, source=str(java.relative_to(ROOT)), sha256=hashlib.sha256(java.read_bytes()).hexdigest()))
    else:
        assert args.environment
        cfg = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        key, url = ('tcm-ai-prod', 'http://tcm.local') if args.environment == 'production' else ('tcm-ai', 'http://localhost:18100')
        client = TcmClient(url, cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if args.mode == 'definitions':
            definitions(client, args.environment)
        else:
            sync.AUDIT = AUDIT
            sync.publish(client, args.environment)
