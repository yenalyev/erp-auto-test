"""Transport-request contract and actual-result synchronization at explicit TCM endpoints."""
import json
import argparse
import re
import socket
from functools import lru_cache
from concurrent.futures import ThreadPoolExecutor
import xml.etree.ElementTree as ET
from pathlib import Path
from urllib.parse import quote
from sync_tcm_product_weight import client
from sync_tcm_location_region_archive import publish

socket.getaddrinfo = lru_cache(maxsize=32)(socket.getaddrinfo)

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/transport-requests-r1'
FEATURE = 'REQ-LOG-TR'
PREFIX = '/api/ai/projects/1'
SPECS = [
 ('API-001','AC-02','calculatedWeightPersistsWithoutInventoryEffects','500 г × 600 = 300 кг; збереження та ізоляція складу'),
 ('API-002','AC-01','requiredFieldsAndInvalidCargoAreRejected','Обов’язкові поля й невалідний вантаж відхиляються'),
 ('API-003','AC-03','manualWeightSurvivesPiecesChangeAndResetRecalculates','Ручна вага та повернення розрахунку'),
 ('API-004','AC-17','typedPlacesMixedCargoAndDimensionsPersist','Текстові місця, чотири типи вантажу, габарити й підсумки'),
 ('API-005','AC-07','addressesAndResourceChangesDoNotRewriteSubmittedSnapshot','Адреси без дублів та незмінність знімка після зміни довідників'),
 ('API-006','AC-15','rolesLifecycleAndDeclineReasonAreEnforced','Права автора/логіста, життєвий цикл і причина відхилення'),
 ('API-007','AC-10','staleDecisionsCannotOverwriteEditedRequest','Застаріле рішення не переписує відредаговану заявку'),
 ('API-008','AC-10','concurrentEditAndDecisionHaveOneWinner','Конкурентні редагування й рішення мають одного переможця'),
 ('API-009','AC-14','concurrentCreatesHaveUniqueNumbersAndNoStockEffects','Конкурентні сумісні заявки: унікальні номери та ізоляція'),
 ('API-010','AC-16','managerFiltersCountersGroupingAndCargoOptions','Фільтри, лічильники, сортування та групування палет'),
 ('UI-001','AC-01','missingFieldsAreHighlightedWithoutSubmitting','Порожня форма підсвічує всі обов’язкові поля'),
 ('UI-002','AC-03','palletWeightManualOverrideResetAndSave','UI розрахунок, ручна вага, reset та збереження'),
 ('UI-003','AC-04','typedPlacesAndCargoSubmitAndDatesUseDayFirst','Текстові місця й вантаж, збереження та формат дат'),
 ('UI-004','AC-06','internalAddressLockedAndExternalAddressReused','Адреса внутрішньої незмінна, зовнішня зберігається та підставляється'),
 ('UI-005','AC-12','managerGroupsDetailsAndTabletLayout','Журнал, деталі, групування та планшет 744 px'),
 ('UI-006','AC-10','staleManagerDecisionOffersUpdatedRequest','Конфлікт версії пропонує оновлену заявку'),
 ('UI-007','AC-09','declineReasonVisibleAndCancellationRequiresConfirmation','Причина відхилення та підтвердження скасування'),
 ('UI-008','AC-17','dimensionsDialogPersistsPalletAndLongCargo','Діалог габаритів палет і довгоміру зберігає точні розміри'),
 ('UI-009','AC-18','multipleExternalAddressesCanBeManagedInDialog','Додавання, редагування та прибирання кількох адрес у UI'),
 ('UI-010','AC-16','managerFiltersAndStatusCountersFollowUiActions','Фільтри всіх полів журналу та лічильники вкладок у UI'),
 ('UI-011','AC-16','managerCanFilterLocationBeyondFirstHundred','Фільтр знаходить чинну локацію поза першими 100 записами')]

def acs():
    return dict(re.findall(r'^\| (AC-\d+) \| (.+?) \|$', (ROOT/'docs/REQ-LOG-TR.md').read_text(encoding='utf-8'), re.M))

def sync(env):
    c=client(env)
    existing=c.get_optional(PREFIX+'/features/'+FEATURE)
    cases=c.request('GET',PREFIX+'/test-cases?featureId='+FEATURE+'&limit=200')
    if not (AUDIT/(env+'-before.md')).exists():save(env+'-before',dict(endpoint=c.base_url,feature=existing,cases=cases))
    doc=(ROOT/'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    payload=dict(featureId=FEATURE,title='Заявки на транспорт між локаціями',description='Комірник замовляє перевезення, керівник логістики приймає рішення.',documentation=doc,module='LOGISTICS',priority='HIGH',status='ACTIVE')
    c.request('PUT' if existing else 'POST',PREFIX+'/features/'+FEATURE if existing else PREFIX+'/features',payload)
    feature=c.request('GET',PREFIX+'/features/'+FEATURE)
    old={a['acId']:a for a in feature['acceptanceCriteria']}
    for key,text in acs().items():
        if key in old:
            assert old[key]['text']==text,('Conflicting AC',key)
        else:c.request('POST',PREFIX+'/acceptance-criteria',dict(featureId=FEATURE,acKey=key,text=text))
    verified=[]
    for suffix,ac,method,title in SPECS:
        tid='TC-TR-'+suffix;ui=suffix.startswith('UI')
        relative='src/test/java/com/erp/tests/'+('ui/TransportRequestUiTest.java' if ui else 'functional/logistics/TransportRequestApiTest.java')
        source=(ROOT/relative).read_text(encoding='utf-8')
        assert tid in source and 'void '+method+'(' in source
        description=re.search(r'@Description\("((?:[^"\\]|\\.)*)"\)\s+public void '+method,source)
        text=description.group(1) if description else title
        body=dict(featureId=FEATURE,acKey=ac,testId=tid,title=title,description=text+'\nCode: '+relative+'#'+method,
                  priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',automation=True,
                  preconditions='ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.',
                  expectedResult=acs()[ac],tags='transport,logistics,automated',
                  apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],
                  steps=[dict(stepOrder=1,actionText=text,expectedText=acs()[ac])])
        path=PREFIX+'/test-cases/'+tid;before=c.get_optional(path)
        c.request('PUT' if before else 'POST',path if before else PREFIX+'/test-cases',body)
        actual=c.request('GET',path)
        assert actual['featureId']==FEATURE and actual['acId']==ac and actual['automation']
        assert actual['title']==title and actual['expectedResult']==acs()[ac]
        verified.append(actual)
    readback=c.request('GET',PREFIX+'/features/'+FEATURE)
    assert readback['documentation']==doc
    assert {a['acId']:a['text'] for a in readback['acceptanceCriteria']}==acs()
    save(env+'-contract-readback',dict(endpoint=c.base_url,feature=readback,cases=verified,verified=True))
    print(env,'contract verified',len(verified),'cases',flush=True)

def results(env,run_dir,adjacent=False):
    tree=ET.parse(run_dir/'surefire-reports/testng-results.xml').getroot()
    mapping={method:'TC-TR-'+suffix for suffix,ac,method,title in SPECS}
    if adjacent:mapping={'testDeactivateStorageHidesFromActiveNames':'TC-STR-006','testUnarchiveStorageRestoresActiveNames':'TC-STR-007','testDeactivatedNameCanBeReusedForNewStorage':'TC-STR-008'}
    configs=[dict(name=n.get('name'),status=n.get('status'),message=n.findtext('exception/message')) for n in tree.findall('.//test-method') if n.get('is-config')=='true' and n.get('status')!='PASS']
    rows=[]
    for n in tree.findall('.//test-method'):
        if n.get('is-config')=='true' or n.get('name') not in mapping:continue
        rows.append(dict(testCaseId=mapping[n.get('name')],status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')],
                         durationMs=int(n.get('duration-ms','0')),executedAt=n.get('started-at')[:19],
                         errorMessage=((n.findtext('exception/message') or '')+'\n'+json.dumps(configs,ensure_ascii=False) if n.get('status')=='SKIP' else n.findtext('exception/message')) or None))
    assert rows and len(rows)==len({r['testCaseId'] for r in rows})
    payload=dict(remoteRunId=run_dir.name,environment='dev',suite='location-region-archive' if adjacent else 'transport-requests',runName=('Локації: суміжна регресія — ' if adjacent else 'Заявки на транспорт — ')+run_dir.name,results=rows)
    save(run_dir.name+'-actual-results',dict(payload=payload,configurationFailures=configs))
    c=client(env);verified=publish(c,payload,'REQ-STR' if adjacent else FEATURE);run=verified['run']
    actual={r['testId']:r['status'] for r in run['items']}
    assert all(actual[r['testCaseId']]==r['status'] for r in rows)
    save(env+'-'+run_dir.name+'-run-readback',dict(**verified,verified=True))
    print(env,'results verified',run.get('id'),flush=True)

def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def discover():
    for env in ['production', 'stage']:
        try:
            c = client(env)
            cases = c.request('GET', '/api/ai/projects/1/test-cases?q=' + quote('транспорт') + '&limit=200')
            save(env + '-discovery', dict(endpoint=c.base_url, cases=cases))
            print(env, json.dumps(cases, ensure_ascii=True)[:18000], flush=True)
        except Exception as e:
            save(env + '-discovery-error', dict(error=str(e)))
            print(env, type(e).__name__, str(e)[:500], flush=True)

def finalize(env):
    c=client(env);feature=c.request('GET',PREFIX+'/features/'+FEATURE)
    cases=[c.request('GET',PREFIX+'/test-cases/TC-TR-'+suffix) for suffix,ac,method,title in SPECS]
    assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==acs()
    for expected,case in zip(SPECS,cases):
        suffix,ac,method,title=expected
        assert case['automation'] and case['featureId']==FEATURE and case['acId']==ac
    latest={}
    for path in sorted(AUDIT.glob('transport-requests-dev-*-actual-results.md')):
        saved=json.loads(path.read_text(encoding='utf-8').split('```json\n',1)[1].rsplit('```',1)[0])
        latest.update({r['testCaseId']:r['status'] for r in saved['payload']['results']})
    assert set(latest)=={'TC-TR-'+row[0] for row in SPECS}
    assert {case['testId']:case['executionStatus'] for case in cases}==latest
    verified_runs=[]
    for path in AUDIT.glob(env+'-*-run-readback.md'):
        saved=json.loads(path.read_text(encoding='utf-8').split('```json\n',1)[1].rsplit('```',1)[0])
        run=c.request('GET',PREFIX+'/test-runs/'+str(saved['run']['id']))
        assert {r['testId']:r['status'] for r in run['items']}=={r['testId']:r['status'] for r in saved['run']['items']}
        verified_runs.append(dict(id=run['id'],url=c.base_url+'/test-runs/'+str(run['id'])))
    doc=(ROOT/'docs/REQ-LOG-TR.md').read_text(encoding='utf-8')
    c.request('PUT',PREFIX+'/features/'+FEATURE,dict(documentation=doc))
    readback=c.request('GET',PREFIX+'/features/'+FEATURE);assert readback['documentation']==doc
    save(env+'-final-readback',dict(endpoint=c.base_url,feature=readback,cases=cases,runs=verified_runs,verified=True))
    print(env,'final feature',feature['id'],'cases',len(cases),'statuses',dict((s,sum(x['executionStatus']==s for x in cases)) for s in set(x['executionStatus'] for x in cases)),flush=True)

if __name__ == '__main__':
    parser=argparse.ArgumentParser();parser.add_argument('--sync',action='store_true');parser.add_argument('--run-dir',type=Path);parser.add_argument('--adjacent',action='store_true');parser.add_argument('--finalize',action='store_true');a=parser.parse_args()
    if not a.sync and not a.run_dir and not a.finalize:discover()
    def work(env):
        try:
            if a.sync:sync(env)
            if a.run_dir:results(env,a.run_dir,a.adjacent)
            if a.finalize:finalize(env)
        except Exception as e:
            save(env+'-blocked',dict(error=str(e)))
            print(env,type(e).__name__,str(e)[:1500],flush=True)
    list(ThreadPoolExecutor(2).map(work,['production','stage']))
