"""Run the maintained resource export suite on one disposable, instrumented dev DB copy."""
import argparse
import json
from pathlib import Path
import re
import shutil
import subprocess
import sys
import uuid

import run_local_parallel as pilot
from analyze_resource_export_duplicates import fenced_json, read_workbook

ROOT = Path(__file__).resolve().parents[1]
BACKEND = 'c81ebdd93f574d3ef46a4e7b40e164648de0fa8d'
FRONTEND = 'edca5f01d3c5f39cca6722cb7b4ddf1ddb938681'


def markdown(path, title, value):
    path.write_text('# '+title+'\n\n```json\n'+json.dumps(value, ensure_ascii=False, indent=2)+'\n```\n', encoding='utf-8')


def plan_evidence(log):
    text = log.read_text(encoding='utf-8', errors='replace')
    decoder, groups = json.JSONDecoder(), {}
    for match in re.finditer(r'\[(\d+)\]\s+(\d+/\d+)\s+LOG:\s+duration:.*?plan:\s*\n\s*(?=\{)', text):
        try:
            value, _ = decoder.raw_decode(text[match.end():])
        except json.JSONDecodeError:
            continue
        query = value.get('Query Text', '')
        if not ('from resource r1_0' in query and 'order by r1_0.id' in query
                and 'fetch first' in query and 'offset' in query):
            continue
        plan_text = json.dumps(value.get('Plan', {}))
        key = match.group(1)+':'+match.group(2)
        groups.setdefault(key, []).append(dict(planType='generic' if '$1' in plan_text else 'custom',
            query=query, plan=value.get('Plan'), actualRows=value.get('Plan', {}).get('Actual Rows')))
    exports = [dict(backendPidVirtualTransaction=key, pages=len(pages),
                customPages=sum(p['planType']=='custom' for p in pages),
                genericPages=sum(p['planType']=='generic' for p in pages),
                exportedRows=sum(p['actualRows'] or 0 for p in pages),
                planTypes=[p['planType'] for p in pages], plans=pages)
               for key, pages in groups.items() if len(pages)>9]
    transitions = [e for e in exports if e['customPages'] and e['genericPages']
                   and e['planTypes'][0]=='custom' and e['planTypes'][-1]=='generic']
    return dict(exports=exports, sameTransactionCustomToGenericObserved=bool(transitions),
                transitionTransactions=[e['backendPidVirtualTransaction'] for e in transitions])


class ResourceExportRun(pilot.Run):
    suite_name = 'resource-excel-export'

    def plan_workers(self):
        return [dict(profile='mixed', suites=(self.suite_name,))], None

    def wait(self, description, operation, seconds=180):
        return super().wait(description, operation, seconds=300 if description=='ERP backend' else seconds)

    def verify_database_schema(self, worker):
        super().verify_database_schema(worker)
        baseline=json.loads(self.sql(worker,"SELECT json_build_object('rows',count(*),'uniqueIds',count(DISTINCT id),"
            "'active',count(*) FILTER(WHERE is_active),'archived',count(*) FILTER(WHERE NOT is_active),"
            "'defaultIsolation',current_setting('default_transaction_isolation'),'ids',json_agg(id ORDER BY id)) FROM resource WHERE id>0"))
        markdown(worker['folder']/'restored-resource-baseline.md','Restored resource catalogue before tests',baseline)

    def create(self, worker, service, *options, env=None, command=(), **kwargs):
        if service=='tests':
            env={**(env or {}),'JAVA_TOOL_OPTIONS':'-Xmx1536m -Dsuite.artifact.sweep=false'}
        if service=='postgres':
            command=('postgres', '-c', 'session_preload_libraries=auto_explain',
                '-c', 'auto_explain.log_min_duration=0', '-c', 'auto_explain.log_format=json',
                '-c', 'auto_explain.log_verbose=on', '-c', 'auto_explain.log_analyze=on',
                '-c', 'auto_explain.log_timing=off', '-c', 'log_line_prefix=%m [%p] %v ',
                '-c', 'default_transaction_isolation=repeatable read')
        if service=='backend':
            env={**(env or {}),
                'SPRING_DATASOURCE_URL':'jdbc:postgresql://postgres:5432/tkdb?prepareThreshold=1&ApplicationName=ResourcePaginationAcceptance',
                'SPRING_DATASOURCE_HIKARI_MAXIMUMPOOLSIZE':'2',
                'SPRING_DATASOURCE_HIKARI_MINIMUMIDLE':'1',
                'SPRING_DATASOURCE_HIKARI_TRANSACTIONISOLATION':'TRANSACTION_REPEATABLE_READ',
                'TK_RELOCATIONEVENTS_OUTBOXRELAYCRON':'-'}
        return super().create(worker, service, *options, env=env, command=command, **kwargs)

    def tests(self):
        super().tests()
        worker = self.workers[0]
        folder = worker['folder']
        raw = pilot.docker('exec', worker['containers']['postgres'], 'psql', '-X', '-qAt',
            '-U', 'tk_local', '-d', 'tkdb', '-v', 'ON_ERROR_STOP=1', '-c',
            "BEGIN ISOLATION LEVEL REPEATABLE READ READ ONLY; SELECT json_build_object("
            "'readOnly',current_setting('transaction_read_only'),'isolation',current_setting('transaction_isolation'),"
            "'snapshot',pg_current_snapshot()::text,'ids',json_agg(id ORDER BY id),'rows',count(*),"
            "'uniqueIds',count(DISTINCT id)) FROM resource WHERE id>0; COMMIT;")
        baseline=json.loads(raw)
        markdown(folder/'database-control.md','Isolated DB control after tracked cleanup',baseline)
        ui_result=next(json.loads(p.read_text()) for p in (folder/'allure-results').glob('*-result.json')
            if 'TC-RES-XLS-ID-UI-001' in json.loads(p.read_text()).get('name',''))
        def attachments(node):
            yield from node.get('attachments',[])
            for step in node.get('steps',[]): yield from attachments(step)
        ui_attachment=next(a for a in attachments(ui_result) if a['source'].endswith('.xlsx'))
        ui_file=folder/'allure-results'/ui_attachment['source']
        ids=[rid for _,rid,_ in read_workbook(ui_file)]
        comparison=dict(rows=len(ids), uniqueIds=len(set(ids)), baselineRows=baseline['rows'],
            missingIds=sorted(set(baseline['ids'])-set(ids)), unexpectedIds=sorted(set(ids)-set(baseline['ids'])),
            exactSetEquality=set(ids)==set(baseline['ids']), sameIsolatedDatabase=True)
        markdown(folder/'ui-database-comparison.md','Actual UI XLSX versus isolated database',comparison)
        shutil.copy2(ROOT/'scripts/ResourceExportPaginationProbe.java',folder/'ResourceExportPaginationProbe.java')
        probe_script='''mvn -o -B dependency:build-classpath -Dmdep.outputFile=/artifacts/classpath.txt > /artifacts/probe-classpath.log 2>&1 &&
java -Dresource.probe.isolated=true -Denv=local-parallel -Ddb.url=jdbc:postgresql://postgres:5432/tkdb -Ddb.username=tk_local -cp "target/classes:target/test-classes:$(cat /artifacts/classpath.txt)" /artifacts/ResourceExportPaginationProbe.java /artifacts/database-plan-transition.md --plan-transition "$1" > /artifacts/database-probe.log 2>&1'''
        subprocess.run(['docker','exec',worker['containers']['tests'],'sh','-c',probe_script,'probe',
                        '/artifacts/allure-results/'+ui_attachment['source']],check=True,timeout=300)
        with (folder/'postgres-full.log').open('wb') as output:
            subprocess.run(['docker','logs',worker['containers']['postgres']],stdout=output,stderr=subprocess.STDOUT,check=True)
        plans=plan_evidence(folder/'postgres-full.log')
        markdown(folder/'http-export-plan-transition.md','Actual HTTP export plans in a single Repeatable Read transaction',plans)
        assert comparison['exactSetEquality'] and len(ids)==len(set(ids)), comparison
        assert plans['sameTransactionCustomToGenericObserved'], 'Actual HTTP export custom/generic transition not observed'
        assert baseline['readOnly']=='on' and baseline['isolation']=='repeatable read'
        with (folder/'framework.log').open('wb') as output:
            subprocess.run(['docker','exec',worker['containers']['tests'],'mvn','-o','-B','surefire:test',
                '-Denv=local-parallel','-Dsuite=framework','-Dtcm.enabled=false','-Dgoogle.sheets.enabled=false',
                '-Dallure.results.directory=/artifacts/framework/allure-results',
                '-Dsurefire.reportsDirectory=/artifacts/framework/surefire-reports'],stdout=output,stderr=subprocess.STDOUT,check=True,timeout=300)


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--build-directory',type=Path,required=True)
    parser.add_argument('--output',type=Path,required=True)
    parser.add_argument('--run-id',default=str(uuid.uuid4()))
    args=parser.parse_args()
    build=args.build_directory.resolve()
    # Match the exact source bytes extracted from the verified image. Other chats may
    # continue editing the shared checkout while this isolated run is being prepared.
    frozen=build/'framework-source'
    if not frozen.exists():
        frozen.mkdir()
        shutil.copytree(build/'image-src',frozen/'src')
        shutil.copy2(build/'image-pom.xml',frozen/'pom.xml')
        for name in ('Dockerfile','.dockerignore'): shutil.copy2(ROOT/name,frozen/name)
    pilot.REPOSITORY=frozen
    seed=fenced_json(build/'seed/snapshot.md')
    def image(tag): return pilot.docker('image','inspect','--format','{{.Id}}',tag)
    framework=dict(gitRevision=pilot.subprocess.check_output(['git','rev-parse','HEAD'],text=True).strip(),
        sourceSha256=pilot.framework_fingerprint(), imageId=image('erp-auto-test:resource-pagination-20261215-r1'),
        worktreeChanges=True,sourceSnapshot=str(frozen))
    manifest=dict(aut=dict(backend=dict(commit=BACKEND,imageId=image('erp-local-aut-backend:'+BACKEND)),
        frontend=dict(commit=FRONTEND,imageId=image('erp-local-pilot-ui:'+FRONTEND),buildId=FRONTEND)),
        images=dict(tests=framework['imageId'],postgres=image('postgres:17'),keycloak=image('quay.io/keycloak/keycloak:26.4.7')),
        framework=framework,schemaVersion=int(seed['schemaVersion']),seedSha256=seed['seedSha256'],targetSuite='resource-excel-export')
    manifest_path=build/'manifest.json'
    pilot.write_json(manifest_path,manifest)
    run_args=argparse.Namespace(run_id=args.run_id,workers=1,startup_workers=1,cache_database_seed=False,
        restore_jobs=2,worker_subnet_pool=None,suite='resource-excel-export',dynamic_dispatch=False,keep_workers_on_cancel=False,
        reuse_workers_from=None,manifest=manifest_path,dump=build/'seed/dev.dump',realm=ROOT.parent/'tk/build/local-runtime/tk-realm.json',
        output=args.output.resolve(),logs_root='/var/runner/logs',volume=None,timeout=1800)
    print('Isolated resource export run',args.run_id,flush=True)
    if sys.platform=='win32':
        import ctypes
        ctypes.windll.kernel32.SetThreadExecutionState(0x80000001)
    try:
        return ResourceExportRun(run_args).execute()
    finally:
        if sys.platform=='win32':ctypes.windll.kernel32.SetThreadExecutionState(0x80000000)


if __name__=='__main__':
    raise SystemExit(main())
