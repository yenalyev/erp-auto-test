"""Collect actual TestNG/Allure evidence and idempotent TCM run payloads (no credentials)."""
import json
import shutil
import xml.etree.ElementTree as ET
from datetime import datetime, timezone, timedelta
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / 'docs/audits/2026-10-30'
METHOD_IDS = {
    'sidebarAndBothTabs': 'TC-FMAP-UI-001',
    'ammoEditPencilOpensForm': 'TC-FMAP-UI-014',
    'initiatorEditPencilOpensForm': 'TC-FMAP-UI-015',
    'ammoCreateCategoryFilter': 'TC-FMAP-UI-020',
    'initiatorCreateCategoryFilter': 'TC-FMAP-UI-021',
    'ammoEditCategoryFilter': 'TC-FMAP-UI-022',
    'initiatorEditCategoryFilter': 'TC-FMAP-UI-023',
    'ammoKeyboardCategoryFilterBothForms': 'TC-FMAP-UI-024',
    'initiatorKeyboardCategoryFilterBothForms': 'TC-FMAP-UI-025',
}

def attachments(node):
    yield from node.get('attachments', [])
    for key in ('steps', 'befores', 'afters'):
        for child in node.get(key, []):
            yield from attachments(child)

def main():
    summaries, groups = [], []
    for number in (1, 2, 3, 4, 5, 6):
        run_id = f'faita-category-dev-20261030-0{number}'
        build = ROOT / 'target' / run_id
        xml_file = build / 'surefire-reports/testng-results.xml'
        if not xml_file.exists():
            continue
        xml = ET.parse(xml_file).getroot()
        evidence = AUDIT / (run_id + '-evidence')
        evidence.mkdir(parents=True, exist_ok=True)
        shutil.copy2(xml_file, AUDIT / (run_id + '-testng.xml'))
        summary = {'runId': run_id, 'testng': xml.attrib, 'results': [], 'cleanup': [],
            'configurationFailures': [m.attrib for m in xml.findall('.//test-method')
                if m.get('is-config') == 'true' and m.get('status') in ('FAIL', 'SKIP')]}
        grouped = {}
        allure = build / 'allure-results'
        for path in allure.glob('*.json'):
            data = json.loads(path.read_text(encoding='utf-8'))
            for item in attachments(data):
                source = allure / item['source']
                if not source.exists():
                    continue
                if item.get('type') == 'image/png' or 'search evidence' in item.get('name', '') or 'popup accessibility evidence' in item.get('name', ''):
                    shutil.copy2(source, evidence / source.name)
                if item.get('name') == 'Category filter cleanup':
                    summary['cleanup'].append(source.read_text(encoding='utf-8'))
                    shutil.copy2(source, evidence / source.name)
            if not path.name.endswith('-result.json'):
                continue
            method = data['fullName'].split('.')[-1]
            test_id = METHOD_IDS.get(method)
            if not test_id:
                continue
            feature = 'REQ-FAITA-MAP' if test_id == 'TC-FMAP-UI-001' else 'REQ-FAITA-MAP-' + (
                'AMMO' if test_id in ('TC-FMAP-UI-014', 'TC-FMAP-UI-020', 'TC-FMAP-UI-022', 'TC-FMAP-UI-024') else 'INIT')
            status = {'passed': 'PASS', 'failed': 'FAIL', 'broken': 'FAIL', 'skipped': 'SKIPPED'}[data['status']]
            message = data.get('statusDetails', {}).get('message')
            if number == 2 and test_id == 'TC-FMAP-UI-024':
                message = 'Test helper error: Escape dismissed parent dialog; corrected and retested in execution 03. ' + (message or '')
            if number in (3, 4, 5) and test_id in ('TC-FMAP-UI-024', 'TC-FMAP-UI-025'):
                message = 'Successive multi-select search blocked; explicit open state/key events did not resolve missing accessible option. See DOM diagnostic execution 06. ' + (message or '')
            item = {'testCaseId': test_id, 'status': status, 'durationMs': data['stop'] - data['start'],
                'executedAt': datetime.fromtimestamp(data['start'] / 1000, timezone(timedelta(hours=2)))
                    .replace(tzinfo=None).isoformat(timespec='seconds'), 'errorMessage': message}
            grouped.setdefault(feature, []).append(item)
            summary['results'].append({**item, 'method': method,
                'evidence': [a for a in attachments(data) if a.get('type') == 'image/png' or 'search evidence' in a.get('name', '') or 'popup accessibility evidence' in a.get('name', '')],
                'trace': data.get('statusDetails', {}).get('trace')})
            for attachment in attachments(data):
                if attachment.get('type') == 'image/png' and 'failure' in attachment.get('name', ''):
                    shutil.copy2(allure / attachment['source'], evidence / (test_id + '-failure.png'))
        for feature, results in grouped.items():
            groups.append({'businessFeatureId': feature, 'projectId': 1,
                'remoteRunId': run_id + '-' + feature.rsplit('-', 1)[-1].lower(),
                'runName': run_id + ' / ' + feature, 'suite': 'faita-mapping-categories',
                'environment': 'dev', 'buildName': 'dev deployed 2026-10-30',
                'results': sorted(results, key=lambda r: r['testCaseId'])})
        (AUDIT / (run_id + '-results.json')).write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
        summaries.append(summary)
    (AUDIT / 'faita-category-tcm-runs.json').write_text(json.dumps(groups, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps([{'runId': s['runId'], 'counts': s['testng'], 'cleanup': s['cleanup'],
        'configurationFailures': s['configurationFailures'],
        'cases': [(r['testCaseId'], r['status']) for r in s['results']]} for s in summaries], ensure_ascii=True))

if __name__ == '__main__':
    main()
