# Dev UNKNOWN to EQUIPMENT update evidence

## Actual update response

HTTP 500

```text
Something went wrong
```

## Exact failing request

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/141
Proxy:			<none>
Request params:	<none>
Query params:	<none>
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=application/json
Multiparts:		<none>
Body:
{
    "lines": [
        {
            "id": 165,
            "kind": "EQUIPMENT",
            "resourceId": null,
            "equipmentModelId": null,
            "accResourceId": "IP86a80b5d54d6 original",
            "amount": 1.0,
            "unitPrice": null,
            "manualSum": null,
            "nomenclatureCode": null,
            "documentUnit": null,
            "grade": null,
            "units": [
                
            ],
            "equipmentModelName": "IP86a80b5d54d6 edited model"
        },
        {
            "id": 166,
            "kind": "RESOURCE",
            "resourceId": 18146,
            "equipmentModelId": null,
            "accResourceId": null,
            "amount": 2.0,
            "unitPrice": null,
            "manualSum": null,
            "nomenclatureCode": null,
            "documentUnit": null,
            "grade": null,
            "units": [
                
            ]
        }
    ],
    "enter": false,
    "documentDate": "2026-12-15",
    "number": "IP86a80b5d54d6-model-edit",
    "serviceIds": [
        16761
    ],
    "supplierId": 16757,
    "comment": null,
    "version": 1,
    "sourceRelocationId": null
}
```
