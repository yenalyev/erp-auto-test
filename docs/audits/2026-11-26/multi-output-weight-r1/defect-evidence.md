# Докази дефектів ваги

## [TC-TM-MO-API-015] tenOutputWeightBalanceUsesEachQuantity

failed

```text
[Create map: {"errors":[{"field":"input","messages":["Сума ваг вхідних ресурсів (38,555) більша за максимальну вагу виходу (5,517.5)"]}]}] 
expected: 200
 but was: 400
```

### Фактичний POST і відповідь

```text
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/technological-maps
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
    "name": "tm-mo-6626415c-ten-weighted-outputs",
    "type": "PRODUCTION",
    "input": [
        {
            "resourceId": 12907,
            "amount": 1.0,
            "weightSpec": {
                "weight": 38555.00
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "output": [
        {
            "resourceId": 12908,
            "amount": 1,
            "weightSpec": {
                "minWeight": 100.25,
                "maxWeight": 101.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12909,
            "amount": 2,
            "weightSpec": {
                "minWeight": 200.25,
                "maxWeight": 201.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12912,
            "amount": 3,
            "weightSpec": {
                "minWeight": 300.25,
                "maxWeight": 301.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12913,
            "amount": 4,
            "weightSpec": {
                "minWeight": 400.25,
                "maxWeight": 401.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12914,
            "amount": 5,
            "weightSpec": {
                "minWeight": 500.25,
                "maxWeight": 501.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12915,
            "amount": 6,
            "weightSpec": {
                "minWeight": 600.25,
                "maxWeight": 601.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12916,
            "amount": 7,
            "weightSpec": {
                "minWeight": 700.25,
                "maxWeight": 701.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12917,
            "amount": 8,
            "weightSpec": {
                "minWeight": 800.25,
                "maxWeight": 801.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12918,
            "amount": 9,
            "weightSpec": {
                "minWeight": 900.25,
                "maxWeight": 901.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        },
        {
            "resourceId": 12919,
            "amount": 10,
            "weightSpec": {
                "minWeight": 1000.25,
                "maxWeight": 1001.75
            },
            "batchUuid": null,
            "version": null,
            "batches": null
        }
    ],
    "storageIds": [
        10803
    ],
    "groups": [
        
    ]
}

```

```text
HTTP/1.1 400 Bad Request
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Thu, 26 Nov 2026 08:02:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"errors":[{"field":"input","messages":["Сума ваг вхідних ресурсів (38,555) більша за максимальну вагу виходу (5,517.5)"]}]}
```

## [TC-TM-MO-API-016] tenOutputUnitWeightsAreNotDividedByQuantities

failed

```text

Multiple Failures (9 failures)
-- failure 1 --
[Output 2, amount=2, per-item grams] 
expected: 1010L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 2 --
[Output 3, amount=3, per-item grams] 
expected: 1515L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 3 --
[Output 4, amount=4, per-item grams] 
expected: 2020L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 4 --
[Output 5, amount=5, per-item grams] 
expected: 2525L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 5 --
[Output 6, amount=6, per-item grams] 
expected: 3030L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 6 --
[Output 7, amount=7, per-item grams] 
expected: 3535L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 7 --
[Output 8, amount=8, per-item grams] 
expected: 4040L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 8 --
[Output 9, amount=9, per-item grams] 
expected: 4545L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
-- failure 9 --
[Output 10, amount=10, per-item grams] 
expected: 5050L
 but was: 505L
at TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)
```

### Weighted map readback 5251

```text
TechnologicalMapResponse(id=5251, name=tm-mo-244c72a6-ten-weighted-outputs, type=PRODUCTION, version=1, groupId=62d1d517-2268-440c-b7d4-fb5b8e1a898c, dateTime=2026-11-26T08:02:24.678216Z, storages=[SimpleEntityResponse(id=10794, name=tm-mo-244c72a6-work-loc_1795680139038_T3, notes=null)], input=[ResourceUsageResponse(resource=ResourceResponse(id=12892, name=tm-mo-244c72a6-sheet-_1795680140460_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=1.0, totalAmount=null, weightSpec=WeightSpec(weight=5000.00000, allowedDiff=null, minWeight=null, maxWeight=null))], output=[ResourceUsageResponse(resource=ResourceResponse(id=12893, name=tm-mo-244c72a6-A-_1795680140710_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=1.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=10.00000, maxWeight=1000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12894, name=tm-mo-244c72a6-B-_1795680141004_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=2.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=20.00000, maxWeight=2000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12897, name=tm-mo-244c72a6-output-3-_1795680142123_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=3.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=30.00000, maxWeight=3000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12898, name=tm-mo-244c72a6-output-4-_1795680142383_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=4.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=40.00000, maxWeight=4000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12899, name=tm-mo-244c72a6-output-5-_1795680142603_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=5.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=50.00000, maxWeight=5000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12900, name=tm-mo-244c72a6-output-6-_1795680142897_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=6.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=60.00000, maxWeight=6000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12901, name=tm-mo-244c72a6-output-7-_1795680143147_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=7.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=70.00000, maxWeight=7000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12902, name=tm-mo-244c72a6-output-8-_1795680143419_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=8.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=80.00000, maxWeight=8000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12903, name=tm-mo-244c72a6-output-9-_1795680143688_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=9.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=90.00000, maxWeight=9000.00000)), ResourceUsageResponse(resource=ResourceResponse(id=12904, name=tm-mo-244c72a6-output-10-_1795680143942_T3, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=10.0, totalAmount=null, weightSpec=WeightSpec(weight=null, allowedDiff=null, minWeight=100.00000, maxWeight=10000.00000))], groups=[])
```

### Catalogue unit weights for norms 1..10

```text
[ResourceResponse(id=12893, name=tm-mo-244c72a6-A-_1795680140710_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12894, name=tm-mo-244c72a6-B-_1795680141004_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12895, name=tm-mo-244c72a6-C-_1795680141265_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), ResourceResponse(id=12904, name=tm-mo-244c72a6-output-10-_1795680143942_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12897, name=tm-mo-244c72a6-output-3-_1795680142123_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12898, name=tm-mo-244c72a6-output-4-_1795680142383_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12899, name=tm-mo-244c72a6-output-5-_1795680142603_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12900, name=tm-mo-244c72a6-output-6-_1795680142897_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12901, name=tm-mo-244c72a6-output-7-_1795680143147_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12902, name=tm-mo-244c72a6-output-8-_1795680143419_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12903, name=tm-mo-244c72a6-output-9-_1795680143688_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=505, productWeightSource=TECH_MAP), ResourceResponse(id=12892, name=tm-mo-244c72a6-sheet-_1795680140460_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), ResourceResponse(id=12896, name=tm-mo-244c72a6-unused-_1795680141512_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null)]
```
