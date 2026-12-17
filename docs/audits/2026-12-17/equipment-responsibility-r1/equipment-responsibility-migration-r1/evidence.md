# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-migration-r1",
  "environment": "disposable PostgreSQL / no ERP access",
  "summary": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
    "failed": "0",
    "skipped": "0"
  },
  "results": [
    {
      "name": "responsibleMigrationPreservesLegacyTemporaryUse",
      "status": "PASS",
      "duration-ms": "8846",
      "started-at": "2026-12-17T13:23:16 EET",
      "finished-at": "2026-12-17T13:23:25 EET"
    }
  ],
  "configurationFailures": [],
  "cleanup": [],
  "evidence": [
    {
      "name": "Migration source",
      "content": "backend=C:\\Users\\gigam\\IdeaProjects\\tk; revision=ce3be478a26e9ed2bab044d93a2235bd7d3aa00c"
    },
    {
      "name": "test-equipment-responsibility-migration.ps1 output",
      "content": "CREATE TABLE\nCREATE TABLE\nCREATE TABLE\nINSERT 0 2\nINSERT 0 2\nINSERT 0 1\nSELECT 2\nSELECT 1\nSELECT 2\nBEGIN\nALTER TABLE\nCREATE INDEX\nCOMMIT\nDO\nBEGIN\nNOTICE:  column \"responsible_person_id\" of relation \"equipment\" already exists, skipping\nALTER TABLE\nCREATE INDEX\nNOTICE:  relation \"equipment_responsible_person_idx\" already exists, skipping\nCOMMIT\nDO\nDO\nUPDATE 1\nDO\nUPDATE 1\n                                            ?column?                                             \n-------------------------------------------------------------------------------------------------\n TC-EQU-RESP-MIG-001 PASS: V268 twice preserves legacy temporary use and independent nullable FK\n(1 row)\n\nDO\n"
    }
  ]
}
```
