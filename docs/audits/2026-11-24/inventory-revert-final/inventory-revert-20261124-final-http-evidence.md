# Sanitized HTTP evidence — inventory-revert-20261124-final

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7499,
    "comment": "inv-revert-5f67aa13 request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3882,"storage":{"id":7499,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:37.159801050Z","requestedBy":"vector","requestedComment":"inv-revert-5f67aa13 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7499,
    "comment": "inv-revert-5f67aa13 approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=519
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3882,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:37.159801Z","requestedBy":"vector","requestedComment":"inv-revert-5f67aa13 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:37.518611999Z","closedAt":null,"resolutionComment":"inv-revert-5f67aa13 approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17882,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"amount":5.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory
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
    "resources": [
        {
            "resourceId": 7382,
            "amount": 15.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7383,
            "amount": 0.0,
            "batchUuid": null,
            "version": 0,
            "removed": true,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7384,
            "amount": 7.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7385,
            "amount": 3.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        }
    ],
    "comment": "inv-revert-5f67aa13 completed",
    "knownResourceIds": [
        7382,
        7383,
        7384
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1796
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":15.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7499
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3880,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:31.584616Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:31.930293Z","closedAt":"2026-11-24T08:47:32.301481Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 5.0, "resourceId": 7383, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-shortage_1795510050034_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7384, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-sibling_1795510050366_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7382, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3882,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:37.159801Z","requestedBy":"vector","requestedComment":"inv-revert-5f67aa13 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:37.518612Z","closedAt":"2026-11-24T08:47:38.242456Z","resolutionComment":"inv-revert-5f67aa13 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-5f67aa13 completed","diff":[{"diffAmount": -5.00000, "resourceId": 7383, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-5f67aa13-shortage_1795510050034_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7385, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-added_1795510050725_T1", "resourceCategoryId": 1}, {"diffAmount": 5.00000, "resourceId": 7382, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1982
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1982
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1982
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:40 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1982
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:40 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false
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
    "description": "Бакалія",
    "items": [
        {
            "resourceId": 7382,
            "amount": 13.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        }
    ],
    "senderId": 7499,
    "recipientId": 7500,
    "date": "2026-11-24",
    "sendingPersonName": "Test Sender",
    "sendingPersonRank": "Сержант",
    "receivingPersonName": "Test Receiver",
    "receivingPersonRank": "Лейтенант"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1530
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:41 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27773,"version":0,"type":"RESOURCE","state":"CREATED","description":"Бакалія","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":13.0,"batches":[{"id":52016,"amount":13.0,"batchUuid":"290c923d-1540-4508-a941-df7053a7c60a","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7498},"recipient":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7498},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":null,"canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:47:41.024885726Z","updatedAt":"2026-11-24T08:47:41.024885726Z"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7499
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:41 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3880,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:31.584616Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:31.930293Z","closedAt":"2026-11-24T08:47:32.301481Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 5.0, "resourceId": 7383, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-shortage_1795510050034_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7384, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-sibling_1795510050366_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7382, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3882,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:37.159801Z","requestedBy":"vector","requestedComment":"inv-revert-5f67aa13 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:37.518612Z","closedAt":"2026-11-24T08:47:38.242456Z","resolutionComment":"inv-revert-5f67aa13 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-5f67aa13 completed","diff":[{"diffAmount": -5.00000, "resourceId": 7383, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-5f67aa13-shortage_1795510050034_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7385, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-added_1795510050725_T1", "resourceCategoryId": 1}, {"diffAmount": 5.00000, "resourceId": 7382, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1981
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:42 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7382&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7382
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:42 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55253,"amount":2.00000,"date":null,"batchUuid":"290c923d-1540-4508-a941-df7053a7c60a","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7383&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7383
				storageId=7499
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
Content-Length=2
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:42 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7384&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7384
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:43 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55252,"amount":7.00000,"date":null,"batchUuid":"d21d3f17-90ac-4e82-a64a-767f0c395177","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7385&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7385
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:43 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55256,"amount":3.00000,"date":null,"batchUuid":"65201783-1e38-4367-8dbe-d2abfd31698d","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7499&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7499
				from=2026-11-24
				to=2026-11-24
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:43 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":3.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":"inv-revert-5f67aa13 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"resourceOperationType":"REMOVED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":"inv-revert-5f67aa13 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":"inv-revert-5f67aa13 completed"},{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":13.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"REMOVED","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1"},"comment":"Бакалія"}],"totalByOperations":{"added":null,"removed":13.00000,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":13.00000,"totalAmount":null,"weightSpec":null}],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":15.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":3.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null}],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory/3882/revert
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
    
}

```

```text
HTTP/1.1 400 Bad Request
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"errors":[{"field":null,"messages":["Залишок «inv-revert-5f67aa13-surplus_1795510049662_T1» стане від'ємним: на локації 2, зміна -5"]}]}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7499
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3880,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:31.584616Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:31.930293Z","closedAt":"2026-11-24T08:47:32.301481Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 5.0, "resourceId": 7383, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-shortage_1795510050034_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7384, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-sibling_1795510050366_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7382, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3882,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:37.159801Z","requestedBy":"vector","requestedComment":"inv-revert-5f67aa13 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:37.518612Z","closedAt":"2026-11-24T08:47:38.242456Z","resolutionComment":"inv-revert-5f67aa13 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-5f67aa13 completed","diff":[{"diffAmount": -5.00000, "resourceId": 7383, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-5f67aa13-shortage_1795510050034_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7385, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-added_1795510050725_T1", "resourceCategoryId": 1}, {"diffAmount": 5.00000, "resourceId": 7382, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1981
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:45 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7382&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7382
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:45 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55253,"amount":2.00000,"date":null,"batchUuid":"290c923d-1540-4508-a941-df7053a7c60a","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7383&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7383
				storageId=7499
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
Content-Length=2
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:46 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7384&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7384
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:46 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55252,"amount":7.00000,"date":null,"batchUuid":"d21d3f17-90ac-4e82-a64a-767f0c395177","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7385&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7385
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:46 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55256,"amount":3.00000,"date":null,"batchUuid":"65201783-1e38-4367-8dbe-d2abfd31698d","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7499&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7499
				from=2026-11-24
				to=2026-11-24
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:47 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":3.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":"inv-revert-5f67aa13 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"resourceOperationType":"REMOVED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":"inv-revert-5f67aa13 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":"inv-revert-5f67aa13 completed"},{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":13.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"REMOVED","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1"},"comment":"Бакалія"}],"totalByOperations":{"added":null,"removed":13.00000,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":13.00000,"totalAmount":null,"weightSpec":null}],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":15.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":3.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null}],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1083
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:47 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","alias":null,"items":[{"id":17883,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.452675Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27773/resolve?storageId=7500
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
    "state": "FINISHED",
    "description": "erp-auto-test resolve",
    "receivedDate": [
        2026,
        11,
        24
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1564
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:48 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27773,"version":1,"type":"RESOURCE","state":"FINISHED","description":"Бакалія","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":13.00000,"batches":[{"id":52016,"amount":13.00000,"batchUuid":"290c923d-1540-4508-a941-df7053a7c60a","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7498},"recipient":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7498},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":"2026-11-24T08:47:48.240820920Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:47:41.024886Z","updatedAt":"2026-11-24T08:47:48.247786992Z"}
```

Client request intervals (monotonic ns)

```text
Timed[start=503094012974600, end=503094490391300, status=200]
Timed[start=503094013703000, end=503094693147100, status=200]
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "inv-revert-508b9cf4 request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:05 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3877,"storage":{"id":7496,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:05.365273055Z","requestedBy":"vector","requestedComment":"inv-revert-508b9cf4 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "inv-revert-508b9cf4 approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=519
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:05 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3877,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:05.365273Z","requestedBy":"vector","requestedComment":"inv-revert-508b9cf4 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:05.669448647Z","closedAt":null,"resolutionComment":"inv-revert-508b9cf4 approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:06 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":5.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory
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
    "resources": [
        {
            "resourceId": 7378,
            "amount": 10.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7379,
            "amount": 2.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7380,
            "amount": 7.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        }
    ],
    "comment": "inv-revert-508b9cf4 completed",
    "knownResourceIds": [
        7378,
        7379,
        7380
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1803
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:06 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":2.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7496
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
Content-Length=1885
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:07 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3874,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:46:58.455916Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:46:58.750188Z","closedAt":"2026-11-24T08:47:00.229744Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 10.0, "resourceId": 7378, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-surplus_1795510014249_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7380, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-sibling_1795510015112_T1", "resourceCategoryId": 1}, {"diffAmount": 5.0, "resourceId": 7379, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-shortage_1795510014714_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3877,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:05.365273Z","requestedBy":"vector","requestedComment":"inv-revert-508b9cf4 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:05.669449Z","closedAt":"2026-11-24T08:47:06.548801Z","resolutionComment":"inv-revert-508b9cf4 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-508b9cf4 completed","diff":[{"diffAmount": -3.00000, "resourceId": 7379, "afterAmount": 2.0, "beforeAmount": 5.00000, "resourceName": "inv-revert-508b9cf4-shortage_1795510014714_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:07 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:08 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:08 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:09 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/3877/revert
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
    "comment": "compatible"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=506
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:09 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3877,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:05.365273Z","requestedBy":"vector","requestedComment":"inv-revert-508b9cf4 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":"2026-11-24T08:47:09.603559847Z","revertedBy":"vector","revertComment":"compatible"}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false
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
    "description": "inv-revert-508b9cf4 compatible issue",
    "items": [
        {
            "resourceId": 7379,
            "amount": 1.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        }
    ],
    "senderId": 7496,
    "recipientId": 7497,
    "date": "2026-11-24",
    "sendingPersonName": "Test Sender",
    "sendingPersonRank": "Сержант",
    "receivingPersonName": "Test Receiver",
    "receivingPersonRank": "Лейтенант"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1551
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:09 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27772,"version":0,"type":"RESOURCE","state":"CREATED","description":"inv-revert-508b9cf4 compatible issue","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.0,"batches":[{"id":52015,"amount":1.0,"batchUuid":"1616c212-f76b-44fe-80e3-0817ef66002a","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7495},"recipient":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7495},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":null,"canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:47:09.672159800Z","updatedAt":"2026-11-24T08:47:09.672159800Z"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:10 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":4.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7379&storageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7379
				storageId=7496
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:10 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55248,"amount":4.00000,"date":null,"batchUuid":"1616c212-f76b-44fe-80e3-0817ef66002a","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7496&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7496
				from=2026-11-24
				to=2026-11-24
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:11 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"comment":null},{"date":"2026-11-24","amount":1.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"resourceOperationType":"REMOVED","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1"},"comment":"inv-revert-508b9cf4 compatible issue"}],"totalByOperations":{"added":null,"removed":1.00000,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":1.00000,"totalAmount":null,"weightSpec":null}],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7496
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
Content-Length=1635
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:11 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3874,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:46:58.455916Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:46:58.750188Z","closedAt":"2026-11-24T08:47:00.229744Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 10.0, "resourceId": 7378, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-surplus_1795510014249_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7380, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-sibling_1795510015112_T1", "resourceCategoryId": 1}, {"diffAmount": 5.0, "resourceId": 7379, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-shortage_1795510014714_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3877,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:05.365273Z","requestedBy":"vector","requestedComment":"inv-revert-508b9cf4 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":[],"revertedAt":"2026-11-24T08:47:09.603560Z","revertedBy":"vector","revertComment":"compatible"}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=53
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:12 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"REQUESTED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1083
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:12 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","alias":null,"items":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.733547Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7497
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7497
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:13 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3876,"storage":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:01.022373Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:01.316428Z","closedAt":"2026-11-24T08:47:01.941537Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7378, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-surplus_1795510014249_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7495
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=553
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:13 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:46.467200Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27772/resolve?storageId=7497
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
    "state": "FINISHED",
    "description": "erp-auto-test resolve",
    "receivedDate": [
        2026,
        11,
        24
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1585
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:14 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27772,"version":1,"type":"RESOURCE","state":"FINISHED","description":"inv-revert-508b9cf4 compatible issue","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":52015,"amount":1.00000,"batchUuid":"1616c212-f76b-44fe-80e3-0817ef66002a","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7495},"recipient":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7495},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":"2026-11-24T08:47:13.995653844Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:47:09.672160Z","updatedAt":"2026-11-24T08:47:14.009912527Z"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:14 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":4.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1535
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:15 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","alias":null,"items":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17879,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":1.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.733547Z","updatedBy":"vector"}
```

cleanup verified

```text
archived location 7497
```

cleanup verified

```text
archived location 7496
```

cleanup verified

```text
archived location 7495
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:16 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7497,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	page=0
				size=1000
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
Content-Length=975
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:16 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":9.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17879,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":1.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":1}],"page":{"size":1000,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7497,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7497,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7497,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3878,"storage":{"id":7497,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:18.694445189Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7497,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:19 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3878,"storage":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:18.694445Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:19.055015401Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory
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
    "resources": [
        {
            "resourceId": 7378,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7379,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1348
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:19 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","alias":null,"items":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17879,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.733547Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:19 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7497,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=0
Date=Tue, 24 Nov 2026 08:47:20 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

<binary or unspecified response body omitted>
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1536
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:20 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","alias":null,"items":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17879,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:20.217208Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=53
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:20 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"REQUESTED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "automation cleanup",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=550
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:21 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3877,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"REJECTED","requestedAt":"2026-11-24T08:47:05.365273Z","requestedBy":"vector","requestedComment":"inv-revert-508b9cf4 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":"2026-11-24T08:47:21.204420748Z","resolutionComment":"automation cleanup","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":"2026-11-24T08:47:09.603560Z","revertedBy":"vector","revertComment":"compatible"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	page=0
				size=1000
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
Content-Length=1424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:21 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":4.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":3}],"page":{"size":1000,"number":0,"totalElements":3,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=68
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:22 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"REJECTED","comment":"automation cleanup"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=68
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:22 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"REJECTED","comment":"automation cleanup"}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:22 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3879,"storage":{"id":7496,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:22.648744403Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:22 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3879,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:22.648744Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:22.964704862Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory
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
    "resources": [
        {
            "resourceId": 7378,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7380,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7379,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1794
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:23 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":4},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:23 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=0
Date=Tue, 24 Nov 2026 08:47:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

<binary or unspecified response body omitted>
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1985
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":4},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:24.110756Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7495/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7495,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7495/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	page=0
				size=1000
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
Content-Length=79
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:25 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[],"page":{"size":1000,"number":0,"totalElements":0,"totalPages":0}}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7495
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=0
Date=Tue, 24 Nov 2026 08:47:25 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

<binary or unspecified response body omitted>
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7495
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=554
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:25 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:25.486857Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:46:56 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7496,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:46:58 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3874,"storage":{"id":7496,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:46:58.455916314Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7496,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:46:58 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3874,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:46:58.455916Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:46:58.750187741Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7496/inventory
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
    "resources": [
        {
            "resourceId": 7378,
            "amount": 10.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7379,
            "amount": 5.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7380,
            "amount": 7.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1795
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:00 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1","alias":null,"items":[{"id":17875,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":10.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17876,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"amount":5.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17877,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"amount":7.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.233275Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:00 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7497,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7497,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:01 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3876,"storage":{"id":7497,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:01.022372615Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7497,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:01 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3876,"storage":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:01.022373Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:01.316428041Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497/inventory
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
    "resources": [
        {
            "resourceId": 7378,
            "amount": 9.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=900
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:01 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","alias":null,"items":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":9.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.733547Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7497
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1083
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:02 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","alias":null,"items":[{"id":17878,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7495,"name":"inv-revert-508b9cf4-root-loc_1795509992715_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:46:52.733547Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7497
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7497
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:03 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3876,"storage":{"id":7497,"name":"inv-revert-508b9cf4-control-loc_1795510012503_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:01.022373Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:01.316428Z","closedAt":"2026-11-24T08:47:01.941537Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7378, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-508b9cf4-surplus_1795510014249_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7378&storageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7378
				storageId=7496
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
Content-Length=323
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:03 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55247,"amount":10.00000,"date":null,"batchUuid":"45c549d6-92e6-44b8-b346-4dfd6b8503a5","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7379&storageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7379
				storageId=7496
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:03 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55248,"amount":5.00000,"date":null,"batchUuid":"1616c212-f76b-44fe-80e3-0817ef66002a","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7380&storageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7380
				storageId=7496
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:04 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55249,"amount":7.00000,"date":null,"batchUuid":"561fd02c-5c43-4c20-8abc-78c09add3a72","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7381&storageId=7496
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7381
				storageId=7496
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
Content-Length=2
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:04 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7496&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7496
				from=2026-11-24
				to=2026-11-24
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:04 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:55.383179Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.917786Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:46:54.534079Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"toUnit":{"id":7496,"name":"inv-revert-508b9cf4-source-loc_1795510011859_T1"},"comment":null}],"totalByOperations":{"added":null,"removed":null,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7378,"imagePath":null,"name":"inv-revert-508b9cf4-surplus_1795510014249_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7379,"imagePath":null,"name":"inv-revert-508b9cf4-shortage_1795510014714_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7380,"imagePath":null,"name":"inv-revert-508b9cf4-sibling_1795510015112_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7499,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7499,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3880,"storage":{"id":7499,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:31.584616363Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7499,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3880,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:31.584616Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:31.930292990Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory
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
    "resources": [
        {
            "resourceId": 7384,
            "amount": 7.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7382,
            "amount": 10.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7383,
            "amount": 5.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1795
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":10.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17882,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"amount":5.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7500,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7500,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3881,"storage":{"id":7500,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:33.267479465Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7500,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3881,"storage":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:33.267479Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:33.688215545Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory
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
    "resources": [
        {
            "resourceId": 7382,
            "amount": 9.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=900
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","alias":null,"items":[{"id":17883,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":9.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.452675Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1083
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","alias":null,"items":[{"id":17883,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.452675Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&page=0&size=100&parentStorageId=7500
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				page=0
				size=100
				parentStorageId=7500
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3881,"storage":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:47:33.267479Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:33.688216Z","closedAt":"2026-11-24T08:47:34.132904Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7382, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-5f67aa13-surplus_1795510049662_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7382&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7382
				storageId=7499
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
Content-Length=323
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55253,"amount":10.00000,"date":null,"batchUuid":"290c923d-1540-4508-a941-df7053a7c60a","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7383&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7383
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55254,"amount":5.00000,"date":null,"batchUuid":"73bb8b95-3ffc-433e-9174-17a15813e3f8","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7384&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7384
				storageId=7499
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
Content-Length=322
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55252,"amount":7.00000,"date":null,"batchUuid":"d21d3f17-90ac-4e82-a64a-767f0c395177","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7385&storageId=7499
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7385
				storageId=7499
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
Content-Length=2
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7499&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7499
				from=2026-11-24
				to=2026-11-24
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.202689Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"toUnit":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"comment":null}],"totalByOperations":{"added":null,"removed":null,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7383,"imagePath":null,"name":"inv-revert-5f67aa13-shortage_1795510050034_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

cleanup verified

```text
archived location 7500
```

cleanup verified

```text
archived location 7499
```

cleanup verified

```text
archived location 7498
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:48 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7500,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	page=0
				size=1000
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
Content-Length=527
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:49 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17883,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":22.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":1}],"page":{"size":1000,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:49 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7500,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:50 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7500,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7500,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:50 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3883,"storage":{"id":7500,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:50.436357013Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7500,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:50 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3883,"storage":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:50.436357Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:50.795160050Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory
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
    "resources": [
        {
            "resourceId": 7382,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=900
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:51 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","alias":null,"items":[{"id":17883,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.452675Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:51 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7500,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=0
Date=Tue, 24 Nov 2026 08:47:51 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

<binary or unspecified response body omitted>
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7500
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1084
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:52 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","alias":null,"items":[{"id":17883,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7500,"name":"inv-revert-5f67aa13-control-loc_1795510048277_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:51.855420Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:52 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7499,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	page=0
				size=1000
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
Content-Length=1420
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:52 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":2.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":2},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":7.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":3.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0}],"page":{"size":1000,"number":0,"totalElements":3,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:53 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7499,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:53 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7499,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7499,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:54 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3884,"storage":{"id":7499,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:47:53.999340529Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory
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
    "storageId": 7499,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:54 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3884,"storage":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:47:53.999341Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:47:54.336283929Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory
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
    "resources": [
        {
            "resourceId": 7382,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7384,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7385,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "comment": null,
    "knownResourceIds": null
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1791
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:54 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:28.055755Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7499,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=0
Date=Tue, 24 Nov 2026 08:47:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

<binary or unspecified response body omitted>
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7499
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=1982
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","alias":null,"items":[{"id":17881,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7382,"imagePath":null,"name":"inv-revert-5f67aa13-surplus_1795510049662_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:29.870819Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17880,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7384,"imagePath":null,"name":"inv-revert-5f67aa13-sibling_1795510050366_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.562761Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17884,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7385,"imagePath":null,"name":"inv-revert-5f67aa13-added_1795510050725_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:47:30.916743Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7499,"name":"inv-revert-5f67aa13-source-loc_1795510047878_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:55.483201Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7498/inventory/state
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=50
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:56 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7498,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7498/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	page=0
				size=1000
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
Content-Length=79
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:56 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[],"page":{"size":1000,"number":0,"totalElements":0,"totalPages":0}}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7498
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=0
Date=Tue, 24 Nov 2026 08:47:56 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

<binary or unspecified response body omitted>
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7498
Proxy:			<none>
Request params:	<none>
Query params:	<none>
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
Content-Length=554
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:47:57 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7498,"name":"inv-revert-5f67aa13-root-loc_1795510047466_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:47:56.965650Z","updatedBy":"vector"}
```
