# TC-SIF-UI-008 · r1

com.erp.tests.ui.SupplierInvoiceFlowUiTest.kitCompositionPopupReturnsAndLatePartClosesInvoice · passed · 14548 мс

Ідентифікатор Allure `2213e729-1279-45b5-a8d2-599b3ef2830b`. Витяги містять лише дані тесту.

- API: отримати майно з Excel накладною як ADMIN · HTTP 201

Параметр request з Allure

```text
{senderStorageId=4176, items=[], kits=[{kits=[{invoiceLineIndex=0, serialNumber=IP83021846b00b-KIT, parts=[{inventoryNumbers=[], quantity=1, name=IP83021846b00b Модуль, parameters={}, categoryId=52, serialNumbers=[IP83021846b00b-M], role=Модуль, received=true}, {inventoryNumbers=[], quantity=1, name=IP83021846b00b Живлення, parameters={}, categoryId=52, serialNumbers=[], role=Живлення, received=false}]}], templateAction=KEEP, provider=VOLUNTEER, specificationVersion=1, specificationId=6}], invoiceNumber=IP83021846b00b-equipment, storageId=4175, supplierInvoice={lines=[{equipmentModelId=1120, amount=1, kind=EQUIPMENT}], serviceIds=[4177], documentDate=2026-12-29, number=IP83021846b00b-ui-kit}}
```


## Стан до очищення

**Equipment receipt** · `df849057`

```json
{"supplierInvoiceId": 6, "kit": {"id": 3790, "serialNumber": "IP83021846b00b-KIT", "complete": false, "specification": 1, "expected": [{"id": 6, "role": "Живлення", "receivedEquipmentId": null}], "units": [{"id": 3789, "kitItemName": "Модуль", "serialNumber": "IP83021846b00b-M"}]}}
```

![TC-SIF-UI-008 — frozen kit composition in receipt popup](r1-f9a1c242-364a-4a32-9f33-e3e3e0e3f05b-attachment.png)

![TC-SIF-UI-008 — late part confirmation](r1-04a8c81a-d34f-4de3-b00d-37083c02833a-attachment.png)

**UI late kit part response** · `726f57cc`

```json
{"id": 3790, "serialNumber": "IP83021846b00b-KIT", "complete": true, "specification": 1, "expected": [{"id": 6, "role": "Живлення", "receivedEquipmentId": 3791}], "units": [{"id": 3789, "kitItemName": "Модуль", "serialNumber": "IP83021846b00b-M"}, {"id": 3791, "kitItemName": "Живлення", "serialNumber": "IP83021846b00b-LATE"}]}
```

**SUPPLIER_INVOICE_GET** · `e3006a33`

```json
{"id": 6, "status": "CLOSED", "matched": 1.0, "matches": [{"equipmentId": 3790, "relocationId": 30230, "amount": 1.0}], "incompleteKits": []}
```

![TC-SIF-UI-008 - final state](r1-7a53c0dd-2e87-457f-9829-278e88fd8255-attachment.png)

## Cleanup · passed

- Supplier flow cleanup · invoices=[6]; service=4177; errors=0
- Cleanup resource 5586 · active=false
- Cleanup resource 5587 · active=false
- Cleanup storage 4174 · active=false
- Cleanup storage 4175 · active=false
- Cleanup storage 4176 · active=false
