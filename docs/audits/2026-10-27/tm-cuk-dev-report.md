> Уточнення після перевірки коду: два FAIL на структурному PUT були дефектом тестового контракту (GET-схема застосовувалася до PUT), а не доведеним дефектом продукту. [Актуальна перевірка](cukrarnia-contract-review/tm-cuk-dev-report.md). Історичні результати нижче збережено без змін.

# Техкарти — редагування під Цукрарнею: dev

Дата: 27.10.2026.

13 виконань, 11 кейсів: {'PASS': 11, 'FAIL': 2}.
Помилок setup/cleanup: 0. Framework: {'total': 105, 'passed': 105, 'failed': 0, 'skipped': 0}.

## Функціональний результат

Результати нижче отримані з TestNG XML. Імпорт у TCM зберігається окремим підтвердженням у `tm-cuk-tcm-runs.json`.

**Редагування під Цукрарнею працює: усі 5 UI-сценаріїв PASS.** API-завантаження під Цукрарнею, перейменування, права, READ_ONLY керівника й негативна валідація також PASS. Два FAIL — параметри однієї API-перевірки: структурний PUT повертає null замість назви ресурсу альтернативи. Перевірки збереженої нової версії, прив’язок, альтернатив, історії та ізоляції перед перевіркою схеми пройшли. GET повертає заповнені дані. Очікування JSON-схеми не послаблено.

### TC-TM-CUK-API-001 [] — PASS

Метод `parentContextLoadsDescendantMap`, 1373 мс, 2026-10-27T09:50:25.

### TC-TM-CUK-API-002 [] — PASS

Метод `renamePreservesVersionAndLocation`, 1754 мс, 2026-10-27T09:50:49.

### TC-TM-CUK-API-003 ['false'] — FAIL

Метод `structuralEditPreservesAllBindings`, 2921 мс, 2026-10-27T10:02:39.

```text
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["string"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/tm-cuk-dev/test-classes/schemas/technological-maps/alternative-option-response-schema.json#","pointer":"/properties/resource/properties/name"}
    instance: {"pointer":"/groups/0/alternativeResources/0/resource/name"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["string"]

  Actual: {"id":2791,"name":"tm-cuk-9d5c86c6-source","type":"PRODUCTION","version":2,"groupId":"2b3c5541-0486-4c86-8df7-d4ad2ff6ff51","dateTime":"2026-10-27T08:02:38.414627320Z","storages":[{"id":5189,"name":"tm-cuk-9d5c86c6-leaf--loc_1793088155126_T1","notes":null}],"input":[{"resource":{"active":null,"assetCategory":"REGULAR","category":null,"id":5885,"imagePath":null,"name":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":3.0,"totalAmount":null}],"output":[{"resource":{"active":null,"assetCategory":"REGULAR","category":null,"id":5888,"imagePath":null,"name":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":1.0,"totalAmount":null}],"groups":[{"id":430,"name":"Клей","alternativeResources":[{"id":888,"resource":{"id":5886,"name":null,"unit":null,"category":null},"amount":2.0,"isDefault":true},{"id":889,"resource":{"id":5887,"name":null,"unit":null,"category":null},"amount":2.5,"isDefault":false}]}],"attachments":[]}
```

### TC-TM-CUK-API-003 ['true'] — FAIL

Метод `structuralEditPreservesAllBindings`, 3777 мс, 2026-10-27T10:02:54.

```text
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["string"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/tm-cuk-dev/test-classes/schemas/technological-maps/alternative-option-response-schema.json#","pointer":"/properties/resource/properties/name"}
    instance: {"pointer":"/groups/0/alternativeResources/0/resource/name"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["string"]

  Actual: {"id":2795,"name":"tm-cuk-9ec84621-shared","type":"PRODUCTION","version":2,"groupId":"11d450e7-f165-4772-b75f-046d9beb6f42","dateTime":"2026-10-27T08:02:55.164743988Z","storages":[{"id":5190,"name":"tm-cuk-9ec84621-child--loc_1793088170495_T1","notes":null},{"id":5191,"name":"tm-cuk-9ec84621-leaf--loc_1793088170917_T1","notes":null}],"input":[{"resource":{"active":null,"assetCategory":"REGULAR","category":null,"id":5889,"imagePath":null,"name":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":3.0,"totalAmount":null}],"output":[{"resource":{"active":null,"assetCategory":"REGULAR","category":null,"id":5892,"imagePath":null,"name":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":1.0,"totalAmount":null}],"groups":[{"id":434,"name":"Клей","alternativeResources":[{"id":896,"resource":{"id":5890,"name":null,"unit":null,"category":null},"amount":2.0,"isDefault":true},{"id":897,"resource":{"id":5891,"name":null,"unit":null,"category":null},"amount":2.5,"isDefault":false}]}],"attachments":[]}
```

### TC-TM-CUK-API-004 ['overlap'] — PASS

Метод `validationDoesNotCreateVersion`, 2090 мс, 2026-10-27T09:51:45.

### TC-TM-CUK-API-004 ['zero'] — PASS

Метод `validationDoesNotCreateVersion`, 1554 мс, 2026-10-27T09:51:34.

### TC-TM-CUK-API-005 [] — PASS

Метод `readOnlyActorCannotUpdate`, 4425 мс, 2026-10-27T09:50:35.

### TC-TM-CUK-API-006 [] — PASS

Метод `closedLocationModeRejectsStaleFormSave`, 15279 мс, 2026-10-27T09:50:00.

### TC-TM-CUK-UI-001 [] — PASS

Метод `renameWithoutLeavingCukrarnia`, 9896 мс, 2026-10-27T10:00:28.

### TC-TM-CUK-UI-002 [] — PASS

Метод `structuralEditWithoutLeavingCukrarnia`, 12259 мс, 2026-10-27T10:03:17.

### TC-TM-CUK-UI-003 [] — PASS

Метод `cancelHasNoSideEffects`, 11633 мс, 2026-10-27T09:59:24.

### TC-TM-CUK-UI-004 [] — PASS

Метод `invalidAmountKeepsFormAndOriginal`, 9539 мс, 2026-10-27T09:59:47.

### TC-TM-CUK-UI-005 [] — PASS

Метод `ownLocationEditingStillWorks`, 9930 мс, 2026-10-27T10:00:07.

## Докази та відтворення

- TestNG: `target/tm-cuk-dev-full/surefire-reports/testng-results.xml`.
- TestNG: `target/tm-cuk-final/surefire-reports/testng-results.xml`.
- TestNG: `target/tm-cuk-assertions-final/surefire-reports/testng-results.xml`.
- [Документація й команда запуску](../../REQ-MFG-CUK-EDIT.md).
- [JSON результатів](tm-cuk-dev-results.json).

Початковий прогін мав 9 PASS / 4 FAIL: неправильна роль у запиті списку й перевірка READ_ONLY від ADMIN були виправлені в автотестах; дві перевірки схеми структурного PUT виявили null metadata ресурсів. Усі п’ять UI-сценаріїв того прогону пройшли. Порядок cleanup локацій виправлено на bottom-up; залишені батьківські локації прибрані окремою перевіреною операцією.

Фінальна матриця використовує останнє виконання кожного кейса з перелічених джерел. UI повторено після додавання очікування конкретного рядка замість миттєвого count під час завантаження. Структурні сценарії повторено після нормалізації порівняння технічних id груп і варіантів нової версії; resourceId, норми й isDefault порівнюються. Локальна діагностична перевірка підтвердила, що змінений resourceId відхиляється.

[Очищення першого прогону](tm-cuk-initial-cleanup-recovery.json): SUCCESS, локацій: 12.

![TC-TM-CUK-UI-004](tm-cuk-evidence/TC-TM-CUK-UI-004.png)

![TC-TM-CUK-UI-001](tm-cuk-evidence/TC-TM-CUK-UI-001.png)

![TC-TM-CUK-UI-003](tm-cuk-evidence/TC-TM-CUK-UI-003.png)

![TC-TM-CUK-UI-005](tm-cuk-evidence/TC-TM-CUK-UI-005.png)

![TC-TM-CUK-UI-002](tm-cuk-evidence/TC-TM-CUK-UI-002.png)

## Публікація результатів

Обидва прогони COMPLETED; перевірено 11/11 статусів. На рівні кейсів: 10 PASS / 1 FAIL.

- [Prod TCM — прогін 173](http://tcm.lab/test-runs/173).
- [Stage TCM — прогін 234](http://localhost:18100/test-runs/234).
- [Підтвердження readback](tm-cuk-tcm-runs.json).
