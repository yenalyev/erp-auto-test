"""Maintain only the invoice horizontal-layout AC/cases; preserve unrelated TCM content."""
import argparse
import json
from functools import lru_cache
from pathlib import Path
import requests

from sync_tcm_product_weight import client as configured_client, import_results
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-16/invoice-horizontal-scroll-r1'
FEATURE = 'REQ-SUPPLIER-INVOICE-FLOW'
SOURCE = 'src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java'


class ReusingTcmClient(transport.core.TcmClient):
    """Reuse connections: resolving tcm.local for every request is slow on this host."""
    def __post_init__(self):
        super().__post_init__()
        self.session = requests.Session()
        self.session.headers.update({'X-TCM-Ai-Token': self.token, 'Accept': 'application/json'})

    def request(self, method, path, body=None):
        response = self.session.request(method, self.base_url + path, json=body, timeout=90)
        if response.status_code >= 400:
            raise RuntimeError(f'{method} {path} -> HTTP {response.status_code}: {response.text}')
        return response.json() if response.content else None


@lru_cache(maxsize=2)
def client(environment):
    configured = configured_client(environment)
    return ReusingTcmClient(configured.base_url, configured.token)


SPECS = [
    ('TC-SIF-UI-019', 'Форма з надходження без горизонтального скролу',
     'receiptInvoiceDialogFitsWithoutHorizontalScroll',
     'Власний постачальник із контролем документів; ресурс із довгою назвою як на скріншоті, з маркером прогону; надходження 5 без накладної; контрольна чернетка. '
     'Контроль → відфільтрувати постачальника → Внести накладну з цього надходження; заповнити номер і службу. '
     'На 1083×834, 768×900, 1366×900 зняти геометрію та скріншоти форми й футера; Скасувати; GET.',
     'scrollWidth≤clientWidth (допуск округлення 1 px); усі поля/кнопки в горизонтальних межах діалогу й viewport; '
     'вкладених горизонтальних скролів немає. Вертикальна прокрутка дозволена. '
     'Нова накладна не створена, надходження/контрольна накладна незмінні; stock=5, контрольні залишки=0.'),
    ('TC-SIF-UI-020', 'Довга назва й кілька позицій без обрізання форми',
     'longNamesAndMultiplePositionsFitInvoiceDialog',
     'Реєстр → Нова накладна; власний постачальник/служба; Майно → довга нова назва → Створити модель. '
     'Довга назва документа; додати другу позицію. Геометрія/скріншоти на 1083×834, 768×900, 1366×900; '
     'видалити другу позицію; Скасувати; повторний GET реєстру, каталогу й запасів.',
     'Немає горизонтального переповнення чи обрізаних полів/кнопок, включно з футером; '
     'після видалення рядка назва першого збережена у формі; після скасування немає нових моделей/накладних, '
     'каталог і запаси незмінні.'),
]


def sync(environment):
    c = client(environment)
    prefix = '/api/ai/projects/1'
    fp = prefix + '/features/' + FEATURE
    before = c.request('GET', fp)
    line = next(l for l in (ROOT / 'docs/REQ-SUPPLIER-INVOICE-FLOW.md').read_text(encoding='utf-8').splitlines()
                if l.startswith('- **AC-12.'))
    text = line.split('**', 2)[2].strip()
    documentation = before.get('documentation') or ''
    if line not in documentation:
        documentation += '\n\n' + line + '\n'
        c.request('PUT', fp, {'documentation': documentation})
    existing = next((a for a in before['acceptanceCriteria'] if a['acId'] == 'AC-12'), None)
    if existing:
        ac = c.request('PUT', prefix + '/acceptance-criteria/' + str(existing['id']), {'text': text})
    else:
        ac = c.request('POST', prefix + '/acceptance-criteria', {'featureId': FEATURE, 'acKey': 'AC-12', 'text': text})
    cases = []
    for tid, title, method, action, expected in SPECS:
        cp = prefix + '/test-cases/' + tid
        current = c.get_optional(cp)
        body = dict(testId=tid, featureId=FEATURE, acceptanceCriterionId=ac['id'], title=title,
                    description=SOURCE + '#' + method, expectedResult=expected,
                    preconditions='ERP dev; Chromium; ADMIN; динамічні parent/supplier/recipient/service та ресурси. '
                                  'Tracked cleanup навіть після FAIL; GET active=false. Перегони не потрібні: вимога про геометрію UI.',
                    status='ACTIVE', priority='HIGH', severity='MAJOR', testType='UI',
                    tags='supplier-invoice,layout,horizontal-scroll,automated,dev',
                    apiAutomationIds=[], uiAutomationIds=[tid],
                    steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
        c.request('PUT' if current else 'POST', cp if current else prefix + '/test-cases', body)
        actual = c.request('GET', cp)
        for key in ('title', 'description', 'expectedResult', 'status', 'uiAutomationIds', 'steps'):
            assert actual[key] == body[key], (tid, key)
        assert actual['featureId'] == FEATURE and actual['acId'] == 'AC-12'
        cases.append(actual)
    after = c.request('GET', fp)
    assert after['documentation'] == documentation
    acs = {a['acId']: a for a in after['acceptanceCriteria']}
    assert acs['AC-12']['text'] == text
    for old in before['acceptanceCriteria']:
        if old['acId'] != 'AC-12':
            assert acs[old['acId']]['text'] == old['text']
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / f'tcm-{environment}-definitions.md').write_text(
        '# Verified TCM definitions\n\n```json\n' + json.dumps(dict(endpoint=c.base_url, feature=after, cases=cases,
        unrelatedCriteriaPreserved=True, verified=True), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureId=after['id'], acId=ac['id'],
                          cases={v['testId']: v['id'] for v in cases}, verified=True)), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    p.add_argument('--import-results', type=Path)
    args = p.parse_args()
    if args.import_results:
        transport.client = client
        transport.AUDIT = ROOT / '.tmp'
        import_results(args.environment, args.import_results, FEATURE)
        payload = json.loads(args.import_results.read_text(encoding='utf-8'))
        name = payload['remoteRunId'] + '-tcm-' + args.environment + '-run'
        raw = (transport.AUDIT / (name + '.json')).read_text(encoding='utf-8')
        (AUDIT / (name + '.md')).write_text('# Verified TCM run\n\n```json\n' + raw + '\n```\n', encoding='utf-8')
    else:
        sync(args.environment)
