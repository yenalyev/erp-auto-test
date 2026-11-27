"""Idempotent local TCM AC/case sync for raw FAITA → Excel verification."""
import argparse,json,tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-27'
MARKER='\n\n<!-- plan-faita-excel-primary -->\n'
def documentation(current,note):
    if MARKER not in current:return current+MARKER+note
    before,after=current.split(MARKER,1)
    end=after.find('\n\n<!--')
    return before+MARKER+note+(after[end:] if end>=0 else '')
def payload(link=False):
    tid='TC-PLAN-ANL-XLSX-API-005'
    c=dict(testId=tid,featureId='REQ-PLAN-ANL-EXCEL',acKey='AC-05',title='Використано ПМ/СБС в Excel дорівнює первинним подіям FAITA',
      description='PlanAnalyticsFaitaSourceApiTest#excelUsageMatchesRawFaita; місяць і квартал, з вибором і без вибору; незалежний Java oracle. docs/REQ-PLAN-ANL-FAITA-EXCEL.md.',
      preconditions='ERP dev; ADMIN; read-only доступ до imported raw FAITA та довідників; позитивні PM/SBS/OTHER. Для того самого набору — referenceEvidence попереднього source-аудиту. Живі залишки не є еталоном витрат.',
      status='ACTIVE' if link else 'DRAFT',priority='HIGH',severity='MAJOR',testType='FUNCTIONAL',tags='analytics,plan,excel,faita,primary-source,automated',
      expectedResult='Кожна числова usage-комірка та підсумок за одиницею дорівнює первинному еталону і сумі рядків; OTHER виключено, PM/SBS не переплутані. Усі ресурси з ненульовими raw-витратами присутні; primary signature незмінна та збігається з referenceEvidence. Сторонні залишки можуть змінюватися.',
      steps=[dict(stepOrder=1,actionText='Перерахувати raw FAITA та довідники в Java, перевірити попередню source signature.',expectedText='Той самий набір та період; ненульові PM/SBS/OTHER.'),dict(stepOrder=2,actionText='Отримати XLSX з усіма categoryIds та page=1/size=1, потім без вибору. Перечитати primary та довідники.',expectedText='Два справжні XLSX; primary signature незмінна.'),dict(stepOrder=3,actionText='Зіставити кожен рядок Excel з ID/назвою/категорією/одиницею БД і raw usage; перевірити числові комірки, усі ненульові primary-ресурси та підсумки за одиницею.',expectedText='Точний збіг ПМ/СБС/разом; немає дублів, phantom usage або втрат; сума рядків дорівнює raw totals. Усі сім метрик окремо покривають API-001..003.')])
    if link:c['apiAutomationIds']=[tid]
    return dict(featureId='REQ-PLAN-ANL-EXCEL',acKey='AC-05',text='Використано ПМ/СБС та їх сума в кожному фактичному рядку Excel і підсумках за одиницею відповідають незалежному raw FAITA oracle за місяць і квартал; усі ресурси з ненульовими primary-витратами присутні. Два експорти: всі категорії з page=1/size=1 та без вибору. Числові комірки, OTHER excluded, незмінність primary та збіг із попереднім source-набором; ідентичність ресурсів із довідників БД. Стороння складська активність не змінює еталон витрат.',documentation=(ROOT/'docs/REQ-PLAN-ANL-FAITA-EXCEL.md').read_text(encoding='utf-8').strip(),cases=[c])
def main():
    ap=argparse.ArgumentParser();ap.add_argument('--link-automation',action='store_true');args=ap.parse_args();p=payload(args.link_automation)
    (AUDIT/'plan-faita-excel-tcm-payload.json').write_text(json.dumps(p,ensure_ascii=False,indent=2),encoding='utf-8')
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'));c=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    base='/api/ai/projects/1';fp=base+'/features/'+p['featureId'];f=c.request('GET',fp);doc=documentation(f.get('documentation') or '',p['documentation']);c.request('PUT',fp,dict(documentation=doc))
    ac=next((a for a in f['acceptanceCriteria'] if a['acId']==p['acKey']),None);c.request('PUT' if ac else 'POST',base+'/acceptance-criteria'+(f"/{ac['id']}" if ac else ''),dict(featureId=p['featureId'],acKey=p['acKey'],text=p['text']))
    f=c.request('GET',fp);ac=next(a for a in f['acceptanceCriteria'] if a['acId']==p['acKey']);assert f['documentation']==doc and ac['text']==p['text']
    case=p['cases'][0];path=base+'/test-cases/'+case['testId'];old=c.get_optional(path);c.request('PUT' if old else 'POST',path if old else base+'/test-cases',dict(case,acceptanceCriterionId=ac['id']));saved=c.request('GET',path)
    assert saved['acId']==p['acKey'] and saved['description']==case['description'] and saved['expectedResult']==case['expectedResult']
    if args.link_automation:assert saved['automation'] and saved['apiAutomationIds']==case['apiAutomationIds']
    out=dict(baseUrl=c.base_url,featureDbId=f['id'],acDbId=ac['id'],testId=saved['testId'],caseDbId=saved['id'],automation=saved['automation']);(AUDIT/'plan-faita-excel-tcm-local-sync.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8');print(json.dumps(out))
if __name__=='__main__':main()
