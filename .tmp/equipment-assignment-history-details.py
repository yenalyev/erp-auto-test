import json,sys,tomllib
from pathlib import Path
sys.path.insert(0,'scripts')
from sync_tcm_relocation_batch_accounting import TcmClient
cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text())
p=Path('docs/audits/2026-12-16/equipment-assignment-history-r1')
for label,key,url in [('production','tcm-ai-prod','http://tcm.local'),('stage','tcm-ai','http://localhost:18100')]:
 c=TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
 f=c.request('GET','/api/ai/projects/1/features/REQ-OPER-HIST')
 ac=next(a for a in f['acceptanceCriteria'] if a['acId']=='AC-21')
 cases={i:c.request('GET','/api/ai/projects/1/test-cases/'+i) for i in ['TC-EQ-AH-API-001','TC-EQ-AH-API-002','TC-EQ-AH-UI-001','TC-EQ-AH-UI-002','TC-EQ-AH-MIG-001']}
 (p/(label+'-cases-before.md')).write_text('```json\n'+json.dumps(dict(operationsCriterion=ac,cases=cases),ensure_ascii=False,indent=2)+'\n```',encoding='utf-8')
 print(label,'AC21=',ac['id'],'case ids=',[(x,y['id'],y['automation']) for x,y in cases.items()])
