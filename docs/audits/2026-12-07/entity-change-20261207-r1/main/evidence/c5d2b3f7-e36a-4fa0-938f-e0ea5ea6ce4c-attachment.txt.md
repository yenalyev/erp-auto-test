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
    "storageId": 15160,
    "reason": "ecr-9895aa9e reason",
    "proposed": {
        "name": "ecr-9895aa9e-proposed_1796634889892_T1",
        "measurementUnitId": 1,
        "categoryId": 1,
        "properties": [
            
        ],
        "notes": null,
        "removeImage": null
    },
    "resourceId": 17352,
    "imageAction": "KEEP"
}
Body:			<none>

```
