"""Deploy tests through the existing local runner's image-build phase and track its scoped dev run."""
import argparse
from datetime import datetime, timezone
import hashlib
import json
from pathlib import Path
import subprocess
import urllib.request

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-20'
STATE = AUDIT / 'production-raw-batch-deployment.json'


def secret(container, key):
    value = subprocess.run(['docker', 'exec', container, 'printenv', key], capture_output=True, text=True, check=True).stdout.strip()
    if not value:
        raise RuntimeError('Configured service token unavailable')
    return value


def request(base, path, token, header, body=None):
    data = None if body is None else json.dumps(body).encode('utf-8')
    req = urllib.request.Request(base + path, data=data,
        headers={header: token, 'Content-Type': 'application/json'}, method='GET' if body is None else 'POST')
    with urllib.request.urlopen(req, timeout=30) as response:
        return json.load(response)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('action', choices=['start', 'status'])
    args = parser.parse_args()
    runner_token = secret('tcm-local-test-runner-1', 'RUNNER_API_TOKEN')
    runner_url = 'http://127.0.0.1:18103'
    if args.action == 'start':
        if STATE.exists():
            raise RuntimeError('Deployment state already exists; use status instead of starting a duplicate run')
        tcm_token = secret('tcm-local-tcm-1', 'TCM_AI_TOKEN')
        feature = request('http://127.0.0.1:18100', '/api/ai/projects/1/features/REQ-PROD-RAW-BATCH', tcm_token, 'X-TCM-Ai-Token')
        suites = request(runner_url, '/api/v1/suites', runner_token, 'X-Runner-Api-Token')
        if 'production' not in suites:
            raise RuntimeError('Production suite is not allowed by this runner')
        run_request = dict(env='dev', suite='production', projectId=1, featureId=feature['id'],
                           triggeredBy='approved-raw-batch-behavior-2026-10-20')
        # Persist intent before POST. Unknown outcomes require inspection rather than an automatic duplicate.
        state = dict(createdAt=datetime.now(timezone.utc).isoformat(), request=run_request,
                     featureId=feature['featureId'], sourceHashes={})
        for path in ('Dockerfile', 'pom.xml', 'src/main/java/com/erp/fixtures/ProductionRawBatchFixture.java',
                     'src/test/java/com/erp/tests/ui/ProductionRawBatchValidationUiTest.java',
                     'src/test/java/com/erp/tests/functional/production/ProductionRawBatchValidationApiTest.java',
                     'src/test/resources/suites/production.xml'):
            state['sourceHashes'][path] = hashlib.sha256((ROOT/path).read_bytes()).hexdigest()
        AUDIT.mkdir(parents=True, exist_ok=True)
        STATE.write_text(json.dumps(state, indent=2) + '\n', encoding='utf-8')
        created = request(runner_url, '/api/v1/runs', runner_token, 'X-Runner-Api-Token', run_request)
        state['created'] = created
        STATE.write_text(json.dumps(state, indent=2) + '\n', encoding='utf-8')
        print(json.dumps(created))
    else:
        state = json.loads(STATE.read_text(encoding='utf-8'))
        run_id = state['created']['runId']
        status = request(runner_url, '/api/v1/runs/' + run_id, runner_token, 'X-Runner-Api-Token')
        state['latestStatus'] = status
        STATE.write_text(json.dumps(state, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
        # Keep credentials and raw execution environment out of the output.
        print(json.dumps({key: status.get(key) for key in
            ('runId', 'status', 'phase', 'exitCode', 'importConfirmed', 'progress', 'errorMessage')}, ensure_ascii=False))
