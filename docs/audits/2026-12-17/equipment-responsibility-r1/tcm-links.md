> Історичний стан до останнього уточнення користувача 17.12.2026. Актуальні вимоги, виключені кейси та результати: [r2](../equipment-responsibility-contract-r2/tcm-links.md).

# TCM: вимоги, кейси й історія прогонів

[Production REQ-EQU-RESP](http://tcm.local/features/236) · [Stage REQ-EQU-RESP](http://localhost:18100/features/166).

Фінальні readback: [production](production-final-readback.md), [stage](stage-final-readback.md); 16 виконуваних кейсів: **10 PASS / 6 FAIL / 0 SKIP**, окремо 4 DRAFT без автоматизації.

| TC | Статус активу | Production | Stage |
|---|---|---|---|
| TC-EQU-RESP-API-001 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2972) | [кейс](http://localhost:18100/test-cases/1906) |
| TC-EQU-RESP-API-002 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2973) | [кейс](http://localhost:18100/test-cases/1907) |
| TC-EQU-RESP-API-003 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2974) | [кейс](http://localhost:18100/test-cases/1908) |
| TC-EQU-RESP-API-004 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2975) | [кейс](http://localhost:18100/test-cases/1909) |
| TC-EQU-RESP-API-005 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2976) | [кейс](http://localhost:18100/test-cases/1910) |
| TC-EQU-RESP-API-006 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2977) | [кейс](http://localhost:18100/test-cases/1911) |
| TC-EQU-RESP-API-007 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2978) | [кейс](http://localhost:18100/test-cases/1912) |
| TC-EQU-RESP-API-008 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2979) | [кейс](http://localhost:18100/test-cases/1913) |
| TC-EQU-RESP-API-009 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/3006) | [кейс](http://localhost:18100/test-cases/1940) |
| TC-EQU-RESP-API-010 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/3007) | [кейс](http://localhost:18100/test-cases/1941) |
| TC-EQU-RESP-API-011 | DRAFT / automation=False | [кейс](http://tcm.local/test-cases/3011) | [кейс](http://localhost:18100/test-cases/1945) |
| TC-EQU-RESP-MIG-001 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/3002) | [кейс](http://localhost:18100/test-cases/1936) |
| TC-EQU-RESP-UI-001 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2980) | [кейс](http://localhost:18100/test-cases/1914) |
| TC-EQU-RESP-UI-002 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2981) | [кейс](http://localhost:18100/test-cases/1915) |
| TC-EQU-RESP-UI-003 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2982) | [кейс](http://localhost:18100/test-cases/1916) |
| TC-EQU-RESP-UI-004 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2983) | [кейс](http://localhost:18100/test-cases/1917) |
| TC-EQU-RESP-UI-005 | ACTIVE / automation=True | [кейс](http://tcm.local/test-cases/2984) | [кейс](http://localhost:18100/test-cases/1918) |
| TC-EQU-RESP-UI-006 | DRAFT / automation=False | [кейс](http://tcm.local/test-cases/3009) | [кейс](http://localhost:18100/test-cases/1943) |
| TC-EQU-RESP-UI-007 | DRAFT / automation=False | [кейс](http://tcm.local/test-cases/3010) | [кейс](http://localhost:18100/test-cases/1944) |
| TC-EQU-RESP-UI-008 | DRAFT / automation=False | [кейс](http://tcm.local/test-cases/3012) | [кейс](http://localhost:18100/test-cases/1946) |

| Виконання | Середовище | Production | Stage |
|---|---|---|---|
| equipment-responsibility-dev-r2 | dev | [716](http://tcm.local/test-runs/716) | [388](http://localhost:18100/test-runs/388) |
| equipment-responsibility-dev-r3 | dev | [718](http://tcm.local/test-runs/718) | [390](http://localhost:18100/test-runs/390) |
| equipment-responsibility-migration-r1 | local-disposable-postgres | [719](http://tcm.local/test-runs/719) | [391](http://localhost:18100/test-runs/391) |
| equipment-responsibility-role-r4 | dev | [721](http://tcm.local/test-runs/721) | [393](http://localhost:18100/test-runs/393) |
| equipment-responsibility-person-r5 | dev | [722](http://tcm.local/test-runs/722) | [394](http://localhost:18100/test-runs/394) |
| equipment-responsibility-ui-r6 | dev | [723](http://tcm.local/test-runs/723) | [395](http://localhost:18100/test-runs/395) |
| equipment-responsibility-bulk-r7 | dev | [724](http://tcm.local/test-runs/724) | [396](http://localhost:18100/test-runs/396) |
| equipment-responsibility-filtered-r8 | dev | [727](http://tcm.local/test-runs/727) | [399](http://localhost:18100/test-runs/399) |
