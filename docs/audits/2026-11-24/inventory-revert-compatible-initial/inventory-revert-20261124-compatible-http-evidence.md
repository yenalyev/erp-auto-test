# Sanitized HTTP evidence — inventory-revert-20261124-compatible

Client request intervals (monotonic ns)

```text
Timed[start=502820482499700, end=502820818077200, status=200]
Timed[start=502820482495700, end=502820971184100, status=200]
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
    "storageId": 7490,
    "comment": "inv-revert-8c0e97bf request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3866,"storage":{"id":7490,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:32.484023892Z","requestedBy":"vector","requestedComment":"inv-revert-8c0e97bf request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7490,
    "comment": "inv-revert-8c0e97bf approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=519
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3866,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:32.484024Z","requestedBy":"vector","requestedComment":"inv-revert-8c0e97bf request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:32.840912965Z","closedAt":null,"resolutionComment":"inv-revert-8c0e97bf approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":5.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory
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
            "resourceId": 7372,
            "amount": 7.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7371,
            "amount": 2.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7370,
            "amount": 10.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        }
    ],
    "comment": "inv-revert-8c0e97bf completed",
    "knownResourceIds": [
        7370,
        7371,
        7372
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1803
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":2.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7490&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7490
				size=100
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
Content-Length=1885
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3864,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:26.155666Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:26.502522Z","closedAt":"2026-11-24T08:42:27.471942Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 7.0, "resourceId": 7372, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-sibling_1795509743586_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7370, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-surplus_1795509742747_T1", "resourceCategoryId": 1}, {"diffAmount": 5.0, "resourceId": 7371, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-shortage_1795509743179_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3866,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:32.484024Z","requestedBy":"vector","requestedComment":"inv-revert-8c0e97bf request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:32.840913Z","closedAt":"2026-11-24T08:42:33.615087Z","resolutionComment":"inv-revert-8c0e97bf approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-8c0e97bf completed","diff":[{"diffAmount": -3.00000, "resourceId": 7371, "afterAmount": 2.0, "beforeAmount": 5.00000, "resourceName": "inv-revert-8c0e97bf-shortage_1795509743179_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"CLOSED","comment":null}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/3866/revert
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
Date=Tue, 24 Nov 2026 08:42:35 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3866,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:32.484024Z","requestedBy":"vector","requestedComment":"inv-revert-8c0e97bf request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":"2026-11-24T08:42:35.938685905Z","revertedBy":"vector","revertComment":"compatible"}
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
    "description": "inv-revert-8c0e97bf compatible issue",
    "items": [
        {
            "resourceId": 7371,
            "amount": 1.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        }
    ],
    "senderId": 7490,
    "recipientId": 7491,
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
Date=Tue, 24 Nov 2026 08:42:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27770,"version":0,"type":"RESOURCE","state":"CREATED","description":"inv-revert-8c0e97bf compatible issue","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.0,"batches":[{"id":52013,"amount":1.0,"batchUuid":"e7eed54a-1b90-4b6a-8661-0fca66fa9d5e","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7489},"recipient":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7489},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":null,"canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:42:35.976836322Z","updatedAt":"2026-11-24T08:42:35.976836322Z"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":4.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7490&resourceId=7371
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7490
				resourceId=7371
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
Date=Tue, 24 Nov 2026 08:42:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55237,"amount":4.00000,"date":null,"batchUuid":"e7eed54a-1b90-4b6a-8661-0fca66fa9d5e","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7490&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7490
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
Date=Tue, 24 Nov 2026 08:42:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"comment":null},{"date":"2026-11-24","amount":1.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"resourceOperationType":"REMOVED","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1"},"comment":"inv-revert-8c0e97bf compatible issue"}],"totalByOperations":{"added":null,"removed":1.00000,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":1.00000,"totalAmount":null,"weightSpec":null}],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7490&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7490
				size=100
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
Content-Length=1635
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:37 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3864,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:26.155666Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:26.502522Z","closedAt":"2026-11-24T08:42:27.471942Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 7.0, "resourceId": 7372, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-sibling_1795509743586_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7370, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-surplus_1795509742747_T1", "resourceCategoryId": 1}, {"diffAmount": 5.0, "resourceId": 7371, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-shortage_1795509743179_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3866,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:32.484024Z","requestedBy":"vector","requestedComment":"inv-revert-8c0e97bf request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":[],"revertedAt":"2026-11-24T08:42:35.938686Z","revertedBy":"vector","revertComment":"compatible"}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"REQUESTED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491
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
Date=Tue, 24 Nov 2026 08:42:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","alias":null,"items":[{"id":17868,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:21.404465Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7491&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7491
				size=100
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:38 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3865,"storage":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:28.251435Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:28.589925Z","closedAt":"2026-11-24T08:42:29.033212Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7370, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-surplus_1795509742747_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7489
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
Date=Tue, 24 Nov 2026 08:42:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:15.631459Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27770/resolve?storageId=7491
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
Date=Tue, 24 Nov 2026 08:42:39 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27770,"version":1,"type":"RESOURCE","state":"FINISHED","description":"inv-revert-8c0e97bf compatible issue","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":52013,"amount":1.00000,"batchUuid":"e7eed54a-1b90-4b6a-8661-0fca66fa9d5e","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7489},"recipient":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7489},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":"2026-11-24T08:42:39.796339674Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:42:35.976836Z","updatedAt":"2026-11-24T08:42:39.807964335Z"}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27770?storageId=7490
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
HTTP/1.1 400 Bad Request
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:40 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"errors":[{"field":"state","messages":["Це переміщення вже не можна редагувати чи видалити"]}]}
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
    "storageId": 7493,
    "comment": "inv-revert-90857a01 request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:00 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3871,"storage":{"id":7493,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:43:00.943304755Z","requestedBy":"vector","requestedComment":"inv-revert-90857a01 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7493,
    "comment": "inv-revert-90857a01 approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=519
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:01 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3871,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:43:00.943305Z","requestedBy":"vector","requestedComment":"inv-revert-90857a01 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:43:01.272291523Z","closedAt":null,"resolutionComment":"inv-revert-90857a01 approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:01 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":10.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17871,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"amount":5.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory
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
            "resourceId": 7374,
            "amount": 15.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7377,
            "amount": 3.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7376,
            "amount": 7.0,
            "batchUuid": null,
            "version": 0,
            "batches": [
                
            ]
        },
        {
            "resourceId": 7375,
            "amount": 0.0,
            "batchUuid": null,
            "version": 0,
            "removed": true,
            "batches": [
                
            ]
        }
    ],
    "comment": "inv-revert-90857a01 completed",
    "knownResourceIds": [
        7374,
        7375,
        7376
    ]
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1796
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:02 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":15.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7493&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7493
				size=100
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:02 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3869,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:55.191360Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:55.526270Z","closedAt":"2026-11-24T08:42:55.898579Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 5.0, "resourceId": 7375, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-shortage_1795509773546_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7376, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-sibling_1795509773888_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7374, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3871,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:43:00.943305Z","requestedBy":"vector","requestedComment":"inv-revert-90857a01 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:43:01.272292Z","closedAt":"2026-11-24T08:43:01.999697Z","resolutionComment":"inv-revert-90857a01 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-90857a01 completed","diff":[{"diffAmount": -5.00000, "resourceId": 7375, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-90857a01-shortage_1795509773546_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7377, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-added_1795509774243_T1", "resourceCategoryId": 1}, {"diffAmount": 5.00000, "resourceId": 7374, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:02 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:03 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:03 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:03 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":15.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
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
    "description": "Іграшки & Для автомобілів",
    "items": [
        {
            "resourceId": 7374,
            "amount": 13.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                
            ]
        }
    ],
    "senderId": 7493,
    "recipientId": 7494,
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
Content-Length=1562
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:04 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27771,"version":0,"type":"RESOURCE","state":"CREATED","description":"Іграшки & Для автомобілів","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":13.0,"batches":[{"id":52014,"amount":13.0,"batchUuid":"2fc82ea9-13dd-41fd-9725-78b2f8981137","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7492},"recipient":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7492},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":null,"canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:43:04.235837058Z","updatedAt":"2026-11-24T08:43:04.235837058Z"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7493&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7493
				size=100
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:04 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3869,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:55.191360Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:55.526270Z","closedAt":"2026-11-24T08:42:55.898579Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 5.0, "resourceId": 7375, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-shortage_1795509773546_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7376, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-sibling_1795509773888_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7374, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3871,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:43:00.943305Z","requestedBy":"vector","requestedComment":"inv-revert-90857a01 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:43:01.272292Z","closedAt":"2026-11-24T08:43:01.999697Z","resolutionComment":"inv-revert-90857a01 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-90857a01 completed","diff":[{"diffAmount": -5.00000, "resourceId": 7375, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-90857a01-shortage_1795509773546_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7377, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-added_1795509774243_T1", "resourceCategoryId": 1}, {"diffAmount": 5.00000, "resourceId": 7374, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:05 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7374
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7374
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
Date=Tue, 24 Nov 2026 08:43:05 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55243,"amount":2.00000,"date":null,"batchUuid":"2fc82ea9-13dd-41fd-9725-78b2f8981137","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7375
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7375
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
Date=Tue, 24 Nov 2026 08:43:05 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7376
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7376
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
Date=Tue, 24 Nov 2026 08:43:06 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55241,"amount":7.00000,"date":null,"batchUuid":"cf0f4e77-b934-4ff7-8479-7a315604232d","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7377
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7377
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
Date=Tue, 24 Nov 2026 08:43:06 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55245,"amount":3.00000,"date":null,"batchUuid":"dc692181-c00b-4d7f-b988-882dbac633f1","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7493&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7493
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
Date=Tue, 24 Nov 2026 08:43:07 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"resourceOperationType":"REMOVED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":"inv-revert-90857a01 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":"inv-revert-90857a01 completed"},{"date":"2026-11-24","amount":3.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":"inv-revert-90857a01 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":13.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"REMOVED","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1"},"comment":"Іграшки & Для автомобілів"}],"totalByOperations":{"added":null,"removed":13.00000,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":13.00000,"totalAmount":null,"weightSpec":null}],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":15.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":3.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null}],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory/3871/revert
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
Date=Tue, 24 Nov 2026 08:43:07 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"errors":[{"field":null,"messages":["Залишок «inv-revert-90857a01-surplus_1795509773195_T1» стане від'ємним: на локації 2, зміна -5"]}]}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7493&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7493
				size=100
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
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:08 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"content":[{"id":3869,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:55.191360Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:55.526270Z","closedAt":"2026-11-24T08:42:55.898579Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 5.0, "resourceId": 7375, "afterAmount": 5.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-shortage_1795509773546_T1", "resourceCategoryId": 1}, {"diffAmount": 7.0, "resourceId": 7376, "afterAmount": 7.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-sibling_1795509773888_T1", "resourceCategoryId": 1}, {"diffAmount": 10.0, "resourceId": 7374, "afterAmount": 10.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null},{"id":3871,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:43:00.943305Z","requestedBy":"vector","requestedComment":"inv-revert-90857a01 request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:43:01.272292Z","closedAt":"2026-11-24T08:43:01.999697Z","resolutionComment":"inv-revert-90857a01 approval","resolutionBy":"vector","completedBy":"vector","completedComment":"inv-revert-90857a01 completed","diff":[{"diffAmount": -5.00000, "resourceId": 7375, "afterAmount": 0, "beforeAmount": 5.00000, "resourceName": "inv-revert-90857a01-shortage_1795509773546_T1", "resourceCategoryId": 1}, {"diffAmount": 3.0, "resourceId": 7377, "afterAmount": 3.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-added_1795509774243_T1", "resourceCategoryId": 1}, {"diffAmount": 5.00000, "resourceId": 7374, "afterAmount": 15.0, "beforeAmount": 10.00000, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:08 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":2.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7374
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7374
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
Date=Tue, 24 Nov 2026 08:43:09 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55243,"amount":2.00000,"date":null,"batchUuid":"2fc82ea9-13dd-41fd-9725-78b2f8981137","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7375
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7375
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
Date=Tue, 24 Nov 2026 08:43:09 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7376
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7376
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
Date=Tue, 24 Nov 2026 08:43:09 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55241,"amount":7.00000,"date":null,"batchUuid":"cf0f4e77-b934-4ff7-8479-7a315604232d","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7377
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7377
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
Date=Tue, 24 Nov 2026 08:43:10 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55245,"amount":3.00000,"date":null,"batchUuid":"dc692181-c00b-4d7f-b988-882dbac633f1","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7493&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7493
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
Date=Tue, 24 Nov 2026 08:43:10 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"resourceOperationType":"REMOVED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":"inv-revert-90857a01 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":"inv-revert-90857a01 completed"},{"date":"2026-11-24","amount":3.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":"inv-revert-90857a01 completed"},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":13.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"REMOVED","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1"},"comment":"Іграшки & Для автомобілів"}],"totalByOperations":{"added":null,"removed":13.00000,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":13.00000,"totalAmount":null,"weightSpec":null}],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":15.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":3.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null}],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494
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
Date=Tue, 24 Nov 2026 08:43:10 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","alias":null,"items":[{"id":17873,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:52.155824Z","updatedBy":"vector"}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27771/resolve?storageId=7494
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
Content-Length=1596
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:11 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":27771,"version":1,"type":"RESOURCE","state":"FINISHED","description":"Іграшки & Для автомобілів","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":13.00000,"batches":[{"id":52014,"amount":13.00000,"batchUuid":"2fc82ea9-13dd-41fd-9725-78b2f8981137","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7492},"recipient":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":7492},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"date":"2026-11-24","receivedAt":"2026-11-24T08:43:11.183008089Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-11-24T08:43:04.235837Z","updatedAt":"2026-11-24T08:43:11.190856554Z"}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27771?storageId=7493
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
HTTP/1.1 400 Bad Request
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:11 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"errors":[{"field":"state","messages":["Це переміщення вже не можна редагувати чи видалити"]}]}
```

cleanup verified

```text
archived location 7494
```

cleanup verified

```text
archived location 7493
```

cleanup verified

```text
archived location 7492
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:12 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7494,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory?size=1000&page=0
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
Content-Length=527
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:12 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17873,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":22.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":1}],"page":{"size":1000,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:12 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7494,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:13 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7494,"state":"CLOSED","comment":null}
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
    "storageId": 7494,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:13 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3872,"storage":{"id":7494,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:43:13.356504537Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7494,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:13 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3872,"storage":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:43:13.356505Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:43:13.665012576Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory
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
            "resourceId": 7374,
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
Date=Tue, 24 Nov 2026 08:43:13 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","alias":null,"items":[{"id":17873,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:52.155824Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:14 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7494,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494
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
Date=Tue, 24 Nov 2026 08:43:14 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494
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
Date=Tue, 24 Nov 2026 08:43:14 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","alias":null,"items":[{"id":17873,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:43:14.555184Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:15 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7493,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory?size=1000&page=0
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
Content-Length=1420
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:15 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":2.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":2},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":3.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0}],"page":{"size":1000,"number":0,"totalElements":3,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:15 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7493,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:16 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7493,"state":"CLOSED","comment":null}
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
    "storageId": 7493,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:16 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3873,"storage":{"id":7493,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:43:16.402518266Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7493,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:43:16 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3873,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:43:16.402518Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:43:16.816694361Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory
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
            "resourceId": 7374,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7376,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7377,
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
Date=Tue, 24 Nov 2026 08:43:17 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:17 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7493,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:17 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493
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
Date=Tue, 24 Nov 2026 08:43:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":3},{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17874,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7377,"imagePath":null,"name":"inv-revert-90857a01-added_1795509774243_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.456249Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:43:17.908852Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7492/inventory/state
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
Date=Tue, 24 Nov 2026 08:43:18 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7492,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7492/inventory?size=1000&page=0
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
Date=Tue, 24 Nov 2026 08:43:18 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7492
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
Date=Tue, 24 Nov 2026 08:43:19 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7492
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
Date=Tue, 24 Nov 2026 08:43:19 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:43:19.044777Z","updatedBy":"vector"}
```

cleanup verified

```text
archived location 7491
```

cleanup verified

```text
archived location 7490
```

cleanup verified

```text
archived location 7489
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:40 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7491,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory?size=1000&page=0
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
Content-Length=975
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:41 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17868,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":9.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17869,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":1.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":1}],"page":{"size":1000,"number":0,"totalElements":2,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:41 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7491,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:41 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7491,"state":"CLOSED","comment":null}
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
    "storageId": 7491,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:42 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3867,"storage":{"id":7491,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:42.289339703Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7491,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:42 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3867,"storage":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:42.289340Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:42.612509745Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory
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
            "resourceId": 7370,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7371,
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
Date=Tue, 24 Nov 2026 08:42:43 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","alias":null,"items":[{"id":17868,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17869,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:21.404465Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:43 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7491,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491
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
Date=Tue, 24 Nov 2026 08:42:43 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491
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
Date=Tue, 24 Nov 2026 08:42:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","alias":null,"items":[{"id":17868,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17869,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":2}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:43.704851Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"REQUESTED","comment":null}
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
    "storageId": 7490,
    "comment": "automation cleanup",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=550
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3866,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"REJECTED","requestedAt":"2026-11-24T08:42:32.484024Z","requestedBy":"vector","requestedComment":"inv-revert-8c0e97bf request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":"2026-11-24T08:42:44.781578608Z","resolutionComment":"automation cleanup","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":"2026-11-24T08:42:35.938686Z","revertedBy":"vector","revertComment":"compatible"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory?size=1000&page=0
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
Content-Length=1424
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:45 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":4.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":3}],"page":{"size":1000,"number":0,"totalElements":3,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:45 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"REJECTED","comment":"automation cleanup"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:45 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"REJECTED","comment":"automation cleanup"}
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
    "storageId": 7490,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:46 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3868,"storage":{"id":7490,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:46.295224502Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7490,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:46 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3868,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:46.295225Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:46.611837301Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory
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
            "resourceId": 7370,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7372,
            "amount": 0.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7371,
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
Date=Tue, 24 Nov 2026 08:42:47 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":4},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":0.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:47 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"CLOSED","comment":null}
```

```text
Request method:	DELETE
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:47 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490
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
Date=Tue, 24 Nov 2026 08:42:48 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":4},{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":0.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":1}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:47.672155Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7489/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:48 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7489,"state":"CLOSED","comment":null}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7489/inventory?size=1000&page=0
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
Date=Tue, 24 Nov 2026 08:42:48 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7489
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
Date=Tue, 24 Nov 2026 08:42:49 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7489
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
Date=Tue, 24 Nov 2026 08:42:49 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1","alias":null,"items":[],"parent":null,"kind":"LOCATION","features":["RELOCATIONS"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":false,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:49.088186Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:24 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7490,"state":"CLOSED","comment":null}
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
    "storageId": 7490,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3864,"storage":{"id":7490,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:26.155665969Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7490,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3864,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:26.155666Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:26.502521595Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7490/inventory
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
            "resourceId": 7372,
            "amount": 7.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7371,
            "amount": 5.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7370,
            "amount": 10.0,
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
Date=Tue, 24 Nov 2026 08:42:27 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1","alias":null,"items":[{"id":17865,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"amount":7.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17866,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"amount":5.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17867,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":10.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:20.894343Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:27 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7491,"state":"CLOSED","comment":null}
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
    "storageId": 7491,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:28 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3865,"storage":{"id":7491,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:28.251435481Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7491,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:28 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3865,"storage":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:28.251435Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:28.589924822Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491/inventory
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
            "resourceId": 7370,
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
Date=Tue, 24 Nov 2026 08:42:29 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","alias":null,"items":[{"id":17868,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":9.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:21.404465Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7491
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
Date=Tue, 24 Nov 2026 08:42:29 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","alias":null,"items":[{"id":17868,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7489,"name":"inv-revert-8c0e97bf-root-loc_1795509721627_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:21.404465Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7491&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7491
				size=100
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:30 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3865,"storage":{"id":7491,"name":"inv-revert-8c0e97bf-control-loc_1795509741177_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:28.251435Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:28.589925Z","closedAt":"2026-11-24T08:42:29.033212Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7370, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-8c0e97bf-surplus_1795509742747_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7490&resourceId=7370
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7490
				resourceId=7370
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
Date=Tue, 24 Nov 2026 08:42:30 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55238,"amount":10.00000,"date":null,"batchUuid":"26bb0369-3dee-4262-b5f6-de739ced0082","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7490&resourceId=7371
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7490
				resourceId=7371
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
Date=Tue, 24 Nov 2026 08:42:30 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55237,"amount":5.00000,"date":null,"batchUuid":"e7eed54a-1b90-4b6a-8661-0fca66fa9d5e","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7490&resourceId=7372
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7490
				resourceId=7372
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
Date=Tue, 24 Nov 2026 08:42:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55236,"amount":7.00000,"date":null,"batchUuid":"67213ece-6c1f-47fa-bc2c-33739c9b05b3","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7490&resourceId=7373
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7490
				resourceId=7373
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
Date=Tue, 24 Nov 2026 08:42:31 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7490&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7490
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
Date=Tue, 24 Nov 2026 08:42:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.825144Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"comment":null},{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.409712Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:23.004612Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"toUnit":{"id":7490,"name":"inv-revert-8c0e97bf-source-loc_1795509740629_T1"},"comment":null}],"totalByOperations":{"added":null,"removed":null,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7370,"imagePath":null,"name":"inv-revert-8c0e97bf-surplus_1795509742747_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7371,"imagePath":null,"name":"inv-revert-8c0e97bf-shortage_1795509743179_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7372,"imagePath":null,"name":"inv-revert-8c0e97bf-sibling_1795509743586_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:54 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7493,"state":"CLOSED","comment":null}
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
    "storageId": 7493,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3869,"storage":{"id":7493,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:55.191360038Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7493,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=521
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3869,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:55.191360Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:55.526270237Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7493/inventory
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
            "resourceId": 7376,
            "amount": 7.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7375,
            "amount": 5.0,
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 7374,
            "amount": 10.0,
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
Date=Tue, 24 Nov 2026 08:42:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1","alias":null,"items":[{"id":17870,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"amount":7.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17871,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"amount":5.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0},{"id":17872,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":10.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:51.758949Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory/state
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
Date=Tue, 24 Nov 2026 08:42:56 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"storageId":7494,"state":"CLOSED","comment":null}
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
    "storageId": 7494,
    "comment": "automation inventory request",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=425
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:56 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3870,"storage":{"id":7494,"name":null},"state":"REQUESTED","requestedAt":"2026-11-24T08:42:56.788707278Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":null,"closedAt":null,"resolutionComment":null,"resolutionBy":null,"completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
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
    "storageId": 7494,
    "comment": "automation inventory approval",
    "reason": "PARTIAL_RECOUNT"
}

```

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=522
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:57 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":3870,"storage":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1"},"state":"OPEN","requestedAt":"2026-11-24T08:42:56.788707Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:57.268683623Z","closedAt":null,"resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":null,"completedComment":null,"diff":null,"revertedAt":null,"revertedBy":null,"revertComment":null}
```

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494/inventory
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
            "resourceId": 7374,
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
Date=Tue, 24 Nov 2026 08:42:57 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","alias":null,"items":[{"id":17873,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":9.0,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":null,"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:52.155824Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/7494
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
Date=Tue, 24 Nov 2026 08:42:58 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","alias":null,"items":[{"id":17873,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"amount":9.00000,"bookedAmount":null,"weight":0,"alertLimit":null,"version":0}],"parent":{"id":7492,"name":"inv-revert-90857a01-root-loc_1795509771087_T1"},"kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"milUnitType":null,"milUnitNumber":null,"milInfo":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1","milUnitType":null,"korpus":null,"bryhada":null,"polk":null,"batalion":null,"rota":null,"vzvod":null,"hrupa":null},"relation":"INTERNAL","active":true,"identifierNumber":null,"accessMode":"FULL_ACCESS","nameForInvoices":null,"updatedAt":"2026-11-24T08:42:52.155824Z","updatedBy":"vector"}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory/processes?sort=id%2Casc&parentStorageId=7494&size=100&page=0
Proxy:			<none>
Request params:	<none>
Query params:	sort=id,asc
				parentStorageId=7494
				size=100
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
Content-Length=793
Content-Type=application/json
Date=Tue, 24 Nov 2026 08:42:58 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"content":[{"id":3870,"storage":{"id":7494,"name":"inv-revert-90857a01-control-loc_1795509771965_T1"},"state":"CLOSED","requestedAt":"2026-11-24T08:42:56.788707Z","requestedBy":"vector","requestedComment":"automation inventory request","reason":"PARTIAL_RECOUNT","requestedChanges":null,"openedAt":"2026-11-24T08:42:57.268684Z","closedAt":"2026-11-24T08:42:57.717820Z","resolutionComment":"automation inventory approval","resolutionBy":"vector","completedBy":"vector","completedComment":null,"diff":[{"diffAmount": 9.0, "resourceId": 7374, "afterAmount": 9.0, "beforeAmount": 0, "resourceName": "inv-revert-90857a01-surplus_1795509773195_T1", "resourceCategoryId": 1}],"revertedAt":null,"revertedBy":null,"revertComment":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7374
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7374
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
Date=Tue, 24 Nov 2026 08:42:59 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55243,"amount":10.00000,"date":null,"batchUuid":"2fc82ea9-13dd-41fd-9725-78b2f8981137","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7375
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7375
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
Date=Tue, 24 Nov 2026 08:42:59 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55242,"amount":5.00000,"date":null,"batchUuid":"5ba7fb71-f734-40a5-a584-c9e6b15be70b","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7376
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7376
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
Date=Tue, 24 Nov 2026 08:42:59 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

[{"id":55241,"amount":7.00000,"date":null,"batchUuid":"cf0f4e77-b934-4ff7-8479-7a315604232d","batchNumber":"Партія невідомого походження","isProduced":false,"techmap":null,"storage":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"accResourceId":null,"accResourceName":null}]
```

```text
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=7493&resourceId=7377
Proxy:			<none>
Request params:	<none>
Query params:	storageId=7493
				resourceId=7377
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
Date=Tue, 24 Nov 2026 08:43:00 GMT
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
Request URI:	https://dev.cukerochka.sbs/server/api/v1/statistics/resource-operation-history?storageIds=7493&from=2026-11-24&to=2026-11-24
Proxy:			<none>
Request params:	<none>
Query params:	storageIds=7493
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
Date=Tue, 24 Nov 2026 08:43:00 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"operationHistoryList":[{"date":"2026-11-24","amount":5.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.733301Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":10.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:53.385869Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null},{"date":"2026-11-24","amount":7.00000,"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-11-24T08:42:54.080534Z"},"resourceOperationType":"ADDED_INV","fromUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"toUnit":{"id":7493,"name":"inv-revert-90857a01-source-loc_1795509771567_T1"},"comment":null}],"totalByOperations":{"added":null,"removed":null,"produced":null,"used":null,"lowValueWriteOff":null},"totalAddedResources":[],"totalRemovedResources":[],"totalProducedResources":[],"totalUsedResources":[],"totalAddedInvResources":[{"resource":{"active":null,"assetCategory":null,"category":null,"id":7374,"imagePath":null,"name":"inv-revert-90857a01-surplus_1795509773195_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":10.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7375,"imagePath":null,"name":"inv-revert-90857a01-shortage_1795509773546_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":5.00000,"totalAmount":null,"weightSpec":null},{"resource":{"active":null,"assetCategory":null,"category":null,"id":7376,"imagePath":null,"name":"inv-revert-90857a01-sibling_1795509773888_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":null,"updatedAt":null},"amount":7.00000,"totalAmount":null,"weightSpec":null}],"totalRemovedInvResources":[],"totalAddedDefectResources":[],"totalRemovedDefectResources":[],"totalIncidentResources":[],"totalLowValueWriteOffResources":[],"equipmentProducedCount":0}
```
