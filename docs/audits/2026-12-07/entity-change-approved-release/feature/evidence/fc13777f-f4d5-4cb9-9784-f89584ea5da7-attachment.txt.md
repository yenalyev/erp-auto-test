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
    "type": "CREATE",
    "storageId": 15274,
    "reason": "ecr-1540e8f8 reason",
    "proposed": {
        "name": "ecr-1540e8f8-proposed",
        "type": "PRODUCTION",
        "input": [
            {
                "resourceId": 17495,
                "amount": 10.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            },
            {
                "resourceId": 17496,
                "amount": 5.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            }
        ],
        "output": [
            {
                "resourceId": 17497,
                "amount": 1.0,
                "weightSpec": null,
                "adjustableAmount": false,
                "removed": null
            }
        ],
        "storageIds": [
            15274
        ],
        "groups": [
            
        ]
    }
}

```
