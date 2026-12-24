"""Synchronize the agreed remote-only service model and its new execution evidence."""
import argparse
import hashlib
import json
import shutil
import tomllib
import xml.etree.ElementTree as ET
from pathlib import Path
import collect_equipment_service_request_results as collect
import sync_tcm_equipment_service_requests as sync
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/remote-only-service-r1'
BASE = '/api/ai/projects/1'
RUN = 'remote-only-service-20261218-r1'
FRAMEWORK = 'remote-only-service-framework-20261218-r1'
NOTE = ('Погоджена модель: служба A не має фізично власного майна. Її майно — лише позначені A одиниці '
        'на інших фізичних локаціях L1/L2. Фільтр «без категорії» містить усі позначені A одиниці без '
        'службової категорії незалежно від локації, виключає B та майно без служби. Користувач із '
        'equipment.read/update на A має призначати категорію A через UI без equipment.update на L1/L2. '
        'Змінюється лише serviceCategory; повторний GET/reopen і лічильники відображають результат; '
        'інші одиниці та фізичні поля незмінні, помилки/пропуски не показуються повним успіхом. '
        'Історичні прогони з фізично власним майном збережені, але не доводять цю модель.')

def save(name, obj):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT/(name+'.md')).write_text('# Remote-only service evidence\n\n```json\n'+json.dumps(obj, ensure_ascii=False, indent=2)+'\n```\n',encoding='utf-8')

def definitions(c, label):
    feature=c.request('GET',BASE+'/features/REQ-EQU-SREQ')
    improvement=c.request('GET',BASE+'/features/IMP-EQU-SREQ-REMOTE-CATEGORY')
    cases=[c.request('GET',BASE+'/test-cases/TC-EQU-SREQ-UI-'+suffix) for suffix in ['015','016']]
    save(label+'-before',dict(endpoint=c.base_url,feature=feature,improvement=improvement,cases=cases))
    for obj, file in [(feature,'REQ-EQU-SREQ.md'),(improvement,'IMP-EQU-SREQ-REMOTE-CATEGORY.md')]:
        doc=(ROOT/'docs'/file).read_text(encoding='utf-8')
        c.request('PUT',BASE+'/features/'+obj['featureId'],dict(documentation=doc))
        saved=c.request('GET',BASE+'/features/'+obj['featureId'])
        assert saved['documentation']==doc
    ac=next(a for a in feature['acceptanceCriteria'] if a['acId']=='AC-10')
    ac_text=next(line.split('**AC-10.** ',1)[1] for line in (ROOT/'docs/REQ-EQU-SREQ.md').read_text(encoding='utf-8').splitlines() if '**AC-10.** ' in line)+'\n\n'+NOTE
    c.request('PUT',BASE+'/acceptance-criteria/'+str(ac['id']),dict(featureId='REQ-EQU-SREQ',acKey='AC-10',text=ac_text))
    for case in cases:
        is_ui15=case['testId'].endswith('015')
        action=('ADMIN створює лише віддалені requested/direct та непозначений контроль. Scoped A без update фізичних локацій '
                'через UI приймає запит та позначає Моє; stock A порожній. У довіднику UI створює категорію; '
                'через API тим самим actor призначає її requested/direct. GET categoryCount=2 та ізоляція контроль/B. '
                'Метод acceptClaimAndRemoteServiceCategoryHaveNoCategoryProfileBlocker.') if is_ui15 else (
                'ADMIN створює remote на L1 та otherRemote на L2, обидві позначені A, майно B й без служби як контроль. '
                'Stock A порожній. Scoped A read/update на A, read без update L1/L2. UI створити категорію → assets з двома '
                'remote → count 2 без категорії → обрати remote → категорія A → save. GET та повторне відкриття; '
                'інші remote/B/unmarked і фізичні поля незмінні. API assign не використовується. '
                'Метод remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate.')
        expected=('UI accept/claim та створення категорії успішні; API updated=2/skipped=[], GET serviceCategory двох віддалених '
                  'одиниць і categoryCount=2; контроль/B/фізичні поля незмінні. Цей PASS не доводить remote UI assignment.') if is_ui15 else NOTE
        body={k:case.get(k) for k in ['testType','status','priority','severity','tags','apiAutomationIds','uiAutomationIds']}
        body.update(featureId='REQ-EQU-SREQ',acKey='AC-10',acceptanceCriterionId=ac['id'],
                    title='Служба без власного майна: '+('UI прийняття/Моє та категорія віддаленим через API' if is_ui15 else 'UI призначення категорії позначеному віддаленому майну'),
                    description=action+' Докази: docs/audits/2026-12-18/remote-only-service-r1/. '+NOTE,
                    preconditions='ERP dev; динамічні A/B/L1/L2; ADMIN arrange; майно фізично лише на L1/L2; A stock=[]; scoped actor; cleanup з GET.',
                    expectedResult=expected,steps=[dict(stepOrder=1,actionText=action,expectedText=expected),dict(stepOrder=2,actionText='Виконати fixture cleanup власних даних, повторні GET видалення/архівації.',expectedText='Cleanup PASS; сторонні дані незмінні.')])
        c.request('PUT',BASE+'/test-cases/'+case['testId'],body)
        saved=c.request('GET',BASE+'/test-cases/'+case['testId'])
        for k in ['title','description','expectedResult','preconditions']:assert saved[k]==body[k],k
        for k in ['id','testId','automation','uiAutomationIds','executionStatus']:assert saved[k]==case[k],k
    saved_feature=c.request('GET',BASE+'/features/REQ-EQU-SREQ')
    assert next(a['text'] for a in saved_feature['acceptanceCriteria'] if a['acId']=='AC-10')==ac_text
    for old in feature['acceptanceCriteria']:
        if old['acId']!='AC-10':assert next(a['text'] for a in saved_feature['acceptanceCriteria'] if a['acId']==old['acId'])==old['text']
    save(label+'-definitions-verified',dict(endpoint=c.base_url,feature=saved_feature,improvement=c.request('GET',BASE+'/features/IMP-EQU-SREQ-REMOTE-CATEGORY'),cases=[c.request('GET',BASE+'/test-cases/'+case['testId']) for case in cases]))
    print(label,'remote-only requirements, AC-10 and cases verified',flush=True)

def collect_results():
    collect.AUDIT=AUDIT;collect.SOURCE_PREFIX='';collect.REMOTE_PREFIX='ro-';collect.RUN_DATE='20261218'
    collect.RUNS=[(RUN,'REQ-EQU-SREQ')];collect.collect()
    for name in [RUN,FRAMEWORK]:
        src=ROOT/'target'/name/'surefire-reports/testng-results.xml'
        if not src.exists():continue
        dest=AUDIT/name;dest.mkdir(exist_ok=True);shutil.copy2(src,dest/src.name)
        tree=ET.parse(src).getroot()
        save(name+'-summary',dict(totals=tree.attrib,configurationFailures=[m.attrib for m in tree.findall('.//test-method') if m.get('is-config')=='true' and m.get('status')!='PASS'],completeness=[m.attrib for c in tree.findall('.//class') if c.get('name','').endswith('RegressionSuiteCompletenessTest') for m in c.findall('test-method') if m.get('is-config')!='true']))
    for f in (ROOT/'target'/RUN/'allure-results').glob('*-result.json'):
        r=json.loads(f.read_text(encoding='utf-8'))
        for a in collect.walk(r):
            if a['name']=='Remote category navigation readback':save('navigation-readback',json.loads((f.parent/a['source']).read_text(encoding='utf-8')))
    p=ROOT/'src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java'
    save('source-hash',dict(path=str(p.relative_to(ROOT)),sha256=hashlib.sha256(p.read_bytes()).hexdigest()))

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('mode',choices=['definitions','collect','results']);p.add_argument('--environment',choices=['production','stage']);args=p.parse_args()
    if args.mode=='collect':collect_results()
    else:
        assert args.environment
        cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        key,url=('tcm-ai-prod','http://tcm.local') if args.environment=='production' else ('tcm-ai','http://localhost:18100')
        c=TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        if args.mode=='definitions':definitions(c,args.environment)
        else:
            historical=[811,812] if args.environment=='production' else [483,484]
            before=[c.request('GET',BASE+'/test-runs/'+str(i)) for i in historical]
            sync.AUDIT=AUDIT;sync.publish(c,args.environment)
            after=[c.request('GET',BASE+'/test-runs/'+str(i)) for i in historical]
            assert before==after
            save(args.environment+'-history-preserved',dict(endpoint=url,runIds=historical,unchanged=True,runs=after))
