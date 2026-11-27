"""Upsert approved v2 documentation, eight AC and 17 automated cases; never rewrite historical results."""
import argparse
import json
import os
from pathlib import Path
import re
import subprocess

import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
core.PROJECT_ID = 1
core.FEATURE_ID = 'REQ-PROD-RAW-BATCH'
core.FEATURE_PARENT_ID = 'REQ-WMS-013'
core.FEATURE_TITLE = 'Валідація партій готової продукції за попартійною сировиною'
core.FEATURE_DESCRIPTION = 'Одна партія кожного MANUAL-ресурсу в готовій партії. Погоджено 20.10.2026: UI може відправити POST; сервер має повернути 400 без зміни даних, форма пояснює конфлікт.'
core.FEATURE_MODULE = 'WMS'
core.FEATURE_PRIORITY = 'HIGH'
core.DOCUMENTATION_PATH = ROOT / 'docs/PRODUCTION_RAW_BATCH_VALIDATION.md'
requirements = (ROOT / 'docs/REQ-PROD-RAW-BATCH.md').read_text(encoding='utf-8-sig')
core.ACCEPTANCE_CRITERIA = re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', requirements, re.M)

methods = {}
for relative in ('functional/production/ProductionRawBatchValidationApiTest.java', 'ui/ProductionRawBatchValidationUiTest.java'):
    source = ROOT / 'src/test/java/com/erp/tests' / relative
    for case_id, method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void (\w+)\(', source.read_text(encoding='utf-8-sig')):
        methods[case_id] = source.stem + '#' + method

cases_text = (ROOT / 'docs/PRODUCTION_RAW_BATCH_TEST_CASES.md').read_text(encoding='utf-8-sig')
core.CASES = []
pattern = r'^### (TC-PRB-(?:API|UI)-\d{3}) — (.+?) \[([^\]]+)\]\n(.*?)(?=^### |^## |\Z)'
for case_id, title, labels, body in re.findall(pattern, cases_text, re.M | re.S):
    expected = re.search(r'^Очікування: (.+)$', body, re.M).group(1)
    steps = [dict(stepOrder=i, actionText=action, expectedText=expected)
             for i, action in enumerate(re.findall(r'^\d+\. (.+)$', body, re.M), 1)]
    is_ui = '-UI-' in case_id
    core.CASES.append(dict(
        testId=case_id, acKey=re.search(r'AC-\d+', labels).group(), title=title,
        description=f"{methods[case_id]}. Чинна редакція від 20.10.2026; docs/PRODUCTION_RAW_BATCH_VALIDATION.md. " + body.strip(),
        preconditions='ERP dev; ADMIN; власна локація, техкарта R1×10 + R2×5 → P×1; R1 MANUAL з A/B по 500, R2 FIFO; унікальний F; use.database=false. Для UI — власна зміна й Chromium.',
        testData='ProductionRawBatchFixture; усі випуски та власні довідники очищуються; дані користувача не змінюються.',
        steps=steps, expectedResult=expected, priority='CRITICAL' if 'Critical' in labels else 'HIGH',
        severity='MAJOR', status='ACTIVE', testType='UI' if is_ui else 'FUNCTIONAL',
        tags='production,raw-batch,manual,automated,dev,approved-2026-10-20',
        apiAutomationIds=[] if is_ui else [case_id], uiAutomationIds=[case_id] if is_ui else [],
    ))
assert len(core.ACCEPTANCE_CRITERIA) == 8
assert len(core.CASES) == 17 and len(methods) == 17
assert {case['acKey'] for case in core.CASES} == {key for key, _ in core.ACCEPTANCE_CRITERIA}


def payload():
    return dict(feature=dict(featureId=core.FEATURE_ID, parentFeatureId=core.FEATURE_PARENT_ID,
                            title=core.FEATURE_TITLE, description=core.FEATURE_DESCRIPTION,
                            documentation=core.DOCUMENTATION_PATH.read_text(encoding='utf-8'),
                            module=core.FEATURE_MODULE, priority=core.FEATURE_PRIORITY),
                acceptanceCriteria=[dict(acKey=key, text=text) for key, text in core.ACCEPTANCE_CRITERIA],
                cases=core.CASES)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--export', type=Path)
    parser.add_argument('--local', action='store_true')
    parser.add_argument('--report', type=Path)
    args = parser.parse_args()
    if args.export:
        args.export.parent.mkdir(parents=True, exist_ok=True)
        args.export.write_text(json.dumps(payload(), ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
        print('Prepared: 8 AC, 17 cases')
    if args.local:
        if not args.report:
            parser.error('--report required with --local')
        token = subprocess.run(['docker', 'exec', 'tcm-local-tcm-1', 'printenv', 'TCM_AI_TOKEN'],
                               check=True, capture_output=True, text=True).stdout.strip()
        if not token:
            raise RuntimeError('Local TCM AI token unavailable')
        report = core.sync(core.TcmClient('http://127.0.0.1:18100', token))
        verified = report['verification']
        assert verified['documentationMatchesSource'] and verified['allCasesPresent'] and verified['requiredAcPresent']
        args.report.parent.mkdir(parents=True, exist_ok=True)
        args.report.write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
        print(json.dumps({k: verified[k] for k in ('managedAcCount', 'managedCaseCount', 'documentationMatchesSource', 'allCasesPresent')}))
