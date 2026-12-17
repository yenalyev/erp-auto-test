# Main Allure result

```json
{
  "uuid": "a86877dc-efa5-4af7-903f-eca6facc7e3a",
  "historyId": "9bdd28997dd238108dfc8897c21390ee",
  "fullName": "com.erp.tests.ui.EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort",
  "labels": [
    {
      "name": "package",
      "value": "com.erp.tests.ui.EquipmentBulkEditUiTest"
    },
    {
      "name": "testClass",
      "value": "com.erp.tests.ui.EquipmentBulkEditUiTest"
    },
    {
      "name": "testMethod",
      "value": "mixedProvidersSaveAndPreserveFiltersAndSort"
    },
    {
      "name": "parentSuite",
      "value": "Equipment bulk edit"
    },
    {
      "name": "suite",
      "value": "Bulk edit API and UI"
    },
    {
      "name": "subSuite",
      "value": "com.erp.tests.ui.EquipmentBulkEditUiTest"
    },
    {
      "name": "host",
      "value": "Laptop"
    },
    {
      "name": "thread",
      "value": "26200@Laptop.main(3)"
    },
    {
      "name": "framework",
      "value": "testng"
    },
    {
      "name": "language",
      "value": "java"
    },
    {
      "name": "feature",
      "value": "CPMA-5854 Масове редагування майна"
    },
    {
      "name": "epic",
      "value": "Equipment"
    },
    {
      "name": "testCaseId",
      "value": "TC-EQU-BULK-UI-003"
    }
  ],
  "links": [
    {
      "name": "TestCase",
      "url": "TC-EQU-BULK-UI-003",
      "type": "tms"
    },
    {
      "name": "Майно (/equipment)",
      "url": "https://dev.cukerochka.sbs/equipment"
    }
  ],
  "name": "[TC-EQU-BULK-UI-003] mixedProvidersSaveAndPreserveFiltersAndSort",
  "status": "passed",
  "statusDetails": {
    "known": false,
    "muted": false,
    "flaky": false
  },
  "stage": "finished",
  "description": "Ретест скидання DESC після масового редагування: 2+1 одиниці з різними джерелами, пошук, реальний клік Назва DESC, PUT {ids,provider:VOLUNTEER}. Очікується незмінний sort=name,DESC,ignorecase в кожному reload, порядок mixed-b → mixed-a, збережений пошук і workspace, toast та очищений вибір. Повторні GET перевіряють зміну лише provider й незмінний контроль. Історичний дефект dev 11.12.2026: reload надсилав name,ASC; assert перевіряє очікувану поведінку.",
  "steps": [
    {
      "name": "Створити 2 власних одиниць mixed-a з джерелом GOVERNMENT",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: POST /equipment as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "e16ccb4c-e942-43e9-9e17-52627d302de2-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "1eb2b437-68d5-455f-bf4e-92cc014950f7-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "request",
              "value": "EquipmentCreateRequest(storageId=16387, senderStorageId=16389, invoiceNumber=null, description=null, isPaidByCash=null, paidAmount=null, items=[EquipmentRequest(name=eqqty-faf6d11d-mixed-a, inventoryNumber=, serialNumber=, description=eqqty-faf6d11d description, categoryId=489, storageId=null, senderStorageId=null, invoiceNumber=null, accResourceId=null, isPaidByCash=null, paidAmount=null, assigneeId=null, provider=GOVERNMENT, count=2, parameters={})])"
            },
            {
              "name": "role",
              "value": "ADMIN"
            }
          ],
          "start": 1797263820665,
          "stop": 1797263821221
        },
        {
          "name": "Звірити результат створення з повторним GET кожної одиниці",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "b4207311-4b3e-47db-868e-32c21593529f-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "8e59bbde-4706-4d8c-84b3-da5707fed6f4-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3592]"
                }
              ],
              "start": 1797263821224,
              "stop": 1797263821657
            },
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "f7772ee4-4dda-4c43-9665-a87e319704e2-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "fe634535-eb27-4ae2-9a45-0669e3d3e5b8-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3593]"
                }
              ],
              "start": 1797263821667,
              "stop": 1797263822165
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "response",
              "value": "io.restassured.internal.RestAssuredResponseImpl@6d5a22d8"
            },
            {
              "name": "expected",
              "value": "EquipmentRequest(name=eqqty-faf6d11d-mixed-a, inventoryNumber=, serialNumber=, description=eqqty-faf6d11d description, categoryId=489, storageId=null, senderStorageId=null, invoiceNumber=null, accResourceId=null, isPaidByCash=null, paidAmount=null, assigneeId=null, provider=GOVERNMENT, count=2, parameters={})"
            },
            {
              "name": "storage",
              "value": "16387"
            },
            {
              "name": "count",
              "value": "2"
            }
          ],
          "start": 1797263821221,
          "stop": 1797263822175
        },
        {
          "name": "GET повного snapshot одиниці 3592",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "c7d2cf3d-a91b-46fd-900c-abc40a2d4a79-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "2b470fb0-1cf9-4257-ab84-d6bbac986118-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3592]"
                }
              ],
              "start": 1797263822175,
              "stop": 1797263822613
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3592"
            }
          ],
          "start": 1797263822175,
          "stop": 1797263822613
        },
        {
          "name": "GET повного snapshot одиниці 3593",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "3837a74f-0c47-402e-b052-74f5f69bb782-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "206032e8-a54a-422e-a1eb-2ec65dc376dc-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3593]"
                }
              ],
              "start": 1797263822613,
              "stop": 1797263823080
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3593"
            }
          ],
          "start": 1797263822613,
          "stop": 1797263823080
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "suffix",
          "value": "mixed-a"
        },
        {
          "name": "count",
          "value": "2"
        },
        {
          "name": "provider",
          "value": "GOVERNMENT"
        },
        {
          "name": "controlLocation",
          "value": "false"
        }
      ],
      "start": 1797263820665,
      "stop": 1797263823080
    },
    {
      "name": "Створити 1 власних одиниць mixed-b з джерелом VOLUNTEER",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: POST /equipment as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "8eb27e4d-23ce-4be6-8799-6202c7a3c240-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "23b66e6b-5f6f-4e0c-afeb-a65249ac6773-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "request",
              "value": "EquipmentCreateRequest(storageId=16387, senderStorageId=16389, invoiceNumber=null, description=null, isPaidByCash=null, paidAmount=null, items=[EquipmentRequest(name=eqqty-faf6d11d-mixed-b, inventoryNumber=, serialNumber=, description=eqqty-faf6d11d description, categoryId=489, storageId=null, senderStorageId=null, invoiceNumber=null, accResourceId=null, isPaidByCash=null, paidAmount=null, assigneeId=null, provider=VOLUNTEER, count=1, parameters={})])"
            },
            {
              "name": "role",
              "value": "ADMIN"
            }
          ],
          "start": 1797263823080,
          "stop": 1797263823925
        },
        {
          "name": "Звірити результат створення з повторним GET кожної одиниці",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "32937e59-be24-435f-a8c0-fc794d4953bb-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "67174f34-704b-40ec-9f86-ded5e3e29d38-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3594]"
                }
              ],
              "start": 1797263823929,
              "stop": 1797263824480
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "response",
              "value": "io.restassured.internal.RestAssuredResponseImpl@708464f9"
            },
            {
              "name": "expected",
              "value": "EquipmentRequest(name=eqqty-faf6d11d-mixed-b, inventoryNumber=, serialNumber=, description=eqqty-faf6d11d description, categoryId=489, storageId=null, senderStorageId=null, invoiceNumber=null, accResourceId=null, isPaidByCash=null, paidAmount=null, assigneeId=null, provider=VOLUNTEER, count=1, parameters={})"
            },
            {
              "name": "storage",
              "value": "16387"
            },
            {
              "name": "count",
              "value": "1"
            }
          ],
          "start": 1797263823925,
          "stop": 1797263824491
        },
        {
          "name": "GET повного snapshot одиниці 3594",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "2459cdf0-cf0b-4129-a381-dda982c27c99-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "68f6e544-7950-4eff-8948-0d64afb991c3-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3594]"
                }
              ],
              "start": 1797263824491,
              "stop": 1797263825044
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3594"
            }
          ],
          "start": 1797263824491,
          "stop": 1797263825044
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "suffix",
          "value": "mixed-b"
        },
        {
          "name": "count",
          "value": "1"
        },
        {
          "name": "provider",
          "value": "VOLUNTEER"
        },
        {
          "name": "controlLocation",
          "value": "false"
        }
      ],
      "start": 1797263823080,
      "stop": 1797263825044
    },
    {
      "name": "Створити 1 власних одиниць control з джерелом GOVERNMENT",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: POST /equipment as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "b71c1505-75bc-42f0-ae6e-26de76fcf088-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "91652265-743c-42e8-9726-698328d148c9-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "request",
              "value": "EquipmentCreateRequest(storageId=16387, senderStorageId=16389, invoiceNumber=null, description=null, isPaidByCash=null, paidAmount=null, items=[EquipmentRequest(name=eqqty-faf6d11d-control, inventoryNumber=, serialNumber=, description=eqqty-faf6d11d description, categoryId=489, storageId=null, senderStorageId=null, invoiceNumber=null, accResourceId=null, isPaidByCash=null, paidAmount=null, assigneeId=null, provider=GOVERNMENT, count=1, parameters={})])"
            },
            {
              "name": "role",
              "value": "ADMIN"
            }
          ],
          "start": 1797263825044,
          "stop": 1797263825565
        },
        {
          "name": "Звірити результат створення з повторним GET кожної одиниці",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "12fb6a1b-964b-4222-9f1e-b68db33066fe-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "1a73fe56-097f-450c-a66f-f44623d66bde-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3595]"
                }
              ],
              "start": 1797263825569,
              "stop": 1797263826008
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "response",
              "value": "io.restassured.internal.RestAssuredResponseImpl@3cdec52c"
            },
            {
              "name": "expected",
              "value": "EquipmentRequest(name=eqqty-faf6d11d-control, inventoryNumber=, serialNumber=, description=eqqty-faf6d11d description, categoryId=489, storageId=null, senderStorageId=null, invoiceNumber=null, accResourceId=null, isPaidByCash=null, paidAmount=null, assigneeId=null, provider=GOVERNMENT, count=1, parameters={})"
            },
            {
              "name": "storage",
              "value": "16387"
            },
            {
              "name": "count",
              "value": "1"
            }
          ],
          "start": 1797263825566,
          "stop": 1797263826021
        },
        {
          "name": "GET повного snapshot одиниці 3595",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "4221de66-1205-46a9-85d5-f2d6c634e7ba-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "6a7344f1-c5d2-4547-9afc-999780999486-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3595]"
                }
              ],
              "start": 1797263826021,
              "stop": 1797263826491
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3595"
            }
          ],
          "start": 1797263826021,
          "stop": 1797263826491
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "suffix",
          "value": "control"
        },
        {
          "name": "count",
          "value": "1"
        },
        {
          "name": "provider",
          "value": "GOVERNMENT"
        },
        {
          "name": "controlLocation",
          "value": "false"
        }
      ],
      "start": 1797263825044,
      "stop": 1797263826491
    },
    {
      "name": "GET повного snapshot одиниці 3595",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "37f22635-85a1-41b8-91db-6788211f9a17-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "cc8a8639-5f0a-4e2f-8a0d-32df04ce479b-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "endpoint",
              "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
            },
            {
              "name": "role",
              "value": "ADMIN"
            },
            {
              "name": "requestBody",
              "value": "null"
            },
            {
              "name": "pathParams",
              "value": "[3595]"
            }
          ],
          "start": 1797263826491,
          "stop": 1797263827012
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "id",
          "value": "3595"
        }
      ],
      "start": 1797263826491,
      "stop": 1797263827012
    },
    {
      "name": "GET повного snapshot одиниці 3592",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "0ff2e4eb-cf75-4741-8198-582411dcd2ca-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "dcb8c2bc-5e52-4488-acfa-06958b647920-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "endpoint",
              "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
            },
            {
              "name": "role",
              "value": "ADMIN"
            },
            {
              "name": "requestBody",
              "value": "null"
            },
            {
              "name": "pathParams",
              "value": "[3592]"
            }
          ],
          "start": 1797263827013,
          "stop": 1797263827768
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "id",
          "value": "3592"
        }
      ],
      "start": 1797263827013,
      "stop": 1797263827768
    },
    {
      "name": "GET повного snapshot одиниці 3593",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "e947fb9a-4cca-44db-9870-ee68ee462971-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "a571c4d0-0d7f-41c9-93ec-9f705c617ddb-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "endpoint",
              "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
            },
            {
              "name": "role",
              "value": "ADMIN"
            },
            {
              "name": "requestBody",
              "value": "null"
            },
            {
              "name": "pathParams",
              "value": "[3593]"
            }
          ],
          "start": 1797263827768,
          "stop": 1797263828259
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "id",
          "value": "3593"
        }
      ],
      "start": 1797263827768,
      "stop": 1797263828260
    },
    {
      "name": "GET повного snapshot одиниці 3594",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "cfa1a117-c50f-47f2-9ff9-928dd0b2ae66-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "6eb6a04b-bf97-4efe-bc40-d2cca08db498-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "endpoint",
              "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
            },
            {
              "name": "role",
              "value": "ADMIN"
            },
            {
              "name": "requestBody",
              "value": "null"
            },
            {
              "name": "pathParams",
              "value": "[3594]"
            }
          ],
          "start": 1797263828260,
          "stop": 1797263828775
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "id",
          "value": "3594"
        }
      ],
      "start": 1797263828260,
      "stop": 1797263828776
    },
    {
      "name": "Перехід: Майно (/equipment)",
      "status": "passed",
      "stage": "finished",
      "steps": [],
      "attachments": [],
      "parameters": [],
      "start": 1797263828776,
      "stop": 1797263829367
    },
    {
      "name": "Установити Назва DESC реальним кліком і перевірити початковий порядок",
      "status": "passed",
      "stage": "finished",
      "steps": [],
      "attachments": [],
      "parameters": [],
      "start": 1797263832981,
      "stop": 1797263833221
    },
    {
      "name": "Зберегти джерело і дочекатися відповіді оновлення таблиці",
      "status": "passed",
      "stage": "finished",
      "steps": [],
      "attachments": [
        {
          "name": "TC-EQU-BULK-UI-003 — provider PUT payload",
          "source": "e93ecb80-0ba1-4d62-809d-06644707e5b4-attachment.txt",
          "type": "text/plain"
        },
        {
          "name": "TC-EQU-BULK-UI-003 — provider PUT response",
          "source": "1481fc54-5cab-4b40-bdf9-cc4e7287d271-attachment.txt",
          "type": "text/plain"
        }
      ],
      "parameters": [],
      "start": 1797263833636,
      "stop": 1797263834118
    },
    {
      "name": "Повторним GET перевірити точну зміну лише provider",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "GET повного snapshot одиниці 3592",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "fad3bb4c-5afa-4b53-9ed7-73303ed23996-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "f466daad-05be-4985-ba14-da9ee2728e11-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3592]"
                }
              ],
              "start": 1797263834204,
              "stop": 1797263834512
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3592"
            }
          ],
          "start": 1797263834204,
          "stop": 1797263834512
        },
        {
          "name": "GET повного snapshot одиниці 3593",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "3479b758-3c4b-4fdf-8e6b-299a4759be8b-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "badbf83b-0de2-410d-baf5-eb1c62743007-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3593]"
                }
              ],
              "start": 1797263834512,
              "stop": 1797263834880
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3593"
            }
          ],
          "start": 1797263834512,
          "stop": 1797263834880
        },
        {
          "name": "GET повного snapshot одиниці 3594",
          "status": "passed",
          "stage": "finished",
          "steps": [
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "stage": "finished",
              "steps": [],
              "attachments": [
                {
                  "name": "HTTP Request",
                  "source": "3fc58b09-7939-4602-977b-eedb4684a8b6-attachment.txt",
                  "type": "text/plain"
                },
                {
                  "name": "HTTP Response",
                  "source": "a9053e45-eab1-433f-83f0-1e4b54552e50-attachment.txt",
                  "type": "text/plain"
                }
              ],
              "parameters": [
                {
                  "name": "endpoint",
                  "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
                },
                {
                  "name": "role",
                  "value": "ADMIN"
                },
                {
                  "name": "requestBody",
                  "value": "null"
                },
                {
                  "name": "pathParams",
                  "value": "[3594]"
                }
              ],
              "start": 1797263834881,
              "stop": 1797263835258
            }
          ],
          "attachments": [],
          "parameters": [
            {
              "name": "id",
              "value": "3594"
            }
          ],
          "start": 1797263834880,
          "stop": 1797263835259
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "before",
          "value": "{3592={id=3592, name=eqqty-faf6d11d-mixed-a, modelId=1808, modelName=eqqty-faf6d11d-mixed-a, kind=UNIT, inventoryNumber=EQ-2026-1991, serialNumber=null, imagePath=null, category={id=489, name=eqqty-faf6d11d}, status=AVAILABLE, state=ISSUED, provider=GOVERNMENT, storage={id=16387, name=eqqty-faf6d11d-target-loc_1797263818751_T3}, route=null, service=null, currentAssignee=null, nonSeries=false, kitId=null, kit=null, hasKitDebt=false, kitDebtId=null, parameters={}, description=eqqty-faf6d11d description, assignments=[]}, 3593={id=3593, name=eqqty-faf6d11d-mixed-a, modelId=1808, modelName=eqqty-faf6d11d-mixed-a, kind=UNIT, inventoryNumber=EQ-2026-1992, serialNumber=null, imagePath=null, category={id=489, name=eqqty-faf6d11d}, status=AVAILABLE, state=ISSUED, provider=GOVERNMENT, storage={id=16387, name=eqqty-faf6d11d-target-loc_1797263818751_T3}, route=null, service=null, currentAssignee=null, nonSeries=false, kitId=null, kit=null, hasKitDebt=false, kitDebtId=null, parameters={}, description=eqqty-faf6d11d description, assignments=[]}, 3594={id=3594, name=eqqty-faf6d11d-mixed-b, modelId=1809, modelName=eqqty-faf6d11d-mixed-b, kind=UNIT, inventoryNumber=EQ-2026-1993, serialNumber=null, imagePath=null, category={id=489, name=eqqty-faf6d11d}, status=AVAILABLE, state=ISSUED, provider=VOLUNTEER, storage={id=16387, name=eqqty-faf6d11d-target-loc_1797263818751_T3}, route=null, service=null, currentAssignee=null, nonSeries=false, kitId=null, kit=null, hasKitDebt=false, kitDebtId=null, parameters={}, description=eqqty-faf6d11d description, assignments=[]}}"
        },
        {
          "name": "provider",
          "value": "VOLUNTEER"
        }
      ],
      "start": 1797263834204,
      "stop": 1797263835259
    },
    {
      "name": "GET повного snapshot одиниці 3595",
      "status": "passed",
      "stage": "finished",
      "steps": [
        {
          "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
          "status": "passed",
          "stage": "finished",
          "steps": [],
          "attachments": [
            {
              "name": "HTTP Request",
              "source": "6f742cc7-7686-4511-9581-85a6d7e0ead9-attachment.txt",
              "type": "text/plain"
            },
            {
              "name": "HTTP Response",
              "source": "3e9605b4-7333-4197-849d-66fc141b5022-attachment.txt",
              "type": "text/plain"
            }
          ],
          "parameters": [
            {
              "name": "endpoint",
              "value": "GET /api/v1/equipment/{id} [default] → EquipmentResponse"
            },
            {
              "name": "role",
              "value": "ADMIN"
            },
            {
              "name": "requestBody",
              "value": "null"
            },
            {
              "name": "pathParams",
              "value": "[3595]"
            }
          ],
          "start": 1797263835259,
          "stop": 1797263835604
        }
      ],
      "attachments": [],
      "parameters": [
        {
          "name": "id",
          "value": "3595"
        }
      ],
      "start": 1797263835259,
      "stop": 1797263835605
    },
    {
      "name": "Перевірити збережені фільтри, DESC у всіх reload і порядок рядків",
      "status": "passed",
      "stage": "finished",
      "steps": [],
      "attachments": [],
      "parameters": [],
      "start": 1797263835695,
      "stop": 1797263836096
    }
  ],
  "attachments": [
    {
      "name": "TC-EQU-BULK-UI-003 — table headers",
      "source": "c4fdee7d-a66e-4975-a27f-6c8de4ade9c1-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "TC-EQU-BULK-UI-003 — name DESC before save",
      "source": "b7a3a540-47bb-4f35-a873-236041403c63-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-BULK-UI-003 — mixed sources",
      "source": "6ba27a00-6a73-41fe-a2e0-b440bae078a7-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-BULK-UI-003 — saved selection cleared",
      "source": "150332f7-761c-4721-bdd9-948b8eac0e52-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-BULK-UI-003 — grouped queries before and after save",
      "source": "69a1f4ba-deef-41e5-b9c8-23fc4d2211eb-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "TC-EQU-BULK-UI-003 — saved table rows",
      "source": "fbfabc76-5f5c-47e9-bf45-7b1484e287f7-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "TC-EQU-BULK-UI-003 - final state",
      "source": "de6ac2c7-c587-4f6a-bd26-3b3ca2d78024-attachment.png",
      "type": "image/png"
    }
  ],
  "parameters": [
    {
      "name": "URL",
      "value": "https://dev.cukerochka.sbs/equipment"
    }
  ],
  "start": 1797263820664,
  "stop": 1797263836187
}
```
