# Докази r2

ERP dev. Повний suite: 5 PASS, 2 FAIL; окремо 1 configuration failure globalTeardown.

## TC-NSP-STOCK-UI-004: FAIL

Метод `com.erp.tests.ui.NonSeriesStockOptionsUiTest.editKeepsPreviouslyConsumedMaterialAtZeroStock`. [Allure result](allure/03c701c8-b5a4-43ad-ac70-a1e34046ced1-result.json).

Продуктовий дефект: на редагуванні один із двох збережених ресурсів (витрачено 3, поточний 0) має порожнє поле; інший ресурс із додатним залишком видимий. Зміна опису й save не досягнуті. Multiple Failures (1 failure)
-- failure 1 --
[Збережена сировина «nsp-stock-afab1414-positive_1797498906126_T3»: назва й витрата 3.0; фактичні рядки {=3.0, nsp-stock-afab1414-fraction_1797498906492_T3 - доступно: 0.25шт=0.125}] 
Expecting any element of:
  [""=3.0,
    "nsp-stock-afab1414-fraction_1797498906492_T3 - доступно: 0.25шт"=0.125]
to satisfy the given assertions requirements but none did:

""=3.0
error: java.lang.AssertionError: 
Expecting actual:
  ""
to start with:
  "nsp-stock-afab1414-positive_1797498906126_T3 - доступно:"

	at com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$2(NonSeriesProductionFormPage.java:232)
	at com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$1(NonSeriesProductionFormPage.java:231)
	at com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$0(NonSeriesProductionFormPage.

![TC-NSP-STOCK-UI-004 — уся збережена сировина: нульовий і додатний залишок](allure/9549b324-5ed8-4bc9-bffd-956a43a946d8-attachment.png)

![TC-NSP-STOCK-UI-004 - failure](allure/bff85e96-e1fe-4343-a76e-0c29fedf7682-attachment.png)

## TC-NSP-STOCK-UI-001: PASS

Метод `com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions`. [Allure result](allure/09f84d92-1373-4b8f-9edb-9d06f6999d62-result.json).

![TC-NSP-STOCK-UI-001 — усі варіанти сировини](allure/8cd8667d-7d9e-4fd9-a8ef-00b786a8c6c2-attachment.png)

![TC-NSP-STOCK-UI-001 — пошук нульового залишку](allure/d8003cd0-d308-4b82-b6a0-0a1ec4b27535-attachment.png)

![TC-NSP-STOCK-UI-001 - final state](allure/530bdca7-01f2-439e-97fe-44e128c2bb0c-attachment.png)

## TC-NSP-STOCK-UI-006: PASS

Метод `com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed`. [Allure result](allure/3740bdd9-9dbf-44cb-a68c-3f660a7612d5-result.json).

![TC-NSP-STOCK-UI-006 — жодного додатного залишку для додавання](allure/918babaa-410a-402c-9432-138e76247d5a-attachment.png)

![TC-NSP-STOCK-UI-006 - final state](allure/bc7630c3-2baa-44f6-85f5-1f0facec73ec-attachment.png)

## Конфігурація globalTeardown: broken

[Allure result](allure/5b2deb1c-09bb-442a-abf0-8446c029fcda-result.json).

com/erp/fixtures/TestArtifactCleanup

## TC-NSP-STOCK-UI-003: PASS

Метод `com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation`. [Allure result](allure/7fe36415-6783-489d-8fdc-759c83440e9e-result.json).

![TC-NSP-STOCK-UI-003 — контрольна локація](allure/4d09f7a5-299a-4266-9013-b33da82405fe-attachment.png)

![TC-NSP-STOCK-UI-003 — порожня локація](allure/923b166c-a356-4682-9b38-4a156d2d708d-attachment.png)

![TC-NSP-STOCK-UI-003 - final state](allure/df4e98bb-366d-42c9-8b43-cd1b2a141fba-attachment.png)

## TC-NSP-STOCK-UI-002: PASS

Метод `com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions`. [Allure result](allure/b8197b1b-5a59-4187-b1c3-b26b2238591c-result.json).

![TC-NSP-STOCK-UI-002 — поповнення 0.5](allure/4aba6217-7440-46dc-9533-a5a193c8f28d-attachment.png)

![TC-NSP-STOCK-UI-002 — повторне відкриття після обнулення](allure/f947bdea-81d6-44e4-a594-6cfe6f703b9a-attachment.png)

![TC-NSP-STOCK-UI-002 - final state](allure/1cb086c4-a22b-4300-b859-e789fa43a56c-attachment.png)

## TC-NSP-STOCK-API-001: PASS

Метод `com.erp.tests.functional.non_series_production.NonSeriesStockOptionsApiTest.formSourceKeepsExactLocalQuantitiesAndIsolation`. [Allure result](allure/b81be104-499e-41f8-ba68-fc51e8e4575c-result.json).

## TC-NSP-STOCK-UI-005: FAIL

Метод `com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage`. [Allure result](allure/e56d1d7e-ad4d-42bf-95b5-81ce563984bd-result.json).

Помилка автотесту: таймаут локатора вибору ресурсу після успішних перевірок списку й пошуку. Локатор виправлено; збереження та повторний GET перевіряються окремим прогоном r3. Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-3737934698587864285\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-3737934698587864285\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-3737934698587864285\package\lib\server

![TC-NSP-STOCK-UI-005 — новий рядок: лише локальні додатні залишки](allure/3f05ec93-f910-4516-bf1f-44ad3ffb0963-attachment.png)

![TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-afab1414-positive_1797498906126_T3](allure/0fe57c0f-0a1e-463e-9af5-f33a84c716ee-attachment.png)

![TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-afab1414-elsewhere_1797498907141_T3](allure/3c66d7ef-137a-4243-b6db-51401ce39295-attachment.png)

![TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-afab1414-catalog_1797498907486_T3](allure/5b405c92-c0c5-4ff8-8f75-4d239e76c383-attachment.png)

![TC-NSP-STOCK-UI-005 - failure](allure/ac1a7421-6ee3-4e4f-bbb1-22900a95f125-attachment.png)
