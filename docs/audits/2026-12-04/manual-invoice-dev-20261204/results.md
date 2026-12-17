# Витяг результатів TestNG та Allure

## DEV r1

- TestNG — **9 PASS, 2 FAIL, 0 SKIP**.
- `copyDraftRebuildsDefaultsAndValidatesAvailableStock` — FAIL · 8611 мс.
- `draftFormSupportsFreeTextAndEmptyPeople` — PASS · 6429 мс.
- `emptyPeopleAllowGenerationAndBothPrintActions` — PASS · 8081 мс.
- `journalFiltersAndExpandsResources` — FAIL · 7300 мс.
- `overstockShowsValidationAndStillSavesDraft` — PASS · 5665 мс.
- `concurrentGenerationUsesUniqueNumbersAndRejectsDoubleSubmit` — PASS · 7470 мс.
- `draftPersistsOptionalFreeTextAndAllowsClearing` — PASS · 3912 мс.
- `generationRechecksStockAndKeepsInvoiceAtExactBalance` — PASS · 3965 мс.
- `invoicePermissionFollowsLocationScope` — PASS · 16248 мс.
- `lateReturnPersistsFreeTextAndPrintsA4WithoutQuantity` — PASS · 4175 мс.
- `overstockDraftIsListedWithoutNumberOrPrint` — PASS · 2559 мс.
- Cleanup з повторним GET `active=false` — **PASS**, локації 15045, 15046, 15047, 15048, 15049, 15050, 15051, 15052.

## DEV r2

- TestNG — **2 PASS, 2 FAIL, 0 SKIP**.
- `copyDraftRebuildsDefaultsAndValidatesAvailableStock` — FAIL · 11034 мс.
- `draftFormSupportsFreeTextAndEmptyPeople` — PASS · 7186 мс.
- `emptyPeopleAllowGenerationAndBothPrintActions` — PASS · 9850 мс.
- `journalFiltersAndExpandsResources` — FAIL · 9041 мс.
- Cleanup з повторним GET `active=false` — **PASS**, локації 15053, 15054, 15055, 15056.

## DEV r3

- TestNG — **1 PASS, 0 FAIL, 0 SKIP**.
- `journalFiltersAndExpandsResources` — PASS · 10432 мс.
- Cleanup з повторним GET `active=false` — **PASS**, локації 15057, 15058, 15059, 15060.

## DEV r4

- TestNG — **2 PASS, 0 FAIL, 0 SKIP**. Allure підтверджує PASS обох методів.
- `copyDraftRebuildsDefaultsAndValidatesAvailableStock` — PASS · 16006 мс.
- `overstockShowsValidationAndStillSavesDraft` — PASS · 6682 мс.
- Cleanup з повторним GET `active=false` — **PASS**, локації 15062, 15063, 15064, 15065.

## Framework

- 191 PASS, 0 FAIL, 0 SKIP.
- `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**.

## Одночасна генерація

- Різні чернетки `7179` і `7180` · спільний часовий інтервал клієнтів `488.9864 мс` · відповіді `200`, `200`.
- Подвійний запит на чернетку `7181` · спільний інтервал клієнтів `555.2232 мс` · відповіді `200`, `409`.
