# TC-SIF-UI-008 · r1

com.erp.tests.ui.SupplierInvoiceFlowUiTest.kitCompositionPopupReturnsAndLatePartClosesInvoice · passed · 30320 мс

Ідентифікатор Allure `f90cc7f1-5cbc-4df6-97b0-6c4f984d66aa`. Витяги містять лише дані тесту.

- API: отримати майно з Excel накладною як ADMIN · HTTP 201

Параметр request з Allure

```text
{kits=[{templateAction=KEEP, kits=[{serialNumber=IPf1f18b51a49f-KIT, invoiceLineIndex=0, parts=[{serialNumbers=[IPf1f18b51a49f-M], categoryId=53, parameters={}, name=IPf1f18b51a49f Модуль, quantity=1, inventoryNumbers=[], received=true, role=Модуль}, {serialNumbers=[], categoryId=53, parameters={}, name=IPf1f18b51a49f Живлення, quantity=1, inventoryNumbers=[], received=false, role=Живлення}]}], specificationId=7, specificationVersion=1, provider=VOLUNTEER}], items=[], senderStorageId=4180, storageId=4179, invoiceNumber=IPf1f18b51a49f-equipment, supplierInvoice={lines=[{amount=1, equipmentModelId=1123, kind=EQUIPMENT}], number=IPf1f18b51a49f-ui-kit, documentDate=2026-12-29, serviceIds=[4181]}}
```


## Стан до очищення

**Equipment receipt** · `1d842cc1`

```json
{"supplierInvoiceId": 7, "kit": {"id": 3793, "serialNumber": "IPf1f18b51a49f-KIT", "complete": false, "specification": 1, "expected": [{"id": 7, "role": "Живлення", "receivedEquipmentId": null}], "units": [{"id": 3792, "kitItemName": "Модуль", "serialNumber": "IPf1f18b51a49f-M"}]}}
```

![TC-SIF-UI-008 — frozen kit composition in receipt popup](r1-849e8033-6e13-4c12-bf30-93e88bdf3fc8-attachment.png)

![TC-SIF-UI-008 — підтвердження приймання складової](r1-12a7ecd4-fec8-4d21-a3ca-e458c89db4aa-attachment.png)

**SUPPLIER_INVOICE_GET** · `8e2902b7`

```json
{"id": 7, "status": "CLOSED", "matched": 1.0, "matches": [{"equipmentId": 3793, "relocationId": 30232, "amount": 1.0}], "incompleteKits": []}
```

![TC-SIF-UI-008 - final state](r1-3a1615b5-6402-4172-9490-f6159e268586-attachment.png)

**UI late kit part response** · `4399a18c`

```json
{"id": 3793, "serialNumber": "IPf1f18b51a49f-KIT", "complete": true, "specification": 1, "expected": [{"id": 7, "role": "Живлення", "receivedEquipmentId": 3794}], "units": [{"id": 3792, "kitItemName": "Модуль", "serialNumber": "IPf1f18b51a49f-M"}, {"id": 3794, "kitItemName": "Живлення", "serialNumber": "IPf1f18b51a49f-LATE"}]}
```

Приймання очікуваної складової · HTTP 200

## Cleanup · passed

- Supplier flow cleanup · invoices=[7]; service=4181; errors=0
- Cleanup resource 5588 · active=false
- Cleanup resource 5589 · active=false
- Cleanup storage 4178 · active=false
- Cleanup storage 4179 · active=false
- Cleanup storage 4180 · active=false
