# TC-SIF-API-012 · r1

com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart · passed · 9374 мс

Ідентифікатор Allure `65979b5e-36b9-4297-aa58-362d4b64e99b`. Витяги містять лише дані тесту.

- API: отримати майно з Excel накладною як ADMIN · HTTP 201

Параметр request з Allure

```text
{senderStorageId=4172, items=[], kits=[{kits=[{invoiceLineIndex=0, serialNumber=IP4ef80241947d-KIT, parts=[{received=true, serialNumbers=[IP4ef80241947d-MODULE], role=Модуль, quantity=1, categoryId=51, inventoryNumbers=[], name=IP4ef80241947d Модуль}, {received=false, serialNumbers=[], role=Блок живлення, quantity=1, categoryId=51, inventoryNumbers=[], name=IP4ef80241947d Блок живлення}]}], name=IP4ef80241947d без шаблону, provider=VOLUNTEER, templateAction=KEEP}], invoiceNumber=IP4ef80241947d-equipment, storageId=4171, supplierInvoice={lines=[{units=[{serialNumber=IP4ef80241947d-KIT}], kind=UNKNOWN, accResourceId=IP4ef80241947d без шаблону, amount=1}], serviceIds=[4173], documentDate=2026-12-29, number=IP4ef80241947d-no-template}}
```

- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ANONYMOUS · HTTP 401
- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ADMIN · HTTP 200

## Стан до очищення

**Equipment receipt** · `bebda126`

```json
{"supplierInvoiceId": 5, "kit": {"id": 3787, "serialNumber": "IP4ef80241947d-KIT", "complete": false, "specification": null, "expected": [{"id": 5, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3786, "kitItemName": "Модуль", "serialNumber": "IP4ef80241947d-MODULE"}]}}
```

**EQUIPMENT_KIT_GET_BY_ID** · `cb847970`

```json
{"id": 3787, "serialNumber": "IP4ef80241947d-KIT", "complete": false, "specification": null, "expected": [{"id": 5, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3786, "kitItemName": "Модуль", "serialNumber": "IP4ef80241947d-MODULE"}]}
```

**EQUIPMENT_KIT_GET_BY_ID** · `9ae97ce2`

```json
{"id": 3787, "serialNumber": "IP4ef80241947d-KIT", "complete": false, "specification": null, "expected": [{"id": 5, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3786, "kitItemName": "Модуль", "serialNumber": "IP4ef80241947d-MODULE"}]}
```

**SUPPLIER_INVOICE_GET** · `835703d5`

```json
{"id": 5, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3787, "relocationId": 30228, "amount": 1.0}], "incompleteKits": [{"kitId": 3787, "missingParts": ["Блок живлення"]}]}
```

**EQUIPMENT_KIT_GET_BY_ID** · `6fc27e48`

```json
{"id": 3787, "serialNumber": "IP4ef80241947d-KIT", "complete": false, "specification": null, "expected": [{"id": 5, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3786, "kitItemName": "Модуль", "serialNumber": "IP4ef80241947d-MODULE"}]}
```

**SUPPLIER_INVOICE_GET** · `e8a57b61`

```json
{"id": 5, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3787, "relocationId": 30228, "amount": 1.0}], "incompleteKits": [{"kitId": 3787, "missingParts": ["Блок живлення"]}]}
```

**KIT_RECEIVE_PENDING_PART** · `8bc19a1d`

```json
{"id": 3787, "serialNumber": "IP4ef80241947d-KIT", "complete": true, "specification": null, "expected": [{"id": 5, "role": "Блок живлення", "receivedEquipmentId": 3788}], "units": [{"id": 3786, "kitItemName": "Модуль", "serialNumber": "IP4ef80241947d-MODULE"}, {"id": 3788, "kitItemName": "Блок живлення", "serialNumber": "IP4ef80241947d-PSU"}]}
```

**EQUIPMENT_KIT_GET_BY_ID** · `9d71c886`

```json
{"id": 3787, "serialNumber": "IP4ef80241947d-KIT", "complete": true, "specification": null, "expected": [{"id": 5, "role": "Блок живлення", "receivedEquipmentId": 3788}], "units": [{"id": 3786, "kitItemName": "Модуль", "serialNumber": "IP4ef80241947d-MODULE"}, {"id": 3788, "kitItemName": "Блок живлення", "serialNumber": "IP4ef80241947d-PSU"}]}
```

**SUPPLIER_INVOICE_GET** · `1782b245`

```json
{"id": 5, "status": "CLOSED", "matched": 1.0, "matches": [{"equipmentId": 3787, "relocationId": 30228, "amount": 1.0}], "incompleteKits": []}
```

## Cleanup · passed

- Supplier flow cleanup · invoices=[5]; service=4173; errors=0
- Cleanup resource 5584 · active=false
- Cleanup resource 5585 · active=false
- Cleanup storage 4170 · active=false
- Cleanup storage 4171 · active=false
- Cleanup storage 4172 · active=false
