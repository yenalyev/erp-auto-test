# Allure evidence — r3

## [TC-RVW-DIS-API-006] originalItemIsFoundThroughRecoveredAndReusedParts

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 2.00000,
            "batches": [
                {
                    "id": "c2acdafc-9a4a-45b7-b848-8bad493f78ea",
                    "name": "rvw-dis-6b3c39fb-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
                    "parts": [
                        {
                            "resourceId": 18948,
                            "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                            "unit": "шт",
                            "amount": 2.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18949,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200021",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18948,
                "name": "rvw-dis-6b3c39fb-part_1797587950313_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34300,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 1,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 2.00000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18948,
                    "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                    "unit": "шт",
                    "amount": 2.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18949,
            "resourceName": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "1e3fb637-1dfa-4fde-98b7-d6d84a7dce95",
                    "name": "rvw-dis-6b3c39fb-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
                    "parts": [
                        {
                            "resourceId": 18948,
                            "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18949,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200022",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18950,
                "name": "rvw-dis-6b3c39fb-rebuilt_1797587951038_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34301,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 1,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 1.00000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18948,
                    "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                    "unit": "шт",
                    "amount": 1.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18949,
            "resourceName": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Ancestry response

```text
{
    "content": [

    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 0,
        "totalPages": 0
    },
    "sums": [
        {
            "amount": 0,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18949,
            "resourceName": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-UI-001] searchAndDownloadRecoveredParts

passed

TC-RVW-DIS-UI-001 — recovered invoice selected

![](fc2adb72-7d31-4600-b4b8-c3b3591cf2ba-attachment.png)

TC-RVW-DIS-UI-001 — recovered parts summary=2

![](41213945-753c-4fcf-a821-492fe205e83a-attachment.png)

TC-RVW-DIS-UI-001 - final state

![](39e53c8c-1435-42f3-96fb-8f6a9caf343b-attachment.png)

## [TC-RVW-DIS-UI-002] showOriginalItemAndRawAfterReuse

passed

TC-RVW-DIS-UI-002 — whole ancestry via recovered and rebuilt, sum=3

![](6e3ba62c-9c27-433c-a060-8fde9146990f-attachment.png)

TC-RVW-DIS-UI-002 — original raw in reused output, sum=2

![](fb90fe6b-c90c-4787-99d7-da46629b165f-attachment.png)

TC-RVW-DIS-UI-002 - final state

![](a2d0bcf4-26ab-4aa4-8581-a3e18a19ddfc-attachment.png)

## [TC-RVW-DIS-API-005] rawMaterialsSurviveDisassemblyAndReuse

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 2.00000,
            "batches": [
                {
                    "id": "c2acdafc-9a4a-45b7-b848-8bad493f78ea",
                    "name": "rvw-dis-6b3c39fb-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
                    "parts": [

                    ],
                    "resourceId": 18947,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200021",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18948,
                "name": "rvw-dis-6b3c39fb-part_1797587950313_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34300,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 1,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 4.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18947,
            "resourceName": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "1e3fb637-1dfa-4fde-98b7-d6d84a7dce95",
                    "name": "rvw-dis-6b3c39fb-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
                    "parts": [

                    ],
                    "resourceId": 18947,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200022",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18950,
                "name": "rvw-dis-6b3c39fb-rebuilt_1797587951038_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34301,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 1,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 2.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18947,
            "resourceName": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "8cf21d82-598c-425b-8c7f-fba40b657bac",
                    "name": "rvw-dis-6b3c39fb-ordinary"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [

            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
                    "parts": [

                    ],
                    "resourceId": 18947,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200023",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18948,
                "name": "rvw-dis-6b3c39fb-part_1797587950313_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34302,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 1,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 2.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18947,
            "resourceName": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Ancestry response

```text
{
    "content": [
        {
            "amount": 2.00000,
            "batches": [
                {
                    "id": "c2acdafc-9a4a-45b7-b848-8bad493f78ea",
                    "name": "rvw-dis-6b3c39fb-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
                    "parts": [

                    ],
                    "resourceId": 18947,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200021",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18948,
                "name": "rvw-dis-6b3c39fb-part_1797587950313_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34300,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 1,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 4.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18947,
            "resourceName": "rvw-dis-6b3c39fb-raw_1797587949942_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Owned resource tracking IDs

```text
marker=rvw-dis-6b3c39fb; locations=[20001, 20002, 20003, 20004]; resources=[18947, 18948, 18949, 18950, 18951]; relocations=[34300, 34301, 34302]
```

Archived owned location

```text
20004
```

Archived owned location

```text
20003
```

Archived owned location

```text
20002
```

Archived owned location

```text
20001
```

## [TC-RVW-DIS-API-002] unrelatedTargetDoesNotLeakRecoveredParts

passed

## [TC-RVW-DIS-API-007] ancestryTotalsStayExactAcrossPagesAndPaths

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 2.00000,
            "batches": [
                {
                    "id": "c2acdafc-9a4a-45b7-b848-8bad493f78ea",
                    "name": "rvw-dis-6b3c39fb-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
                    "parts": [
                        {
                            "resourceId": 18948,
                            "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                            "unit": "шт",
                            "amount": 2.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18949,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200021",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18948,
                "name": "rvw-dis-6b3c39fb-part_1797587950313_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34300,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        },
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "1e3fb637-1dfa-4fde-98b7-d6d84a7dce95",
                    "name": "rvw-dis-6b3c39fb-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-6b3c39fb-whole_1797587950697_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
                    "parts": [
                        {
                            "resourceId": 18948,
                            "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18949,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200022",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18950,
                "name": "rvw-dis-6b3c39fb-rebuilt_1797587951038_T1"
            },
            "recipient": {
                "id": 20003,
                "name": "rvw-dis-6b3c39fb-recipient-loc_1797587948136_T1"
            },
            "relocationId": 34301,
            "sender": {
                "id": 20002,
                "name": "rvw-dis-6b3c39fb-production-loc_1797587947676_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        }
    ],
    "page": {
        "number": 0,
        "size": 100,
        "totalElements": 2,
        "totalPages": 1
    },
    "sums": [
        {
            "amount": 3.00000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18948,
                    "name": "rvw-dis-6b3c39fb-part_1797587950313_T1",
                    "unit": "шт",
                    "amount": 3.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18949,
            "resourceName": "rvw-dis-6b3c39fb-whole_1797587950697_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-004] anonymousCannotReadRecoveredComponent

passed

## [TC-RVW-DIS-API-003] exportContainsRecoveredComponentAndExactAmount

passed

TC-RVW-DIS-API-003 — recovered.xlsx

[Workbook](0f7d8dd3-5d13-4511-aecc-e98f853e64f8-attachment.xlsx)

## [TC-RVW-DIS-API-001] recoveredPartsRemainTrackableAndIsolated

passed

Owned resource tracking IDs

```text
marker=rvw-dis-6f84dc5f; locations=[20005, 20006, 20007, 20008]; resources=[18952, 18953, 18954, 18955, 18956]; relocations=[34303, 34304, 34305]
```

Archived owned location

```text
20008
```

Archived owned location

```text
20007
```

Archived owned location

```text
20006
```

Archived owned location

```text
20005
```
