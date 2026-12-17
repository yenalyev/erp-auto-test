# equipment-state-dev-r3

Фактичні результати TestNG: {'PASS': 8}.
Configuration failures: 0.

| Class / method | Status | Duration ms |
| --- | --- | --- |
| com.erp.tests.ui.EquipmentStateUiTest.stateLabelsAndFiltersPersist | PASS | 33000 |
| com.erp.tests.ui.EquipmentStateUiTest.transitLocationShowsRouteThenRecipient | PASS | 17697 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.anonymousCannotChangeState | PASS | 18999 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.concurrentKitAndPartRepairStayUniform | PASS | 7899 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.kitRepairRequiresTakingPartOut | PASS | 10990 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | PASS | 10502 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | PASS | 12049 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters | PASS | 9604 |

## Configuration / cleanup

```json
[
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "151",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:10:47 EET",
    "finished": "2026-12-17T17:10:47 EET"
  },
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:10:47 EET",
    "finished": "2026-12-17T17:10:47 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "3185",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:10:47 EET",
    "finished": "2026-12-17T17:10:50 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "14526",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:11:24 EET",
    "finished": "2026-12-17T17:11:38 EET"
  },
  {
    "name": "uiTestTeardown",
    "status": "PASS",
    "duration": "14",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:11:38 EET",
    "finished": "2026-12-17T17:11:38 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:11:38 EET",
    "finished": "2026-12-17T17:11:38 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "110",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:11:38 EET",
    "finished": "2026-12-17T17:11:38 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2682",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:11:38 EET",
    "finished": "2026-12-17T17:11:41 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13266",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:12:00 EET",
    "finished": "2026-12-17T17:12:13 EET"
  },
  {
    "name": "uiTestTeardown",
    "status": "PASS",
    "duration": "7",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:12:13 EET",
    "finished": "2026-12-17T17:12:13 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:12:13 EET",
    "finished": "2026-12-17T17:12:13 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "35",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:12:13 EET",
    "finished": "2026-12-17T17:12:13 EET"
  },
  {
    "name": "globalSetup",
    "status": "PASS",
    "duration": "9800",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:37 EET",
    "finished": "2026-12-17T17:07:47 EET"
  },
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:47 EET",
    "finished": "2026-12-17T17:07:47 EET"
  },
  {
    "name": "setupFunctionalContext",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:47 EET",
    "finished": "2026-12-17T17:07:47 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:47 EET",
    "finished": "2026-12-17T17:07:47 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "14201",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:47 EET",
    "finished": "2026-12-17T17:08:01 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13984",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:08:20 EET",
    "finished": "2026-12-17T17:08:34 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "2",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:08:34 EET",
    "finished": "2026-12-17T17:08:34 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:08:34 EET",
    "finished": "2026-12-17T17:08:34 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2738",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:08:34 EET",
    "finished": "2026-12-17T17:08:37 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "14721",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:08:45 EET",
    "finished": "2026-12-17T17:09:00 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:00 EET",
    "finished": "2026-12-17T17:09:00 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:00 EET",
    "finished": "2026-12-17T17:09:00 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2689",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:00 EET",
    "finished": "2026-12-17T17:09:02 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "16026",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:13 EET",
    "finished": "2026-12-17T17:09:29 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:29 EET",
    "finished": "2026-12-17T17:09:29 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:29 EET",
    "finished": "2026-12-17T17:09:29 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2609",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:29 EET",
    "finished": "2026-12-17T17:09:32 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "11869",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:42 EET",
    "finished": "2026-12-17T17:09:54 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:54 EET",
    "finished": "2026-12-17T17:09:54 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:54 EET",
    "finished": "2026-12-17T17:09:54 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2368",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:54 EET",
    "finished": "2026-12-17T17:09:57 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "12730",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:09 EET",
    "finished": "2026-12-17T17:10:21 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:21 EET",
    "finished": "2026-12-17T17:10:21 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:21 EET",
    "finished": "2026-12-17T17:10:21 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2359",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:21 EET",
    "finished": "2026-12-17T17:10:24 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13186",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:33 EET",
    "finished": "2026-12-17T17:10:47 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:47 EET",
    "finished": "2026-12-17T17:10:47 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:10:47 EET",
    "finished": "2026-12-17T17:10:47 EET"
  },
  {
    "name": "globalTeardown",
    "status": "PASS",
    "duration": "288",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:12:13 EET",
    "finished": "2026-12-17T17:12:14 EET"
  }
]
```
