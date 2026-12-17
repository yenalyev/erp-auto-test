"""Preserve actual feature/adjacent results plus after-method cleanup evidence."""
import argparse
import json
from pathlib import Path
import collect_supplier_invoice_flow as base

AUDIT=base.ROOT/'docs/audits/2026-12-11/supplier-invoice-fields'

def collect(prefix,run_id,suite):
    base.AUDIT=AUDIT
    base.collect(prefix,run_id,suite,'TC-SIF-')
    source=base.ROOT/'target'/f'{prefix}-allure'
    target=AUDIT/run_id
    fixtures=[]
    results={}
    for path in source.glob('*-result.json'):
        result=json.loads(path.read_text(encoding='utf-8'))
        results[result['uuid']]=result['name']
    def walk(item):
        for attachment in item.get('attachments',[]):
            label=attachment['name']
            if label.startswith(('Cleanup','Supplier flow cleanup','Concurrent document edits')):
                original=source/attachment['source']
                if original.exists():
                    saved=target/(original.stem+'.md')
                    saved.write_text('# '+label+'\n\n```\n'+original.read_text(encoding='utf-8',errors='replace')+'\n```\n',encoding='utf-8')
                    yield f'[{label}]({run_id}/{saved.name})'
        for step in item.get('steps',[]):
            yield from walk(step)
    for path in source.glob('*-result.json'):
        result=json.loads(path.read_text(encoding='utf-8'))
        links=list(walk(result))
        if links:
            fixtures.append(dict(test=result['name'],phase='test evidence',evidence=links))
    for path in source.glob('*-container.json'):
        container=json.loads(path.read_text(encoding='utf-8'))
        names=[results[c] for c in container.get('children',[]) if c in results]
        for phase in ['befores','afters']:
            for fixture in container.get(phase,[]):
                links=list(walk(fixture))
                if links or fixture.get('status') not in ['passed',None]:
                    fixtures.append(dict(tests=names,phase=phase,name=fixture['name'],status=fixture.get('status'),
                        error=fixture.get('statusDetails',{}).get('message'),evidence=links))
    content='# '+run_id+' — cleanup та конкурентні запити\n\n'
    for fixture in fixtures:
        content+='## '+fixture.get('name',fixture.get('test','evidence'))+'\n\n'
        content+='```json\n'+json.dumps(fixture,ensure_ascii=False,indent=2)+'\n```\n\n'
        content+='\n'.join('- '+link for link in fixture['evidence'])+'\n\n'
    (AUDIT/f'{run_id}-cleanup.md').write_text(content,encoding='utf-8')

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('prefix');parser.add_argument('run_id');parser.add_argument('--suite',default='supplier-invoices')
    parser.add_argument('--audit-dir', type=Path, default=AUDIT,
                        help='Evidence directory for this execution; preserves earlier audits.')
    args=parser.parse_args();AUDIT=args.audit_dir.resolve();AUDIT.mkdir(parents=True,exist_ok=True)
    collect(args.prefix,args.run_id,args.suite)
