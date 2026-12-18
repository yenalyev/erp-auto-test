# Allure evidence — rounding-accepted-r1

## [TC-RVW-DIS-UI-006] alternativeNumbersUiUsesAcceptedRounding

passed

TC-RVW-DIS-UI-006 — B=2, expected A=1

![](c439de27-0506-43dd-86fd-f2c4f4ba160a-attachment.png)

TC-RVW-DIS-UI-006 — B=4, expected A=3

![](520b4594-77b1-4303-82c1-2db105365569-attachment.png)

TC-RVW-DIS-UI-006 — B=3, expected A=2

![](13040e01-5ba3-4dd4-8b8c-a6087d6a6cec-attachment.png)

TC-RVW-DIS-UI-006 - final state

![](e86d83f7-5cb3-471d-9ef4-857b23285ffe-attachment.png)

Owned resource tracking IDs

```text
marker=rvw-dis-768fdc73; locations=[20069, 20070, 20071, 20072]; resources=[19014, 19015, 19016, 19017, 19018]; relocations=[34374, 34375, 34376]
```

Owned resource tracking IDs

```text
marker=rvw-dis-768fdc73; locations=[20069, 20070, 20071, 20072]; resources=[19014, 19015, 19016, 19017, 19018, 19019, 19020, 19021]; relocations=[34374, 34375, 34376, 34377, 34378, 34379, 34380, 34381]
```

Reassembly saved disassembly

```text
{
    "id": 17462,
    "amount": 6,
    "technologicalMap": {
        "id": 6290,
        "name": "rvw-dis-768fdc73-apart-A"
    },
    "storage": {
        "id": 20070,
        "name": "rvw-dis-768fdc73-production-loc_1797595703978_T1"
    },
    "itemForDisassemble": {
        "id": 19025,
        "name": "rvw-dis-768fdc73-original-A_1797595739329_T1"
    },
    "outputs": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19023,
                "imagePath": null,
                "name": "rvw-dis-768fdc73-P_1797595738407_T1",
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
            "batchNumber": "rvw-dis-768fdc73-P-recovered"
        },
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19024,
                "imagePath": null,
                "name": "rvw-dis-768fdc73-Q_1797595738901_T1",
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
            "batchNumber": "rvw-dis-768fdc73-Q-recovered"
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
marker=rvw-dis-768fdc73; locations=[20069, 20070, 20071, 20072]; resources=[19014, 19015, 19016, 19017, 19018, 19019, 19020, 19021, 19022, 19023, 19024, 19025, 19026]; relocations=[34374, 34375, 34376, 34377, 34378, 34379, 34380, 34381, 34382, 34383, 34384]
```

Archived owned location

```text
20072
```

Archived owned location

```text
20071
```

Archived owned location

```text
20070
```

Archived owned location

```text
20069
```

## [TC-RVW-DIS-API-011] exportRoundsAncestorAmounts

failed

TC-RVW-DIS-API-011 — fractional.xlsx

[Workbook](5844390f-1462-4b04-8c9d-ea4381f95035-attachment.xlsx)

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "c6e1ab93-f4b5-4245-a31d-508109c92dc5",
                    "name": "rvw-dis-768fdc73-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                "rvw-dis-768fdc73-nested-whole_1797595722202_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-768fdc73-nested-whole_1797595722202_T1",
                    "parts": [
                        {
                            "resourceId": 19020,
                            "name": "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                            "unit": "шт",
                            "amount": 0.200000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19021,
                                    "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1",
                                    "unit": "шт",
                                    "amount": 1.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19019,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.0666666666666666666666666666666666600000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200704",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 19021,
                "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1"
            },
            "recipient": {
                "id": 20071,
                "name": "rvw-dis-768fdc73-recipient-loc_1797595704443_T1"
            },
            "relocationId": 34377,
            "sender": {
                "id": 20070,
                "name": "rvw-dis-768fdc73-production-loc_1797595703978_T1"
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
                    "resourceId": 19020,
                    "name": "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                    "unit": "шт",
                    "amount": 0.200000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19021,
                            "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19019,
            "resourceName": "rvw-dis-768fdc73-nested-whole_1797595722202_T1",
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
                    "id": "c6e1ab93-f4b5-4245-a31d-508109c92dc5",
                    "name": "rvw-dis-768fdc73-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                "rvw-dis-768fdc73-nested-whole_1797595722202_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-768fdc73-nested-whole_1797595722202_T1",
                    "parts": [
                        {
                            "resourceId": 19020,
                            "name": "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                            "unit": "шт",
                            "amount": 1.000000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19021,
                                    "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1",
                                    "unit": "шт",
                                    "amount": 5.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19019,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.3333333333333333333333333333333333000000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200705",
            "isProduct": true,
            "itemAmount": 5.00000,
            "product": {
                "id": 19021,
                "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1"
            },
            "recipient": {
                "id": 20071,
                "name": "rvw-dis-768fdc73-recipient-loc_1797595704443_T1"
            },
            "relocationId": 34378,
            "sender": {
                "id": 20070,
                "name": "rvw-dis-768fdc73-production-loc_1797595703978_T1"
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
                    "resourceId": 19020,
                    "name": "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                    "unit": "шт",
                    "amount": 1.000000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19021,
                            "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1",
                            "unit": "шт",
                            "amount": 5.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19019,
            "resourceName": "rvw-dis-768fdc73-nested-whole_1797595722202_T1",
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
                    "id": "c6e1ab93-f4b5-4245-a31d-508109c92dc5",
                    "name": "rvw-dis-768fdc73-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                "rvw-dis-768fdc73-nested-whole_1797595722202_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-768fdc73-nested-whole_1797595722202_T1",
                    "parts": [
                        {
                            "resourceId": 19020,
                            "name": "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                            "unit": "шт",
                            "amount": 4.500000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19021,
                                    "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1",
                                    "unit": "шт",
                                    "amount": 22.50000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19019,
                    "sharedWith": [

                    ],
                    "totallyUsage": 1.4999999999999999999999999999999998500000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200706",
            "isProduct": true,
            "itemAmount": 22.50000,
            "product": {
                "id": 19021,
                "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1"
            },
            "recipient": {
                "id": 20071,
                "name": "rvw-dis-768fdc73-recipient-loc_1797595704443_T1"
            },
            "relocationId": 34379,
            "sender": {
                "id": 20070,
                "name": "rvw-dis-768fdc73-production-loc_1797595703978_T1"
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
                    "resourceId": 19020,
                    "name": "rvw-dis-768fdc73-nested-middle_1797595722553_T1",
                    "unit": "шт",
                    "amount": 4.500000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19021,
                            "name": "rvw-dis-768fdc73-nested-leaf_1797595722921_T1",
                            "unit": "шт",
                            "amount": 22.50000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19019,
            "resourceName": "rvw-dis-768fdc73-nested-whole_1797595722202_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```

## [TC-RVW-DIS-API-014] alternativeNumbersExportUsesAcceptedRounding

passed

TC-RVW-DIS-API-014 — alternative-numbers.xlsx

[Workbook](53d49f8f-f20e-4a62-9a97-c86e80c11520-attachment.xlsx)

Owned resource tracking IDs

```text
marker=rvw-dis-9059bc71; locations=[20073, 20074, 20075, 20076]; resources=[19027, 19028, 19029, 19030, 19031]; relocations=[34385, 34386, 34387]
```

Owned resource tracking IDs

```text
marker=rvw-dis-9059bc71; locations=[20073, 20074, 20075, 20076]; resources=[19027, 19028, 19029, 19030, 19031, 19032, 19033, 19034]; relocations=[34385, 34386, 34387, 34388, 34389, 34390, 34391, 34392]
```

Reassembly saved disassembly

```text
{
    "id": 17479,
    "amount": 6,
    "technologicalMap": {
        "id": 6304,
        "name": "rvw-dis-9059bc71-apart-A"
    },
    "storage": {
        "id": 20074,
        "name": "rvw-dis-9059bc71-production-loc_1797595818459_T1"
    },
    "itemForDisassemble": {
        "id": 19038,
        "name": "rvw-dis-9059bc71-original-A_1797595848553_T1"
    },
    "outputs": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19036,
                "imagePath": null,
                "name": "rvw-dis-9059bc71-P_1797595847845_T1",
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
            "batchNumber": "rvw-dis-9059bc71-P-recovered"
        },
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19037,
                "imagePath": null,
                "name": "rvw-dis-9059bc71-Q_1797595848187_T1",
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
            "batchNumber": "rvw-dis-9059bc71-Q-recovered"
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
marker=rvw-dis-9059bc71; locations=[20073, 20074, 20075, 20076]; resources=[19027, 19028, 19029, 19030, 19031, 19032, 19033, 19034, 19035, 19036, 19037, 19038, 19039]; relocations=[34385, 34386, 34387, 34388, 34389, 34390, 34391, 34392, 34393, 34394, 34395]
```

Archived owned location

```text
20076
```

Archived owned location

```text
20075
```

Archived owned location

```text
20074
```

Archived owned location

```text
20073
```

## [TC-RVW-DIS-UI-003] fractionalWholeAmountsUseAcceptedRounding

passed

TC-RVW-DIS-UI-003 — nested whole=1/3

![](88874ad7-c2a4-4002-95bf-0ca5c1703cee-attachment.png)

TC-RVW-DIS-UI-003 — accepted rounded row=2, precise summary=1.5

![](8df61658-2970-4e07-a1d9-8796e65b4f19-attachment.png)

TC-RVW-DIS-UI-003 - final state

![](4e1d07ea-ddae-4a25-b858-83f531d69359-attachment.png)
