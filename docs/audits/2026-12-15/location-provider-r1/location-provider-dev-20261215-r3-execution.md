# Actual execution evidence

```json
{
  "testng": {
    "ignored": "0",
    "total": "8",
    "passed": "8",
    "failed": "0",
    "skipped": "0"
  },
  "methods": [
    {
      "testClass": "com.erp.tests.ui.StorageProviderUiTest",
      "method": "adminEditsAndClearsWithReload",
      "status": "PASS",
      "durationMs": 27205,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.ui.StorageProviderUiTest",
      "method": "cancelDoesNotPersistProvider",
      "status": "PASS",
      "durationMs": 8418,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "archiveAndUnarchivePreserveProvider",
      "status": "PASS",
      "durationMs": 3846,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "concurrentSavesPersistWholePayload",
      "status": "PASS",
      "durationMs": 1520,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "optionalCreateAndRead",
      "status": "PASS",
      "durationMs": 5440,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "readerAndAnonymousCannotEdit",
      "status": "PASS",
      "durationMs": 15682,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "unknownProviderCannotMutate",
      "status": "PASS",
      "durationMs": 4284,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "updateClearAndPreserveMetadata",
      "status": "PASS",
      "durationMs": 7003,
      "error": ""
    }
  ],
  "configurationFailures": [],
  "configurationSkips": [],
  "cleanup": [
    {
      "testClass": "com.erp.tests.ui.StorageProviderUiTest",
      "method": "cleanupProviderUi",
      "status": "PASS",
      "durationMs": 2821,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.ui.StorageProviderUiTest",
      "method": "cleanupProviderUi",
      "status": "PASS",
      "durationMs": 4118,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "cleanupProvider",
      "status": "PASS",
      "durationMs": 3853,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "cleanupProvider",
      "status": "PASS",
      "durationMs": 2946,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "cleanupProvider",
      "status": "PASS",
      "durationMs": 7050,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "cleanupProvider",
      "status": "PASS",
      "durationMs": 4623,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "cleanupProvider",
      "status": "PASS",
      "durationMs": 3097,
      "error": ""
    },
    {
      "testClass": "com.erp.tests.functional.storage.StorageProviderApiTest",
      "method": "cleanupProvider",
      "status": "PASS",
      "durationMs": 2697,
      "error": ""
    }
  ],
  "allureResults": [
    {
      "testCaseId": "TC-LOC-PROVIDER-UI-001",
      "status": "PASS",
      "durationMs": 27362,
      "executedAt": "2026-12-15T11:55:15",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-API-003",
      "status": "PASS",
      "durationMs": 4282,
      "executedAt": "2026-12-15T11:54:53",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-API-004",
      "status": "PASS",
      "durationMs": 15680,
      "executedAt": "2026-12-15T11:54:31",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-API-002",
      "status": "PASS",
      "durationMs": 7001,
      "executedAt": "2026-12-15T11:55:03",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-API-005",
      "status": "PASS",
      "durationMs": 3807,
      "executedAt": "2026-12-15T11:54:00",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-UI-002",
      "status": "PASS",
      "durationMs": 8561,
      "executedAt": "2026-12-15T11:55:48",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-API-006",
      "status": "PASS",
      "durationMs": 1517,
      "executedAt": "2026-12-15T11:54:10",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-LOC-PROVIDER-API-001",
      "status": "PASS",
      "durationMs": 5437,
      "executedAt": "2026-12-15T11:54:16",
      "errorMessage": null
    }
  ],
  "screenshots": [
    {
      "name": "TC-LOC-PROVIDER-UI-001 — selected МОУ",
      "path": "screenshots/5a053589-9c14-4a82-8a5e-f2c4d7f422a7-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-001 — persisted after reload МОУ",
      "path": "screenshots/29e2b206-c13a-4a73-81fa-fccfdd3f0cfd-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-001 — selected АРСЕНАЛ",
      "path": "screenshots/5c99c36b-7baf-4a33-8ca6-f303d786cf1c-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-001 — persisted after reload АРСЕНАЛ",
      "path": "screenshots/4914cf5d-2560-40cc-aab7-6c3a5d572de4-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-001 — selected Не обрано",
      "path": "screenshots/e91bd74d-8a22-4338-a98c-57f18a74b8e1-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-001 — persisted after reload Не обрано",
      "path": "screenshots/32064595-4395-442a-aba2-e35ef62a12ec-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-001 - final state",
      "path": "screenshots/8a6be817-38dd-40ef-8bb5-d39593972516-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-002 — unsaved ARSENAL",
      "path": "screenshots/9c10b449-dbee-43b2-9ab7-17dbce06ffd9-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-002 — cancel restored МОУ",
      "path": "screenshots/e7fec50f-64b9-47a6-a313-e0079ed0bcec-attachment.png"
    },
    {
      "name": "TC-LOC-PROVIDER-UI-002 - final state",
      "path": "screenshots/af710ee6-090a-4ba5-b3fb-cc7c5d035937-attachment.png"
    }
  ],
  "proof": [
    {
      "name": "Cleanup provider location 16618",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16619",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16620",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16621",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16622",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16623",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16624",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16631",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16632",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16633",
      "value": "active=false"
    },
    {
      "name": "Owned provider locations",
      "value": "[16615, 16616, 16617]"
    },
    {
      "name": "Owned provider locations",
      "value": "[16628, 16629, 16630]"
    },
    {
      "name": "Owned provider locations",
      "value": "[16625, 16626, 16627]"
    },
    {
      "name": "Cleanup provider location 16625",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16626",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16627",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16634",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16635",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16636",
      "value": "active=false"
    },
    {
      "name": "Owned provider locations",
      "value": "[16618, 16619, 16620]"
    },
    {
      "name": "Cleanup provider location 16612",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16613",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16614",
      "value": "active=false"
    },
    {
      "name": "Owned provider locations",
      "value": "[16634, 16635, 16636]"
    },
    {
      "name": "Concurrent provider intervals nanoTime/status",
      "value": "[296630344242900, 296630605110900, 200] / [296630344228000, 296630614672500, 200]"
    },
    {
      "name": "Owned provider locations",
      "value": "[16638, 16639, 16640]"
    },
    {
      "name": "Cleanup provider location 16615",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16616",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16617",
      "value": "active=false"
    },
    {
      "name": "Owned provider locations",
      "value": "[16631, 16632, 16633]"
    },
    {
      "name": "Owned provider locations",
      "value": "[16612, 16613, 16614]"
    },
    {
      "name": "Cleanup provider location 16638",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16639",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16640",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16628",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16629",
      "value": "active=false"
    },
    {
      "name": "Cleanup provider location 16630",
      "value": "active=false"
    }
  ],
  "ownedLocationCleanup": [
    {
      "id": 16612,
      "name": "loc-provider-parent-loc_1797328425942_T3",
      "creationResponse": "74c0e3bd-d37e-4a6f-98c5-cd6f88f53e3d-attachment.txt",
      "createdAt": 1797328438083,
      "finalRead": {
        "active": false,
        "readAt": 1797328447781,
        "response": "8681532b-d11b-4c20-abf3-6a11b7c64058-attachment.txt"
      }
    },
    {
      "id": 16613,
      "name": "loc-provider-target-loc_1797328438687_T3",
      "creationResponse": "e3d3411d-c565-4659-a2bb-3105ce8f085e-attachment.txt",
      "createdAt": 1797328439071,
      "finalRead": {
        "active": false,
        "readAt": 1797328448095,
        "response": "8e3c91f1-ad6e-4358-9e77-7d334ebd59ec-attachment.txt"
      }
    },
    {
      "id": 16614,
      "name": "loc-provider-control-loc_1797328439081_T3",
      "creationResponse": "cc9cc58c-2f48-4a4a-a88b-4afd1b428b90-attachment.txt",
      "createdAt": 1797328439461,
      "finalRead": {
        "active": false,
        "readAt": 1797328448406,
        "response": "bc6ba09b-9ce9-4d9b-9841-f8fea5f49085-attachment.txt"
      }
    },
    {
      "id": 16615,
      "name": "loc-provider-parent-loc_1797328448436_T3",
      "creationResponse": "6f4150d7-63f0-4570-b774-d82e088ca207-attachment.txt",
      "createdAt": 1797328448806,
      "finalRead": {
        "active": false,
        "readAt": 1797328454298,
        "response": "1eb08993-59dc-419c-aa88-7bb5087361b0-attachment.txt"
      }
    },
    {
      "id": 16616,
      "name": "loc-provider-target-loc_1797328448815_T3",
      "creationResponse": "9e9420bc-e6f4-40b6-84b6-0261fbcf1966-attachment.txt",
      "createdAt": 1797328449169,
      "finalRead": {
        "active": false,
        "readAt": 1797328454598,
        "response": "3846ec23-3a40-4029-bd3d-2c44dd9de19a-attachment.txt"
      }
    },
    {
      "id": 16617,
      "name": "loc-provider-control-loc_1797328449178_T3",
      "creationResponse": "e1bf3f9e-e31e-46d1-9ced-fe9a61889152-attachment.txt",
      "createdAt": 1797328449523,
      "finalRead": {
        "active": false,
        "readAt": 1797328454888,
        "response": "6a15f8e1-d557-415b-8107-e5908f419cc8-attachment.txt"
      }
    },
    {
      "id": 16618,
      "name": "loc-provider-parent-loc_1797328454900_T3",
      "creationResponse": "ad7226f6-eecf-4649-aa01-ab6bf2804137-attachment.txt",
      "createdAt": 1797328455310,
      "finalRead": {
        "active": false,
        "readAt": 1797328467557,
        "response": "e7d25158-668a-4ddb-a4d5-b95713270823-attachment.txt"
      }
    },
    {
      "id": 16619,
      "name": "loc-provider-target-loc_1797328455317_T3",
      "creationResponse": "b551938f-9378-44f5-8a8b-41cee4de3eb1-attachment.txt",
      "createdAt": 1797328455650,
      "finalRead": {
        "active": false,
        "readAt": 1797328467847,
        "response": "b2f22d51-c584-4c63-9f58-ec9b22acbfd0-attachment.txt"
      }
    },
    {
      "id": 16620,
      "name": "loc-provider-control-loc_1797328455657_T3",
      "creationResponse": "20334957-d0c8-4afc-ab54-9574be321902-attachment.txt",
      "createdAt": 1797328456057,
      "finalRead": {
        "active": false,
        "readAt": 1797328468157,
        "response": "1172d7a1-b50f-4a5d-838e-66fdea6a71d2-attachment.txt"
      }
    },
    {
      "id": 16621,
      "name": "loc-provider-omitted-loc_1797328457544_T3",
      "creationResponse": "5037ba95-5b98-4d2b-b01f-802e9420019b-attachment.txt",
      "createdAt": 1797328457880,
      "finalRead": {
        "active": false,
        "readAt": 1797328468463,
        "response": "92bb1a88-88d6-498e-9c0f-1f0c989dc78f-attachment.txt"
      }
    },
    {
      "id": 16622,
      "name": "loc-provider-create-loc_1797328458203_T3",
      "creationResponse": "5f0916a8-67eb-4670-9750-f8bc9935502e-attachment.txt",
      "createdAt": 1797328458565,
      "finalRead": {
        "active": false,
        "readAt": 1797328468767,
        "response": "4f07ac31-3507-4a2d-b5d7-97c641de7a95-attachment.txt"
      }
    },
    {
      "id": 16623,
      "name": "loc-provider-create-loc_1797328459308_T3",
      "creationResponse": "f9196d4d-04e0-4362-9125-2869e0c01141-attachment.txt",
      "createdAt": 1797328459771,
      "finalRead": {
        "active": false,
        "readAt": 1797328469075,
        "response": "55cf87b8-67c6-48d2-bdce-b9e05460f535-attachment.txt"
      }
    },
    {
      "id": 16624,
      "name": "loc-provider-create-loc_1797328460541_T3",
      "creationResponse": "7a84fb7e-1253-436d-9d41-94fe265c504d-attachment.txt",
      "createdAt": 1797328460873,
      "finalRead": {
        "active": false,
        "readAt": 1797328469382,
        "response": "8cfa7a91-7687-4a5f-b607-6c30b2637fb3-attachment.txt"
      }
    },
    {
      "id": 16625,
      "name": "loc-provider-parent-loc_1797328469394_T3",
      "creationResponse": "94330bec-51ab-4bef-b300-894a60632916-attachment.txt",
      "createdAt": 1797328469716,
      "finalRead": {
        "active": false,
        "readAt": 1797328490987,
        "response": "ce1de6ac-6013-4142-84d1-c06a2d752795-attachment.txt"
      }
    },
    {
      "id": 16626,
      "name": "loc-provider-target-loc_1797328469721_T3",
      "creationResponse": "7adaca99-2c1b-4a74-bb8e-888f0d326e47-attachment.txt",
      "createdAt": 1797328470056,
      "finalRead": {
        "active": false,
        "readAt": 1797328491266,
        "response": "b8efaaad-911a-4a85-ba3a-52066a82398c-attachment.txt"
      }
    },
    {
      "id": 16627,
      "name": "loc-provider-control-loc_1797328470060_T3",
      "creationResponse": "46d5b28c-b894-48e8-bd92-98a8d0906cbb-attachment.txt",
      "createdAt": 1797328470381,
      "finalRead": {
        "active": false,
        "readAt": 1797328491552,
        "response": "f7d93bfb-1c52-4105-8627-b425297b2c95-attachment.txt"
      }
    },
    {
      "id": 16628,
      "name": "loc-provider-parent-loc_1797328491558_T3",
      "creationResponse": "26fd55f6-719d-4e29-acaf-2cd8813ed7e2-attachment.txt",
      "createdAt": 1797328491884,
      "finalRead": {
        "active": false,
        "readAt": 1797328500189,
        "response": "65d359a0-b585-4342-a67d-1a7ba9aedb64-attachment.txt"
      }
    },
    {
      "id": 16629,
      "name": "loc-provider-target-loc_1797328491886_T3",
      "creationResponse": "c90201a6-5797-4d7f-9705-e7879bab3ecc-attachment.txt",
      "createdAt": 1797328492264,
      "finalRead": {
        "active": false,
        "readAt": 1797328500481,
        "response": "aa43af16-739a-4b76-aec2-58d466170e4d-attachment.txt"
      }
    },
    {
      "id": 16630,
      "name": "loc-provider-control-loc_1797328492267_T3",
      "creationResponse": "86bb3089-f3de-4459-8264-6e0988a6fffc-attachment.txt",
      "createdAt": 1797328492603,
      "finalRead": {
        "active": false,
        "readAt": 1797328500895,
        "response": "255ba13c-573d-4a6b-b440-507a6383fc00-attachment.txt"
      }
    },
    {
      "id": 16631,
      "name": "loc-provider-parent-loc_1797328500902_T3",
      "creationResponse": "a27637a2-2984-45ce-a23f-a8fa3a6abc0b-attachment.txt",
      "createdAt": 1797328501246,
      "finalRead": {
        "active": false,
        "readAt": 1797328512312,
        "response": "9130d866-bc4e-4ced-b292-33ecbc956031-attachment.txt"
      }
    },
    {
      "id": 16632,
      "name": "loc-provider-target-loc_1797328501249_T3",
      "creationResponse": "1b99fb7c-cb3b-48a7-986f-a8d4d5254c72-attachment.txt",
      "createdAt": 1797328501699,
      "finalRead": {
        "active": false,
        "readAt": 1797328512597,
        "response": "667666d3-b915-45f6-ab7f-7bff7d59a928-attachment.txt"
      }
    },
    {
      "id": 16633,
      "name": "loc-provider-control-loc_1797328501701_T3",
      "creationResponse": "c1d15a03-9aaa-4b17-b324-8c8357d6fce0-attachment.txt",
      "createdAt": 1797328502032,
      "finalRead": {
        "active": false,
        "readAt": 1797328512902,
        "response": "368a773b-0a8c-4553-96c0-a5dbc56f3385-attachment.txt"
      }
    },
    {
      "id": 16634,
      "name": "loc-provider-parent-loc_1797328513074_T3",
      "creationResponse": "0507c0d3-4b77-47ee-a886-92505fc29c63-attachment.txt",
      "createdAt": 1797328514078,
      "finalRead": {
        "active": false,
        "readAt": 1797328545336,
        "response": "20425d0a-b097-47dd-834c-7e0dd202a427-attachment.txt"
      }
    },
    {
      "id": 16635,
      "name": "loc-provider-target-loc_1797328514081_T3",
      "creationResponse": "23ef1735-80a8-4328-8e36-c9d5c823c632-attachment.txt",
      "createdAt": 1797328514464,
      "finalRead": {
        "active": false,
        "readAt": 1797328545633,
        "response": "2ceb3979-308c-4ac2-b25e-bc358d92521b-attachment.txt"
      }
    },
    {
      "id": 16636,
      "name": "loc-provider-control-loc_1797328514467_T3",
      "creationResponse": "dc843cd6-fc7c-4423-961f-4e69a1f4af3d-attachment.txt",
      "createdAt": 1797328514801,
      "finalRead": {
        "active": false,
        "readAt": 1797328545857,
        "response": "85fb9b92-7483-41ed-95d5-45bea486f5c6-attachment.txt"
      }
    },
    {
      "id": 16638,
      "name": "loc-provider-parent-loc_1797328546001_T3",
      "creationResponse": "bc5e8df4-b6a6-4415-a1fe-f030cbf68f52-attachment.txt",
      "createdAt": 1797328546466,
      "finalRead": {
        "active": false,
        "readAt": 1797328560045,
        "response": "4142ae76-e1a9-428c-b03c-0947b23e42c3-attachment.txt"
      }
    },
    {
      "id": 16639,
      "name": "loc-provider-target-loc_1797328546470_T3",
      "creationResponse": "9a4cd87f-9eb1-4e8a-88ce-7dafbc6cbd42-attachment.txt",
      "createdAt": 1797328546893,
      "finalRead": {
        "active": false,
        "readAt": 1797328560481,
        "response": "bd9e1b9d-d2d3-4ac9-9516-057fd52de216-attachment.txt"
      }
    },
    {
      "id": 16640,
      "name": "loc-provider-control-loc_1797328546897_T3",
      "creationResponse": "5c196bec-a128-4493-9c48-32d625f22811-attachment.txt",
      "createdAt": 1797328547416,
      "finalRead": {
        "active": false,
        "readAt": 1797328561002,
        "response": "a426ce98-2fc4-44c4-8f04-5a6fcb70e63c-attachment.txt"
      }
    }
  ]
}
```
