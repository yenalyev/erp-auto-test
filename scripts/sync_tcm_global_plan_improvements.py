"""Upsert agreed definitions in local TCM; production uses tcm-ai-prod MCP."""
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / 'docs/audits/2026-10-28'
MARKER = '\n\n<!-- gp-improvements-20261028 -->\n'
GP_AC = ('Уточнення користувача від 28.10.2026: у перегляді майбутнього глобального плану для кожного виробу '
         'показано виготовлено, видано та використано за останній завершений календарний місяць відносно '
         'дати перегляду (Europe/Kyiv). На 28.10.2026 плани на жовтень 2028 і січень 2028 показують '
         '01–30.09.2026. Фактичних показників за майбутні вересень 2028 або грудень 2027 не очікують. '
         'Показники відповідають обраному виробу за цей завершений період; поведінку історичних планів '
         'цим уточненням не перевизначено.')
SPECS = [
 ('REQ-GLOBAL-PLAN','AC-GP-18','TC-GP-PREV-UI-001','Майбутній жовтневий план: останній завершений місяць на дату перегляду','UI',
  'GlobalPlanImprovementsUiTest#futureOctoberPlanUsesLatestCompletedMonth',
  'Створити ізольований жовтневий план у вільному році; відкрити /view.',
  'GET analytics містить останній завершений календарний місяць від дати перегляду (Europe/Kyiv), на 28.10.2026 — 01–30.09.2026. Лише виріб плану; три метрики відповідають API.'),
 ('REQ-GLOBAL-PLAN','AC-GP-18','TC-GP-PREV-UI-002','Майбутній січневий план: доступний минулий період без майбутніх дат','UI',
  'GlobalPlanImprovementsUiTest#futureJanuaryPlanUsesLatestCompletedMonth',
  'Створити ізольований січневий план у вільному році; відкрити /view.',
  'GET analytics містить останній завершений календарний місяць від дати перегляду (Europe/Kyiv), на 28.10.2026 — 01–30.09.2026, а не майбутній грудень 2027. Три метрики відповідають API.'),
 ('REQ-PLN-002','AC-02','TC-PLN-SELECT-API-001','Один, кілька й усі вироби: точні потреби та ізоляція','FUNCTIONAL',
  'PlanProductSelectionApiTest#oneMultipleAndClearedSelectionRecalculateWithoutChangingPlans',
  'На власних локаціях створити A=10/B=4/C=2; розрахувати всі → A → A+B → всі → C.',
  'Спільний компонент 46→20→32→46→14; onlyB=20 лише з B. Джерела не містять C для A+B. Плани незмінні, контрольна потреба=200.'),
 ('REQ-PLN-002','AC-02','TC-PLN-SELECT-API-002','Невиріб не додає потреби; немає доступу до локації — 403','FUNCTIONAL',
  'PlanProductSelectionApiTest#nonProductSelectionIsEmptyAndLocationPermissionIsRequired',
  'Передати ID сировини у resourceIds; створити власника лише контрольної локації; запитати контрольну та основну локації; повторити A як ADMIN.',
  'Сировина → порожня потреба; контрольна локація → 200 і потреба 200; основна без доступу → 403; ADMIN A=20; плани незмінні.'),
 ('REQ-PLN-002','AC-02','TC-PLN-SELECT-UI-001','UI: вибір виробу, додавання другого й повернення до всього плану','UI',
  'GlobalPlanImprovementsUiTest#userSelectsOneThenMultipleProductsAndResetsCalculation',
  'У Виконанні позначити A; відкрити потреби для обраних; додати B у Продукція плану; натиснути Скинути.',
  'Фактичний POST містить A, потім A+B; спільна потреба 20→32→46; onlyB=20 лише з B; контрольний план незмінний.')]

def payload():
    doc = (ROOT/'docs/REQ-GP-IMPROVEMENTS.md').read_text(encoding='utf-8')
    cases=[]
    for feature,ac,tid,title,kind,method,action,expected in SPECS:
        cases.append(dict(featureId=feature,acKey=ac,testId=tid,title=title,status='ACTIVE',priority='HIGH',
          severity='MAJOR',testType=kind,tags='global-plans,product-selection,automated',
          description=f'Автотест {method}; suite global-plan-improvements; docs/REQ-GP-IMPROVEMENTS.md. Реальний ERP dev без моків.',
          preconditions='ERP dev; ADMIN; динамічні локації та контрольний план; tracked cleanup з перевіркою GET.',
          steps=[dict(stepOrder=1,actionText=action,expectedText=expected)],expectedResult=expected,
          **{'uiAutomationIds' if kind=='UI' else 'apiAutomationIds':[tid]}))
    return dict(documentation=doc,gpAc=GP_AC,cases=cases)

def main():
    AUDIT.mkdir(parents=True,exist_ok=True)
    p=payload()
    (AUDIT/'gp-improvements-tcm-payload.json').write_text(json.dumps(p,ensure_ascii=False,indent=2),encoding='utf-8')
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    base='/api/ai/projects/1'
    verified=[]
    for fid in ('REQ-GLOBAL-PLAN','REQ-PLN-002'):
        path=base+'/features/'+fid
        old=client.request('GET',path)
        doc=(old.get('documentation') or '').split(MARKER)[0]+MARKER+p['documentation']
        client.request('PUT',path,dict(documentation=doc))
        if fid=='REQ-GLOBAL-PLAN':
            ac=next((a for a in old['acceptanceCriteria'] if a['acId']=='AC-GP-18'),None)
            client.request('PUT' if ac else 'POST',base+'/acceptance-criteria'+(f"/{ac['id']}" if ac else ''),
                           dict(featureId=fid,acKey='AC-GP-18',text=GP_AC))
        f=client.request('GET',path)
        assert f['documentation']==doc
        if fid=='REQ-GLOBAL-PLAN': assert next(a for a in f['acceptanceCriteria'] if a['acId']=='AC-GP-18')['text']==GP_AC
        for case in (c for c in p['cases'] if c['featureId']==fid):
            cp=base+'/test-cases/'+case['testId']
            before=client.get_optional(cp)
            client.request('PUT' if before else 'POST',cp if before else base+'/test-cases',case)
            saved=client.request('GET',cp)
            for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds'):
                if key in case: assert saved[key]==case[key],(case['testId'],key)
            assert saved['featureId']==fid and saved['acId']==case['acKey']
            verified.append(dict(testId=case['testId'],id=saved['id'],featureDbId=f['id'],automation=saved.get('automation')))
    result=dict(baseUrl=client.base_url,verified=verified)
    (AUDIT/'gp-improvements-tcm-local-sync.json').write_text(json.dumps(result,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(result,ensure_ascii=True))

if __name__=='__main__': main()
