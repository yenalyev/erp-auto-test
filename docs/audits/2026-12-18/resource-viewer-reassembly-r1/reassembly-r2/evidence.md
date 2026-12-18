# Allure evidence — reassembly-r2

Owned resource tracking IDs

```text
marker=rvw-dis-8005835b; locations=[20029, 20030, 20031, 20032]; resources=[19001, 19002, 19003, 19004, 19005]; relocations=[34342, 34343, 34344]
```

Owned resource tracking IDs

```text
marker=rvw-dis-8005835b; locations=[20029, 20030, 20031, 20032]; resources=[19001, 19002, 19003, 19004, 19005, 19006, 19007, 19008]; relocations=[34342, 34343, 34344, 34345, 34346, 34347, 34348, 34349]
```

Reassembly saved disassembly

```text
{
    "id": 17445,
    "amount": 6,
    "technologicalMap": {
        "id": 6276,
        "name": "rvw-dis-8005835b-apart-A"
    },
    "storage": {
        "id": 20030,
        "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
    },
    "itemForDisassemble": {
        "id": 19012,
        "name": "rvw-dis-8005835b-original-A_1797590907122_T1"
    },
    "outputs": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19010,
                "imagePath": null,
                "name": "rvw-dis-8005835b-P_1797590906308_T1",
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
            "batchNumber": "rvw-dis-8005835b-P-recovered"
        },
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": null,
                "category": null,
                "id": 19011,
                "imagePath": null,
                "name": "rvw-dis-8005835b-Q_1797590906774_T1",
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
            "batchNumber": "rvw-dis-8005835b-Q-recovered"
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
marker=rvw-dis-8005835b; locations=[20029, 20030, 20031, 20032]; resources=[19001, 19002, 19003, 19004, 19005, 19006, 19007, 19008, 19009, 19010, 19011, 19012, 19013]; relocations=[34342, 34343, 34344, 34345, 34346, 34347, 34348, 34349, 34350, 34351, 34352]
```

Archived owned location

```text
20032
```

Archived owned location

```text
20031
```

Archived owned location

```text
20030
```

Archived owned location

```text
20029
```

## [TC-RVW-DIS-API-008] traceTwoDisassembliesWithNestedParts

passed

Ancestry response

```text
{
    "content": [
        {
            "amount": 1.00000,
            "batches": [
                {
                    "id": "fc5647cd-dff2-4780-947d-8ab466b61643",
                    "name": "rvw-dis-8005835b-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-nested-middle_1797590891639_T1",
                "rvw-dis-8005835b-nested-whole_1797590891263_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-nested-whole_1797590891263_T1",
                    "parts": [
                        {
                            "resourceId": 19007,
                            "name": "rvw-dis-8005835b-nested-middle_1797590891639_T1",
                            "unit": "шт",
                            "amount": 0.200000,
                            "totalAmount": null,
                            "parts": [
                                {
                                    "resourceId": 19008,
                                    "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1",
                                    "unit": "шт",
                                    "amount": 1.00000,
                                    "totalAmount": null,
                                    "parts": [

                                    ]
                                }
                            ]
                        }
                    ],
                    "resourceId": 19006,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.0666666666666666666666666666666666600000,
                    "unit": "шт",
                    "usage": 0.06666666666666666666666666666666666
                }
            ],
            "invoiceNumber": "200304",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 19008,
                "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34345,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
                    "resourceId": 19007,
                    "name": "rvw-dis-8005835b-nested-middle_1797590891639_T1",
                    "unit": "шт",
                    "amount": 0.200000,
                    "totalAmount": null,
                    "parts": [
                        {
                            "resourceId": 19008,
                            "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ]
                }
            ],
            "resourceId": 19006,
            "resourceName": "rvw-dis-8005835b-nested-whole_1797590891263_T1",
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
                    "id": "fc5647cd-dff2-4780-947d-8ab466b61643",
                    "name": "rvw-dis-8005835b-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-nested-middle_1797590891639_T1",
                "rvw-dis-8005835b-nested-whole_1797590891263_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-nested-middle_1797590891639_T1",
                    "parts": [
                        {
                            "resourceId": 19008,
                            "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1",
                            "unit": "шт",
                            "amount": 1.00000,
                            "totalAmount": null,
                            "parts": [

                            ]
                        }
                    ],
                    "resourceId": 19007,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.200000,
                    "unit": "шт",
                    "usage": 0.2
                }
            ],
            "invoiceNumber": "200304",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 19008,
                "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34345,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
                    "resourceId": 19008,
                    "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1",
                    "unit": "шт",
                    "amount": 1.00000,
                    "totalAmount": null,
                    "parts": [

                    ]
                }
            ],
            "resourceId": 19007,
            "resourceName": "rvw-dis-8005835b-nested-middle_1797590891639_T1",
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
                    "id": "fc5647cd-dff2-4780-947d-8ab466b61643",
                    "name": "rvw-dis-8005835b-nested-leaf"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-nested-middle_1797590891639_T1",
                "rvw-dis-8005835b-nested-whole_1797590891263_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-raw_1797590875636_T1",
                    "parts": [

                    ],
                    "resourceId": 19001,
                    "sharedWith": [

                    ],
                    "totallyUsage": 0.400000,
                    "unit": "шт",
                    "usage": 0.4
                }
            ],
            "invoiceNumber": "200304",
            "isProduct": true,
            "itemAmount": 1.00000,
            "product": {
                "id": 19008,
                "name": "rvw-dis-8005835b-nested-leaf_1797590892047_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34345,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "amount": 0.400000,
            "groupedFrom": [

            ],
            "parts": [

            ],
            "resourceId": 19001,
            "resourceName": "rvw-dis-8005835b-raw_1797590875636_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-reuse-raw_1797590906003_T1",
                    "parts": [

                    ],
                    "resourceId": 19009,
                    "sharedWith": [

                    ],
                    "totallyUsage": 14.00000,
                    "unit": "шт",
                    "usage": 7
                }
            ],
            "invoiceNumber": "200309",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34350,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19009,
            "resourceName": "rvw-dis-8005835b-reuse-raw_1797590906003_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-P_1797590906308_T1",
                    "parts": [

                    ],
                    "resourceId": 19010,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "200309",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34350,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19010,
            "resourceName": "rvw-dis-8005835b-P_1797590906308_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-Q_1797590906774_T1",
                    "parts": [

                    ],
                    "resourceId": 19011,
                    "sharedWith": [

                    ],
                    "totallyUsage": 2.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "200309",
            "isProduct": true,
            "itemAmount": 2.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34350,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19011,
            "resourceName": "rvw-dis-8005835b-Q_1797590906774_T1",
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
            "resourceId": 19005,
            "resourceName": "rvw-dis-8005835b-unrelated_1797590877136_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-reuse-raw_1797590906003_T1",
                    "parts": [

                    ],
                    "resourceId": 19009,
                    "sharedWith": [

                    ],
                    "totallyUsage": 28.00000,
                    "unit": "шт",
                    "usage": 7
                }
            ],
            "invoiceNumber": "2003010",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34351,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19009,
            "resourceName": "rvw-dis-8005835b-reuse-raw_1797590906003_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-P_1797590906308_T1",
                    "parts": [

                    ],
                    "resourceId": 19010,
                    "sharedWith": [

                    ],
                    "totallyUsage": 8.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "2003010",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34351,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19010,
            "resourceName": "rvw-dis-8005835b-P_1797590906308_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-Q_1797590906774_T1",
                    "parts": [

                    ],
                    "resourceId": 19011,
                    "sharedWith": [

                    ],
                    "totallyUsage": 4.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "2003010",
            "isProduct": true,
            "itemAmount": 4.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34351,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19011,
            "resourceName": "rvw-dis-8005835b-Q_1797590906774_T1",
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
            "resourceId": 19005,
            "resourceName": "rvw-dis-8005835b-unrelated_1797590877136_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-reuse-raw_1797590906003_T1",
                    "parts": [

                    ],
                    "resourceId": 19009,
                    "sharedWith": [

                    ],
                    "totallyUsage": 21.00000,
                    "unit": "шт",
                    "usage": 7
                }
            ],
            "invoiceNumber": "2003011",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34352,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19009,
            "resourceName": "rvw-dis-8005835b-reuse-raw_1797590906003_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-P_1797590906308_T1",
                    "parts": [

                    ],
                    "resourceId": 19010,
                    "sharedWith": [

                    ],
                    "totallyUsage": 6.00000,
                    "unit": "шт",
                    "usage": 2
                }
            ],
            "invoiceNumber": "2003011",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34352,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19010,
            "resourceName": "rvw-dis-8005835b-P_1797590906308_T1",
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
                    "id": "61bd88a3-4dc2-4f52-8798-518f1dd60b37",
                    "name": "rvw-dis-8005835b-B-from-recovered"
                }
            ],
            "date": "2026-12-18",
            "disassembledFrom": [
                "rvw-dis-8005835b-original-A_1797590907122_T1"
            ],
            "hasInvoice": true,
            "ingredients": [
                {
                    "groupedFrom": [

                    ],
                    "name": "rvw-dis-8005835b-Q_1797590906774_T1",
                    "parts": [

                    ],
                    "resourceId": 19011,
                    "sharedWith": [

                    ],
                    "totallyUsage": 3.00000,
                    "unit": "шт",
                    "usage": 1
                }
            ],
            "invoiceNumber": "2003011",
            "isProduct": true,
            "itemAmount": 3.00000,
            "product": {
                "id": 19013,
                "name": "rvw-dis-8005835b-assembled-B_1797590907471_T1"
            },
            "recipient": {
                "id": 20031,
                "name": "rvw-dis-8005835b-recipient-loc_1797590873552_T1"
            },
            "relocationId": 34352,
            "sender": {
                "id": 20030,
                "name": "rvw-dis-8005835b-production-loc_1797590873038_T1"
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
            "resourceId": 19011,
            "resourceName": "rvw-dis-8005835b-Q_1797590906774_T1",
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
            "resourceId": 19005,
            "resourceName": "rvw-dis-8005835b-unrelated_1797590877136_T1",
            "sharedWith": [

            ],
            "shortName": "шт"
        }
    ]
}
```
