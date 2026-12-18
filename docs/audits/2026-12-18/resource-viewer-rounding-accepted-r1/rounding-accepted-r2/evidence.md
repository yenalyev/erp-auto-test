# Allure evidence — rounding-accepted-r2

## [TC-RVW-DIS-API-011] exportRoundsAncestorAmounts

passed

TC-RVW-DIS-API-011 — fractional.xlsx

[Workbook](bee8eb69-7a28-4697-9a85-f37b7121c1b5-attachment.xlsx)

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "063f6e06-ba3b-43d3-8492-f788e6e35ca3",
                    "name": "rvw-dis-498dc17b-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                "rvw-dis-498dc17b-nested-whole_1797595980737_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-498dc17b-nested-whole_1797595980737_T1",
                    "parts": [
                        {
                            "resourceId": 19046,
                            "name": "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                            "unit": "шт",
                            "amount": 0.200000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19047,
                                    "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1",
                                    "unit": "шт",
                                    "amount": 1.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19045,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.0666666666666666666666666666666666600000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200784",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 19047,
                "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1"
            },
            "recipient": {
                "id": 20079,
                "name": "rvw-dis-498dc17b-recipient-loc_1797595963685_T1"
            },
            "relocationId": 34399,
            "sender": {
                "id": 20078,
                "name": "rvw-dis-498dc17b-production-loc_1797595963247_T1"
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
                    "resourceId": 19046,
                    "name": "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                    "unit": "шт",
                    "amount": 0.200000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19047,
                            "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19045,
            "resourceName": "rvw-dis-498dc17b-nested-whole_1797595980737_T1",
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
            "amount": 5.00000,
            "batches": [
                {
                    "id": "063f6e06-ba3b-43d3-8492-f788e6e35ca3",
                    "name": "rvw-dis-498dc17b-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                "rvw-dis-498dc17b-nested-whole_1797595980737_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-498dc17b-nested-whole_1797595980737_T1",
                    "parts": [
                        {
                            "resourceId": 19046,
                            "name": "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19047,
                                    "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1",
                                    "unit": "шт",
                                    "amount": 5.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19045,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.3333333333333333333333333333333333000000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200785",
            "isProduct": true,
            "itemAmount": 5.00000,
            "product": {
                "id": 19047,
                "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1"
            },
            "recipient": {
                "id": 20079,
                "name": "rvw-dis-498dc17b-recipient-loc_1797595963685_T1"
            },
            "relocationId": 34400,
            "sender": {
                "id": 20078,
                "name": "rvw-dis-498dc17b-production-loc_1797595963247_T1"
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
                    "resourceId": 19046,
                    "name": "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                    "unit": "шт",
                    "amount": 1.000000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19047,
                            "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1",
                            "unit": "шт",
                            "amount": 5.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19045,
            "resourceName": "rvw-dis-498dc17b-nested-whole_1797595980737_T1",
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
                    "id": "063f6e06-ba3b-43d3-8492-f788e6e35ca3",
                    "name": "rvw-dis-498dc17b-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                "rvw-dis-498dc17b-nested-whole_1797595980737_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-498dc17b-nested-whole_1797595980737_T1",
                    "parts": [
                        {
                            "resourceId": 19046,
                            "name": "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                            "unit": "шт",
                            "amount": 4.500000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19047,
                                    "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1",
                                    "unit": "шт",
                                    "amount": 22.50000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19045,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.4999999999999999999999999999999998500000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200786",
            "isProduct": true,
            "itemAmount": 22.50000,
            "product": {
                "id": 19047,
                "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1"
            },
            "recipient": {
                "id": 20079,
                "name": "rvw-dis-498dc17b-recipient-loc_1797595963685_T1"
            },
            "relocationId": 34401,
            "sender": {
                "id": 20078,
                "name": "rvw-dis-498dc17b-production-loc_1797595963247_T1"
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
                    "resourceId": 19046,
                    "name": "rvw-dis-498dc17b-nested-middle_1797595981105_T1",
                    "unit": "шт",
                    "amount": 4.500000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19047,
                            "name": "rvw-dis-498dc17b-nested-leaf_1797595981467_T1",
                            "unit": "шт",
                            "amount": 22.50000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19045,
            "resourceName": "rvw-dis-498dc17b-nested-whole_1797595980737_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

Owned resource tracking IDs

```text
marker=rvw-dis-498dc17b; locations=[20077, 20078, 20079, 20080]; resources=[19040, 19041, 19042, 19043, 19044]; relocations=[34396, 34397, 34398]
```

Owned resource tracking IDs

```text
marker=rvw-dis-498dc17b; locations=[20077, 20078, 20079, 20080]; resources=[19040, 19041, 19042, 19043, 19044, 19045, 19046, 19047]; relocations=[34396, 34397, 34398, 34399, 34400, 34401, 34402, 34403]
```

Reassembly saved disassembly

```text
{
    "id": 17496,
    "amount": 6,
    "technologicalMap": {
        "id": 6318,
        "name": "rvw-dis-498dc17b-apart-A"
    },
    "storage": {
        "id": 20078,
        "name": "rvw-dis-498dc17b-production-loc_1797595963247_T1"
    },
    "itemForDisassemble": {
        "id": 19051,
        "name": "rvw-dis-498dc17b-original-A_1797595997012_T1"
    },
    "outputs": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19049,
                "imagePath": null,
                "name": "rvw-dis-498dc17b-P_1797595996280_T1",
                "nonSeries": null,
                "notes": null,
                "properties": null,
                "resourceFaitaAlias": null,
                "responsibleUnit": null,
                "unit": {
                    "id": 1,
                    "name": "штуки",
                    "shortName": "шт",
                    "active": null
                },
                "updatedAt": null
            },
            "amount": 3.00000,
            "totalAmount": 18.00000,
            "batchNumber": "rvw-dis-498dc17b-P-recovered"
        },
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19050,
                "imagePath": null,
                "name": "rvw-dis-498dc17b-Q_1797595996638_T1",
                "nonSeries": null,
                "notes": null,
                "properties": null,
                "resourceFaitaAlias": null,
                "responsibleUnit": null,
                "unit": {
                    "id": 1,
                    "name": "штуки",
                    "shortName": "шт",
                    "active": null
                },
                "updatedAt": null
            },
            "amount": 2.00000,
            "totalAmount": 12.00000,
            "batchNumber": "rvw-dis-498dc17b-Q-recovered"
        }
    ],
    "date": "2026-12-18",
    "time": null,
    "shift": null,
    "notes": null
}
```

Owned resource tracking IDs

```text
marker=rvw-dis-498dc17b; locations=[20077, 20078, 20079, 20080]; resources=[19040, 19041, 19042, 19043, 19044, 19045, 19046, 19047, 19048, 19049, 19050, 19051, 19052]; relocations=[34396, 34397, 34398, 34399, 34400, 34401, 34402, 34403, 34404, 34405, 34406]
```

Archived owned location

```text
20080
```

Archived owned location

```text
20079
```

Archived owned location

```text
20078
```

Archived owned location

```text
20077
```
