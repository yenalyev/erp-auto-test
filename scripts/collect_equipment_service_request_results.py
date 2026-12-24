"""Preserve TestNG/Allure evidence and build idempotent TCM payloads from real runs."""
import json
import re
import shutil
import xml.etree.ElementTree as ET
from datetime import datetime, timezone, timedelta
from pathlib import Path

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-16/equipment-service-requests-r1'
RUNS=[('r1','REQ-EQU-SREQ'),('r2','REQ-EQU-SREQ'),('r3','REQ-EQU-SREQ'),('r4','REQ-EQU-SREQ'),('r5','REQ-EQU-SREQ'),('r6','REQ-EQU-SREQ'),('adjacent-r1','REQ-EQU-BULK-EDIT')]
RUN_DATE='20261216'
SOURCE_PREFIX='equipment-service-requests-'
REMOTE_PREFIX='equipment-service-requests-dev-'
RESULT_NOTES={}

def md(name,obj):
    (AUDIT/(name+'.md')).write_text('# Execution evidence\n\n```json\n'+json.dumps(obj,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def walk(obj):
    yield from obj.get('attachments',[])
    for step in obj.get('steps',[]):yield from walk(step)

def collect():
    AUDIT.mkdir(parents=True,exist_ok=True)
    payloads=[];summary=[];latest={}
    for label,feature in RUNS:
        source=ROOT/'target'/(SOURCE_PREFIX+label)
        result=source/'surefire-reports/testng-results.xml'
        if not result.exists():continue
        tree=ET.parse(result).getroot()
        configs=[dict(name=m.get('name'),status=m.get('status'),message=''.join(m.find('exception/message').itertext()).strip() if m.find('exception/message') is not None else '') for m in tree.findall('.//test-method') if m.get('is-config')=='true']
        evidence=dict(label=label,source=str(source.relative_to(ROOT)),totals=tree.attrib,configurationFailures=[m for m in configs if m['status']!='PASS'],cleanup=[m for m in configs if m['name'] in ['cleanup','globalTeardown']],tests=[])
        results=[]
        images=AUDIT/'screenshots'/label
        for path in sorted((source/'allure-results').glob('*-result.json'),key=lambda p:p.stat().st_mtime):
            r=json.loads(path.read_text(encoding='utf-8'))
            match=re.search(r'\[(TC-[^\]]+)\]',r.get('name',''))
            if not match:continue
            tid=match.group(1);status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}.get(r['status'])
            assert status,r['status']
            message=r.get('statusDetails',{}).get('message') or None
            if label=='r1' and tid in ['TC-EQU-SREQ-API-001','TC-EQU-SREQ-UI-001']:
                message='Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n'+(message or '')
            if label=='r1' and tid in ['TC-EQU-SREQ-API-006','TC-EQU-SREQ-UI-003']:
                message='Помилка тестового canonical permission key; виправлено, повтор — r2.\n'+(message or '')
            if label=='r2' and tid=='TC-EQU-SREQ-UI-005':message='Помилка тестового confirmation selector; виправлено, повтор — r5.\n'+(message or '')
            if label=='r3' and tid=='TC-EQU-SREQ-API-012':message='Помилка тесту: query search у assets підтримує інвентарний/серійний номер; прибрано зайвий пошук за назвою в сценарії location filter. Повтор — r5.\n'+(message or '')
            if label=='completion-r2' and tid=='TC-EQU-SREQ-API-019':message='Помилка тестового assert: явна зміна власника на поточну службу змінює похідний state ISSUED→IN_STOCK. Не є дефектом збереження власника. Cleanup також повідомив помилку перевірки sender через ієрархічний receiverIds; власні дані retired/archived. Див. виправлений повтор completion-r3 і cleanup manifest readback.\n'+(message or '')
            if label=='completion-r3' and tid=='TC-EQU-SREQ-API-019':message='Помилка парсера Markdown recovery manifest у тестовій фікстурі до виконання transfer. Виправлено; повтор completion-r4. Cleanup цього виконання перевіряється окремо.\n'+(message or '')
            if label=='completion-r4' and tid=='TC-EQU-SREQ-API-019':message='HTTP 409 під час arrange receipt за GET version; cleanup повторним свіжим GET успішно завершив отримання і retired/archived власні дані. Fixture доповнено одним контрольованим reopen/GET replay на 409; незмінний snapshot не повторюється. Повтор completion-r5. Причину фонового інкременту version не встановлено.\n'+(message or '')
            if label=='r2' and tid=='TC-EQU-SREQ-API-011':message='Історична помилка передумови тесту: актору A не надано equipment.service.manage на фізичній локації. Цей 400 не доводить продуктовий дефект зняття позначки. Виправлений ретест — role-r1.\n'+(message or '')
            if label=='completion-r1' and tid=='TC-EQU-SREQ-API-020':message='Історична помилка передумови тесту: equipment.update надано на службу A замість фізичної локації майна. Цей 403 не доводить продуктовий дефект списання службою. Виправлений ретест — role-r1.\n'+(message or '')
            if label=='role-r1' and tid=='TC-EQU-SREQ-API-010' and status=='FAIL' and 'Локація не списує' in (message or ''):
                message='ПРОДУКТОВИЙ ДЕФЕКТ, повторено з перевіреними effective правами: локаційний редактор без service.manage/decide A отримав 200 на RETIRED для free і marked; GET підтверджує зміну. Помилки передумов позитивних API-011/020 до цього FAIL не належать.\n'+message
            if label=='marking-r1' and tid=='TC-EQU-SREQ-UI-015':
                message='ПОМИЛКА ТЕСТОВОГО HELPER, не продуктовий блокер: EquipmentListPage чекав співробітників у combobox nth(1), але на просторі служби це категорія служби. Майно було завантажене. Helper виправлено; повтор — marking-r2.\n'+(message or '')
            if label=='remote-category-ui-r1' and tid=='TC-EQU-SREQ-UI-016' and status=='FAIL' and 'Посилання на 2 одиниці без категорії' in (message or ''):
                message='ПРОДУКТОВИЙ UI-БЛОКЕР: довідник служби показує 2 одиниці без категорії, але реальний перехід /equipment?serviceCategory=none надсилає storageIds=A разом із serviceId=A і показує лише фізично власну одиницю. Віддалене marked майно видно в assets, у його картці немає Редагувати. Права equipment.update A=true, physical target/control=false перевірені; категорія успішно створена через UI. Bulk select/category/save для remote недосяжні; жодного API assign, GET serviceCategory=null, фізичні й контрольні дані незмінні.\n'+message
            note=RESULT_NOTES.get((label,tid)) or RESULT_NOTES.get((label,'*'))
            if note:message=note+'\n'+(message or '')
            item=dict(testCaseId=tid,status=status,durationMs=max(0,r['stop']-r['start']),executedAt=datetime.fromtimestamp(r['stop']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),errorMessage=message)
            results.append(item)
            test=dict(item,name=r['name'],allureStatus=r['status'],screenshots=[],attachments=[])
            for attachment in walk(r):
                file=source/'allure-results'/attachment['source']
                if attachment.get('type')=='image/png' and file.exists():
                    images.mkdir(parents=True,exist_ok=True);shutil.copy2(file,images/file.name)
                    test['screenshots'].append(dict(name=attachment['name'],path=str((images/file.name).relative_to(AUDIT)).replace('\\','/')))
                elif (attachment['name'].startswith('Notification observation') or attachment['name'].startswith('Write-off by location') or attachment['name'].startswith('Write-off by unauthorized actor') or attachment['name'] in ['Remote service category UI evidence','Service category assignment','Service marking and category readback','Role prerequisites','Location head role and grants','Unmark role readback','Write-off role readback','Edit service','Create requests','Decisions','Service overview','Service assets by location','Client HTTP intervals','Concurrent HTTP intervals and responses','Compatible concurrent intervals','Request after another service claim','First workspace user\'s new-request notifications','Second workspace user\'s new-request notifications','Bell dependency evidence','Bell polling evidence','Bell delivery diagnostic after UI timeout','Received transfer','Same-location ownership snapshots','Transfer ownership snapshots','Write-off by marking service','Sent ownership transfer','Previous transfer cleanup readback','Transfer receipt attempt']) and file.exists():
                    test['attachments'].append(dict(name=attachment['name'],content=file.read_text(encoding='utf-8')))
            evidence['tests'].append(test);latest[tid]=dict(label=label,**test)
        # Include fixture cleanup attachments from Allure after-method containers.
        cleanup=[]
        for p in (source/'allure-results').glob('*-container.json'):
            container=json.loads(p.read_text(encoding='utf-8'))
            for after in container.get('afters',[]):
                for a in walk(after):
                    if a['name'] in ['Service request cleanup','Equipment quantity cleanup','Service category cleanup']:
                        file=source/'allure-results'/a['source']
                        if file.exists():cleanup.append(dict(name=a['name'],content=file.read_text(encoding='utf-8')))
        evidence['cleanupAttachments']=cleanup
        assert len(results)==int(tree.attrib['total']),(label,len(results),tree.attrib)
        md(label+'-results',evidence);summary.append(dict(label=label,totals=tree.attrib,configurationFailures=evidence['configurationFailures'],cleanup=evidence['cleanup']))
        payloads.append(dict(featureBusinessId=feature,remoteRunId=REMOTE_PREFIX+RUN_DATE+'-'+label,runName='Equipment service requests / '+label,environment='dev',suite='equipment-service-requests' if feature=='REQ-EQU-SREQ' else 'equipment-bulk-edit-adjacent',results=results))
    md('run-payloads',payloads);md('execution-summary',dict(runs=summary,latest=latest))
    print(json.dumps(dict(runs=[dict(label=s['label'],totals=s['totals']) for s in summary],latestCounts={s:sum(v['status']==s for k,v in latest.items() if k.startswith('TC-EQU-SREQ-')) for s in ['PASS','FAIL','SKIPPED']})))

if __name__=='__main__':collect()
