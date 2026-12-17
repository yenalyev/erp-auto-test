"""Preserve actual CPMA-6658 TestNG/Allure evidence and synchronize execution history."""
import argparse
import concurrent.futures
import functools
import json
import re
import shutil
import socket
import tomllib
import xml.etree.ElementTree as ET
from datetime import datetime, timezone, timedelta
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT/'docs/audits/2026-12-17'
EVIDENCE = AUDIT/'invoice-decomposition-evidence'
RUNS = ['rvw-invoice-dev-r1','rvw-invoice-dev-r2','rvw-invoice-dev-r3']

def walk(node):
    yield node
    for key in ('steps','befores','afters'):
        for child in node.get(key,[]):
            yield from walk(child)

def preserve(node,source,destination):
    for item in walk(node):
        for attachment in item.get('attachments',[]):
            p=source/attachment['source']
            if p.exists(): shutil.copyfile(p,destination/p.name)

def build():
    summary={}
    for run in RUNS:
        source=ROOT/'target'/run
        xml=source/'surefire-reports/testng-results.xml'
        if not xml.exists(): continue
        dest=EVIDENCE/run; dest.mkdir(parents=True,exist_ok=True)
        shutil.copyfile(xml,dest/'testng-results.xml')
        root=ET.parse(xml).getroot()
        configs=[dict(name=m.get('name'),status=m.get('status'),message=(m.findtext('exception/message') or '').strip())
                 for m in root.findall('.//test-method') if m.get('is-config')=='true' and m.get('status')!='PASS']
        records=[]
        allure=source/'allure-results'
        cleanup=[]
        for p in allure.glob('*-result.json'):
            d=json.loads(p.read_text(encoding='utf-8')); match=re.search(r'TC-RVW-INV-(?:API|UI)-\d+',d.get('name',''))
            if not match: continue
            status={'passed':'PASS','failed':'FAIL','broken':'FAIL','skipped':'SKIPPED'}[d['status']]
            record=dict(testCaseId=match.group(),status=status,durationMs=max(0,d.get('stop',0)-d.get('start',0)),
                        # These preserved runs are all 2026-12-17, Kyiv UTC+02 (also recorded by Maven).
                        executedAt=datetime.fromtimestamp(d['start']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(),
                        errorMessage=d.get('statusDetails',{}).get('message'))
            if run.endswith('-r1') and status=='FAIL':
                record['errorMessage']='Помилка UI-фікстури: глобальна копія ролі не містила resource.read для autocomplete. Виправлено у r2; продуктова декомпозиція до цього кроку не перевірялась. Фактична помилка: '+(record['errorMessage'] or '')
            records.append(record); shutil.copyfile(p,dest/p.name); preserve(d,allure,dest)
        for p in allure.glob('*-container.json'):
            d=json.loads(p.read_text(encoding='utf-8'))
            for after in d.get('afters',[]):
                if after.get('name')=='cleanupInvoices':
                    cleanup.append(dict(status=after.get('status'),name=after['name']))
                    (dest/(p.stem+'-cleanup.json')).write_text(json.dumps(after,ensure_ascii=False,indent=2),encoding='utf-8')
                    preserve(after,allure,dest)
        assert len(records)==int(root.get('total')), (run,len(records),root.attrib)
        assert len(records)==len({r['testCaseId'] for r in records})
        counts={s:sum(r['status']==s for r in records) for s in ('PASS','FAIL','SKIPPED')}
        for key,xmlkey in [('PASS','passed'),('FAIL','failed'),('SKIPPED','skipped')]: assert counts[key]==int(root.get(xmlkey))
        execution_id='CPMA-6658-dev-20261217-'+run.rsplit('-',1)[-1]
        payload=dict(projectId=1,remoteRunId=execution_id,runName='CPMA-6658 / dev / 2026-12-17 / '+run,environment='dev',
                     suite='resource-viewer-invoices',buildName=run,results=sorted(records,key=lambda r:r['testCaseId']))
        (AUDIT/(run+'-tcm-payload.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
        summary[run]=dict(counts=counts,configurationFailures=configs,cleanup=cleanup,results=payload['results'])
    (AUDIT/'invoice-decomposition-results.json').write_text(json.dumps(summary,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps({k:dict(counts=v['counts'],configurationFailures=len(v['configurationFailures']),cleanup=v['cleanup']) for k,v in summary.items()},ensure_ascii=False))
    return summary

def publish(environment):
    name,base=environment
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient(base,cfg['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    feature=client.request('GET','/api/ai/projects/1/features/REQ-RVW-INVOICE')
    output=[]
    for run_name in RUNS:
        p=AUDIT/(run_name+'-tcm-payload.json')
        if not p.exists(): continue
        payload=json.loads(p.read_text(encoding='utf-8')); payload['featureId']=feature['id']
        imported=client.request('POST','/api/ai/projects/1/test-runs/import',payload)
        assert not imported.get('unmatched') and not imported.get('outOfScope'), imported
        run=client.request('GET','/api/ai/projects/1/test-runs/'+str(imported['runId']))
        assert run['environment']=='dev'
        statuses={i['testId']:i['status'] for i in run['items']}
        assert all(statuses[r['testCaseId']]==r['status'] for r in payload['results'])
        output.append(dict(remoteRunId=payload['remoteRunId'],imported=imported,run=run,verified=True))
    cases=[client.request('GET','/api/ai/projects/1/test-cases/'+r['testCaseId']) for r in payload['results']]
    assert all(c['executionStatus']==r['status'] for c,r in zip(cases,payload['results']))
    (AUDIT/('invoice-decomposition-'+name+'-runs.json')).write_text(json.dumps(dict(endpoint=base,featureDbId=feature['id'],runs=output,cases=cases,verified=True),ensure_ascii=False,indent=2),encoding='utf-8')
    return dict(endpoint=base,runs=[x['imported']['runId'] for x in output],verified=True)

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__); parser.add_argument('--sync',action='store_true'); args=parser.parse_args()
    build()
    if args.sync:
        socket.getaddrinfo=functools.lru_cache(maxsize=32)(socket.getaddrinfo)
        with concurrent.futures.ThreadPoolExecutor() as pool:
            for result in pool.map(publish,[('tcm-ai-prod','http://tcm.local'),('tcm-ai','http://localhost:18100')]):
                print(json.dumps(result,ensure_ascii=False))
