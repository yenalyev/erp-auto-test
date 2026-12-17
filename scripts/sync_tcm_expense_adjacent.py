"""Publish the actual adjacent МШП regression using canonical existing case definitions."""
import json
import argparse
from collections import defaultdict
from datetime import datetime, timezone, timedelta
from pathlib import Path
from sync_tcm_expense_write_off import AUDIT, client
from sync_tcm_low_value_write_off import payload as parent_payload
from sync_tcm_mshp_form import payload as form_payload

def main():
    p=argparse.ArgumentParser();p.add_argument('--label',choices=['stage','prod'],default='stage');args=p.parse_args()
    c=client(args.label);prefix='/api/ai/projects/1';run=Path('target/expense-write-off-06-mshp')
    grouped=defaultdict(list)
    for path in (run/'allure-results').glob('*-result.json'):
        d=json.loads(path.read_text(encoding='utf-8'))
        for label in d.get('labels',[]):
            if label['name']=='testCaseId':grouped[label['value']].append(d)
    assert len(grouped)==16 and all(x['status']=='passed' for values in grouped.values() for x in values)
    parent=parent_payload();form=form_payload(AUDIT)
    scopes=[('REQ-MSHP',parent['criteria'],parent['cases'],None),
            ('REQ-MSHP-FORM',form['acceptanceCriteria'],form['cases'],form['feature'])]
    verified=[]
    for fid,criteria,cases,feature_body in scopes:
        fp=prefix+'/features/'+fid;before=c.get_optional(fp)
        (AUDIT/(fid+'-adjacent-'+args.label+'-before.json')).write_text(json.dumps(before,ensure_ascii=False,indent=2),encoding='utf-8')
        if before is None:
            assert feature_body is not None;c.request('POST',prefix+'/features',feature_body)
        f=c.request('GET',fp);acs={x['acId']:x for x in f['acceptanceCriteria']}
        selected=[x for x in cases if x['testId'] in grouped]
        needed={x['acKey'] for x in selected}
        for ac in criteria:
            if ac['acKey'] in needed and ac['acKey'] not in acs:
                c.request('POST',prefix+'/acceptance-criteria',dict(ac,featureId=fid))
        f=c.request('GET',fp);acs={x['acId']:x for x in f['acceptanceCriteria']}
        for case in selected:
            cp=prefix+'/test-cases/'+case['testId'];old=c.get_optional(cp)
            assert old is None or old['featureId']==fid
            body=dict(case,acceptanceCriterionId=acs[case['acKey']]['id'])
            c.request('PUT' if old else 'POST',cp if old else prefix+'/test-cases',body)
            saved=c.request('GET',cp)
            for key in ['title','expectedResult','apiAutomationIds','uiAutomationIds']:assert saved[key]==body[key]
            assert saved['featureId']==fid and saved['acId']==case['acKey']
        results=[]
        for case in selected:
            values=grouped[case['testId']]
            results.append(dict(testCaseId=case['testId'],status='PASS',durationMs=sum(x['stop']-x['start'] for x in values),
                                executedAt=datetime.fromtimestamp(min(x['start'] for x in values)/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat()))
        body=dict(projectId=1,featureId=f['id'],remoteRunId=run.name+'-'+fid,environment='dev',suite='low-value-write-off-form',runName='Суміжна регресія списання витрат — '+fid,results=results)
        imported=c.request('POST',prefix+'/test-runs/import',body)
        saved=c.request('GET',prefix+'/test-runs/'+str(imported['runId']))
        assert {x['automationTestId']:x['status'] for x in saved['items']}=={x['testCaseId']:x['status'] for x in results}
        assert saved['environment']=='dev'
        verified.append(dict(featureId=fid,featureDbId=f['id'],cases=len(selected),run=saved))
    (AUDIT/(args.label+'-adjacent-sync.json')).write_text(json.dumps(verified,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps([dict(feature=x['featureId'],cases=x['cases'],runId=x['run']['id']) for x in verified]))

if __name__=='__main__':main()
