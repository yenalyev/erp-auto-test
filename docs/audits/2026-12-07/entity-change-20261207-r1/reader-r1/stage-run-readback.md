# TCM execution readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 187,
    "name": "AUTO Запити на створення/редагування — dev — entity-change-reader-dev-20261207-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 45,
    "testPlanName": "AUTO TP REQ-ENTITY-CHANGE",
    "startedAt": "2026-12-07T09:27:01.016495",
    "completedAt": "2026-12-07T09:27:01.077359",
    "createdAt": "2026-12-07T09:27:01.016663",
    "items": [
      {
        "id": 17183,
        "testId": "TC-ECR-RES-010",
        "title": "Ресурс: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-010",
        "executedAt": "2026-12-07T11:18:19"
      },
      {
        "id": 17184,
        "testId": "TC-ECR-TM-010",
        "title": "Техкарта: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
        "status": "FAIL",
        "actualResult": "expected: \n  {\"applied\"=null, \"authorName\"=\"Max dfdsfdsfs\", \"base\"={\"groups\"=[], \"input\"=[{\"adjustableAmount\"=false, \"amount\"=10.0f, \"resource\"={\"id\"=17411, \"name\"=\"ecr-98792b4d-r0_1796635167226_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null},\n      {\"adjustableAmount\"=false, \"amount\"=5.0f, \"resource\"={\"id\"=17412, \"name\"=\"ecr-98792b4d-r1_1796635167562_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"name\"=\"ecr-98792b4d-source\", \"output\"=[{\"adjustableAmount\"=false, \"amount\"=1.0f, \"resource\"={\"id\"=17413, \"name\"=\"ecr-98792b4d-r2_1796635167891_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"type\"=\"PRODUCTION\"}, \"canDecide\"=true, \"changedSections\"=[\"name\"], \"conflicts\"=[], \"createdAt\"=\"2026-12-07T09:19:29.933635Z\", \"createdBy\"=\"vector\", \"current\"={\"groups\"=[], \"input\"=[{\"adjustableAmount\"=false, \"amount\"=10.0f, \"resource\"={\"id\"=17411, \"name\"=\"ecr-98792b4d-r0_1796635167226_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null},\n      {\"adjustableAmount\"=false, \"amount\"=5.0f, \"resource\"={\"id\"=17412, \"name\"=\"ecr-98792b4d-r1_1796635167562_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"name\"=\"ecr-98792b4d-source\", \"output\"=[{\"adjustableAmount\"=false, \"amount\"=1.0f, \"resource\"={\"id\"=17413, \"name\"=\"ecr-98792b4d-r2_1796635167891_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"type\"=\"PRODUCTION\"}, \"currentTechMapId\"=6017, \"currentVersion\"=1, \"decidedAt\"=null, \"decidedByName\"=null, \"decisionComment\"=null, \"groupId\"=\"a7f251ca-86f9-4d77-9b25-3bfc93f6bca1\", \"hints\"={\"openRequests\"=[], \"similarTechMaps\"=[]}, \"id\"=50, \"linkedStorages\"=[{\"id\"=15206, \"name\"=\"ecr-98792b4d-production-loc_1796635166311_T1\"}], \"liveGlobalPlans\"=null, \"proposed\"={\"groups\"=[], \"input\"=[{\"adjustableAmount\"=false, \"amount\"=10.0f, \"resource\"={\"id\"=17411, \"name\"=\"ecr-98792b4d-r0_1796635167226_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null},\n      {\"adjustableAmount\"=false, \"amount\"=5.0f, \"resource\"={\"id\"=17412, \"name\"=\"ecr-98792b4d-r1_1796635167562_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"name\"=\"ecr-98792b4d-proposed\", \"output\"=[{\"adjustableAmount\"=false, \"amount\"=1.0f, \"resource\"={\"id\"=17413, \"name\"=\"ecr-98792b4d-r2_1796635167891_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"type\"=\"PRODUCTION\"}, \"reason\"=\"ecr-98792b4d reason\", \"stale\"=false, \"status\"=\"NEW\", \"storage\"={\"id\"=15206, \"name\"=\"ecr-98792b4d-production-loc_1796635166311_T1\"}, \"structural\"=false, \"techMapId\"=6017, \"techMapName\"=\"ecr-98792b4d-source\", \"techMapVersion\"=1, \"type\"=\"UPDATE\"}\n but was: \n  {\"applied\"=null, \"authorName\"=\"Max dfdsfdsfs\", \"base\"={\"groups\"=[], \"input\"=[{\"adjustableAmount\"=false, \"amount\"=10.0f, \"resource\"={\"id\"=17411, \"name\"=\"ecr-98792b4d-r0_1796635167226_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null},\n      {\"adjustableAmount\"=false, \"amount\"=5.0f, \"resource\"={\"id\"=17412, \"name\"=\"ecr-98792b4d-r1_1796635167562_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"name\"=\"ecr-98792b4d-source\", \"output\"=[{\"adjustableAmount\"=false, \"amount\"=1.0f, \"resource\"={\"id\"=17413, \"name\"=\"ecr-98792b4d-r2_1796635167891_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"type\"=\"PRODUCTION\"}, \"canDecide\"=false, \"changedSections\"=[\"name\"], \"conflicts\"=[], \"createdAt\"=\"2026-12-07T09:19:29.933635Z\", \"createdBy\"=\"vector\", \"current\"={\"groups\"=[], \"input\"=[{\"adjustableAmount\"=false, \"amount\"=10.0f, \"resource\"={\"id\"=17411, \"name\"=\"ecr-98792b4d-r0_1796635167226_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null},\n      {\"adjustableAmount\"=false, \"amount\"=5.0f, \"resource\"={\"id\"=17412, \"name\"=\"ecr-98792b4d-r1_1796635167562_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"name\"=\"ecr-98792b4d-source\", \"output\"=[{\"adjustableAmount\"=false, \"amount\"=1.0f, \"resource\"={\"id\"=17413, \"name\"=\"ecr-98792b4d-r2_1796635167891_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"type\"=\"PRODUCTION\"}, \"currentTechMapId\"=6017, \"currentVersion\"=1, \"decidedAt\"=null, \"decidedByName\"=null, \"decisionComment\"=null, \"groupId\"=\"a7f251ca-86f9-4d77-9b25-3bfc93f6bca1\", \"hints\"={\"openRequests\"=[], \"similarTechMaps\"=[]}, \"id\"=50, \"linkedStorages\"=[{\"id\"=15206, \"name\"=\"ecr-98792b4d-production-loc_1796635166311_T1\"}], \"liveGlobalPlans\"=null, \"proposed\"={\"groups\"=[], \"input\"=[{\"adjustableAmount\"=false, \"amount\"=10.0f, \"resource\"={\"id\"=17411, \"name\"=\"ecr-98792b4d-r0_1796635167226_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null},\n      {\"adjustableAmount\"=false, \"amount\"=5.0f, \"resource\"={\"id\"=17412, \"name\"=\"ecr-98792b4d-r1_1796635167562_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"name\"=\"ecr-98792b4d-proposed\", \"output\"=[{\"adjustableAmount\"=false, \"amount\"=1.0f, \"resource\"={\"id\"=17413, \"name\"=\"ecr-98792b4d-r2_1796635167891_T1\", \"unit\"={\"id\"=1, \"name\"=\"штуки\", \"shortName\"=\"шт\"}}, \"weightSpec\"=null}], \"type\"=\"PRODUCTION\"}, \"reason\"=\"ecr-98792b4d reason\", \"stale\"=false, \"status\"=\"NEW\", \"storage\"={\"id\"=15206, \"name\"=\"ecr-98792b4d-production-loc_1796635166311_T1\"}, \"structural\"=false, \"techMapId\"=6017, \"techMapName\"=\"ecr-98792b4d-source\", \"techMapVersion\"=1, \"type\"=\"UPDATE\"}",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-010",
        "executedAt": "2026-12-07T11:19:29"
      }
    ]
  },
  "importResponse": {
    "runId": 187,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-ECR-RES-010",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-010",
      "executionStatus": "FAIL"
    }
  ]
}
```
