# Actual execution ui4

TestNG: total=21; passed=19; failed=2; skipped=0.

Configuration failures/skips: 0

## TC-MAN-INV-API-002 — PASS

[TC-MAN-INV-API-002] overstockDraftIsListedWithoutNumberOrPrint




## TC-MAN-INV-API-003 — PASS

[TC-MAN-INV-API-003] invoicePermissionFollowsLocationScope




## TC-MAN-INV-API-008 — PASS

[TC-MAN-INV-API-008] generatedEditRemovesAndRecreatesReturnDocument



- [Зворотня після редагування](evidence-ui4/TC-MAN-INV-API-008-b12b6347-acc1-4429-aa66-e288cf9ab1e7-attachment.pdf)
- [Накладна після редагування](evidence-ui4/TC-MAN-INV-API-008-85a73798-69cc-4dbc-b474-4ad4f658c670-attachment.pdf)
- [Зворотня після редагування](evidence-ui4/TC-MAN-INV-API-008-22c822e7-09d3-4dd3-a4e2-781ae3969025-attachment.pdf)

## TC-MAN-INV-API-011 — PASS

[TC-MAN-INV-API-011] concurrentEditsKeepOneCompleteSnapshotAndMatchingDocuments




Concurrent PUT intervals

```text
175297302374900-175298054276200 HTTP 200
175297302348000-175297953530800 HTTP 200
```


Concurrent PUT intervals

```text
175299622422600-175300489721800 HTTP 200
175299622407700-175300545726300 HTTP 409
```

- [Накладна після редагування](evidence-ui4/TC-MAN-INV-API-011-0848a4d7-3db5-4b64-a138-aa929576b807-attachment.pdf)
- [Зворотня після редагування](evidence-ui4/TC-MAN-INV-API-011-a03414f7-4191-4b82-9b09-5d957ca52b9f-attachment.pdf)

## TC-MAN-INV-API-001 — PASS

[TC-MAN-INV-API-001] draftPersistsOptionalFreeTextAndAllowsClearing




## TC-MAN-INV-UI-001 — PASS

[TC-MAN-INV-UI-001] draftFormSupportsFreeTextAndEmptyPeople



- [TC-MAN-INV-UI-001 — довільний текст у полях](evidence-ui4/TC-MAN-INV-UI-001-09136489-e8d2-45b0-a440-3e18933d773b-attachment.png)
- [TC-MAN-INV-UI-001 — опційні порожні поля](evidence-ui4/TC-MAN-INV-UI-001-1f9ffd96-94ff-4e0c-a583-2e3fadb20749-attachment.png)
- [TC-MAN-INV-UI-001 - final state](evidence-ui4/TC-MAN-INV-UI-001-86a75fe6-6c80-4acc-aae2-f54160a91ac4-attachment.png)

## TC-MAN-INV-API-010 — PASS

[TC-MAN-INV-API-010] editingCannotCrossAssignedLocationScope




## TC-MAN-INV-API-007 — PASS

[TC-MAN-INV-API-007] generatedEditKeepsNumberAndRegeneratesBothDocuments



- [Накладна після редагування](evidence-ui4/TC-MAN-INV-API-007-a4afeae8-63c7-4d1f-b33f-53328d93f8ae-attachment.pdf)
- [Зворотня після редагування](evidence-ui4/TC-MAN-INV-API-007-376e6f19-51a4-4b98-8439-fcf1ca478106-attachment.pdf)
- [Накладна після редагування](evidence-ui4/TC-MAN-INV-API-007-bf05433b-a658-4964-aad2-47cddb64bb35-attachment.pdf)
- [Зворотня після редагування](evidence-ui4/TC-MAN-INV-API-007-b2897093-d086-48aa-8b77-faa0e6dea101-attachment.pdf)

## TC-MAN-INV-UI-008 — FAIL

[TC-MAN-INV-UI-008] deletingInvoiceRowPersistsOnlyRemainingResources

Locator expected to have count: 3
Received: 12

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=/relocation-invoice-form-row-\\d+/]")
    3 × locator resolved to 0 elements
      - unexpected value "0"
    5 × locator resolved to 12 elements
      - unexpected value "12"

- [TC-MAN-INV-UI-008 - failure](evidence-ui4/TC-MAN-INV-UI-008-777793a0-9ced-44b0-99c5-e4e0ec27bed1-attachment.png)

## TC-MAN-INV-API-005 — PASS

[TC-MAN-INV-API-005] lateReturnPersistsFreeTextAndPrintsA4WithoutQuantity



- [Накладна](evidence-ui4/TC-MAN-INV-API-005-b7f63b74-ee76-44a6-8098-3bb43c0fbdbd-attachment.pdf)
- [Зворотня накладна](evidence-ui4/TC-MAN-INV-API-005-814da771-fbb9-45e5-8081-60db0b909973-attachment.pdf)

## TC-MAN-INV-API-006 — PASS

[TC-MAN-INV-API-006] concurrentGenerationUsesUniqueNumbersAndRejectsDoubleSubmit




Client requests in ns

```text
7255: 175305554008300-175305998273500 (200)
7256: 175305553972900-175306151311800 (200)
```


Client requests in ns

```text
7257: 175309437419900-175309931190600 (409)
7257: 175309437396800-175309890374500 (200)
```


## TC-MAN-INV-API-009 — PASS

[TC-MAN-INV-API-009] invalidEditsPreserveSnapshotDocumentsAndSibling




## TC-MAN-INV-UI-005 — PASS

[TC-MAN-INV-UI-005] journalFiltersAndExpandsResources



- [TC-MAN-INV-UI-005 — розгорнутий перелік ресурсів](evidence-ui4/TC-MAN-INV-UI-005-442fc35d-f86a-42b3-bd45-4bf1a1911f3e-attachment.png)
- [TC-MAN-INV-UI-005 - final state](evidence-ui4/TC-MAN-INV-UI-005-190ff763-abd7-4900-987f-61771217ed50-attachment.png)

## TC-MAN-INV-UI-010 — PASS

[TC-MAN-INV-UI-010] calendarEditsPersistIssueAndReturnDates



- [TC-MAN-INV-UI-010 — DRAFT календар дати видачі](evidence-ui4/TC-MAN-INV-UI-010-f4021caa-3a8b-4b06-8796-1ef998e79f7f-attachment.png)
- [TC-MAN-INV-UI-010 — DRAFT календар дати повернення](evidence-ui4/TC-MAN-INV-UI-010-60cc094a-4af4-4b9a-a54b-abc52885a3ed-attachment.png)
- [TC-MAN-INV-UI-010 — DRAFT обидві дати до збереження](evidence-ui4/TC-MAN-INV-UI-010-255b37b4-7aaf-43fa-a0af-b6a5a2c36d26-attachment.png)
- [TC-MAN-INV-UI-010 — DRAFT дати після reload](evidence-ui4/TC-MAN-INV-UI-010-0735156d-e792-4d08-ad79-2a7e91095222-attachment.png)
- [TC-MAN-INV-UI-010 — GENERATED календар дати видачі](evidence-ui4/TC-MAN-INV-UI-010-7de616eb-5e4c-4740-8ea5-b3e583073b1c-attachment.png)
- [TC-MAN-INV-UI-010 — GENERATED календар дати повернення](evidence-ui4/TC-MAN-INV-UI-010-d72fa641-4af3-4cd3-8b90-c3cf69d4534f-attachment.png)
- [TC-MAN-INV-UI-010 — GENERATED обидві дати до збереження](evidence-ui4/TC-MAN-INV-UI-010-f304aff7-e69a-4abf-a2ed-41e0c27e03cd-attachment.png)
- [TC-MAN-INV-UI-010 — GENERATED дати після reload](evidence-ui4/TC-MAN-INV-UI-010-ceef9a91-ad11-4ebe-a059-796f55a4e5c3-attachment.png)
- [TC-MAN-INV-UI-010 - final state](evidence-ui4/TC-MAN-INV-UI-010-f2267601-440f-42f9-a6cd-7c135518729c-attachment.png)

## TC-MAN-INV-UI-007 — PASS

[TC-MAN-INV-UI-007] draftEditReplacesAndAddsResourcesWithoutCreatingAnotherInvoice



- [TC-MAN-INV-UI-007 — заміна й додавання ресурсу](evidence-ui4/TC-MAN-INV-UI-007-7fbdd018-ed96-4ce7-9e41-f1dd26075c4c-attachment.png)
- [TC-MAN-INV-UI-007 — повторне відкриття чернетки](evidence-ui4/TC-MAN-INV-UI-007-2f019122-efa8-4b20-9b72-3ce92412637f-attachment.png)
- [TC-MAN-INV-UI-007 - final state](evidence-ui4/TC-MAN-INV-UI-007-994ddf87-4810-4d22-b3f4-630218039732-attachment.png)

## TC-MAN-INV-UI-003 — PASS

[TC-MAN-INV-UI-003] copyDraftRebuildsDefaultsAndValidatesAvailableStock



- [TC-MAN-INV-UI-003 — копія накладної](evidence-ui4/TC-MAN-INV-UI-003-814cec82-e7fb-419f-97a9-e91e3303793e-attachment.png)
- [TC-MAN-INV-UI-003 — журнал після скасування](evidence-ui4/TC-MAN-INV-UI-003-b41c9a1a-ad5b-4743-9d31-f03cdeda66d2-attachment.png)
- [TC-MAN-INV-UI-003 — збережена чернетка в журналі](evidence-ui4/TC-MAN-INV-UI-003-1590d16b-3e23-4d95-9cdf-1525ea369fd7-attachment.png)
- [TC-MAN-INV-UI-003 - final state](evidence-ui4/TC-MAN-INV-UI-003-ab805d55-fc51-4717-93f3-ad0e0a2137ea-attachment.png)

## TC-MAN-INV-API-004 — PASS

[TC-MAN-INV-API-004] generationRechecksStockAndKeepsInvoiceAtExactBalance




## TC-MAN-INV-UI-004 — PASS

[TC-MAN-INV-UI-004] emptyPeopleAllowGenerationAndBothPrintActions



- [TC-MAN-INV-UI-004 — зворотня без відповідального](evidence-ui4/TC-MAN-INV-UI-004-23b0af7f-7fa7-41e6-bfae-545bd58c0377-attachment.png)
- [TC-MAN-INV-UI-004 - final state](evidence-ui4/TC-MAN-INV-UI-004-2983230d-66db-4cee-8ba0-5302b08fcac4-attachment.png)

## TC-MAN-INV-UI-006 — PASS

[TC-MAN-INV-UI-006] generatedInvoiceCanBeEditedAndCancelledWithoutChangingNumber



- [TC-MAN-INV-UI-006 — редагування GENERATED і перевищення запасу](evidence-ui4/TC-MAN-INV-UI-006-0a90a05d-161b-4287-894f-80818a6aaa4e-attachment.png)
- [TC-MAN-INV-UI-006 — нові дані перед PUT](evidence-ui4/TC-MAN-INV-UI-006-305fa253-d7a2-4fdf-835c-004f3d674595-attachment.png)
- [TC-MAN-INV-UI-006 — збережені дані після reload](evidence-ui4/TC-MAN-INV-UI-006-ad8fae1f-4f68-437c-906b-ef08b2842193-attachment.png)
- [TC-MAN-INV-UI-006 - final state](evidence-ui4/TC-MAN-INV-UI-006-31d3954c-73fc-4159-8bec-ba3761b2ae81-attachment.png)

## TC-MAN-INV-UI-009 — FAIL

[TC-MAN-INV-UI-009] cancellingDraftEditDiscardsAllUnsavedChanges

Locator expected to have count: 3
Received: 12

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=/relocation-invoice-form-row-\\d+/]")
    3 × locator resolved to 0 elements
      - unexpected value "0"
    6 × locator resolved to 12 elements
      - unexpected value "12"

- [TC-MAN-INV-UI-009 - failure](evidence-ui4/TC-MAN-INV-UI-009-05c681c0-be47-4b48-8e6e-f33e3be27a31-attachment.png)

## TC-MAN-INV-UI-002 — PASS

[TC-MAN-INV-UI-002] overstockShowsValidationAndStillSavesDraft



- [TC-MAN-INV-UI-002 — перевищення залишку](evidence-ui4/TC-MAN-INV-UI-002-3e8110da-3956-4669-b391-4dc7486d61e7-attachment.png)
- [TC-MAN-INV-UI-002 - final state](evidence-ui4/TC-MAN-INV-UI-002-71340fb6-57fe-463e-a680-a47145280ddf-attachment.png)
