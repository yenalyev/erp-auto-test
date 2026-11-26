"""Recover exact ownership solely from successful creation responses of one run."""
import json
import re
import sys
from pathlib import Path
from urllib.parse import urlparse

def steps(node):
    yield node
    for step in node.get('steps', []):
        yield from steps(step)

source = Path(sys.argv[1]) / 'allure-results'
owned = {key: {} for key in ['storages', 'resources', 'relocations', 'users']}
for file in [*source.glob('*-result.json'), *source.glob('*-container.json')]:
    result = json.loads(file.read_text(encoding='utf-8'))
    for root in [result, *result.get('befores', []), *result.get('afters', [])]:
        for step in steps(root):
            attachments = {a['name']: a['source'] for a in step.get('attachments', [])}
            if not {'HTTP Request', 'HTTP Response'}.issubset(attachments):
                continue
            request = (source / attachments['HTTP Request']).read_text(encoding='utf-8')
            response = (source / attachments['HTTP Response']).read_text(encoding='utf-8')
            if not re.search(r'Request method:\s*POST\b', request) or not re.match(r'HTTP/\S+ 2\d\d\b', response):
                continue
            match = re.search(r'Request URI:\s*(\S+)', request)
            if not match:
                continue
            path = urlparse(match[1]).path
            kind = next((kind for suffix, kind in [('/storages', 'storages'), ('/resources', 'resources'),
                        ('/relocations/send', 'relocations'), ('/users', 'users')] if path.endswith('/api/v1' + suffix)), None)
            body = re.search(r'\n\s*\n(\{.*\})\s*$', response, re.S)
            if not kind or not body:
                continue
            value = json.loads(body[1])
            if kind in ['storages', 'resources']:
                assert value['name'].startswith('bat-rel-')
                entry = {'id': value['id'], 'name': value['name']}
            elif kind == 'users':
                username = re.search(r'"username"\s*:\s*"([^"]+)"', request)[1]
                assert username.startswith('autotest-unit-komirnik-')
                entry = {'id': value['userId'], 'username': username}
            else:
                assert value['description'].startswith('TC-BAT-REL-')
                entry = {'id': value['id'], 'description': value['description'],
                         'senderId': value['sender']['id'], 'recipientId': value['recipient']['id']}
            owned[kind][entry['id']] = entry
manifest = {'environment': 'dev', 'sourceBuild': str(Path(sys.argv[1]).resolve()),
            **{key: list(values.values()) for key, values in owned.items()}}
assert len(manifest['users']) >= 1
assert len(manifest['storages']) == 7 * len(manifest['users'])
assert len(manifest['relocations']) == 5 * len(manifest['users'])
Path(sys.argv[2]).write_text(json.dumps(manifest, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
print(json.dumps({key: len(values) for key, values in owned.items()}))
