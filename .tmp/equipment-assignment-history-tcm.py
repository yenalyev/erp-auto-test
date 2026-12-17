import sys,tomllib,json
from pathlib import Path
sys.path.insert(0,'scripts')
from sync_tcm_relocation_batch_accounting import TcmClient
cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text())
for label,server,url in [('production','tcm-ai-prod','http://tcm.local'),('stage','tcm-ai','http://localhost:18100')]:
 try:
  c=TcmClient(url,cfg['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
  f=c.request('GET','/api/ai/projects/1/features/REQ-EQU-004')
  cases=c.request('GET','/api/ai/projects/1/test-cases?featureId=REQ-EQU-004&limit=100')
  p=Path('docs/audits/2026-12-16/equipment-assignment-history-r1')
  (p/(label+'-before.md')).write_text('```json\n'+json.dumps(dict(feature=f,cases=cases),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
  print(label,json.dumps(dict(id=f['id'],criteria=f.get('acceptanceCriteria'),cases=cases),ensure_ascii=False))
 except Exception as e: print(label,type(e).__name__,str(e)[:500])
