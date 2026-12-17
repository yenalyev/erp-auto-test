"""CPMA-1298: agreed resource service contract and verified actual runs on explicit TCM endpoints."""
import argparse
import json
import http.client
from urllib.parse import urlsplit
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-RES-SERVICE'
AUDIT = ROOT / 'docs/audits/2026-12-14/resource-responsible-unit-r1'
SPECS = [
    ('API-001','AC-01','Створення, default та autocomplete служби','createDefaultAndExplicitService','Legacy POST і POST із SZU; повторний GET та autocomplete.','NONE без служби; SZU збережено; сусід незмінний.'),
    ('API-002','AC-05','Оновлення та сумісність legacy потоків','updatePreservesMetadataAndLegacyFlows','SZU, PUT без поля/null, PATCH notes, archive/unarchive, NONE.','Служба збережена до явного NONE, метадані й сусід незмінні.'),
    ('API-003','AC-03','Невалідна служба не змінює ресурс','invalidServiceCannotMutateResource','PUT unknown, szu та порожній рядок.','400; повторний GET ресурсу та сусіда незмінний.'),
    ('API-004','AC-03','Reader і anonymous не редагують службу','readerAndAnonymousCannotEditService','Власний scoped reader без resource.manage та anonymous надсилають PUT SZU.','401/403; ресурс і сусід незмінні.'),
    ('API-005','AC-04','Фільтр служби, видимість та пагінація','serviceFilterPreservesVisibilityAndPagination','SZU/NONE, name/isActive, global/restricted/control, size=1 page=0/1.','Точні ID і count; жодного витоку hidden; сусід незмінний.'),
    ('API-006','AC-05','Конкурентні PUT зберігають атомарний snapshot','concurrentEditsPersistWholePayload','Два прогріті PUT через barrier зі спільного snapshot, різні service/notes.','Клієнтські інтервали перекриваються; GET має цілий payload одного переможця, без змішування; сусід незмінний.'),
    ('API-007','AC-06','Служба в Excel без зміщення старих колонок','excelContainsServiceWithoutShiftingLegacyColumns','Завантажити Excel; прочитати POI headers, ID, name/status/service власного та контрольного ресурсів.','11 колонок; СЗУ для SZU, порожньо для NONE; GET незмінний.'),
    ('API-008','AC-07','Snapshot, diff, apply та reject заявки','changeRequestSnapshotsApplyAndRejectService','UPDATE proposal SZU: pending/apply/replay; потім NONE reject.','base NONE, proposed SZU, diff responsibleUnit, applied SZU, replay 409, reject зберігає SZU; сусід незмінний.'),
    ('API-009','AC-08','Зміна служби не ламає stock, recipe, plan і production','serviceChangePreservesStockRecipePlanAndProduction','Отримати 30 сировини; змінити службу; створити план 6/6 і 3 виготовлення; rollback.','Stock до зміни незмінний; після виготовлення 27/6/9; після rollback як до; рецепт, ціни та control незмінні; SZU збережено.'),
    ('UI-001','AC-02','ADMIN редагує й очищає службу після reload','adminEditsAndClearsServiceWithReload','Справжня форма: NONE→SZU, Зберегти, GET, reopen/reload; SZU→NONE.','Значення збережено та відновлено; ключові PNG; сусід незмінний.'),
    ('UI-002','AC-04','UI фільтр, reload і видимість служби','dictionaryFilterAndReloadPreserveServiceAndVisibility','Фільтр SZU→reload→NONE→усі, пошук у власній restricted локації.','Точні видимі рядки, колонка СЗУ; hidden не з’являється; PNG та незмінний сусід.'),
]

class PersistentClient(core.TcmClient):
    """Reuse one connection to the explicit endpoint; credentials remain in request headers."""
    def __post_init__(self):
        super().__post_init__()
        url=urlsplit(self.base_url)
        assert url.scheme=='http' and url.hostname in ('tcm.local','localhost')
        self.connection=http.client.HTTPConnection(url.hostname,url.port or 80,timeout=20)

    def request(self,method,path,body=None):
        data=None if body is None else json.dumps(body,ensure_ascii=False).encode('utf-8')
        self.connection.request(method,path,body=data,headers={'X-TCM-Ai-Token':self.token,'Accept':'application/json','Content-Type':'application/json; charset=utf-8'})
        response=self.connection.getresponse();raw=response.read().decode('utf-8')
        if response.status>=400:raise RuntimeError(f'{method} {path} -> HTTP {response.status}: {raw}')
        return json.loads(raw) if raw else None

def client(environment):
    original=transport.client(environment)
    return PersistentClient(original.base_url,original.token)

def configure():
    core.FEATURE_ID=FEATURE; core.FEATURE_PARENT_ID=None
    core.FEATURE_TITLE='Ресурси — відповідальна служба (CPMA-1298)'
    core.FEATURE_DESCRIPTION='Поле ресурсу, редагування ADMIN; суміжні каталог, видимість, Excel та заявки на зміну. Перелік NONE/SZU — припущення за реалізацією, бізнес-підтвердження не отримано.'
    core.FEATURE_MODULE='RES'; core.FEATURE_PRIORITY='HIGH'
    core.DOCUMENTATION_PATH=ROOT/'docs/REQ-RES-SERVICE.md'
    core.ACCEPTANCE_CRITERIA=[
        ('AC-01','Ресурс підтримує відповідальну службу при створенні й читанні; legacy POST сумісний.'),
        ('AC-02','ADMIN редагує й очищає службу у формі; GET, повторне відкриття та reload підтверджують збереження.'),
        ('AC-03','Невалідні значення й користувачі без права редагування не змінюють ресурс чи сусідів.'),
        ('AC-04','Фільтр служби узгоджений із пошуком, pagination та видимістю локації, зберігається після reload.'),
        ('AC-05','Звичайне редагування, PATCH notes, autocomplete, archive/unarchive не втрачають службу; concurrent PUT атомарний.'),
        ('AC-06','Excel ресурсів містить службу після старих колонок без зміщення ID, метаданих або статусу.'),
        ('AC-07','Заявка на зміну включає службу у snapshot/diff; apply зберігає її, reject не змінює поточне значення.'),
        ('AC-08','Суміжні залишки, переміщення, техкарти, виробництво, плани, ціни та пошук назв накладних працюють після розширення ресурсу; фактичні прогалини явно вказано у звіті.'),
    ]
    core.CASES=[]
    for suffix,ac,title,method,action,expected in SPECS:
        ui=suffix.startswith('UI'); tid='TC-RES-SERVICE-'+suffix
        source=('src/test/java/com/erp/tests/ui/ResourceResponsibleUnitUiTest.java' if ui else 'src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java')
        core.CASES.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,description=source+'#'+method,
            expectedResult=expected,preconditions='ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.',
            testData='Cleanup лише власних ID, архівація і повторний GET.',priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',tags='resources,responsible-unit,automated,CPMA-1298',
            apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))

def sync(environment):
    configure(); c=client(environment); result=core.sync(c)
    feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
    cases=[c.request('GET','/api/ai/projects/1/test-cases/'+x['testId']) for x in core.CASES]
    assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    actual={a['acId']:a['text'] for a in feature['acceptanceCriteria']}
    assert all(actual[k]==v for k,v in core.ACCEPTANCE_CRITERIA)
    for expected,saved in zip(core.CASES,cases):
        for key in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']: assert saved.get(key)==expected[key],(expected['testId'],key)
        assert saved['featureId']==FEATURE and saved['acId']==expected['acKey']
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/f'tcm-{environment}-records.md').write_text('# TCM readback\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,sync=result,feature=feature,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url,featureId=feature['id'],cases=len(cases),readbackVerified=True)))

def import_results(environment,path):
    c=client(environment)
    payload=json.loads(path.read_text(encoding='utf-8').split('```json\n',1)[1].rsplit('\n```',1)[0])
    groups={
        'service':(FEATURE,'TC-RES-SERVICE-'),
        'export':('REQ-RES-EXPORT-ID','TC-RES-XLS-ID-'),
        'invoice':('REQ-RES-INVOICE-NAMES','TC-RES-INAMES-'),
    }
    reports=[]
    for suffix,(feature_id,prefix) in groups.items():
        results=[{k:v for k,v in r.items() if k!='actualResult'} for r in payload['results'] if r['testCaseId'].startswith(prefix)]
        if not results:continue
        feature=c.request('GET','/api/ai/projects/1/features/'+feature_id)
        body=dict(payload,featureId=feature['id'],remoteRunId=payload['remoteRunId']+'-'+suffix,results=results)
        imported=c.request('POST','/api/ai/projects/1/test-runs/import',body)
        assert imported['matched']==len(results) and not imported['unmatched'] and not imported.get('outOfScope'),imported
        run=c.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
        assert run['environment']=='dev'
        assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in results}
        cases=[c.request('GET','/api/ai/projects/1/test-cases/'+r['testCaseId']) for r in results]
        assert all(actual['executionStatus']==expected['status'] for expected,actual in zip(results,cases))
        reports.append(dict(endpoint=c.base_url,feature=feature_id,imported=imported,run=run,cases=cases,readbackVerified=True))
        print(json.dumps(dict(endpoint=c.base_url,runId=imported['runId'],feature=feature_id,matched=imported['matched'],readbackVerified=True)),flush=True)
    (AUDIT/(payload['remoteRunId']+'-tcm-'+environment+'-runs.md')).write_text('# TCM actual run readback\n\n```json\n'+json.dumps(reports,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--environment',choices=['production','stage'],required=True);p.add_argument('--import-results',type=Path);a=p.parse_args()
    if a.import_results:
        import_results(a.environment,a.import_results)
    else: sync(a.environment)
