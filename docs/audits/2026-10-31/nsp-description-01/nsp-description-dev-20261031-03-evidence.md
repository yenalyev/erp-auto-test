# Докази nsp-description-dev-20261031-03

Час результатів — Europe/Kyiv; ERP dev.

## [TC-NSP-ADJ-API-014] descriptionRemainsEditableAfterDefect

Статус: passed

### Stock snapshot

```text
{7032:6914=80.0, 7032:6915=8.0, 7033:6914=0.0, 7033:6915=0.0, 7034:6914=0.0, 7034:6915=0.0}
```

### Stock snapshot

```text
{7032:6914=80.0, 7032:6915=8.0, 7033:6914=0.0, 7033:6915=0.0, 7034:6914=0.0, 7034:6915=0.0}
```

### Description-only persisted production

```text
NonSeriesProductionResponse(productKind=STOCK, equipment=[], id=1384, start=2026-10-31, end=2026-10-31, workerQty=1, product=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-product, productResource=SimpleEntityResponse(id=6915, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-product, notes=null), productUnit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), productBatchUuid=c13401e6-ba00-4b8e-8db4-07ba298d78fc, productBatchName=31.10.2026-6915-1, amount=10.00000, description=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e edited description «опис» <>&, status=null, storage=SimpleEntityResponse(id=7032, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1, notes=null), resourceUsageList=[NonSeriesProductionResourceUsageResponse(id=3600, resource=SimpleEntityResponse(id=6914, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-raw-_1793438268575_T1, notes=null), amount=2.00000, batchUuid=null, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт))])
```

### Description-only stocks before/after

```text
{7032:6914=80.0, 7032:6915=8.0, 7033:6914=0.0, 7033:6915=0.0, 7034:6914=0.0, 7034:6915=0.0}
{7032:6914=80.0, 7032:6915=8.0, 7033:6914=0.0, 7033:6915=0.0, 7034:6914=0.0, 7034:6915=0.0}
```

### Description-only batches before/after

```text
{7032:6914=[StorageItemBatchResponse(id=55015, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=0ddd84b2-ba46-4c3b-98f1-644913630cee, batchNumber=rel-batch-0d484d97-47b6-4a04-92bc-5f4b76317524, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7032, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1, notes=null))], 7032:6915=[StorageItemBatchResponse(id=55016, amount=8.0, date=2026-10-31T09:17:49.002547Z, batchUuid=c13401e6-ba00-4b8e-8db4-07ba298d78fc, batchNumber=31.10.2026-6915-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7032, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1, notes=null))], 7033:6914=[], 7033:6915=[], 7034:6914=[], 7034:6915=[]}
{7032:6914=[StorageItemBatchResponse(id=55015, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=0ddd84b2-ba46-4c3b-98f1-644913630cee, batchNumber=rel-batch-0d484d97-47b6-4a04-92bc-5f4b76317524, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7032, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1, notes=null))], 7032:6915=[StorageItemBatchResponse(id=55016, amount=8.0, date=2026-10-31T09:17:49.002547Z, batchUuid=c13401e6-ba00-4b8e-8db4-07ba298d78fc, batchNumber=31.10.2026-6915-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7032, name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1, notes=null))], 7033:6914=[], 7033:6915=[], 7034:6914=[], 7034:6915=[]}
```

### Owned location

```text
id=7032; name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1
```

### Owned location

```text
id=7033; name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-b--loc_1793438265766_T1
```

### Owned location

```text
id=7034; name=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-control--loc_1793438266543_T1
```

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6915, newProduct=null, amount=10.00000, description=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e edited description «опис» <>&, status=null, storageId=7032, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6914, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1384,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-product","productResource":{"id":6915,"name":"nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"c13401e6-ba00-4b8e-8db4-07ba298d78fc","productBatchName":"31.10.2026-6915-1","equipment":[],"amount":10.00000,"description":"nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e edited description «опис» <>&","storage":{"id":7032,"name":"nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-a--loc_1793438265299_T1"},"resourceUsageList":[{"id":3600,"resource":{"id":6914,"name":"nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e-raw-_1793438268575_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

## [TC-NSP-ADJ-API-022] concurrentDescriptionAndTransferPreserveBothChanges

Статус: passed

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6911, newProduct=null, amount=10.00000, description=nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7 concurrent transfer description, status=null, storageId=7024, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6910, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1382,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-product","productResource":{"id":6911,"name":"nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"3757e496-243f-4a8a-9ebb-a4783d96fb3f","productBatchName":"31.10.2026-6911-1","equipment":[],"amount":10.00000,"description":"nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7 concurrent transfer description","storage":{"id":7024,"name":"nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-a--loc_1793438164108_T1"},"resourceUsageList":[{"id":3598,"resource":{"id":6910,"name":"nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-raw-_1793438166992_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

### Adjacent concurrent intervals

```text
[1046394145128300..1046394568744200: HTTP 200, 1046394145151600..1046394605790500: HTTP 200]
```

### Owned location

```text
id=7024; name=nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-a--loc_1793438164108_T1
```

### Owned location

```text
id=7025; name=nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-b--loc_1793438164620_T1
```

### Owned location

```text
id=7026; name=nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7-control--loc_1793438165082_T1
```

## [TC-NSP-ADJ-API-023] concurrentDescriptionAndDefectPreserveBothChanges

Статус: passed

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6909, newProduct=null, amount=10.00000, description=nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4 concurrent defect description, status=null, storageId=7020, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6908, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1381,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-product","productResource":{"id":6909,"name":"nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"3b4d712d-cc01-4ddc-8bcc-50e8f07ccfb9","productBatchName":"31.10.2026-6909-1","equipment":[],"amount":10.00000,"description":"nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4 concurrent defect description","storage":{"id":7020,"name":"nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-a--loc_1793438097545_T1"},"resourceUsageList":[{"id":3597,"resource":{"id":6908,"name":"nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-raw-_1793438122658_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

### Adjacent concurrent intervals

```text
[1046352778395200..1046353553050100: HTTP 200, 1046352778394400..1046353434195700: HTTP 200]
```

### Owned location

```text
id=7020; name=nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-a--loc_1793438097545_T1
```

### Owned location

```text
id=7021; name=nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-b--loc_1793438117828_T1
```

### Owned location

```text
id=7022; name=nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4-control--loc_1793438118540_T1
```

## [TC-NSP-ADJ-API-013] descriptionRemainsEditableAfterPartialTransfer

Статус: passed

### Stock snapshot

```text
{7036:6916=80.0, 7036:6917=6.0, 7037:6916=0.0, 7037:6917=4.0, 7038:6916=0.0, 7038:6917=0.0}
```

### Stock snapshot

```text
{7036:6916=80.0, 7036:6917=6.0, 7037:6916=0.0, 7037:6917=4.0, 7038:6916=0.0, 7038:6917=0.0}
```

### Description-only persisted production

```text
NonSeriesProductionResponse(productKind=STOCK, equipment=[], id=1385, start=2026-10-31, end=2026-10-31, workerQty=1, product=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-product, productResource=SimpleEntityResponse(id=6917, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-product, notes=null), productUnit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), productBatchUuid=6124ebd6-595a-423f-96e7-06d152183bf0, productBatchName=31.10.2026-6917-1, amount=10.00000, description=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726 edited description «опис» <>&, status=null, storage=SimpleEntityResponse(id=7036, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1, notes=null), resourceUsageList=[NonSeriesProductionResourceUsageResponse(id=3601, resource=SimpleEntityResponse(id=6916, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-raw-_1793438312108_T1, notes=null), amount=2.00000, batchUuid=null, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт))])
```

### Description-only stocks before/after

```text
{7036:6916=80.0, 7036:6917=6.0, 7037:6916=0.0, 7037:6917=4.0, 7038:6916=0.0, 7038:6917=0.0}
{7036:6916=80.0, 7036:6917=6.0, 7037:6916=0.0, 7037:6917=4.0, 7038:6916=0.0, 7038:6917=0.0}
```

### Description-only batches before/after

```text
{7036:6916=[StorageItemBatchResponse(id=55017, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=0f3def1b-13df-4d06-846a-8d49d6ced5e1, batchNumber=rel-batch-a7ed8a63-6561-4292-b2cd-fc542288a8cd, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7036, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1, notes=null))], 7036:6917=[StorageItemBatchResponse(id=55018, amount=6.0, date=2026-10-31T09:18:32.508800Z, batchUuid=6124ebd6-595a-423f-96e7-06d152183bf0, batchNumber=31.10.2026-6917-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7036, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1, notes=null))], 7037:6916=[], 7037:6917=[StorageItemBatchResponse(id=55019, amount=4.0, date=2026-10-30T22:00:00Z, batchUuid=6124ebd6-595a-423f-96e7-06d152183bf0, batchNumber=31.10.2026-6917-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7037, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-b--loc_1793438309816_T1, notes=null))], 7038:6916=[], 7038:6917=[]}
{7036:6916=[StorageItemBatchResponse(id=55017, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=0f3def1b-13df-4d06-846a-8d49d6ced5e1, batchNumber=rel-batch-a7ed8a63-6561-4292-b2cd-fc542288a8cd, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7036, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1, notes=null))], 7036:6917=[StorageItemBatchResponse(id=55018, amount=6.0, date=2026-10-31T09:18:32.508800Z, batchUuid=6124ebd6-595a-423f-96e7-06d152183bf0, batchNumber=31.10.2026-6917-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7036, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1, notes=null))], 7037:6916=[], 7037:6917=[StorageItemBatchResponse(id=55019, amount=4.0, date=2026-10-30T22:00:00Z, batchUuid=6124ebd6-595a-423f-96e7-06d152183bf0, batchNumber=31.10.2026-6917-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7037, name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-b--loc_1793438309816_T1, notes=null))], 7038:6916=[], 7038:6917=[]}
```

### Owned location

```text
id=7036; name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1
```

### Owned location

```text
id=7037; name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-b--loc_1793438309816_T1
```

### Owned location

```text
id=7038; name=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-control--loc_1793438310252_T1
```

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6917, newProduct=null, amount=10.00000, description=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726 edited description «опис» <>&, status=null, storageId=7036, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6916, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1385,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-product","productResource":{"id":6917,"name":"nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"6124ebd6-595a-423f-96e7-06d152183bf0","productBatchName":"31.10.2026-6917-1","equipment":[],"amount":10.00000,"description":"nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726 edited description «опис» <>&","storage":{"id":7036,"name":"nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-a--loc_1793438309334_T1"},"resourceUsageList":[{"id":3601,"resource":{"id":6916,"name":"nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726-raw-_1793438312108_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

## [TC-NSP-ADJ-API-021] descriptionEditReplayAndClearWithoutConsumption

Статус: passed

### Stock snapshot

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Stock snapshot

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Description-only persisted production

```text
NonSeriesProductionResponse(productKind=STOCK, equipment=[], id=1383, start=2026-10-31, end=2026-10-31, workerQty=1, product=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product, productResource=SimpleEntityResponse(id=6913, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product, notes=null), productUnit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), productBatchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, productBatchName=31.10.2026-6913-1, amount=10.00000, description=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4 Оновлено «опис» <>&, status=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null), resourceUsageList=[NonSeriesProductionResourceUsageResponse(id=3599, resource=SimpleEntityResponse(id=6912, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-raw-_1793438202799_T1, notes=null), amount=2.00000, batchUuid=null, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт))])
```

### Description-only stocks before/after

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Description-only batches before/after

```text
{7028:6912=[StorageItemBatchResponse(id=55013, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=cb3cb135-7657-419a-936a-89cbd40cafc8, batchNumber=rel-batch-fe6c8481-0138-442b-8202-d10eecfd957f, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7028:6913=[StorageItemBatchResponse(id=55014, amount=10.0, date=2026-10-31T09:16:43.281072Z, batchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, batchNumber=31.10.2026-6913-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7029:6912=[], 7029:6913=[], 7030:6912=[], 7030:6913=[]}
{7028:6912=[StorageItemBatchResponse(id=55013, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=cb3cb135-7657-419a-936a-89cbd40cafc8, batchNumber=rel-batch-fe6c8481-0138-442b-8202-d10eecfd957f, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7028:6913=[StorageItemBatchResponse(id=55014, amount=10.0, date=2026-10-31T09:16:43.281072Z, batchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, batchNumber=31.10.2026-6913-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7029:6912=[], 7029:6913=[], 7030:6912=[], 7030:6913=[]}
```

### Stock snapshot

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Stock snapshot

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Description-only persisted production

```text
NonSeriesProductionResponse(productKind=STOCK, equipment=[], id=1383, start=2026-10-31, end=2026-10-31, workerQty=1, product=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product, productResource=SimpleEntityResponse(id=6913, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product, notes=null), productUnit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), productBatchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, productBatchName=31.10.2026-6913-1, amount=10.00000, description=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4 Оновлено «опис» <>&, status=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null), resourceUsageList=[NonSeriesProductionResourceUsageResponse(id=3599, resource=SimpleEntityResponse(id=6912, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-raw-_1793438202799_T1, notes=null), amount=2.00000, batchUuid=null, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт))])
```

### Description-only stocks before/after

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Description-only batches before/after

```text
{7028:6912=[StorageItemBatchResponse(id=55013, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=cb3cb135-7657-419a-936a-89cbd40cafc8, batchNumber=rel-batch-fe6c8481-0138-442b-8202-d10eecfd957f, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7028:6913=[StorageItemBatchResponse(id=55014, amount=10.0, date=2026-10-31T09:16:43.281072Z, batchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, batchNumber=31.10.2026-6913-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7029:6912=[], 7029:6913=[], 7030:6912=[], 7030:6913=[]}
{7028:6912=[StorageItemBatchResponse(id=55013, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=cb3cb135-7657-419a-936a-89cbd40cafc8, batchNumber=rel-batch-fe6c8481-0138-442b-8202-d10eecfd957f, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7028:6913=[StorageItemBatchResponse(id=55014, amount=10.0, date=2026-10-31T09:16:43.281072Z, batchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, batchNumber=31.10.2026-6913-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7029:6912=[], 7029:6913=[], 7030:6912=[], 7030:6913=[]}
```

### Stock snapshot

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Stock snapshot

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Description-only persisted production

```text
NonSeriesProductionResponse(productKind=STOCK, equipment=[], id=1383, start=2026-10-31, end=2026-10-31, workerQty=1, product=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product, productResource=SimpleEntityResponse(id=6913, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product, notes=null), productUnit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), productBatchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, productBatchName=31.10.2026-6913-1, amount=10.00000, description=, status=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null), resourceUsageList=[NonSeriesProductionResourceUsageResponse(id=3599, resource=SimpleEntityResponse(id=6912, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-raw-_1793438202799_T1, notes=null), amount=2.00000, batchUuid=null, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт))])
```

### Description-only stocks before/after

```text
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
{7028:6912=80.0, 7028:6913=10.0, 7029:6912=0.0, 7029:6913=0.0, 7030:6912=0.0, 7030:6913=0.0}
```

### Description-only batches before/after

```text
{7028:6912=[StorageItemBatchResponse(id=55013, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=cb3cb135-7657-419a-936a-89cbd40cafc8, batchNumber=rel-batch-fe6c8481-0138-442b-8202-d10eecfd957f, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7028:6913=[StorageItemBatchResponse(id=55014, amount=10.0, date=2026-10-31T09:16:43.281072Z, batchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, batchNumber=31.10.2026-6913-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7029:6912=[], 7029:6913=[], 7030:6912=[], 7030:6913=[]}
{7028:6912=[StorageItemBatchResponse(id=55013, amount=80.0, date=2026-10-30T22:00:00Z, batchUuid=cb3cb135-7657-419a-936a-89cbd40cafc8, batchNumber=rel-batch-fe6c8481-0138-442b-8202-d10eecfd957f, origin=null, isProduced=false, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7028:6913=[StorageItemBatchResponse(id=55014, amount=10.0, date=2026-10-31T09:16:43.281072Z, batchUuid=da651e83-efc4-40a3-befa-0e544ed6a65e, batchNumber=31.10.2026-6913-1, origin=null, isProduced=true, techmap=null, storage=SimpleEntityResponse(id=7028, name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1, notes=null))], 7029:6912=[], 7029:6913=[], 7030:6912=[], 7030:6913=[]}
```

### Owned location

```text
id=7028; name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1
```

### Owned location

```text
id=7029; name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-b--loc_1793438200533_T1
```

### Owned location

```text
id=7030; name=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-control--loc_1793438200963_T1
```

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6913, newProduct=null, amount=10.00000, description=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4 Оновлено «опис» <>&, status=null, storageId=7028, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6912, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1383,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product","productResource":{"id":6913,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"da651e83-efc4-40a3-befa-0e544ed6a65e","productBatchName":"31.10.2026-6913-1","equipment":[],"amount":10.00000,"description":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4 Оновлено «опис» <>&","storage":{"id":7028,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1"},"resourceUsageList":[{"id":3599,"resource":{"id":6912,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-raw-_1793438202799_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6913, newProduct=null, amount=10.00000, description=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4 Оновлено «опис» <>&, status=null, storageId=7028, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6912, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1383,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product","productResource":{"id":6913,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"da651e83-efc4-40a3-befa-0e544ed6a65e","productBatchName":"31.10.2026-6913-1","equipment":[],"amount":10.00000,"description":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4 Оновлено «опис» <>&","storage":{"id":7028,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1"},"resourceUsageList":[{"id":3599,"resource":{"id":6912,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-raw-_1793438202799_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

### Description-only PUT payload

```text
NonSeriesProductionRequest(productKind=STOCK, equipment=null, start=2026-10-31, end=2026-10-31, workerQty=1, product=null, productResourceId=6913, newProduct=null, amount=10.00000, description=, status=null, storageId=7028, resourceUsageList=[NonSeriesProductionResourceUsageRequest(resourceId=6912, amount=2.00000, batchUuid=null)])
```

### Description-only PUT outcome

```text
200 {"id":1383,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"STOCK","product":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product","productResource":{"id":6913,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-product"},"productUnit":{"id":1,"name":"штуки","shortName":"шт","active":true},"productBatchUuid":"da651e83-efc4-40a3-befa-0e544ed6a65e","productBatchName":"31.10.2026-6913-1","equipment":[],"amount":10.00000,"description":"","storage":{"id":7028,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-a--loc_1793438200060_T1"},"resourceUsageList":[{"id":3599,"resource":{"id":6912,"name":"nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4-raw-_1793438202799_T1"},"amount":2.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

## [TC-NSP-ADJ-API-001] storageDefectEditAndCancelRestoreOriginalBatch

Статус: passed

### Owned location

```text
id=7040; name=nsp-transfer-cd09a79f-4666-4827-aeb3-d2d6002358ba-a--loc_1793438359280_T1
```

### Owned location

```text
id=7041; name=nsp-transfer-cd09a79f-4666-4827-aeb3-d2d6002358ba-b--loc_1793438359687_T1
```

### Owned location

```text
id=7042; name=nsp-transfer-cd09a79f-4666-4827-aeb3-d2d6002358ba-control--loc_1793438360081_T1
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-cd09a79f-4666-4827-aeb3-d2d6002358ba; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-3d1dee85-6574-4d09-ae54-62bfc38b4726; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-41afa8b5-aa20-4891-b033-8ae95aeac3d4; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-b731e0b6-19d2-4b6b-92ab-21cfd5ec6de4; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-23518470-d1ee-4020-88b5-4c043151761e; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-776f7d5a-1c04-4b6b-9cdf-df746d9353b7; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```
