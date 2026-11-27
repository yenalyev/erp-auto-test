"""Extract exact ownership from successful POST evidence; never persist user passwords."""
import argparse
import json
from pathlib import Path
import re
from urllib.parse import urlparse

def walk(item):
    yield item
    for step in item.get('steps', []):
        yield from walk(step)

def build(directory):
    evidence = directory / 'allure-results'
    owned = {kind: {} for kind in ('storages', 'resources', 'equipment', 'users', 'receives')}
    for file in list(evidence.glob('*-result.json')) + list(evidence.glob('*-container.json')):
        result = json.loads(file.read_text(encoding='utf-8'))
        for root in [result] + result.get('befores', []) + result.get('afters', []):
            for step in walk(root):
                attachments = {a['name']: a['source'] for a in step.get('attachments', [])}
                if not {'HTTP Request', 'HTTP Response'} <= attachments.keys():
                    continue
                request = (evidence / attachments['HTTP Request']).read_text(encoding='utf-8')
                if not re.search(r'Request method:\s*POST\b', request):
                    continue
                uri = re.search(r'Request URI:\s*(\S+)', request)
                if not uri:
                    continue
                path = urlparse(uri[1]).path
                kind = next((kind for suffix, kind in (
                    ('/api/v1/storages', 'storages'), ('/api/v1/resources', 'resources'),
                    ('/api/v1/equipment', 'equipment'), ('/api/v1/users', 'users'),
                    ('/api/v1/relocations/receive', 'receives')) if path.endswith(suffix)), None)
                if kind is None:
                    continue
                response = (evidence / attachments['HTTP Response']).read_text(encoding='utf-8')
                if not re.match(r'HTTP/\S+ 2\d\d\b', response):
                    continue
                body = json.loads(response.split('\n\n', 1)[1])
                for value in body if isinstance(body, list) else [body]:
                    key = value.get('id', value.get('userId'))
                    item = dict(id=key, creationResponse=attachments['HTTP Response'])
                    if kind == 'users':
                        assert value['username'].startswith('autotest-permission-')
                        item['username'] = value['username']
                    elif kind == 'equipment':
                        assert value['name'].startswith('erp-test-equipment-')
                        item.update(name=value['name'], inventoryNumber=value['inventoryNumber'],
                                    originalStorageId=value['storage']['id'])
                    elif kind == 'receives':
                        item.update(senderId=value['sender']['id'], recipientId=value['recipient']['id'])
                    else:
                        assert value['name'].startswith('hist-tabs-access-')
                        item['name'] = value['name']
                    owned[kind][key] = item
    assert owned['storages'] and owned['equipment'] and owned['users']
    return dict(environment='dev', sourceBuild=str(directory.resolve()),
                **{kind: list(values.values()) for kind, values in owned.items()})

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('directory', type=Path)
    parser.add_argument('output', type=Path)
    args = parser.parse_args()
    data = build(args.directory)
    args.output.write_text(json.dumps(data, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    print(json.dumps({k: len(v) for k, v in data.items() if isinstance(v, list)}))
