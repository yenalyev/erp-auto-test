# TC-SIF-UI-021 · r1

com.erp.tests.ui.SupplierInvoiceFlowUiTest.receivePlainKitAndCompleteInvoiceThroughUi · passed · 25581 мс

Ідентифікатор Allure `26fdd109-260c-47fb-a1e4-97b5d2b27f16`. Витяги містять лише дані тесту.


## Стан до очищення

![TC-SIF-UI-021 — без шаблону, одна з двох складових прийнята](r1-abb726cf-32cf-485a-9f6e-845c22683b38-attachment.png)

Приймання комплекту · HTTP 201

**Equipment receipt** · `821a5b2a`

```json
{"supplierInvoiceId": 8, "kit": {"id": 3796, "serialNumber": "IPd271f90cfab3-KIT", "complete": false, "specification": null, "expected": [{"id": 8, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3795, "kitItemName": "Модуль", "serialNumber": "IPd271f90cfab3-MODULE"}]}}
```

![TC-SIF-UI-021 — відкрита накладна, неповний комплект](r1-8a284734-f4f2-4f23-a7c1-8b49e66a48a3-attachment.png)

![TC-SIF-UI-021 — погоджений склад до доукомплектування](r1-bf8e9933-e451-41aa-bc75-099fad2b5c61-attachment.png)

![TC-SIF-UI-021 — підтвердження приймання складової](r1-1239b84b-5bb2-443d-b0a7-d78e611fcad3-attachment.png)

![TC-SIF-UI-021 — накладна автоматично закрита](r1-1579a718-a3d6-4026-814d-a77e0b732f15-attachment.png)

![TC-SIF-UI-021 — обидві складові прийнято до того самого комплекту](r1-b7cfdd78-5613-4c64-a493-1b3868721891-attachment.png)

![TC-SIF-UI-021 - final state](r1-f308ea43-44a7-4274-915a-a9c7d01238ab-attachment.png)

**EQUIPMENT_KIT_GET_BY_ID** · `389ccffa`

```json
{"id": 3796, "serialNumber": "IPd271f90cfab3-KIT", "complete": false, "specification": null, "expected": [{"id": 8, "role": "Блок живлення", "receivedEquipmentId": null}], "units": [{"id": 3795, "kitItemName": "Модуль", "serialNumber": "IPd271f90cfab3-MODULE"}]}
```

**SUPPLIER_INVOICE_GET** · `547d16bf`

```json
{"id": 8, "status": "ENTERED", "matched": 1.0, "matches": [{"equipmentId": 3796, "relocationId": 30234, "amount": 1.0}], "incompleteKits": [{"kitId": 3796, "missingParts": ["Блок живлення"]}]}
```

**UI late kit part response** · `63a17d96`

```json
{"id": 3796, "serialNumber": "IPd271f90cfab3-KIT", "complete": true, "specification": null, "expected": [{"id": 8, "role": "Блок живлення", "receivedEquipmentId": 3797}], "units": [{"id": 3795, "kitItemName": "Модуль", "serialNumber": "IPd271f90cfab3-MODULE"}, {"id": 3797, "kitItemName": "Блок живлення", "serialNumber": "IPd271f90cfab3-LATE"}]}
```

Приймання очікуваної складової · HTTP 200

**EQUIPMENT_KIT_GET_BY_ID** · `7873bfae`

```json
{"id": 3796, "serialNumber": "IPd271f90cfab3-KIT", "complete": true, "specification": null, "expected": [{"id": 8, "role": "Блок живлення", "receivedEquipmentId": 3797}], "units": [{"id": 3795, "kitItemName": "Модуль", "serialNumber": "IPd271f90cfab3-MODULE"}, {"id": 3797, "kitItemName": "Блок живлення", "serialNumber": "IPd271f90cfab3-LATE"}]}
```

**SUPPLIER_INVOICE_GET** · `d8d820d1`

```json
{"id": 8, "status": "CLOSED", "matched": 1.0, "matches": [{"equipmentId": 3796, "relocationId": 30234, "amount": 1.0}], "incompleteKits": []}
```

## Cleanup · passed

- Supplier flow cleanup · invoices=[8]; service=4185; errors=0
- Cleanup resource 5590 · active=false
- Cleanup resource 5591 · active=false
- Cleanup storage 4182 · active=false
- Cleanup storage 4183 · active=false
- Cleanup storage 4184 · active=false
