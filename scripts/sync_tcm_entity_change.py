"""Sync the agreed entity-change contract; explicit endpoints, read-before-write/readback."""
import argparse
import json
import tomllib
import urllib.parse
import urllib.request
import os
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-24/entity-change-20261124-01'
FEATURE = 'REQ-ENTITY-CHANGE'
PREFIX = '/api/ai/projects/1'
SCENARIOS = [
    ('001', 'AC-01', 'pendingCreate', 'До погодження існує лише CREATE-запит, каталожний об’єкт не створений'),
    ('002', 'AC-01', 'rejectCreate', 'Відмова завершує CREATE-запит без створення каталожного об’єкта'),
    ('003', 'AC-01', 'applyCreate', 'Погодження створює об’єкт із повторним читанням та ізоляцією'),
    ('004', 'AC-02', 'pendingUpdate', 'Чинні дані, стан і доступність збережено до рішення'),
    ('005', 'AC-03', 'rejectUpdate', 'Відмова з причиною залишає чинні дані, стан і доступність без змін'),
    ('006', 'AC-03', 'applyUpdate', 'Погодження застосовує точну пропозицію і не змінює сусіда'),
    ('007', 'AC-04', 'requiredReasons', 'Порожні причини редагування та відмови не приймаються'),
    ('008', 'AC-10', 'concurrentDecision', 'Одночасні погодження і відмова: один фінальний результат'),
    ('009', 'AC-05', 'anonymousAccess', 'Анонімний користувач не читає й не погоджує запит'),
    ('010', 'AC-05', 'scopedReaderCannotDecide', 'Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені'),
]


def cases(automated):
    result = []
    for kind, label in [('resource', 'Ресурс'), ('techMap', 'Техкарта')]:
        for num, ac, method, title in SCENARIOS:
            result.append(dict(testId=f"TC-ECR-{'RES' if kind == 'resource' else 'TM'}-{num}",
                acKey=ac, title=f'{label}: {title}', method=kind+method[0].upper()+method[1:], layer='API'))
        result.append(dict(testId=f"TC-ECR-{'RES' if kind == 'resource' else 'TM'}-UI-001", acKey='AC-04',
            title=f'{label}: порівняння, причина та відмова реальними UI-діями',
            method=kind+'ComparisonAndRejection', layer='UI'))
    for num, ac, title in [('001','AC-06','Налаштування об’єкта, погоджувачів та режиму'),
                          ('002','AC-07','АБО: один погоджувач завершує запит'),
                          ('003','AC-08','І: усі погодження або одна остаточна відмова'),
                          ('004','AC-09','Послідовний маршрут і відмова на кожному кроці'),
                          ('005','AC-05','Сповіщення, призначені погоджувачі та ізоляція локацій')]:
        result.append(dict(testId='TC-ECR-ROUTE-'+num, acKey=ac, title=title, method=None, layer='API'))
    for case in result:
        method=case.pop('method'); layer=case.pop('layer')
        cls='EntityChangeRequestUiTest' if layer=='UI' else 'EntityChangeRequestApiTest'
        source = ROOT / ('src/test/java/com/erp/tests/ui/' if layer == 'UI' else
                         'src/test/java/com/erp/tests/functional/change_request/') / (cls + '.java')
        runnable=automated and method is not None and ('void ' + method + '(') in source.read_text(encoding='utf-8')
        case.update(description=(f'Автотест: {cls}.{method}. ' if method else
            'План Java/API/UI: EntityChangeRequestRoutingTest; контракт endpoint налаштувань не знайдено. ') +
            'Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.',
            priority='HIGH',severity='MAJOR',status='ACTIVE' if runnable else 'DRAFT',
            testType='UI' if layer=='UI' else 'FUNCTIONAL',
            preconditions='Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.',
            expectedResult=case['title']+'. Збереження перевірено GET; сторонні сутності незмінні.',
            tags='entity-change,dev,'+('automation-pending' if not runnable else 'automated'),
            apiAutomationIds=[case['testId']] if runnable and layer=='API' else [],
            uiAutomationIds=[case['testId']] if runnable and layer=='UI' else [],
            steps=[dict(stepOrder=1,actionText=case['title'],expectedText='Виконано погоджений '+case['acKey']),
                   dict(stepOrder=2,actionText='Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.',
                        expectedText='Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET.')])
        suffix = case['testId'].rsplit('-', 1)[-1]
        if layer == 'API' and case['testId'].startswith(('TC-ECR-RES-', 'TC-ECR-TM-')) and suffix in {'001', '002', '004'}:
            expectation = {
                '001': 'CREATE-запит NEW зберігає proposal; resourceId/techMapId=null. Точний пошук каталогу до рішення повертає 0 об’єктів; контрольний об’єкт незмінний.',
                '002': 'До відмови каталожний об’єкт відсутній. Відмова з причиною повертає REJECTED; причина збережена, об’єкт відсутній і після рішення, контрольний об’єкт незмінний.',
                '004': 'UPDATE-запит NEW містить окремі base/proposed, автора й diff. Чинні дані та стан незмінні; ID активного ресурсу присутній в autocomplete, ID активної техкарти — в активному списку. Контрольний об’єкт незмінний.',
            }[suffix]
            case['description'] += (' Редакція контракту від 07.12.2026 погоджена користувачем. '
                'Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. '
                'Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.')
            case.update(expectedResult=expectation, steps=[
                dict(stepOrder=1, actionText=case['title'], expectedText=expectation),
                dict(stepOrder=2, actionText='Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.',
                     expectedText='Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET.')])
        if method and method.endswith('ScopedReaderCannotDecide'):
            case.update(preconditions='ERP dev. Дві незалежні динамічні батьківські/дочірні локації. ADMIN готує два запити. Новий актор має лише resource.suggest або tech-map.suggest (read/create запитів): LOCATION дочірньої або SUBTREE батьківської локації; resource.manage/tech-map.update/tech-map.edit-locked відсутні.',
                expectedResult='Власні GET/list — 200; чужі GET/list, змішаний список та APPLY/REJECT власного і чужого запитів — 403. Обидва запити, джерела й контрольні сусіди незмінні. Власні користувач і локації деактивовані з повторним GET.',
                steps=[dict(stepOrder=1,actionText='Виконати окремо для LOCATION і SUBTREE: створити незалежні запити, видати scoped suggest без прав рішення, прогріти сесію читача.',
                            expectedText='Ефективні права підтверджено; власний запит і список читаються, чужі та змішаний список повертають 403.'),
                       dict(stepOrder=2,actionText='Тим самим читачем відправити валідні APPLY/REJECT для обох запитів; повторно прочитати всі дані як ADMIN; cleanup.',
                            expectedText='Усі рішення — 403; snapshot обох запитів, джерел і сусідів не змінено; cleanup підтверджено GET.')])
    return result


def main():
    global AUDIT
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit-dir', type=Path, help='Preserve historical evidence in a separate execution directory')
    parser.add_argument('--automated',action='store_true')
    parser.add_argument('--plan-only',action='store_true',help='Explicitly create draft definitions without automation links')
    parser.add_argument('--results',type=Path)
    parser.add_argument('--results-only',action='store_true',help='Publish this execution without rewriting verified definitions')
    args=parser.parse_args()
    if args.audit_dir:
        AUDIT = args.audit_dir
    AUDIT.mkdir(parents=True,exist_ok=True)
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    documentation=(ROOT/'docs/REQ-ENTITY-CHANGE.md').read_text(encoding='utf-8')
    criteria=[]
    for line in documentation.splitlines():
        if line.startswith('- **AC-'):
            key=line.split('**')[1].split('.')[0]
            criteria.append((key,line[2:].replace('**','')))
    summaries=[]
    for base,key in [('http://tcm.local','tcm-ai-prod'),('http://localhost:18100','tcm-ai')]:
        client=TcmClient(base,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
        summary=dict(endpoint=base)
        try:
            path=PREFIX+'/features/'+FEATURE
            old=client.get_optional(path)
            (AUDIT/(key+'-feature-before.md')).write_text('# TCM feature before\n\n```json\n' +
                json.dumps(old,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
            if args.results_only:
                assert old is not None and args.results is not None
                run=json.loads(args.results.read_text(encoding='utf-8')); run['featureId']=old['id']
                try:
                    imported=client.request('POST',PREFIX+'/test-runs/import',run)
                except RuntimeError as error:
                    if base!='http://localhost:18100' or 'HTTP 405' not in str(error): raise
                    # Supported older stage writer; use its own autotest token, never production credentials.
                    token=os.environ.get('TCM_AUTOTEST_TOKEN')
                    if not token:
                        values={}
                        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                            name,sep,value=line.partition('=')
                            if sep and not name.lstrip().startswith('#'): values[name.strip()]=value.strip().strip('"\'')
                        token=values['TCM_AUTOTEST_TOKEN']
                    headers={'X-TCM-Api-Token':token,'Content-Type':'application/json; charset=utf-8'}
                    req=urllib.request.Request(base+'/api/autotest/suites/features/'+str(old['id']),headers=headers)
                    with urllib.request.urlopen(req,timeout=45) as response: suite=json.load(response)
                    assert {x['testCaseId'] for x in run['results']}.issubset(set(suite['automationTestIds']))
                    run.pop('featureId',None); run['testPlanId']=suite['testPlanId']
                    req=urllib.request.Request(base+'/api/autotest/runs',method='POST',headers=headers,
                        data=json.dumps(run,ensure_ascii=False).encode('utf-8'))
                    with urllib.request.urlopen(req,timeout=45) as response: imported=json.load(response)
                assert imported['matched']==len(run['results']) and not imported['unmatched'] and not imported['outOfScope'], imported
                run_id=imported.get('runId',imported.get('id')); assert run_id
                readback=client.request('GET',PREFIX+'/test-runs/'+str(run_id))
                assert readback['environment']=='dev'
                assert {x['testId']:x['status'] for x in readback['items']}=={x['testCaseId']:x['status'] for x in run['results']}
                (AUDIT/(run['remoteRunId']+'-'+key+'-readback.json')).write_text(json.dumps(readback,ensure_ascii=False,indent=2),encoding='utf-8')
                summary.update(featureDbId=old['id'],runId=run_id,verifiedResults=len(readback['items']))
                summaries.append(summary)
                print(json.dumps(summary,ensure_ascii=True))
                continue
            fields=dict(featureId=FEATURE,title='Запити на створення та редагування ресурсів і техкарт',
                description='Редакція 07.12.2026: CREATE створює об’єкт після погодження; UPDATE зберігає доступність чинної версії. Режими АБО/І/порядок залишаються вимогами.',
                documentation=documentation,module='ENTITY',priority='HIGH',status='ACTIVE')
            client.request('PUT' if old else 'POST',path if old else PREFIX+'/features',fields)
            saved=client.request('GET',path)
            for k,v in fields.items(): assert saved[k]==v,k
            existing={x['acId']:x for x in saved['acceptanceCriteria']}
            for ac,text in criteria:
                current=existing.get(ac)
                client.request('PUT' if current else 'POST',PREFIX+('/acceptance-criteria/'+str(current['id']) if current else '/acceptance-criteria'),
                    dict(featureId=FEATURE,acKey=ac,text=text))
            saved=client.request('GET',path); acs={x['acId']:x for x in saved['acceptanceCriteria']}
            for ac,text in criteria: assert acs[ac]['text']==text
            verified=[]
            for case in cases(not args.plan_only):
                body={**case,'featureId':FEATURE,'acceptanceCriterionId':acs[case['acKey']]['id']}
                p=PREFIX+'/test-cases/'+case['testId']; before=client.get_optional(p)
                client.request('PUT' if before else 'POST',p if before else PREFIX+'/test-cases',body)
                actual=client.request('GET',p)
                for k in ['title','status','description','steps','expectedResult','apiAutomationIds','uiAutomationIds']:
                    assert actual[k]==body[k],(case['testId'],k)
                assert actual['acceptanceCriterionId']==acs[case['acKey']]['id']
                assert bool(actual['automation'])==bool(body['apiAutomationIds'] or body['uiAutomationIds'])
                verified.append(dict(testId=case['testId'],id=actual['id'],automation=actual['automation'],status=actual['status']))
            (AUDIT/(key+'-contract-readback.md')).write_text('# TCM contract readback\n\n```json\n'+
                json.dumps(dict(endpoint=base,feature=client.request('GET',path),
                    cases=client.request('GET',PREFIX+'/test-cases?featureId='+FEATURE+'&limit=200')),
                    ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
            summary.update(featureDbId=saved['id'],criteria=len(criteria),cases=verified)
            if args.results:
                run=json.loads(args.results.read_text(encoding='utf-8')); run['featureId']=saved['id']
                imported=client.request('POST',PREFIX+'/test-runs/import',run)
                run_id=imported.get('runId',imported.get('id')); assert run_id
                readback=client.request('GET',PREFIX+'/test-runs/'+str(run_id))
                (AUDIT/(key+'-run-readback.json')).write_text(json.dumps(readback,ensure_ascii=False,indent=2),encoding='utf-8')
                summary['runId']=run_id
        except Exception as e:
            summary['error']=str(e)
        summaries.append(summary)
        print(json.dumps({k:v for k,v in summary.items() if k!='cases'},ensure_ascii=True))
    output='tcm-results-'+args.results.parent.name+'.json' if args.results_only else 'tcm-sync.json'
    (AUDIT/output).write_text(json.dumps(summaries,ensure_ascii=False,indent=2),encoding='utf-8')
    if any('error' in x for x in summaries): raise SystemExit(1)


if __name__=='__main__': main()
