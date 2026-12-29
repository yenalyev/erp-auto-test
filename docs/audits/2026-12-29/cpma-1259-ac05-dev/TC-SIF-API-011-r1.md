# TC-SIF-API-011 · r1

com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kitUsesReceivedTemplateVersionAndClosesAfterLatePart · passed · 8515 мс

Ідентифікатор Allure `8d54eb1b-6ad4-4705-86ec-0167ff3459da`. Витяги містять лише дані тесту.

- API: отримати майно з Excel накладною як ADMIN · HTTP 201

Параметр request з Allure

```text
{senderStorageId=4168, items=[], kits=[{kits=[{invoiceLineIndex=0, serialNumber=IPc79636a74988-KIT, parts=[{received=true, serialNumbers=[IPc79636a74988-MODULE], role=Модуль, quantity=1, categoryId=50, inventoryNumbers=[], name=IPc79636a74988 Модуль}, {received=false, serialNumbers=[], role=Блок живлення, quantity=1, categoryId=50, inventoryNumbers=[], name=IPc79636a74988 Блок живлення}]}], templateAction=KEEP, provider=VOLUNTEER, specificationVersion=1, specificationId=5}], invoiceNumber=IPc79636a74988-equipment, storageId=4167, supplierInvoice={lines=[{amount=1, accResourceId=IPc79636a74988 комплект, units=[{serialNumber=IPc79636a74988-KIT}], kind=EQUIPMENT, equipmentModelId=1114}], serviceIds=[4169], documentDate=2026-12-29, number=IPc79636a74988-kit}}
```

- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ADMIN · HTTP 200

## Стан до очищення

**Equipment receipt** · `ab1c27bf`

```json
{"supplierInvoiceId": 4, "kit": {"id": 3784, "serialNumber": "IPc79636a74988-KIT", "complete": false, "specification": 1, "expected": [{"id": 4, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3783, "kitItemName": "Модуль", "serialNumber": "IPc79636a74988-MODULE"}]}}
```

**SUPPLIER_INVOICE_GET** · `2ebfab87`

```json
{"id": 4, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3784, "relocationId": 30226, "amount": 1.0}], "incompleteKits": [{"kitId": 3784, "missingParts": ["Блок живлення"]}]}
```

**SUPPLIER_INVOICE_GET** · `874a94bd`

```json
{"id": 4, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3784, "relocationId": 30226, "amount": 1.0}], "incompleteKits": [{"kitId": 3784, "missingParts": ["Блок живлення"]}]}
```

**SUPPLIER_INVOICE_GET** · `0d7e9d66`

```json
{"id": 4, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3784, "relocationId": 30226, "amount": 1.0}], "incompleteKits": [{"kitId": 3784, "missingParts": ["Блок живлення"]}]}
```

**SUPPLIER_RECEIPT_DOCUMENTS** · `733fdbe7`

```json
{"relocationId": 30226, "templateVersion": 1, "parts": [{"role": "Модуль", "received": true, "equipmentId": 3783}, {"role": "Блок живлення", "received": false, "equipmentId": null}]}
```

**KIT_RECEIVE_PENDING_PART** · `738aca36`

```json
{"id": 3784, "serialNumber": "IPc79636a74988-KIT", "complete": true, "specification": 1, "expected": [{"id": 4, "role": "Блок живлення", "receivedEquipmentId": 3785}], "units": [{"id": 3783, "kitItemName": "Модуль", "serialNumber": "IPc79636a74988-MODULE"}, {"id": 3785, "kitItemName": "Блок живлення", "serialNumber": "IPc79636a74988-PSU"}]}
```

**SUPPLIER_INVOICE_GET** · `89150415`

```json
{"id": 4, "status": "CLOSED", "matched": 1.0, "matches": [{"equipmentId": 3784, "relocationId": 30226, "amount": 1.0}], "incompleteKits": []}
```

**SUPPLIER_RECEIPT_DOCUMENTS** · `93e36d8d`

```json
{"relocationId": 30226, "templateVersion": 1, "parts": [{"role": "Модуль", "received": true, "equipmentId": 3783}, {"role": "Блок живлення", "received": true, "equipmentId": 3785}]}
```

**SUPPLIER_INVOICE_HISTORY** · `ab7ffd36`

```json
["CLOSED", "PART_RECEIVED", "MATCH_ADDED", "ENTERED", "CREATED"]
```

## Cleanup · passed

- Supplier flow cleanup · invoices=[4]; service=4169; errors=0
- Cleanup resource 5582 · active=false
- Cleanup resource 5583 · active=false
- Cleanup storage 4166 · active=false
- Cleanup storage 4167 · active=false
- Cleanup storage 4168 · active=false
