# HTTP Request

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/resource-change-requests
Proxy:			<none>
Request params:	<none>
Query params:	<none>
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=multipart/form-data
Cookies: <redacted>
Multiparts:		------------
				Content-Disposition: form-data; name = request; filename = file
				Content-Type: application/json

				{
    "type": "UPDATE",
    "storageId": 15220,
    "reason": "ecr-5a6d34df reason",
    "proposed": {
        "name": "ecr-5a6d34df-proposed_1796635300151_T1",
        "measurementUnitId": 1,
        "categoryId": 1,
        "properties": [
            
        ],
        "notes": null,
        "removeImage": null
    },
    "resourceId": 17430,
    "imageAction": "KEEP"
}
Body:			<none>

```
