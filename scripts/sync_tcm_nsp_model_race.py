"""Update/read back the existing NSP new-model race contract, optionally import a real run.

Production is a fallback for an unavailable MCP connector; credentials are read
from that environment's own MCP configuration and never written to evidence.
"""
import argparse
import json
import sys
import tomllib
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-NSP-OUTPUT'
CASE = 'TC-NSP-OUT-API-006'
PREFIX = '/api/ai/projects/1'
AC = ('Одночасні операції зі спільною сировиною зберігають баланс: конфліктні не перевитрачають запас, '
      'сумісні не гублять результат. Для двох EQUIPMENT POST однієї ще відсутньої моделі й категорії '
      'з неперетинними серійними номерами, amount=2 кожен, витратою raw=3 на одиницю та raw=20 '
      'обидві операції успішні або повертається контрольований409 з безпечним повтором після GET. '
      'HTTP500 неприпустимий. Кінцевий GET: два виробництва, чотири обладнання з точними серійними '
      'та унікальними інвентарними номерами, одна модель, raw=8; контрольна локація незмінна.')
EXPECTED = ('Обидва POST успішні або контрольований409 без часткового результату, після GET і повтору '
            'лише відхиленого запиту — два виробництва, чотири обладнання тієї самої моделі/категорії '
            'з точними серійними та унікальними непорожніми інвентарними номерами, одна модель, '
            'raw=8; control raw=9, без виробництв/обладнання. HTTP500 неприпустимий.')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['production', 'local'], required=True)
    parser.add_argument('--audit-date', default='2026-10-31')
    parser.add_argument('--results', type=Path)
    args = parser.parse_args()
    audit = ROOT / 'docs/audits' / args.audit_date
    audit.mkdir(parents=True, exist_ok=True)
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    server = 'tcm-ai-prod' if args.environment == 'production' else 'tcm-ai'
    base = 'http://tcm.lab' if args.environment == 'production' else 'http://localhost:18100'
    client = TcmClient(base, cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
    feature_path, case_path = PREFIX+'/features/'+FEATURE, PREFIX+'/test-cases/'+CASE
    feature, case = client.request('GET', feature_path), client.request('GET', case_path)
    stem = 'nsp-model-race-'+args.environment
    before = audit/(stem+'-before.json')
    if not before.exists():
        before.write_text(json.dumps(dict(feature=feature, case=case), ensure_ascii=False, indent=2), encoding='utf-8')
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-06')
    assert case['acceptanceCriterionId'] == ac['id'] and case['apiAutomationIds'] == [CASE]
    marker = '<!-- NSP-NEW-MODEL-RACE -->'
    document = feature['documentation'].split(marker)[0].rstrip() + '\n\n' + marker + '\n'
    document += ('## Конкурентне створення однієї нової моделі\n\n' + AC + '\n\n'
                 'TC-NSP-OUT-API-006 → NonSeriesOutputApiTest#compatibleOutputs. ADMIN, власні динамічні '
                 'локації й дані; прогріта сесія, бар’єр, перевірене клієнтське перекриття, GET до/після '
                 'та cleanup з повторним GET. Перекриття транзакцій БД не доводиться. '
                 'Суміжні кейси: API-002 (звичайне створення), API-004 (негативна атомарність), '
                 'API-005 (конфліктна витрата). Статуси беруться лише з фактичного прогону. '
                 f'Поточний звіт: docs/audits/{args.audit_date}/nsp-model-race-report.md.\n')
    client.request('PUT', feature_path, dict(documentation=document))
    client.request('PUT', PREFIX+'/acceptance-criteria/'+str(ac['id']), dict(text=AC))
    steps = [{k: step[k] for k in ('stepOrder', 'actionText', 'expectedText')} for step in case['steps']]
    steps[2]['expectedText'] = EXPECTED
    description = case['description'].split(' Поточне покриття:')[0]
    description += (' Поточне покриття: перевірка відсутності моделі до старту, точних serialNumbers, '
                    'категорії/локації, одного model entry, journal ID та ізоляції control. '
                    f'Звіт: docs/audits/{args.audit_date}/nsp-model-race-report.md.')
    client.request('PUT', case_path, dict(title=case['title'], description=description, expectedResult=EXPECTED, steps=steps,
                                        apiAutomationIds=[CASE]))
    after_feature, after_case = client.request('GET', feature_path), client.request('GET', case_path)
    assert after_feature['documentation'].replace('\r\n', '\n') == document.replace('\r\n', '\n')
    assert next(a for a in after_feature['acceptanceCriteria'] if a['acId']=='AC-06')['text'] == AC
    assert after_case['expectedResult'] == EXPECTED and after_case['apiAutomationIds'] == [CASE]
    assert after_case['description'] == description
    assert [{k: step[k] for k in ('stepOrder', 'actionText', 'expectedText')}
            for step in after_case['steps']] == steps
    assert after_case['acceptanceCriterionId'] == ac['id'] and after_case['automation']
    assert after_case['featureId'] == FEATURE and after_case['testId'] == CASE
    saved = dict(endpoint=base, feature=after_feature, case=after_case)
    if args.results:
        payload = json.loads(args.results.read_text(encoding='utf-8'))
        assert payload['environment'] == 'dev' and payload['suite'] == 'non-series-output'
        assert all(r['testCaseId'].startswith('TC-NSP-OUT-API-') for r in payload['results'])
        if args.environment == 'local':
            raise ValueError('Use import_tcm_nsp_output.py for the supported local autotest import')
        payload['featureId'] = feature['id']
        imported = client.request('POST', PREFIX+'/test-runs/import', payload)
        assert imported['matched'] == len(payload['results']) and not imported['unmatched'] and not imported['outOfScope']
        run = client.request('GET', PREFIX+'/test-runs/'+str(imported['runId']))
        assert run['environment'] == 'dev'
        assert {i['testId']:i['status'] for i in run['items']} == {r['testCaseId']:r['status'] for r in payload['results']}
        saved.update(importResponse=imported, run=run)
    (audit/(stem+'-verified.json')).write_text(json.dumps(saved,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(endpoint=base, feature=feature['id'], case=case['id'], verified=True,
                          run=saved.get('importResponse',{}).get('runId'))))


if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    main()
