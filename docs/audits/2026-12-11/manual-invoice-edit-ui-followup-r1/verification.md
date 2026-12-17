# Verification: framework, cleanup and execution sources

## Framework

191 PASS / 0 FAIL / 0 SKIP. [Raw TestNG](../../../../target/invoice-edit-ui-framework/testng-results.xml).

RegressionSuiteCompletenessTest: PASS. Клас ManualInvoiceUiTest присутній у regression та ui; нові методи автоматично входять у підтримуваний manual-invoice.

## Cleanup

### ui4

{'ignored': '0', 'total': '21', 'passed': '19', 'failed': '2', 'skipped': '0'}

- com.erp.tests.ui.ManualInvoiceUiTest: PASS (2026-12-11T16:21:44 EET — 2026-12-11T16:22:05 EET).
- com.erp.tests.functional.invoice.ManualInvoiceApiTest: PASS (2026-12-11T16:19:31 EET — 2026-12-11T16:19:46 EET).

GENERATED retained on owned archived locations: 13.

```text
id=7253 in owned storage id=15936 for archival
id=7254 in owned storage id=15936 for archival
id=7255 in owned storage id=15936 for archival
id=7256 in owned storage id=15936 for archival
id=7257 in owned storage id=15936 for archival
id=7262 in owned storage id=15936 for archival
id=7264 in owned storage id=15936 for archival
id=7265 in owned storage id=15936 for archival
id=7266 in owned storage id=15936 for archival
id=7269 in owned storage id=15936 for archival
id=7273 in owned storage id=15941 for archival
id=7284 in owned storage id=15941 for archival
id=7285 in owned storage id=15941 for archival
```

### ui5

{'ignored': '0', 'total': '2', 'passed': '2', 'failed': '0', 'skipped': '0'}

- com.erp.tests.ui.ManualInvoiceUiTest: PASS (2026-12-11T16:25:56 EET — 2026-12-11T16:26:06 EET).

GENERATED retained on owned archived locations: 1.

```text
id=7294 in owned storage id=15945 for archival
```

DRAFT та seed receipts видалені. Архівація власних локацій підтверджена GET active=false у archiveOwnedEmptyStorage; його assert покриває PASS cleanupInvoiceStock. Сторонні дані й suite sweep не використовувалися.

## Test source SHA-256

- `src/main/java/com/erp/pages/ManualInvoicePage.java`: `672c77c957f4aac0f7fe1fb9946c5aa3d4a24d77e63382da449df2f11c2de12e`
- `src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java`: `2f6815f89691f4510592d628c0dd53ca58b2f176204d11f7822b5047c8ffc690`
- `docs/REQ-REL-MANUAL-INVOICE.md`: `e570f9275bff8fa3663f559162265503fdbf5f12831cb14427ecd535a2282231`

## Commands

- `ui4`: `mvn test -Denv=dev -Dsuite=manual-invoice -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false` with dedicated reports/Allure directories.
- `ui5`: `mvn test -Denv=dev -Dtest=ManualInvoiceUiTest#deletingInvoiceRowPersistsOnlyRemainingResources+cancellingDraftEditDiscardsAllUnsavedChanges -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false` with dedicated reports/Allure directories.
- Framework після виправлення helper: `mvn test -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false`.
- `-Dtest` обходить suite publication listeners; публікацію виконано окремо за фактичним TestNG/Allure з readback у правильних TCM endpoints.
