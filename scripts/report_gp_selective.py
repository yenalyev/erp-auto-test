"""Preserve actual selective-regeneration TestNG, Allure and TCM evidence."""
import argparse
import collections
import json
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run', type=Path, required=True)
    parser.add_argument('--audit', type=Path, required=True)
    args = parser.parse_args()
    run = args.run.resolve()
    dest = args.audit.resolve()/run.name
    dest.mkdir(parents=True, exist_ok=True)
    source = ROOT/'src/test/java/com/erp/tests/ui/GlobalPlanSelectiveRegenerationTest.java'
    ids = {method: tid for tid, method in re.findall(
        r'@TestCaseId\("([^"]+)"\).*?public void (\w+)\(', source.read_text(encoding='utf-8'), re.S)}
    root = ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    tests, configurations = [], []
    for cls in root.findall('.//class'):
        for node in cls.findall('test-method'):
            row = dict(className=cls.get('name'), method=node.get('name'), status=node.get('status'),
                       durationMs=int(node.get('duration-ms', '0')), executedAt=node.get('started-at'),
                       errorMessage=(node.findtext('exception/message') or '').strip()[:6000] or None)
            if node.get('is-config') == 'true':
                configurations.append(row)
            else:
                row['testCaseId'] = ids[node.get('name')]
                tests.append(row)
    cases = [dict(testCaseId=r['testCaseId'], status='SKIPPED' if r['status']=='SKIP' else r['status'],
                  durationMs=r['durationMs'], executedAt=r['executedAt'][:19], errorMessage=r['errorMessage']) for r in tests]
    assert len(cases) == len({r['testCaseId'] for r in cases}), 'No aggregation of repeated invocations'
    evidence = dest/'evidence'
    evidence.mkdir(exist_ok=True)
    attachments, screenshots = set(), []

    def walk(node):
        for attachment in node.get('attachments', []):
            attachments.add(attachment['source'])
            if attachment.get('type') == 'image/png':
                screenshots.append(dict(name=attachment['name'], file=attachment['source']))
        for key in ('steps', 'befores', 'afters'):
            for child in node.get(key, []):
                walk(child)

    for file in (run/'allure-results').glob('*.json'):
        if file.name.endswith(('-result.json', '-container.json')):
            walk(json.loads(file.read_text(encoding='utf-8')))
            shutil.copyfile(file, evidence/file.name)
    for name in attachments:
        assert Path(name).name == name
        shutil.copyfile(run/'allure-results'/name, evidence/name)
    shutil.copyfile(run/'surefire-reports/testng-results.xml', dest/'testng.xml')
    for file in run.glob('gp-selective-*-owned.json'):
        shutil.copyfile(file, dest/file.name)
    failed_configs = [r for r in configurations if r['status']=='FAIL']
    data = dict(runDirectory=str(run), counts=dict(collections.Counter(r['status'] for r in tests)),
                invocations=tests, configurationFailures=failed_configs,
                cleanup=[r for r in configurations if r['method']=='cleanupSelective'], screenshots=screenshots)
    (dest/'results.json').write_text(json.dumps(data, ensure_ascii=False, indent=2), encoding='utf-8')
    body = dict(projectId=1, remoteRunId=run.name, environment='dev', suite='global-plan-selective-regeneration',
                runName='Вибірковий перерахунок глобального плану — '+run.name, results=cases)
    (dest/'tcm-import.json').write_text(json.dumps(body, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(run=run.name, counts=data['counts'], configurationFailures=len(failed_configs),
                          cleanup=[r['status'] for r in data['cleanup']], screenshots=len(screenshots))))


if __name__ == '__main__':
    main()
