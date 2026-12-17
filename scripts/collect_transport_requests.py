"""Preserve actual TestNG/configuration statuses and screenshot evidence as Markdown."""
import argparse
import json
import re
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_transport_requests import SPECS
from pathlib import Path

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/transport-requests-r1'

def collect(run):
    directory=ROOT/'target'/run
    tree=ET.parse(directory/'surefire-reports/testng-results.xml').getroot()
    results=[];configs=[]
    for item in tree.findall('.//test-method'):
        row=dict(method=item.get('name'),status=item.get('status'),durationMs=int(item.get('duration-ms','0')),
                 error=(item.findtext('exception/message') or '').strip())
        if item.get('is-config')=='true':
            if row['status']!='PASS' or 'Transport' in row['method'] or 'cleanup' in row['method'].lower() or 'Teardown' in row['method']:configs.append(row)
        else:results.append(row)
    screenshots=[];business_evidence=[]
    allure=[]
    names={method:'TC-TR-'+suffix for suffix,ac,method,title in SPECS}
    for path in (directory/'allure-results').glob('*-result.json'):
        result=json.loads(path.read_text(encoding='utf-8'))
        match=re.search(r'TC-TR-(?:API|UI)-\d+',result.get('name',''))
        case=match.group() if match else names.get(result.get('name'))
        if not case:continue
        def visit(node):
            for attachment in node.get('attachments',[]):
                name=attachment.get('name','')
                if attachment.get('type')=='text/plain' and (name.startswith('LOGISTICS_CREATE HTTP') or name.startswith('Compatible create HTTP') or name.startswith('Concurrent create persisted') or name=='Concurrent HTTP intervals' or (case=='TC-TR-API-005' and name.startswith('LOGISTICS_GET HTTP'))):
                    business_evidence.append(dict(case=case,name=name,content=(directory/'allure-results'/attachment['source']).read_text(encoding='utf-8')))
                if attachment.get('type')=='image/png':
                    target=AUDIT/run/attachment['source'];target.parent.mkdir(parents=True,exist_ok=True)
                    shutil.copy2(directory/'allure-results'/attachment['source'],target)
                    screenshots.append(dict(case=case,label=attachment['name'],path=run+'/'+target.name))
            for step in node.get('steps',[]):visit(step)
        visit(result)
        allure.append(dict(case=case,status=result.get('status'),message=result.get('statusDetails',{}).get('message','')))
    cleanup=[];fixtures=[]
    def configuration(node):
        for attachment in node.get('attachments',[]):
            name=attachment.get('name','')
            if name.startswith('Cleanup ') or name=='Fixture identifiers':
                content=(directory/'allure-results'/attachment['source']).read_text(encoding='utf-8')
                (fixtures if name=='Fixture identifiers' else cleanup).append(dict(name=name,content=content))
        for step in node.get('steps',[]):configuration(step)
    for path in (directory/'allure-results').glob('*-container.json'):
        container=json.loads(path.read_text(encoding='utf-8'))
        for node in container.get('afters',[])+container.get('befores',[]):configuration(node)
    record=dict(run=run,summary=tree.attrib,tests=results,configuration=configs,allure=allure,fixtures=fixtures,businessEvidence=business_evidence,cleanupReadback=cleanup,screenshots=screenshots)
    lines=['# '+run+' — фактичні результати','', '```json',json.dumps(record,ensure_ascii=False,indent=2),'```','', '## Скриншоти','']
    for shot in screenshots:lines.append('- '+shot['case']+' — ['+shot['label']+']('+shot['path']+')')
    (AUDIT/(run+'-evidence.md')).write_text('\n'.join(lines)+'\n',encoding='utf-8')
    print(run,tree.attrib)
    print('Configuration failures:',[(c['method'],c['status']) for c in configs if c['status']!='PASS'])
    print('Cleanup:',[(c['method'],c['status']) for c in configs if 'cleanupTransport' in c['method']])
    print('Failures:',[(c['method'],c['error'][:1000]) for c in results if c['status']=='FAIL'])

def recovery_manifest(run):
    manifests=[]
    for path in (ROOT/'target'/run/'allure-results').glob('*-attachment.txt'):
        content=path.read_text(encoding='utf-8')
        marker=re.search(r'marker=(transport-[\w-]+)',content)
        locations=re.search(r'locations=\[([\d, ]+)\]',content)
        resource=re.search(r'resource=(\d+)',content)
        if marker and locations and resource:
            manifests.append(dict(marker=marker.group(1),locations=[int(x) for x in locations.group(1).split(',')],resource=int(resource.group(1))))
    assert manifests
    path=AUDIT/(run+'-recovery-manifest.md')
    path.write_text('# Recovery manifest from this agent execution\n\nSource: target/'+run+'/allure-results; exact fixture identifiers emitted before the crash.\n\n```json\n'+json.dumps(dict(run=run,manifests=manifests),indent=2)+'\n```\n',encoding='utf-8')
    print(path)

def traceability(runs):
    def read(path):return json.loads(path.read_text(encoding='utf-8').split('```json\n',1)[1].rsplit('```',1)[0])
    latest={}
    for run in runs:
        for row in read(AUDIT/(run+'-evidence.md'))['tests']:latest[row['method']]=dict(row,run=run)
    environments={}
    for env in ['production','stage']:
        path=AUDIT/(env+'-final-readback.md')
        if not path.exists():path=AUDIT/(env+'-contract-readback.md')
        data=read(path);environments[env]={c['testId']:c for c in data['cases']}
    lines=['# AC → TC → автотест → фактичний результат','',
           'Останній фактичний результат кожного кейсу береться з окремих прогонів; нового штучного сукупного прогону не створювали. Повна відповідність усім деталям AC не випливає з PASS одного тесту. Вторинні зв’язки AC наведено у report.md.','',
           '| TC | Основний AC | Метод | Результат / доказ | Production TCM | Stage TCM |','|---|---|---|---|---|---|']
    for suffix,ac,method,title in SPECS:
        tid='TC-TR-'+suffix;row=latest[method]
        links=[]
        for env,base in [('production','http://tcm.local'),('stage','http://localhost:18100')]:links.append('[кейс]('+base+'/test-cases/'+str(environments[env][tid]['id'])+')')
        lines.append('| '+tid+' | '+ac+' | `'+method+'` | ['+row['status']+']('+row['run']+'-evidence.md) | '+' | '.join(links)+' |')
    (AUDIT/'traceability.md').write_text('\n'.join(lines)+'\n',encoding='utf-8')
    print('Traceability:',len(latest),'methods')

if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('runs',nargs='+');parser.add_argument('--traceability',action='store_true');args=parser.parse_args()
    if args.traceability:traceability(args.runs);raise SystemExit(0)
    for run in args.runs:
        if (ROOT/'target'/run/'surefire-reports/testng-results.xml').exists():collect(run)
        else:recovery_manifest(run)
