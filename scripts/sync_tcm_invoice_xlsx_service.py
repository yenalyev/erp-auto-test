"""Narrow, read-before-write sync of the service-head XLSX receipt scenario."""
import json
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
from sync_tcm_product_weight import client

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-24/invoice-xlsx-service-r1'
BASE = '/api/ai/projects/1'
REQ = 'REQ-REL-INVOICE-IMPORT'
TC = 'TC-REL-IP-UI-006'

def sync(env):
    AUDIT.mkdir(parents=True, exist_ok=True)
    try:
        c = client(env)
        feature = c.request('GET', BASE + '/features/' + REQ)
        old = c.get_optional(BASE + '/test-cases/' + TC)
        (AUDIT / (env + '-before.md')).write_text('```json\n' + json.dumps(dict(feature=feature, case=old), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
        text = (ROOT / 'docs/REQ-REL-INVOICE-IMPORT.md').read_text(encoding='utf-8')
        c.request('PUT', BASE + '/features/' + REQ, dict(title=feature['title'], description=feature['description'], documentation=text, priority=feature['priority']))
        ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-06')
        note = ' Керівник служби може зберегти накладну лише з імпортованим XLSX без фото/PDF; оригінал зберігається й завантажується без зміни байтів. Інші дозволені формати залишаються дозволеними (уточнення 24.12.2026).'
        expected_ac = ac['text'] if note.strip() in ac['text'] else ac['text'] + note
        c.request('PUT', BASE + '/acceptance-criteria/' + str(ac['id']), dict(text=expected_ac))
        body = dict(title='Керівник служби зберігає накладну лише з імпортованим XLSX', featureId=REQ, acKey='AC-06',
            description='src/test/java/com/erp/tests/ui/InvoiceImportUiTest.java#serviceHeadSavesReceiptWithOnlyImportedXlsx',
            priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI', automation=True, apiAutomationIds=[], uiAutomationIds=[TC],
            preconditions='ERP dev; ADMIN створює власну SERVICE, постачальника, ресурс і контроль; штатний Керівник локації лише на SERVICE виконує UI.',
            steps=[dict(stepOrder=1, actionText='Імпортувати XLSX, вибрати постачальника, застосувати та підтвердити без фото/PDF.', expectedText='Накладна збережена.'),
                   dict(stepOrder=2, actionText='Повторно прочитати накладну, завантажити оригінал під керівником служби, звірити stock і cleanup.', expectedText='Байти XLSX точні; кількість 1234.5; контроль і сусідній ресурс незмінні; власні дані прибрані.')],
            expectedResult='Збереження з одним XLSX дозволене; оригінал доступний керівнику служби без змін.')
        c.request('PUT' if old else 'POST', BASE + '/test-cases/' + TC if old else BASE + '/test-cases', body if old else dict(body, testId=TC))
        saved = c.request('GET', BASE + '/test-cases/' + TC)
        after = c.request('GET', BASE + '/features/' + REQ)
        assert saved['automation'] and saved['uiAutomationIds'] == [TC] and saved['acId'] == 'AC-06'
        assert after['documentation'] == text
        assert next(a for a in after['acceptanceCriteria'] if a['acId'] == 'AC-06')['text'] == expected_ac
        result = dict(endpoint=c.base_url, feature=after, case=saved, verified=True)
    except Exception as e:
        result = dict(verified=False, error=type(e).__name__ + ': ' + str(e))
    (AUDIT / (env + '-sync.md')).write_text('```json\n' + json.dumps(result, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(env, 'verified' if result['verified'] else 'blocked: ' + result['error'], flush=True)

if __name__ == '__main__':
    with ThreadPoolExecutor(max_workers=2) as pool:
        list(pool.map(sync, ['production', 'stage']))
