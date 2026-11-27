"""Idempotent documentation/AC/case sync for /inventory Excel; preserves unrelated cases and runs."""
import argparse
import json
from pathlib import Path
import re

import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
core.FEATURE_ID = 'REQ-WMS-007-EXCEL'
core.FEATURE_PARENT_ID = 'REQ-WMS-007'
core.FEATURE_TITLE = 'Залишки — експорт в Excel'
core.FEATURE_DESCRIPTION = 'Актуальна вибірка /inventory у книзі «Залишок» і «По складах»: фільтри, ієрархія, дробові кількості, бронювання, нулі та доступ до локацій.'
core.FEATURE_MODULE = 'WMS'
core.FEATURE_PRIORITY = 'HIGH'
core.DOCUMENTATION_PATH = ROOT / 'docs/INVENTORY_EXCEL_EXPORT_TEST_PLAN.md'
document = core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
core.ACCEPTANCE_CRITERIA = re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', document, re.M)

methods = {}
for relative in ('functional/inventory/InventoryExcelExportApiTest.java', 'ui/InventoryExcelExportUiTest.java'):
    source = ROOT / 'src/test/java/com/erp/tests' / relative
    for test_id, method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void (\w+)\(', source.read_text(encoding='utf-8')):
        methods[test_id] = source.stem + '#' + method

core.CASES = []
for test_id, title, ac_key, body in re.findall(
        r'^### (TC-[A-Z0-9-]+) — (.+?) \[(AC-\d+)\]\n(.*?)(?=^### |^## |\Z)', document, re.M | re.S):
    expected = re.search(r'^Очікування: (.+)$', body, re.M).group(1)
    is_ui = '-UI-' in test_id
    core.CASES.append(dict(
        testId=test_id, featureId=core.FEATURE_ID, acKey=ac_key, title=title,
        description=methods[test_id] + '\n' + body.strip(),
        preconditions='ERP dev; ADMIN для arrange, ephemeral restricted owner для експорту; власні A/B UNIT, child A, empty child, foreign; R=2.25/3.5/1.75/99, A-only=7, B-only=11, zero=0, інша категорія=17. Для UI Chromium; JDBC не потрібен.',
        testData='InventoryExcelFixture; власні дані видаляються/архівуються після класу; замовлення TC-WMS-007-026 скасовуються у finally.',
        steps=[dict(stepOrder=i, actionText=step, expectedText=expected if i == len(re.findall(r'^\d+\. (.+)$', body, re.M)) else '')
               for i, step in enumerate(re.findall(r'^\d+\. (.+)$', body, re.M), 1)],
        expectedResult=expected, priority='CRITICAL' if test_id.endswith('006') or is_ui else 'HIGH',
        severity='MAJOR', status='ACTIVE', testType='UI' if is_ui else 'FUNCTIONAL',
        tags='inventory,excel,xlsx,automated,isolated,dev',
        apiAutomationIds=[] if is_ui else [test_id], uiAutomationIds=[test_id] if is_ui else [],
    ))
assert len(core.ACCEPTANCE_CRITERIA) == 4
assert len(core.CASES) == len(methods) == 9


def payload():
    return dict(feature=dict(featureId=core.FEATURE_ID, parentFeatureId=core.FEATURE_PARENT_ID,
                            title=core.FEATURE_TITLE, description=core.FEATURE_DESCRIPTION,
                            documentation=document, module='WMS', priority='HIGH'),
                acceptanceCriteria=[dict(acKey=key, text=text) for key, text in core.ACCEPTANCE_CRITERIA],
                cases=core.CASES)


def verify(client):
    feature = client.request('GET', '/api/ai/projects/1/features/' + core.FEATURE_ID)
    checks = dict(documentationMatches=feature['documentation'] == document,
                  criteriaMatch=all(any(actual['acId'] == key and actual['text'] == text
                                        for actual in feature['acceptanceCriteria'])
                                    for key, text in core.ACCEPTANCE_CRITERIA), cases={})
    for case in core.CASES:
        actual = client.request('GET', '/api/ai/projects/1/test-cases/' + case['testId'])
        keys = ('title', 'description', 'preconditions', 'testData', 'expectedResult', 'tags',
                'status', 'testType', 'apiAutomationIds', 'uiAutomationIds')
        matching = all(actual.get(key) == case.get(key) for key in keys)
        step_keys = ('stepOrder', 'actionText', 'expectedText')
        matching = matching and [tuple(step.get(key) or '' for key in step_keys) for step in actual['steps']] == [
            tuple(step.get(key) or '' for key in step_keys) for step in case['steps']]
        checks['cases'][case['testId']] = matching and actual['featureId'] == core.FEATURE_ID and actual['acId'] == case['acKey']
    assert checks['documentationMatches'] and checks['criteriaMatch'] and all(checks['cases'].values()), checks
    return checks


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--export', type=Path)
    parser.add_argument('--base-url')
    parser.add_argument('--report', type=Path)
    args = parser.parse_args()
    if args.export:
        args.export.parent.mkdir(parents=True, exist_ok=True)
        args.export.write_text(json.dumps(payload(), ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
        print('Prepared 4 AC and 9 automated cases')
    if args.base_url:
        import os
        if not args.report:
            parser.error('--report is required with --base-url')
        token = os.environ.get('TCM_AI_TOKEN')
        if not token:
            parser.error('TCM_AI_TOKEN must be supplied securely through environment')
        client = core.TcmClient(args.base_url, token)
        report = core.sync(client)
        report['fullReadback'] = verify(client)
        args.report.parent.mkdir(parents=True, exist_ok=True)
        args.report.write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
        check = report['verification']
        assert check['documentationMatchesSource'] and check['allCasesPresent'] and check['requiredAcPresent']
        print(json.dumps({k: check[k] for k in ('managedAcCount', 'managedCaseCount', 'documentationMatchesSource', 'allCasesPresent')}))
