# Persisted source recipe and nested ancestry — read-only

## Persisted source batch recipe

```json
{
    "techMapId": 6229,
    "techMapName": "rvw-dis-187a45a4-nested-production",
    "techMapVersion": 1,
    "selections": [

    ],
    "rawBatches": [

    ]
}
```

## Source tech map

```json
{
    "id": 6229,
    "name": "rvw-dis-187a45a4-nested-production",
    "type": "PRODUCTION",
    "version": 1,
    "groupId": "bfb6168c-fcb9-4a1b-82ef-0505331c1935",
    "dateTime": "2026-12-18T10:14:40.250057Z",
    "storages": [
        {
            "id": 20010,
            "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1",
            "notes": null
        }
    ],
    "input": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": "REGULAR",
                "category": null,
                "id": 18957,
                "imagePath": null,
                "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
                "nonSeries": false,
                "notes": null,
                "properties": null,
                "resourceFaitaAlias": null,
                "responsibleUnit": "NONE",
                "unit": {
                    "id": 1,
                    "name": "штуки",
                    "shortName": "шт",
                    "active": true
                },
                "updatedAt": null
            },
            "amount": 6.00000,
            "totalAmount": null,
            "weightSpec": null,
            "adjustableAmount": false
        }
    ],
    "output": [
        {
            "resource": {
                "accountingReconciliations": null,
                "active": null,
                "assetCategory": "REGULAR",
                "category": null,
                "id": 18962,
                "imagePath": null,
                "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
                "nonSeries": false,
                "notes": null,
                "properties": null,
                "resourceFaitaAlias": null,
                "responsibleUnit": "NONE",
                "unit": {
                    "id": 1,
                    "name": "штуки",
                    "shortName": "шт",
                    "active": true
                },
                "updatedAt": null
            },
            "amount": 1.00000,
            "totalAmount": null,
            "weightSpec": null,
            "adjustableAmount": false
        }
    ],
    "groups": [

    ],
    "attachments": [

    ]
}
```

## Persisted own production facts

```json
{
    "content": [
        {
            "id": 17389,
            "technologicalMap": {
                "id": 6228,
                "name": "rvw-dis-187a45a4-rebuilt"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18960,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 2.00000,
                    "batchNumber": "rvw-dis-187a45a4-mixed-rebuilt",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18958,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-part_1797588862029_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 2.00000,
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 2.00000
        },
        {
            "id": 17388,
            "technologicalMap": {
                "id": 6225,
                "name": "rvw-dis-187a45a4-part"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18958,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-part_1797588862029_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 1.00000,
                    "batchNumber": "rvw-dis-187a45a4-mixed-ordinary",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18957,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "totalAmount": 2.00000,
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 1.00000
        },
        {
            "id": 17385,
            "technologicalMap": {
                "id": 6229,
                "name": "rvw-dis-187a45a4-nested-production"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18962,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-nested-whole_1797588878670_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 2.00000,
                    "batchNumber": "rvw-dis-187a45a4-nested-source",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18957,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "amount": 6.00000,
                    "totalAmount": 12.00000,
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 2.00000
        },
        {
            "id": 17384,
            "technologicalMap": {
                "id": 6225,
                "name": "rvw-dis-187a45a4-part"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18958,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-part_1797588862029_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 2.00000,
                    "batchNumber": "rvw-dis-187a45a4-ordinary",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18957,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "totalAmount": 4.00000,
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 2.00000
        },
        {
            "id": 17383,
            "technologicalMap": {
                "id": 6228,
                "name": "rvw-dis-187a45a4-rebuilt"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18960,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-rebuilt_1797588862812_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 2.00000,
                    "batchNumber": "rvw-dis-187a45a4-rebuilt",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18958,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-part_1797588862029_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 2.00000,
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 2.00000
        },
        {
            "id": 17381,
            "technologicalMap": {
                "id": 6226,
                "name": "rvw-dis-187a45a4-whole"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18959,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-whole_1797588862412_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 6.00000,
                    "batchNumber": "rvw-dis-187a45a4-whole",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18958,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-part_1797588862029_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 6.00000,
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 6.00000
        },
        {
            "id": 17380,
            "technologicalMap": {
                "id": 6225,
                "name": "rvw-dis-187a45a4-part"
            },
            "storage": {
                "id": 20010,
                "name": "rvw-dis-187a45a4-production-loc_1797588859174_T1"
            },
            "outputs": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18958,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-part_1797588862029_T1",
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
                    "amount": 1.00000,
                    "totalAmount": 6.00000,
                    "batchNumber": "rvw-dis-187a45a4-initial-parts",
                    "adjustableAmount": false
                }
            ],
            "input": [
                {
                    "resource": {
                        "accountingReconciliations": null,
                        "active": null,
                        "assetCategory": null,
                        "category": null,
                        "id": 18957,
                        "imagePath": null,
                        "name": "rvw-dis-187a45a4-raw_1797588861620_T1",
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
                    "groupId": null,
                    "adjustableAmount": false
                }
            ],
            "date": "2026-12-18",
            "time": null,
            "shift": null,
            "notes": null,
            "placeholder": false,
            "techMapRuns": 6.00000
        }
    ],
    "page": {
        "size": 100,
        "number": 0,
        "totalElements": 7,
        "totalPages": 1
    }
}
```

## Viewer target 18957

```json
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

## Viewer target 18962

```json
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
            "state": "FINISHED",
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
