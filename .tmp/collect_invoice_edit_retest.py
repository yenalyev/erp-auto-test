import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / 'scripts'))
import collect_supplier_invoice_flow as collector

AUDIT = ROOT / 'docs/audits/2026-12-16/supplier-invoice-edit-model-20261216-r1'
PREFIX = sys.argv[1] if len(sys.argv) > 1 else 'sif-edit-model-20261216-r1'
RUN = sys.argv[2] if len(sys.argv) > 2 else 'supplier-invoice-edit-model-dev-20261216-r1'
EXPECTED = int(sys.argv[3]) if len(sys.argv) > 3 else 10
collector.AUDIT = AUDIT
collector.collect(PREFIX, RUN, 'supplier-invoices', 'TC-SIF-',
    ('Equipment model catalogue', 'Create model UI', 'Identify model UI', 'Edited invoice UI', 'Unauthorized new model', 'Concurrent document edits'),
    include_fixture_evidence=True)

source = ROOT / 'target' / (PREFIX + '-allure')
tests = {json.loads(p.read_text(encoding='utf-8'))['uuid']: json.loads(p.read_text(encoding='utf-8'))['name']
    for p in source.glob('*-result.json')}
rows = []
def walk(node, attachments):
    for item in node.get('attachments', []):
        if item['name'].startswith(('Supplier flow cleanup', 'Cleanup storage', 'Cleanup resource', 'Cleanup actor')):
            attachments.append(dict(name=item['name'], value=(source / item['source']).read_text(encoding='utf-8')))
    for step in node.get('steps', []):
        walk(step, attachments)
for path in source.glob('*-container.json'):
    container = json.loads(path.read_text(encoding='utf-8'))
    for fixture in container.get('afters', []):
        if fixture['name'] not in ('cleanupFlow', 'cleanupInvoiceFlow'):
            continue
        attachments = []
        walk(fixture, attachments)
        rows.append(dict(tests=[tests[c] for c in container.get('children', []) if c in tests],
            fixture=fixture['name'], status=fixture.get('status'), evidence=attachments))
verified = len(rows) == len(tests) == EXPECTED and all(r['status']=='passed' and
    any(a['name']=='Supplier flow cleanup' and 'errors=0' in a['value'] for a in r['evidence']) and
    len([a for a in r['evidence'] if a['name'].startswith('Cleanup storage') and 'active=false' in a['value']]) == 3
    for r in rows)
out = dict(tests=len(tests),cleanupFixtures=len(rows),verified=verified,details=rows)
(AUDIT / (RUN + '-cleanup.md')).write_text('# Cleanup readback\n\n```json\n'+json.dumps(out,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
print(json.dumps(dict(cleanupVerified=verified,fixtures=len(rows))))
assert verified, 'Inspect incomplete cleanup evidence before publishing results'
