# CPMA-6635 — TCM readback та посилання

Production TCM і stage TCM — project 1; виконувалася лише ERP dev. Усі наведені прогони та останні статуси кейсів перечитані.

| Запис | Production | Stage |
|---|---|---|
| REQ-EQU-SREQ / 14 AC / 36 активних кейсів | [230](http://tcm.local/features/230) | [160](http://localhost:18100/features/160) |

## Прогони

| Виконання | PASS / FAIL / SKIP | Production | Stage |
|---|---|---|---|
| independent-r1 | 0 / 0 / 24 | [791](http://tcm.local/test-runs/791) | [463](http://localhost:18100/test-runs/463) |
| independent-r2 | 19 / 5 / 0 | [792](http://tcm.local/test-runs/792) | [464](http://localhost:18100/test-runs/464) |
| contract-r1 | 12 / 1 / 0 | [793](http://tcm.local/test-runs/793) | [465](http://localhost:18100/test-runs/465) |
| rbac-ui-r1 | 2 / 1 / 0 | [794](http://tcm.local/test-runs/794) | [466](http://localhost:18100/test-runs/466) |
| notification-r1 | 2 / 2 / 0 | [795](http://tcm.local/test-runs/795) | [467](http://localhost:18100/test-runs/467) |
| scope-r1 | 2 / 0 / 0 | [796](http://tcm.local/test-runs/796) | [468](http://localhost:18100/test-runs/468) |
| bell-r1 | 0 / 1 / 0 | [797](http://tcm.local/test-runs/797) | [469](http://localhost:18100/test-runs/469) |
| adjacent-r1 | 8 / 1 / 0 | [798](http://tcm.local/test-runs/798) | [470](http://localhost:18100/test-runs/470) |
| adjacent-r2 | 1 / 0 / 0 | [799](http://tcm.local/test-runs/799) | [471](http://localhost:18100/test-runs/471) |

## Кейси

| TC | Останній результат | Production | Stage |
|---|---|---|---|
| TC-EQU-BULK-API-001 | PASS / adjacent-r1 | [2755](http://tcm.local/test-cases/2755) | [1706](http://localhost:18100/test-cases/1706) |
| TC-EQU-BULK-API-002 | PASS / adjacent-r1 | [2756](http://tcm.local/test-cases/2756) | [1707](http://localhost:18100/test-cases/1707) |
| TC-EQU-BULK-API-003 | PASS / adjacent-r1 | [2757](http://tcm.local/test-cases/2757) | [1708](http://localhost:18100/test-cases/1708) |
| TC-EQU-BULK-API-004 | PASS / adjacent-r1 | [2758](http://tcm.local/test-cases/2758) | [1709](http://localhost:18100/test-cases/1709) |
| TC-EQU-BULK-UI-001 | PASS / adjacent-r1 | [2759](http://tcm.local/test-cases/2759) | [1710](http://localhost:18100/test-cases/1710) |
| TC-EQU-BULK-UI-002 | PASS / adjacent-r2 | [2760](http://tcm.local/test-cases/2760) | [1711](http://localhost:18100/test-cases/1711) |
| TC-EQU-BULK-UI-003 | PASS / adjacent-r1 | [2761](http://tcm.local/test-cases/2761) | [1712](http://localhost:18100/test-cases/1712) |
| TC-EQU-BULK-UI-004 | PASS / adjacent-r1 | [2762](http://tcm.local/test-cases/2762) | [1713](http://localhost:18100/test-cases/1713) |
| TC-EQU-BULK-UI-005 | PASS / adjacent-r1 | [2763](http://tcm.local/test-cases/2763) | [1714](http://localhost:18100/test-cases/1714) |
| TC-EQU-SREQ-API-001 | PASS / contract-r1 | [2901](http://tcm.local/test-cases/2901) | [1835](http://localhost:18100/test-cases/1835) |
| TC-EQU-SREQ-API-003 | PASS / independent-r2 | [2903](http://tcm.local/test-cases/2903) | [1837](http://localhost:18100/test-cases/1837) |
| TC-EQU-SREQ-API-004 | PASS / independent-r2 | [2904](http://tcm.local/test-cases/2904) | [1838](http://localhost:18100/test-cases/1838) |
| TC-EQU-SREQ-API-005 | PASS / independent-r2 | [2905](http://tcm.local/test-cases/2905) | [1839](http://localhost:18100/test-cases/1839) |
| TC-EQU-SREQ-API-006 | PASS / scope-r1 | [2906](http://tcm.local/test-cases/2906) | [1840](http://localhost:18100/test-cases/1840) |
| TC-EQU-SREQ-API-007 | PASS / independent-r2 | [2907](http://tcm.local/test-cases/2907) | [1841](http://localhost:18100/test-cases/1841) |
| TC-EQU-SREQ-API-008 | PASS / independent-r2 | [2908](http://tcm.local/test-cases/2908) | [1842](http://localhost:18100/test-cases/1842) |
| TC-EQU-SREQ-API-009 | PASS / independent-r2 | [2912](http://tcm.local/test-cases/2912) | [1846](http://localhost:18100/test-cases/1846) |
| TC-EQU-SREQ-API-010 | PASS / rbac-ui-r1 | [2913](http://tcm.local/test-cases/2913) | [1847](http://localhost:18100/test-cases/1847) |
| TC-EQU-SREQ-API-011 | PASS / independent-r2 | [2914](http://tcm.local/test-cases/2914) | [1848](http://localhost:18100/test-cases/1848) |
| TC-EQU-SREQ-API-012 | PASS / independent-r2 | [2924](http://tcm.local/test-cases/2924) | [1858](http://localhost:18100/test-cases/1858) |
| TC-EQU-SREQ-API-013 | PASS / independent-r2 | [2925](http://tcm.local/test-cases/2925) | [1859](http://localhost:18100/test-cases/1859) |
| TC-EQU-SREQ-API-014 | PASS / contract-r1 | [2926](http://tcm.local/test-cases/2926) | [1860](http://localhost:18100/test-cases/1860) |
| TC-EQU-SREQ-API-015 | FAIL / notification-r1 | [2928](http://tcm.local/test-cases/2928) | [1862](http://localhost:18100/test-cases/1862) |
| TC-EQU-SREQ-API-016 | FAIL / notification-r1 | [2929](http://tcm.local/test-cases/2929) | [1863](http://localhost:18100/test-cases/1863) |
| TC-EQU-SREQ-API-017 | PASS / notification-r1 | [2930](http://tcm.local/test-cases/2930) | [1864](http://localhost:18100/test-cases/1864) |
| TC-EQU-SREQ-API-018 | PASS / notification-r1 | [2931](http://tcm.local/test-cases/2931) | [1865](http://localhost:18100/test-cases/1865) |
| TC-EQU-SREQ-API-019 | PASS / independent-r2 | [2941](http://tcm.local/test-cases/2941) | [1875](http://localhost:18100/test-cases/1875) |
| TC-EQU-SREQ-API-020 | PASS / rbac-ui-r1 | [2932](http://tcm.local/test-cases/2932) | [1866](http://localhost:18100/test-cases/1866) |
| TC-EQU-SREQ-API-021 | PASS / independent-r2 | [2933](http://tcm.local/test-cases/2933) | [1867](http://localhost:18100/test-cases/1867) |
| TC-EQU-SREQ-UI-001 | PASS / contract-r1 | [2909](http://tcm.local/test-cases/2909) | [1843](http://localhost:18100/test-cases/1843) |
| TC-EQU-SREQ-UI-002 | PASS / scope-r1 | [2910](http://tcm.local/test-cases/2910) | [1844](http://localhost:18100/test-cases/1844) |
| TC-EQU-SREQ-UI-003 | PASS / independent-r2 | [2911](http://tcm.local/test-cases/2911) | [1845](http://localhost:18100/test-cases/1845) |
| TC-EQU-SREQ-UI-004 | PASS / contract-r1 | [2915](http://tcm.local/test-cases/2915) | [1849](http://localhost:18100/test-cases/1849) |
| TC-EQU-SREQ-UI-005 | PASS / contract-r1 | [2916](http://tcm.local/test-cases/2916) | [1850](http://localhost:18100/test-cases/1850) |
| TC-EQU-SREQ-UI-006 | PASS / contract-r1 | [2917](http://tcm.local/test-cases/2917) | [1851](http://localhost:18100/test-cases/1851) |
| TC-EQU-SREQ-UI-007 | PASS / contract-r1 | [2927](http://tcm.local/test-cases/2927) | [1861](http://localhost:18100/test-cases/1861) |
| TC-EQU-SREQ-UI-008 | PASS / independent-r2 | [2934](http://tcm.local/test-cases/2934) | [1868](http://localhost:18100/test-cases/1868) |
| TC-EQU-SREQ-UI-009 | PASS / independent-r2 | [2935](http://tcm.local/test-cases/2935) | [1869](http://localhost:18100/test-cases/1869) |
| TC-EQU-SREQ-UI-010 | PASS / contract-r1 | [2936](http://tcm.local/test-cases/2936) | [1870](http://localhost:18100/test-cases/1870) |
| TC-EQU-SREQ-UI-011 | PASS / independent-r2 | [2937](http://tcm.local/test-cases/2937) | [1871](http://localhost:18100/test-cases/1871) |
| TC-EQU-SREQ-UI-012 | PASS / independent-r2 | [2938](http://tcm.local/test-cases/2938) | [1872](http://localhost:18100/test-cases/1872) |
| TC-EQU-SREQ-UI-013 | PASS / contract-r1 | [2939](http://tcm.local/test-cases/2939) | [1873](http://localhost:18100/test-cases/1873) |
| TC-EQU-SREQ-UI-014 | FAIL / bell-r1 | [2940](http://tcm.local/test-cases/2940) | [1874](http://localhost:18100/test-cases/1874) |
| TC-EQU-SREQ-UI-015 | PASS / contract-r1 | [2959](http://tcm.local/test-cases/2959) | [1893](http://localhost:18100/test-cases/1893) |
| TC-EQU-SREQ-UI-016 | FAIL / rbac-ui-r1 | [2961](http://tcm.local/test-cases/2961) | [1895](http://localhost:18100/test-cases/1895) |

## Збереження перевірено

- [Production: визначення і збережені AC](production-definitions-verified.md), [stage](stage-definitions-verified.md).
- [Production: фінальна вимога](production-final-feature-verified.md), [stage](stage-final-feature-verified.md).
- [Production: 45 останніх статусів](production-case-results-verified.md), [stage](stage-case-results-verified.md).
- [Production: оновлений суміжний UI-002](production-adjacent-definition-verified.md), [stage](stage-adjacent-definition-verified.md).
- API-002 лишився DEPRECATED; його історичний FAIL не змінювали й не включали в 36 активних кейсів.
- remoteRunId однаковий для повторної синхронізації саме того самого виконання; 9 різних прогонів збережені окремо.
