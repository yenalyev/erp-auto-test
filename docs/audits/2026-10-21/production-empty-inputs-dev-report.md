# Виробництво — порожні inputs: dev-прогін 21.10.2026

ERP: https://dev.cukerochka.sbs. Java 21, Chrome, без БД/SSH.

Персони: Керівник локації; Керівник локації + Екіпажі: облік.

**30 перевірок:** 24 PASS / 6 FAIL / 0 SKIP.
**9 TCM-кейсів:** 7 PASS / 2 FAIL.

## Підтверджені дефекти

- `inputs=null` та відсутнє inputs: HTTP 500 `Something went wrong` замість HTTP 400 з помилкою поля. Дані не змінюються. Чотири невдалі виконання для двох персон.
- Передано один із двох обов’язкових компонентів: HTTP 200, +1 готового виробу та списання лише переданої сировини. Очікується HTTP 400 і повна незмінність даних. Два невдалі виконання; створені записи прибрано.

## Результати

- `TC-PROD-EMPTY-API-001` — **FAIL**: Порожній список сировини.
- `TC-PROD-EMPTY-API-002` — **PASS**: Порожні поля рядка сировини.
- `TC-PROD-EMPTY-API-003` — **FAIL**: Пропущений обов'язковий компонент.
- `TC-PROD-EMPTY-API-004` — **PASS**: Атомарність пакетного створення.
- `TC-PROD-EMPTY-API-005` — **PASS**: Валідна сировина та права.
- `TC-PROD-EMPTY-API-006` — **PASS**: Редагування без повторного inputs.
- `TC-PROD-EMPTY-UI-001` — **PASS**: Порожні обов'язкові поля.
- `TC-PROD-EMPTY-UI-002` — **PASS**: Порожній вибір партії сировини.
- `TC-PROD-EMPTY-UI-003` — **PASS**: Повний inputs у реальному POST.

## Помилки

### TC-PROD-EMPTY-API-003 — {"role": "CREW_INVENTORY_OPERATOR"}


Multiple Failures (2 failures)
-- failure 1 --
[Validation HTTP status: [{"id":16124,"amount":1.0,"technologicalMap":{"id":2611,"name":"Production-TM-1792584160884"},"product":{"id":5330,"name":"PRD-OUT-1792584158929_1792584160401_T1"},"storage":{"id":4540,"name":"raw-batch-rule--loc_1792584143544_T1"},"input":[{"resource":{"active":null,"category":null,"id":5328,"imagePath":null,"name":"PRD-IN1-1792584158929_1792584158933_T1","notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":10.00000,"totalAmount":10.00000}],"date":"2026-10-21","batchNumber":"AT-3d57a3a8","time":null,"shift":{"shiftId":212,"name":"empty-inputs-180245","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]] 
expected: 400
 but was: 200
at ProductionEmptyInputsApiTest.rejectWithoutEffects(ProductionEmptyInputsApiTest.java:148)
-- failure 2 --
[Journal, raw/finished stocks and all batch quantities must be unchanged] 
expected: Snapshot[stock={5328=1100.0, 5329=1100.0, 5330=0.0}, batches={5328:15390267-c217-4fdf-9237-b874f4535c18=100.0, 5328:6ba8f16b-da7a-4a01-ac47-c9294b27ad82=500.0, 5328:9f6edbdc-debf-4d8c-92a3-9bed3854ae36=500.0, 5329:3849f14e-8693-45ad-ab28-57a6036044d3=500.0, 5329:4befc60d-d511-4e5f-a138-4a7c2bac3c43=500.0, 5329:7e634c4d-55c8-4d86-87d5-da497adf707d=100.0}, journal=0, ingredients=]
 but was: Snapshot[stock={5328=1090.0, 5329=1100.0, 5330=1.0}, batches={5328:15390267-c217-4fdf-9237-b874f4535c18=90.0, 5328:6ba8f16b-da7a-4a01-ac47-c9294b27ad82=500.0, 5328:9f6edbdc-debf-4d8c-92a3-9bed3854ae36=500.0, 5329:3849f14e-8693-45ad-ab28-57a6036044d3=500.0, 5329:4befc60d-d511-4e5f-a138-4a7c2bac3c43=500.0, 5329:7e634c4d-55c8-4d86-87d5-da497adf707d=100.0, 5330:afd74969-1570-486

### TC-PROD-EMPTY-API-001 — {"role": "CREW_INVENTORY_OPERATOR", "variant": "null"}


Multiple Failures (1 failure)
-- failure 1 --
[Validation HTTP status: Something went wrong] 
expected: 400
 but was: 500
at ProductionEmptyInputsApiTest.rejectWithoutEffects(ProductionEmptyInputsApiTest.java:148)

### TC-PROD-EMPTY-API-001 — {"role": "CREW_INVENTORY_OPERATOR", "variant": "omitted"}


Multiple Failures (1 failure)
-- failure 1 --
[Validation HTTP status: Something went wrong] 
expected: 400
 but was: 500
at ProductionEmptyInputsApiTest.rejectWithoutEffects(ProductionEmptyInputsApiTest.java:148)

### TC-PROD-EMPTY-API-001 — {"role": "BUSINESS_UNIT_OWNER", "variant": "null"}


Multiple Failures (1 failure)
-- failure 1 --
[Validation HTTP status: Something went wrong] 
expected: 400
 but was: 500
at ProductionEmptyInputsApiTest.rejectWithoutEffects(ProductionEmptyInputsApiTest.java:148)

### TC-PROD-EMPTY-API-003 — {"role": "BUSINESS_UNIT_OWNER"}


Multiple Failures (2 failures)
-- failure 1 --
[Validation HTTP status: [{"id":16123,"amount":1.0,"technologicalMap":{"id":2611,"name":"Production-TM-1792584160884"},"product":{"id":5330,"name":"PRD-OUT-1792584158929_1792584160401_T1"},"storage":{"id":4540,"name":"raw-batch-rule--loc_1792584143544_T1"},"input":[{"resource":{"active":null,"category":null,"id":5328,"imagePath":null,"name":"PRD-IN1-1792584158929_1792584158933_T1","notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":10.00000,"totalAmount":10.00000}],"date":"2026-10-21","batchNumber":"AT-cb9c8c12","time":null,"shift":{"shiftId":212,"name":"empty-inputs-180245","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]] 
expected: 400
 but was: 200
at ProductionEmptyInputsApiTest.rejectWithoutEffects(ProductionEmptyInputsApiTest.java:148)
-- failure 2 --
[Journal, raw/finished stocks and all batch quantities must be unchanged] 
expected: Snapshot[stock={5328=1100.0, 5329=1100.0, 5330=0.0}, batches={5328:15390267-c217-4fdf-9237-b874f4535c18=100.0, 5328:6ba8f16b-da7a-4a01-ac47-c9294b27ad82=500.0, 5328:9f6edbdc-debf-4d8c-92a3-9bed3854ae36=500.0, 5329:3849f14e-8693-45ad-ab28-57a6036044d3=500.0, 5329:4befc60d-d511-4e5f-a138-4a7c2bac3c43=500.0, 5329:7e634c4d-55c8-4d86-87d5-da497adf707d=100.0}, journal=0, ingredients=]
 but was: Snapshot[stock={5328=1090.0, 5329=1100.0, 5330=1.0}, batches={5328:15390267-c217-4fdf-9237-b874f4535c18=90.0, 5328:6ba8f16b-da7a-4a01-ac47-c9294b27ad82=500.0, 5328:9f6edbdc-debf-4d8c-92a3-9bed3854ae36=500.0, 5329:3849f14e-8693-45ad-ab28-57a6036044d3=500.0, 5329:4befc60d-d511-4e5f-a138-4a7c2bac3c43=500.0, 5329:7e634c4d-55c8-4d86-87d5-da497adf707d=100.0, 5330:4ad8e890-72ab-414

### TC-PROD-EMPTY-API-001 — {"role": "BUSINESS_UNIT_OWNER", "variant": "omitted"}


Multiple Failures (1 failure)
-- failure 1 --
[Validation HTTP status: Something went wrong] 
expected: 400
 but was: 500
at ProductionEmptyInputsApiTest.rejectWithoutEffects(ProductionEmptyInputsApiTest.java:148)

## Перевірка й артефакти

Фактичні параметри, час Kyiv, тривалість, помилки та посилання на screenshot: [JSON](production-empty-inputs-dev-results.json).
Кейси агреговані за найгіршим результатом серед параметрів. Повторне виконання замінює лише ту саму комбінацію параметрів; початкові Surefire/Allure звіти збережені.

Початкові configuration failures: 3. Вони стосувалися спроби видалення останньої зміни; fixture виправлено відповідно до контракту продукту. В останньому повторному прогоні configuration failures: 0.

Перший тест редагування мав неоновлений outputs.totalAmount; виправлений payload відповідає клієнту. Попередні результати збережені у supersededInvocations і не входять до остаточної оцінки тих самих параметрів.

Остаточний повторний прогін: 2 PASS, 0 FAIL, 0 SKIP; cleanup без помилок. Остання зміна залишається на архівованій власній локації відповідно до правила продукту. Власні запаси очищено, ресурси/техкарти/користувачі деактивовано, локації архівовано.

`framework`: 100 PASS / 0 FAIL / 0 SKIP; RegressionSuiteCompletenessTest — PASS.

## Джерела

- `C:\Users\gigam\IdeaProjects\erp-auto-test\target\production-empty-inputs-20261021\surefire-reports\testng-results.xml`
- `C:\Users\gigam\IdeaProjects\erp-auto-test\target\production-empty-inputs-recheck-20261021\surefire-reports\testng-results.xml`
- `C:\Users\gigam\IdeaProjects\erp-auto-test\target\production-empty-inputs-final-20261021\surefire-reports\testng-results.xml`

## Синхронізація TCM

- [prod TCM](http://tcm.lab/projects/1?feature=173): run 150; 9/9 automation IDs зіставлено; 7 PASS / 2 FAIL. Environment прогону: dev.
- [stage TCM](http://localhost:18100/projects/1?feature=168): run 212; 9/9 automation IDs зіставлено; 7 PASS / 2 FAIL. Environment прогону: dev.

## UI докази

- [TC-PROD-EMPTY-UI-002 / BUSINESS_UNIT_OWNER](production-empty-inputs-evidence/production-empty-inputs-20261021-271d8866-d352-4568-92e1-81aee48af6ff-attachment.png)
- [TC-PROD-EMPTY-UI-001 / CREW_INVENTORY_OPERATOR](production-empty-inputs-evidence/production-empty-inputs-20261021-12afb289-54be-4bb6-a9e2-323336ae8d49-attachment.png)
- [TC-PROD-EMPTY-UI-003 / BUSINESS_UNIT_OWNER](production-empty-inputs-evidence/production-empty-inputs-20261021-333bc8e4-c0b0-4445-94c0-35657b61f9ad-attachment.png)
- [TC-PROD-EMPTY-UI-003 / CREW_INVENTORY_OPERATOR](production-empty-inputs-evidence/production-empty-inputs-20261021-3b569235-86a0-4c34-9629-43b8e4c0cc08-attachment.png)
- [TC-PROD-EMPTY-UI-002 / CREW_INVENTORY_OPERATOR](production-empty-inputs-evidence/production-empty-inputs-20261021-e640958e-1a33-4928-aa8e-afe85b75a08a-attachment.png)
- [TC-PROD-EMPTY-UI-001 / BUSINESS_UNIT_OWNER](production-empty-inputs-evidence/production-empty-inputs-20261021-c18a124b-4d74-4589-9b6d-bb0a98134391-attachment.png)
