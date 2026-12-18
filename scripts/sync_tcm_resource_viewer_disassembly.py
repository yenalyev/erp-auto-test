"""Idempotent requirements/cases sync for recovered-resource tracking. Tokens stay in memory."""
import concurrent.futures
import json
from pathlib import Path
import tomllib
import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-18/resource-viewer-rounding-accepted-r1'
FEATURE = 'REQ-RVW-DIS'
SPECS = [
    ('API-001', 'AC-01', 'Складова після розбору та ізоляція звичайної партії',
     'recoveredPartsRemainTrackableAndIsolated', 'Шукати recovered part=2, ordinary part=1, повторити recovered.',
     'Точний relocationId; один рядок; usage=1; totallyUsage і sum=2,1,2; залишки й контрольна накладна незмінні.'),
    ('API-002', 'AC-02', 'Сторонній ресурс не повертає складову після розбору',
     'unrelatedTargetDoesNotLeakRecoveredParts', 'Шукати сторонній ресурс у накладній recovered, потім повторити коректний ресурс.',
     'Сторонній target: порожній журнал і нульові підсумки; правильний target: 2; залишки й контрольна накладна незмінні.'),
    ('API-003', 'AC-03', 'Excel складової після розбору має точну накладну й кількість',
     'exportContainsRecoveredComponentAndExactAmount', 'GET export із ресурсом part і relocationIds recovered; прочитати workbook.',
     'Один рядок, точна накладна recovered, виріб і складова part, кількість 2; контрольної накладної немає; залишки незмінні.'),
    ('API-004', 'AC-04', 'Анонімний пошук та експорт складової після розбору заборонені',
     'anonymousCannotReadRecoveredComponent', 'ANONYMOUS: GET relocations і export із валідними ID власного сценарію.',
     'Обидва endpoints повертають 401/403; залишки й контрольна накладна незмінні.'),
    ('UI-001', 'AC-03', 'UI пошук та завантаження Excel складової після розбору',
     'searchAndDownloadRecoveredParts', 'Системна роль tracker: вибрати part, додати накладну recovered, застосувати, завантажити Excel кнопкою.',
     'Один рядок part, підсумок 2; workbook має точну накладну, part і кількість 2; контроль виключений; скріншоти й незмінні залишки.'),
    ('API-005', 'AC-05', 'Сировина зберігає походження через розбір і повторне використання',
     'rawMaterialsSurviveDisassemblyAndReuse', 'Шукати raw для recovered, rebuilt, ordinary; повторити recovered.',
     'Raw=4,2,2,4; точні накладні та ціль, один рядок; залишки й контрольна накладна незмінні.'),
    ('API-006', 'AC-05', 'Початковий виріб знайдено через відновлену складову й новий виріб',
     'originalItemIsFoundThroughRecoveredAndReusedParts', 'Шукати whole для recovered, rebuilt, ordinary.',
     'Whole=2 і 1, parts=[part 2] і [part 1], disassembledFrom містить whole; ordinary не має whole; залишки незмінні.'),
    ('API-007', 'AC-06', 'Пагінація й сумування двох шляхів походження без подвоєння',
     'ancestryTotalsStayExactAcrossPagesAndPaths', 'Дві вибрані накладні: raw, size=1, сторінки 0 і 1; потім whole для обох.',
     'Два різні точні relocationId; totalElements=2; raw sum=6 на обох сторінках, whole sum=3; контроль виключений; залишки незмінні.'),
    ('UI-002', 'AC-05', 'UI та Excel показують початковий виріб і сировину після повторного використання',
     'showOriginalItemAndRawAfterReuse', 'Шукати whole через recovered і rebuilt накладні; перевірити частини й скачати Excel; потім raw у rebuilt.',
     'Whole sum=3; два рядки, позначки З розбору, використані part; workbook має обидві точні накладні, whole=2,1 та частини; raw у rebuilt=2; скріншоти й незмінні залишки.'),
    ('API-008', 'AC-07', 'Два розбори з вкладеними частинами та первинною сировиною', 'traceTwoDisassembliesWithNestedParts', 'Шукати nested whole, middle та raw у передачі leaf 1 після whole → middle → leaf.', 'Whole=1/15; middle=0,2; raw=0,4; вкладені middle 0,2 → leaf 1; обидва предки; залишки незмінні.'),
    ('API-009', 'AC-08', 'Ізоляція походження змішаної передачі та змішаного виробництва', 'mixedBatchesKeepOnlyTheirOwnAncestry', 'Шукати whole і raw для mixed movement та mixed rebuilt; повторити ordinary.', 'Whole=1, raw=4 для обох; mixed itemAmount=2, matched amount=1; ordinary не має whole; залишки незмінні.'),
    ('API-010', 'AC-09', 'Точні дробові частки та сумування після двох розборів', 'fractionalAmountsRemainPreciseInRowsAndSums', 'Шукати whole для leaf 5, 22,5 і для leaf 1+5 разом.', 'Whole=1/3, 1,5 та сума=0,4; допуск 10^-12; без округлення до цілого; залишки незмінні.'),
    ('API-011', 'AC-09', 'Excel застосовує погоджене округлення предків і зберігає вкладені частини', 'exportRoundsAncestorAmounts', 'Експортувати три точні nested накладні й прочитати XLSX.', 'Три точні накладні; предки <1: 0,06667 і 0,33333; предок ≥1: HALF_UP до цілого за фактичним API-числом без подвійного округлення; вкладені middle та leaf; залишки незмінні.'),
    ('UI-003', 'AC-09', 'UI округлює кількості предків за погодженим правилом', 'fractionalWholeAmountsUseAcceptedRounding', 'Реальним UI шукати whole у nested third, потім nested large.', 'Предок <1 у рядку 0,33333; предок 1,5 у рядку 2, у підсумку 1,5; вкладений 4,5 у рядку 5; скріншоти та незмінні залишки.'),
    ('UI-004', 'AC-07', 'UI показує вкладене й змішане походження', 'nestedAndMixedOriginsRemainVisible', 'Шукати nested whole для leaf 1, потім whole у mixed movement.', 'Вкладені middle й leaf видимі; mixed whole sum=1, лише своя частка; скріншоти й незмінні залишки.'),
    ('API-012', 'AC-10', 'Другий виріб зберігає відновлені складові та їхню сировину', 'differentProductRetainsRecoveredConstituents', 'P/Q → A=3P+2Q → розбір → B=2P+Q → передати 2/4/3 B; шукати P,Q,raw і сторонній ресурс.', 'P=4/8/6; Q=2/4/3; raw=14/28/21; точні B/relocationId; сторонній target порожній; залишки й контроль незмінні.'),
    ('API-013', 'AC-10', 'Інші кількості відокремлюють точне походження від відображення', 'alternativeNumbersSeparatePrecisionFromDisplay', 'Для передач 2/4/3 B шукати початковий A й використані P/Q.', 'API A=4/3,8/3,2 з допуском 10^-12; частини P=4/8/6 та Q=2/4/3; залишки незмінні.'),
    ('API-014', 'AC-09', 'Excel округлює предків на іншому виробі й інших числах', 'alternativeNumbersExportUsesAcceptedRounding', 'Експортувати три накладні B за ціллю A; прочитати всі три значення та цілий контроль.', 'Excel A=1;3;2 для точних часток 4/3;8/3;2; точні накладні; залишки незмінні.'),
    ('UI-005', 'AC-10', 'UI декомпозиція іншого виробу показує відновлені P та Q', 'reassembledProductShowsItsConstituents', 'Через UI вибрати P/Q та послідовно накладні B=2,4,3; завантажити Excel.', 'Видимий B та обидві складові, підсумки P=4/8/6 і Q=2/4/3; XLSX має ті самі кількості; скріншоти й незмінні залишки.'),
    ('UI-006', 'AC-09', 'UI показує погоджені округлені предки та точні підсумки', 'alternativeNumbersUiUsesAcceptedRounding', 'Через UI шукати початковий A для накладних B=2,4,3; захопити кожен стан.', 'Рядки A=1;3;2, підсумки A=1,33333;2,66667;2; цілий контроль незмінний; скріншоти й незмінні залишки.'),
]

def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = 'REQ-RVW'
    core.FEATURE_TITLE = 'Відстеження ресурсів після розбору та повторного складання'
    core.FEATURE_DESCRIPTION = 'Погоджено 18.12.2026: увесь ланцюг походження через розбір, включно з початковим виробом, його сировиною та повторним використанням складових у новому виробі.'
    core.FEATURE_MODULE = 'RVW'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-RVW-DIS.md'
    core.ACCEPTANCE_CRITERIA = []
    for line in core.DOCUMENTATION_PATH.read_text(encoding='utf-8').splitlines():
        if line.startswith('- **AC-'):
            core.ACCEPTANCE_CRITERIA.append((line[4:9], line.split('** ', 1)[1]))
    core.CASES = []
    for suffix, ac, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        test_id = 'TC-RVW-DIS-' + suffix
        cls = 'com.erp.tests.ui.ResourceViewerDisassemblyUiTest' if ui else 'com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest'
        core.CASES.append(dict(testId=test_id,featureId=FEATURE,acKey=ac,title=title,
            description=cls+'#'+method+(' — Arrange виправлено: raw→leaf→middle→whole перед двома зворотними розборами; assert raw=0,4 збережено. Історичний FAIL із конверсійним arrange збережений окремим прогоном; див. resource-viewer-reassembly-r1/report.md.' if suffix=='API-008' else ''),priority='HIGH',severity='MAJOR',status='ACTIVE',
            testType='UI' if ui else 'FUNCTIONAL',
            preconditions=('ERP dev; динамічні локації; P=2raw, Q=3raw; A=3P+2Q; виготовити й розібрати 6A; B=2P+Q, виготовити 9B із відновлених партій; передати 2/4/3 B; ADMIN arrange, tracker read.' if suffix in ('API-012','API-013','API-014','UI-005','UI-006') else 'ERP dev; власні динамічні локації/ресурси; базовий і розширений ланцюг ResourceViewerDisassemblyFixture; whole → 3 middle → 15 leaf; recovered+ordinary по 1; ADMIN arrange; системна роль tracker.'),
            expectedResult=expected,tags='resource-viewer,disassembly,automated',
            apiAutomationIds=[] if ui else [test_id],uiAutomationIds=[test_id] if ui else [],
            steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))

def sync_reassembly(item):
    """Sync only the added flow and the clarified historical case; preserve unrelated cases."""
    name,base=item
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    c=core.TcmClient(base,cfg['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    root='/api/ai/projects/1'
    feature=c.request('GET',root+'/features/'+FEATURE)
    doc=core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    if feature.get('documentation')!=doc:
        c.request('PUT',root+'/features/'+FEATURE,dict(documentation=doc))
    acs={x['acId']:x['id'] for x in feature['acceptanceCriteria']}
    if 'AC-10' not in acs:
        ac=c.request('POST',root+'/acceptance-criteria',dict(featureId=FEATURE,acKey='AC-10',text=dict(core.ACCEPTANCE_CRITERIA)['AC-10']))
        acs['AC-10']=ac['id']
    saved_cases=[]
    for case in core.CASES:
        if case['testId'] not in {'TC-RVW-DIS-API-008','TC-RVW-DIS-API-012','TC-RVW-DIS-API-013','TC-RVW-DIS-API-014','TC-RVW-DIS-UI-005','TC-RVW-DIS-UI-006'}:
            continue
        path=root+'/test-cases/'+case['testId'];old=c.get_optional(path)
        payload=dict(case,acceptanceCriterionId=acs[case['acKey']])
        keys=('title','description','preconditions','expectedResult','apiAutomationIds','uiAutomationIds')
        if old is None or any(old.get(k)!=payload.get(k) for k in keys):
            c.request('POST' if old is None else 'PUT',root+'/test-cases' if old is None else path,payload)
        saved=c.request('GET',path)
        for key in keys:
            assert saved.get(key)==payload.get(key),(case['testId'],key)
        saved_cases.append(saved)
    feature=c.request('GET',root+'/features/'+FEATURE)
    assert feature['documentation']==doc
    record=dict(base=base,feature=feature,cases=saved_cases)
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/(name+'-reassembly-sync.md')).write_text('# Scoped TCM definition readback\n\n```json\n'+json.dumps(record,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(base=base,featureId=feature['id'],casesVerified=len(saved_cases)),ensure_ascii=False),flush=True)

def sync_environment(item):
    name, base = item
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = core.TcmClient(base,cfg['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    report = core.sync(client)
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/(name+'-sync.md')).write_text('# TCM sync readback\n\n```json\n'+json.dumps(report,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    return {'base':base,'verification':report['verification']}

if __name__ == '__main__':
    configure()
    with concurrent.futures.ThreadPoolExecutor() as pool:
        for result in pool.map(sync_environment,[('tcm-ai','http://localhost:18100'),('tcm-ai-prod','http://tcm.local')]):
            print(json.dumps(result,ensure_ascii=False),flush=True)
