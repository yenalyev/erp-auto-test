# Докази виконання

Фактичний ERP: `https://dev.cukerochka.sbs/server`, frontend `https://dev.cukerochka.sbs`.

## TC-NSP-STOCK-UI-004: FAIL

Метод: `com.erp.tests.ui.NonSeriesStockOptionsUiTest.editKeepsPreviouslyConsumedMaterialAtZeroStock`. [Allure result](allure/16f6e435-8579-4f65-8db9-2ecd150b57d6-result.json).

Після повної витрати 3 одиниць сировини поле ресурсу порожнє, доступно=3 відсутнє. Правка опису та повторний GET не виконані. Combobox для ресурсу «nsp-stock-dcb3883c-positive_1797497612895_T3» не знайдено у блоці «Використана сировина на одиницю» протягом 30000 мс Доказ: docs/audits/2026-12-17/nsp-stock-options-r1/evidence.md

![TC-NSP-STOCK-UI-004 — раніше витрачена сировина при нульовому залишку](allure/7e31215e-ab2d-4cf3-9322-a0f79e152517-attachment.png)

![TC-NSP-STOCK-UI-004 - failure](allure/371928e5-0cae-4ec8-ae4f-29865ff162c0-attachment.png)

## TC-NSP-STOCK-UI-001: PASS

Метод: `com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions`. [Allure result](allure/28f11ff2-e6ce-4a4f-9d32-7de8dccddb74-result.json).

![TC-NSP-STOCK-UI-001 — усі варіанти сировини](allure/16028053-2e59-406d-a56b-305250c3f8dc-attachment.png)

![TC-NSP-STOCK-UI-001 — пошук нульового залишку](allure/ee7e87c4-bb79-4ff0-9959-943aacd5cce6-attachment.png)

![TC-NSP-STOCK-UI-001 - final state](allure/dfb54cb5-4079-43f2-9492-81828875c195-attachment.png)

## TC-NSP-STOCK-UI-002: PASS

Метод: `com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions`. [Allure result](allure/2ea3e66f-99fa-45c5-8dc5-226df098edbd-result.json).

![TC-NSP-STOCK-UI-002 — поповнення 0.5](allure/4c1ea7d4-d3f0-42d3-b86d-b8c5eed5be44-attachment.png)

![TC-NSP-STOCK-UI-002 — повторне відкриття після обнулення](allure/1ac25085-bc35-4fa7-a93f-76eec4c7fca7-attachment.png)

![TC-NSP-STOCK-UI-002 - final state](allure/31e2db5b-335b-4331-82f8-95cc3b80c1fb-attachment.png)

## TC-NSP-STOCK-API-001: PASS

Метод: `com.erp.tests.functional.non_series_production.NonSeriesStockOptionsApiTest.formSourceKeepsExactLocalQuantitiesAndIsolation`. [Allure result](allure/4f8e49d2-c281-4188-8fbd-63d88e082334-result.json).

## TC-NSP-STOCK-UI-003: PASS

Метод: `com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation`. [Allure result](allure/994df08e-3792-4503-905f-96f71ffcac25-result.json).

![TC-NSP-STOCK-UI-003 — контрольна локація](allure/8167a253-e35f-4fb5-8dad-5cd7483cb87e-attachment.png)

![TC-NSP-STOCK-UI-003 — порожня локація](allure/6be8b3b7-97a9-4b7f-b1d4-d3ac7e825c7d-attachment.png)

![TC-NSP-STOCK-UI-003 - final state](allure/5010a346-cc58-4702-bd75-3a3158a1c7f1-attachment.png)
