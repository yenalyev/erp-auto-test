# Allure evidence — reassembly-r1

Owned resource tracking IDs

```text
marker=rvw-dis-3aac8d56; locations=[20021, 20022, 20023, 20024]; resources=[18981, 18982, 18983, 18984, 18985]; relocations=[34330, 34331, 34332]
```

Reassembly saved disassembly

```text
{
    "id": 17418,
    "amount": 6,
    "technologicalMap": {
        "id": 6253,
        "name": "rvw-dis-3aac8d56-apart-A"
    },
    "storage": {
        "id": 20022,
        "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
    },
    "itemForDisassemble": {
        "id": 18989,
        "name": "rvw-dis-3aac8d56-original-A_1797590452605_T1"
    },
    "outputs": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 18987,
                "imagePath": null,
                "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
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
            "batchNumber": "rvw-dis-3aac8d56-P-recovered"
        },
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 18988,
                "imagePath": null,
                "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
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
            "batchNumber": "rvw-dis-3aac8d56-Q-recovered"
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
marker=rvw-dis-3aac8d56; locations=[20021, 20022, 20023, 20024]; resources=[18981, 18982, 18983, 18984, 18985, 18986, 18987, 18988, 18989, 18990]; relocations=[34330, 34331, 34332, 34333, 34334, 34335]
```

Archived owned location

```text
20024
```

Archived owned location

```text
20023
```

Archived owned location

```text
20022
```

Archived owned location

```text
20021
```

## [TC-RVW-DIS-API-012] differentProductRetainsRecoveredConstituents

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 2.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                    "parts": [

                    ],
                    "resourceId": 18987,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200224",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34333,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "resourceId": 18987,
            "resourceName": "rvw-dis-3aac8d56-P_1797590451527_T1",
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
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-reuse-raw_1797590450996_T1",
                    "parts": [

                    ],
                    "resourceId": 18986,
                    "sharedWith": [

                    ],
                    "totallyUsage": 14.00000,
                    "unit": "шт",
                    "usage": 7
                }
            ],
            "invoiceNumber": "200224",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34333,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 14.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18986,
            "resourceName": "rvw-dis-3aac8d56-reuse-raw_1797590450996_T1",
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
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                    "parts": [

                    ],
                    "resourceId": 18988,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200224",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34333,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "resourceId": 18988,
            "resourceName": "rvw-dis-3aac8d56-Q_1797590452054_T1",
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
            "resourceId": 18985,
            "resourceName": "rvw-dis-3aac8d56-unrelated_1797590429825_T1",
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
            "amount": 4.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                    "parts": [

                    ],
                    "resourceId": 18987,
                    "sharedWith": [

                    ],
                    "totallyUsage": 8.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200225",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34334,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 8.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18987,
            "resourceName": "rvw-dis-3aac8d56-P_1797590451527_T1",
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
            "amount": 4.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-reuse-raw_1797590450996_T1",
                    "parts": [

                    ],
                    "resourceId": 18986,
                    "sharedWith": [

                    ],
                    "totallyUsage": 28.00000,
                    "unit": "шт",
                    "usage": 7
                }
            ],
            "invoiceNumber": "200225",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34334,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 28.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18986,
            "resourceName": "rvw-dis-3aac8d56-reuse-raw_1797590450996_T1",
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
            "amount": 4.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                    "parts": [

                    ],
                    "resourceId": 18988,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200225",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34334,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "resourceId": 18988,
            "resourceName": "rvw-dis-3aac8d56-Q_1797590452054_T1",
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
            "resourceId": 18985,
            "resourceName": "rvw-dis-3aac8d56-unrelated_1797590429825_T1",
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
            "amount": 3.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                    "parts": [

                    ],
                    "resourceId": 18987,
                    "sharedWith": [

                    ],
                    "totallyUsage": 6.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200226",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34335,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 6.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18987,
            "resourceName": "rvw-dis-3aac8d56-P_1797590451527_T1",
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
            "amount": 3.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-reuse-raw_1797590450996_T1",
                    "parts": [

                    ],
                    "resourceId": 18986,
                    "sharedWith": [

                    ],
                    "totallyUsage": 21.00000,
                    "unit": "шт",
                    "usage": 7
                }
            ],
            "invoiceNumber": "200226",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34335,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 21.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18986,
            "resourceName": "rvw-dis-3aac8d56-reuse-raw_1797590450996_T1",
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
            "amount": 3.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                    "parts": [

                    ],
                    "resourceId": 18988,
                    "sharedWith": [

                    ],
                    "totallyUsage": 3.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200226",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34335,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 3.00000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 18988,
            "resourceName": "rvw-dis-3aac8d56-Q_1797590452054_T1",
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
            "resourceId": 18985,
            "resourceName": "rvw-dis-3aac8d56-unrelated_1797590429825_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-014] alternativeNumbersExportKeepsFractions

failed

TC-RVW-DIS-API-014 — alternative-numbers.xlsx

[Workbook](aea8418a-43fd-4447-89ef-2a2354409d20-attachment.xlsx)

## [TC-RVW-DIS-API-013] alternativeNumbersSeparatePrecisionFromDisplay

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 2.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-original-A_1797590452605_T1",
                    "parts": [
                        {
                            "resourceId": 18987,
                            "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                            "unit": "шт",
                            "amount": 4.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        },
                        {
                            "resourceId": 18988,
                            "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                            "unit": "шт",
                            "amount": 2.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18989,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.333333333333333333333333333333333200000,
                    "unit": "шт",
                    "usage": 0.6666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200224",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34333,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 1.333333333333333333333333333333333200000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18987,
                    "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                    "unit": "шт",
                    "amount": 4.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                },
                {
                    "resourceId": 18988,
                    "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                    "unit": "шт",
                    "amount": 2.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18989,
            "resourceName": "rvw-dis-3aac8d56-original-A_1797590452605_T1",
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
            "amount": 4.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-original-A_1797590452605_T1",
                    "parts": [
                        {
                            "resourceId": 18987,
                            "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                            "unit": "шт",
                            "amount": 8.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        },
                        {
                            "resourceId": 18988,
                            "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                            "unit": "шт",
                            "amount": 4.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18989,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.666666666666666666666666666666666400000,
                    "unit": "шт",
                    "usage": 0.6666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200225",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34334,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 2.666666666666666666666666666666666400000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18987,
                    "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                    "unit": "шт",
                    "amount": 8.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                },
                {
                    "resourceId": 18988,
                    "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                    "unit": "шт",
                    "amount": 4.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18989,
            "resourceName": "rvw-dis-3aac8d56-original-A_1797590452605_T1",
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
            "amount": 3.00000,
            "batches": [
                {
                    "id": "2d67e3bc-e1a8-4be0-95d8-ca6e5784fc39",
                    "name": "rvw-dis-3aac8d56-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-3aac8d56-original-A_1797590452605_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-3aac8d56-original-A_1797590452605_T1",
                    "parts": [
                        {
                            "resourceId": 18987,
                            "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                            "unit": "шт",
                            "amount": 6.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        },
                        {
                            "resourceId": 18988,
                            "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                            "unit": "шт",
                            "amount": 3.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 18989,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.999999999999999999999999999999999800000,
                    "unit": "шт",
                    "usage": 0.6666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200226",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 18990,
                "name": "rvw-dis-3aac8d56-assembled-B_1797590453291_T1"
            },
            "recipient": {
                "id": 20023,
                "name": "rvw-dis-3aac8d56-recipient-loc_1797590423100_T1"
            },
            "relocationId": 34335,
            "sender": {
                "id": 20022,
                "name": "rvw-dis-3aac8d56-production-loc_1797590422259_T1"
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
            "amount": 1.999999999999999999999999999999999800000,
            "groupedFrom": [

            ],
            "parts": [
                {
                    "resourceId": 18987,
                    "name": "rvw-dis-3aac8d56-P_1797590451527_T1",
                    "unit": "шт",
                    "amount": 6.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                },
                {
                    "resourceId": 18988,
                    "name": "rvw-dis-3aac8d56-Q_1797590452054_T1",
                    "unit": "шт",
                    "amount": 3.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 18989,
            "resourceName": "rvw-dis-3aac8d56-original-A_1797590452605_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-UI-006] alternativeNumbersUiKeepsFractions

failed

TC-RVW-DIS-UI-006 — B=2, expected A=1,33333

![](34078f96-9d9f-4ddd-996a-cc8cd087aea9-attachment.png)

TC-RVW-DIS-UI-006 — B=4, expected A=2,66667

![](2cad9d40-1516-46d8-805f-b33961b54045-attachment.png)

TC-RVW-DIS-UI-006 — B=3, expected A=2

![](a7466892-0441-4e83-897d-4f65d247b4b6-attachment.png)

TC-RVW-DIS-UI-006 - failure

![](364efa79-a680-4c85-ad91-980556609a10-attachment.png)

## [TC-RVW-DIS-UI-005] reassembledProductShowsItsConstituents

passed

TC-RVW-DIS-UI-005 — B=2, recovered P=4, Q=2

![](cb9c5c48-eebe-4427-ac7d-195b0be5ede6-attachment.png)

TC-RVW-DIS-UI-005 — B=4, recovered P=8, Q=4

![](c7ff5d5f-d712-4c06-a0c6-8c09804d51c5-attachment.png)

TC-RVW-DIS-UI-005 — B=3, recovered P=6, Q=3

![](3439dc18-c0df-4f11-a0c3-24861cdbcf6c-attachment.png)

TC-RVW-DIS-UI-005 - final state

![](f09f6e2f-5c6e-4a89-8591-7f9ef9e867b4-attachment.png)

Owned resource tracking IDs

```text
marker=rvw-dis-54b4dd2a; locations=[20025, 20026, 20027, 20028]; resources=[18991, 18992, 18993, 18994, 18995]; relocations=[34336, 34337, 34338]
```

Reassembly saved disassembly

```text
{
    "id": 17428,
    "amount": 6,
    "technologicalMap": {
        "id": 6262,
        "name": "rvw-dis-54b4dd2a-apart-A"
    },
    "storage": {
        "id": 20026,
        "name": "rvw-dis-54b4dd2a-production-loc_1797590525676_T1"
    },
    "itemForDisassemble": {
        "id": 18999,
        "name": "rvw-dis-54b4dd2a-original-A_1797590541851_T1"
    },
    "outputs": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 18997,
                "imagePath": null,
                "name": "rvw-dis-54b4dd2a-P_1797590541148_T1",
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
            "batchNumber": "rvw-dis-54b4dd2a-P-recovered"
        },
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 18998,
                "imagePath": null,
                "name": "rvw-dis-54b4dd2a-Q_1797590541511_T1",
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
            "batchNumber": "rvw-dis-54b4dd2a-Q-recovered"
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
marker=rvw-dis-54b4dd2a; locations=[20025, 20026, 20027, 20028]; resources=[18991, 18992, 18993, 18994, 18995, 18996, 18997, 18998, 18999, 19000]; relocations=[34336, 34337, 34338, 34339, 34340, 34341]
```

Archived owned location

```text
20028
```

Archived owned location

```text
20027
```

Archived owned location

```text
20026
```

Archived owned location

```text
20025
```
