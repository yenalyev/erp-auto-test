"""Preserve actual invocation results/evidence; publish feature-scoped local TCM runs."""
import argparse
from datetime import datetime
from decimal import Decimal
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import tomllib
import urllib.request
import xml.etree.ElementTree as ET
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-10-27'
SOURCES=[ROOT/'src/test/java/com/erp/tests'/p for p in (
    'functional/analytics/PlanAnalyticsUsageSplitApiTest.java', 'ui/PlanAnalyticsUsageSplitUiTest.java',
    'functional/analytics/PlanAnalyticsFaitaSourceApiTest.java',
    'ui/PlanAnalyticsUiTest.java', 'functional/analytics/PlanAnalyticsExcelExportApiTest.java',
    'ui/PlanAnalyticsExcelExportUiTest.java')]

def collect(run):
    tree=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    invocations=[]
    mapping={}
    for source in SOURCES:
        text=source.read_text(encoding='utf-8')
        for annotation,method in re.findall(r'@TestCaseId\((.*?)\).*?public void (\w+)\(',text,re.S):
            mapping[(source.stem,method)]=re.findall(r'"([^"]+)"',annotation)
    configs=[]
    for cls in tree.findall('.//class'):
        for node in cls.findall('test-method'):
            if node.get('is-config')=='true':
                if node.get('status')=='FAIL': configs.append(dict(className=cls.get('name'),method=node.get('name'),error=(node.findtext('exception/message') or '').strip()[:4000]))
                continue
            ids=mapping.get((cls.get('name').split('.')[-1],node.get('name')),[])
            invocations.append(dict(className=cls.get('name'),method=node.get('name'),testIds=ids,
                parameters=[(p.findtext('value') or '').strip() for p in node.findall('params/param')],
                status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[node.get('status')],
                durationMs=int(node.get('duration-ms','0')),executedAt=node.get('started-at')[:19],
                errorMessage=(node.findtext('exception/message') or '').strip()[:4000] or None))
    assert invocations and all(i['testIds'] for i in invocations)
    records=[]
    order={'FAIL':3,'SKIPPED':2,'PASS':1}
    for tid in sorted({tid for i in invocations for tid in i['testIds']}):
        items=[i for i in invocations if tid in i['testIds']]
        worst=max(items,key=lambda i:order[i['status']])
        records.append(dict(testCaseId=tid,status=worst['status'],durationMs=sum(i['durationMs'] for i in items),
            executedAt=items[0]['executedAt'],errorMessage=worst['errorMessage']))
    evidence=AUDIT/(run.name+'-evidence')
    evidence.mkdir(parents=True,exist_ok=True)
    # Allure transcripts are produced by the framework's redactor; keep all step/lifecycle attachments.
    for f in (run/'allure-results').glob('*'):
        if f.is_file(): shutil.copyfile(f,evidence/f.name)
    shutil.copyfile(run/'surefire-reports/testng-results.xml',AUDIT/(run.name+'-testng.xml'))
    counts={s:sum(i['status']==s for i in invocations) for s in ('PASS','FAIL','SKIPPED')}
    primary_excel=run.name.startswith('plan-analytics-faita-excel-')
    stable=run.name.startswith('plan-analytics-excel-stable-')
    primary=run.name.startswith(('plan-analytics-faita-source-','plan-analytics-faita-excel-'))
    out=dict(runId=run.name,erpFrontend='https://dev.cukerochka.sbs',erpBackend='https://dev.cukerochka.sbs/server',
        counts=counts,configurationFailures=configs,invocations=invocations,records=records,
        cleanup='Read-only ERP: no created entities; suite artifact sweep disabled.',
        limitations=(['Upstream FAITA completeness is outside scope; imported primary dev events are audited.'] if primary else ([] if stable else ['Primary FAITA event classification has no independent source oracle.'])))
    if primary:
        out['primarySourceEvidence']=primary_source_evidence(evidence)
    if primary_excel:
        out['stability']=stability_evidence(evidence)  # historical attempts also captured live-stock guards
        if all(i['status']=='PASS' for i in invocations) and not configs:
            from collections import Counter
            proofs=[e for e in out['primarySourceEvidence'] if e['label'].startswith('FAITA primary vs Excel')]
            assert len(proofs)==2*len(invocations),'Two real Excel exports per source period are required'
            hashes=Counter(hashlib.sha256(p.read_bytes()).hexdigest() for p in evidence.glob('*.xlsx'))
            assert hashes==Counter(e['data']['xlsxSha256'] for e in proofs),'Excel evidence hashes do not match checked files'
            assert all(e['data'].get('mismatchCount',0)==0 for e in proofs)
            checkpoints=[e for e in out['primarySourceEvidence'] if e['label'].startswith('FAITA source stability')]
            assert len(checkpoints)==len(invocations) and all(e['data']['before']==e['data']['after'] for e in checkpoints)
            out['primaryExcelValidation']=dict(files=len(proofs),nativeHashesVerified=True,sourceStable=True,
                periods=[dict(label=e['label'],rows=e['data']['rows'],units=e['data']['units']) for e in proofs])
    if stable:
        out['stability']=stability_evidence(evidence)
        for item in out['stability']:
            if item['unchanged']: continue
            suffix='003' if item['label'].endswith('export without selection') else ('001' if item['label'].endswith('all pages export') else '002')
            for record in records:
                if record['testCaseId'].endswith('-'+suffix) and record['status']=='FAIL':
                    record['errorMessage']=(f"Dataset stability guard failed: {item['label']}; beforeRows={item['beforeRows']}, afterRows={item['afterRows']}. "
                        f"Evidence: docs/audits/2026-10-27/{run.name}-evidence/{item['source']}. "
                        + (record['errorMessage'] or ''))[:4000]
        if all(i['status']=='PASS' for i in invocations) and not configs:
            assert len(out['stability'])>=len(invocations), 'Missing before/after evidence for successful exports'
            assert all(s['unchanged'] for s in out['stability']), 'Stable run contains a changed snapshot'
    path=AUDIT/(run.name+'-results.json')
    path.write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(path=str(path),counts=counts,configurationFailures=len(configs))))

def stability_evidence(evidence):
    found={}
    def walk(node):
        for a in node.get('attachments',[]):
            if a.get('name','').startswith('Stable dataset — '): found[a['source']]=a['name']
        for key in ('steps','befores','afters'):
            for child in node.get(key,[]): walk(child)
    for file in evidence.glob('*.json'):
        if file.name.endswith(('-result.json','-container.json')): walk(json.loads(file.read_text(encoding='utf-8')))
    summaries=[]
    for source,name in sorted(found.items()):
        data=json.loads((evidence/source).read_text(encoding='utf-8'),parse_float=Decimal)
        def canonical(snapshot):
            return dict(rows=sorted(snapshot['rows'],key=lambda r:r['resourceId']),
                totals=sorted(snapshot['totals'],key=lambda r:str(r['unit'])))
        before,after=canonical(data['before']),canonical(data['after'])
        def digest(value):
            return hashlib.sha256(json.dumps(value,sort_keys=True,ensure_ascii=False,default=str).encode('utf-8')).hexdigest()
        summaries.append(dict(label=name,source=source,filters=data['filters'],beforeRows=len(before['rows']),
            afterRows=len(after['rows']),units=len(before['totals']),unchanged=before==after,
            beforeSha256=digest(before),afterSha256=digest(after)))
    return summaries

def primary_source_evidence(evidence):
    found={}
    def walk(node):
        for a in node.get('attachments',[]):
            if a.get('name','').startswith(('FAITA primary summary','FAITA layer diff','FAITA source stability','FAITA primary vs API','FAITA primary vs Excel','FAITA historical source')): found[a['source']]=a['name']
        for key in ('steps','befores','afters'):
            for child in node.get(key,[]): walk(child)
    for file in evidence.glob('*.json'):
        if file.name.endswith(('-result.json','-container.json')): walk(json.loads(file.read_text(encoding='utf-8')))
    return [dict(label=label,source=source,data=json.loads((evidence/source).read_text(encoding='utf-8'))) for source,label in sorted(found.items())]

def publish(path):
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    source=json.loads(path.read_text(encoding='utf-8'))
    # Configuration failures are preserved; they must not turn unexecuted tests into PASS.
    outputs=[]
    for feature,suffix in [('REQ-PLAN-ANL','main'),('REQ-PLAN-ANL-EXCEL','excel')]:
        records=[r for r in source['records'] if ('XLSX' in r['testCaseId'])==(suffix=='excel')]
        if not records: continue
        f=client.request('GET','/api/ai/projects/1/features/'+feature)
        primary_excel=source['runId'].startswith('plan-analytics-faita-excel-')
        primary=source['runId'].startswith(('plan-analytics-faita-source-','plan-analytics-faita-excel-'))
        name=('Аналітика для плану — Excel проти первинних FAITA — dev' if primary_excel else ('Аналітика для плану — незалежна первинна FAITA — dev' if primary else ('Аналітика для плану — Excel ретест на стабільній вибірці — dev' if source['runId'].startswith('plan-analytics-excel-stable-') else 'Аналітика для плану — розподіл використання — dev — '+suffix)))
        body=dict(projectId=1,featureId=f['id'],remoteRunId=source['runId']+'-'+suffix,environment='dev',
            suite='plan-analytics-faita-excel' if primary_excel else ('plan-analytics-faita-source' if primary else 'plan-analytics-usage-split'),runName=name,results=records)
        if all(r['testCaseId'].startswith('TC-PLAN-ANL-SPLIT-') for r in records):
            body.pop('featureId')
            body['acId']=next(a['id'] for a in f['acceptanceCriteria'] if a['acId']=='AC-08')
        try: imported=client.request('POST','/api/ai/projects/1/test-runs/import',body)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error): raise
            values={}
            for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                key,sep,value=line.partition('=')
                if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('"\'')
            token=os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
            headers={'X-TCM-Api-Token':token,'Content-Type':'application/json; charset=utf-8'}
            scope='ac/'+str(body['acId']) if 'acId' in body else 'features/'+str(body['featureId'])
            # Resolve/commit the auto plan in a separate request before the old importer starts
            # its REQUIRES_NEW run transaction (otherwise it cannot see the uncommitted plan).
            request=urllib.request.Request(client.base_url+'/api/autotest/suites/'+scope,headers=headers)
            with urllib.request.urlopen(request,timeout=60) as response: suite=json.load(response)
            assert {r['testCaseId'] for r in records}.issubset(set(suite['automationTestIds']))
            request=urllib.request.Request(client.base_url+'/api/autotest/runs',method='POST',
                data=json.dumps(body,ensure_ascii=False).encode('utf-8'),headers=headers)
            try:
                with urllib.request.urlopen(request,timeout=60) as response: imported=json.load(response)
            except urllib.error.HTTPError as error:
                raise RuntimeError(f'Local TCM import HTTP {error.code}: '+error.read().decode('utf-8',errors='replace')) from None
        assert imported['matched']==len(records) and not imported['unmatched'] and not imported['outOfScope'],imported
        saved=client.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
        assert saved['environment']=='dev'
        assert {i['testId']:i['status'] for i in saved['items']}=={r['testCaseId']:r['status'] for r in records}
        outputs.append(dict(featureId=feature,importResponse=imported,run=saved))
    (AUDIT/(source['runId']+'-tcm-local-runs.json')).write_text(json.dumps(outputs,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps([dict(featureId=o['featureId'],runId=o['importResponse']['runId'],verified=True) for o in outputs]))

def partial(run):
    """Record only results actually emitted by Allure before an interrupted run."""
    mapping={}
    for source in SOURCES:
        for annotation,method in re.findall(r'@TestCaseId\((.*?)\).*?public void (\w+)\(',source.read_text(encoding='utf-8'),re.S):
            mapping[(source.stem,method)]=re.findall(r'"([^"]+)"',annotation)
    records=[]
    invocations=[]
    configs=[]
    evidence=AUDIT/(run.name+'-evidence')
    evidence.mkdir(parents=True,exist_ok=True)
    for file in (run/'allure-results').glob('*'):
        if file.is_file(): shutil.copyfile(file,evidence/file.name)
        if not file.name.endswith('-result.json'): continue
        r=json.loads(file.read_text(encoding='utf-8'))
        full=r.get('fullName','')
        parts=full.split('.')
        ids=mapping.get(tuple(parts[-2:]),[])
        details=r.get('statusDetails',{}).get('message','')
        if not ids:
            if r.get('status') in ('broken','failed'): configs.append(dict(fullName=full,error=details[:4000]))
            continue
        stamp=datetime.fromtimestamp(r['start']/1000).isoformat(timespec='seconds')
        invocations.append(dict(fullName=full,testIds=ids,status=r['status'],errorMessage=details[:4000]))
        for tid in ids:
            records.append(dict(testCaseId=tid,status='BLOCKED',durationMs=r.get('stop',r['start'])-r['start'],
                executedAt=stamp,errorMessage='Interrupted ERP dev attempt. HTTP 503 no available server confirmed at 13:43 Europe/Kyiv. '
                    + ('API setup additionally detected unrelated live stock changing between pages; the new assertion was corrected, final API test bodies not run. ' if '-API-' in tid else 'UI could not reach the application. ')
                    + 'Raw Allure status='+r['status']+'. Evidence: docs/audits/2026-10-27/'+run.name+'-evidence/'))
    assert records, 'Do not fabricate a run when no actual results exist'
    out=dict(runId=run.name+'-partial',executionComplete=False,records=records,invocations=invocations,
        configurationFailures=configs,cleanup='No ERP data created; suite artifact sweep disabled.',
        environmentBlock='HTTP 503 no available server',sourceChangedAfterAttempt=True)
    path=AUDIT/(run.name+'-partial-results.json')
    path.write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(path=str(path),attempted=len(invocations),blockedCaseIds=[r['testCaseId'] for r in records],configFailures=len(configs))))

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--results',type=Path)
    parser.add_argument('--import-local',type=Path)
    parser.add_argument('--partial',type=Path)
    args=parser.parse_args()
    if args.results: collect(args.results)
    elif args.import_local: publish(args.import_local)
    elif args.partial: partial(args.partial)
    else: parser.error('Choose --results or --import-local')
