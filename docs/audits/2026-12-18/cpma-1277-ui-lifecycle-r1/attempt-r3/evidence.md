# UI screenshots and business evidence

# [TC-DIS-COMP-UI-003] uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing — passed

## TC-DIS-COMP-UI-003 — створення окремих партій перед lifecycle

![TC-DIS-COMP-UI-003 — створення окремих партій перед lifecycle](screenshot-1.png)

Browser create response:

```text
[{"id":17350,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-2.png)

## TC-DIS-COMP-UI-003 — редагування обсягу 3.5 зі збереженими номерами

![TC-DIS-COMP-UI-003 — редагування обсягу 3.5 зі збереженими номерами](screenshot-3.png)

Browser update response:

```text
{"id":17350,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":0.5,"totalAmount":1.75,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":1.5,"totalAmount":5.25,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-4.png)

## TC-DIS-COMP-UI-003 — збережені партії після зміни 3.5 і reload

![TC-DIS-COMP-UI-003 — збережені партії після зміни 3.5 і reload](screenshot-5.png)

## TC-DIS-COMP-UI-003 — скасоване видалення зберігає розбір

![TC-DIS-COMP-UI-003 — скасоване видалення зберігає розбір](screenshot-6.png)

Browser delete response:

```text
HTTP 200

```

## TC-DIS-COMP-UI-003 — розбір відсутній після видалення й reload

![TC-DIS-COMP-UI-003 — розбір відсутній після видалення й reload](screenshot-7.png)

## TC-DIS-COMP-UI-003 — видалення відредагованого розбору — залишки після UI-операції

![TC-DIS-COMP-UI-003 — видалення відредагованого розбору — залишки після UI-операції](screenshot-8.png)

## TC-DIS-COMP-UI-003 - final state

![TC-DIS-COMP-UI-003 - final state](screenshot-9.png)

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-2=d2f9349e-1609-4f47-96bd-afb81795ca88
Р-18.12.2026-18922-2=cad62132-3300-411b-8499-e44245e5e116
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17350,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62565,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"d2f9349e-1609-4f47-96bd-afb81795ca88","batchNumber":"Р-18.12.2026-18921-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62566,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"cad62132-3300-411b-8499-e44245e5e116","batchNumber":"Р-18.12.2026-18922-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62565,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"d2f9349e-1609-4f47-96bd-afb81795ca88","batchNumber":"Р-18.12.2026-18921-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62566,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"cad62132-3300-411b-8499-e44245e5e116","batchNumber":"Р-18.12.2026-18922-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-2=d2f9349e-1609-4f47-96bd-afb81795ca88
Р-18.12.2026-18922-2=cad62132-3300-411b-8499-e44245e5e116
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17350,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62565,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"d2f9349e-1609-4f47-96bd-afb81795ca88","batchNumber":"Р-18.12.2026-18921-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62566,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"cad62132-3300-411b-8499-e44245e5e116","batchNumber":"Р-18.12.2026-18922-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62565,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"d2f9349e-1609-4f47-96bd-afb81795ca88","batchNumber":"Р-18.12.2026-18921-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62566,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"cad62132-3300-411b-8499-e44245e5e116","batchNumber":"Р-18.12.2026-18922-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17350,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,75 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 96,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 5,25 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,75 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 96,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 5,25 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62565,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"d2f9349e-1609-4f47-96bd-afb81795ca88","batchNumber":"Р-18.12.2026-18921-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62566,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"cad62132-3300-411b-8499-e44245e5e116","batchNumber":"Р-18.12.2026-18922-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble [default] → void as ADMIN with query params — `passed`.

```text
{"content":[{"id":17350,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,75 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 96,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 5,25 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62565,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"d2f9349e-1609-4f47-96bd-afb81795ca88","batchNumber":"Р-18.12.2026-18921-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62566,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"cad62132-3300-411b-8499-e44245e5e116","batchNumber":"Р-18.12.2026-18922-2","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble [default] → void as ADMIN with query params — `passed`.

```text
{"content":[{"id":17350,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18921-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18922-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"field":null,"messages":["Розбирання не знайдено. Можливо, його вже видалили"]}
```

API step: API Request: GET /api/v1/disassemble [default] → void as ADMIN with query params — `passed`.

```text
{"content":[],"page":{"size":100,"number":0,"totalElements":0,"totalPages":0}}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[]
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

UI stock exact resource:

```text
dis-components-0f2a41ce-input-_1797581675688_T1 = 100.0
```

UI stock exact resource:

```text
dis-components-0f2a41ce-control-_1797581676940_T1 = 7.0
```

# [TC-DIS-COMP-UI-002] uiEditKeepsComponentBatchesAndRecalculatesStock — passed

## TC-DIS-COMP-UI-002 — створення окремих партій перед lifecycle

![TC-DIS-COMP-UI-002 — створення окремих партій перед lifecycle](screenshot-10.png)

Browser create response:

```text
[{"id":17351,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-11.png)

## TC-DIS-COMP-UI-002 — редагування обсягу 3.5 зі збереженими номерами

![TC-DIS-COMP-UI-002 — редагування обсягу 3.5 зі збереженими номерами](screenshot-12.png)

Browser update response:

```text
{"id":17351,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":0.5,"totalAmount":1.75,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":1.5,"totalAmount":5.25,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-13.png)

## TC-DIS-COMP-UI-002 — збережені партії після зміни 3.5 і reload

![TC-DIS-COMP-UI-002 — збережені партії після зміни 3.5 і reload](screenshot-14.png)

## TC-DIS-COMP-UI-002 — збільшення до 3.5 — залишки після UI-операції

![TC-DIS-COMP-UI-002 — збільшення до 3.5 — залишки після UI-операції](screenshot-15.png)

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-16.png)

## TC-DIS-COMP-UI-002 — редагування обсягу 1 зі збереженими номерами

![TC-DIS-COMP-UI-002 — редагування обсягу 1 зі збереженими номерами](screenshot-17.png)

Browser update response:

```text
{"id":17351,"amount":1,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":0.5,"totalAmount":0.5,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":1.5,"totalAmount":1.5,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-18.png)

## TC-DIS-COMP-UI-002 — збережені партії після зміни 1 і reload

![TC-DIS-COMP-UI-002 — збережені партії після зміни 1 і reload](screenshot-19.png)

## TC-DIS-COMP-UI-002 — зменшення до 1 — залишки після UI-операції

![TC-DIS-COMP-UI-002 — зменшення до 1 — залишки після UI-операції](screenshot-20.png)

## TC-DIS-COMP-UI-002 - final state

![TC-DIS-COMP-UI-002 - final state](screenshot-21.png)

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-3=1bbdcdbf-5d69-4bc4-af3a-760eb38696d4
Р-18.12.2026-18922-3=7d31e6db-c8fa-4289-a85f-093122abb6da
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17351,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62567,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"1bbdcdbf-5d69-4bc4-af3a-760eb38696d4","batchNumber":"Р-18.12.2026-18921-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62568,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"7d31e6db-c8fa-4289-a85f-093122abb6da","batchNumber":"Р-18.12.2026-18922-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62567,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"1bbdcdbf-5d69-4bc4-af3a-760eb38696d4","batchNumber":"Р-18.12.2026-18921-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62568,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"7d31e6db-c8fa-4289-a85f-093122abb6da","batchNumber":"Р-18.12.2026-18922-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,25 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 97,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 3,75 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-3=1bbdcdbf-5d69-4bc4-af3a-760eb38696d4
Р-18.12.2026-18922-3=7d31e6db-c8fa-4289-a85f-093122abb6da
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17351,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62567,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"1bbdcdbf-5d69-4bc4-af3a-760eb38696d4","batchNumber":"Р-18.12.2026-18921-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62568,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"7d31e6db-c8fa-4289-a85f-093122abb6da","batchNumber":"Р-18.12.2026-18922-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62567,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"1bbdcdbf-5d69-4bc4-af3a-760eb38696d4","batchNumber":"Р-18.12.2026-18921-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62568,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"7d31e6db-c8fa-4289-a85f-093122abb6da","batchNumber":"Р-18.12.2026-18922-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17351,"amount":3.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,75 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 96,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 5,25 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

UI stock exact resource:

```text
dis-components-0f2a41ce-input-_1797581675688_T1 = 96.5
```

UI stock exact resource:

```text
dis-components-0f2a41ce-control-_1797581676940_T1 = 7.0
```

UI stock exact resource:

```text
dis-components-0f2a41ce-first-_1797581676138_T1 = 1.75
```

UI stock exact resource:

```text
dis-components-0f2a41ce-second-_1797581676550_T1 = 5.25
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-3=1bbdcdbf-5d69-4bc4-af3a-760eb38696d4
Р-18.12.2026-18922-3=7d31e6db-c8fa-4289-a85f-093122abb6da
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17351,"amount":1,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":0.50000,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":1.50000,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62567,"amount":0.50000,"date":"2026-12-17T22:00:00Z","batchUuid":"1bbdcdbf-5d69-4bc4-af3a-760eb38696d4","batchNumber":"Р-18.12.2026-18921-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62568,"amount":1.50000,"date":"2026-12-17T22:00:00Z","batchUuid":"7d31e6db-c8fa-4289-a85f-093122abb6da","batchNumber":"Р-18.12.2026-18922-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62567,"amount":0.50000,"date":"2026-12-17T22:00:00Z","batchUuid":"1bbdcdbf-5d69-4bc4-af3a-760eb38696d4","batchNumber":"Р-18.12.2026-18921-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62568,"amount":1.50000,"date":"2026-12-17T22:00:00Z","batchUuid":"7d31e6db-c8fa-4289-a85f-093122abb6da","batchNumber":"Р-18.12.2026-18922-3","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17351,"amount":1,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":0.50000,"batchNumber":"Р-18.12.2026-18921-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":1.50000,"batchNumber":"Р-18.12.2026-18922-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 0,50 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 99 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 1,50 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

UI stock exact resource:

```text
dis-components-0f2a41ce-input-_1797581675688_T1 = 99.0
```

UI stock exact resource:

```text
dis-components-0f2a41ce-control-_1797581676940_T1 = 7.0
```

UI stock exact resource:

```text
dis-components-0f2a41ce-first-_1797581676138_T1 = 0.5
```

UI stock exact resource:

```text
dis-components-0f2a41ce-second-_1797581676550_T1 = 1.5
```

# [TC-DIS-COMP-UI-001] uiCreatesAndReopensSeparateComponentBatches — passed

## TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням

![TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням](screenshot-22.png)

UI component batch numbers:

```text
18921=Р-18.12.2026-18921-1
18922=Р-18.12.2026-18922-1
```

Browser create response:

```text
[{"id":17349,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-23.png)

## TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі

![TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі](screenshot-24.png)

## TC-DIS-COMP-UI-001 — окремі партії після reload

![TC-DIS-COMP-UI-001 — окремі партії після reload](screenshot-25.png)

## TC-DIS-COMP-UI-001 - final state

![TC-DIS-COMP-UI-001 - final state](screenshot-26.png)

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-1=8c6b62a6-c2c2-4850-be34-70a65c2a0396
Р-18.12.2026-18922-1=4f62b8e0-cae6-4996-8e28-de266825665e
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17349,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62561,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"8c6b62a6-c2c2-4850-be34-70a65c2a0396","batchNumber":"Р-18.12.2026-18921-1","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62562,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"4f62b8e0-cae6-4996-8e28-de266825665e","batchNumber":"Р-18.12.2026-18922-1","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,25 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 97,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 3,75 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18921-1=8c6b62a6-c2c2-4850-be34-70a65c2a0396
Р-18.12.2026-18922-1=4f62b8e0-cae6-4996-8e28-de266825665e
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17349,"amount":2.5,"technologicalMap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"itemForDisassemble":{"id":18920,"name":"dis-components-0f2a41ce-input-_1797581675688_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18921,"imagePath":null,"name":"dis-components-0f2a41ce-first-_1797581676138_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18921-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18922,"imagePath":null,"name":"dis-components-0f2a41ce-second-_1797581676550_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18922-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":390,"name":"dis-components-0f2a41ce-shift-681622","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62561,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"8c6b62a6-c2c2-4850-be34-70a65c2a0396","batchNumber":"Р-18.12.2026-18921-1","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62562,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"4f62b8e0-cae6-4996-8e28-de266825665e","batchNumber":"Р-18.12.2026-18922-1","isProduced":true,"techmap":{"id":6199,"name":"dis-components-0f2a41ce-A"},"storage":{"id":19421,"name":"dis-components-main--loc_1797581674638_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-first-_1797581676138_T1» (id=18921): 1,25 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 97,50 од.
«dis-components-0f2a41ce-second-_1797581676550_T1» (id=18922): 3,75 од.
```

Залишки — dis-components-0f2a41ce:

```text
«dis-components-0f2a41ce-control-_1797581676940_T1» (id=18923): 7 од.
«dis-components-0f2a41ce-input-_1797581675688_T1» (id=18920): 100 од.
«ресурс id=18921» (id=18921): 0 од.
«ресурс id=18922» (id=18922): 0 од.
```

## Cleanup

Allure status: `passed`.

Last owned shift retained on archived location:

```text
390
```

Archived owned location:

```text
19419
```

Archived owned location:

```text
19420
```

Archived owned location:

```text
19421
```

Archived owned location:

```text
19422
```
