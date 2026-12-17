# equipment-state-adjacent-r1

Фактичні результати TestNG: {'PASS': 4}.
Configuration failures: 0.

| Class / method | Status | Duration ms |
| --- | --- | --- |
| com.erp.tests.functional.equipment.KitReceiptApiTest.receivesIndependentKitsAndAssignsEveryPart | PASS | 9719 |
| com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest.anonymousRestoreCannotMutate | PASS | 11531 |
| com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest.restorePersistsInBothHistories | PASS | 7811 |
| com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest.restorePersistsInBothHistories | PASS | 7618 |

## Configuration / cleanup

```json
[
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:02:58 EET",
    "finished": "2026-12-17T17:02:58 EET"
  },
  {
    "name": "setupFunctionalContext",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:02:58 EET",
    "finished": "2026-12-17T17:02:58 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "2",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:02:58 EET",
    "finished": "2026-12-17T17:02:58 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "6562",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:02:58 EET",
    "finished": "2026-12-17T17:03:04 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "36122",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:03:14 EET",
    "finished": "2026-12-17T17:03:50 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:03:50 EET",
    "finished": "2026-12-17T17:03:50 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.KitReceiptApiTest",
    "started": "2026-12-17T17:03:50 EET",
    "finished": "2026-12-17T17:03:50 EET"
  },
  {
    "name": "globalSetup",
    "status": "PASS",
    "duration": "18985",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:01:18 EET",
    "finished": "2026-12-17T17:01:37 EET"
  },
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "8",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:01:37 EET",
    "finished": "2026-12-17T17:01:37 EET"
  },
  {
    "name": "setupFunctionalContext",
    "status": "PASS",
    "duration": "21",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:01:37 EET",
    "finished": "2026-12-17T17:01:37 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "3",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:01:37 EET",
    "finished": "2026-12-17T17:01:37 EET"
  },
  {
    "name": "prepareRestore",
    "status": "PASS",
    "duration": "21050",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:01:37 EET",
    "finished": "2026-12-17T17:01:58 EET"
  },
  {
    "name": "cleanupRestore",
    "status": "PASS",
    "duration": "6744",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:10 EET",
    "finished": "2026-12-17T17:02:17 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "9",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:17 EET",
    "finished": "2026-12-17T17:02:17 EET"
  },
  {
    "name": "prepareRestore",
    "status": "PASS",
    "duration": "2544",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:17 EET",
    "finished": "2026-12-17T17:02:19 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:17 EET",
    "finished": "2026-12-17T17:02:17 EET"
  },
  {
    "name": "cleanupRestore",
    "status": "PASS",
    "duration": "9831",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:27 EET",
    "finished": "2026-12-17T17:02:37 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "3",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:37 EET",
    "finished": "2026-12-17T17:02:37 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:37 EET",
    "finished": "2026-12-17T17:02:37 EET"
  },
  {
    "name": "prepareRestore",
    "status": "PASS",
    "duration": "2117",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:37 EET",
    "finished": "2026-12-17T17:02:39 EET"
  },
  {
    "name": "cleanupRestore",
    "status": "PASS",
    "duration": "10789",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:47 EET",
    "finished": "2026-12-17T17:02:58 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "2",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:58 EET",
    "finished": "2026-12-17T17:02:58 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:02:58 EET",
    "finished": "2026-12-17T17:02:58 EET"
  },
  {
    "name": "globalTeardown",
    "status": "PASS",
    "duration": "307",
    "cls": "com.erp.tests.functional.equipment.EquipmentRestoreHistoryApiTest",
    "started": "2026-12-17T17:03:50 EET",
    "finished": "2026-12-17T17:03:50 EET"
  }
]
```
