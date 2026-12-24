"""Retest UI-015 navigation; preserve the independent UI-016 blocker and its history."""
import argparse
import hashlib
import json
import shutil
import tomllib
import xml.etree.ElementTree as ET
from pathlib import Path
import collect_equipment_service_request_results as collect
import sync_tcm_equipment_service_requests as sync
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/service-category-navigation-r1'
RUN = 'service-category-adjacent-nav-20261218-r1'
FRAMEWORK = 'service-category-adjacent-nav-framework-20261218-r1'
BASE = '/api/ai/projects/1'
TC = 'TC-EQU-SREQ-UI-015'
BLOCKER = 'TC-EQU-SREQ-UI-016'

def save(name, obj):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# Verification evidence\n\n```json\n' + json.dumps(obj, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def definitions(client, label):
    feature = client.request('GET', BASE + '/features/REQ-EQU-SREQ')
    case = client.request('GET', BASE + '/test-cases/' + TC)
    blocker = client.request('GET', BASE + '/test-cases/' + BLOCKER)
    save(label + '-before', dict(endpoint=client.base_url, feature=feature, case=case, blocker=blocker))
    marker = '\n\nUI-015 navigation retest 2026-12-18:\n'
    note = ('У просторі служби /equipment без query відкриває вітрину. '
            'Відкрити підтримуваний список /equipment?q=<унікальна назва власної одиниці>; '
            'перевірити значення пошуку, обрати одиницю, відкрити bulk edit, створити '
            'категорію служби через UI та зберегти. GET власної одиниці підтверджує категорію. '
            'Віддалені requested/direct категоризуються API тим самим scoped actor; '
            'перевірити categoryCount=3 та незмінність фізичних полів/контролю/B. '
            'Це не UI-призначення віддаленому майну. UI-016 залишається відкритим FAIL; '
            'його вимоги, автоматизація та результати не змінюються. '
            'Код: EquipmentServiceRequestUiTest#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker; '
            'EquipmentListPage#openWithSearch. Докази: docs/audits/2026-12-18/service-category-navigation-r1/.')
    body = {k: case.get(k) for k in ['title', 'preconditions', 'testType', 'status', 'priority', 'severity', 'tags', 'apiAutomationIds', 'uiAutomationIds', 'expectedResult']}
    body.update(featureId=case['featureId'], acKey=case['acId'], description=(case.get('description') or '').split(marker)[0] + marker + note,
                steps=[{k: s.get(k) for k in ['stepOrder', 'actionText', 'expectedText']} for s in case['steps']
                       if not s.get('actionText', '').startswith('У просторі служби /equipment без query')])
    body['steps'].append(dict(stepOrder=len(body['steps']) + 1, actionText=note, expectedText=case['expectedResult']))
    client.request('PUT', BASE + '/test-cases/' + TC, body)
    saved = client.request('GET', BASE + '/test-cases/' + TC)
    assert saved['description'] == body['description'] and saved['steps'][-1]['actionText'] == note
    for key in ['id', 'featureId', 'acId', 'automation', 'uiAutomationIds', 'executionStatus']:
        assert saved[key] == case[key], key
    assert client.request('GET', BASE + '/test-cases/' + BLOCKER) == blocker
    assert client.request('GET', BASE + '/features/REQ-EQU-SREQ') == feature
    save(label + '-definitions-verified', dict(endpoint=client.base_url, case=saved, blocker=blocker, unchangedRequirements=True))
    print(label, 'UI-015 updated, requirements and UI-016 preserved', flush=True)

def collect_results():
    collect.AUDIT = AUDIT
    collect.SOURCE_PREFIX = ''
    collect.RUN_DATE = '20261218'
    collect.REMOTE_PREFIX = 'nav-'
    collect.RUNS = [(RUN, 'REQ-EQU-SREQ')]
    collect.collect()
    for name in [RUN, FRAMEWORK]:
        xml = ROOT / 'target' / name / 'surefire-reports/testng-results.xml'
        if not xml.exists():
            continue
        dest = AUDIT / name
        dest.mkdir(exist_ok=True)
        shutil.copy2(xml, dest / xml.name)
        tree = ET.parse(xml).getroot()
        save(name + '-summary', dict(totals=tree.attrib, configurationFailures=[m.attrib for m in tree.findall('.//test-method') if m.get('is-config') == 'true' and m.get('status') != 'PASS'],
             completeness=[m.attrib for c in tree.findall('.//class') if c.get('name', '').endswith('RegressionSuiteCompletenessTest') for m in c.findall('test-method') if m.get('is-config') != 'true']))
    paths = ['src/main/java/com/erp/pages/EquipmentListPage.java', 'src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java']
    save('source-hashes', {p: hashlib.sha256((ROOT / p).read_bytes()).hexdigest() for p in paths})

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('mode', choices=['definitions', 'collect', 'results'])
    parser.add_argument('--environment', choices=['production', 'stage'])
    args = parser.parse_args()
    if args.mode == 'collect':
        collect_results()
    else:
        assert args.environment
        cfg = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        key, url = ('tcm-ai-prod', 'http://tcm.local') if args.environment == 'production' else ('tcm-ai', 'http://localhost:18100')
        client = TcmClient(url, cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if args.mode == 'definitions':
            definitions(client, args.environment)
        else:
            blocker = client.request('GET', BASE + '/test-cases/' + BLOCKER)
            sync.AUDIT = AUDIT
            sync.publish(client, args.environment)
            saved = client.request('GET', BASE + '/test-cases/' + BLOCKER)
            assert blocker == saved and saved['executionStatus'] == 'FAIL'
            save(args.environment + '-blocker-preserved', dict(endpoint=url, blocker=saved, unchanged=True))
