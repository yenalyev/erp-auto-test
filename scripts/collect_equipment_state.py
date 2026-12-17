"""Archive CPMA-1290 results and selected non-auth evidence as Markdown/PNG."""
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from collections import Counter
from pathlib import Path

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/equipment-state-cpma1290-r1'

def attachments(node):
    if isinstance(node,dict):
        for a in node.get('attachments',[]):yield a
        for key in ['steps','befores','afters']:
            for child in node.get(key,[]):yield from attachments(child)

def collect(run):
    folder=ROOT/'target'/run
    tree=ET.parse(folder/'surefire-reports/testng-results.xml')
    rows=[];configs=[]
    for cls in tree.findall('.//class'):
        for m in cls.findall('test-method'):
            data=dict(name=m.get('name'),status=m.get('status'),duration=m.get('duration-ms'),cls=cls.get('name'),started=m.get('started-at'),finished=m.get('finished-at'))
            if m.find('exception') is not None:data['error']=''.join(m.find('exception').itertext()).strip()
            if m.get('is-config')=='true':configs.append(data)
            else:rows.append(data)
    out=AUDIT/run;out.mkdir(parents=True,exist_ok=True)
    shutil.copy2(folder/'surefire-reports/testng-results.xml',out/'testng-results.xml')
    counts=Counter(r['status'] for r in rows)
    text=['# '+run,'',f'Фактичні результати TestNG: {dict(counts)}.',f'Configuration failures: {sum(c["status"]=="FAIL" for c in configs)}.','', '| Class / method | Status | Duration ms |','| --- | --- | --- |']
    for r in rows:text.append(f'| {r["cls"]}.{r["name"]} | {r["status"]} | {r["duration"]} |')
    for r in rows+configs:
        if 'error' in r:text+=['','## '+r['name']+' — '+r['status'],'','```text',r['error'],'```']
    text+=['','## Configuration / cleanup','','```json',json.dumps(configs,ensure_ascii=False,indent=2),'```']
    (out/'results.md').write_text('\n'.join(text)+'\n',encoding='utf-8')
    evidence=out/'evidence';evidence.mkdir(exist_ok=True)
    names=[]
    prefixes=('Equipment state readback','State transition','Concurrent kit repair','CPMA-1290 cleanup','Equipment quantity cleanup','Service request cleanup','Role prerequisites','Part taken out','Filter ','Service assets ','Sent ownership transfer','Received transfer','TC-EQS-','Supplier flow cleanup','Equipment comments cleanup','Cleanup storage ','Cleanup resource ')
    for result in list((folder/'allure-results').glob('*-result.json'))+list((folder/'allure-results').glob('*-container.json')):
        node=json.loads(result.read_text(encoding='utf-8'))
        for a in attachments(node):
            name=a['name'];source=folder/'allure-results'/a['source']
            if not source.exists() or not name.startswith(prefixes):continue
            if a['type']=='image/png':dest=evidence/source.name;shutil.copy2(source,dest)
            else:
                dest=evidence/(source.stem+'.md')
                dest.write_text('# '+name+'\n\n```text\n'+source.read_text(encoding='utf-8')+'\n```\n',encoding='utf-8')
            names.append(f'- [{name}](evidence/{dest.name})')
    (out/'evidence.md').write_text('# Докази '+run+'\n\n'+'\n'.join(names)+'\n',encoding='utf-8')
    print(run,dict(counts),'config failures',sum(c['status']=='FAIL' for c in configs),'evidence',len(names),flush=True)

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('run');a=p.parse_args();collect(a.run)
