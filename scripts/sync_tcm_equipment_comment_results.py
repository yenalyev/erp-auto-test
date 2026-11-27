"""Build/import actual equipment-comment results with a stable per-attempt run identity."""
import argparse
import json
import re
import tomllib
from collections import defaultdict
from datetime import datetime
from zoneinfo import ZoneInfo
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_mshp_excel import import_run

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-28'

def main():
    global AUDIT
    parser = argparse.ArgumentParser()
    parser.add_argument('--run', required=True)
    parser.add_argument('--import-local', action='store_true')
    parser.add_argument('--archive-only', action='store_true')
    parser.add_argument('--audit-dir', type=Path, default=AUDIT)
    parser.add_argument('--remote-run-id')
    parser.add_argument('--run-name')
    parser.add_argument('--suite')
    args = parser.parse_args()
    AUDIT = args.audit_dir
    summary = json.loads((AUDIT / f'equipment-comments-{args.run}-summary.json').read_text(encoding='utf-8'))
    payload = json.loads((AUDIT / 'equipment-comments-tcm-payload.json').read_text(encoding='utf-8'))
    mapping = {re.search(r'#(\w+)', c['description'])[1]: c['testId'] for c in payload['cases']}
    if args.archive_only: mapping = {'archivesRetiredModelAndPreservesHistory': 'TC-EQA-API-001'}
    groups = defaultdict(list)
    for method in summary['methods']:
        if not method['config'] and method['method'] in mapping: groups[mapping[method['method']]].append(method)
    results = []
    for test_id, methods in groups.items():
        statuses = {m['status'] for m in methods}
        status = 'FAIL' if 'FAIL' in statuses else 'SKIPPED' if 'SKIP' in statuses else 'PASS'
        errors = [str(m['parameters']) + ': ' + m['error'][:1400] for m in methods if m['status'] != 'PASS']
        executed = datetime.fromisoformat(re.sub(r' (?:EET|EEST|UTC)$', '', max(m['startedAt'] for m in methods)))
        if executed.tzinfo is not None: executed = executed.astimezone(ZoneInfo('Europe/Kyiv'))
        results.append(dict(testCaseId=test_id, status=status, durationMs=sum(m['durationMs'] for m in methods),
                            executedAt=executed.replace(tzinfo=None).isoformat(timespec='seconds'),
                            errorMessage=('\n'.join(errors)[:3500] if errors else None)))
    assert results, 'No executed tests; do not invent a run'
    run_key = args.run + ('-archive' if args.archive_only else '')
    body = dict(projectId=1, remoteRunId=args.remote_run_id or f'equipment-comments-20261028-{run_key}', environment='dev',
                suite=args.suite or ('equipment-comments' if args.run == 'run2' else 'equipment-comments-ui-retest'),
                runName=args.run_name or f'Обладнання: коментарі — {args.run} — 28.10.2026', results=results)
    (AUDIT / f'equipment-comments-{run_key}-import.json').write_text(json.dumps(body, ensure_ascii=False, indent=2), encoding='utf-8')
    if args.import_local:
        config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
        local = json.loads((AUDIT / 'equipment-comments-tcm-local-sync.json').read_text(encoding='utf-8'))
        body['featureId'] = (client.request('GET', '/api/ai/projects/1/features/REQ-EQU-ARCHIVE')['id']
                             if args.archive_only else local['featureDbId'])
        saved = import_run(client, body)
        (AUDIT / f'equipment-comments-{run_key}-local-result-sync.json').write_text(json.dumps(saved, ensure_ascii=False, indent=2), encoding='utf-8')
        print(json.dumps(dict(runId=saved['importResponse']['runId'], matched=saved['importResponse']['matched'])))
    else: print(json.dumps(body, ensure_ascii=True))

if __name__ == '__main__': main()
