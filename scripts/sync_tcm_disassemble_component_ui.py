"""CPMA-1277 UI supplement: preserve AC-04, upsert one UI case, verify both TCMs."""
import argparse
import json
import re
import sys
from pathlib import Path
import sync_tcm_disassemble_excel as transport
from sync_tcm_disassemble_components import TEXT, publish

ROOT = Path(__file__).resolve().parent.parent
ID = 'TC-DIS-COMP-UI-001'

def definitions(base, audit):
    transport.BASE = base
    request = transport.client()
    api = transport.API
    path = api + '/features/REQ-MFG-DIS'
    feature = request('GET', path)
    ac = next(x for x in feature['acceptanceCriteria'] if x['acId'] == 'AC-04')
    assert ac['text'] == TEXT
    old_cases = request('GET', api + '/test-cases?featureId=REQ-MFG-DIS&limit=200')
    existing = next((x for x in old_cases if x['testId'] == ID), None)
    if existing:
        old = request('GET', api + '/test-cases/' + ID)
        assert old['featureId'] == 'REQ-MFG-DIS' and old['acId'] == 'AC-04'
    block = '<!-- cpma-1277:start -->\n' + (ROOT / 'docs/REQ-MFG-DIS-COMP.md').read_text(encoding='utf-8') + '\n<!-- cpma-1277:end -->'
    docs = feature.get('documentation') or ''
    assert '<!-- cpma-1277:start -->' in docs
    docs = re.sub(r'<!-- cpma-1277:start -->.*?<!-- cpma-1277:end -->', lambda _: block, docs, flags=re.S)
    request('PUT', path, dict(documentation=docs))
    payload = dict(testId=ID, featureId='REQ-MFG-DIS', acKey='AC-04', acceptanceCriterionId=ac['id'],
        title='UI: кожна складова розбору отримує окрему збережену партію',
        description='src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java#uiCreatesAndReopensSeparateComponentBatches; API prepare, real UI POST, journal, editor, reload, GET UUID/stock.',
        preconditions='ERP dev, ADMIN; власні parent/source/main/control, 2 складові 0.5/1.5 та зміна. Cleanup і GET архівації навіть при FAIL.',
        expectedResult='Форма автоматично показує два різні номери для складових. Зберегти всі виконує реальний POST. Журнал, редактор і reload зберігають обидва номери та 1.25/3.75 для 2.5 од. розбору. GET партій має різні UUID, точні залишки та незмінну контрольну локацію. Cleanup підтверджений.',
        priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI', jiraIssueKey='CPMA-1277',
        tags='disassemble,component-batches,ui,automated', apiAutomationIds=[], uiAutomationIds=[ID],
        steps=[
            dict(stepOrder=1, actionText='Підготувати власні локації, ресурси, техкарту й зміну через API; увійти ADMIN на main.', expectedText='Ізольовані дані, вихідні залишки збережені.'),
            dict(stepOrder=2, actionText='UI журнал → Розбір → продукт → техкарта. Дочекатися рендеру двох outputs, потім ввести кількість 2.5. Не заповнювати номери вручну.', expectedText='Кожен із двох outputs має власний непорожній відмінний номер; кількості 1.25/3.75. Скріншот.'),
            dict(stepOrder=3, actionText='Натиснути Зберегти всі; перевірити фактичний browser POST і GET створеного запису та партій.', expectedText='200, один розбір, два номери й різні UUID; input -2.5, outputs +1.25/+3.75; контроль незмінний.'),
            dict(stepOrder=4, actionText='У журналі знайти запис, перевірити обидва номери; натиснути Редагувати. Перезавантажити сторінку.', expectedText='Журнал, редактор та reload показують обидві збережені партії й кількості. Скріншоти.'),
            dict(stepOrder=5, actionText='Cleanup власних записів, зміни, техкарт, локацій і ресурсів.', expectedText='Видалення/архівація підтверджені повторними GET; єдина остання зміна зберігається лише на архівній власній локації за правилом ERP.')])
    request('PUT' if existing else 'POST', api + '/test-cases/' + ID if existing else api + '/test-cases', payload)
    saved = request('GET', api + '/test-cases/' + ID)
    for key in ('title', 'description', 'expectedResult', 'preconditions', 'apiAutomationIds', 'uiAutomationIds'):
        assert saved[key] == payload[key], key
    assert saved['featureId'] == 'REQ-MFG-DIS' and saved['acId'] == 'AC-04' and saved['automation'] is True
    assert [(x['actionText'], x['expectedText']) for x in saved['steps']] == [(x['actionText'], x['expectedText']) for x in payload['steps']]
    feature = request('GET', path)
    assert feature['documentation'] == docs and next(x for x in feature['acceptanceCriteria'] if x['acId'] == 'AC-04')['text'] == TEXT
    label = 'production' if base == 'http://tcm.local' else 'stage'
    (audit / ('tcm-' + label + '-definitions.md')).write_text('# Verified UI definitions\n\n```json\n' + json.dumps(dict(endpoint=base, verified=True, featureId=feature['id'], acId=ac['id'], case=saved), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=base, definitionsVerified=True, testId=ID)), flush=True)

def lifecycle_definitions(base, audit):
    transport.BASE = base
    request = transport.client()
    api = transport.API
    path = api + '/features/REQ-MFG-DIS'
    feature = request('GET', path)
    ac = next(x for x in feature['acceptanceCriteria'] if x['acId'] == 'AC-04')
    assert ac['text'] == TEXT
    current = {x['testId']: x for x in request('GET', api + '/test-cases?featureId=REQ-MFG-DIS&limit=200')}
    block = '<!-- cpma-1277:start -->\n' + (ROOT / 'docs/REQ-MFG-DIS-COMP.md').read_text(encoding='utf-8') + '\n<!-- cpma-1277:end -->'
    docs = feature.get('documentation') or ''
    assert '<!-- cpma-1277:start -->' in docs
    docs = re.sub(r'<!-- cpma-1277:start -->.*?<!-- cpma-1277:end -->', lambda _: block, docs, flags=re.S)
    request('PUT', path, dict(documentation=docs))
    specs = [
        ('TC-DIS-COMP-UI-002', 'uiEditKeepsComponentBatchesAndRecalculatesStock',
         'UI: редагування розбору зберігає партії та точно перераховує залишки',
         'Через UI створити 2.5 од., відкрити Редагувати, збільшити до 3.5, Зберегти, відкрити й reload; потім зменшити до 1, зберегти й reload. Переглянути Залишки після кожної зміни.',
         'Обидва номери й UUID стабільні та відмінні між номенклатурами; номери read-only. Stock UI/API: input 97.5→96.5→99; outputs 1.25/3.75→1.75/5.25→0.5/1.5. Сторонній ресурс 7 і контрольна локація незмінні.'),
        ('TC-DIS-COMP-UI-003', 'uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing',
         'UI: видалення відредагованого розбору відновлює залишки; cancel не змінює партії',
         'UI create 2.5 → UI edit 3.5 → журнал → Видалити → скасувати native confirm; звірити snapshot. Повторно Видалити → підтвердити native confirm; reload журналу; переглянути Залишки.',
         'Cancel лишає запис, UUID партій і всі залишки незмінними. Confirm виконує DELETE, запис зникає з UI/journal після reload, GET 404. Input 100, outputs 0/0 UI/API; залишок кожної партії 0; контроль незмінний. Відкат актуального обсягу 3.5, а не початкового 2.5.')]
    saved_cases = []
    for test_id, method, title, action, expected in specs:
        if test_id in current:
            old = request('GET', api + '/test-cases/' + test_id)
            assert old['featureId'] == 'REQ-MFG-DIS' and old['acId'] == 'AC-04'
        payload = dict(testId=test_id, featureId='REQ-MFG-DIS', acKey='AC-04', acceptanceCriterionId=ac['id'],
            title=title, description='src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java#' + method,
            preconditions='dev; ADMIN, власні динамічні parent/source/main/control, input 100, control resource 7, outputs 0; техкарта 0.5/1.5, власна зміна. Мутації розбору тільки UI.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI',
            jiraIssueKey='CPMA-1277', tags='disassemble,component-batches,ui,lifecycle,automated', apiAutomationIds=[], uiAutomationIds=[test_id],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                   dict(stepOrder=2, actionText='Звірити GET запису/партій і залишки обох локацій; зберегти скріншоти редактора, журналу й Залишків.', expectedText=expected),
                   dict(stepOrder=3, actionText='Прибрати власні записи після методу; після класу архівувати техкарти/ресурси/локації, перевірити GET.', expectedText='Cleanup PASS; єдина остання зміна лишається лише на власній архівній локації за правилом ERP.')])
        request('PUT' if test_id in current else 'POST', api + '/test-cases/' + test_id if test_id in current else api + '/test-cases', payload)
        saved = request('GET', api + '/test-cases/' + test_id)
        for key in ('title', 'description', 'expectedResult', 'preconditions', 'apiAutomationIds', 'uiAutomationIds'):
            assert saved[key] == payload[key], (test_id, key)
        assert saved['automation'] and saved['featureId'] == 'REQ-MFG-DIS' and saved['acId'] == 'AC-04'
        assert [(s['actionText'], s['expectedText']) for s in saved['steps']] == [(s['actionText'], s['expectedText']) for s in payload['steps']]
        saved_cases.append(saved)
    feature = request('GET', path)
    assert feature['documentation'] == docs and next(x for x in feature['acceptanceCriteria'] if x['acId'] == 'AC-04')['text'] == TEXT
    label = 'production' if base == 'http://tcm.local' else 'stage'
    (audit / ('tcm-' + label + '-definitions.md')).write_text('# Lifecycle definitions verified\n\n```json\n' + json.dumps(dict(endpoint=base, verified=True, featureId=feature['id'], acId=ac['id'], cases=saved_cases), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=base, definitionsVerified=True, testIds=[c['testId'] for c in saved_cases])), flush=True)

if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--results', type=Path)
    parser.add_argument('--lifecycle', action='store_true')
    args = parser.parse_args()
    for base in ['http://tcm.local', 'http://localhost:18100']:
        if args.results:
            publish(base, args.audit, args.results)
        elif args.lifecycle:
            lifecycle_definitions(base, args.audit)
        else:
            definitions(base, args.audit)
