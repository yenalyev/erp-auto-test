"""Refresh the existing Details-panel contract and verify all eleven cases.

Uses each TCM's own credentials without logging them. Run imports are optional;
local imports use the maintained non-series-output importer.
"""
import argparse
import json
import sys
import tomllib
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-NSP-OUTPUT'
UI_CASE = 'TC-NSP-OUT-UI-001'
IDS = [f'TC-NSP-OUT-API-{i:03}' for i in range(1, 8)] + [f'TC-NSP-OUT-UI-{i:03}' for i in range(1, 5)]
AC = ('У видимій панелі «Деталі» доступна одна радіогрупа з трьома точними опціями: '
      '«Створити і зберегти в залишки», «Створити і зберегти в обладнання», '
      '«Не зберігати в залишки». Реальне перемикання кожної опції залишає вибраною лише одну.')
EXPECTED = ('У видимій картці «Деталі» одна радіогрупа з точними трьома назвами; '
            'після натискання кожної опції вибрана лише вона. Збереження не виконується.')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['local', 'production'], required=True)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--results', type=Path)
    args = parser.parse_args()
    args.audit.mkdir(parents=True, exist_ok=True)
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    server, base = ('tcm-ai', 'http://localhost:18100') if args.environment == 'local' else ('tcm-ai-prod', 'http://tcm.lab')
    client = TcmClient(base, cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
    feature_path = PREFIX+'/features/'+FEATURE
    feature = client.request('GET', feature_path)
    cases = [client.request('GET', PREFIX+'/test-cases/'+tid) for tid in IDS]
    stem = args.environment+'-tcm'
    before = args.audit/(stem+'-before.json')
    if not before.exists():
        before.write_text(json.dumps(dict(endpoint=base, feature=feature, cases=cases), ensure_ascii=False, indent=2), encoding='utf-8')
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-01')
    case = next(c for c in cases if c['testId'] == UI_CASE)
    assert case['featureId'] == FEATURE and case['acceptanceCriterionId'] == ac['id']
    marker = '<!-- NSP-OUTPUT-DETAILS-PANEL -->'
    section = ('\n\n'+marker+'\n## Радіоопції в панелі «Деталі»\n\n'+AC+'\n\n'
               'TC-NSP-OUT-UI-001 → NonSeriesOutputUiTest#radioOptionsAreExclusive; '
               'NonSeriesOutputPage#assertOptions обмежує пошук карткою «Деталі». '
               'Повторний повний прогін: 7 API і 4 UI сценарії; збереження трьох режимів, '
               'негативна атомарність, ізоляція, перегони та права. '
               'Звіт: '+args.audit.relative_to(ROOT).as_posix()+'/report.md. '
               'Статуси публікуються лише за фактичним TestNG/Allure виконанням.\n')
    documentation = feature['documentation'].split(marker)[0].rstrip()+section
    description = ('Автотест NonSeriesOutputUiTest#radioOptionsAreExclusive. '
                   'NonSeriesOutputPage#assertOptions перевіряє саме картку «Деталі». '
                   'Вимога docs/REQ-NSP-OUTPUT.md; звіт '+args.audit.relative_to(ROOT).as_posix()+'/report.md.')
    steps = [{k:s[k] for k in ('stepOrder','actionText','expectedText')} for s in case['steps']]
    steps[0].update(actionText='Відкрити форму на власній локації EQUIPMENT/PRODUCE; у видимій картці «Деталі» натиснути кожну з трьох радіоопцій.', expectedText=EXPECTED)
    # Partial merges preserve unrelated AC, cases, automation links and run history.
    client.request('PUT', feature_path, dict(documentation=documentation))
    client.request('PUT', PREFIX+'/acceptance-criteria/'+str(ac['id']), dict(text=AC))
    client.request('PUT', PREFIX+'/test-cases/'+UI_CASE, dict(title=case['title'], description=description, expectedResult=EXPECTED, steps=steps, uiAutomationIds=[UI_CASE]))
    saved_feature = client.request('GET', feature_path)
    saved_cases = [client.request('GET', PREFIX+'/test-cases/'+tid) for tid in IDS]
    assert saved_feature['documentation'] == documentation
    assert next(a for a in saved_feature['acceptanceCriteria'] if a['acId']=='AC-01')['text'] == AC
    assert {a['acId']:a['text'] for a in saved_feature['acceptanceCriteria'] if a['acId']!='AC-01'} == {a['acId']:a['text'] for a in feature['acceptanceCriteria'] if a['acId']!='AC-01'}
    for actual in saved_cases:
        assert actual['featureId'] == FEATURE and actual['automation']
        assert actual['testId'] in actual['apiAutomationIds']+actual['uiAutomationIds']
        if actual['testId'] == UI_CASE:
            assert actual['expectedResult'] == EXPECTED and actual['description'] == description
            assert [{k:s[k] for k in ('stepOrder','actionText','expectedText')} for s in actual['steps']] == steps
    saved = dict(endpoint=base, feature=saved_feature, cases=saved_cases, readbackVerified=True)
    if args.results:
        if args.environment != 'production':
            raise ValueError('Local run import: use import_tcm_nsp_output.py')
        body = json.loads(args.results.read_text(encoding='utf-8'))
        assert body['environment']=='dev' and body['suite']=='non-series-output'
        assert {r['testCaseId'] for r in body['results']} == set(IDS)
        body['featureId'] = feature['id']
        imported = client.request('POST', PREFIX+'/test-runs/import', body)
        assert imported['matched']==11 and not imported['unmatched'] and not imported['outOfScope']
        run = client.request('GET', PREFIX+'/test-runs/'+str(imported['runId']))
        assert {i['testId']:i['status'] for i in run['items']} == {r['testCaseId']:r['status'] for r in body['results']}
        saved.update(importResponse=imported, run=run)
    (args.audit/(stem+'-verified.json')).write_text(json.dumps(saved, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(endpoint=base, featureId=feature['id'], cases=len(saved_cases), run=saved.get('importResponse',{}).get('runId'), verified=True)))


if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    main()
