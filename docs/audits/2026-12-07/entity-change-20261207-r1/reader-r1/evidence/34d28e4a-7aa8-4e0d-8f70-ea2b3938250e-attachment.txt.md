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
    "storageId": 15202,
    "reason": "ecr-95baeddc reason",
    "proposed": {
        "name": "ecr-95baeddc-proposed_1796635139294_T1",
        "measurementUnitId": 1,
        "categoryId": 1,
        "properties": [
            
        ],
        "notes": null,
        "removeImage": null
    },
    "resourceId": 17407,
    "imageAction": "KEEP"
}
Body:			<none>

```
