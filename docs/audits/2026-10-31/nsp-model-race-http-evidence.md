# HTTP-докази конкурентного сценарію — dev, 2026-10-31

TC-NSP-OUT-API-006; ADMIN. Стан до cleanup. Облікові cookies у транскриптах редаговані framework. Клієнтські інтервали не доводять перекриття транзакцій БД.

## Concurrent output intervals

```text
[1040903558320900..1040904319959500 HTTP=200, 1040903558344700..1040904193838900 HTTP=200]
```

## Concurrent output persisted state before assertions

```text
raw=8.0; controlRaw=9.0; productions={"content":[{"id":1372,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"EQUIPMENT","product":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","productResource":null,"productUnit":null,"productBatchUuid":null,"productBatchName":null,"equipment":[],"amount":2.00000,"description":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"resourceUsageList":[{"id":3588,"resource":{"id":6887,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-raw-_1793432665757_T1"},"amount":3.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]},{"id":1371,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"EQUIPMENT","product":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","productResource":null,"productUnit":null,"productBatchUuid":null,"productBatchName":null,"equipment":[],"amount":2.00000,"description":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"resourceUsageList":[{"id":3587,"resource":{"id":6887,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-raw-_1793432665757_T1"},"amount":3.00000,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}; equipment={"content":[{"id":2790,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1644","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-3","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}},{"id":2791,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1645","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-4","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}},{"id":2792,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1646","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-1","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}},{"id":2793,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1647","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-2","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}}],"page":{"size":100,"number":0,"totalElements":4,"totalPages":1}}
```

## API Request: GET /api/v1/equipment/models [default] → EquipmentModelPageResponse as ADMIN with query params

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3&size=100
Proxy:			<none>
Request params:	<none>
Query params:	modelName=nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3
				size=100
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=application/json
Cookies: <redacted>
Multiparts:		<none>
Body:			<none>

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=78
Content-Type=application/json
Date=Sat, 31 Oct 2026 07:44:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[],"page":{"size":100,"number":0,"totalElements":0,"totalPages":0}}
```

## API Request: POST /api/v1/non-series-production [CREATE_NON_SERIES_PRODUCTION] → NonSeriesProductionResponse as ADMIN

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/non-series-production
Proxy:			<none>
Request params:	<none>
Query params:	<none>
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=application/json
Cookies: <redacted>
Multiparts:		<none>
Body:
{
    "productKind": "EQUIPMENT",
    "equipment": {
        "modelName": "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3",
        "categoryId": 272,
        "parameters": {
            
        },
        "serialNumbers": [
            "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-1",
            "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-2"
        ]
    },
    "start": [
        2026,
        10,
        31
    ],
    "end": [
        2026,
        10,
        31
    ],
    "workerQty": 1,
    "product": null,
    "productResourceId": null,
    "newProduct": null,
    "amount": 2,
    "description": "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3",
    "status": null,
    "storageId": 6970,
    "resourceUsageList": [
        {
            "resourceId": 6887,
            "amount": 3.0,
            "batchUuid": null
        }
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1584
Content-Type=application/json
Date=Sat, 31 Oct 2026 07:44:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":1372,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"EQUIPMENT","product":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","productResource":null,"productUnit":null,"productBatchUuid":null,"productBatchName":null,"equipment":[{"id":2792,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1646","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-1","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}},{"id":2793,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1647","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-2","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}}],"amount":2,"description":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"resourceUsageList":[{"id":3588,"resource":{"id":6887,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-raw-_1793432665757_T1"},"amount":3.0,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

## API Request: POST /api/v1/non-series-production [CREATE_NON_SERIES_PRODUCTION] → NonSeriesProductionResponse as ADMIN

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/non-series-production
Proxy:			<none>
Request params:	<none>
Query params:	<none>
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=application/json
Cookies: <redacted>
Multiparts:		<none>
Body:
{
    "productKind": "EQUIPMENT",
    "equipment": {
        "modelName": "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3",
        "categoryId": 272,
        "parameters": {
            
        },
        "serialNumbers": [
            "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-3",
            "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-4"
        ]
    },
    "start": [
        2026,
        10,
        31
    ],
    "end": [
        2026,
        10,
        31
    ],
    "workerQty": 1,
    "product": null,
    "productResourceId": null,
    "newProduct": null,
    "amount": 2,
    "description": "nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3",
    "status": null,
    "storageId": 6970,
    "resourceUsageList": [
        {
            "resourceId": 6887,
            "amount": 3.0,
            "batchUuid": null
        }
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1584
Content-Type=application/json
Date=Sat, 31 Oct 2026 07:44:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":1371,"start":"2026-10-31","end":"2026-10-31","workerQty":1,"productKind":"EQUIPMENT","product":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","productResource":null,"productUnit":null,"productBatchUuid":null,"productBatchName":null,"equipment":[{"id":2790,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1644","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-3","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}},{"id":2791,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","inventoryNumber":"EQ-2026-1645","serialNumber":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-4","imagePath":null,"category":{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"},"status":"AVAILABLE","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"currentAssignee":null,"nonSeries":true,"parameters":{}}],"amount":2,"description":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","storage":{"id":6970,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-main--loc_1793432649343_T1"},"resourceUsageList":[{"id":3587,"resource":{"id":6887,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3-raw-_1793432665757_T1"},"amount":3.0,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"batchUuid":null,"batchName":null}]}
```

## API Request: GET /api/v1/equipment/models [default] → EquipmentModelPageResponse as ADMIN with query params

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3&size=100
Proxy:			<none>
Request params:	<none>
Query params:	modelName=nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3
				size=100
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=application/json
Cookies: <redacted>
Multiparts:		<none>
Body:			<none>

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=329
Content-Type=application/json
Date=Sat, 31 Oct 2026 07:44:48 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":1202,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3","createdAt":"2026-10-31T07:44:38.905232Z","createdBy":"vector","status":"ACTIVE","equipmentCount":4,"categories":[{"id":272,"name":"nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3"}]}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```
