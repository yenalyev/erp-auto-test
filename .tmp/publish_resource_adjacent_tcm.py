"""Provision missing stage case definitions required for the explicitly approved run import."""
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / 'scripts'))
import sync_tcm_product_weight as transport
import sync_tcm_resource_excel_id as definitions
import sync_tcm_relocation_batch_accounting as core

audit = ROOT / 'docs/audits/2026-12-11/cpma-1257-r1'
client = transport.client('stage')
prefix = '/api/ai/projects/1'
before = client.get_optional(prefix + '/features/REQ-RES-EXPORT-ID')
existing = [client.get_optional(prefix + '/test-cases/' + c['testId']) for c in core.CASES]
assert before is None and all(c is None for c in existing), 'Inspect existing records before changing their ownership'
report = core.sync(client)
feature = client.request('GET', prefix + '/features/REQ-RES-EXPORT-ID')
cases = [client.request('GET', prefix + '/test-cases/' + c['testId']) for c in core.CASES]
assert feature['documentation'] == core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
assert {ac['acId']: ac['text'] for ac in feature['acceptanceCriteria']} == dict(core.ACCEPTANCE_CRITERIA)
for expected, actual in zip(core.CASES, cases):
    for field in ('title', 'description', 'steps', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds'):
        assert actual[field] == expected[field], (expected['testId'], field)
    assert actual['automation'] and actual['featureId'] == 'REQ-RES-EXPORT-ID'
saved = dict(endpoint=client.base_url, previousFeature=before, previousCases=existing,
             report=report, feature=feature, cases=cases, readbackVerified=True)
(audit / 'adjacent-tcm-stage-definitions.md').write_text('# Stage resource export definitions\n\n```json\n' +
    json.dumps(saved, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
print(json.dumps(dict(endpoint=client.base_url, featureId=feature['id'], cases=len(cases), readbackVerified=True)), flush=True)
transport.AUDIT = audit
transport.import_results('stage', audit / 'adjacent/tcm-import.json', 'REQ-RES-EXPORT-ID')
