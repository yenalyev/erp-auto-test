"""Idempotent local TCM sync. Production is synchronized through tcm-ai-prod."""
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'
FEATURE = 'REQ-PLAN-ANL'
AC = 'На Аналітика → Для плану Totals містить Використано (всього), Використано ПМ, Використано СБС. У таблиці після Використано йдуть Використано ПМ і Використано СБС. used=usedPm+usedSbs; числові значення, окремі підсумки за одиницями для всієї вибірки; фільтри, період, пагінація й сортування узгоджені. Нулі — тире; дроби форматуються без змішування складових.'
SPECS = [
 ('API-001', 'Розподіл використання та підсумки всіх сторінок за одиницями', 'PlanAnalyticsUsageSplitApiTest#allRowsAndUnitTotalsSplitUsage', 'Завантажити всі сторінки rows для категорій повного каталогу.', 'Кожен рядок і totals містять числа used, usedPm, usedSbs; used дорівнює сумі складових; totals — точна сума рядків своєї одиниці. Є ненульові ПМ і СБС.'),
 ('API-002', 'Ресурсна ізоляція, пагінація й сортування складових', 'PlanAnalyticsUsageSplitApiTest#selectionPaginationAndSortingPreserveSplit', 'Вибрати ресурс; порівняти із загальною вибіркою. Завантажити сторінки з сортуванням usedPm і usedSbs.', 'Тільки вибраний ресурс; показники незмінні. Сортування правильне; totals не залежать від сторінки.'),
 ('API-003', 'Періоди, нульове використання, порожні фільтри та права', 'PlanAnalyticsUsageSplitApiTest#periodZeroUsageEmptySelectionAndAnonymousAccess', 'Порівняти місяць і 3 місяці, майбутній період; очистити вибір; застосувати невідомого supplier; запитати anonymous.', 'Складові за 3 місяці не менші місячних; у майбутньому нулі; порожні вибірки без phantom-рядків; anonymous 401/403.'),
 ('UI-001', 'Реальні підписи, порядок і значення використання на екрані', 'PlanAnalyticsUsageSplitUiTest#livePageShowsSplitAndRefreshesAfterUserActions', 'Відкрити Аналітика → Для плану. Змінити період і сортування нових колонок через UI.', 'Точні підписи Totals; порядок Використано → ПМ → СБС; усі видимі значення відповідають реальній відповіді backend після кожної дії.'),
 ('UI-002', 'Нулі, окремі складові й дроби у Totals та таблиці', 'PlanAnalyticsUsageSplitUiTest#controlledUsageValuesRenderWithoutMixing', 'На реальній сторінці вибрати ресурс; надати контрольовані rows для нулів, ПМ-only, СБС-only та дробів. Перемикати період через UI.', 'Нуль — тире, складові не переплутано; Totals і клітинки точно відповідають семи метрикам контрольованої відповіді.')
]

def payload():
    cases=[]
    for suffix,title,method,action,expected in SPECS:
        tid='TC-PLAN-ANL-SPLIT-'+suffix
        cases.append(dict(testId=tid,featureId=FEATURE,acKey='AC-08',title=title,
            description=f'Автотест com.erp.tests.{"functional.analytics" if suffix.startswith("API") else "ui"}.{method}. Контракт: docs/REQ-PLAN-ANL-USAGE-SPLIT.md; suite plan-analytics-usage-split. ERP лише читається.',
            preconditions='ERP dev, ADMIN analytics::read; для позитивного API — імпортовані дані ПМ/СБС за попередній місяць.',
            status='ACTIVE',priority='HIGH',severity='MAJOR',testType='FUNCTIONAL' if suffix.startswith('API') else 'UI',
            tags='analytics,plan,usage-split,automated',steps=[dict(stepOrder=1,actionText=action,expectedText=expected)],expectedResult=expected,
            **{'apiAutomationIds' if suffix.startswith('API') else 'uiAutomationIds':[tid]}))
    return dict(featureId=FEATURE,acKey='AC-08',text=AC,documentation=(ROOT/'docs/REQ-PLAN-ANL-USAGE-SPLIT.md').read_text(encoding='utf-8'),cases=cases)

def main():
    AUDIT.mkdir(parents=True,exist_ok=True)
    p=payload()
    (AUDIT/'plan-analytics-usage-split-tcm-payload.json').write_text(json.dumps(p,ensure_ascii=False,indent=2),encoding='utf-8')
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    base='/api/ai/projects/1'
    path=base+'/features/'+FEATURE
    f=client.request('GET',path)
    marker='\n\n<!-- plan-analytics-usage-split -->\n'
    doc=(f.get('documentation') or '').split(marker)[0]+marker+p['documentation']
    client.request('PUT',path,dict(documentation=doc))
    old=next((a for a in f['acceptanceCriteria'] if a['acId']=='AC-08'),None)
    client.request('PUT' if old else 'POST',base+'/acceptance-criteria'+(f"/{old['id']}" if old else ''),dict(featureId=FEATURE,acKey='AC-08',text=AC))
    f=client.request('GET',path)
    ac=next(a for a in f['acceptanceCriteria'] if a['acId']=='AC-08')
    assert f['documentation']==doc and ac['text']==AC
    verified=[]
    for c in p['cases']:
        cp=base+'/test-cases/'+c['testId']
        before=client.get_optional(cp)
        client.request('PUT' if before else 'POST',cp if before else base+'/test-cases',dict(c,acceptanceCriterionId=ac['id']))
        after=client.request('GET',cp)
        for k in ('title','description','expectedResult','steps','apiAutomationIds','uiAutomationIds'):
            if k in c:
                actual=after[k]
                if k=='steps': actual=[{key:s.get(key) for key in ('stepOrder','actionText','expectedText')} for s in actual]
                assert actual==c[k],(c['testId'],k)
        assert after['featureId']==FEATURE and after['acId']=='AC-08'
        verified.append(dict(testId=c['testId'],id=after['id']))
    case_path=base+'/test-cases/TC-PLAN-ANL-UI-003'
    existing=client.request('GET',case_path)
    changes=dict(title=existing['title'],description='Два ресурси різних одиниць; контрольовані rows. PlanAnalyticsUiTest#totalsDoNotAddDifferentMeasurementUnits перевіряє всі сім підсумків, включно з Використано (всього), Використано ПМ, Використано СБС, без змішаної суми.',
        expectedResult='Кожен із семи підсумків містить окремі кількості двох одиниць без спільної суми.',steps=[dict(stepOrder=1,actionText='Очистити початкову категорію; через UI вибрати два ресурси різних одиниць. Отримати контрольовані rows із сімома показниками.',expectedText='Усі сім карток показують обидві одиниці окремо; складові використання не переплутані.')])
    client.request('PUT',case_path,changes)
    saved=client.request('GET',case_path)
    assert saved['description']==changes['description'] and saved['expectedResult']==changes['expectedResult']
    export_path=base+'/features/REQ-PLAN-ANL-EXCEL'
    export=client.request('GET',export_path)
    heading='\n\n## Розподіл використання від 27.10.2026\n'
    section=(ROOT/'docs/REQ-PLAN-ANL-EXCEL.md').read_text(encoding='utf-8').split(heading)[1]
    export_doc=(export.get('documentation') or '').split(heading)[0]+heading+section
    client.request('PUT',export_path,dict(documentation=export_doc))
    texts={
        'AC-01':'Перший аркуш — Підсумки. Рядки: Вироблено, Відвантажено, Використано (всього), Використано ПМ, Використано СБС, Залишок усього, Залишок (Цукрарня). Окрема колонка кожної одиниці; сім метрик дорівнюють повній відфільтрованій вибірці API.',
        'AC-02':'Другий аркуш — Ресурси. Колонки: Ресурс, Категорія, Од., Вироблено, Відвантажено, Використано, Використано ПМ, Використано СБС, Залишок усього, Залишок (Цукрарня). Усі відфільтровані сторінки без дублів і сторонніх ресурсів. Кількості — числові комірки, включно з нулями та дробами.'}
    for criterion in export['acceptanceCriteria']:
        if criterion['acId'] in texts:
            client.request('PUT',base+f"/acceptance-criteria/{criterion['id']}",dict(text=texts[criterion['acId']]))
    saved_export=client.request('GET',export_path)
    assert saved_export['documentation']==export_doc
    for criterion in saved_export['acceptanceCriteria']:
        if criterion['acId'] in texts: assert criterion['text']==texts[criterion['acId']]
    out=dict(baseUrl=client.base_url,featureDbId=f['id'],acDbId=ac['id'],verified=verified,adjacentCaseVerified=saved['testId'],exportFeatureDbId=saved_export['id'],exportCriteriaVerified=list(texts))
    (AUDIT/'plan-analytics-usage-split-tcm-local-sync.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(out,ensure_ascii=True))

if __name__=='__main__': main()
