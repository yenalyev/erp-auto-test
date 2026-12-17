# HTTP Request

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/tech-map-change-requests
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
    "type": "UPDATE",
    "storageId": 15214,
    "reason": "ecr-527ed20a reason",
    "proposed": {
        "name": "ecr-527ed20a-proposed",
        "type": "PRODUCTION",
        "input": [
            {
                "resourceId": 17423,
                "amount": 10.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            },
            {
                "resourceId": 17424,
                "amount": 5.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            }
        ],
        "output": [
            {
                "resourceId": 17425,
                "amount": 1.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            }
        ],
        "storageIds": [
            15214
        ],
        "groups": [
            
        ]
    },
    "techMapId": 6025
}

```
