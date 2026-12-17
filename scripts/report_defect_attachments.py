"""Archive actual Allure results and prepare a TCM import; never infer unexecuted PASS."""
from __future__ import annotations
import argparse
from collections import Counter
from datetime import datetime
from zoneinfo import ZoneInfo, ZoneInfoNotFoundError
from pathlib import Path
import json
import re
import shutil
import importlib.util
import xml.etree.ElementTree as ET

ROOT=Path(__file__).resolve().parent.parent
BASELINE_AUDIT=ROOT/'docs/audits/2026-12-15/defect-attachments-20261215-01'
AUDIT=ROOT/'docs/audits/2026-12-15/defect-attachments-revised-20261215-02'
try: KYIV=ZoneInfo('Europe/Kyiv')
except ZoneInfoNotFoundError:
    # Windows host is configured for Europe/Kyiv; this exporter handles today's run only.
    KYIV=datetime.now().astimezone().tzinfo

def export(run):
    source=ROOT/'target'/('defect-attachments-'+run)
    destination=AUDIT/run
    evidence=destination/'evidence';evidence.mkdir(parents=True,exist_ok=True)
    results=[]
    for file in sorted((source/'allure').glob('*-result.json')):
        item=json.loads(file.read_text(encoding='utf-8'))
        tid=re.search(r'TC-DEF-(?:ATT-(?:API|UI)|XLSX)-\d+',item['name'])
        if not tid: continue
        results.append(dict(testCaseId=tid.group(),status={'passed':'PASS','failed':'FAIL',
            'broken':'FAIL','skipped':'SKIPPED'}[item['status']],durationMs=item['stop']-item['start'],
            executedAt=datetime.fromtimestamp(item['start']/1000,KYIV).replace(tzinfo=None).isoformat(),
            errorMessage=(item.get('statusDetails',{}).get('message') or '')[:4000] or None))
        def archive(node):
            if isinstance(node,list):
                for sub in node: archive(sub)
            if isinstance(node,dict):
                for attachment in node.get('attachments',[]):
                    old=source/'allure'/attachment['source']
                    if not old.exists(): continue
                    filename=old.name+('.md' if old.suffix=='.txt' else '')
                    shutil.copyfile(old,evidence/filename)
                    attachment['source']=filename
                for key in ['steps','befores','afters']: archive(node.get(key,[]))
        archive(item)
        (evidence/file.name).write_text(json.dumps(item,ensure_ascii=False,indent=2),encoding='utf-8')
    for file in sorted((source/'allure').glob('*-container.json')):
        item=json.loads(file.read_text(encoding='utf-8'));archive(item)
        (evidence/file.name).write_text(json.dumps(item,ensure_ascii=False,indent=2),encoding='utf-8')
    assert results,'No actual feature results found'
    configuration=[]
    xml=source/'surefire/testng-results.xml'
    if xml.exists():
        tree=ET.parse(xml)
        for method in tree.findall('.//test-method'):
            if method.get('is-config')=='true' and method.get('status') in ['FAIL','SKIP']:
                configuration.append(dict(name=method.get('name'),status=method.get('status'),
                    message=''.join(method.find('exception/message').itertext()).strip()
                    if method.find('exception/message') is not None else ''))
        (destination/'testng-results.xml.md').write_text('```xml\n'+xml.read_text(encoding='utf-8')+'\n```\n',encoding='utf-8')
    body=dict(remoteRunId='defect-attachments-dev-20261215-'+run,environment='dev',
        runName='Брак: вкладення — '+run,suite='defect-attachments',results=results)
    (destination/'tcm-results.json').write_text(json.dumps(body,ensure_ascii=False,indent=2),encoding='utf-8')
    (destination/'summary.md').write_text('# Фактичний прогін '+run+'\n\n'+str(dict(Counter(x['status'] for x in results)))
        +'\n\n| TC | Результат | Доказ |\n|---|---|---|\n'
        +'\n'.join('| '+x['testCaseId']+' | '+x['status']+' | `'+x['testCaseId']+'` у evidence, Allure JSON і скріншоти |' for x in results)
        +'\n\n## Configuration failures\n\n'+json.dumps(configuration,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
    print(run,dict(Counter(x['status'] for x in results)),'configuration',len(configuration))
    return body

def index():
    """One row per automation ID; retain the execution that supplied its latest result."""
    latest={}
    for folder in sorted(BASELINE_AUDIT.glob('run-*'))+sorted(AUDIT.glob('run-*')):
        file=folder/'tcm-results.json'
        if file.exists():
            for result in json.loads(file.read_text(encoding='utf-8'))['results']:
                latest[result['testCaseId']]=(folder,result)
    spec=importlib.util.spec_from_file_location('defect_tcm',ROOT/'scripts/sync_tcm_defect_attachments.py')
    module=importlib.util.module_from_spec(spec);spec.loader.exec_module(module)
    metadata={f'TC-DEF-ATT-{layer}-{row[0]}':row for layer,rows in [('API',module.API),('UI',module.UI)] for row in rows}
    lines=['# AC → TC → метод → останній результат → доказ','',
        'Редакція 2: нові виконання змінених очікувань та попередні докази незмінених сценаріїв. Історія не переписана.', '',
        '| AC | TC | Автотест / метод | Результат | Доказ |','|---|---|---|---|---|']
    for tid,meta in sorted(metadata.items()):
        source=ROOT/('src/test/java/com/erp/tests/ui/DefectAttachmentsUiTest.java' if '-UI-' in tid
                    else 'src/test/java/com/erp/tests/functional/defect/DefectAttachmentsApiTest.java')
        code=source.read_text(encoding='utf-8')
        match=re.search(r'@TestCaseId\("'+re.escape(tid)+r'"\).*?public void (\w+)',code,re.S)
        assert match,tid
        line=code[:match.start()].count('\n')+1
        method=match.group(1)
        if tid in latest:
            folder,result=latest[tid];evidence=''
            run=folder.name
            relative=Path(__import__('os').path.relpath(folder,AUDIT)).as_posix()
            for file in (folder/'evidence').glob('*-result.json'):
                item=json.loads(file.read_text(encoding='utf-8'))
                if tid in item['name']:
                    evidence=f'[Allure]({relative}/evidence/{file.name})'
                    pictures=[a for a in item.get('attachments',[]) if a.get('type')=='image/png']
                    if pictures:evidence+=f' · [PNG]({relative}/evidence/{pictures[-1]["source"]})'
                    break
            status=result['status']+' / '+run
        else:status='NOT_RUN';evidence='Виконання відсутнє'
        lines.append(f'| {meta[1]} | {tid} | [{method}]({source.as_posix()}:{line}) | {status} | {evidence} |')
    lines+=['','AC-03 додатково перевіряється у TC-DEF-ATT-UI-02 (основний AC-02): видалення доданих файлів через ×.', '',
        'Останні статуси: '+str(dict(Counter(value['status'] for _,value in latest.values())))+'.','']
    (AUDIT/'testcase-index.md').write_text('\n'.join(lines),encoding='utf-8')
    print('Index:',len(latest),'actual IDs,',len(metadata),'implemented IDs')

if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('run',nargs='?');parser.add_argument('--index',action='store_true')
    args=parser.parse_args()
    if args.run: export(args.run)
    if args.index:index()
