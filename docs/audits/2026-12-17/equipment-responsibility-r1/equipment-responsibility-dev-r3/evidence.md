# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-dev-r3",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "13",
    "passed": "2",
    "failed": "11",
    "skipped": "0"
  },
  "results": [
    {
      "name": "columnsAndIndependentUiFilters",
      "status": "FAIL",
      "duration-ms": "11424",
      "started-at": "2026-12-17T13:26:21 EET",
      "finished-at": "2026-12-17T13:26:32 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Відповідальний\").setExact(true))"
    },
    {
      "name": "downloadedExcelContainsBothPeopleInTheirColumns",
      "status": "FAIL",
      "duration-ms": "6875",
      "started-at": "2026-12-17T13:26:55 EET",
      "finished-at": "2026-12-17T13:27:02 EET",
      "message": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"У тимчасовому використанні\""
    },
    {
      "name": "ownerBulkShowsReadOnlyResponsibleAndTemporaryUse",
      "status": "FAIL",
      "duration-ms": "9915",
      "started-at": "2026-12-17T13:27:19 EET",
      "finished-at": "2026-12-17T13:27:28 EET",
      "message": "Unknown canonical permission keys: [equipment-assignment.update, employee.create]"
    },
    {
      "name": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "duration-ms": "12949",
      "started-at": "2026-12-17T13:27:46 EET",
      "finished-at": "2026-12-17T13:27:59 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "serviceCanOpenNewPersonRequestForm",
      "status": "FAIL",
      "duration-ms": "10298",
      "started-at": "2026-12-17T13:28:17 EET",
      "finished-at": "2026-12-17T13:28:27 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "candidatesAndIndependentFilters",
      "status": "FAIL",
      "duration-ms": "63782",
      "started-at": "2026-12-17T13:21:33 EET",
      "finished-at": "2026-12-17T13:22:37 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "concurrentIndependentFieldsDoNotLoseUpdates",
      "status": "PASS",
      "duration-ms": "3725",
      "started-at": "2026-12-17T13:22:58 EET",
      "finished-at": "2026-12-17T13:23:01 EET"
    },
    {
      "name": "locationOwnerCanUseUnmarkedButCannotChangeResponsible",
      "status": "FAIL",
      "duration-ms": "14004",
      "started-at": "2026-12-17T13:23:19 EET",
      "finished-at": "2026-12-17T13:23:33 EET",
      "message": "Unknown canonical permission keys: [equipment-assignment.update, employee.create]"
    },
    {
      "name": "mixedSelectionUpdatesOnlyMarkedAsset",
      "status": "FAIL",
      "duration-ms": "15707",
      "started-at": "2026-12-17T13:23:52 EET",
      "finished-at": "2026-12-17T13:24:08 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "removingServiceClearsOnlyResponsible",
      "status": "FAIL",
      "duration-ms": "6510",
      "started-at": "2026-12-17T13:24:28 EET",
      "finished-at": "2026-12-17T13:24:34 EET",
      "message": "[responsiblePerson on 4222] \nexpected: null\n but was: {\"id\"=489, \"name\"=\"eqqty-7abc270a-remote-person\"}"
    },
    {
      "name": "responsibleLifecyclePreservesTemporaryUse",
      "status": "FAIL",
      "duration-ms": "13617",
      "started-at": "2026-12-17T13:24:50 EET",
      "finished-at": "2026-12-17T13:25:04 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "returnAllowsRelocationAndKeepsResponsible",
      "status": "PASS",
      "duration-ms": "7567",
      "started-at": "2026-12-17T13:25:22 EET",
      "finished-at": "2026-12-17T13:25:29 EET"
    },
    {
      "name": "serviceCannotAssignOrReturnTemporaryUse",
      "status": "FAIL",
      "duration-ms": "10963",
      "started-at": "2026-12-17T13:25:48 EET",
      "finished-at": "2026-12-17T13:25:59 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4229,\"name\":\"eqqty-3ccb18da-transfer\",\"modelId\":2350,\"modelName\":\"eqqty-3ccb18da-transfer\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2527\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":723,\"name\":\"eqqty-3ccb18da\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18428,\"name\":\"eqqty-3ccb18da-target-loc_1797506719809_T1\"},\"route\":null,\"service\":{\"id\":18431,\"name\":\"eqqty-3ccb18da-service-A-loc_1797506721071_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":496,\"name\":\"eqqty-3ccb18da-local-person\"},\"responsiblePerson\":{\"id\":497,\"name\":\"eqqty-3ccb18da-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-3ccb18da description\",\"assignments\":[{\"id\":8165,\"assignee\":{\"id\":496,\"name\":\"eqqty-3ccb18da-local-person\"},\"assignedAt\":\"2026-12-17T11:25:24.795Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-3ccb18da\"}]}"
    },
    {
      "name": "Blocked movement",
      "content": "{\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «EQ-2026-2527» закріплене за користувачем і не може бути переміщене\"]}]}"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4229,\"name\":\"eqqty-3ccb18da-transfer\",\"modelId\":2350,\"modelName\":\"eqqty-3ccb18da-transfer\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2527\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":723,\"name\":\"eqqty-3ccb18da\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18428,\"name\":\"eqqty-3ccb18da-target-loc_1797506719809_T1\"},\"route\":null,\"service\":{\"id\":18431,\"name\":\"eqqty-3ccb18da-service-A-loc_1797506721071_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":497,\"name\":\"eqqty-3ccb18da-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-3ccb18da description\",\"assignments\":[{\"id\":8165,\"assignee\":{\"id\":496,\"name\":\"eqqty-3ccb18da-local-person\"},\"assignedAt\":\"2026-12-17T11:25:24.795Z\",\"returnedAt\":\"2026-12-17T11:25:26.926Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-3ccb18da\"}]}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18395, 18396], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-6d7e55d0, locations=[18391, 18392, 18393, 18394], deleted equipment=[4220, 4219, 4218], retained retired history=[], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4208,\"name\":\"eqqty-0528b7d1-filter-assigned\",\"modelId\":2329,\"modelName\":\"eqqty-0528b7d1-filter-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2506\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":709,\"name\":\"eqqty-0528b7d1\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18336,\"name\":\"eqqty-0528b7d1-target-loc_1797506481655_T1\"},\"route\":null,\"service\":{\"id\":18343,\"name\":\"eqqty-0528b7d1-service-A-loc_1797506488882_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":469,\"name\":\"eqqty-0528b7d1-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-0528b7d1 description\",\"assignments\":[{\"id\":8110,\"assignee\":{\"id\":468,\"name\":\"eqqty-0528b7d1-local-person\"},\"assignedAt\":\"2026-12-17T11:21:49.517Z\",\"returnedAt\":\"2026-12-17T11:22:37.865Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-0528b7d1\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18343, 18344], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-0528b7d1, locations=[18335, 18336, 18337, 18339], deleted equipment=[4209, 4208], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18483, 18484], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-50734dd1, locations=[18479, 18480, 18481, 18482], deleted equipment=[4245, 4244], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4226,\"name\":\"eqqty-feaf0b41-lifecycle\",\"modelId\":2347,\"modelName\":\"eqqty-feaf0b41-lifecycle\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2524\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":721,\"name\":\"eqqty-feaf0b41\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18416,\"name\":\"eqqty-feaf0b41-target-loc_1797506687820_T1\"},\"route\":null,\"service\":{\"id\":18419,\"name\":\"eqqty-feaf0b41-service-A-loc_1797506689081_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":492,\"name\":\"eqqty-feaf0b41-local-person\"},\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-feaf0b41 description\",\"assignments\":[{\"id\":8156,\"assignee\":{\"id\":492,\"name\":\"eqqty-feaf0b41-local-person\"},\"assignedAt\":\"2026-12-17T11:24:53.428Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-feaf0b41\"}]}"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4239,\"name\":\"eqqty-c2ea5dcc-excel\",\"modelId\":2360,\"modelName\":\"eqqty-c2ea5dcc-excel\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2537\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":728,\"name\":\"eqqty-c2ea5dcc\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18462,\"name\":\"eqqty-c2ea5dcc-target-loc_1797506812557_T1\"},\"route\":null,\"service\":{\"id\":18465,\"name\":\"eqqty-c2ea5dcc-service-A-loc_1797506814123_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":506,\"name\":\"eqqty-c2ea5dcc-local-person\"},\"responsiblePerson\":{\"id\":507,\"name\":\"eqqty-c2ea5dcc-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-c2ea5dcc description\",\"assignments\":[{\"id\":8193,\"assignee\":{\"id\":506,\"name\":\"eqqty-c2ea5dcc-local-person\"},\"assignedAt\":\"2026-12-17T11:26:57.823Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-c2ea5dcc\"}]}"
    },
    {
      "name": "TC-EQU-RESP-UI-004 — export button",
      "file": "artifacts/ce1d6147-e569-4a1b-93cc-17fa7e16101b-attachment.png"
    },
    {
      "name": "Downloaded service assets",
      "file": "artifacts/6b5389e6-aa14-4002-b3b8-1f6007b7cdd8-attachment.xlsx"
    },
    {
      "name": "Workbook headers",
      "content": "{Інв. номер=0, Найменування=1, Тип=2, Категорія=3, Серійний номер=4, Локація=5, Відповідальний=6, Статус=7, Стан=8, Комплект=9, Інв. номер комплекту=10, Роль у комплекті=11, Відповідальна особа служби=12}"
    },
    {
      "name": "TC-EQU-RESP-UI-004 - failure",
      "file": "artifacts/60b2e55c-e36d-41c6-8c0a-bca84f8eb25e-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4222,\"name\":\"eqqty-7abc270a-unmark\",\"modelId\":2343,\"modelName\":\"eqqty-7abc270a-unmark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2520\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":719,\"name\":\"eqqty-7abc270a\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18404,\"name\":\"eqqty-7abc270a-target-loc_1797506665392_T1\"},\"route\":null,\"service\":{\"id\":18407,\"name\":\"eqqty-7abc270a-service-A-loc_1797506666965_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":488,\"name\":\"eqqty-7abc270a-local-person\"},\"responsiblePerson\":{\"id\":489,\"name\":\"eqqty-7abc270a-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-7abc270a description\",\"assignments\":[{\"id\":8146,\"assignee\":{\"id\":488,\"name\":\"eqqty-7abc270a-local-person\"},\"assignedAt\":\"2026-12-17T11:24:31.752Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-7abc270a\"}]}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18471, 18472], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-1c69d12c, locations=[18467, 18468, 18469, 18470], deleted equipment=[4240], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18383, 18384], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-d415d1ab, locations=[18379, 18380, 18381, 18382], deleted equipment=[4215, 4214, 4216], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4210,\"name\":\"eqqty-da1115bd-race\",\"modelId\":2331,\"modelName\":\"eqqty-da1115bd-race\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2508\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":713,\"name\":\"eqqty-da1115bd\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18368,\"name\":\"eqqty-da1115bd-target-loc_1797506575671_T1\"},\"route\":null,\"service\":{\"id\":18371,\"name\":\"eqqty-da1115bd-service-A-loc_1797506576905_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":476,\"name\":\"eqqty-da1115bd-local-person\"},\"responsiblePerson\":{\"id\":477,\"name\":\"eqqty-da1115bd-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-da1115bd description\",\"assignments\":[{\"id\":8117,\"assignee\":{\"id\":476,\"name\":\"eqqty-da1115bd-local-person\"},\"assignedAt\":\"2026-12-17T11:23:00.668Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-da1115bd\"}]}"
    },
    {
      "name": "Concurrent HTTP intervals",
      "content": "Attempt[start=474762546794500, end=474762820129100, status=200]\nAttempt[start=474762546784400, end=474762842962000, status=200]"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "TC-EQU-RESP-UI-001 - failure",
      "file": "artifacts/de364a55-98e5-4ba0-8301-4dde155fdaf0-attachment.png"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4208,\"name\":\"eqqty-0528b7d1-filter-assigned\",\"modelId\":2329,\"modelName\":\"eqqty-0528b7d1-filter-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2506\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":709,\"name\":\"eqqty-0528b7d1\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18336,\"name\":\"eqqty-0528b7d1-target-loc_1797506481655_T1\"},\"route\":null,\"service\":{\"id\":18343,\"name\":\"eqqty-0528b7d1-service-A-loc_1797506488882_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":468,\"name\":\"eqqty-0528b7d1-local-person\"},\"responsiblePerson\":{\"id\":469,\"name\":\"eqqty-0528b7d1-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-0528b7d1 description\",\"assignments\":[{\"id\":8110,\"assignee\":{\"id\":468,\"name\":\"eqqty-0528b7d1-local-person\"},\"assignedAt\":\"2026-12-17T11:21:49.517Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-0528b7d1\"}]}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4222,\"name\":\"eqqty-7abc270a-unmark\",\"modelId\":2343,\"modelName\":\"eqqty-7abc270a-unmark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2520\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":719,\"name\":\"eqqty-7abc270a\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18404,\"name\":\"eqqty-7abc270a-target-loc_1797506665392_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":489,\"name\":\"eqqty-7abc270a-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-7abc270a description\",\"assignments\":[{\"id\":8146,\"assignee\":{\"id\":488,\"name\":\"eqqty-7abc270a-local-person\"},\"assignedAt\":\"2026-12-17T11:24:31.752Z\",\"returnedAt\":\"2026-12-17T11:24:35.204Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-7abc270a\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18407, 18408], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-7abc270a, locations=[18403, 18404, 18405, 18406], deleted equipment=[4223, 4222], retained retired history=[], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4234,\"name\":\"eqqty-6b57c4d2-assigned\",\"modelId\":2355,\"modelName\":\"eqqty-6b57c4d2-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2532\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":726,\"name\":\"eqqty-6b57c4d2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18450,\"name\":\"eqqty-6b57c4d2-target-loc_1797506777927_T1\"},\"route\":null,\"service\":{\"id\":18453,\"name\":\"eqqty-6b57c4d2-service-A-loc_1797506779666_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":503,\"name\":\"eqqty-6b57c4d2-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-6b57c4d2 description\",\"assignments\":[{\"id\":8184,\"assignee\":{\"id\":502,\"name\":\"eqqty-6b57c4d2-local-person\"},\"assignedAt\":\"2026-12-17T11:26:25.141Z\",\"returnedAt\":\"2026-12-17T11:26:34.720Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-6b57c4d2\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18453, 18454], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-6b57c4d2, locations=[18449, 18450, 18451, 18452], deleted equipment=[4235, 4234], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18438, 18439], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-79c47431, locations=[18434, 18435, 18436, 18437], deleted equipment=[4231], retained retired history=[], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4210,\"name\":\"eqqty-da1115bd-race\",\"modelId\":2331,\"modelName\":\"eqqty-da1115bd-race\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2508\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":713,\"name\":\"eqqty-da1115bd\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18368,\"name\":\"eqqty-da1115bd-target-loc_1797506575671_T1\"},\"route\":null,\"service\":{\"id\":18371,\"name\":\"eqqty-da1115bd-service-A-loc_1797506576905_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":477,\"name\":\"eqqty-da1115bd-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-da1115bd description\",\"assignments\":[{\"id\":8117,\"assignee\":{\"id\":476,\"name\":\"eqqty-da1115bd-local-person\"},\"assignedAt\":\"2026-12-17T11:23:00.668Z\",\"returnedAt\":\"2026-12-17T11:23:02.070Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-da1115bd\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18371, 18372], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-da1115bd, locations=[18367, 18368, 18369, 18370], deleted equipment=[4211, 4210], retained retired history=[], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4226,\"name\":\"eqqty-feaf0b41-lifecycle\",\"modelId\":2347,\"modelName\":\"eqqty-feaf0b41-lifecycle\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2524\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":721,\"name\":\"eqqty-feaf0b41\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18416,\"name\":\"eqqty-feaf0b41-target-loc_1797506687820_T1\"},\"route\":null,\"service\":{\"id\":18419,\"name\":\"eqqty-feaf0b41-service-A-loc_1797506689081_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-feaf0b41 description\",\"assignments\":[{\"id\":8156,\"assignee\":{\"id\":492,\"name\":\"eqqty-feaf0b41-local-person\"},\"assignedAt\":\"2026-12-17T11:24:53.428Z\",\"returnedAt\":\"2026-12-17T11:25:04.190Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-feaf0b41\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18419, 18420], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-feaf0b41, locations=[18415, 18416, 18417, 18418], deleted equipment=[4227, 4226], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4234,\"name\":\"eqqty-6b57c4d2-assigned\",\"modelId\":2355,\"modelName\":\"eqqty-6b57c4d2-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2532\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":726,\"name\":\"eqqty-6b57c4d2\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18450,\"name\":\"eqqty-6b57c4d2-target-loc_1797506777927_T1\"},\"route\":null,\"service\":{\"id\":18453,\"name\":\"eqqty-6b57c4d2-service-A-loc_1797506779666_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":502,\"name\":\"eqqty-6b57c4d2-local-person\"},\"responsiblePerson\":{\"id\":503,\"name\":\"eqqty-6b57c4d2-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-6b57c4d2 description\",\"assignments\":[{\"id\":8184,\"assignee\":{\"id\":502,\"name\":\"eqqty-6b57c4d2-local-person\"},\"assignedAt\":\"2026-12-17T11:26:25.141Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-6b57c4d2\"}]}"
    },
    {
      "name": "TC-EQU-RESP-UI-003 — assignment columns",
      "file": "artifacts/88d8c6ba-5240-418f-9873-a755da0d16d3-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-003 - failure",
      "file": "artifacts/27be8382-972e-4044-845c-6db0eb04504e-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18499, 18500], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b6eb449a, locations=[18495, 18496, 18497, 18498], deleted equipment=[4248], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-002 - failure",
      "file": "artifacts/526b8d6a-f70f-40e5-84bd-217b625696e2-attachment.png"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18431, 18432], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3ccb18da, locations=[18427, 18428, 18429, 18430], deleted equipment=[4230], retained retired history=[4229], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4239,\"name\":\"eqqty-c2ea5dcc-excel\",\"modelId\":2360,\"modelName\":\"eqqty-c2ea5dcc-excel\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2537\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":728,\"name\":\"eqqty-c2ea5dcc\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18462,\"name\":\"eqqty-c2ea5dcc-target-loc_1797506812557_T1\"},\"route\":null,\"service\":{\"id\":18465,\"name\":\"eqqty-c2ea5dcc-service-A-loc_1797506814123_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":507,\"name\":\"eqqty-c2ea5dcc-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-c2ea5dcc description\",\"assignments\":[{\"id\":8193,\"assignee\":{\"id\":506,\"name\":\"eqqty-c2ea5dcc-local-person\"},\"assignedAt\":\"2026-12-17T11:26:57.823Z\",\"returnedAt\":\"2026-12-17T11:27:04.403Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-c2ea5dcc\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18465, 18466], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-c2ea5dcc, locations=[18461, 18462, 18463, 18464], deleted equipment=[4239], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-005 - failure",
      "file": "artifacts/f745e27c-096c-4b39-87fe-85ea89b56550-attachment.png"
    }
  ]
}
```
