"""Preserve actual TestNG/Allure results, configuration failures, cleanup and screenshots."""
import argparse
from collections import Counter
from datetime import datetime, timezone, timedelta
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-23/product-weight-20261123-r1'


def nodes(root):
    yield root
    for key in ('steps', 'befores', 'afters'):
        for child in root.get(key, []):
            yield from nodes(child)


def collect(run_dir):
    evidence = AUDIT / run_dir.name
    evidence.mkdir(parents=True, exist_ok=True)
    source = run_dir / 'allure-results'
    shutil.copytree(source, evidence / 'allure-results', dirs_exist_ok=True)
    xml_path = run_dir / 'surefire-reports/testng-results.xml'
    shutil.copy2(xml_path, evidence / 'testng-results.xml')
    results = []
    for path in sorted(source.glob('*-result.json')):
        result = json.loads(path.read_text(encoding='utf-8'))
        match = re.search(r'TC-RES-WEIGHT-(?:API|UI)-\d+', result['name'])
        if not match:
            continue
        results.append(dict(testCaseId=match.group(), method=result.get('fullName'),
            status={'passed': 'PASS', 'failed': 'FAIL', 'broken': 'BLOCKED', 'skipped': 'SKIPPED'}[result['status']],
            durationMs=result['stop'] - result['start'],
            executedAt=datetime.fromtimestamp(result['start']/1000, timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),
            errorMessage=result.get('statusDetails', {}).get('message'),
            evidence=str((evidence / 'allure-results' / path.name).relative_to(ROOT))))
    assert len(results) == len({r['testCaseId'] for r in results}), 'Duplicate actual result IDs'
    xml = ET.parse(xml_path)
    configs = [dict(name=m.attrib.get('name'), status=m.attrib.get('status'),
                    message=''.join(m.find('exception/message').itertext()).strip() if m.find('exception/message') is not None else '')
               for m in xml.findall('.//test-method') if m.get('is-config') == 'true' and m.get('status') != 'PASS']
    cleanups = []
    screenshots = []
    for path in source.glob('*-container.json'):
        container = json.loads(path.read_text(encoding='utf-8'))
        for node in nodes(container):
            if node.get('name') == 'cleanupWeightData':
                verified = [a['name'] for child in nodes(node) for a in child.get('attachments', []) if a['name'].startswith('Cleanup verified')]
                cleanups.append(dict(container=path.name, status=node.get('status'), verified=verified))
    for path in source.glob('*-result.json'):
        result = json.loads(path.read_text(encoding='utf-8'))
        for node in nodes(result):
            screenshots.extend(dict(test=result['name'], name=a['name'], path=str((evidence / 'allure-results' / a['source']).relative_to(ROOT)))
                for a in node.get('attachments', []) if a['source'].endswith('.png'))
    payload = dict(remoteRunId=run_dir.name, runName='Вага виробів — dev — ' + run_dir.name,
                   environment='dev', suite='product-weight', buildName=run_dir.name,
                   results=[{k: v for k, v in r.items() if k not in ('evidence', 'method')} for r in results])
    summary = dict(runDirectory=str(run_dir), counts=dict(Counter(r['status'] for r in results)), results=results,
                   configurationFailures=configs, cleanup=cleanups, screenshots=screenshots,
                   testngTotals=xml.getroot().attrib)
    (AUDIT / (run_dir.name + '-results.json')).write_text(json.dumps(summary, ensure_ascii=False, indent=2), encoding='utf-8')
    (AUDIT / (run_dir.name + '-run-payload.json')).write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(run=run_dir.name, counts=summary['counts'], configs=configs,
                          cleanup=[dict(status=c['status'], verified=len(c['verified'])) for c in cleanups], screenshots=len(screenshots)), ensure_ascii=True))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run_dir', type=Path)
    collect(parser.parse_args().run_dir.resolve())
