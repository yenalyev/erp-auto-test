# Allure evidence — ext-r1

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
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 2.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200101",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34306,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        },
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "20cae893-6994-4ac0-ab0c-4fb186d38466",
                    "name": "rvw-dis-187a45a4-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200102",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18960,
                "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34307,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
                    "resourceId": 18958,
                    "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                    "unit": "шт",
                    "amount": 3.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-UI-003] fractionalWholeAmountsAreNeverRoundedToIntegers

failed

TC-RVW-DIS-UI-003 — nested whole=1/3

![](a3bcbc0a-6840-4962-a778-4310b5933f50-attachment.png)

TC-RVW-DIS-UI-003 — expected fractional whole=1.5

![](97140764-004b-4038-a836-613fb662a5d7-attachment.png)

TC-RVW-DIS-UI-003 - failure

![](9dfdfad2-9e1c-428a-9c90-8f29f4511190-attachment.png)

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
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                    "parts": [

                    ],
                    "resourceId": 18957,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200101",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34306,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "id": "20cae893-6994-4ac0-ab0c-4fb186d38466",
                    "name": "rvw-dis-187a45a4-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                    "parts": [

                    ],
                    "resourceId": 18957,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200102",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18960,
                "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34307,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "id": "ce3c29e0-0b0c-44c9-8550-58c530660ddb",
                    "name": "rvw-dis-187a45a4-ordinary"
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
                    "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                    "parts": [

                    ],
                    "resourceId": 18957,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200103",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34308,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                    "parts": [

                    ],
                    "resourceId": 18957,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200101",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34306,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-004] anonymousCannotReadRecoveredComponent

passed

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
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 2.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200101",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34306,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
                    "resourceId": 18958,
                    "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                    "unit": "шт",
                    "amount": 2.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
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
                    "id": "20cae893-6994-4ac0-ab0c-4fb186d38466",
                    "name": "rvw-dis-187a45a4-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200102",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18960,
                "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34307,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
                    "resourceId": 18958,
                    "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                    "unit": "шт",
                    "amount": 1.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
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
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-009] mixedBatchesKeepOnlyTheirOwnAncestry

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.000000,
                    "unit": "шт",
                    "usage": 0.5
                }
            ],
            "invoiceNumber": "200107",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34312,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 1.000000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18958,
                    "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                    "unit": "шт",
                    "amount": 1.000000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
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
                    "id": "ce3c29e0-0b0c-44c9-8550-58c530660ddb",
                    "name": "rvw-dis-187a45a4-ordinary"
                },
                {
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                    "parts": [

                    ],
                    "resourceId": 18957,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200107",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34312,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "id": "e26a9295-f571-4216-9276-af43b3c51c48",
                    "name": "rvw-dis-187a45a4-mixed-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": 2.000000,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.000000,
                    "unit": "шт",
                    "usage": 0.5
                }
            ],
            "invoiceNumber": "200108",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18960,
                "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34313,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 1.000000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18958,
                    "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                    "unit": "шт",
                    "amount": 1.000000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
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
                    "id": "e26a9295-f571-4216-9276-af43b3c51c48",
                    "name": "rvw-dis-187a45a4-mixed-rebuilt"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                    "parts": [

                    ],
                    "resourceId": 18957,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.000000,
                    "unit": "шт",
                    "usage": 2.0
                }
            ],
            "invoiceNumber": "200108",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18960,
                "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34313,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 4.000000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "id": "34b720f6-4bfd-462c-83e1-f31af9c498bd",
                    "name": "rvw-dis-187a45a4-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-whole_1797588862412_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
                    "parts": [
                        {
                            "resourceId": 18958,
                            "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18959,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.000000,
                    "unit": "шт",
                    "usage": 0.5
                }
            ],
            "invoiceNumber": "200107",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18958,
                "name": "rvw-dis-187a45a4-part_1797588862029_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34312,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 1.000000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18958,
                    "name": "rvw-dis-187a45a4-part_1797588862029_T1",
                    "unit": "шт",
                    "amount": 1.000000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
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
            "resourceId": 18959,
            "resourceName": "rvw-dis-187a45a4-whole_1797588862412_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Owned resource tracking IDs

```text
marker=rvw-dis-fba82d41; locations=[20013, 20014, 20015, 20016]; resources=[18965, 18966, 18967, 18968, 18969]; relocations=[34314, 34315, 34316]
```

Owned resource tracking IDs

```text
marker=rvw-dis-fba82d41; locations=[20013, 20014, 20015, 20016]; resources=[18965, 18966, 18967, 18968, 18969, 18970, 18971, 18972]; relocations=[34314, 34315, 34316, 34317, 34318, 34319, 34320, 34321]
```

Archived owned location

```text
20016
```

Archived owned location

```text
20015
```

Archived owned location

```text
20014
```

Archived owned location

```text
20013
```

## [TC-RVW-DIS-UI-002] showOriginalItemAndRawAfterReuse

passed

TC-RVW-DIS-UI-002 — whole ancestry via recovered and rebuilt, sum=3

![](3ea21e70-a192-45cb-87f5-3ad491ac235a-attachment.png)

TC-RVW-DIS-UI-002 — original raw in reused output, sum=2

![](7fc887bb-b848-4dce-9681-0973e41ac1dc-attachment.png)

TC-RVW-DIS-UI-002 - final state

![](87fb026f-5bc7-4092-82c0-3687d91ef873-attachment.png)

## [TC-RVW-DIS-UI-001] searchAndDownloadRecoveredParts

passed

TC-RVW-DIS-UI-001 — recovered invoice selected

![](9bf6d862-cc29-42fa-b7f7-930bc4f77935-attachment.png)

TC-RVW-DIS-UI-001 — recovered parts summary=2

![](5f3dd089-b87d-4e7c-b72b-5bd5056ad4b0-attachment.png)

TC-RVW-DIS-UI-001 - final state

![](4b4aeb0e-f411-4f0d-aea0-94a5b06571b4-attachment.png)

## [TC-RVW-DIS-API-002] unrelatedTargetDoesNotLeakRecoveredParts

passed

## [TC-RVW-DIS-API-008] traceTwoDisassembliesWithNestedParts

failed

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "8d137760-2340-40b2-9e32-876161c7980b",
                    "name": "rvw-dis-187a45a4-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                "rvw-dis-187a45a4-nested-whole_1797588878670_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
                    "parts": [
                        {
                            "resourceId": 18963,
                            "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                            "unit": "шт",
                            "amount": 0.200000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 18964,
                                    "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                                    "unit": "шт",
                                    "amount": 1.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 18962,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.0666666666666666666666666666666666600000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200104",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18964,
                "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34309,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 0.0666666666666666666666666666666666600000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18963,
                    "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                    "unit": "шт",
                    "amount": 0.200000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 18964,
                            "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 18962,
            "resourceName": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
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
                    "id": "8d137760-2340-40b2-9e32-876161c7980b",
                    "name": "rvw-dis-187a45a4-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                "rvw-dis-187a45a4-nested-whole_1797588878670_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                    "parts": [
                        {
                            "resourceId": 18964,
                            "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18963,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.200000,
                    "unit": "шт",
                    "usage": 0.2
                }
            ],
            "invoiceNumber": "200104",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18964,
                "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34309,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 0.200000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18964,
                    "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                    "unit": "шт",
                    "amount": 1.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18963,
            "resourceName": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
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
            "resourceId": 18957,
            "resourceName": "rvw-dis-187a45a4-raw_1797588861620_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-001] recoveredPartsRemainTrackableAndIsolated

passed

## [TC-RVW-DIS-API-003] exportContainsRecoveredComponentAndExactAmount

passed

TC-RVW-DIS-API-003 — recovered.xlsx

[Workbook](c4392e3a-0c5f-49d4-a55f-263eee60607b-attachment.xlsx)

## [TC-RVW-DIS-UI-004] nestedAndMixedOriginsRemainVisible

passed

TC-RVW-DIS-UI-004 — two nested disassemblies

![](3ffece48-7d72-41b0-9c1f-86975d798664-attachment.png)

TC-RVW-DIS-UI-004 — mixed origins, whole share=1

![](f8d28331-b5dd-407f-abe5-354bd16a54e4-attachment.png)

TC-RVW-DIS-UI-004 - final state

![](4e4334f6-5be3-4ed3-af11-604a717a2bf7-attachment.png)

## [TC-RVW-DIS-API-010] fractionalAmountsRemainPreciseInRowsAndSums

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 5.00000,
            "batches": [
                {
                    "id": "8d137760-2340-40b2-9e32-876161c7980b",
                    "name": "rvw-dis-187a45a4-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                "rvw-dis-187a45a4-nested-whole_1797588878670_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
                    "parts": [
                        {
                            "resourceId": 18963,
                            "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 18964,
                                    "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                                    "unit": "шт",
                                    "amount": 5.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 18962,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.3333333333333333333333333333333333000000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200105",
            "isProduct": true,
            "itemAmount": 5.00000,
            "product": {
                "id": 18964,
                "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34310,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 0.3333333333333333333333333333333333000000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18963,
                    "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                    "unit": "шт",
                    "amount": 1.000000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 18964,
                            "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                            "unit": "шт",
                            "amount": 5.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 18962,
            "resourceName": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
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
            "amount": 22.50000,
            "batches": [
                {
                    "id": "8d137760-2340-40b2-9e32-876161c7980b",
                    "name": "rvw-dis-187a45a4-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                "rvw-dis-187a45a4-nested-whole_1797588878670_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
                    "parts": [
                        {
                            "resourceId": 18963,
                            "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                            "unit": "шт",
                            "amount": 4.500000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 18964,
                                    "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                                    "unit": "шт",
                                    "amount": 22.50000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 18962,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.4999999999999999999999999999999998500000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200106",
            "isProduct": true,
            "itemAmount": 22.50000,
            "product": {
                "id": 18964,
                "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34311,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 1.4999999999999999999999999999999998500000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18963,
                    "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                    "unit": "шт",
                    "amount": 4.500000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 18964,
                            "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                            "unit": "шт",
                            "amount": 22.50000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 18962,
            "resourceName": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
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
                    "id": "8d137760-2340-40b2-9e32-876161c7980b",
                    "name": "rvw-dis-187a45a4-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                "rvw-dis-187a45a4-nested-whole_1797588878670_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
                    "parts": [
                        {
                            "resourceId": 18963,
                            "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                            "unit": "шт",
                            "amount": 0.200000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 18964,
                                    "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                                    "unit": "шт",
                                    "amount": 1.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 18962,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.0666666666666666666666666666666666600000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200104",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 18964,
                "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34309,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "state": "CREATED",
            "unit": "шт"
        },
        {
            "amount": 5.00000,
            "batches": [
                {
                    "id": "8d137760-2340-40b2-9e32-876161c7980b",
                    "name": "rvw-dis-187a45a4-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                "rvw-dis-187a45a4-nested-whole_1797588878670_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
                    "parts": [
                        {
                            "resourceId": 18963,
                            "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 18964,
                                    "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                                    "unit": "шт",
                                    "amount": 5.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 18962,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.3333333333333333333333333333333333000000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200105",
            "isProduct": true,
            "itemAmount": 5.00000,
            "product": {
                "id": 18964,
                "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1"
            },
            "recipient": {
                "id": 20011,
                "name": "rvw-dis-187a45a4-recipient-loc_1797588859644_T1"
            },
            "relocationId": 34310,
            "sender": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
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
            "amount": 0.3999999999999999999999999999999999600000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18963,
                    "name": "rvw-dis-187a45a4-nested-middle_1797588879097_T1",
                    "unit": "шт",
                    "amount": 1.200000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 18964,
                            "name": "rvw-dis-187a45a4-nested-leaf_1797588879448_T1",
                            "unit": "шт",
                            "amount": 6.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 18962,
            "resourceName": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-011] exportPreservesFractionalAncestry

failed

TC-RVW-DIS-API-011 — fractional.xlsx

[Workbook](cb91ccd1-08f4-4f11-bf06-4f8ac6a1da0f-attachment.xlsx)

Owned resource tracking IDs

```text
marker=rvw-dis-187a45a4; locations=[20009, 20010, 20011, 20012]; resources=[18957, 18958, 18959, 18960, 18961]; relocations=[34306, 34307, 34308]
```

Owned resource tracking IDs

```text
marker=rvw-dis-187a45a4; locations=[20009, 20010, 20011, 20012]; resources=[18957, 18958, 18959, 18960, 18961, 18962, 18963, 18964]; relocations=[34306, 34307, 34308, 34309, 34310, 34311, 34312, 34313]
```

Archived owned location

```text
20012
```

Archived owned location

```text
20011
```

Archived owned location

```text
20010
```

Archived owned location

```text
20009
```
