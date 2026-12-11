# Sanitized HTTP evidence — inventory-revert-20261124-initial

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
    "storageId": 7440,
    "comment": "inv-revert-a92ed5fb request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:22 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3794,"storage":{"id":7440,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:22.485777161Z","requestedBy":"vector","requestedComment":"inv-revert-a92ed5fb request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7440,
    "comment": "inv-revert-a92ed5fb approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=519
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:22 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3794,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:27:22.485777Z","requestedBy":"vector","requestedComment":"inv-revert-a92ed5fb request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:22.815311146Z","closedAt":null,"resolutionComment":"inv-revert-a92ed5fb approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Date=Tue, 24 Nov 2026 08:27:23 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17796,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"amount":5.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory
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
            "resourceId": 7306,
            "amount": 7.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7307,
            "amount": 3.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7304,
            "amount": 15.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7305,
            "amount": 0.0,
            "batchUuid": null,
            "version": 0,
            "removed": true,
            "batches": [
                
            ]
        }
    ],
    "comment": "inv-revert-a92ed5fb completed",
    "knownResourceIds": [
        7304,
        7305,
        7306
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1796
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:23 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":15.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":3.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?parentStorageId=7440&sort=id%2Casc&page=0&size=100
Proxy:			<none>
Request params:	<none>
Query params:	parentStorageId=7440
				sort=id,asc
				page=0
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3792,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:27:15.403427Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:15.749318Z","closedAt":"2026-11-24T08:27:17.404768Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 7.0, "resourceId": 7306, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-sibling_1795508832130_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7304, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-surplus_1795508831328_T1", "resourceCategoryId": 1}, {"diffAmount": 5.0, "resourceId": 7305, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-shortage_1795508831758_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3794,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:27:22.485777Z","requestedBy":"vector","requestedComment":"inv-revert-a92ed5fb request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:22.815311Z","closedAt":"2026-11-24T08:27:23.669488Z","resolutionComment":"inv-revert-a92ed5fb approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-a92ed5fb completed","diff":[{"diffAmount": 5.00000, "resourceId": 7304, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-a92ed5fb-surplus_1795508831328_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7307, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-added_1795508832470_T1", "resourceCategoryId": 1}, {"diffAmount": -5.00000, "resourceId": 7305, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-a92ed5fb-shortage_1795508831758_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Date=Tue, 24 Nov 2026 08:27:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Date=Tue, 24 Nov 2026 08:27:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Date=Tue, 24 Nov 2026 08:27:25 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Date=Tue, 24 Nov 2026 08:27:25 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory/3794/revert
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
    "comment": "Звірку проведено помилково"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=546
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3794,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:22.485777Z","requestedBy":"vector","requestedComment":"inv-revert-a92ed5fb request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":"2026-11-24T08:27:26.044449761Z","revertedBy":"vector","revertComment":"Звірку проведено помилково"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2},{"id":17800,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"amount":5.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7304&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7304
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55166,"amount":10.00000,"date":null,"batchUuid":"9d9c9b3f-9c92-42eb-95b3-e0b55ea14717","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7305&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7305
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:27 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55171,"amount":5.00000,"date":null,"batchUuid":"5c1a520e-6270-4ce1-8b48-26c06582d055","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7306&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7306
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:27 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55168,"amount":7.00000,"date":null,"batchUuid":"21ffe8b3-7b9d-4250-a0c5-9eac0a343bfa","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7307&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7307
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:28 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7440&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7440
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
Date=Tue, 24 Nov 2026 08:27:28 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"toUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"toUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"toUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"comment":null}],"totalByOperations":{"added":null,"removed":null,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441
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
Date=Tue, 24 Nov 2026 08:27:29 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","alias":null,"items":[{"id":17798,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:09.385927Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?parentStorageId=7441&sort=id%2Casc&page=0&size=100
Proxy:			<none>
Request params:	<none>
Query params:	parentStorageId=7441
				sort=id,asc
				page=0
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:29 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3793,"storage":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:27:18.342253Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:18.741775Z","closedAt":"2026-11-24T08:27:19.193346Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7304, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-surplus_1795508831328_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7439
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
Date=Tue, 24 Nov 2026 08:27:30 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:04.098066Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?parentStorageId=7440&sort=id%2Casc&page=0&size=100
Proxy:			<none>
Request params:	<none>
Query params:	parentStorageId=7440
				sort=id,asc
				page=0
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
Content-Length=1675
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:30 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3792,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:27:15.403427Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:15.749318Z","closedAt":"2026-11-24T08:27:17.404768Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 7.0, "resourceId": 7306, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-sibling_1795508832130_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7304, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-surplus_1795508831328_T1", "resourceCategoryId": 1}, {"diffAmount": 5.0, "resourceId": 7305, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-shortage_1795508831758_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3794,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:22.485777Z","requestedBy":"vector","requestedComment":"inv-revert-a92ed5fb request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":[],"revertedAt":"2026-11-24T08:27:26.044450Z","revertedBy":"vector","revertComment":"Звірку проведено помилково"}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

cleanup verified

```text
archived location 7441
```

cleanup verified

```text
archived location 7440
```

cleanup verified

```text
archived location 7439
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7441,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	size=1000
				page=0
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
Content-Length=526
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17798,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":9.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0}],"page":{"size":1000,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7441,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7441,"state":"CLOSED","comment":null}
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
    "storageId": 7441,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3795,"storage":{"id":7441,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:33.355236406Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7441,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3795,"storage":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:27:33.355236Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:33.729183829Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory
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
            "resourceId": 7304,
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
Date=Tue, 24 Nov 2026 08:27:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","alias":null,"items":[{"id":17798,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:09.385927Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7441,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441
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
Date=Tue, 24 Nov 2026 08:27:35 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441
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
Date=Tue, 24 Nov 2026 08:27:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","alias":null,"items":[{"id":17798,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:35.235816Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7440,"state":"REQUESTED","comment":null}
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
    "storageId": 7440,
    "comment": "automation cleanup",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=590
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3794,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"REJECTED","requestedAt":"2026-11-24T08:27:22.485777Z","requestedBy":"vector","requestedComment":"inv-revert-a92ed5fb request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":"2026-11-24T08:27:36.361257917Z","resolutionComment":"automation cleanup","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":"2026-11-24T08:27:26.044450Z","revertedBy":"vector","revertComment":"Звірку проведено помилково"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	size=1000
				page=0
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
Content-Length=1870
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":10.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":2},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17800,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"amount":5.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":0.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":1}],"page":{"size":1000,"number":0,"totalElements":4,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7440,"state":"REJECTED","comment":"automation cleanup"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7440,"state":"REJECTED","comment":"automation cleanup"}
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
    "storageId": 7440,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3796,"storage":{"id":7440,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:37.909611591Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7440,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3796,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:27:37.909612Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:38.251812357Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory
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
            "resourceId": 7304,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7306,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7305,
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17800,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7440,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Date=Tue, 24 Nov 2026 08:27:39 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17800,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17799,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7307,"imagePath":null,"name":"inv-revert-a92ed5fb-added_1795508832470_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.639547Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:39.567165Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7439/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:40 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7439,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7439/inventory?size=1000&page=0
Proxy:			<none>
Request params:	<none>
Query params:	size=1000
				page=0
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
Date=Tue, 24 Nov 2026 08:27:40 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7439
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
Date=Tue, 24 Nov 2026 08:27:41 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7439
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
Date=Tue, 24 Nov 2026 08:27:41 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:41.041222Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:12 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7440,"state":"CLOSED","comment":null}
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
    "storageId": 7440,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:15 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3792,"storage":{"id":7440,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:15.403426505Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7440,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:15 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3792,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:27:15.403427Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:15.749318340Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7440/inventory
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
            "resourceId": 7304,
            "amount": 10.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7305,
            "amount": 5.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7306,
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
Date=Tue, 24 Nov 2026 08:27:17 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1","alias":null,"items":[{"id":17795,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":10.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17796,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"amount":5.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17797,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"amount":7.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:08.822656Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory/state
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
Date=Tue, 24 Nov 2026 08:27:17 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7441,"state":"CLOSED","comment":null}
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
    "storageId": 7441,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3793,"storage":{"id":7441,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:27:18.342253302Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7441,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3793,"storage":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:27:18.342253Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:18.741775197Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441/inventory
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
            "resourceId": 7304,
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
Date=Tue, 24 Nov 2026 08:27:19 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","alias":null,"items":[{"id":17798,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":9.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:09.385927Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7441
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
Date=Tue, 24 Nov 2026 08:27:19 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","alias":null,"items":[{"id":17798,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7439,"name":"inv-revert-a92ed5fb-root-loc_1795508807885_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:27:09.385927Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?parentStorageId=7441&sort=id%2Casc&page=0&size=100
Proxy:			<none>
Request params:	<none>
Query params:	parentStorageId=7441
				sort=id,asc
				page=0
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:27:20 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3793,"storage":{"id":7441,"name":"inv-revert-a92ed5fb-control-loc_1795508829112_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:27:18.342253Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:27:18.741775Z","closedAt":"2026-11-24T08:27:19.193346Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7304, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-a92ed5fb-surplus_1795508831328_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7304&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7304
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:20 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55166,"amount":10.00000,"date":null,"batchUuid":"9d9c9b3f-9c92-42eb-95b3-e0b55ea14717","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7305&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7305
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:21 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55167,"amount":5.00000,"date":null,"batchUuid":"5c1a520e-6270-4ce1-8b48-26c06582d055","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7306&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7306
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:21 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55168,"amount":7.00000,"date":null,"batchUuid":"21ffe8b3-7b9d-4250-a0c5-9eac0a343bfa","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?resourceId=7307&storageId=7440
Proxy:			<none>
Request params:	<none>
Query params:	resourceId=7307
				storageId=7440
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
Date=Tue, 24 Nov 2026 08:27:21 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7440&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7440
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
Date=Tue, 24 Nov 2026 08:27:21 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:12.314901Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"toUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.958659Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"toUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:27:11.608323Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"toUnit":{"id":7440,"name":"inv-revert-a92ed5fb-source-loc_1795508828427_T1"},"comment":null}],"totalByOperations":{"added":null,"removed":null,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7304,"imagePath":null,"name":"inv-revert-a92ed5fb-surplus_1795508831328_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7305,"imagePath":null,"name":"inv-revert-a92ed5fb-shortage_1795508831758_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7306,"imagePath":null,"name":"inv-revert-a92ed5fb-sibling_1795508832130_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```
