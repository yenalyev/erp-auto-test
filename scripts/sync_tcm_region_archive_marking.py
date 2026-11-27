"""Sync agreed archive marking contract and verified automated results at explicit TCM endpoints."""
import argparse
import json
from pathlib import Path
import re
import shutil
import urllib.parse
import xml.etree.ElementTree as ET

import sync_tcm_location_region_archive as common

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-24/region-archive-marking-r1'
FEATURE = 'REQ-REGION-ARCHIVE-MARKING'
PREFIX = '/api/ai/projects/1'


def save(name, data):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n'
        + json.dumps(data, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def desired():
    doc = (ROOT / 'docs/REQ-REGION-ARCHIVE-MARKING.md').read_text(encoding='utf-8')
    source = ROOT / 'src/test/java/com/erp/tests/ui/StorageRegionArchiveMarkingUiTest.java'
    code = source.read_text(encoding='utf-8') if source.exists() else ''
    cases = []
    for test_id, acs, method, detail in re.findall(
            r'^- \*\*(TC-RAM-UI-\d+) \[([^\]]+)\]:\*\* `(\w+)` — (.+)$', doc, re.M):
        automated = f'@TestCaseId("{test_id}")' in code and f'void {method}(' in code
        cases.append(dict(testId=test_id, featureId=FEATURE, acKey=acs.split(',')[0],
            title=detail.split(';')[0][:200], description=f'StorageRegionArchiveMarkingUiTest#{method}; AC={acs}; suite=region-archive-marking.\n{detail}',
            preconditions='ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.',
            testData='Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.',
            steps=[dict(stepOrder=1, actionText=detail, expectedText=detail)], expectedResult=detail,
            status='ACTIVE', priority='HIGH', severity='MAJOR', testType='UI',
            tags='regions,archive,marking,dev', automation=automated,
            uiAutomationIds=[test_id] if automated else [], apiAutomationIds=[]))
    criteria = [dict(featureId=FEATURE, acKey=key, text=text) for key, text in
                re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', doc, re.M)]
    assert len(cases) == 5 and len(criteria) == 5
    return dict(feature=dict(featureId=FEATURE, parentFeatureId='REQ-REGION-001', module='STR',
        title='Регіони — позначення архівних локацій і ресурсів', priority='HIGH',
        description='Архівний стан у складі регіону, активні контролі та регресія фільтрів і вилучення.',
        documentation=doc), criteria=criteria, cases=cases)


def sync(client):
    # Read existing relevant scope before any mutation. The exact feature and case IDs remain stable.
    parent = client.request('GET', PREFIX+'/features/REQ-REGION-001')
    related = client.request('GET', PREFIX+'/test-cases?'+urllib.parse.urlencode(dict(q='архів', limit=300)))
    save(('stage' if '18100' in client.base_url else 'prod')+'-search', dict(parent=parent, archiveCases=related))
    data = desired()
    # Reuse the verified read/merge/readback implementation with the current feature identity.
    old_feature = common.FEATURE
    common.FEATURE = FEATURE
    try:
        # common.sync assumes automation=true after implementation, so preparation is explicit below.
        path = PREFIX+'/features/'+FEATURE
        old = client.get_optional(path)
        client.request('PUT' if old else 'POST', path if old else PREFIX+'/features', data['feature'])
        feature = client.request('GET', path)
        for ac in data['criteria']:
            prior = next((a for a in feature['acceptanceCriteria'] if a['acId']==ac['acKey']), None)
            client.request('PUT' if prior else 'POST', PREFIX+f"/acceptance-criteria/{prior['id']}" if prior else PREFIX+'/acceptance-criteria', ac)
        feature = client.request('GET', path)
        ac_ids = {a['acId']:a['id'] for a in feature['acceptanceCriteria']}
        saved = []
        for case in data['cases']:
            cp = PREFIX+'/test-cases/'+case['testId']
            old = client.get_optional(cp)
            body = dict(case, acceptanceCriterionId=ac_ids[case['acKey']])
            client.request('PUT' if old else 'POST', cp if old else PREFIX+'/test-cases', body)
            readback = client.request('GET', cp)
            for key in ['title','description','expectedResult','automation','uiAutomationIds']:
                assert readback[key] == body[key], (case['testId'], key)
            assert readback['featureId']==FEATURE and readback['acId']==case['acKey']
            saved.append(readback)
        feature = client.request('GET', path)
        assert feature['documentation']==data['feature']['documentation']
        assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}=={a['acKey']:a['text'] for a in data['criteria']}
        return dict(endpoint=client.base_url, feature=feature, cases=saved, verified=True)
    finally:
        common.FEATURE = old_feature


def collect(run_dir):
    xml = ET.parse(run_dir/'surefire-reports/testng-results.xml').getroot()
    results, instances = [], []
    configs = [dict(name=n.get('name'),status=n.get('status'),error=n.findtext('exception/message'))
               for n in xml.findall('.//test-method') if n.get('is-config')=='true' and n.get('status')!='PASS']
    for case in desired()['cases']:
        method = re.search(r'#(\w+);', case['description']).group(1)
        nodes = [n for n in xml.findall('.//test-method') if n.get('name')==method and n.get('is-config')!='true']
        if not nodes: continue
        statuses = [n.get('status') for n in nodes]
        status = 'FAIL' if 'FAIL' in statuses else 'SKIPPED' if 'SKIP' in statuses else 'PASS'
        errors = '\n'.join(n.findtext('exception/message') or '' for n in nodes if n.get('status')!='PASS')
        results.append(dict(testCaseId=case['testId'],status=status,
            durationMs=sum(int(n.get('duration-ms','0')) for n in nodes),
            executedAt=nodes[0].get('started-at')[:19],errorMessage=errors[:7000] or None))
        instances.extend(dict(testId=case['testId'],method=method,status=n.get('status'),
            parameters=[p.findtext('value') for p in n.findall('./params/param')],
            error=n.findtext('exception/message')) for n in nodes)
    assert results, 'No actual execution'
    return dict(remoteRunId=run_dir.name,environment='dev',suite='region-archive-marking',
                runName='Архівні записи регіонів — dev — '+run_dir.name,results=results), instances, configs


def main():
    global AUDIT
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit-dir', type=Path, help='Separate evidence directory; preserve earlier executions')
    parser.add_argument('--prepare-only', action='store_true', help='Save payload/evidence locally without TCM requests')
    parser.add_argument('--sync', action='store_true')
    parser.add_argument('--run-dir', type=Path)
    parser.add_argument('--tcm', choices=['all', 'stage', 'prod'], default='all')
    args = parser.parse_args()
    if args.audit_dir:
        AUDIT = args.audit_dir
    clients = [(label, client) for label, client in common.clients() if args.tcm in ('all', label)]
    if args.prepare_only:
        save('tcm-pending-contract', desired())
    if args.sync:
        if args.prepare_only:
            parser.error('--sync and --prepare-only cannot be combined')
        for label, client in clients:
            try:
                result = sync(client)
                save(label+'-contract-readback', result)
                print(label, 'contract verified', result['feature']['id'], len(result['cases']))
            except Exception as exc:
                save(label+'-sync-blocked', dict(endpoint=client.base_url,error=str(exc)))
                print(label, 'blocked', str(exc)[:180])
    if args.run_dir:
        payload, instances, configs = collect(args.run_dir)
        save(args.run_dir.name+'-results', dict(payload=payload,instances=instances,configurationFailures=configs))
        evidence = AUDIT/args.run_dir.name
        evidence.mkdir(parents=True,exist_ok=True)
        shutil.copy2(args.run_dir/'surefire-reports/testng-results.xml',evidence/'testng-results.xml')
        # Persist screenshots and selected semantic evidence, excluding HTTP requests/cookies.
        for p in (args.run_dir/'allure-results').glob('*.png'):
            shutil.copy2(p,evidence/p.name)
        evidence_index = []
        for p in list((args.run_dir/'allure-results').glob('*-result.json')) + list((args.run_dir/'allure-results').glob('*-container.json')):
            result = json.loads(p.read_text(encoding='utf-8'))
            def walk(node):
                for a in node.get('attachments',[]):
                    if a.get('type') == 'image/png':
                        evidence_index.append(f"- {a['name']}: [{a['source']}]({args.run_dir.name}/{a['source']})")
                    if a['name'].startswith(('RAM ', 'Cleanup verified IDs')):
                        src=args.run_dir/'allure-results'/a['source']
                        target=evidence/(src.stem+'.md')
                        target.write_text('# '+a['name']+'\n\n```text\n'+src.read_text(encoding='utf-8')+'\n```\n',encoding='utf-8')
                        evidence_index.append(f"- {a['name']}: [{target.name}]({args.run_dir.name}/{target.name})")
                for s in node.get('steps',[]): walk(s)
                for s in node.get('befores',[]) + node.get('afters',[]): walk(s)
            walk(result)
        (AUDIT/(args.run_dir.name+'-evidence.md')).write_text('# Докази '+args.run_dir.name+'\n\n'
            +'\n'.join(evidence_index)+'\n',encoding='utf-8')
        for label, client in clients:
            if args.prepare_only:
                save(args.run_dir.name+'-'+label+'-run-pending', dict(endpoint=client.base_url, payload=payload,
                    reason='Publication pending explicit approval after automatic permission review rejection.'))
                print(label, 'run payload prepared; no TCM request sent')
                continue
            try:
                if label == 'prod' and (AUDIT/'prod-sync-blocked.md').exists() and not (AUDIT/'prod-contract-readback.md').exists():
                    save(args.run_dir.name+'-prod-run-blocked',dict(endpoint=client.base_url,
                        error='Contract sync blocked by confirmed DNS failure; no repeated unchanged request.',payload=payload))
                    print(label,'run pending: contract sync DNS failure')
                    continue
                result = common.publish(client,payload,FEATURE)
                save(args.run_dir.name+'-'+label+'-run-verified',result)
                print(label,'run verified',result['run']['id'])
            except Exception as exc:
                save(args.run_dir.name+'-'+label+'-run-blocked',dict(endpoint=client.base_url,error=str(exc),payload=payload))
                print(label,'run blocked',str(exc)[:180])


if __name__ == '__main__': main()
