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
    "type": "CREATE",
    "storageId": 15238,
    "reason": "ecr-132c80b1 reason",
    "proposed": {
        "name": "ecr-132c80b1-proposed_1796638897391_T1",
        "measurementUnitId": 1,
        "categoryId": 1,
        "properties": [
            
        ],
        "notes": null,
        "removeImage": null
    },
    "imageAction": "KEEP"
}
Body:			<none>

```
