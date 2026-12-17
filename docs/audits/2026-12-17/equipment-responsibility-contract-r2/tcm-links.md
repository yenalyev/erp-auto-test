# TCM після уточнення контракту

[Production REQ/AC](http://tcm.local/features/236) · [Stage REQ/AC](http://localhost:18100/features/166).

Ретест: [production 729](http://tcm.local/test-runs/729), [stage 401](http://localhost:18100/test-runs/401): 2 PASS / 1 FAIL / 0 SKIP. З історичних прогонів лишені чинні докази інших активних кейсів. Загалом 16 ACTIVE: 12 PASS / 4 FAIL; окремо 2 DRAFT і 3 DEPRECATED.

| TC | Стан | Результат | Production | Stage |
|---|---|---|---|---|
| TC-EQU-RESP-API-001 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2972) | [кейс](http://localhost:18100/test-cases/1906) |
| TC-EQU-RESP-API-002 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2973) | [кейс](http://localhost:18100/test-cases/1907) |
| TC-EQU-RESP-API-003 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2974) | [кейс](http://localhost:18100/test-cases/1908) |
| TC-EQU-RESP-API-004 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2975) | [кейс](http://localhost:18100/test-cases/1909) |
| TC-EQU-RESP-API-005 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2976) | [кейс](http://localhost:18100/test-cases/1910) |
| TC-EQU-RESP-API-006 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2977) | [кейс](http://localhost:18100/test-cases/1911) |
| TC-EQU-RESP-API-007 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2978) | [кейс](http://localhost:18100/test-cases/1912) |
| TC-EQU-RESP-API-008 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2979) | [кейс](http://localhost:18100/test-cases/1913) |
| TC-EQU-RESP-API-009 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/3006) | [кейс](http://localhost:18100/test-cases/1940) |
| TC-EQU-RESP-API-010 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/3007) | [кейс](http://localhost:18100/test-cases/1941) |
| TC-EQU-RESP-MIG-001 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/3002) | [кейс](http://localhost:18100/test-cases/1936) |
| TC-EQU-RESP-UI-001 | ACTIVE | FAIL | [кейс](http://tcm.local/test-cases/2980) | [кейс](http://localhost:18100/test-cases/1914) |
| TC-EQU-RESP-UI-002 | ACTIVE | PASS | [кейс](http://tcm.local/test-cases/2981) | [кейс](http://localhost:18100/test-cases/1915) |
| TC-EQU-RESP-UI-003 | ACTIVE | FAIL | [кейс](http://tcm.local/test-cases/2982) | [кейс](http://localhost:18100/test-cases/1916) |
| TC-EQU-RESP-UI-004 | ACTIVE | FAIL | [кейс](http://tcm.local/test-cases/2983) | [кейс](http://localhost:18100/test-cases/1917) |
| TC-EQU-RESP-UI-009 | ACTIVE | FAIL | [кейс](http://tcm.local/test-cases/3013) | [кейс](http://localhost:18100/test-cases/1947) |
| TC-EQU-RESP-API-011 | DRAFT | NOT_RUN | [кейс](http://tcm.local/test-cases/3011) | [кейс](http://localhost:18100/test-cases/1945) |
| TC-EQU-RESP-UI-008 | DRAFT | NOT_RUN | [кейс](http://tcm.local/test-cases/3012) | [кейс](http://localhost:18100/test-cases/1946) |
| TC-EQU-RESP-UI-005 | DEPRECATED | FAIL | [кейс](http://tcm.local/test-cases/2984) | [кейс](http://localhost:18100/test-cases/1918) |
| TC-EQU-RESP-UI-006 | DEPRECATED | NOT_RUN | [кейс](http://tcm.local/test-cases/3009) | [кейс](http://localhost:18100/test-cases/1943) |
| TC-EQU-RESP-UI-007 | DEPRECATED | NOT_RUN | [кейс](http://tcm.local/test-cases/3010) | [кейс](http://localhost:18100/test-cases/1944) |

Для DEPRECATED результат є історичним і не означає актуальний дефект; виключення не підмінене PASS. [Production readback](production-final-readback.md), [stage readback](stage-final-readback.md).
