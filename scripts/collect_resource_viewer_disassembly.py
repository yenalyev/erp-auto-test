"""Preserve actual TestNG/Allure evidence and optionally publish this exact attempt to both TCMs."""
import argparse
import concurrent.futures
from datetime import datetime
import json
from pathlib import Path
import shutil
import tomllib
import xml.etree.ElementTree as ET
from sync_tcm_resource_viewer_disassembly import SPECS, FEATURE, AUDIT
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_mshp_excel import import_run

ROOT = Path(__file__).resolve().parents[1]

def collect(attempt):
    run = ROOT / 'target' / ('rvw-dis-' + attempt)
    out = AUDIT / attempt
    out.mkdir(parents=True, exist_ok=True)
    xml = ET.parse(run / 'surefire-reports/testng-results.xml').getroot()
    shutil.copy2(run / 'surefire-reports/testng-results.xml', out / 'testng-results.xml')
    mapping = {s[3]: 'TC-RVW-DIS-' + s[0] for s in SPECS}
    configs = [(m.get('name'), m.get('status')) for m in xml.findall('.//test-method') if m.get('is-config') == 'true']
    failures = [x for x in configs if x[1] != 'PASS']
    results = []
    for m in xml.findall('.//test-method'):
        if m.get('is-config') == 'true' or m.get('name') not in mapping:
            continue
        stamp = m.get('started-at')
        when = (datetime.fromisoformat(stamp.split(' ')[0]).isoformat(timespec='seconds') if ' EET' in stamp
                else datetime.fromisoformat(stamp.replace('Z', '+00:00')).astimezone().replace(tzinfo=None).isoformat(timespec='seconds'))
        results.append(dict(testCaseId=mapping[m.get('name')], status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[m.get('status')],
            durationMs=int(m.get('duration-ms')), executedAt=when, errorMessage=(m.findtext('exception/message') or '').strip() or None))
    summary = dict(testng=xml.attrib, configurationFailures=failures, cleanup=[x for x in configs if x[0]=='cleanupDisassembly'], results=results)
    (out / 'results.md').write_text('# Actual results — '+attempt+'\n\n```json\n'+json.dumps(summary,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    allure = run / 'allure-results'
    evidence = ['# Allure evidence — '+attempt, '']
    def walk(node):
        for a in node.get('attachments',[]):
            name = a.get('name',''); source = allure / a['source']
            if a.get('type')=='image/png' or source.suffix=='.xlsx':
                shutil.copy2(source,out / source.name)
                evidence.extend([name, '', ('![](' if source.suffix=='.png' else '[Workbook](')+source.name+')', ''])
            elif name in ('Owned resource tracking IDs','Archived owned location','Ancestry response','Reassembly saved disassembly'):
                evidence.extend([name,'','```text',source.read_text(encoding='utf-8'),'```',''])
        for key in ('steps','befores','afters'):
            for child in node.get(key,[]): walk(child)
    for f in sorted(allure.glob('*.json')):
        node = json.loads(f.read_text(encoding='utf-8'))
        if f.name.endswith('-result.json'): evidence.extend(['## '+node['name'],'',node['status'],''])
        walk(node)
    (out / 'evidence.md').write_text('\n'.join(evidence),encoding='utf-8')
    return dict(remoteRunId='rvw-dis-dev-20261218-'+attempt,runName='Resource Viewer disassembly '+attempt+(' — cleanup config FAIL (see audit)' if failures else ''),
        environment='dev',suite='resource-viewer-disassembly',buildName='Forgejo develop 41461522 / b90c0cc0',results=results)

def publish(item, body, attempt):
    name, base = item
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient(base,config['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    feature = client.request('GET','/api/ai/projects/1/features/'+FEATURE)
    payload = dict(body,featureId=feature['id'])
    if name == 'tcm-ai':
        saved = import_run(client,payload)['readback']
    else:
        response = client.request('POST','/api/ai/projects/1/test-runs/import',payload)
        assert response['matched']==len(body['results']) and not response['unmatched'] and not response['outOfScope']
        saved = client.request('GET','/api/ai/projects/1/test-runs/'+str(response['runId']))
    assert saved['environment']=='dev'
    assert {x['testId']:x['status'] for x in saved['items']}=={x['testCaseId']:x['status'] for x in body['results']}
    path = AUDIT / attempt / (name+'-run.md')
    path.write_text('# TCM run readback — '+base+'\n\n```json\n'+json.dumps(saved,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(base=base,runId=saved['id'],results=len(saved['items'])),ensure_ascii=False),flush=True)

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--attempt',required=True)
    parser.add_argument('--publish',action='store_true')
    args = parser.parse_args()
    body = collect(args.attempt)
    print(json.dumps(body,ensure_ascii=False),flush=True)
    if args.publish:
        with concurrent.futures.ThreadPoolExecutor() as pool:
            list(pool.map(lambda item: publish(item,body,args.attempt),[('tcm-ai','http://localhost:18100'),('tcm-ai-prod','http://tcm.local')]))
