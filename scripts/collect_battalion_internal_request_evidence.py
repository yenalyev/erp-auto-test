"""Collect actual TestNG/Allure outcomes and screenshots as reviewable audit evidence."""
import argparse
import collections
import json
import pathlib
import shutil
import re
import xml.etree.ElementTree as ET
from sync_tcm_battalion_internal_requests import AUDIT, save


def attachments(node):
    yield from node.get('attachments', [])
    for step in node.get('steps', []):
        yield from attachments(step)


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--run-dir', type=pathlib.Path, required=True)
    parser.add_argument('--allure-dir', type=pathlib.Path)
    parser.add_argument('--label', required=True)
    args = parser.parse_args()
    xml_path = args.run_dir / 'surefire-reports/testng-results.xml'
    root = ET.parse(xml_path).getroot()
    methods = []
    configs = []
    for cls in root.findall('.//class'):
        for method in cls.findall('test-method'):
            item = dict(className=cls.get('name'), method=method.get('name'),
                status=method.get('status'), durationMs=int(method.get('duration-ms', '0')),
                startedAt=method.get('started-at'), error=method.findtext('exception/message'))
            (configs if method.get('is-config') == 'true' else methods).append(item)
    results = []
    screenshots = []
    concurrency = []
    http = []
    archived = {}
    if args.allure_dir and args.allure_dir.exists():
        destination = AUDIT / args.label / 'screenshots'
        destination.mkdir(parents=True, exist_ok=True)
        for path in args.allure_dir.glob('*-result.json'):
            data = json.loads(path.read_text(encoding='utf-8'))
            results.append(dict(name=data.get('name'), fullName=data.get('fullName'),
                status=data.get('status'), details=data.get('statusDetails', {}).get('message')))
            for attached in attachments(data):
                if attached.get('name') == 'Concurrent client intervals':
                    concurrency.append(dict(test=data.get('name'),
                        intervals=(args.allure_dir / attached['source']).read_text(encoding='utf-8')))
                if attached.get('type') != 'image/png':
                    continue
                source = args.allure_dir / attached['source']
                if source.exists():
                    shutil.copy2(source, destination / source.name)
                    screenshots.append(dict(name=attached['name'], file=str((destination / source.name).relative_to(AUDIT))))
        def request_evidence(node, test):
            pairs = {a['name']: a['source'] for a in node.get('attachments', [])
                if a['name'] in ('HTTP Request', 'HTTP Response')}
            if len(pairs) == 2:
                request = (args.allure_dir / pairs['HTTP Request']).read_text(encoding='utf-8')
                response = (args.allure_dir / pairs['HTTP Response']).read_text(encoding='utf-8')
                uri = re.search(r'Request URI:\s*(\S+)', request)
                method = re.search(r'Request method:\s*(\w+)', request)
                if uri and any(x in uri[1] for x in ['/location-requests', '/relocations']):
                    http.append(dict(test=test, method=method[1] if method else None, uri=uri[1],
                        responseStatus=response.splitlines()[0],
                        responseBody=response.split('\n\n', 1)[-1]))
                if uri and method and method[1] == 'GET' and re.search(r'/api/v1/(storages|resources)/\d+$', uri[1]):
                    try:
                        body = json.loads(response.split('\n\n', 1)[-1])
                        if body.get('active') is False and body.get('name', '').startswith(('bir-', 'bat-rel-')):
                            archived[uri[1]] = dict(id=body['id'], name=body['name'], active=False, uri=uri[1])
                    except (ValueError, AttributeError):
                        pass
            for step in node.get('steps', []):
                request_evidence(step, test)
        for path in args.allure_dir.glob('*-result.json'):
            result = json.loads(path.read_text(encoding='utf-8'))
            request_evidence(result, result.get('name'))
        for path in args.allure_dir.glob('*-container.json'):
            container = json.loads(path.read_text(encoding='utf-8'))
            for fixture in container.get('afters', []):
                request_evidence(fixture, 'cleanup: ' + fixture.get('name', ''))
    summary = dict(testngSummary=root.attrib,
        testsByStatus=dict(collections.Counter(m['status'] for m in methods)),
        configurationFailures=[c for c in configs if c['status'] != 'PASS'],
        cleanup=[c for c in configs if any(key in c['method'].lower() for key in ['cleanup', 'closescenario'])],
        methods=methods, allureResults=results, screenshots=screenshots,
        concurrencyEvidence=concurrency, featureHttpEvidence=http,
        archivedOwnedEntities=list(archived.values()))
    save(args.label + '-results', summary)
    print(json.dumps({k: summary[k] for k in ['testngSummary', 'testsByStatus', 'configurationFailures']}, ensure_ascii=True))
