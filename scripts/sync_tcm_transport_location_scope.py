"""Append verified diagnostic evidence; preserve every existing AC and test case."""
import json
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
from sync_tcm_product_weight import client

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/transport-location-scope-r1'
PREFIX='/api/ai/projects/1'
HEADER='## Діагностика областей видимості транспортних локацій — 17.12.2026'
NOTE='''На dev `/logistics/my-requests/create` поля «Звідки» та «Куди» зараз не обмежуються областями видимості. Ізольований власник REGIONS-локації 18627 у звичайному контекстному селекторі бачить лише 18627 та відкриту через регіон 18628. Логістичні flat/tree API повертають також контрольну приховану 18629; у реальному UI її знайдено й вибрано в обох полях. Скріншоти й API докази: `docs/audits/2026-12-17/transport-location-scope-r1/` у erp-auto-test.

Це фактична поведінка, не нове бізнес-очікування або PASS AC. У 18 AC REQ-LOG-TR окремого правила логістичної видимості немає; загальні правила REQ-REGION обмежують селектори, а збережена реалізація логістики описує глобальний довідник. Потребує уточнення: обмежити обидва поля, лише «Звідки» чи залишити глобальний довідник. Спірні AC/кейси не змінено. CLI-діагностика завершилася з exit 0; продуктового TestNG прогону не було, результати AC не імпортовано. Cleanup підтверджено: користувач disabled, регіон GET=404, п'ять створених локацій active=false після повторних GET. Fetch Forgejo відхилено через authentication failure; свіжість коду не підтверджена. Продуктовий код не змінено.'''

def sync(env):
    c=client(env)
    feature=c.request('GET',PREFIX+'/features/REQ-LOG-TR')
    cases_before=c.request('GET',PREFIX+'/test-cases?featureId=REQ-LOG-TR&limit=200')
    documentation=feature.get('documentation') or ''
    assert HEADER not in documentation, 'Diagnostic note already present; read before deciding whether to update'
    body=dict(documentation=documentation.rstrip()+'\n\n'+HEADER+'\n\n'+NOTE+'\n')
    c.request('PUT',PREFIX+'/features/REQ-LOG-TR',body)
    after=c.request('GET',PREFIX+'/features/REQ-LOG-TR')
    cases_after=c.request('GET',PREFIX+'/test-cases?featureId=REQ-LOG-TR&limit=200')
    assert after['documentation']==body['documentation']
    assert after['acceptanceCriteria']==feature['acceptanceCriteria']
    assert cases_before==cases_after
    saved=dict(endpoint=c.base_url,feature=after,testCasesUnchanged=True,acceptanceCriteriaUnchanged=True,readbackVerified=True)
    (AUDIT/(env+'-diagnostic-readback.md')).write_text('# TCM diagnostic readback\n\n```json\n'+json.dumps(saved,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(env,'feature',after['id'],'readback verified; AC/cases unchanged',flush=True)

if __name__=='__main__':
    list(ThreadPoolExecutor(2).map(sync,['production','stage']))
