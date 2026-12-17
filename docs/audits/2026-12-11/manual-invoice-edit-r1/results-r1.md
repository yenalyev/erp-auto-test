# Actual execution r1

TestNG: total=18; passed=14; failed=4; skipped=0.

Configuration failures/skips: 0

## TC-MAN-INV-UI-007 — PASS

[TC-MAN-INV-UI-007] draftEditReplacesAndAddsResourcesWithoutCreatingAnotherInvoice



- [TC-MAN-INV-UI-007 — заміна й додавання ресурсу](evidence-r1/TC-MAN-INV-UI-007-b3c26f20-02f7-4ae7-9e37-5c4c32428ba7-attachment.png)
- [TC-MAN-INV-UI-007 — повторне відкриття чернетки](evidence-r1/TC-MAN-INV-UI-007-3fd99834-7a89-40e9-90a6-f9e84511f97f-attachment.png)
- [TC-MAN-INV-UI-007 - final state](evidence-r1/TC-MAN-INV-UI-007-da6cee54-a2a8-44c9-80c1-c22ce39791cb-attachment.png)

## TC-MAN-INV-API-008 — FAIL

[TC-MAN-INV-API-008] generatedEditRemovesAndRecreatesReturnDocument


expected: ManualInvoiceResponse[id=7225, number=НК-0019, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Видавець Е-19, returnRequired=false, returnDate=null, returnResponsible=null, returnNumber=null, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=2.0, unit=шт]]]
 but was: ManualInvoiceResponse[id=7225, number=НК-0019, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Видавець Е-19, returnRequired=false, returnDate=null, returnResponsible=null, returnNumber=null, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=2.00000, unit=шт]]]

- [Зворотня після редагування](evidence-r1/TC-MAN-INV-API-008-4b01e00b-3cbe-49a7-97eb-dce27e28e55c-attachment.pdf)

## TC-MAN-INV-UI-002 — PASS

[TC-MAN-INV-UI-002] overstockShowsValidationAndStillSavesDraft



- [TC-MAN-INV-UI-002 — перевищення залишку](evidence-r1/TC-MAN-INV-UI-002-0f04077f-498b-4794-98a0-e9725d7e76cd-attachment.png)
- [TC-MAN-INV-UI-002 - final state](evidence-r1/TC-MAN-INV-UI-002-668844ff-3b36-47fb-9ae5-07697668ed42-attachment.png)

## TC-MAN-INV-API-004 — PASS

[TC-MAN-INV-API-004] generationRechecksStockAndKeepsInvoiceAtExactBalance




## TC-MAN-INV-API-002 — PASS

[TC-MAN-INV-API-002] overstockDraftIsListedWithoutNumberOrPrint




## TC-MAN-INV-UI-003 — PASS

[TC-MAN-INV-UI-003] copyDraftRebuildsDefaultsAndValidatesAvailableStock



- [TC-MAN-INV-UI-003 — копія накладної](evidence-r1/TC-MAN-INV-UI-003-8efe685b-098d-4d41-bbd1-58ba99ba9d58-attachment.png)
- [TC-MAN-INV-UI-003 — журнал після скасування](evidence-r1/TC-MAN-INV-UI-003-c283a47f-ac5c-4ebf-a10c-fd1fef668a0a-attachment.png)
- [TC-MAN-INV-UI-003 — збережена чернетка в журналі](evidence-r1/TC-MAN-INV-UI-003-8ab69478-2ae6-41d9-846e-faefbd1d7c81-attachment.png)
- [TC-MAN-INV-UI-003 - final state](evidence-r1/TC-MAN-INV-UI-003-d4228a11-380d-40b6-88af-fc591cd79330-attachment.png)

## TC-MAN-INV-UI-001 — PASS

[TC-MAN-INV-UI-001] draftFormSupportsFreeTextAndEmptyPeople



- [TC-MAN-INV-UI-001 — довільний текст у полях](evidence-r1/TC-MAN-INV-UI-001-dec877fa-7642-458d-9c49-1ade0983a74d-attachment.png)
- [TC-MAN-INV-UI-001 — опційні порожні поля](evidence-r1/TC-MAN-INV-UI-001-083b4a3a-b649-43e1-a020-093f2044b94a-attachment.png)
- [TC-MAN-INV-UI-001 - final state](evidence-r1/TC-MAN-INV-UI-001-2c7891ff-857a-42b7-b647-f247962a4876-attachment.png)

## TC-MAN-INV-UI-004 — PASS

[TC-MAN-INV-UI-004] emptyPeopleAllowGenerationAndBothPrintActions



- [TC-MAN-INV-UI-004 — зворотня без відповідального](evidence-r1/TC-MAN-INV-UI-004-a8ada0b0-d5c7-4d15-8887-7d67bdc1a83d-attachment.png)
- [TC-MAN-INV-UI-004 - final state](evidence-r1/TC-MAN-INV-UI-004-c0bf725c-646d-41a3-be6f-ffbc0ad8c368-attachment.png)

## TC-MAN-INV-API-005 — PASS

[TC-MAN-INV-API-005] lateReturnPersistsFreeTextAndPrintsA4WithoutQuantity



- [Накладна](evidence-r1/TC-MAN-INV-API-005-572961d9-1d3e-400f-8219-4454ce6d0316-attachment.pdf)
- [Зворотня накладна](evidence-r1/TC-MAN-INV-API-005-59891fc1-6585-4217-bbd6-09f8328fb732-attachment.pdf)

## TC-MAN-INV-UI-006 — PASS

[TC-MAN-INV-UI-006] generatedInvoiceCanBeEditedAndCancelledWithoutChangingNumber



- [TC-MAN-INV-UI-006 — редагування GENERATED і перевищення запасу](evidence-r1/TC-MAN-INV-UI-006-31ee070f-e85e-4a6d-b5ac-63dcedbabc07-attachment.png)
- [TC-MAN-INV-UI-006 — нові дані перед PUT](evidence-r1/TC-MAN-INV-UI-006-df86a57d-c596-4b5c-b120-f6120e2c99df-attachment.png)
- [TC-MAN-INV-UI-006 — збережені дані після reload](evidence-r1/TC-MAN-INV-UI-006-421fcf6c-c8bc-44f7-a5d4-ef0155be0ee3-attachment.png)
- [TC-MAN-INV-UI-006 - final state](evidence-r1/TC-MAN-INV-UI-006-b98101fa-9f54-43ab-aece-7417cc723d58-attachment.png)

## TC-MAN-INV-API-009 — FAIL

[TC-MAN-INV-API-009] invalidEditsPreserveSnapshotDocumentsAndSibling


expected: ManualInvoiceResponse[id=7227, number=НК-0021, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Незмінний видавець, returnRequired=true, returnDate=2026-12-11, returnResponsible=Незмінне повернення, returnNumber=НК-0021-П, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=8.0, unit=шт]]]
 but was: ManualInvoiceResponse[id=7227, number=НК-0021, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Незмінний видавець, returnRequired=true, returnDate=2026-12-11, returnResponsible=Незмінне повернення, returnNumber=НК-0021-П, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=8.00000, unit=шт]]]


## TC-MAN-INV-API-006 — PASS

[TC-MAN-INV-API-006] concurrentGenerationUsesUniqueNumbersAndRejectsDoubleSubmit




Client requests in ns

```text
7217: 173784452889200-173785100434300 (200)
7218: 173784452873100-173784928906700 (200)
```


Client requests in ns

```text
7219: 173788420427900-173788880271400 (409)
7219: 173788420412400-173788832699900 (200)
```


## TC-MAN-INV-UI-005 — PASS

[TC-MAN-INV-UI-005] journalFiltersAndExpandsResources



- [TC-MAN-INV-UI-005 — розгорнутий перелік ресурсів](evidence-r1/TC-MAN-INV-UI-005-fb5288d9-fd4d-4d42-bead-09c97b5f850b-attachment.png)
- [TC-MAN-INV-UI-005 - final state](evidence-r1/TC-MAN-INV-UI-005-9dd35881-b734-4d1f-a4fd-85cc8d9bba40-attachment.png)

## TC-MAN-INV-API-001 — PASS

[TC-MAN-INV-API-001] draftPersistsOptionalFreeTextAndAllowsClearing




## TC-MAN-INV-API-011 — PASS

[TC-MAN-INV-API-011] concurrentEditsKeepOneCompleteSnapshotAndMatchingDocuments




Concurrent PUT intervals

```text
173775802023100-173776926207200 HTTP 200
173775802016200-173776805819600 HTTP 200
```


Concurrent PUT intervals

```text
173778538638500-173779284754300 HTTP 200
173778538619100-173779387120300 HTTP 409
```

- [Накладна після редагування](evidence-r1/TC-MAN-INV-API-011-81b4539c-5844-4379-860e-c644f1d3bd94-attachment.pdf)
- [Зворотня після редагування](evidence-r1/TC-MAN-INV-API-011-fb81e5b1-3024-422c-8b1a-100656a19759-attachment.pdf)

## TC-MAN-INV-API-003 — PASS

[TC-MAN-INV-API-003] invoicePermissionFollowsLocationScope




## TC-MAN-INV-API-007 — FAIL

[TC-MAN-INV-API-007] generatedEditKeepsNumberAndRegeneratesBothDocuments


expected: ManualInvoiceResponse[id=7223, number=НК-0018, status=GENERATED, date=2026-12-10, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Новий видавець Ж-27, returnRequired=true, returnDate=2026-12-13, returnResponsible=Новий відповідальний Ф-38, returnNumber=НК-0018-П, items=[Item[resourceId=17848, name=manual-invoice-_1796997141401_T3, amount=3.625, unit=шт]]]
 but was: ManualInvoiceResponse[id=7223, number=НК-0018, status=GENERATED, date=2026-12-10, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Новий видавець Ж-27, returnRequired=true, returnDate=2026-12-13, returnResponsible=Новий відповідальний Ф-38, returnNumber=НК-0018-П, items=[Item[resourceId=17848, name=manual-invoice-_1796997141401_T3, amount=3.62500, unit=шт]]]

- [Накладна після редагування](evidence-r1/TC-MAN-INV-API-007-b69c54f6-b77e-46ef-95e6-31ad228b6e5e-attachment.pdf)
- [Зворотня після редагування](evidence-r1/TC-MAN-INV-API-007-8376c7d4-f576-42c3-a54a-9a74d3dbac7f-attachment.pdf)

## TC-MAN-INV-API-010 — FAIL

[TC-MAN-INV-API-010] editingCannotCrossAssignedLocationScope

[Create invoice draft: Access Denied] 
Expecting actual:
  403
to be in:
  [200, 201]


