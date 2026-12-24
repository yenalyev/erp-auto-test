"""Preserve actual TestNG statuses, scoped manifests, cleanup readbacks and UI screenshots in Markdown."""
import argparse
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_transport_request_visibility import AUDIT, specs

def walk(value):
    if isinstance(value,dict):
        if 'source' in value and 'name' in value:yield value
        for child in value.values():yield from walk(child)
    elif isinstance(value,list):
        for child in value:yield from walk(child)

def collect(run):
    dest=AUDIT/run.name;dest.mkdir(parents=True,exist_ok=True)
    mapping={method:(tid,links) for tid,kind,links,cls,method,detail in specs()}
    mapping.update(concurrentCreatesHaveUniqueNumbersAndNoStockEffects=('TC-TR-API-009','AC-14'),missingFieldsAreHighlightedWithoutSubmitting=('TC-TR-UI-001','AC-01'))
    tree=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    rows=[];configs=[];excluded=[]
    for n in tree.findall('.//test-method'):
        entry=dict(method=n.get('name'),status=n.get('status'),message=(n.findtext('exception/message') or '').strip())
        if n.get('is-config')=='true':
            if n.get('status')!='PASS':configs.append(entry)
        elif n.get('name') in mapping:
            tid,ac=mapping[n.get('name')];rows.append(dict(testId=tid,ac=ac,**entry))
        elif n.get('name')=='forgedReferencesAreRejectedWithoutCreatingRequests':
            excluded.append(dict(reason='Prototype asserted an unagreed POST policy; replaced with selector read-isolation case. Not a product FAIL or current TC result.',**entry))
    manifests=[];cleanups=[];screens=[];seen=set();api_proof=[]
    allure=run/'allure-results'
    for path in allure.glob('*.json'):
        try:value=json.loads(path.read_text(encoding='utf-8'))
        except (ValueError,UnicodeDecodeError):continue
        test=value.get('name','') if isinstance(value,dict) else ''
        for a in walk(value):
            source=allure/a['source']
            if not source.exists() or a['source'] in seen:continue
            seen.add(a['source'])
            if a['name'] in ('Transport visibility owned manifest','Transport visibility cleanup verified'):
                saved=json.loads(source.read_text(encoding='utf-8'))
                (cleanups if 'cleanup' in a['name'] else manifests).append(saved)
            if a['name'].startswith(('LOGISTICS_CARGO_OPTIONS HTTP','LOGISTICS_LOCATIONS HTTP','LOGISTICS_CREATE HTTP','LOGISTICS_GET HTTP')):
                api_proof.append(dict(test=test,attachment=a['name'],body=json.loads(source.read_text(encoding='utf-8'))))
            if a.get('type')=='image/png' or source.suffix=='.png':
                shutil.copy2(source,dest/source.name);screens.append(dict(name=a['name'],file=source.name))
    counts={s:sum(r['status']==s for r in rows) for s in ('PASS','FAIL','SKIP')}
    data=dict(run=run.name,counts=counts,configurationFailures=configs,results=rows,excludedPrototypeResults=excluded,manifests=manifests,cleanup=cleanups,apiProof=api_proof,screenshots=screens)
    (dest/'results.md').write_text('# '+run.name+'\n\n```json\n'+json.dumps(data,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    lines=['# UI докази '+run.name,'']
    for a in screens:lines.extend(['## '+a['name'],'','!['+a['name']+']('+a['file']+')',''])
    (dest/'screenshots.md').write_text('\n'.join(lines),encoding='utf-8')
    (dest/'testng-results.md').write_text('# Raw TestNG results\n\n```xml\n'+(run/'surefire-reports/testng-results.xml').read_text(encoding='utf-8')+'\n```\n',encoding='utf-8')
    print(run.name,counts,'configuration failures',len(configs),'cleanup records',len(cleanups),'screenshots',len(screens))
    return data

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('run',type=Path);a=p.parse_args();collect(a.run)
