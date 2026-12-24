"""Document explicitly accepted notification copy; preserve actual execution history."""
import argparse
import json
from pathlib import Path

from verify_cpma_6635 import client

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/cpma-6635-contract-clarification-r1'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-EQU-SREQ'
FILTER_MARKER = '\n\n## Підтверджено користувачем 18.12.2026: фільтр без категорії\n'
FILTER_RULE = (
    'Фільтр «без категорії» служби A містить усе майно, що належить A '
    '(власне та позначене A) і не має категорії служби, незалежно від фізичної локації. '
    'Майно інших служб і майно без служби не включається. '
    'Автоматичний storageIds=A не повинен виключати віддалене майно A.'
)
FILTER_NOTE = (
    'Користувач прямо підтвердив фізичну область фільтра. ' + FILTER_RULE + '\n\n'
    'UI-016 лишається підтвердженим дефектом за збереженими доказами: '
    '4524 і 4525 обидві мають serviceId A=19703 та serviceCategory=null, '
    'тому повинні відображатися обидві; відсутність 4524 не пояснюється '
    'виключенням іншої служби або майна без служби. Нового ERP-прогону не було; '
    'фактичний FAIL, ID кейсу, автоматизація та історія збережені. '
    'Після виправлення потрібні bulk select → category → save → GET та '
    'перевірка виключення B/майна без служби. Поточні відкриті групи: '
    'UI-014 (дзвіночок без polling) та UI-016 (фільтр категорії). '
    'Прийняті тексти сповіщень більше не є продуктовим дефектом.'
)
MARKER = '\n\n## Уточнення користувача 18.12.2026: тексти сповіщень\n'
COPY = (
    'Новий запит: заголовок «🆕 Новий запит №N: <назва майна>», '
    'опис «<Локація> просить закріпити майно за службою <служба>». '
    'Прийняття, у тому числі Моє з адресованого запиту: заголовок '
    '«✅ Запит №N прийнято: <назва майна>», опис «Служба <служба> прийняла майно». '
    'Відхилення: заголовок «❌ Запит №N відхилено: <назва майна>», '
    'опис «Служба <служба> відхилила запит: <причина>». '
    'Окремий агрегований текст «розглянула запит: прийнято X, відхилено Y» '
    'і формулювання «просить позначити» не вимагаються. '
    'Правила доставки, адресатів, виключення ініціатора, переходів, прочитання '
    'та неактуальності повідомлень не скасовані.'
)
NOTE = (
    'Користувач прийняв поточні формулювання сповіщень. ' + COPY + '\n\n'
    'Попередні FAIL TC-EQU-SREQ-API-015/016 через текст класифіковані як '
    'історичні за попереднім контрактом, а не поточні продуктові дефекти. '
    'Фактичні статуси, час, докази та прогони збережені без перетворення на PASS. '
    'Цей запит стосується документації; новий ERP-прогін не виконувався. '
    'У Java залишилися попередні текстові assert; їх слід привести до нового '
    'контракту перед наступним прогоном, не оголошуючи такий прогін виконаним. '
    'UI-014 про відсутній polling дзвіночка лишається окремою невідповідністю. '
    'Користувач підтвердив scope UI-016: усе майно A без категорії незалежно '
    'від фізичної локації; прихована одиниця 4524 мала serviceId A=19703, '
    'тому попередній FAIL UI-016 залишається підтвердженим дефектом.\n\n'
    'Документ: docs/audits/2026-12-18/cpma-6635-contract-clarification-r1/report.md.'
)


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# Contract clarification evidence\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def ac12(text):
    old = 'Переходи й тексти відповідають оригінальному опису.'
    replacement = 'Переходи відповідають погодженій поведінці. ' + COPY
    if old in text:
        return text.replace(old, replacement)
    if 'Переходи відповідають погодженій поведінці.' in text:
        return text
    raise AssertionError('Unexpected AC-12; preserve concurrent business changes')


def local():
    path = ROOT / 'docs/REQ-EQU-SREQ.md'
    text = path.read_text(encoding='utf-8')
    if MARKER not in text:
        line_end = text.index('\n', text.index('# REQ-EQU-SREQ'))
        text = text[:line_end] + MARKER + NOTE + '\n' + text[line_end:]
    text = ac12(text)
    text = text.replace('«<Локація> просить позначити N од. майна» · «Запит №N · <час>»',
        '«🆕 Новий запит №N: <назва майна>» · «<Локація> просить закріпити майно за службою <служба>»')
    text = text.replace('«<Служба> розглянула запит №N: прийнято X, відхилено Y»',
        'Для прийняття: «✅ Запит №N прийнято: <назва майна>» · «Служба <служба> прийняла майно». '
        'Для відхилення: «❌ Запит №N відхилено: <назва майна>» · «Служба <служба> відхилила запит: <причина>».')
    text = text.replace('«<Служба> прийняла «<назва>» із запиту №N»',
        '«✅ Запит №N прийнято: <назва майна>» · «Служба <служба> прийняла майно»')
    text = text.replace('керівник локації отримав сповіщення «Служба зв\'язку розглянула запит №N: прийнято 2, відхилено 1».',
        'керівник локації отримав окремі сповіщення про прийняті й відхилений запити за погодженими шаблонами AC-12; агрегований підсумок не вимагається.')
    path.write_text(text, encoding='utf-8')
    for filename in ['docs/IMP-EQU-SREQ-LIFECYCLE.md',
                     'docs/audits/2026-12-18/cpma-6635-r1/report.md',
                     'docs/audits/2026-12-18/cpma-6635-r1/final-verification.md']:
        path = ROOT / filename
        text = path.read_text(encoding='utf-8')
        if MARKER not in text:
            line_end = text.index('\n')
            text = text[:line_end] + MARKER + NOTE + '\n\n' + text[line_end:]
            path.write_text(text, encoding='utf-8')
    print('Updated current documentation and added historical-result notices.')


def sync(environment):
    c = client(environment)
    feature = c.request('GET', BASE + '/features/' + FEATURE)
    current_ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-12')
    save(environment + '-before-feature', feature)
    new_ac = ac12(current_ac['text'])
    c.request('PUT', BASE + '/acceptance-criteria/' + str(current_ac['id']),
              dict(featureId=FEATURE, acKey='AC-12', text=new_ac))
    base = feature.get('documentation') or ''
    if base.startswith(MARKER):
        base = base.split('\n\n---\n\n', 1)[1]
    base = base.split(MARKER, 1)[0]
    documentation = MARKER + NOTE + '\n\n---\n\n' + base
    c.request('PUT', BASE + '/features/' + FEATURE, dict(documentation=documentation))
    updated_cases = []
    for tid in ['TC-EQU-SREQ-API-015', 'TC-EQU-SREQ-API-016']:
        old = c.request('GET', BASE + '/test-cases/' + tid)
        save(environment + '-before-' + tid, old)
        expected = (old.get('expectedResult') or '').split(MARKER, 1)[0] + MARKER + COPY
        description = (old.get('description') or '').split(MARKER, 1)[0] + MARKER + NOTE
        body = {k: old.get(k) for k in ['title', 'preconditions', 'testType', 'status', 'priority',
                                         'severity', 'tags', 'apiAutomationIds', 'uiAutomationIds']}
        body.update(featureId=FEATURE, acKey=old['acId'], acceptanceCriterionId=current_ac['id'],
                    expectedResult=expected, description=description,
                    steps=[{k: s.get(k) for k in ['stepOrder', 'actionText', 'expectedText']} for s in old['steps']])
        body['steps'][0]['expectedText'] = expected
        c.request('PUT', BASE + '/test-cases/' + tid, body)
        saved = c.request('GET', BASE + '/test-cases/' + tid)
        assert saved['expectedResult'] == expected and saved['description'] == description
        for k in ['id', 'testId', 'featureId', 'acId', 'executionStatus', 'automation', 'apiAutomationIds', 'uiAutomationIds']:
            assert saved.get(k) == old.get(k), (tid, k)
        updated_cases.append(saved)
    saved = c.request('GET', BASE + '/features/' + FEATURE)
    assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == 'AC-12') == new_ac
    assert saved['documentation'] == documentation
    for old_ac in feature['acceptanceCriteria']:
        if old_ac['acId'] != 'AC-12':
            assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == old_ac['acId']) == old_ac['text']
    save(environment + '-verified', dict(endpoint=c.base_url, feature=saved,
                                        cases=updated_cases, executionHistoryPreserved=True))
    print(environment, 'AC-12/cases/docs verified; actual execution statuses preserved.')


def filter_local():
    pending = ('Scope фільтра UI-016 уточнюється окремо: одиниця 4524 у доказах мала '
               'serviceId A=19703, а не іншу службу чи порожню службу.')
    confirmed = ('Користувач підтвердив: усе майно A без категорії незалежно від фізичної '
                 'локації; попередній FAIL UI-016 залишається підтвердженим дефектом.')
    for filename in ['docs/REQ-EQU-SREQ.md', 'docs/IMP-EQU-SREQ-LIFECYCLE.md',
                     'docs/IMP-EQU-SREQ-REMOTE-CATEGORY.md',
                     'docs/audits/2026-12-18/cpma-6635-r1/report.md',
                     'docs/audits/2026-12-18/cpma-6635-r1/final-verification.md']:
        path = ROOT / filename
        text = path.read_text(encoding='utf-8').replace(pending, confirmed)
        if filename.endswith('IMP-EQU-SREQ-REMOTE-CATEGORY.md'):
            start = text.find('## Уточнення фільтра 18.12.2026')
            end = text.find('Класифікація:', start)
            if start >= 0 and end > start:
                text = text[:start] + text[end:]
        if filename.endswith('REQ-EQU-SREQ.md'):
            lines = text.splitlines()
            for i, line in enumerate(lines):
                if line.startswith('- **AC-10.**') and FILTER_RULE not in line:
                    lines[i] = line + ' ' + FILTER_RULE
            text = '\n'.join(lines) + '\n'
        if FILTER_MARKER not in text:
            end = text.index('\n')
            text = text[:end] + FILTER_MARKER + '\n' + FILTER_NOTE + '\n\n' + text[end:]
        path.write_text(text, encoding='utf-8')
    path = AUDIT / 'report.md'
    text = path.read_text(encoding='utf-8').replace('## Що потребує уточнення у пункті 2',
                                                   '## Підтверджений scope пункту 2')
    old = ('Отже, прихована одиниця була позначена саме A, не належала B і не мала порожньої служби. '
           'Зайвий фізичний фільтр — окрема вісь від фільтра за належністю службі. '
           'Користувачу поставлено конкретне питання: чи включати майно A без категорії незалежно від фізичної локації, '
           'чи тільки на локації A. До відповіді спірну фізичну область AC-10/імпруву не змінено; '
           'висновок за UI-016 не переводиться в PASS і не закривається за непідтвердженим припущенням.')
    assert old in text or FILTER_NOTE in text
    text = text.replace(old, FILTER_NOTE)
    text = text.replace('Збереження AC-12 і двох кейсів перевіряється GET;',
                        'Збереження AC-10/12, кейсів та імпруву перевіряється GET;')
    path.write_text(text, encoding='utf-8')
    print('Filter scope confirmed in requirements, improvement and audit documents.')


def filter_sync(environment):
    c = client(environment)
    feature = c.request('GET', BASE + '/features/' + FEATURE)
    save(environment + '-filter-before-feature', feature)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-10')
    new_text = ac['text'] if FILTER_RULE in ac['text'] else ac['text'] + ' ' + FILTER_RULE
    c.request('PUT', BASE + '/acceptance-criteria/' + str(ac['id']),
              dict(featureId=FEATURE, acKey='AC-10', text=new_text))
    old_pending = ('Scope фільтра UI-016 уточнюється окремо: одиниця 4524 у доказах мала '
                   'serviceId A=19703, а не іншу службу чи порожню службу.')
    base = (feature.get('documentation') or '').replace(old_pending,
                'Фізична область UI-016 підтверджена: усе майно A без категорії на всіх локаціях; дефект чинний.')
    if base.startswith(FILTER_MARKER):
        base = base.split('\n\n---\n\n', 1)[1]
    documentation = FILTER_MARKER + '\n' + FILTER_NOTE + '\n\n---\n\n' + base
    c.request('PUT', BASE + '/features/' + FEATURE, dict(documentation=documentation))
    tid = 'TC-EQU-SREQ-UI-016'
    old = c.request('GET', BASE + '/test-cases/' + tid)
    save(environment + '-filter-before-' + tid, old)
    expected = (old.get('expectedResult') or '').split(FILTER_MARKER, 1)[0] + FILTER_MARKER + FILTER_RULE
    description = (old.get('description') or '').split(FILTER_MARKER, 1)[0] + FILTER_MARKER + FILTER_NOTE
    body = {k: old.get(k) for k in ['title', 'preconditions', 'testType', 'status', 'priority',
                                     'severity', 'tags', 'apiAutomationIds', 'uiAutomationIds']}
    body.update(featureId=FEATURE, acKey='AC-10', acceptanceCriterionId=ac['id'],
                expectedResult=expected, description=description,
                steps=[{k: s.get(k) for k in ['stepOrder', 'actionText', 'expectedText']} for s in old['steps']])
    body['steps'][0]['expectedText'] = expected
    c.request('PUT', BASE + '/test-cases/' + tid, body)
    case = c.request('GET', BASE + '/test-cases/' + tid)
    assert case['expectedResult'] == expected and case['description'] == description
    for k in ['id', 'testId', 'featureId', 'acId', 'executionStatus', 'automation', 'apiAutomationIds', 'uiAutomationIds']:
        assert case.get(k) == old.get(k), (tid, k)
    imp_id = 'IMP-EQU-SREQ-REMOTE-CATEGORY'
    imp = c.request('GET', BASE + '/features/' + imp_id)
    save(environment + '-filter-before-improvement', imp)
    imp_base = imp.get('documentation') or ''
    if imp_base.startswith(FILTER_MARKER):
        imp_base = imp_base.split('\n\n---\n\n', 1)[1]
    imp_doc = FILTER_MARKER + '\n' + FILTER_NOTE + '\n\n---\n\n' + imp_base
    c.request('PUT', BASE + '/features/' + imp_id, dict(documentation=imp_doc))
    saved_imp = c.request('GET', BASE + '/features/' + imp_id)
    assert saved_imp['documentation'] == imp_doc and saved_imp['acceptanceCriteria'] == imp['acceptanceCriteria']
    saved = c.request('GET', BASE + '/features/' + FEATURE)
    assert saved['documentation'] == documentation
    assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == 'AC-10') == new_text
    for old_ac in feature['acceptanceCriteria']:
        if old_ac['acId'] != 'AC-10':
            assert next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == old_ac['acId']) == old_ac['text']
    save(environment + '-filter-verified', dict(endpoint=c.base_url, feature=saved,
        case=case, improvement=saved_imp, executionHistoryPreserved=True))
    print(environment, 'AC-10/UI-016/improvement verified; execution history preserved.')


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('mode', choices=['local', 'sync', 'filter-local', 'filter-sync'])
    p.add_argument('--environment', choices=['production', 'stage'])
    args = p.parse_args()
    if args.mode == 'local':
        local()
    elif args.mode == 'filter-local':
        filter_local()
    else:
        assert args.environment
        {'sync': sync, 'filter-sync': filter_sync}[args.mode](args.environment)
