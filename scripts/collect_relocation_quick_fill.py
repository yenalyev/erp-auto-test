"""Collect executed TestNG/Allure outcomes and selected evidence as Markdown and PNG."""
import argparse
from collections import Counter
import json
from pathlib import Path
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_relocation_quick_fill import AUDIT, save


def main():
    global AUDIT
    parser=argparse.ArgumentParser();parser.add_argument('run_dir',type=Path);parser.add_argument('--audit-dir',type=Path);args=parser.parse_args()
    if args.audit_dir:
        AUDIT=args.audit_dir
        import sync_tcm_relocation_quick_fill as sync
        sync.AUDIT=AUDIT
    run=args.run_dir
    root=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    rows=[];configs=[]
    for n in root.findall('.//test-method'):
        data=dict(method=n.get('name'),status=n.get('status'),durationMs=n.get('duration-ms'),
                  message=(n.findtext('exception/message') or '').strip())
        (configs if n.get('is-config') == 'true' else rows).append(data)
    cleanup=[c for c in configs if c['method']=='cleanupQuickFill']
    data=dict(run=run.name,totals=dict(Counter(r['status'] for r in rows)),tests=rows,
              configurationFailures=[c for c in configs if c['status']!='PASS'],cleanup=cleanup)
    save(run.name+'-testng',data)
    allures=[];evidence=[]
    keep=('Owned quick-fill batches','Owned receipt data','Receipt cleanup verified','Saved quick-fill send','Concurrent client intervals','Concurrent batch GET verification','Concurrent actors')
    def attachments(node):
        for a in node.get('attachments',[]):yield a
        for key in ['steps','befores','afters']:
            for child in node.get(key,[]):yield from attachments(child)
    for p in (run/'allure-results').glob('*.json'):
        item=json.loads(p.read_text(encoding='utf-8'))
        if p.name.endswith('-result.json'):
            allures.append(dict(name=item.get('name'),status=item.get('status'),details=item.get('statusDetails')))
        for a in attachments(item):
            name=a.get('name','');source=a.get('source','');original=run/'allure-results'/source
            if not original.exists():continue
            if a.get('type')=='image/png':
                dest=AUDIT/(run.name+'-'+source);shutil.copy2(original,dest)
                evidence.append(dict(name=name,path=dest.name))
            elif name in keep:
                text=original.read_text(encoding='utf-8')
                dest=AUDIT/(run.name+'-'+source+'.md')
                dest.write_text('# '+name+'\n\n```text\n'+text+'\n```\n',encoding='utf-8')
                evidence.append(dict(name=name,path=dest.name))
    save(run.name+'-allure',dict(results=allures,evidence=evidence))
    print(json.dumps(dict(run=run.name,totals=data['totals'],configurationFailures=data['configurationFailures'],cleanup=cleanup),ensure_ascii=False))

if __name__=='__main__':main()
