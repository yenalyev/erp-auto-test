"""Upsert defect attachment requirements/cases in the approved TCM environments."""
from __future__ import annotations
import json
import tomllib
import http.client
import urllib.parse
import argparse
import urllib.request
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parent.parent
BASELINE_AUDIT = ROOT / 'docs/audits/2026-12-15/defect-attachments-20261215-01'
AUDIT = ROOT / 'docs/audits/2026-12-15/defect-attachments-revised-20261215-02'
BASE = '/api/ai/projects/1'
FEATURE = 'REQ-DEF-ATT'

class PersistentTcmClient(core.TcmClient):
    """Reuse a connection: repeated DNS resolution is slow on this workstation."""
    def __post_init__(self):
        super().__post_init__()
        parsed=urllib.parse.urlsplit(self.base_url)
        self.connection=http.client.HTTPConnection(parsed.hostname,parsed.port,timeout=45)

    def request(self,method,path,body=None):
        data=None if body is None else json.dumps(body,ensure_ascii=False).encode('utf-8')
        self.connection.request(method,path,body=data,headers={'X-TCM-Ai-Token':self.token,
            'Accept':'application/json','Content-Type':'application/json; charset=utf-8'})
        response=self.connection.getresponse();raw=response.read().decode('utf-8')
        if response.status>=400: raise RuntimeError(f'{method} {path} -> HTTP {response.status}: {raw}')
        return json.loads(raw) if raw else None
API = [('01',
  'AC-01',
  'П’ять файлів: збереження й побайтове завантаження',
  'Створити брак із п’ятьма PDF; повторно прочитати запис і завантажити кожен файл.',
  'Порядок, назви й байти збережені; контрольна локація незмінна.'),
 ('02',
  'AC-02',
  'Backend приймає шість малих файлів',
  'Надіслати шість малих PDF одним POST у межах 50 МБ.',
  'Усі шість збережені; повторний GET і побайтові завантаження збігаються; контроль незмінний.'),
 ('03', 'AC-06', 'Backend відхиляє сумарні 51 МБ', 'Надіслати PDF 30 + 21 МіБ.', 'Відмова; список браку та запаси незмінні.'),
 ('04',
  'AC-05',
  'XLSX зберігається й завантажується',
  'Надіслати коректний XLSX як вкладення браку.',
  'Успіх; повторний GET, назва та оригінальні байти XLSX підтверджені; контроль незмінний.'),
 ('05',
  'AC-02',
  'Редагування дозволяє понад п’ять файлів',
  'Зберегти чотири малих файли, PUT ще два з тим самим бізнес-payload.',
  'Усі шість збережені й завантажуються без змін; фізичний запас і контроль незмінні.'),
 ('06',
  'AC-06',
  'Редагування враховує збережений розмір',
  'Зберегти 30 МіБ, PUT ще 21 МіБ.',
  'Відмова; початкові вкладення і запаси незмінні.'),
 ('07',
  'AC-09',
  'Додавання під час редагування',
  'Зберегти один файл; додати другий через PUT, перевірити GET та сусідній запис.',
  'Два вкладення; запас і сусід незмінні.'),
 ('08',
  'AC-06',
  'Конкурентне додавання не обходить 50 МБ',
  'Зберегти 48 МіБ; через barrier паралельно додати по 2 МіБ зі спільного snapshot.',
  'Сума реально завантажених файлів <=50 МіБ; кожен успішний запит збережений без lost update; фізичний запас і контроль '
  'незмінні.'),
 ('09',
  'AC-01',
  'Великий файл без окремого малого ліміту',
  'Зберегти один PDF 49 МіБ і завантажити.',
  'Збереження успішне, файл 49 МіБ доступний.'),
 ('10',
  'AC-06',
  'Рівно 50 МіБ вмісту файлу',
  'Надіслати один PDF рівно 50 × 1024 × 1024 байтів.',
  'Файл збережений і завантажується без зміни вмісту; multipart overhead не змінює ліміт вмісту.'),
 ('11',
  'AC-06',
  'Власник іншої локації не читає й не додає вкладення',
  'Створити власника контрольної локації; GET чужого вкладення і PUT додавання.',
  'Відмова 403/404 на читання, 403 на редагування; запис і контроль незмінні.'),
 ('12',
  'AC-05',
  'Backend відхиляє TXT атомарно',
  'Надіслати unsupported.txt як вкладення браку.',
  'Відмова; файл і новий запис не збережені, запаси та контроль незмінні.')]
UI = [('01',
  'AC-10',
  'Постійний лічильник розміру й підказка 50 МБ',
  'Відкрити новий брак; прочитати загальний розмір, навести на додавання.',
  'Видимі використаний розмір і межа 50 МБ; підказка PDF/JPG/PNG/XLSX та 50 МБ; N з 5 не вимагається.'),
 ('02',
  'AC-02',
  'Послідовний вибір понад п’ять і видалення',
  'Через кнопку вибрати 2, потім 4 малих файли; прибрати кожен через ×.',
  'Шість бейджів, додавання активне, немає відмови за кількістю; усі додані файли видаляються.'),
 ('03',
  'AC-02',
  'Drag/drop дозволяє шостий малий файл',
  'Перетягнути 5 малих файлів, потім ще один; сумарно менше 50 МБ.',
  'Шість бейджів; шостий додано; кнопка активна, немає повідомлення про максимум 5.'),
 ('04',
  'AC-05',
  'TXT відхиляється у формі',
  'Через file chooser вибрати unsupported.txt.',
  'Файл не додано; повідомлення містить назву.'),
 ('05',
  'AC-04',
  'Перевищення сумарного розміру й відновлення',
  'У валідній формі редагування додати 30 + 21 МіБ, прибрати другий.',
  'Червоний лічильник і другий бейдж, повні тексти, збереження заблоковано; після видалення доступне.'),
 ('06',
  'AC-01',
  'UI збереження PDF, PNG, JPG, XLSX',
  'Заповнити новий брак, вибрати чотири дозволені формати кнопкою й зберегти.',
  'Повторний GET і завантаження підтверджують усі чотири файли, назви та байти.'),
 ('07',
  'AC-07',
  'Один файл завантажується одразу',
  'У списку клацнути вкладення запису з одним PDF.',
  'Одразу download із правильною назвою та байтами, попап не відкрито.'),
 ('08',
  'AC-07',
  'Попап, окремі файли та ZIP',
  'Відкрити запис із двома файлами, перевірити метадані, завантажити кожен і ZIP.',
  'Вкладення · 2, дата · ресурс, тип/назва/розмір; файли й ZIP містять оригінали.'),
 ('09',
  'AC-09',
  'Видалення збереженого й додавання нового',
  'Відкрити редагування із двома файлами, видалити один, додати інший, зберегти.',
  'GET містить незмінений старий файл і новий; видаленого немає.'),
 ('10',
  'AC-10',
  'Бейдж назви без мітки типу й прогресу',
  'Додати PDF із довгою назвою.',
  'Бейдж містить назву без окремої мітки PDF; назва обрізана, title повний, немає progressbar і статусу завантажено.'),
 ('11',
  'AC-07',
  'Без вкладень перша клітинка порожня',
  'Створити власний запис без вкладень і відкрити список.',
  'Кнопки вкладень немає; перша клітинка порожня.'),
 ('12',
  'AC-09',
  'UI редагування дозволяє шостий файл',
  'Відкрити запис із п’ятьма малими файлами; додати шостий через chooser і зберегти.',
  'Додавання активне; GET і завантаження підтверджують усі шість; запас і контроль незмінні.'),
 ('13',
  'AC-08',
  'Реальний старий запис після міграції V252',
  'Read-only знайти запис, створений і незмінений до V252, зі старим attachment; порівняти JSON і відкрити вкладення у списку.',
  'Старий об’єкт повністю перенесений до масиву; файл видно у списку, його назва й доступний вміст збережені. Історичний запис '
  'незмінний.')]

def definitions(client):
    core.FEATURE_ID=FEATURE; core.FEATURE_PARENT_ID='REQ-DEF'
    core.FEATURE_TITLE='Брак: завантаження кількох вкладень і перегляд у списку'
    core.FEATURE_DESCRIPTION='Редакція 2: PDF/JPG/PNG/XLSX сумарно до 50 МБ, без обмеження у 5 файлів і без міток типу на бейджах.'
    core.FEATURE_MODULE='DEF'; core.FEATURE_PRIORITY='HIGH'
    core.DOCUMENTATION_PATH=ROOT/'docs/REQ-DEF-ATT.md'
    rows=core.DOCUMENTATION_PATH.read_text(encoding='utf-8').splitlines()
    core.ACCEPTANCE_CRITERIA=[(parts[1].strip(),parts[2].strip()) for line in rows
                              if line.startswith('| AC-') and (parts:=line.split('|'))]
    # Preserve source expectations. Search before creation, and record candidates for audit.
    search=client.request('GET',BASE+'/test-cases?q=attachment&limit=200')
    relevant=[x for x in search if x.get('featureId','').startswith('REQ-DEF')]
    core.CASES=[]
    for layer,entries in [('API',API),('UI',UI)]:
        for number,ac,title,action,expected in entries:
            tid=f'TC-DEF-ATT-{layer}-{number}'
            core.CASES.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,description=title,
                preconditions='dev ERP; ADMIN; динамічні власні parent, production і контрольна локації, ресурс та запас.',
                expectedResult=expected,priority='HIGH',severity='MAJOR',status='ACTIVE',
                testType='UI' if layer=='UI' else 'FUNCTIONAL',automation=True,
                tags='defect,attachments,automated',apiAutomationIds=[tid] if layer=='API' else [],
                uiAutomationIds=[tid] if layer=='UI' else [],steps=[dict(stepOrder=1,actionText=action,expectedText=expected)],
                testData='Код: src/test/java/com/erp/tests/'+('ui/DefectAttachmentsUiTest.java' if layer=='UI'
                    else 'functional/defect/DefectAttachmentsApiTest.java')))
    result=core.sync(client)
    feature=client.request('GET',BASE+'/features/'+FEATURE)
    for payload in core.CASES:
        actual=client.request('GET',BASE+'/test-cases/'+payload['testId'])
        for field in ['title','expectedResult','apiAutomationIds','uiAutomationIds','steps']:
            assert actual[field]==payload[field],(payload['testId'],field)
        assert actual.get('automation') is True
    return dict(sync=result,feature=feature,existingAttachmentCandidates=relevant)

def main():
    global AUDIT
    parser=argparse.ArgumentParser();parser.add_argument('--results',type=Path)
    parser.add_argument('--audit-dir',type=Path,default=AUDIT)
    parser.add_argument('--adjacent',action='store_true',help='Existing journal/Excel regression only')
    parser.add_argument('--verify-final',action='store_true',help='Read saved requirements and current case statuses')
    args=parser.parse_args()
    AUDIT=args.audit_dir
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    AUDIT.mkdir(parents=True,exist_ok=True)
    def synchronize(environment):
        label,key,url=environment
        try:
            client=PersistentTcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
            try:
                if args.verify_final:
                    expected={}
                    for folder in sorted(BASELINE_AUDIT.iterdir())+sorted(AUDIT.iterdir()):
                        file=folder/'tcm-results.json'
                        if file.exists():
                            for row in json.loads(file.read_text(encoding='utf-8'))['results']:
                                expected[row['testCaseId']]=row['status']
                    features=[];cases=[]
                    for fid,document in [(FEATURE,ROOT/'docs/REQ-DEF-ATT.md'),
                            ('REQ-DEF-ATT-REG',ROOT/'docs/DEFECT_ATTACHMENT_ADJACENT_REGRESSION.md')]:
                        feature=client.request('GET',BASE+'/features/'+fid)
                        assert feature['documentation']==document.read_text(encoding='utf-8'),fid
                        features.append(feature)
                        found=client.request('GET',BASE+'/test-cases?featureId='+fid+'&limit=200')
                        for case in found:
                            if case.get('featureId')!=fid:continue
                            assert case['testId'] in expected,case['testId']
                            assert case['executionStatus']==expected[case['testId']],(case['testId'],case['executionStatus'],expected[case['testId']])
                            read=client.request('GET',BASE+'/test-cases/'+case['testId'])
                            assert read.get('automation') is True
                            cases.append(case)
                    assert len(cases)==len(expected)==len(API)+len(UI)+11,(len(cases),len(expected))
                    result=dict(endpoint=url,features=features,cases=cases,verifiedCount=len(cases))
                elif args.results:
                    body=json.loads(args.results.read_text(encoding='utf-8'))
                    feature=client.request('GET',BASE+'/features/'+('REQ-DEF-ATT-REG' if args.adjacent else FEATURE))
                    body['featureId']=feature['id']
                    try: imported=client.request('POST',BASE+'/test-runs/import',body)
                    except RuntimeError as error:
                        if label!='stage' or 'HTTP 405' not in str(error): raise
                        values={}
                        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                            name,sep,value=line.partition('=')
                            if sep and not name.lstrip().startswith('#'): values[name.strip()]=value.strip().strip('\"\'')
                        headers={'X-TCM-Api-Token':values['TCM_AUTOTEST_TOKEN'],'Content-Type':'application/json; charset=utf-8'}
                        request=urllib.request.Request(url+'/api/autotest/suites/features/'+str(feature['id']),headers=headers)
                        with urllib.request.urlopen(request,timeout=45) as response: suite=json.load(response)
                        assert {x['testCaseId'] for x in body['results']}.issubset(set(suite['automationTestIds']))
                        body.pop('featureId');body['testPlanId']=suite['testPlanId']
                        request=urllib.request.Request(url+'/api/autotest/runs',method='POST',headers=headers,
                            data=json.dumps(body,ensure_ascii=False).encode('utf-8'))
                        with urllib.request.urlopen(request,timeout=45) as response: imported=json.load(response)
                    assert imported['matched']==len(body['results']) and not imported.get('unmatched') and not imported.get('outOfScope'),imported
                    run_id=imported.get('runId',imported.get('id'))
                    read=client.request('GET',BASE+'/test-runs/'+str(run_id))
                    actual={x.get('automationTestId') or x.get('testCaseId') or x.get('testId'):x.get('status')
                            for x in read.get('items',read.get('results',[]))}
                    assert actual=={x['testCaseId']:x['status'] for x in body['results']},actual
                    result=dict(importResult=imported,readback=read)
                else: result=adjacent_definitions(client) if args.adjacent else definitions(client)
            finally: client.connection.close()
            filename=AUDIT/(label+'-final-readback.json') if args.verify_final else ((args.results.parent/(label+'-results.json')) if args.results else AUDIT/(label+('-adjacent' if args.adjacent else '')+'-definitions.json'))
            filename.write_text(json.dumps(result,ensure_ascii=False,indent=2),encoding='utf-8')
            print(label,'verified',result.get('verifiedCount') or result.get('importResult') or (result['feature']['id'],result['sync']['verification']['managedCaseCount']))
        except Exception as error:
            (AUDIT/(label+'-sync-error.md')).write_text(str(error),encoding='utf-8')
            print(label,type(error).__name__,str(error)[:150])
    # core.sync uses module-level contract configuration; keep environment writes sequential.
    for environment in [('production','tcm-ai-prod','http://tcm.local'),
                        ('stage','tcm-ai','http://localhost:18100')]:
        synchronize(environment)

def adjacent_definitions(client):
    core.FEATURE_ID='REQ-DEF-ATT-REG';core.FEATURE_PARENT_ID='REQ-DEF'
    core.FEATURE_TITLE='Регресія журналу й експорту браку при зміні вкладень'
    core.FEATURE_DESCRIPTION='Існуючі DefectExcelExportUiTest: збереження поведінки журналу та XLSX; не покриття AC вкладень.'
    core.FEATURE_MODULE='DEF';core.FEATURE_PRIORITY='HIGH'
    core.DOCUMENTATION_PATH=ROOT/'docs/DEFECT_ATTACHMENT_ADJACENT_REGRESSION.md'
    core.ACCEPTANCE_CRITERIA=[(p[1].strip(),p[2].strip()) for line in core.DOCUMENTATION_PATH.read_text(encoding='utf-8').splitlines()
                              if line.startswith('| AC-') and (p:=line.split('|'))]
    source=(ROOT/'src/test/java/com/erp/tests/ui/DefectExcelExportUiTest.java').read_text(encoding='utf-8')
    import re
    matches=re.findall(r'@TestCaseId\("(TC-DEF-XLSX-\d+)"\).*?@Description\(GAP \+ "(.*?)"\).*?public void (\w+)',source,re.S)
    assert len(matches)==11
    core.CASES=[]
    for tid,description,method in matches:
        number=int(tid.rsplit('-',1)[1]);ac='AC-01' if number in (1,11) else 'AC-03' if number in (9,10) else 'AC-02'
        core.CASES.append(dict(featureId=core.FEATURE_ID,acKey=ac,testId=tid,title=method,description=description,
            priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI',automation=True,
            preconditions='dev; власні локації, ресурс, запас і записи браку DefectExcelExportFixture.',
            testData='src/test/java/com/erp/tests/ui/DefectExcelExportUiTest.java#'+method,
            expectedResult=description,tags='defect,export,adjacent-regression,automated',apiAutomationIds=[],uiAutomationIds=[tid],
            steps=[dict(stepOrder=1,actionText='Виконати чинний UI-сценарій '+method+' у підтримуваному suite defect-excel-export.',expectedText=description)]))
    result=core.sync(client)
    for payload in core.CASES:
        read=client.request('GET',BASE+'/test-cases/'+payload['testId'])
        assert read['expectedResult']==payload['expectedResult'] and read.get('automation') is True
    return dict(sync=result,feature=client.request('GET',BASE+'/features/'+core.FEATURE_ID))

if __name__=='__main__': main()
