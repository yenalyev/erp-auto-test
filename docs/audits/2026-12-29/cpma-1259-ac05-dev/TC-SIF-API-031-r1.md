# TC-SIF-API-031 · r1

com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.concurrentLatePartsPreserveAgreedKit · passed · 15120 мс

Ідентифікатор Allure `4f3cd7d4-37a5-44a9-a2c8-6fd48c2bf759`. Витяги містять лише дані тесту.

- API: отримати майно з Excel накладною як ADMIN · HTTP 201

Параметр request з Allure

```text
{senderStorageId=4156, items=[], kits=[{kits=[{invoiceLineIndex=0, serialNumber=IP720ef3d3e330-KIT, parts=[{received=true, serialNumbers=[IP720ef3d3e330-MODULE], role=Модуль, quantity=1, categoryId=48, inventoryNumbers=[], name=IP720ef3d3e330 Модуль}, {received=false, serialNumbers=[], role=Блок живлення, quantity=1, categoryId=48, inventoryNumbers=[], name=IP720ef3d3e330 Блок живлення}, {received=false, serialNumbers=[], role=Кабель, quantity=1, categoryId=48, inventoryNumbers=[], name=IP720ef3d3e330 Кабель}, {received=false, serialNumbers=[], role=Антена, quantity=1, categoryId=48, inventoryNumbers=[], name=IP720ef3d3e330 Антена}]}], name=IP720ef3d3e330 без шаблону, provider=VOLUNTEER, templateAction=KEEP}], invoiceNumber=IP720ef3d3e330-equipment, storageId=4155, supplierInvoice={lines=[{units=[{serialNumber=IP720ef3d3e330-KIT}], kind=UNKNOWN, accResourceId=IP720ef3d3e330 без шаблону, amount=1}], serviceIds=[4157], documentDate=2026-12-29, number=IP720ef3d3e330-no-template}}
```

- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ADMIN · HTTP 400
- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ADMIN · HTTP 200
- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ADMIN · HTTP 200
- API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map&lt;String, Object> as ADMIN · HTTP 200

## Стан до очищення

**Equipment receipt** · `f4ced13f`

```json
{"supplierInvoiceId": 3, "kit": {"id": 3776, "serialNumber": "IP720ef3d3e330-KIT", "complete": false, "specification": null, "expected": [{"id": 1, "role": "Блок живлення", "receivedEquipmentId": null}, {"id": 2, "role": "Кабель", "receivedEquipmentId": null}, {"id": 3, "role": "Антена", "receivedEquipmentId": null}], "units": [{"id": 3775, "kitItemName": "Модуль", "serialNumber": "IP720ef3d3e330-MODULE"}]}}
```

**EQUIPMENT_KIT_GET_BY_ID** · `17b0424c`

```json
{"id": 3776, "serialNumber": "IP720ef3d3e330-KIT", "complete": false, "specification": null, "expected": [{"id": 1, "role": "Блок живлення", "receivedEquipmentId": null}, {"id": 2, "role": "Кабель", "receivedEquipmentId": null}, {"id": 3, "role": "Антена", "receivedEquipmentId": null}], "units": [{"id": 3775, "kitItemName": "Модуль", "serialNumber": "IP720ef3d3e330-MODULE"}]}
```

**EQUIPMENT_KIT_GET_BY_ID** · `7831e64a`

```json
{"id": 3776, "serialNumber": "IP720ef3d3e330-KIT", "complete": false, "specification": null, "expected": [{"id": 1, "role": "Блок живлення", "receivedEquipmentId": null}, {"id": 2, "role": "Кабель", "receivedEquipmentId": null}, {"id": 3, "role": "Антена", "receivedEquipmentId": null}], "units": [{"id": 3775, "kitItemName": "Модуль", "serialNumber": "IP720ef3d3e330-MODULE"}]}
```

**SUPPLIER_INVOICE_GET** · `9be7fb40`

```json
{"id": 3, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3776, "relocationId": 30219, "amount": 1.0}], "incompleteKits": [{"kitId": 3776, "missingParts": ["Блок живлення", "Кабель", "Антена"]}]}
```

```text
overlapNs=655570600
IP720ef3d3e330-PSU-A startNs=1507477961227000 endNs=1507478654953800 HTTP 400
IP720ef3d3e330-PSU-B startNs=1507477961199300 endNs=1507478616797600 HTTP 200
```

**EQUIPMENT_KIT_GET_BY_ID** · `da501b84`

```json
{"id": 3776, "serialNumber": "IP720ef3d3e330-KIT", "complete": false, "specification": null, "expected": [{"id": 1, "role": "Блок живлення", "receivedEquipmentId": 3777}, {"id": 2, "role": "Кабель", "receivedEquipmentId": null}, {"id": 3, "role": "Антена", "receivedEquipmentId": null}], "units": [{"id": 3775, "kitItemName": "Модуль", "serialNumber": "IP720ef3d3e330-MODULE"}, {"id": 3777, "kitItemName": "Блок живлення", "serialNumber": "IP720ef3d3e330-PSU-B"}]}
```

**SUPPLIER_INVOICE_GET** · `e6338881`

```json
{"id": 3, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3776, "relocationId": 30219, "amount": 1.0}], "incompleteKits": [{"kitId": 3776, "missingParts": ["Кабель", "Антена"]}]}
```

```text
overlapNs=676643800
IP720ef3d3e330-CABLE startNs=1507480438344500 endNs=1507481286296400 HTTP 200
IP720ef3d3e330-ANT startNs=1507480438315500 endNs=1507481114988300 HTTP 200
```

**EQUIPMENT_KIT_GET_BY_ID** · `ff4ea41a`

```json
{"id": 3776, "serialNumber": "IP720ef3d3e330-KIT", "complete": true, "specification": null, "expected": [{"id": 1, "role": "Блок живлення", "receivedEquipmentId": 3777}, {"id": 2, "role": "Кабель", "receivedEquipmentId": 3779}, {"id": 3, "role": "Антена", "receivedEquipmentId": 3778}], "units": [{"id": 3775, "kitItemName": "Модуль", "serialNumber": "IP720ef3d3e330-MODULE"}, {"id": 3777, "kitItemName": "Блок живлення", "serialNumber": "IP720ef3d3e330-PSU-B"}, {"id": 3778, "kitItemName": "Антена", "serialNumber": "IP720ef3d3e330-ANT"}, {"id": 3779, "kitItemName": "Кабель", "serialNumber": "IP720ef3d3e330-CABLE"}]}
```

**SUPPLIER_INVOICE_GET** · `00cc0202`

```json
{"id": 3, "status": "CLOSED", "matched": 1.0, "matches": [{"equipmentId": 3776, "relocationId": 30219, "amount": 1.0}], "incompleteKits": []}
```

## Cleanup · passed

- Supplier flow cleanup · invoices=[3]; service=4157; errors=0
- Cleanup resource 5580 · active=false
- Cleanup resource 5581 · active=false
- Cleanup storage 4151 · active=false
- Cleanup storage 4155 · active=false
- Cleanup storage 4156 · active=false
