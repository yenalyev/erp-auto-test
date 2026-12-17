"""Read an isolated DB oracle and compare every copied resource's eleven Excel columns."""
import argparse
import json
from pathlib import Path
from analyze_resource_export_duplicates import fenced_json,read_workbook
from run_local_parallel import docker

PROPERTIES=['Тип дії','Тип носія','Завод','Вага, г','Постачальник']


def save(path,title,value):
    path.write_text('# '+title+'\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')


def capture(container,destination):
    if not container.startswith('erp-pilot-') or not container.endswith('-postgres'):
        raise ValueError('Only an explicitly named isolated ERP worker is supported')
    query="""SELECT json_agg(json_build_object('id',r.id,'name',r.name,'unit',u.short_name,
      'category',c.name,'active',r.is_active,'service',r.responsible_unit,
      'properties',(SELECT json_agg(json_build_array(p.name,p.value) ORDER BY p.id)
                    FROM resource_property p WHERE p.resource_id=r.id)) ORDER BY r.id)
      FROM resource r LEFT JOIN measurement_unit u ON u.id=r.unit_id
      LEFT JOIN resource_category c ON c.id=r.category_id WHERE r.id>0"""
    rows=json.loads(docker('exec',container,'psql','-XAt','-U','tk_local','-d','tkdb','-c',query,timeout=60))
    save(destination,'Isolated database resource metadata oracle',dict(rows=rows))
    print('Captured metadata rows:',len(rows))


def compare(oracle,initial,workbooks,destination):
    baseline=set(fenced_json(initial)['ids'])
    expected={r['id']:r for r in fenced_json(oracle)['rows'] if r['id'] in baseline}
    assert set(expected)==baseline
    results=[]
    for workbook in workbooks:
        seen=set();failures=[]
        for excel_row,rid,values in read_workbook(workbook):
            if rid not in expected:continue
            seen.add(rid); row=expected[rid]
            exact=[str(rid),row['name']or'',row['unit']or'',row['category']or'']
            actual=list(values)+['']*max(0,11-len(values))
            # XLSX numeric IDs are serialized as e.g. 1.0. read_workbook has
            # already validated positivity/integrality and parsed the exact ID.
            actual[0]=str(rid)
            if actual[:4]!=exact:failures.append(dict(id=rid,row=excel_row,columns='ID/name/unit/category'))
            for index,name in enumerate(PROPERTIES,4):
                allowed=[v or'' for k,v in row['properties']or[] if k.casefold()==name.casefold()]or['']
                if actual[index]not in allowed:failures.append(dict(id=rid,row=excel_row,column=name))
            status='Активний'if row['active']else'Архівований'
            service={'NONE':'','SZU':'СЗУ'}[row['service']]
            if actual[9:11]!=[status,service]:failures.append(dict(id=rid,row=excel_row,columns='status/service'))
        results.append(dict(file=str(workbook),comparedCopiedResources=len(seen),
            active=sum(bool(r['active'])for r in expected.values()),
            archived=sum(not r['active']for r in expected.values()),mismatches=failures,
            missingCopiedResources=sorted(baseline-seen)))
    save(destination,'Complete metadata comparison for copied active and archived resources',dict(workbooks=results))
    assert all(not r['mismatches']and not r['missingCopiedResources']for r in results),[
        dict(file=r['file'],mismatches=len(r['mismatches']),examples=r['mismatches'][:5],
             missing=len(r['missingCopiedResources']))for r in results]
    print('All eleven columns matched for',len(baseline),'copied resources in',len(results),'workbooks')


if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__)
    p.add_argument('--container');p.add_argument('--oracle',type=Path,required=True)
    p.add_argument('--initial',type=Path);p.add_argument('--workbooks',type=Path,nargs='*')
    p.add_argument('--output',type=Path)
    a=p.parse_args()
    if a.container:capture(a.container,a.oracle)
    else:compare(a.oracle,a.initial,a.workbooks,a.output)
