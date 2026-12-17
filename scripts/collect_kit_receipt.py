"""Collect immutable kit-receipt execution evidence and the actual TCM import payload."""
import argparse,collections,json,re,shutil,xml.etree.ElementTree as ET
from datetime import datetime,timedelta,timezone
from pathlib import Path
import sync_tcm_kit_receipt as contract
ROOT=Path(__file__).resolve().parents[1]
def collect(attempt):
 source=ROOT/'target'/attempt/'allure-results';xml=ROOT/'target'/attempt/'testng/testng-results.xml'
 root=ET.parse(xml).getroot();audit=contract.AUDIT;dest=audit/attempt;dest.mkdir(parents=True,exist_ok=True)
 mapping={s[3]:'TC-KIT-RCV-'+s[0] for s in contract.SPECS};records=[];details=[]
 containers=[json.loads(p.read_text(encoding='utf-8')) for p in source.glob('*-container.json')]
 for path in source.glob('*-result.json'):
  r=json.loads(path.read_text(encoding='utf-8'));method=r.get('fullName','').split('.')[-1]
  if method not in mapping:continue
  tid=mapping[method];status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}[r['status']]
  message=r.get('statusDetails',{}).get('message','');trace=r.get('statusDetails',{}).get('trace','')
  if attempt=='kit-receipt-r1' and method in ['differingBlocksAndRenamedModelsKeepTemplate','createsNewTemplateAndEditsArchivesWithoutReceipt','locationOwnerCannotReceiveIntoOtherLocation']:
   message='TEST ERROR (виправлено): статистика використання шаблону / історична версія / storageId замість storageIds. '+message
  if attempt=='kit-receipt-r1' and method in ['createsEditsAndArchivesTemplateWithoutReceiving','receivesTwoKitsThroughUiAndReadsEveryUnit']:
   message='TEST ERROR (виправлено): два початкові рядки шаблону / очікувався HTTP 200 замість контрактного 201. '+message
  if attempt=='kit-receipt-r2' and method=='createsNewTemplateAndEditsArchivesWithoutReceipt':
   message='TEST ERROR (виправлено): архівація створює наступну версію зі статусом ARCHIVE; перевірявся попередній version. '+message
  if attempt=='kit-receipt-r2' and status=='SKIPPED':
   message='TEST INFRASTRUCTURE: тестові класи перекомпільовано під час виконання; UI context не створився. Повторний послідовний прогін r4. '+message
  if attempt=='kit-receipt-r4' and method=='createsEditsAndArchivesTemplateWithoutReceiving':
   message='TEST ERROR (виправлено): категорію не було створено перед відкриттям форми шаблону. '+message
  record=dict(testCaseId=tid,status=status,durationMs=r['stop']-r['start'],executedAt=datetime.fromtimestamp(r['start']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),errorMessage=message[:3500] or None)
  records.append(record);evidence=[];cleanup=[]
  def walk(item):
   for a in item.get('attachments',[]):
    original=source/a['source'];label=a['name'];kind=a.get('type','')
    if not original.exists():continue
    if kind=='image/png':
     target=dest/original.name;shutil.copy2(original,target)
    elif label.startswith(('Kit receipt','Kit number race','KIT_','EQUIPMENT_KIT','EQUIPMENT_GET_BY_ID','Cleanup','Supplier flow cleanup')):
     target=dest/(original.stem+'.md');target.write_text('# '+label+'\n\n```\n'+original.read_text(encoding='utf-8',errors='replace')+'\n```\n',encoding='utf-8')
    else:continue
    evidence.append(dict(label=label,path=f'{attempt}/{target.name}'))
   for step in item.get('steps',[]):walk(step)
  walk(r)
  for c in containers:
   if r.get('uuid') in c.get('children',[]):
    for a in c.get('afters',[]):cleanup.append(dict(name=a['name'],status=a.get('status'),error=a.get('statusDetails',{}).get('message')));walk(a)
  details.append(dict(testCaseId=tid,method=method,status=status,error=message,trace=trace[:6000],evidence=evidence,afterFixtures=cleanup))
 configs=[]
 for m in root.findall('.//test-method'):
  if m.get('is-config')=='true' and m.get('status')!='PASS':configs.append(dict(name=m.get('name'),status=m.get('status'),error=m.findtext('exception/message','').strip()))
 payload=dict(projectId=1,remoteRunId=attempt+'-20261215',runName='Отримання комплектів — '+attempt,environment='dev',suite='kit-receipt',results=records)
 (audit/f'{attempt}-tcm-payload.json').write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
 summary=dict(attempt=attempt,testng=root.attrib,counts=dict(collections.Counter(r['status'] for r in records)),configurationFailures=configs,tests=details)
 (audit/f'{attempt}-results.json').write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
 shutil.copy2(xml,dest/'testng-results.xml')
 text=f'# {attempt} — фактичні результати\n\nTestNG: `{root.attrib}`. Статуси: `{summary["counts"]}`. Configuration failures: {len(configs)}.\n\n'
 for d in sorted(details,key=lambda x:x['testCaseId']):
  text+=f'## {d["testCaseId"]} — {d["status"]}\n\nМетод: `{d["method"]}`.\n\n'
  if d['error']:text+='```\n'+d['error']+'\n```\n\n'
  text+='\n'.join(f'- [{e["label"]}]({e["path"]})' for e in d['evidence'])+'\n\n'
 text+='## Конфігурації\n\n```json\n'+json.dumps(configs,ensure_ascii=False,indent=2)+'\n```\n'
 (audit/f'{attempt}-evidence.md').write_text(text,encoding='utf-8')
 print(json.dumps(dict(attempt=attempt,counts=summary['counts'],configurationFailures=len(configs))))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('attempt');collect(p.parse_args().attempt)
