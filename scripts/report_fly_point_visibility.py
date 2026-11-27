"""Summarize one actual REQ-FPV execution without hiding setup/cleanup failures."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET
from zoneinfo import ZoneInfo, ZoneInfoNotFoundError

from sync_tcm_fly_point_visibility import AUDIT, ROOT, payload


def local_time(ms):
    utc=datetime.fromtimestamp(ms/1000,timezone.utc)
    try: zone=ZoneInfo('Europe/Kyiv')
    except ZoneInfoNotFoundError:
        assert utc.date().isoformat()=='2026-10-21'
        zone=timezone(timedelta(hours=3))
    return utc.astimezone(zone).replace(tzinfo=None).isoformat(timespec='seconds')


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('build',type=Path)
    args=parser.parse_args()
    build=args.build.resolve()
    xml=build/'surefire-reports/testng-results.xml'
    tree=ET.parse(xml)
    configs=[dict(method=m.get('name'),status=m.get('status'),message=m.findtext('exception/message'))
             for m in tree.iter('test-method') if m.get('is-config')=='true' and m.get('status')!='PASS']
    rows={}
    evidence=AUDIT/'fly-point-visibility-evidence'
    evidence.mkdir(parents=True,exist_ok=True)
    for file in (build/'allure-results').glob('*-result.json'):
        item=json.loads(file.read_text(encoding='utf-8'))
        match=re.search(r'TC-FPV-\d+',item.get('name',''))
        if not match: continue
        screenshots=[]
        attachments=list(item.get('attachments',[]))
        for container in (build/'allure-results').glob('*-container.json'):
            c=json.loads(container.read_text(encoding='utf-8'))
            if item['uuid'] in c.get('children',[]):
                for step in c.get('afters',[]): attachments.extend(step.get('attachments',[]))
        for a in attachments:
            if a.get('type')=='image/png':
                target=evidence/(match[0]+'-'+a['source'])
                shutil.copyfile(file.parent/a['source'],target)
                screenshots.append(str(target.relative_to(ROOT)))
        status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED','unknown':'NOT_RUN'}[item['status']]
        row=dict(testCaseId=match[0],status=status,durationMs=max(0,item.get('stop',0)-item['start']),
            executedAt=local_time(item['start']),errorMessage=item.get('statusDetails',{}).get('message'),
            source=str(file.relative_to(ROOT)),screenshots=screenshots)
        assert match[0] not in rows, 'Use an isolated build directory without duplicate runs'
        rows[match[0]]=row
    expected={c['testId'] for c in payload()['cases']}
    assert set(rows)==expected, (expected-set(rows),set(rows)-expected)
    results=[]
    for key in sorted(rows):
        row={k:v for k,v in rows[key].items() if k not in ('source','screenshots')}
        if configs:
            row['status']='BLOCKED'
            row['errorMessage']='Setup/cleanup/configuration failure: '+json.dumps(configs,ensure_ascii=False)
        results.append(row)
    report=dict(environment='dev',featureId='REQ-FPV',buildDirectory=str(build.relative_to(ROOT)),
        testngTotals=tree.getroot().attrib,
        configurationCounts=dict(Counter(m.get('status') for m in tree.iter('test-method') if m.get('is-config')=='true')),
        invocationCounts=dict(Counter(r['status'] for r in rows.values())),
        caseCounts=dict(Counter(r['status'] for r in results)),configurationFailures=configs,
        invocations=list(rows.values()),
        tcmImport=dict(projectId=1,remoteRunId=build.name,environment='dev',
            runName='Видимість передач між точками вильоту — dev — 21.10.2026',
            suite='fly-point-relocation-visibility',buildName='erp-auto-test Java 21 Chrome',results=results))
    AUDIT.mkdir(parents=True,exist_ok=True)
    shutil.copyfile(xml,AUDIT/'fly-point-visibility-dev-testng.xml')
    initial=ROOT/'target/fly-point-visibility-dev-20261021-recheck/surefire-reports/testng-results.xml'
    if initial.exists(): shutil.copyfile(initial,AUDIT/'fly-point-visibility-initial-testng.xml')
    path=AUDIT/'fly-point-visibility-dev-results.json'
    path.write_text(json.dumps(report,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    lines=['# Видимість переміщень між точками вильоту — dev, 21.10.2026','',
        'ERP: https://dev.cukerochka.sbs. Java 21, Chrome, без JDBC/SSH. Результат тематичного набору.', '',
        '**Фактичні тести:** '+json.dumps(report['invocationCounts'])+'.',
        '**TCM-результат із врахуванням setup/cleanup:** '+json.dumps(report['caseCounts'])+'.', '',
        'Кожен користувач має рівно дві ролі «Екіпажі: облік» + «Керівник локації» на кожній призначеній '
        'локації зі scope LOCATION. Grants перевіряються під час setup. Адміністратор лише готує й очищає дані.', '',
        'Перевіряються автор, інший користувач складу-ініціатора, батьківський батальйон, сусідній склад зі '
        'спільними точками, сторонній батальйон, завершені записи, A → B → A й reload. '
        'У кожній перевірці UI поєднано з повтором фактичного API-запиту журналу.', '']
    if all(r['status']=='PASS' for r in results):
        lines+=['Для нових передач через dev UI початковий дефект не відтворився: передачу бачать колега '
                'складу-ініціатора й батальйон, а сусідній склад та сторонній батальйон її не бачать. '
                'Створення через UI підтверджує initiatorStorageId вибраного складу.', '']
    for r in results:
        lines.append('- '+r['testCaseId']+': **'+r['status']+'**.'+
                     (' '+str(r['errorMessage'])[:2000] if r['errorMessage'] else ''))
    lines+=['','## Конфігурація та ізоляція','',
        'Конфігурація TestNG: '+json.dumps(report['configurationCounts'])+'. Конфігураційні помилки: '+str(len(configs))+'. Власні дані ізольовано; глобальний sweep вимкнено. '
        'Cleanup завершує власні активні передачі, прибирає залишки, архівує ресурс і локації, '
        'видаляє область CREWS, відкликає grants і деактивує тимчасових користувачів. '
        'Завершена історія залишається за правилами API; її ID є в Allure.', '',
        'Початкова sandbox-спроба в target/fly-point-visibility-dev-20261021 зупинилася на DNS '
        'net::ERR_NAME_NOT_RESOLVED до створення даних; 11 пропущених тестів не зараховано як виконані.', '',
        'Повторна спроба target/fly-point-visibility-dev-20261021-recheck виконала 11 тестів успішно, '
        'але завершилася помилкою cleanup: порожній resources більше не видаляє рядки інвентаризації. '
        'Фікстуру виправлено: knownResourceIds та явні removed=true з поточними version. '
        'Ресурс 5341 і рядки трьох власних локацій очищено окремо; '
        'доказ — fly-point-visibility-initial-cleanup.json. Поточний звіт стосується окремого повторного запуску.', '',
        '## Артефакти та межі','',
        '- [Документація і кейси](../../REQ-FPV-fly-point-relocation-visibility.md).',
        '- [Машинний результат](fly-point-visibility-dev-results.json).',
        '- [TestNG](fly-point-visibility-dev-testng.xml).',
        '- Allure: `'+str((build/'allure-results').relative_to(ROOT))+'`.', '',
        'Не перевіряються міграція старих записів, скасовані/втрачені передачі, прямі URL деталей, експорт '
        'і перемикання dropdown без reload. Попереднє REQ-WMS-006/AC-15 має інше очікування історії; '
        'суперечність зафіксовано в документації без зміни старих кейсів.']
    (AUDIT/'fly-point-visibility-dev-report.md').write_text('\n'.join(lines)+'\n',encoding='utf-8')
    print(json.dumps(dict(invocations=report['invocationCounts'],cases=report['caseCounts'],configurationFailures=len(configs))))


if __name__=='__main__': main()
