# Cleanup прогону 01

TestNG cleanupCrewReturnArtifacts: PASS.

Метод перевіряє active=false повторним GET для власних локацій і ресурсу; GET видалених областей — 400/404.

```text
09:45:08.330 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/regions/108
09:45:08.614 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/regions/109
09:45:08.967 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7190/inventory?size=1000&size=500&page=0
09:45:09.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7190
09:45:09.684 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7189/inventory?size=1000&size=500&page=0
09:45:10.005 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7189/inventory/state
09:45:10.299 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7189/inventory/state
09:45:10.606 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
09:45:10.984 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
09:45:11.432 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/7189/inventory
09:45:11.741 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7189/inventory/state
09:45:12.043 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7189
09:45:12.337 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7188/inventory?size=1000&size=500&page=0
09:45:12.656 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7188
09:45:13.040 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7187/inventory?size=1000&size=500&page=0
09:45:13.378 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7187/inventory/state
09:45:13.658 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7187/inventory/state
09:45:13.950 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
09:45:14.248 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
09:45:14.676 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/7187/inventory
09:45:14.995 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7187/inventory/state
09:45:15.302 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7187
09:45:15.588 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7186/inventory?size=1000&size=500&page=0
09:45:15.905 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7186
09:45:16.184 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7185/inventory?size=1000&size=500&page=0
09:45:16.504 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7185
09:45:16.941 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7184/inventory?size=1000&size=500&page=0
09:45:17.242 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7184/inventory/state
09:45:17.679 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7184/inventory/state
09:45:18.015 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
09:45:18.437 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
09:45:18.761 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/7184/inventory
09:45:19.177 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7184/inventory/state
09:45:19.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7184
09:45:19.900 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7183/inventory?size=1000&size=500&page=0
09:45:20.223 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/7183
09:45:20.650 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7190
09:45:21.169 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7189
09:45:21.595 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7188
09:45:21.907 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7187
09:45:22.193 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7186
09:45:22.490 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7185
09:45:22.800 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7184
09:45:23.134 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/7183
09:45:23.421 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/regions/109
09:45:23.835 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/regions/108
09:45:24.157 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/7096
09:45:24.469 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/7096
09:45:24.889 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 115.7 s -- in TestSuite
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```
