"""Local TCM requirements/cases for independent primary FAITA verification."""
import argparse,json,tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-27'
AC='Розподіл використання для плану звіряється з незалежним перерахунком імпортованих raw FAITA-подій: mapping боєприпасів/множників та ініціаторів, дата Europe/Kyiv, PM priority, SBS direct child, OTHER excluded. Матеріалізовані шари, кожен рядок API і totals за одиницею відповідають первинному еталону за місяць і три місяці; джерело стабільне під час звірки.'
SPECS=[('001','Первинні події FAITA: мапінг кількостей та дата Києва','rawEventsMatchMappedAmmoUsage','Сформувати Java-еталон із ammo_agg_v3 та довідників; звірити date/storage/resource/kind aggregates із vw_ammo_usage.','Дробові множники точні; складені частини враховані; ініціатор один раз; дата за Києвом; суми матеріалізованого шару дорівнюють primary.'),('002','Класифікація PM/SBS/OTHER за первинними подіями','rawEventsMatchDailyGroupMaterialization','З первинних подій, alias unit_name і поточних коренів незалежно визначити PM/SBS/OTHER; звірити щоденні групи.','PM має пріоритет; SBS — direct child; OTHER окремо; немає втрат, дублювання або переплутаних груп.'),('003','Рядки API та Totals дорівнюють первинним витратам ПМ і СБС','apiRowsAndTotalsMatchRawFaita','Завантажити всі сторінки rows за повним каталогом; звірити usedPm/usedSbs/used і totals з raw-еталоном; повторно прочитати primary для контролю стабільності.','Кожна складова й total точні; OTHER виключено; підсумки за одиницями; немає phantom usage; primary signature незмінний.')]
def payload(link=False):
 cases=[]
 for n,title,method,action,expected in SPECS:
  tid='TC-PLAN-ANL-FAITA-API-'+n
  c=dict(testId=tid,featureId='REQ-PLAN-ANL',acKey='AC-09',title=title,description=f'Автотест com.erp.tests.functional.analytics.PlanAnalyticsFaitaSourceApiTest#{method}; два періоди. docs/REQ-PLAN-ANL-FAITA-SOURCE.md. READ ONLY PostgreSQL; no import/refresh/DML.',preconditions='ERP dev; доступ ADMIN до аналітики; read-only доступ до імпортованих FAITA-таблиць і довідників; ненульові дані PM/SBS.',status='ACTIVE' if link else 'DRAFT',priority='HIGH',severity='MAJOR',testType='FUNCTIONAL',tags='analytics,plan,faita,primary-source,automated',expectedResult=expected,steps=[dict(stepOrder=1,actionText=action,expectedText=expected)])
  if link:c['apiAutomationIds']=[tid]
  cases.append(c)
 return dict(featureId='REQ-PLAN-ANL',acKey='AC-09',text=AC,documentation=(ROOT/'docs/REQ-PLAN-ANL-FAITA-SOURCE.md').read_text(encoding='utf-8'),cases=cases)
def main():
 parser=argparse.ArgumentParser();parser.add_argument('--link-automation',action='store_true');args=parser.parse_args();p=payload(args.link_automation)
 (AUDIT/'plan-faita-source-tcm-payload.json').write_text(json.dumps(p,ensure_ascii=False,indent=2),encoding='utf-8')
 cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'));c=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']);base='/api/ai/projects/1';fp=base+'/features/'+p['featureId'];f=c.request('GET',fp)
 marker='\n\n<!-- plan-faita-primary-source -->\n';doc=(f.get('documentation') or '').split(marker)[0]+marker+p['documentation'];c.request('PUT',fp,dict(documentation=doc))
 ac=next((a for a in f['acceptanceCriteria'] if a['acId']==p['acKey']),None);c.request('PUT' if ac else 'POST',base+'/acceptance-criteria'+(f"/{ac['id']}" if ac else ''),dict(featureId=p['featureId'],acKey=p['acKey'],text=p['text']))
 f=c.request('GET',fp);ac=next(a for a in f['acceptanceCriteria'] if a['acId']==p['acKey']);assert f['documentation']==doc and ac['text']==p['text']
 verified=[]
 for case in p['cases']:
  path=base+'/test-cases/'+case['testId'];old=c.get_optional(path);c.request('PUT' if old else 'POST',path if old else base+'/test-cases',dict(case,acceptanceCriterionId=ac['id']));saved=c.request('GET',path)
  assert saved['description']==case['description'] and saved['expectedResult']==case['expectedResult'] and saved['acId']==p['acKey']
  if args.link_automation:assert saved['automation'] and saved['apiAutomationIds']==case['apiAutomationIds']
  verified.append(dict(testId=saved['testId'],id=saved['id'],automation=saved['automation']))
 out=dict(baseUrl=c.base_url,featureDbId=f['id'],acDbId=ac['id'],verified=verified);(AUDIT/'plan-faita-source-tcm-local-sync.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8');print(json.dumps(out))
if __name__=='__main__':main()
