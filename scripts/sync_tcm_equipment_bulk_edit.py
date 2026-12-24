"""CPMA-5854: idempotent definitions/results sync to explicitly approved TCM endpoints."""
import argparse
import json
import tomllib
import urllib.request
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-11/cpma-5854-20261211-01'
FEATURE = 'REQ-EQU-BULK-EDIT'
BASE = '/api/ai/projects/1'
SCENARIOS = [
 ('API-001','AC-04','changesOnlyProviderForEverySelectedUnit','Змінюється лише джерело всіх вибраних одиниць','Змішані джерела, група ×2 і контроль на двох локаціях. PUT ids+provider, повторний PUT та один ID. Перевірити збереження всіх джерел актуального довідника: GOVERNMENT, VOLUNTEER, MARIKEIT, BGV, ARSENAL.','updated=3; GET усіх вибраних має нове джерело і решту бізнес-полів без змін для кожного джерела довідника. Повтор без змін; одиничний вибір не зачіпає інших.'),
 ('API-002','AC-05','invalidRequestChangesNoUnits','Помилка payload не змінює жодної одиниці','Валідні ID плюс невідомий ID, невалідне/відсутнє джерело, порожній вибір.','Контрольовані 400/404; повні snapshots усіх створених одиниць незмінні.'),
 ('API-003','AC-05','scopedPermissionsRejectEntireMixedSelection','Scoped права й атомарна відмова змішаного вибору','Актор має update лише власної LOCATION. Змінити джерело власної одиниці на VOLUNTEER; потім надіслати власну і контрольну одиницю з GOVERNMENT; повторити читачем без update.','Власний PUT: 200 updated=1; GET підтверджує зміну лише provider, контроль незмінний. Змішаний PUT: 400 з інвентарним номером забороненої одиниці; читач: 403. Повні snapshots після обох відмов незмінні.'),
 ('API-004','AC-06','concurrentBatchesPreserveAtomicProvider','Конкурентне збереження не залишає змішаної партії','Прогріти сесію; barrier для двох PUT одного набору з однаковими, потім різними джерелами.','HTTP-перекриття; успіх або контрольований 409, є успішний запит; єдине фінальне джерело успішного запиту; решта бізнес-полів і контроль незмінні.'),
 ('UI-001','AC-02','groupedCountCollapsedListScrollAndReopen','Довга назва: межі модалки, ellipsis і розгортання списку','Chromium 1280×720. Реально вибрати 10 позицій/11 одиниць із повною назвою 126 символів; відкрити, натиснути Ще 7 позицій…, прокрутити, скасувати й відкрити повторно.','Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану.'),
 ('UI-002','AC-03','commonProviderPrefillAndDirtyState','Спільне джерело й стан Зберегти','Вибрати групу ×2 з МОУ. Перевірити 6 бейджів довідника (МОУ, МАРІКЕЙТ, БГВ, АРСЕНАЛ, Інше, Особисте), послідовно вибрати кожне альтернативне джерело й повернути МОУ; скасувати.','Усі 6 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній.'),
 ('UI-003','AC-04','mixedProvidersSaveAndPreserveFiltersAndSort','Різні джерела: збереження фільтрів і Назва DESC після масового редагування','Вибрати дві позиції з різними джерелами (2+1 одиниці). Задати пошук та реальним кліком Назва DESC; перевірити порядок mixed-b → mixed-a. Відкрити Редагувати вибране (3), вибрати VOLUNTEER, зберегти й дочекатися reload.','Спочатку немає вибору джерела, підказка про різні джерела, правильні лічильники. PUT 200 updated=3, toast, вибір очищено. Кожен reload зберігає sort=name,DESC,ignorecase і весь query, пошук та область локації; видимий порядок mixed-b → mixed-a. GET: тільки provider; контроль незмінний. Докази: payload, відповіді, query до/після, рядки й скріншоти.'),
 ('UI-004','AC-05','rejectedSaveKeepsDialogSelectionAndSupportsRetry','Помилка у модалці та успішний повтор','Перехопити тільки PUT provider з HTTP 500; зберегти, перевірити UI та GET; зняти fault і повторити реально.','Модалка відкрита, помилка видима, radio збережений, до повтору snapshots незмінні. Повтор закриває модалку й зберігає provider. Fault не доводить rollback сервера.'),
 ('UI-005','AC-01','readerCannotSeeBulkEditAction','Читач не бачить масове редагування','Створити scoped читача без update; увійти в його workspace власної локації й відкрити майно.','Майно видно, кнопки немає, бізнес-дані незмінні.'),
]

def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT/(name+'.md')).write_text('# '+name+'\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def definitions(client):
    search={q:client.request('GET',BASE+'/test-cases?'+core.urllib.parse.urlencode(dict(q=q,limit=100)))
            for q in ['5854','масове редагування','TC-EQU-BULK']}
    save(('production' if client.base_url=='http://tcm.local' else 'stage')+'-search',search)
    related=[x for rows in search.values() for x in rows if x.get('featureId')!=FEATURE and '5854' in x.get('title','')]
    if related: raise RuntimeError('Existing feature requires mapping: '+str(related))
    core.PROJECT_ID=1; core.FEATURE_ID=FEATURE; core.FEATURE_PARENT_ID=None
    core.FEATURE_TITLE='CPMA-5854: Масове редагування майна'
    core.FEATURE_DESCRIPTION='Погоджений контракт масової зміни джерела постачання; API/UI, атомарність, scoped права та конкурентність.'
    core.FEATURE_MODULE='EQU'; core.FEATURE_PRIORITY='HIGH'
    core.DOCUMENTATION_PATH=ROOT/'docs/REQ-EQU-BULK-EDIT.md'
    core.ACCEPTANCE_CRITERIA=[]
    for line in core.DOCUMENTATION_PATH.read_text(encoding='utf-8').splitlines():
        if line.startswith('- **AC-'):
            core.ACCEPTANCE_CRITERIA.append((line.split('**')[1].split('.')[0],line[2:].replace('**','')))
    core.CASES=[]
    for suffix,ac,method,title,action,expected in SCENARIOS:
        ui=suffix.startswith('UI'); tid='TC-EQU-BULK-'+suffix
        core.CASES.append(dict(testId=tid,acKey=ac,title=title,
            description=f'EquipmentBulkEdit{"Ui" if ui else "Api"}Test#{method}; docs/REQ-EQU-BULK-EDIT.md. AC links: '+
                {'UI-001':'AC-01,AC-02','UI-003':'AC-03,AC-04','API-003':'AC-01,AC-05'}.get(suffix,ac),
            preconditions='ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.',
            testData='Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.',
            expectedResult=expected,priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',
            automation=True,tags='equipment,bulk-edit,CPMA-5854,automated',
            apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],
            steps=[dict(stepOrder=1,actionText=action,expectedText=expected),dict(stepOrder=2,
                actionText='Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.',
                expectedText='Ізоляція збережена; cleanup підтверджено GET.')]))
    report=core.sync(client)
    feature=client.request('GET',BASE+'/features/'+FEATURE)
    for payload in core.CASES:
        actual=client.request('GET',BASE+'/test-cases/'+payload['testId'])
        for field in ['title','expectedResult','apiAutomationIds','uiAutomationIds','steps']:
            assert actual[field]==payload[field],(payload['testId'],field)
        assert actual.get('automation') is True,(payload['testId'],'automation')
    return dict(report=report,featureDbId=feature['id'],verifiedCases=[x['testId'] for x in core.CASES])

def prepare_adjacent(cfg):
    """Copy only the existing quantity AC/cases needed by this regression, preserving business expectations."""
    prod=core.TcmClient('http://tcm.local',cfg['mcp_servers']['tcm-ai-prod']['env']['TCM_AI_TOKEN'])
    stage=core.TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    ids=['TC-EQU-QTY-API-00'+str(i) for i in range(1,4)]+['TC-EQU-QTY-UI-00'+str(i) for i in range(1,5)]
    feature=prod.request('GET',BASE+'/features/REQ-EQU-002')
    with ThreadPoolExecutor(max_workers=3) as pool:
        cases=list(pool.map(lambda tid:prod.request('GET',BASE+'/test-cases/'+tid),ids))
    existing=stage.get_optional(BASE+'/features/REQ-EQU-002')
    if existing is None:
        body={k:feature.get(k) for k in ['featureId','title','description','documentation','module','priority','status']}
        stage.request('POST',BASE+'/features',body)
        existing=stage.request('GET',BASE+'/features/REQ-EQU-002')
    by_key={a['acId']:a for a in existing['acceptanceCriteria']}
    for ac in feature['acceptanceCriteria']:
        if ac['acId'] not in {'AC-04','AC-05','AC-06'}:continue
        if ac['acId'] not in by_key:
            stage.request('POST',BASE+'/acceptance-criteria',dict(featureId='REQ-EQU-002',acKey=ac['acId'],text=ac['text']))
    fields=['testId','title','description','priority','severity','status','testType','preconditions','testData',
            'expectedResult','tags','apiAutomationIds','uiAutomationIds','steps']
    note=' Для валідної підготовки створення вибрати джерело МОУ (provider=GOVERNMENT); очікування щодо кількості незмінні.'
    def synchronize(pair):
        label,client,case=pair;path=BASE+'/test-cases/'+case['testId'];old=client.get_optional(path)
        payload={k:case.get(k) for k in fields};payload.update(featureId='REQ-EQU-002',acKey=case['acId'])
        payload['preconditions']=(payload.get('preconditions') or '')
        if note not in payload['preconditions']:payload['preconditions']+=note
        client.request('PUT' if old else 'POST',path if old else BASE+'/test-cases',payload)
        read=client.request('GET',path)
        assert read['expectedResult']==case['expectedResult'] and read['acId']==case['acId']
        assert read['preconditions']==payload['preconditions'] and read.get('automation') is True
        return dict(endpoint=client.base_url,testId=read['testId'],id=read['id'],ac=read['acId'])
    with ThreadPoolExecutor(max_workers=4) as pool:
        result=list(pool.map(synchronize,[(label,client,c) for label,client in [('production',prod),('stage',stage)] for c in cases]))
    save('adjacent-definitions',result);print('Adjacent definitions verified',len(result))

def main():
    global AUDIT
    parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('--results',type=Path)
    parser.add_argument('--audit-dir',type=Path,default=AUDIT,help='Separate evidence directory for this invocation')
    parser.add_argument('--feature',default=FEATURE,help='Existing feature for an adjacent regression results import')
    parser.add_argument('--environment',choices=['production','stage','both'],default='both',
                        help='TCM destination only; does not change the ERP environment in saved results')
    parser.add_argument('--prepare-adjacent',action='store_true')
    args=parser.parse_args()
    AUDIT=args.audit_dir
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    if args.prepare_adjacent:
        prepare_adjacent(cfg);return
    for label,key,url in [('production','tcm-ai-prod','http://tcm.local'),('stage','tcm-ai','http://localhost:18100')]:
        if args.environment not in ('both',label): continue
        try:
            client=core.TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
            if args.results:
                body=json.loads(args.results.read_text(encoding='utf-8'));feature=client.request('GET',BASE+'/features/'+args.feature)
                body['featureId']=feature['id']
                try: result=client.request('POST',BASE+'/test-runs/import',body)
                except RuntimeError as error:
                    if label!='stage' or 'HTTP 405' not in str(error): raise
                    values={}
                    for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                        key,sep,value=line.partition('=')
                        if sep and not key.lstrip().startswith('#'):values[key.strip()]=value.strip().strip('"\'')
                    headers={'X-TCM-Api-Token':values['TCM_AUTOTEST_TOKEN'],'Content-Type':'application/json; charset=utf-8'}
                    request=urllib.request.Request(url+'/api/autotest/suites/features/'+str(feature['id']),headers=headers)
                    with urllib.request.urlopen(request,timeout=45) as response:suite=json.load(response)
                    assert {x['testCaseId'] for x in body['results']}.issubset(set(suite['automationTestIds']))
                    body.pop('featureId');body['testPlanId']=suite['testPlanId']
                    request=urllib.request.Request(url+'/api/autotest/runs',method='POST',headers=headers,
                        data=json.dumps(body,ensure_ascii=False).encode('utf-8'))
                    with urllib.request.urlopen(request,timeout=45) as response:result=json.load(response)
                assert result['matched']==len(body['results']) and not result.get('unmatched') and not result.get('outOfScope'),result
                run_id=result.get('runId',result.get('id'));read=client.request('GET',BASE+'/test-runs/'+str(run_id))
                actual={x.get('automationTestId') or x.get('testCaseId') or x.get('testId'):x.get('status')
                        for x in read.get('items',read.get('results',[]))}
                for row in body['results']:
                    assert actual.get(row['testCaseId'])==row['status'],(row['testCaseId'],actual)
                result=dict(importResult=result,readback=read)
            else: result=definitions(client)
            save(label+('-'+body['remoteRunId']+'-results' if args.results else '-definitions'),result)
            print(label,'verified',json.dumps({k:v for k,v in result.items() if k in ['featureDbId','verifiedCases','importResult']},ensure_ascii=False))
        except Exception as error:
            save(label+'-sync-error',dict(error=str(error)));print(label,type(error).__name__,str(error)[:350])

if __name__=='__main__': main()
