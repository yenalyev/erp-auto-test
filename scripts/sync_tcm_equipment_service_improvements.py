"""Group existing evidence in two child improvements without moving cases or importing runs."""
import argparse
import hashlib
import json
import socket
import tomllib
from concurrent.futures import ThreadPoolExecutor
from functools import lru_cache
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/equipment-service-requests-improvements-r1'
BASE = '/api/ai/projects/1'
PARENT = 'REQ-EQU-SREQ'
MARKER = '\n\n[IMPROVEMENT ASSOCIATION]\n'
socket.getaddrinfo = lru_cache(maxsize=64)(socket.getaddrinfo)


def read(path):
    return json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])


def save(name, obj):
    (AUDIT / (name + '.md')).write_text(
        '# TCM classification evidence\n\n```json\n'
        + json.dumps(obj, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def batch(client, tids, history=False):
    suffix = '/results' if history else ''
    with ThreadPoolExecutor(max_workers=4) as pool:
        rows = list(pool.map(lambda tid: client.request('GET', BASE + '/test-cases/' + tid + suffix), tids))
    return dict(zip(tids, rows))


def case_body(case, group, feature, url):
    original = (case.get('description') or '').split(MARKER)[0]
    role = 'основна перевірка імпруву' if case['testId'] in group['directCases'] else 'суміжна позитивна регресія'
    description = original + MARKER + (
        f"Імпрув: {group['id']} — {group['title']}; {role}.\n"
        f"Запис: {url}/features/{feature['id']}\n"
        f"Первинний зв’язок {PARENT} → {case['acId']} → {case['testId']} та автоматизація збережені. "
        'Класифікація не змінює очікувань, фактичного статусу чи історії виконань.'
    )
    tags = list(dict.fromkeys(t.strip() for t in (case.get('tags') or '').split(',') if t.strip()))
    for tag in ['improvement', group['id'].lower()]:
        if tag not in tags:
            tags.append(tag)
    return dict(title=case['title'], description=description, tags=','.join(tags))


def feature_document(group, feature, cases, parent, url):
    text = (ROOT / group['document']).read_text(encoding='utf-8')
    text += f"\n### Прив’язки в цьому TCM\n\nБатьківський REQ: [{PARENT}]({url}/features/{parent['id']}). "
    text += 'Кейси залишені у вихідних AC; таблиця є зв’язком імпруву з чинними кейсами, без дублювання.\n\n'
    text += '| TC | Вихідний AC | Обсяг | Фактичний статус |\n|---|---|---|---|\n'
    for tid in group['directCases'] + group['regressionCases']:
        c = cases[tid]
        role = 'Основна перевірка' if tid in group['directCases'] else 'Суміжна регресія'
        text += f"| [{tid}]({url}/test-cases/{c['id']}) | {PARENT}/{c['acId']} | {role} | {c['executionStatus']} |\n"
    text += '\nФакти FAIL/PASS належать попереднім ERP dev виконанням. Нового прогону для зміни класифікації немає.\n'
    return text


def parent_document(groups, features, url):
    text = (ROOT / 'docs/REQ-EQU-SREQ.md').read_text(encoding='utf-8')
    text += '\n## Записи імпрувів у цьому TCM\n\n'
    for group in groups:
        text += f"- [{group['id']}]({url}/features/{features[group['id']]['id']}) — {group['title']}.\n"
    return text


def verify_local_evidence():
    before = read(AUDIT / 'preserved-evidence-before.md')
    actual = {p: hashlib.sha256((ROOT / p).read_bytes()).hexdigest() for p in before['files']}
    assert actual == before['files'], 'Historical evidence or test code changed'
    save('preserved-evidence-verified', dict(files=actual, count=len(actual), readbackVerified=True))


def sync(client, label, mode):
    groups = read(AUDIT / 'improvements.md')['groups']
    latest = read(AUDIT / 'combined-latest-results.md')
    tids = sorted(list(latest['latest']) + ['TC-EQU-SREQ-API-002'])
    assert len(tids) == 37
    associations = {tid: group for group in groups for tid in group['directCases'] + group['regressionCases']}
    assert len(associations) == 11
    snapshot = AUDIT / (label + '-before.md')
    if not snapshot.exists():
        assert mode == 'sync', 'Run sync before verify'
        parent = client.request('GET', BASE + '/features/' + PARENT)
        cases = batch(client, tids)
        histories = batch(client, tids, history=True)
        existing = {g['id']: client.get_optional(BASE + '/features/' + g['id']) for g in groups}
        save(label + '-before', dict(endpoint=client.base_url, parent=parent, cases=cases, histories=histories, improvements=existing))
        print(label, 'original 37 cases and complete histories saved', flush=True)
    before = read(snapshot)
    assert before['endpoint'] == client.base_url
    parent = client.request('GET', BASE + '/features/' + PARENT)
    cases = batch(client, tids)
    features = {}
    for group in groups:
        path = BASE + '/features/' + group['id']
        feature = client.get_optional(path)
        if feature is None:
            assert mode == 'sync', group['id']
            client.request('POST', BASE + '/features', dict(
                featureId=group['id'], module='EQU', parentFeatureId=PARENT,
                title=group['title'], description=group['description'], priority='HIGH',
                documentation=(ROOT / group['document']).read_text(encoding='utf-8')))
            feature = client.request('GET', path)
        features[group['id']] = feature
    for group in groups:
        feature = features[group['id']]
        body = dict(title=group['title'], description=group['description'], parentFeatureId=PARENT,
                    documentation=feature_document(group, feature, cases, parent, client.base_url))
        if mode == 'sync' and any(feature.get(k) != v for k, v in body.items()):
            client.request('PUT', BASE + '/features/' + group['id'], body)
        saved = client.request('GET', BASE + '/features/' + group['id'])
        for k, v in body.items():
            assert saved[k] == v, (group['id'], k)
        assert saved['parentFeatureId'] == PARENT
        features[group['id']] = saved
    documentation = parent_document(groups, features, client.base_url)
    if mode == 'sync' and parent['documentation'] != documentation:
        client.request('PUT', BASE + '/features/' + PARENT, dict(documentation=documentation))
    for tid, group in associations.items():
        body = case_body(before['cases'][tid], group, features[group['id']], client.base_url)
        if mode == 'sync' and any(cases[tid].get(k) != v for k, v in body.items()):
            client.request('PUT', BASE + '/test-cases/' + tid, body)
    after = batch(client, tids)
    histories = batch(client, tids, history=True)
    assert histories == before['histories'], 'Execution history changed'
    for tid, old in before['cases'].items():
        changed = {k for k in set(old) | set(after[tid]) if old.get(k) != after[tid].get(k)}
        if tid in associations:
            assert changed <= {'description', 'tags', 'updatedAt'}, (tid, changed)
            body = case_body(old, associations[tid], features[associations[tid]['id']], client.base_url)
            for k, v in body.items():
                assert after[tid][k] == v, (tid, k)
        else:
            assert not changed, (tid, changed)
        if tid in latest['latest']:
            assert after[tid]['executionStatus'] == latest['latest'][tid]['status'], tid
            assert after[tid]['automation'] and after[tid]['status'] == 'ACTIVE'
        else:
            assert after[tid]['status'] == 'DEPRECATED' and not after[tid]['automation']
    saved_parent = client.request('GET', BASE + '/features/' + PARENT)
    assert saved_parent['documentation'] == documentation
    assert saved_parent['acceptanceCriteria'] == before['parent']['acceptanceCriteria'], 'Original AC changed'
    assert {k: v for k, v in saved_parent.items() if k != 'documentation'} == {
        k: v for k, v in before['parent'].items() if k != 'documentation'}
    verified = dict(endpoint=client.base_url, parent=saved_parent, improvements=features, cases=after,
                    histories=histories, counts=latest['counts'], associations=associations,
                    originalPrimaryLinksPreserved=True, executionHistoryUnchanged=True, readbackVerified=True)
    save(label + '-classification-verified', verified)
    print(label, 'verified 2 improvements, 11 backlinks, 37 original cases/histories;', latest['counts'], flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('mode', choices=['sync', 'verify'])
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    args = p.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    key, url = ('tcm-ai-prod', 'http://tcm.local') if args.environment == 'production' else ('tcm-ai', 'http://localhost:18100')
    verify_local_evidence()
    sync(TcmClient(url, config['mcp_servers'][key]['env']['TCM_AI_TOKEN']), args.environment, args.mode)
