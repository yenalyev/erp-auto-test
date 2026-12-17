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
    "storageId": 15224,
    "reason": "ecr-e19f9690 reason",
    "proposed": {
        "name": "ecr-e19f9690-proposed",
        "type": "PRODUCTION",
        "input": [
            {
                "resourceId": 17434,
                "amount": 10.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            },
            {
                "resourceId": 17435,
                "amount": 5.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            }
        ],
        "output": [
            {
                "resourceId": 17436,
                "amount": 1.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            }
        ],
        "storageIds": [
            15224
        ],
        "groups": [
            
        ]
    },
    "techMapId": 6027
}

```
