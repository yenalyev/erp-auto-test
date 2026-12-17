"""Read current transport requirements at the explicitly configured TCM endpoints."""
import json
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
from sync_tcm_product_weight import client

AUDIT = Path(__file__).resolve().parents[1] / 'docs/audits/2026-12-17/transport-location-scope-r1'

def check(env):
    try:
        c = client(env)
        feature = c.request('GET', '/api/ai/projects/1/features/REQ-LOG-TR')
        data = dict(endpoint=c.base_url, feature=feature)
        print(env, c.base_url, 'feature', feature['id'], flush=True)
    except Exception as e:
        data = dict(error=str(e))
        print(env, type(e).__name__, str(e), flush=True)
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (env + '-contract-before.md')).write_text(
        '# TCM contract before\n\n```json\n' + json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

if __name__ == '__main__':
    list(ThreadPoolExecutor(2).map(check, ['production', 'stage']))
