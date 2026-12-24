"""Read back existing transport runs without creating a synthetic execution."""
import json
import socket
from concurrent.futures import ThreadPoolExecutor
from functools import lru_cache
from pathlib import Path
from sync_tcm_product_weight import client

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / 'docs/audits/2026-12-19/transport-custom-visibility-r1'
DEST = ROOT / 'docs/audits/2026-12-19/transport-custom-visibility-verify-r1'
PREFIX = '/api/ai/projects/1'
socket.getaddrinfo = lru_cache(maxsize=32)(socket.getaddrinfo)


def load_markdown(path):
    text = path.read_text(encoding='utf-8')
    return json.loads(text[text.index('{'):text.rindex('}') + 1])


def verify(environment):
    c = client(environment)
    latest = {}
    runs = []
    for name in ('transport-custom-dev-r2', 'transport-custom-dev-r3'):
        expected = load_markdown(SOURCE / (name + '-actual-results.md'))['payload']
        previous = load_markdown(SOURCE / (environment + '-' + name + '-run-readback.md'))['run']
        run = c.request('GET', PREFIX + '/test-runs/' + str(previous['id']))
        assert run['environment'] == 'dev'
        actual = {item['testId']: item['status'] for item in run['items']}
        wanted = {item['testCaseId']: item['status'] for item in expected['results']}
        assert actual == wanted, (environment, name, actual, wanted)
        latest.update(wanted)
        runs.append(run)
    assert len(latest) == 22
    cases = []
    for test_id, status in latest.items():
        case = c.request('GET', PREFIX + '/test-cases/' + test_id)
        assert case['executionStatus'] == status and case['automation'], test_id
        assert case['featureId'] == 'REQ-LOG-TR', test_id
        cases.append(case)
    feature = c.request('GET', PREFIX + '/features/REQ-LOG-TR')
    assert feature['documentation'] == (ROOT / 'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    evidence = dict(endpoint=c.base_url, verified=True, newExecution=False,
                    feature=feature, cases=cases, runs=runs, latest=latest)
    DEST.mkdir(parents=True, exist_ok=True)
    (DEST / (environment + '-execution-readback.md')).write_text(
        '# Existing executions verified\n\n```json\n' + json.dumps(evidence, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(environment, 'verified: 22 case statuses and 2 existing runs', flush=True)


if __name__ == '__main__':
    list(ThreadPoolExecutor(2).map(verify, ('production', 'stage')))
