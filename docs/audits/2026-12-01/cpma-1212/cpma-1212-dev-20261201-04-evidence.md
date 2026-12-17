# cpma-1212-dev-20261201-04

## TestNG

PASSED 1 · FAILED 0 · SKIPPED 0

### Методи

- **PASS** `TC-MFG-ADJ-UI-001` `enterActualScrapInManufacturingForms`

### Конфігурація та cleanup

TestNG не зафіксував збоїв конфігурації.

## TC-MFG-ADJ-UI-001 · Докази

[CPMA-1212 — підтвердження фактичного виходу брухту](cpma-1212-dev-20261201-04-TC-MFG-ADJ-UI-001-01.png)

[CPMA-1212 — 3 заготовки та 0.18 кг брухту до збереження](cpma-1212-dev-20261201-04-TC-MFG-ADJ-UI-001-03.png)

**UI payload, виходи**

~~~text
[ {
  "resourceId" : 16169,
  "batchNumber" : "01.12.2026-16169-1"
}, {
  "resourceId" : 16170,
  "batchNumber" : "01.12.2026-16170-1",
  "totalAmount" : 0.18
} ]
~~~

[CPMA-1212 — після двох запусків фактичний брухт лишився 0.18 кг](cpma-1212-dev-20261201-04-TC-MFG-ADJ-UI-001-11.png)

**UI payload, виходи**

~~~text
[ {
  "resourceId" : 16169,
  "batchNumber" : "01.12.2026-16169-1"
}, {
  "resourceId" : 16170,
  "batchNumber" : "01.12.2026-16170-1",
  "totalAmount" : 0.18
} ]
~~~

**Збережене виготовлення**

~~~text
{"id":17191,"technologicalMap":{"id":5592,"name":"tm-mo-dc0e9908-pipe-cutting-ui"},"storage":{"id":14351,"name":"tm-mo-dc0e9908-work-loc_1796130125936_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16169,"imagePath":null,"name":"tm-mo-dc0e9908-housing-_1796130132001_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":3.00000,"batchNumber":"01.12.2026-16169-1","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16170,"imagePath":null,"name":"tm-mo-dc0e9908-scrap-_1796130132502_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.18000,"batchNumber":"01.12.2026-16170-1","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16168,"imagePath":null,"name":"tm-mo-dc0e9908-pipe-_1796130131545_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":1.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":{"shiftId":345,"name":"tm-mo-dc0e9908-shift-147037","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null,"placeholder":false,"techMapRuns":1.00000}
~~~

**Збережене виготовлення**

~~~text
{"id":17191,"technologicalMap":{"id":5592,"name":"tm-mo-dc0e9908-pipe-cutting-ui"},"storage":{"id":14351,"name":"tm-mo-dc0e9908-work-loc_1796130125936_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16169,"imagePath":null,"name":"tm-mo-dc0e9908-housing-_1796130132001_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":6.00000,"batchNumber":"01.12.2026-16169-1","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16170,"imagePath":null,"name":"tm-mo-dc0e9908-scrap-_1796130132502_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.18000,"batchNumber":"01.12.2026-16170-1","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16168,"imagePath":null,"name":"tm-mo-dc0e9908-pipe-_1796130131545_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":2.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":{"shiftId":345,"name":"tm-mo-dc0e9908-shift-147037","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null,"placeholder":false,"techMapRuns":2.00000}
~~~

**Owned multi-output fixture**

~~~text
marker=tm-mo-dc0e9908, work=14351, control=14352, resources=[16163, 16164, 16165, 16166, 16167]
~~~

**Остання зміна на тестовій локації**

~~~text
shift=345, location=14351, локація архівується
~~~

**Multi-output cleanup**

~~~text
marker=tm-mo-dc0e9908, failures=[]
~~~
