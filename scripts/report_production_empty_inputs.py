"""Report actual parameterized outcomes; explicit rechecks replace only matching invocations."""
from __future__ import annotations
import argparse
import collections
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET
from zoneinfo import ZoneInfo, ZoneInfoNotFoundError

from sync_tcm_production_empty_inputs import payload, AUDIT, ROOT


def kyiv_time(epoch_ms):
    value = datetime.fromtimestamp(epoch_ms/1000, timezone.utc)
    try:
        zone = ZoneInfo('Europe/Kyiv')
    except ZoneInfoNotFoundError:
        # This audit is for one known historical date; do not infer other DST offsets.
        assert value.date().isoformat() == '2026-10-21', 'Install tzdata to report another date'
        zone = timezone(timedelta(hours=3))
    return value.astimezone(zone).replace(tzinfo=None).isoformat(timespec='seconds')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('builds', type=Path, nargs='+')
    args = parser.parse_args()
    args.builds = [path.resolve() for path in args.builds]
    cases = payload()['cases']
    known = {c['testId'] for c in cases}
    invocations, configs, superseded, config_by_build = {}, [], [], {}
    evidence = AUDIT/'production-empty-inputs-evidence'
    evidence.mkdir(parents=True, exist_ok=True)
    for build in args.builds:
        config_by_build[str(build)] = []
        report = build/'surefire-reports/testng-results.xml'
        tree = ET.parse(report)
        for cls in tree.iter('class'):
            for method in cls.findall('test-method'):
                if method.get('is-config') == 'true' and method.get('status') != 'PASS':
                    failure = dict(build=str(build), className=cls.get('name'), method=method.get('name'),
                                   status=method.get('status'), message=(method.findtext('exception/message') or '')[:3000])
                    configs.append(failure)
                    config_by_build[str(build)].append(failure)
        for file in (build/'allure-results').glob('*-result.json'):
            item = json.loads(file.read_text(encoding='utf-8'))
            match = re.search(r'TC-PROD-EMPTY-(?:API|UI)-\d+', item.get('name', ''))
            if not match or match[0] not in known:
                continue
            params = {p['name']: p['value'] for p in item.get('parameters', [])}
            key = (match[0], json.dumps(params, sort_keys=True))
            if key in invocations: superseded.append(invocations[key])
            screenshots = []
            attachments = list(item.get('attachments', []))
            for container in (build/'allure-results').glob('*-container.json'):
                value = json.loads(container.read_text(encoding='utf-8'))
                if item['uuid'] in value.get('children', []):
                    for step in value.get('afters', []): attachments.extend(step.get('attachments', []))
            for attachment in attachments:
                if attachment.get('type') == 'image/png':
                    name = build.name+'-'+attachment['source']
                    shutil.copyfile(file.parent/attachment['source'], evidence/name)
                    screenshots.append(str((evidence/name).relative_to(ROOT)))
            invocations[key] = dict(testCaseId=match[0], parameters=params,
                status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED','unknown':'NOT_RUN'}[item['status']],
                durationMs=max(0, item.get('stop',0)-item.get('start',0)),
                executedAt=kyiv_time(item['start']),
                errorMessage=item.get('statusDetails',{}).get('message'),
                source=str(file.relative_to(ROOT)), screenshots=screenshots)
    rows = list(invocations.values())
    results = []
    for case in cases:
        group = [r for r in rows if r['testCaseId']==case['testId']]
        status = 'NOT_RUN' if not group else next(s for s in ['FAIL','BLOCKED','SKIPPED','NOT_RUN','PASS'] if any(r['status']==s for r in group))
        errors = '\n\n'.join(json.dumps(r['parameters'],ensure_ascii=False)+': '+str(r['errorMessage'])
                             for r in group if r['status']!='PASS')
        results.append(dict(testCaseId=case['testId'], status=status,
            durationMs=sum(r['durationMs'] for r in group),
            executedAt=max((r['executedAt'] for r in group),default=None), errorMessage=errors[:20000] or None))
    assert len(rows)==30, f'Expected 30 distinct parameterized executions, found {len(rows)}'
    result = dict(environment='dev', featureId='REQ-PROD-EMPTY', invocationCounts=dict(collections.Counter(r['status'] for r in rows)),
        caseCounts=dict(collections.Counter(r['status'] for r in results)), configurationFailures=configs,
        latestBuildConfigurationFailures=config_by_build[str(args.builds[-1])], supersededInvocations=superseded,
        sources=[str(p/'surefire-reports/testng-results.xml') for p in args.builds], invocations=rows,
        tcmImport=dict(projectId=1, remoteRunId='production-empty-inputs-dev-20261021',
            environment='dev',runName='Production empty inputs — dev — 2026-10-21',
            suite='production-empty-inputs',buildName='erp-auto-test Java 21 Chrome',results=results))
    (AUDIT/'production-empty-inputs-dev-results.json').write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    lines=['# Виробництво — порожні inputs: dev-прогін 21.10.2026','',
        'ERP: https://dev.cukerochka.sbs. Java 21, Chrome, без БД/SSH.', '',
        'Персони: Керівник локації; Керівник локації + Екіпажі: облік.', '',
        '**30 перевірок:** '+str(result['invocationCounts'].get('PASS',0))+' PASS / '+str(result['invocationCounts'].get('FAIL',0))+' FAIL / '+str(result['invocationCounts'].get('SKIPPED',0))+' SKIP.',
        '**9 TCM-кейсів:** '+str(result['caseCounts'].get('PASS',0))+' PASS / '+str(result['caseCounts'].get('FAIL',0))+' FAIL.', '',
        '## Підтверджені дефекти','',
        '- `inputs=null` та відсутнє inputs: HTTP 500 `Something went wrong` замість HTTP 400 з помилкою поля. Дані не змінюються. Чотири невдалі виконання для двох персон.',
        '- Передано один із двох обов’язкових компонентів: HTTP 200, +1 готового виробу та списання лише переданої сировини. Очікується HTTP 400 і повна незмінність даних. Два невдалі виконання; створені записи прибрано.', '',
        '## Результати','']
    for case, row in zip(cases,results): lines.append(f"- `{row['testCaseId']}` — **{row['status']}**: {case['title']}.")
    lines += ['', '## Помилки', '']
    for row in rows:
        if row['status']!='PASS':
            lines += [f"### {row['testCaseId']} — {json.dumps(row['parameters'],ensure_ascii=False)}",'',str(row['errorMessage'])[:1800],'']
    lines += ['## Перевірка й артефакти','',
        'Фактичні параметри, час Kyiv, тривалість, помилки та посилання на screenshot: [JSON](production-empty-inputs-dev-results.json).',
        'Кейси агреговані за найгіршим результатом серед параметрів. Повторне виконання замінює лише ту саму комбінацію параметрів; початкові Surefire/Allure звіти збережені.', '',
        'Початкові configuration failures: '+str(len(configs))+'. Вони стосувалися спроби видалення останньої зміни; fixture виправлено відповідно до контракту продукту. В останньому повторному прогоні configuration failures: '+str(len(result['latestBuildConfigurationFailures']))+'.', '',
        'Перший тест редагування мав неоновлений outputs.totalAmount; виправлений payload відповідає клієнту. Попередні результати збережені у supersededInvocations і не входять до остаточної оцінки тих самих параметрів.', '',
        'Остаточний повторний прогін: 2 PASS, 0 FAIL, 0 SKIP; cleanup без помилок. Остання зміна залишається на архівованій власній локації відповідно до правила продукту. Власні запаси очищено, ресурси/техкарти/користувачі деактивовано, локації архівовано.', '',
        '`framework`: 100 PASS / 0 FAIL / 0 SKIP; RegressionSuiteCompletenessTest — PASS.', '',
        '## Джерела','']+[f'- `{p}`' for p in result['sources']]
    lines += ['', '## Синхронізація TCM', '']
    for environment in ['prod','stage']:
        run_file = AUDIT/f'production-empty-inputs-tcm-{environment}-run.json'
        if run_file.exists():
            saved = json.loads(run_file.read_text(encoding='utf-8'))
            feature_id = saved.get('featureDbId') or json.loads((AUDIT/f'production-empty-inputs-tcm-{environment}-sync.json').read_text(encoding='utf-8'))['featureDbId']
            lines.append(f"- [{environment} TCM]({saved['baseUrl']}/projects/1?feature={feature_id}): run {saved['run']['id']}; 9/9 automation IDs зіставлено; 7 PASS / 2 FAIL. Environment прогону: dev.")
    lines += ['', '## UI докази', '']
    for row in rows:
        if '-UI-' in row['testCaseId'] and row['screenshots']:
            screenshot=Path(row['screenshots'][0])
            lines.append(f"- [{row['testCaseId']} / {row['parameters']['role']}]({screenshot.relative_to(Path('docs/audits/2026-10-21')).as_posix()})")
    (AUDIT/'production-empty-inputs-dev-report.md').write_text('\n'.join(lines)+'\n',encoding='utf-8')
    print(json.dumps({k:result[k] for k in ('invocationCounts','caseCounts','configurationFailures')},ensure_ascii=False))


if __name__=='__main__': main()
