"""Collect actual CPMA-1065 TestNG results and scoped Allure evidence."""
import json
from pathlib import Path
import shutil
import sys
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-19/cpma-1065-r1'
IDS = dict(testDirectIssueOfTrackedResource='TC-RVW-BOM-001',
           testSelfProducedProductWithTrackedComponent='TC-RVW-BOM-002',
           testInventoryCreatedProductFallsBackToHistoricalTechMap='TC-RVW-BOM-031',
           testInventoryFallbackWithThreeDayOldMap='TC-RVW-BOM-038',
           inventorySameDayMapIsVisibleByComponent='TC-UI-RVW-BOM-001')

def collect(attempt, allure_dir):
    build = ROOT / 'target/cpma-1065-dev-r1'
    tree = ET.parse(build / 'surefire-reports/testng-results.xml')
    out = AUDIT / attempt
    out.mkdir(parents=True, exist_ok=True)
    lines = ['# Actual TestNG results: ' + attempt, '', '```xml',
             ET.tostring(tree.getroot(), encoding='unicode'), '```', '']
    (out / 'testng-results.md').write_text('\n'.join(lines), encoding='utf-8')
    results = []
    config = []
    for method in tree.findall('.//test-method'):
        error = method.findtext('exception/message', default='').strip()
        if method.get('is-config') == 'true':
            if method.get('status') == 'FAIL': config.append(dict(method=method.get('name'), error=error))
            continue
        name = method.get('name')
        if name not in IDS: continue
        results.append(dict(testCaseId=IDS[name], status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[method.get('status')],
                            durationMs=int(method.get('duration-ms', '0')), errorMessage=error or None,
                            executedAt=method.get('started-at', '')[:19]))
    def walk(node, source):
        if isinstance(node, dict):
            for a in node.get('attachments', []):
                file = source / a['source']
                if not file.exists(): continue
                if file.suffix == '.png': shutil.copy2(file, out / file.name)
                elif 'CPMA-1065' in a.get('name', ''):
                    (out / (file.name + '.md')).write_text('# '+a['name']+'\n\n```\n'+file.read_text(encoding='utf-8')+'\n```\n', encoding='utf-8')
            for key, value in node.items():
                if key != 'attachments': walk(value, source)
        elif isinstance(node, list):
            for v in node: walk(v, source)
    source = build / allure_dir
    for file in source.glob('*.json'):
        walk(json.loads(file.read_text(encoding='utf-8')), source)
    (out / 'summary.md').write_text('# Execution summary\n\n```json\n'+json.dumps(dict(results=results,configurationFailures=config),ensure_ascii=False,indent=2)+'\n```\n', encoding='utf-8')
    payload = dict(remoteRunId='cpma1065-dev-20261219-'+attempt,runName='CPMA-1065 '+attempt,
                   environment='dev', suite='resource-viewer', results=results)
    dest = ROOT / '.tmp' / ('cpma1065-'+attempt+'-payload.json')
    dest.write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(attempt=attempt,results=[(r['testCaseId'],r['status']) for r in results],configurationFailures=len(config))))

if __name__ == '__main__': collect(sys.argv[1], sys.argv[2])
