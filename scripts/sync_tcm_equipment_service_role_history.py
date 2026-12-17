"""Classify historical setup errors or changed requirements without rewriting execution facts."""
import argparse
import json
import tomllib
from pathlib import Path
import sync_tcm_equipment_service_requests as core
from sync_tcm_relocation_batch_accounting import TcmClient

def read(path):
    return json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])

if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('--environment',choices=['production','stage'],required=True);modes=parser.add_mutually_exclusive_group();modes.add_argument('--contract-change',action='store_true');modes.add_argument('--dashboard-change',action='store_true');modes.add_argument('--reason-change',action='store_true');modes.add_argument('--cancellation-change',action='store_true');modes.add_argument('--category-change',action='store_true');args=parser.parse_args()
    config=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    key,url=('tcm-ai-prod','http://tcm.local') if args.environment=='production' else ('tcm-ai','http://localhost:18100')
    client=TcmClient(url,config['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
    core.AUDIT=core.ROOT/'docs/audits/2026-12-16/equipment-service-requests-role-retest-r1'
    feature=client.request('GET',core.BASE+'/features/'+core.FEATURE)
    entries=[
        ('equipment-service-requests-r1','r2','TC-EQU-SREQ-API-011',
         'Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: A не мала equipment.service.manage на фізичній локації. Цей 400 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.'),
        ('equipment-service-requests-completion-r1','completion-r1','TC-EQU-SREQ-API-020',
         'Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: equipment.update видано на службу A замість фізичної локації майна. Цей 403 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.')]
    if args.contract_change:
        core.AUDIT=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-superseded-r1'
        entries=[
            ('equipment-service-requests-r1','r5','TC-EQU-SREQ-API-014',
             'ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв SUPERSEDED замість REJECTED, але вимагає reason «Прийнято службою <назва служби>». Статус SUPERSEDED більше не є дефектом; актуальна reason перевіряється окремо у equipment-service-requests-dev-20261217-contract-r1.'),
            ('equipment-service-requests-r1','r6','TC-EQU-SREQ-UI-007',
             'ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв напис «Видано» для state=ISSUED. Це більше не продуктовий дефект; незмінність фізичних даних перевіряється у equipment-service-requests-dev-20261217-contract-r1.')]
    if args.dashboard_change:
        core.AUDIT=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-dashboard-r1'
        entries=[
            ('equipment-service-requests-completion-r1','completion-r1','TC-EQU-SREQ-UI-013',
             'ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв агрегований блок «Нові запити на майно: N» з переходом до списку. Окремі картки більше не потрібні; їх відсутність не є дефектом або блокуванням. Новий реальний UI-ретест: equipment-service-requests-dev-20261217-dashboard-r1.')]
    if args.reason_change:
        core.AUDIT=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-rejection-r1'
        entries=[
            ('equipment-service-requests-r1','r2','TC-EQU-SREQ-UI-006',
             'ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв disabled кнопку для порожньої причини без обов’язкового тексту валідації. Відсутність цього тексту більше не є дефектом. Вимога змістовної причини лишається; новий UI/API-ретест: equipment-service-requests-dev-20261217-rejection-r1.')]
    if args.cancellation_change:
        core.AUDIT=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-cancellation-r1'
        entries=[
            ('equipment-service-requests-r1','r5','TC-EQU-SREQ-UI-005',
             'ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв статус «Скасовано» та недоступні рішення без окремого пояснення. Відсутність пояснювального тексту більше не є дефектом. Новий реальний UI/API-ретест: equipment-service-requests-dev-20261217-cancellation-r1.')]
    if args.category_change:
        core.AUDIT=core.ROOT/'docs/audits/2026-12-17/equipment-service-requests-marking-r1'
        entries=[
            ('equipment-service-requests-r1','r2','TC-EQU-SREQ-UI-004',
             'ІСТОРИЧНИЙ FAIL ЗА СКАСОВАНИМ КАТЕГОРІЙНИМ ОЧІКУВАННЯМ. 17.12.2026 користувач уточнив: категорії не порівнюються, служба ставить свої. Відсутність профільного попередження не є дефектом. Попередня відмова лишається окремим попередженням; актуальний ретест equipment-service-requests-dev-20261217-marking-r1.')]
    for folder,label,tid,note in entries:
        audit=core.ROOT/'docs/audits/2026-12-16'/folder
        remote='equipment-service-requests-dev-20261216-'+label
        original=next(p for p in read(audit/'run-payloads.md') if p['remoteRunId']==remote)
        receipt=read(audit/(args.environment+'-'+remote+'.md'))
        run_id=receipt['imported']['runId']
        before=client.request('GET',core.BASE+'/test-runs/'+str(run_id))
        by_id={i['testId']:i for i in before['items']}
        body={k:v for k,v in original.items() if k!='featureBusinessId'};body['featureId']=feature['id']
        body['results']=[dict(r,errorMessage=by_id[r['testCaseId']]['actualResult']) for r in original['results']]
        assert {i['testId']:i['status'] for i in before['items']}=={i['testCaseId']:i['status'] for i in body['results']}
        target=next(i for i in body['results'] if i['testCaseId']==tid)
        assert target['status']=='FAIL' and target['executedAt']==by_id[tid]['executedAt']
        if not (target['errorMessage'] or '').startswith(note):
            target['errorMessage']=note+'\n\nПервісна фактична помилка:\n'+(target['errorMessage'] or '')
            imported=client.request('POST',core.BASE+'/test-runs/import',body)
            assert imported['runId']==run_id and imported['matched']==len(body['results'])
        after=client.request('GET',core.BASE+'/test-runs/'+str(run_id))
        saved={i['testId']:i for i in after['items']}
        assert saved[tid]['actualResult'].startswith(note)
        assert after['environment']==before['environment']=='dev'
        for case_id,old in by_id.items():
            assert (saved[case_id]['status'],saved[case_id]['executedAt'])==(old['status'],old['executedAt'])
            if case_id!=tid:assert saved[case_id]['actualResult']==old['actualResult']
        core.save(args.environment+'-history-classification-'+tid,dict(endpoint=url,runId=run_id,before=before,after=after,readbackVerified=True))
        print(args.environment,'historical classification annotated; status/time/run preserved',tid,run_id,flush=True)
