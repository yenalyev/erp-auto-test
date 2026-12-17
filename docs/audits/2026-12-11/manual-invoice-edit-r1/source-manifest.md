# Final source manifest

SHA-256 of tested sources and requirement:

- `src/main/java/com/erp/fixtures/ManualInvoiceFixture.java`: `9d4160a441ec6d9a2f4a6147d045f8d9bc9c48c9fc45f99c011410799c32c48d`
- `src/main/java/com/erp/pages/ManualInvoicePage.java`: `9b0c5513460ff11a82f9625400e49acd17acca88ea7fd32049afc297cfe246c7`
- `src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java`: `e0aff29bf0be4ad78086f62b4b57d8334a7e189ebb7b7b84d57dfc9320799104`
- `src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java`: `40bfc2393702674248a96a64fd429bf1c4e2d9a22cc697341cf811e23434fd95`
- `docs/REQ-REL-MANUAL-INVOICE.md`: `dc0f537e641ac74f80d6825f894fbcb69c7cff72e32ad8ca2e685755cebf4060`

Commands and outputs:

- Initial maintained suite: `mvn test -Denv=dev -Dsuite=manual-invoice -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false`; unique reports/Allure directories per attempt.
- r2: `-Dtest=ManualInvoiceApiTest#generatedEditKeepsNumberAndRegeneratesBothDocuments+generatedEditRemovesAndRecreatesReturnDocument+invalidEditsPreserveSnapshotDocumentsAndSibling+editingCannotCrossAssignedLocationScope`.
- r3: `-Dtest=ManualInvoiceApiTest#generatedEditKeepsNumberAndRegeneratesBothDocuments`.
- Initial and final framework: `mvn test -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false`.
- One-off `-Dtest` deliberately bypasses suite publication listeners; actual results were imported and read back on both explicit TCM endpoints.
