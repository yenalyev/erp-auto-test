# Verification evidence

```json
[
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Location head role and grants",
    "data": {
      "assignedLocation": {
        "id": 20109,
        "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
        "alias": null,
        "kind": "LOCATION",
        "features": [
          "EQUIPMENT",
          "RELOCATIONS",
          "SERVICE"
        ],
        "milUnitType": null,
        "milUnitNumber": null,
        "relation": "INTERNAL",
        "active": true,
        "identifierNumber": null,
        "accessMode": "FULL_ACCESS",
        "nameForInvoices": null,
        "provider": null,
        "orderHub": null,
        "productionGroup": null,
        "parent": {
          "id": 20106,
          "name": "eqqty-59de1705-target-loc_1797598833409_T1",
          "notes": null
        },
        "items": []
      },
      "grants": [
        {
          "id": 7588,
          "userId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
          "username": "autotest-business-unit-owner-324fe7db0256",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20109,
            "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "eqqty-59de1705-root-loc_1797598832969_T1 › eqqty-59de1705-target-loc_1797598833409_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-18T13:00:49.931327Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ],
      "role": {
        "id": 3,
        "name": "Керівник локації",
        "description": "Повне ведення обліку та виробництва на локації без дій заднім числом, читання довідників, ведення шаблонів комплектів, ресурсів Файти, накладні постачальників на локації-службі",
        "scopeKind": "LOCATION",
        "system": true,
        "permissionKeys": [
          "location.alerts.manage",
          "equipment.service-request.decide",
          "tech-map.read",
          "order.create",
          "non-series.create",
          "disassembly.update",
          "disassembly.delete",
          "supplier-invoice.read",
          "relocation-invoice.create",
          "equipment.service-request.create",
          "production.delete",
          "project-production.create",
          "shift.read",
          "tech-map.create",
          "inventory.processes.view",
          "location.read",
          "plan.distribute",
          "relocation.create",
          "equipment.create",
          "inventory.write-off.manage",
          "project-production-template.read",
          "reconciliation.read",
          "inventory.low-value-write-off.create",
          "incident.delete",
          "disassembly.read",
          "relocation-invoice.update",
          "plan.execution.read",
          "equipment-category.read",
          "plan.read",
          "expense-write-off.update",
          "relocation.delete",
          "project-production.read",
          "production.read",
          "expense-write-off.create",
          "production.batch-selection.manage",
          "relocation.read",
          "measurement-unit.read",
          "inventory.low-value-write-off.delete",
          "location-request.read",
          "production.update",
          "employee.read",
          "inventory.adjust",
          "defect.create",
          "inventory.read",
          "inventory.history.read",
          "inventory.write-off.read",
          "project-production-template.manage",
          "equipment.assign",
          "tech-map.update",
          "employee.manage",
          "disassembly.create",
          "production.create",
          "project-production.update",
          "project-production.delete",
          "resource.read",
          "resource-category.read",
          "relocation.update-in-transit",
          "production-order.read",
          "expense-write-off.read",
          "location.alerts.read",
          "equipment.update",
          "incident.create",
          "non-series.update",
          "defect.read",
          "equipment.responsible.manage",
          "order.read",
          "tech-map.suggest",
          "non-series.delete",
          "shift.manage",
          "order.update",
          "location-request.respond",
          "defect.update",
          "incident.read",
          "supplier-invoice.manage",
          "relocation-invoice.read",
          "production-order.tasks-read",
          "relocation-invoice.delete",
          "tech-map.delete",
          "plan.manage",
          "location-request.create",
          "defect.delete",
          "relocation.reconcile-service",
          "equipment.service.update",
          "resource.suggest",
          "equipment-kit-specification.read",
          "inventory.low-value-write-off.read",
          "inventory.low-value-write-off.update",
          "defect.dispose",
          "equipment-kit-specification.manage",
          "equipment.read",
          "relocation.update",
          "non-series.read",
          "expense-write-off.delete"
        ],
        "permissionCount": 93,
        "holdersCount": 29
      },
      "actorId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
      "physicalEffective": [
        {
          "key": "location.read",
          "module": "Локації",
          "name": "Бачити локацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location.alerts.read",
          "module": "Локації",
          "name": "Сповіщення про залишки: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location.alerts.manage",
          "module": "Локації",
          "name": "Сповіщення про залишки: налаштовувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.view",
          "module": "Локації",
          "name": "Довідник локацій: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.manage",
          "module": "Локації",
          "name": "Довідник локацій: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.unarchive",
          "module": "Локації",
          "name": "Довідник локацій: відновлювати з архіву",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.read",
          "module": "Залишки",
          "name": "Переглядати залишки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.adjust",
          "module": "Залишки",
          "name": "Коригувати кількості",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.status",
          "module": "Залишки",
          "name": "Відкривати та закривати інвентаризацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.processes.view",
          "module": "Залишки",
          "name": "Переглядати сторінку інвенторизацій",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.history.read",
          "module": "Залишки",
          "name": "Історія операцій: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.write-off.read",
          "module": "Залишки",
          "name": "Журнал списань Файти: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.write-off.manage",
          "module": "Залишки",
          "name": "Журнал списань Файти: опрацьовувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.read",
          "module": "Залишки",
          "name": "Списання малоцінних ресурсів: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.create",
          "module": "Залишки",
          "name": "Списувати малоцінні ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.read",
          "module": "Залишки",
          "name": "Списання витрат: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.create",
          "module": "Залишки",
          "name": "Списувати витрати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання витрат",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання витрат",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.read",
          "module": "Облік фактичних надходжень",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.manage",
          "module": "Облік фактичних надходжень",
          "name": "Вести облік",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.tracking.read",
          "module": "Облік фактичних надходжень",
          "name": "Відстежувати переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.write-off-request",
          "module": "Облік фактичних надходжень",
          "name": "Надсилати запити на списання",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.distribution",
          "module": "Облік фактичних надходжень",
          "name": "Розподіляти по ротах",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.appendix-24",
          "module": "Облік фактичних надходжень",
          "name": "Додаток 24",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.estimate-approval",
          "module": "Облік фактичних надходжень",
          "name": "Погодження змін до кошторису",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.isr-requisition",
          "module": "Облік фактичних надходжень",
          "name": "Накладна вимога на ІСР",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.read",
          "module": "Арсенал",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.manage",
          "module": "Арсенал",
          "name": "Адмініструвати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read",
          "module": "Документарний облік",
          "name": "Накладні служби: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.manage",
          "module": "Документарний облік",
          "name": "Накладні служби: вести",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.close",
          "module": "Документарний облік",
          "name": "Закривати та перевідкривати накладні",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read-all",
          "module": "Документарний облік",
          "name": "Усі накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-documents.configure",
          "module": "Документарний облік",
          "name": "Налаштовувати облік постачальників",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.read",
          "module": "Переміщення",
          "name": "Переглядати переміщення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.create",
          "module": "Переміщення",
          "name": "Видавати та отримувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.update",
          "module": "Переміщення",
          "name": "Редагувати та завершувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.update-in-transit",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.edit-in-transit-any-sender",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі з будь-якої локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.backdate",
          "module": "Переміщення",
          "name": "Проводити переміщення заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.delete",
          "module": "Переміщення",
          "name": "Видаляти переміщення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile",
          "module": "Переміщення",
          "name": "Зіставляти надходження з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile-service",
          "module": "Переміщення",
          "name": "Зіставляти надходження служби з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics.view",
          "module": "Переміщення",
          "name": "Логістика: переглядати всі переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.read",
          "module": "Переміщення",
          "name": "Інциденти: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.create",
          "module": "Переміщення",
          "name": "Інциденти: реєструвати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.delete",
          "module": "Переміщення",
          "name": "Інциденти: видаляти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "invoice.read",
          "module": "Переміщення",
          "name": "Накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.read",
          "module": "Переміщення",
          "name": "Генерація накладних: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.create",
          "module": "Переміщення",
          "name": "Генерувати накладні",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.update",
          "module": "Переміщення",
          "name": "Редагувати чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.delete",
          "module": "Переміщення",
          "name": "Видаляти чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.read",
          "module": "Виробництво",
          "name": "Переглядати виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.create",
          "module": "Виробництво",
          "name": "Проводити виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.update",
          "module": "Виробництво",
          "name": "Редагувати виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.delete",
          "module": "Виробництво",
          "name": "Видаляти виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.backdate",
          "module": "Виробництво",
          "name": "Проводити виробництво заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.batch-selection.manage",
          "module": "Виробництво",
          "name": "Налаштовувати вибір партії сировини",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "batch-inspector.read",
          "module": "Виробництво",
          "name": "Інспектор партії",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.read",
          "module": "Розбирання",
          "name": "Переглядати розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.create",
          "module": "Розбирання",
          "name": "Проводити розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.update",
          "module": "Розбирання",
          "name": "Редагувати розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.delete",
          "module": "Розбирання",
          "name": "Видаляти розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.backdate",
          "module": "Розбирання",
          "name": "Проводити розбирання заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.read",
          "module": "Несерійне виробництво",
          "name": "Переглядати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.create",
          "module": "Несерійне виробництво",
          "name": "Створювати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.update",
          "module": "Несерійне виробництво",
          "name": "Редагувати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.delete",
          "module": "Несерійне виробництво",
          "name": "Видаляти несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.backdate",
          "module": "Несерійне виробництво",
          "name": "Змінювати завершене та заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read",
          "module": "Проєктне виробництво",
          "name": "Переглядати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read-own",
          "module": "Проєктне виробництво",
          "name": "Бачити лише власні записи",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.create",
          "module": "Проєктне виробництво",
          "name": "Створювати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.update",
          "module": "Проєктне виробництво",
          "name": "Редагувати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.delete",
          "module": "Проєктне виробництво",
          "name": "Видаляти проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production-template.read",
          "module": "Проєктне виробництво",
          "name": "Шаблони: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production-template.manage",
          "module": "Проєктне виробництво",
          "name": "Шаблони: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.read",
          "module": "Брак",
          "name": "Переглядати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.create",
          "module": "Брак",
          "name": "Реєструвати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.update",
          "module": "Брак",
          "name": "Редагувати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete",
          "module": "Брак",
          "name": "Видаляти брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.dispose",
          "module": "Брак",
          "name": "Списувати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.backdate",
          "module": "Брак",
          "name": "Реєструвати брак заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete-old",
          "module": "Брак",
          "name": "Видаляти старі записи браку",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.read",
          "module": "Майно",
          "name": "Переглядати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.create",
          "module": "Майно",
          "name": "Додавати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.update",
          "module": "Майно",
          "name": "Редагувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.write-off",
          "module": "Майно",
          "name": "Списувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.write-off",
          "module": "Майно",
          "name": "Списувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.update",
          "module": "Майно",
          "name": "Редагувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.manage",
          "module": "Майно",
          "name": "Змінювати службу майна",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.create",
          "module": "Майно",
          "name": "Надсилати запити службам на майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.decide",
          "module": "Майно",
          "name": "Розглядати запити на майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.responsible.manage",
          "module": "Майно",
          "name": "Призначати відповідальних за майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.assign",
          "module": "Майно",
          "name": "Закріплювати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-category.read",
          "module": "Майно",
          "name": "Категорії майна: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.manage",
          "module": "Майно",
          "name": "Категорії майна: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-kit-specification.read",
          "module": "Майно",
          "name": "Шаблони комплектів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-kit-specification.manage",
          "module": "Майно",
          "name": "Шаблони комплектів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.read",
          "module": "Співробітники та зміни",
          "name": "Персонал: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "employee.manage",
          "module": "Співробітники та зміни",
          "name": "Персонал: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "shift.read",
          "module": "Співробітники та зміни",
          "name": "Зміни: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "shift.manage",
          "module": "Співробітники та зміни",
          "name": "Зміни: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: налаштовувати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: складати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.read",
          "module": "Замовлення",
          "name": "Переглядати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.create",
          "module": "Замовлення",
          "name": "Створювати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.update",
          "module": "Замовлення",
          "name": "Редагувати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.manage",
          "module": "Замовлення",
          "name": "Керувати замовленнями",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "parcel.carry",
          "module": "Замовлення",
          "name": "Кур'єр: перевозити посилки",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.read",
          "module": "Запити",
          "name": "Переглядати запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.create",
          "module": "Запити",
          "name": "Створювати запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.respond",
          "module": "Запити",
          "name": "Відповідати на запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.create",
          "module": "Заявки на транспорт",
          "name": "Створювати заявки на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.manage",
          "module": "Заявки на транспорт",
          "name": "Керувати заявками на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.view",
          "module": "Виробничі замовлення",
          "name": "Список виробничих замовлень",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.read",
          "module": "Виробничі замовлення",
          "name": "Переглядати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.tasks-read",
          "module": "Виробничі замовлення",
          "name": "Переглядати завдання локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.create",
          "module": "Виробничі замовлення",
          "name": "Створювати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.update",
          "module": "Виробничі замовлення",
          "name": "Редагувати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.generate",
          "module": "Виробничі замовлення",
          "name": "Генерувати план ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.manage",
          "module": "Виробничі замовлення",
          "name": "Керувати станом ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.delete",
          "module": "Виробничі замовлення",
          "name": "Видаляти ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.allocate",
          "module": "Виробничі замовлення",
          "name": "Розподіляти запити на виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.read",
          "module": "Плани",
          "name": "Плани локації: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.manage",
          "module": "Плани",
          "name": "Плани локації: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.distribute",
          "module": "Плани",
          "name": "Розподіляти план",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.execution.read",
          "module": "Плани",
          "name": "Виконання плану: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.read",
          "module": "Плани",
          "name": "Глобальні плани: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.manage",
          "module": "Плани",
          "name": "Глобальні плани: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.generate",
          "module": "Плани",
          "name": "Глобальні плани: генерувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "crews.read",
          "module": "Екіпажі",
          "name": "Екіпажі та точки вильоту: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.read",
          "module": "Техкарти",
          "name": "Переглядати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.create",
          "module": "Техкарти",
          "name": "Створювати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.update",
          "module": "Техкарти",
          "name": "Редагувати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.delete",
          "module": "Техкарти",
          "name": "Видаляти техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map-attachment.manage",
          "module": "Техкарти",
          "name": "Керувати вкладеннями техкарт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.mode",
          "module": "Техкарти",
          "name": "Змінювати режим техкарт локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.edit-locked",
          "module": "Техкарти",
          "name": "Редагувати техкарти без відкриття редагування",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.suggest",
          "module": "Техкарти",
          "name": "Техкарти: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.read",
          "module": "Довідники",
          "name": "Ресурси: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.manage",
          "module": "Довідники",
          "name": "Ресурси: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.suggest",
          "module": "Довідники",
          "name": "Ресурси: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-category.read",
          "module": "Довідники",
          "name": "Категорії ресурсів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.manage",
          "module": "Довідники",
          "name": "Категорії ресурсів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "measurement-unit.read",
          "module": "Довідники",
          "name": "Одиниці вимірювання: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "measurement-unit.manage",
          "module": "Довідники",
          "name": "Одиниці вимірювання: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.read",
          "module": "Довідники",
          "name": "Ціни: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.manage",
          "module": "Довідники",
          "name": "Ціни: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-viewer.read",
          "module": "Довідники",
          "name": "Відстеження ресурсів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reconciliation.read",
          "module": "Довідники",
          "name": "Ресурси Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "reconciliation.manage",
          "module": "Довідники",
          "name": "Ресурси Файти: зіставляти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.read",
          "module": "Довідники",
          "name": "Словники Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.manage",
          "module": "Довідники",
          "name": "Словники Файти: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика переміщень і плану",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "unit-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика підрозділів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "export.read",
          "module": "Аналітика та звіти",
          "name": "Експорт даних",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reports.read",
          "module": "Аналітика та звіти",
          "name": "Звіти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "web-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Сесії користувачів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "audit.read",
          "module": "Аналітика та звіти",
          "name": "Журнал аудиту",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "dashboard_for_boss.read",
          "module": "Аналітика та звіти",
          "name": "Звіт для Шефа",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.log.read",
          "module": "Сповіщення",
          "name": "Журнал сповіщень",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.read",
          "module": "Сповіщення",
          "name": "Отримувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.manage",
          "module": "Сповіщення",
          "name": "Отримувачі: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.templates.read",
          "module": "Сповіщення",
          "name": "Шаблони: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.read",
          "module": "Сповіщення",
          "name": "Підписки: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.manage",
          "module": "Сповіщення",
          "name": "Підписки: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.read",
          "module": "Користувачі та доступ",
          "name": "Користувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.manage",
          "module": "Користувачі та доступ",
          "name": "Користувачі: створювати та редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "access.manage",
          "module": "Користувачі та доступ",
          "name": "Керувати доступом",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        }
      ],
      "serviceEffective": [
        {
          "key": "location.read",
          "module": "Локації",
          "name": "Бачити локацію",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location.alerts.read",
          "module": "Локації",
          "name": "Сповіщення про залишки: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location.alerts.manage",
          "module": "Локації",
          "name": "Сповіщення про залишки: налаштовувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "locations.view",
          "module": "Локації",
          "name": "Довідник локацій: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.manage",
          "module": "Локації",
          "name": "Довідник локацій: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.unarchive",
          "module": "Локації",
          "name": "Довідник локацій: відновлювати з архіву",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.read",
          "module": "Залишки",
          "name": "Переглядати залишки",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.adjust",
          "module": "Залишки",
          "name": "Коригувати кількості",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.status",
          "module": "Залишки",
          "name": "Відкривати та закривати інвентаризацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.processes.view",
          "module": "Залишки",
          "name": "Переглядати сторінку інвенторизацій",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.history.read",
          "module": "Залишки",
          "name": "Історія операцій: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.write-off.read",
          "module": "Залишки",
          "name": "Журнал списань Файти: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.write-off.manage",
          "module": "Залишки",
          "name": "Журнал списань Файти: опрацьовувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.read",
          "module": "Залишки",
          "name": "Списання малоцінних ресурсів: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.create",
          "module": "Залишки",
          "name": "Списувати малоцінні ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.read",
          "module": "Залишки",
          "name": "Списання витрат: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.create",
          "module": "Залишки",
          "name": "Списувати витрати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання витрат",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання витрат",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "virtual-storage.read",
          "module": "Облік фактичних надходжень",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.manage",
          "module": "Облік фактичних надходжень",
          "name": "Вести облік",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.tracking.read",
          "module": "Облік фактичних надходжень",
          "name": "Відстежувати переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.write-off-request",
          "module": "Облік фактичних надходжень",
          "name": "Надсилати запити на списання",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.distribution",
          "module": "Облік фактичних надходжень",
          "name": "Розподіляти по ротах",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.appendix-24",
          "module": "Облік фактичних надходжень",
          "name": "Додаток 24",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.estimate-approval",
          "module": "Облік фактичних надходжень",
          "name": "Погодження змін до кошторису",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.isr-requisition",
          "module": "Облік фактичних надходжень",
          "name": "Накладна вимога на ІСР",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.read",
          "module": "Арсенал",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.manage",
          "module": "Арсенал",
          "name": "Адмініструвати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read",
          "module": "Документарний облік",
          "name": "Накладні служби: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "supplier-invoice.manage",
          "module": "Документарний облік",
          "name": "Накладні служби: вести",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "supplier-invoice.close",
          "module": "Документарний облік",
          "name": "Закривати та перевідкривати накладні",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read-all",
          "module": "Документарний облік",
          "name": "Усі накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-documents.configure",
          "module": "Документарний облік",
          "name": "Налаштовувати облік постачальників",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.read",
          "module": "Переміщення",
          "name": "Переглядати переміщення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.create",
          "module": "Переміщення",
          "name": "Видавати та отримувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.update",
          "module": "Переміщення",
          "name": "Редагувати та завершувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.update-in-transit",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.edit-in-transit-any-sender",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі з будь-якої локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.backdate",
          "module": "Переміщення",
          "name": "Проводити переміщення заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.delete",
          "module": "Переміщення",
          "name": "Видаляти переміщення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.reconcile",
          "module": "Переміщення",
          "name": "Зіставляти надходження з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile-service",
          "module": "Переміщення",
          "name": "Зіставляти надходження служби з накладними",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "logistics.view",
          "module": "Переміщення",
          "name": "Логістика: переглядати всі переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.read",
          "module": "Переміщення",
          "name": "Інциденти: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "incident.create",
          "module": "Переміщення",
          "name": "Інциденти: реєструвати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "incident.delete",
          "module": "Переміщення",
          "name": "Інциденти: видаляти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "invoice.read",
          "module": "Переміщення",
          "name": "Накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.read",
          "module": "Переміщення",
          "name": "Генерація накладних: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.create",
          "module": "Переміщення",
          "name": "Генерувати накладні",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.update",
          "module": "Переміщення",
          "name": "Редагувати чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.delete",
          "module": "Переміщення",
          "name": "Видаляти чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.read",
          "module": "Виробництво",
          "name": "Переглядати виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.create",
          "module": "Виробництво",
          "name": "Проводити виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.update",
          "module": "Виробництво",
          "name": "Редагувати виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.delete",
          "module": "Виробництво",
          "name": "Видаляти виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.backdate",
          "module": "Виробництво",
          "name": "Проводити виробництво заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.batch-selection.manage",
          "module": "Виробництво",
          "name": "Налаштовувати вибір партії сировини",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "batch-inspector.read",
          "module": "Виробництво",
          "name": "Інспектор партії",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.read",
          "module": "Розбирання",
          "name": "Переглядати розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.create",
          "module": "Розбирання",
          "name": "Проводити розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.update",
          "module": "Розбирання",
          "name": "Редагувати розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.delete",
          "module": "Розбирання",
          "name": "Видаляти розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.backdate",
          "module": "Розбирання",
          "name": "Проводити розбирання заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.read",
          "module": "Несерійне виробництво",
          "name": "Переглядати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.create",
          "module": "Несерійне виробництво",
          "name": "Створювати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.update",
          "module": "Несерійне виробництво",
          "name": "Редагувати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.delete",
          "module": "Несерійне виробництво",
          "name": "Видаляти несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.backdate",
          "module": "Несерійне виробництво",
          "name": "Змінювати завершене та заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read",
          "module": "Проєктне виробництво",
          "name": "Переглядати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.read-own",
          "module": "Проєктне виробництво",
          "name": "Бачити лише власні записи",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.create",
          "module": "Проєктне виробництво",
          "name": "Створювати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.update",
          "module": "Проєктне виробництво",
          "name": "Редагувати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.delete",
          "module": "Проєктне виробництво",
          "name": "Видаляти проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production-template.read",
          "module": "Проєктне виробництво",
          "name": "Шаблони: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production-template.manage",
          "module": "Проєктне виробництво",
          "name": "Шаблони: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.read",
          "module": "Брак",
          "name": "Переглядати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.create",
          "module": "Брак",
          "name": "Реєструвати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.update",
          "module": "Брак",
          "name": "Редагувати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.delete",
          "module": "Брак",
          "name": "Видаляти брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.dispose",
          "module": "Брак",
          "name": "Списувати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.backdate",
          "module": "Брак",
          "name": "Реєструвати брак заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete-old",
          "module": "Брак",
          "name": "Видаляти старі записи браку",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.read",
          "module": "Майно",
          "name": "Переглядати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.create",
          "module": "Майно",
          "name": "Додавати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.update",
          "module": "Майно",
          "name": "Редагувати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.write-off",
          "module": "Майно",
          "name": "Списувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.write-off",
          "module": "Майно",
          "name": "Списувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.update",
          "module": "Майно",
          "name": "Редагувати майно служби",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.service.manage",
          "module": "Майно",
          "name": "Змінювати службу майна",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.create",
          "module": "Майно",
          "name": "Надсилати запити службам на майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.service-request.decide",
          "module": "Майно",
          "name": "Розглядати запити на майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.responsible.manage",
          "module": "Майно",
          "name": "Призначати відповідальних за майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.assign",
          "module": "Майно",
          "name": "Закріплювати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.read",
          "module": "Майно",
          "name": "Категорії майна: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.manage",
          "module": "Майно",
          "name": "Категорії майна: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-kit-specification.read",
          "module": "Майно",
          "name": "Шаблони комплектів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-kit-specification.manage",
          "module": "Майно",
          "name": "Шаблони комплектів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.read",
          "module": "Співробітники та зміни",
          "name": "Персонал: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.manage",
          "module": "Співробітники та зміни",
          "name": "Персонал: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "shift.read",
          "module": "Співробітники та зміни",
          "name": "Зміни: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "shift.manage",
          "module": "Співробітники та зміни",
          "name": "Зміни: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "planning-shift.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: налаштовувати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: складати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.read",
          "module": "Замовлення",
          "name": "Переглядати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.create",
          "module": "Замовлення",
          "name": "Створювати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.update",
          "module": "Замовлення",
          "name": "Редагувати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.manage",
          "module": "Замовлення",
          "name": "Керувати замовленнями",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "parcel.carry",
          "module": "Замовлення",
          "name": "Кур'єр: перевозити посилки",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.read",
          "module": "Запити",
          "name": "Переглядати запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location-request.create",
          "module": "Запити",
          "name": "Створювати запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location-request.respond",
          "module": "Запити",
          "name": "Відповідати на запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "logistics-request.create",
          "module": "Заявки на транспорт",
          "name": "Створювати заявки на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.manage",
          "module": "Заявки на транспорт",
          "name": "Керувати заявками на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.view",
          "module": "Виробничі замовлення",
          "name": "Список виробничих замовлень",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.read",
          "module": "Виробничі замовлення",
          "name": "Переглядати ВЗ",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production-order.tasks-read",
          "module": "Виробничі замовлення",
          "name": "Переглядати завдання локації",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production-order.create",
          "module": "Виробничі замовлення",
          "name": "Створювати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.update",
          "module": "Виробничі замовлення",
          "name": "Редагувати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.generate",
          "module": "Виробничі замовлення",
          "name": "Генерувати план ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.manage",
          "module": "Виробничі замовлення",
          "name": "Керувати станом ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.delete",
          "module": "Виробничі замовлення",
          "name": "Видаляти ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.allocate",
          "module": "Виробничі замовлення",
          "name": "Розподіляти запити на виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.read",
          "module": "Плани",
          "name": "Плани локації: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.manage",
          "module": "Плани",
          "name": "Плани локації: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.distribute",
          "module": "Плани",
          "name": "Розподіляти план",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.execution.read",
          "module": "Плани",
          "name": "Виконання плану: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "global-plan.read",
          "module": "Плани",
          "name": "Глобальні плани: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.manage",
          "module": "Плани",
          "name": "Глобальні плани: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.generate",
          "module": "Плани",
          "name": "Глобальні плани: генерувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "crews.read",
          "module": "Екіпажі",
          "name": "Екіпажі та точки вильоту: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.read",
          "module": "Техкарти",
          "name": "Переглядати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.create",
          "module": "Техкарти",
          "name": "Створювати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.update",
          "module": "Техкарти",
          "name": "Редагувати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.delete",
          "module": "Техкарти",
          "name": "Видаляти техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map-attachment.manage",
          "module": "Техкарти",
          "name": "Керувати вкладеннями техкарт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.mode",
          "module": "Техкарти",
          "name": "Змінювати режим техкарт локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.edit-locked",
          "module": "Техкарти",
          "name": "Редагувати техкарти без відкриття редагування",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.suggest",
          "module": "Техкарти",
          "name": "Техкарти: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource.read",
          "module": "Довідники",
          "name": "Ресурси: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource.manage",
          "module": "Довідники",
          "name": "Ресурси: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.suggest",
          "module": "Довідники",
          "name": "Ресурси: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.read",
          "module": "Довідники",
          "name": "Категорії ресурсів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.manage",
          "module": "Довідники",
          "name": "Категорії ресурсів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "measurement-unit.read",
          "module": "Довідники",
          "name": "Одиниці вимірювання: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "measurement-unit.manage",
          "module": "Довідники",
          "name": "Одиниці вимірювання: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.read",
          "module": "Довідники",
          "name": "Ціни: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.manage",
          "module": "Довідники",
          "name": "Ціни: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-viewer.read",
          "module": "Довідники",
          "name": "Відстеження ресурсів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reconciliation.read",
          "module": "Довідники",
          "name": "Ресурси Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7588,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20109,
                "name": "eqqty-59de1705-service-A-loc_1797598835033_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "reconciliation.manage",
          "module": "Довідники",
          "name": "Ресурси Файти: зіставляти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.read",
          "module": "Довідники",
          "name": "Словники Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.manage",
          "module": "Довідники",
          "name": "Словники Файти: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика переміщень і плану",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "unit-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика підрозділів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "export.read",
          "module": "Аналітика та звіти",
          "name": "Експорт даних",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reports.read",
          "module": "Аналітика та звіти",
          "name": "Звіти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "web-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Сесії користувачів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "audit.read",
          "module": "Аналітика та звіти",
          "name": "Журнал аудиту",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "dashboard_for_boss.read",
          "module": "Аналітика та звіти",
          "name": "Звіт для Шефа",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.log.read",
          "module": "Сповіщення",
          "name": "Журнал сповіщень",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.read",
          "module": "Сповіщення",
          "name": "Отримувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.manage",
          "module": "Сповіщення",
          "name": "Отримувачі: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.templates.read",
          "module": "Сповіщення",
          "name": "Шаблони: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.read",
          "module": "Сповіщення",
          "name": "Підписки: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.manage",
          "module": "Сповіщення",
          "name": "Підписки: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.read",
          "module": "Користувачі та доступ",
          "name": "Користувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.manage",
          "module": "Користувачі та доступ",
          "name": "Користувачі: створювати та редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "access.manage",
          "module": "Користувачі та доступ",
          "name": "Керувати доступом",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        }
      ]
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20106,
      "actorId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20110,
      "actorId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20109,
      "actorId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
      "effective": {
        "equipment.read": true,
        "equipment.update": true
      },
      "expectedGranted": true
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20106,
      "actorId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20107,
      "actorId": "2a10c325-59bf-4dc1-a68b-f323cbff9b20",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
    "evidence": "Location head role and grants",
    "data": {
      "assignedLocation": {
        "id": 20103,
        "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
        "alias": null,
        "kind": "LOCATION",
        "features": [
          "EQUIPMENT",
          "RELOCATIONS",
          "SERVICE"
        ],
        "milUnitType": null,
        "milUnitNumber": null,
        "relation": "INTERNAL",
        "active": true,
        "identifierNumber": null,
        "accessMode": "FULL_ACCESS",
        "nameForInvoices": null,
        "provider": null,
        "orderHub": null,
        "productionGroup": null,
        "parent": {
          "id": 20100,
          "name": "eqqty-6f747eeb-target-loc_1797598764866_T1",
          "notes": null
        },
        "items": []
      },
      "grants": [
        {
          "id": 7587,
          "userId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
          "username": "autotest-business-unit-owner-6f4e6668c420",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20103,
            "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "eqqty-6f747eeb-root-loc_1797598752669_T1 › eqqty-6f747eeb-target-loc_1797598764866_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-18T12:59:44.825634Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ],
      "role": {
        "id": 3,
        "name": "Керівник локації",
        "description": "Повне ведення обліку та виробництва на локації без дій заднім числом, читання довідників, ведення шаблонів комплектів, ресурсів Файти, накладні постачальників на локації-службі",
        "scopeKind": "LOCATION",
        "system": true,
        "permissionKeys": [
          "location.alerts.manage",
          "equipment.service-request.decide",
          "tech-map.read",
          "order.create",
          "non-series.create",
          "disassembly.update",
          "disassembly.delete",
          "supplier-invoice.read",
          "relocation-invoice.create",
          "equipment.service-request.create",
          "production.delete",
          "project-production.create",
          "shift.read",
          "tech-map.create",
          "inventory.processes.view",
          "location.read",
          "plan.distribute",
          "relocation.create",
          "equipment.create",
          "inventory.write-off.manage",
          "project-production-template.read",
          "reconciliation.read",
          "inventory.low-value-write-off.create",
          "incident.delete",
          "disassembly.read",
          "relocation-invoice.update",
          "plan.execution.read",
          "equipment-category.read",
          "plan.read",
          "expense-write-off.update",
          "relocation.delete",
          "project-production.read",
          "production.read",
          "expense-write-off.create",
          "production.batch-selection.manage",
          "relocation.read",
          "measurement-unit.read",
          "inventory.low-value-write-off.delete",
          "location-request.read",
          "production.update",
          "employee.read",
          "inventory.adjust",
          "defect.create",
          "inventory.read",
          "inventory.history.read",
          "inventory.write-off.read",
          "project-production-template.manage",
          "equipment.assign",
          "tech-map.update",
          "employee.manage",
          "disassembly.create",
          "production.create",
          "project-production.update",
          "project-production.delete",
          "resource.read",
          "resource-category.read",
          "relocation.update-in-transit",
          "production-order.read",
          "expense-write-off.read",
          "location.alerts.read",
          "equipment.update",
          "incident.create",
          "non-series.update",
          "defect.read",
          "equipment.responsible.manage",
          "order.read",
          "tech-map.suggest",
          "non-series.delete",
          "shift.manage",
          "order.update",
          "location-request.respond",
          "defect.update",
          "incident.read",
          "supplier-invoice.manage",
          "relocation-invoice.read",
          "production-order.tasks-read",
          "relocation-invoice.delete",
          "tech-map.delete",
          "plan.manage",
          "location-request.create",
          "defect.delete",
          "relocation.reconcile-service",
          "equipment.service.update",
          "resource.suggest",
          "equipment-kit-specification.read",
          "inventory.low-value-write-off.read",
          "inventory.low-value-write-off.update",
          "defect.dispose",
          "equipment-kit-specification.manage",
          "equipment.read",
          "relocation.update",
          "non-series.read",
          "expense-write-off.delete"
        ],
        "permissionCount": 93,
        "holdersCount": 29
      },
      "actorId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
      "physicalEffective": [
        {
          "key": "location.read",
          "module": "Локації",
          "name": "Бачити локацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location.alerts.read",
          "module": "Локації",
          "name": "Сповіщення про залишки: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location.alerts.manage",
          "module": "Локації",
          "name": "Сповіщення про залишки: налаштовувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.view",
          "module": "Локації",
          "name": "Довідник локацій: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.manage",
          "module": "Локації",
          "name": "Довідник локацій: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.unarchive",
          "module": "Локації",
          "name": "Довідник локацій: відновлювати з архіву",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.read",
          "module": "Залишки",
          "name": "Переглядати залишки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.adjust",
          "module": "Залишки",
          "name": "Коригувати кількості",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.status",
          "module": "Залишки",
          "name": "Відкривати та закривати інвентаризацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.processes.view",
          "module": "Залишки",
          "name": "Переглядати сторінку інвенторизацій",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.history.read",
          "module": "Залишки",
          "name": "Історія операцій: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.write-off.read",
          "module": "Залишки",
          "name": "Журнал списань Файти: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.write-off.manage",
          "module": "Залишки",
          "name": "Журнал списань Файти: опрацьовувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.read",
          "module": "Залишки",
          "name": "Списання малоцінних ресурсів: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.create",
          "module": "Залишки",
          "name": "Списувати малоцінні ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.read",
          "module": "Залишки",
          "name": "Списання витрат: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.create",
          "module": "Залишки",
          "name": "Списувати витрати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання витрат",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання витрат",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.read",
          "module": "Облік фактичних надходжень",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.manage",
          "module": "Облік фактичних надходжень",
          "name": "Вести облік",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.tracking.read",
          "module": "Облік фактичних надходжень",
          "name": "Відстежувати переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.write-off-request",
          "module": "Облік фактичних надходжень",
          "name": "Надсилати запити на списання",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.distribution",
          "module": "Облік фактичних надходжень",
          "name": "Розподіляти по ротах",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.appendix-24",
          "module": "Облік фактичних надходжень",
          "name": "Додаток 24",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.estimate-approval",
          "module": "Облік фактичних надходжень",
          "name": "Погодження змін до кошторису",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.isr-requisition",
          "module": "Облік фактичних надходжень",
          "name": "Накладна вимога на ІСР",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.read",
          "module": "Арсенал",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.manage",
          "module": "Арсенал",
          "name": "Адмініструвати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read",
          "module": "Документарний облік",
          "name": "Накладні служби: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.manage",
          "module": "Документарний облік",
          "name": "Накладні служби: вести",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.close",
          "module": "Документарний облік",
          "name": "Закривати та перевідкривати накладні",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read-all",
          "module": "Документарний облік",
          "name": "Усі накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-documents.configure",
          "module": "Документарний облік",
          "name": "Налаштовувати облік постачальників",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.read",
          "module": "Переміщення",
          "name": "Переглядати переміщення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.create",
          "module": "Переміщення",
          "name": "Видавати та отримувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.update",
          "module": "Переміщення",
          "name": "Редагувати та завершувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.update-in-transit",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.edit-in-transit-any-sender",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі з будь-якої локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.backdate",
          "module": "Переміщення",
          "name": "Проводити переміщення заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.delete",
          "module": "Переміщення",
          "name": "Видаляти переміщення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile",
          "module": "Переміщення",
          "name": "Зіставляти надходження з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile-service",
          "module": "Переміщення",
          "name": "Зіставляти надходження служби з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics.view",
          "module": "Переміщення",
          "name": "Логістика: переглядати всі переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.read",
          "module": "Переміщення",
          "name": "Інциденти: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.create",
          "module": "Переміщення",
          "name": "Інциденти: реєструвати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.delete",
          "module": "Переміщення",
          "name": "Інциденти: видаляти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "invoice.read",
          "module": "Переміщення",
          "name": "Накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.read",
          "module": "Переміщення",
          "name": "Генерація накладних: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.create",
          "module": "Переміщення",
          "name": "Генерувати накладні",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.update",
          "module": "Переміщення",
          "name": "Редагувати чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.delete",
          "module": "Переміщення",
          "name": "Видаляти чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.read",
          "module": "Виробництво",
          "name": "Переглядати виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.create",
          "module": "Виробництво",
          "name": "Проводити виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.update",
          "module": "Виробництво",
          "name": "Редагувати виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.delete",
          "module": "Виробництво",
          "name": "Видаляти виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.backdate",
          "module": "Виробництво",
          "name": "Проводити виробництво заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.batch-selection.manage",
          "module": "Виробництво",
          "name": "Налаштовувати вибір партії сировини",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "batch-inspector.read",
          "module": "Виробництво",
          "name": "Інспектор партії",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.read",
          "module": "Розбирання",
          "name": "Переглядати розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.create",
          "module": "Розбирання",
          "name": "Проводити розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.update",
          "module": "Розбирання",
          "name": "Редагувати розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.delete",
          "module": "Розбирання",
          "name": "Видаляти розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.backdate",
          "module": "Розбирання",
          "name": "Проводити розбирання заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.read",
          "module": "Несерійне виробництво",
          "name": "Переглядати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.create",
          "module": "Несерійне виробництво",
          "name": "Створювати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.update",
          "module": "Несерійне виробництво",
          "name": "Редагувати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.delete",
          "module": "Несерійне виробництво",
          "name": "Видаляти несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.backdate",
          "module": "Несерійне виробництво",
          "name": "Змінювати завершене та заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read",
          "module": "Проєктне виробництво",
          "name": "Переглядати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read-own",
          "module": "Проєктне виробництво",
          "name": "Бачити лише власні записи",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.create",
          "module": "Проєктне виробництво",
          "name": "Створювати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.update",
          "module": "Проєктне виробництво",
          "name": "Редагувати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.delete",
          "module": "Проєктне виробництво",
          "name": "Видаляти проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production-template.read",
          "module": "Проєктне виробництво",
          "name": "Шаблони: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production-template.manage",
          "module": "Проєктне виробництво",
          "name": "Шаблони: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.read",
          "module": "Брак",
          "name": "Переглядати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.create",
          "module": "Брак",
          "name": "Реєструвати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.update",
          "module": "Брак",
          "name": "Редагувати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete",
          "module": "Брак",
          "name": "Видаляти брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.dispose",
          "module": "Брак",
          "name": "Списувати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.backdate",
          "module": "Брак",
          "name": "Реєструвати брак заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete-old",
          "module": "Брак",
          "name": "Видаляти старі записи браку",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.read",
          "module": "Майно",
          "name": "Переглядати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.create",
          "module": "Майно",
          "name": "Додавати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.update",
          "module": "Майно",
          "name": "Редагувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.write-off",
          "module": "Майно",
          "name": "Списувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.write-off",
          "module": "Майно",
          "name": "Списувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.update",
          "module": "Майно",
          "name": "Редагувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.manage",
          "module": "Майно",
          "name": "Змінювати службу майна",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.create",
          "module": "Майно",
          "name": "Надсилати запити службам на майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.decide",
          "module": "Майно",
          "name": "Розглядати запити на майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.responsible.manage",
          "module": "Майно",
          "name": "Призначати відповідальних за майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.assign",
          "module": "Майно",
          "name": "Закріплювати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-category.read",
          "module": "Майно",
          "name": "Категорії майна: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.manage",
          "module": "Майно",
          "name": "Категорії майна: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-kit-specification.read",
          "module": "Майно",
          "name": "Шаблони комплектів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-kit-specification.manage",
          "module": "Майно",
          "name": "Шаблони комплектів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.read",
          "module": "Співробітники та зміни",
          "name": "Персонал: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "employee.manage",
          "module": "Співробітники та зміни",
          "name": "Персонал: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "shift.read",
          "module": "Співробітники та зміни",
          "name": "Зміни: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "shift.manage",
          "module": "Співробітники та зміни",
          "name": "Зміни: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: налаштовувати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: складати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.read",
          "module": "Замовлення",
          "name": "Переглядати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.create",
          "module": "Замовлення",
          "name": "Створювати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.update",
          "module": "Замовлення",
          "name": "Редагувати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.manage",
          "module": "Замовлення",
          "name": "Керувати замовленнями",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "parcel.carry",
          "module": "Замовлення",
          "name": "Кур'єр: перевозити посилки",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.read",
          "module": "Запити",
          "name": "Переглядати запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.create",
          "module": "Запити",
          "name": "Створювати запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.respond",
          "module": "Запити",
          "name": "Відповідати на запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.create",
          "module": "Заявки на транспорт",
          "name": "Створювати заявки на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.manage",
          "module": "Заявки на транспорт",
          "name": "Керувати заявками на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.view",
          "module": "Виробничі замовлення",
          "name": "Список виробничих замовлень",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.read",
          "module": "Виробничі замовлення",
          "name": "Переглядати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.tasks-read",
          "module": "Виробничі замовлення",
          "name": "Переглядати завдання локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.create",
          "module": "Виробничі замовлення",
          "name": "Створювати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.update",
          "module": "Виробничі замовлення",
          "name": "Редагувати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.generate",
          "module": "Виробничі замовлення",
          "name": "Генерувати план ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.manage",
          "module": "Виробничі замовлення",
          "name": "Керувати станом ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.delete",
          "module": "Виробничі замовлення",
          "name": "Видаляти ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.allocate",
          "module": "Виробничі замовлення",
          "name": "Розподіляти запити на виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.read",
          "module": "Плани",
          "name": "Плани локації: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.manage",
          "module": "Плани",
          "name": "Плани локації: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.distribute",
          "module": "Плани",
          "name": "Розподіляти план",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.execution.read",
          "module": "Плани",
          "name": "Виконання плану: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.read",
          "module": "Плани",
          "name": "Глобальні плани: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.manage",
          "module": "Плани",
          "name": "Глобальні плани: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.generate",
          "module": "Плани",
          "name": "Глобальні плани: генерувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "crews.read",
          "module": "Екіпажі",
          "name": "Екіпажі та точки вильоту: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.read",
          "module": "Техкарти",
          "name": "Переглядати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.create",
          "module": "Техкарти",
          "name": "Створювати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.update",
          "module": "Техкарти",
          "name": "Редагувати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.delete",
          "module": "Техкарти",
          "name": "Видаляти техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map-attachment.manage",
          "module": "Техкарти",
          "name": "Керувати вкладеннями техкарт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.mode",
          "module": "Техкарти",
          "name": "Змінювати режим техкарт локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.edit-locked",
          "module": "Техкарти",
          "name": "Редагувати техкарти без відкриття редагування",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.suggest",
          "module": "Техкарти",
          "name": "Техкарти: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.read",
          "module": "Довідники",
          "name": "Ресурси: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.manage",
          "module": "Довідники",
          "name": "Ресурси: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.suggest",
          "module": "Довідники",
          "name": "Ресурси: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-category.read",
          "module": "Довідники",
          "name": "Категорії ресурсів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.manage",
          "module": "Довідники",
          "name": "Категорії ресурсів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "measurement-unit.read",
          "module": "Довідники",
          "name": "Одиниці вимірювання: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "measurement-unit.manage",
          "module": "Довідники",
          "name": "Одиниці вимірювання: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.read",
          "module": "Довідники",
          "name": "Ціни: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.manage",
          "module": "Довідники",
          "name": "Ціни: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-viewer.read",
          "module": "Довідники",
          "name": "Відстеження ресурсів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reconciliation.read",
          "module": "Довідники",
          "name": "Ресурси Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "reconciliation.manage",
          "module": "Довідники",
          "name": "Ресурси Файти: зіставляти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.read",
          "module": "Довідники",
          "name": "Словники Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.manage",
          "module": "Довідники",
          "name": "Словники Файти: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика переміщень і плану",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "unit-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика підрозділів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "export.read",
          "module": "Аналітика та звіти",
          "name": "Експорт даних",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reports.read",
          "module": "Аналітика та звіти",
          "name": "Звіти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "web-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Сесії користувачів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "audit.read",
          "module": "Аналітика та звіти",
          "name": "Журнал аудиту",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "dashboard_for_boss.read",
          "module": "Аналітика та звіти",
          "name": "Звіт для Шефа",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.log.read",
          "module": "Сповіщення",
          "name": "Журнал сповіщень",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.read",
          "module": "Сповіщення",
          "name": "Отримувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.manage",
          "module": "Сповіщення",
          "name": "Отримувачі: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.templates.read",
          "module": "Сповіщення",
          "name": "Шаблони: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.read",
          "module": "Сповіщення",
          "name": "Підписки: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.manage",
          "module": "Сповіщення",
          "name": "Підписки: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.read",
          "module": "Користувачі та доступ",
          "name": "Користувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.manage",
          "module": "Користувачі та доступ",
          "name": "Користувачі: створювати та редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "access.manage",
          "module": "Користувачі та доступ",
          "name": "Керувати доступом",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        }
      ],
      "serviceEffective": [
        {
          "key": "location.read",
          "module": "Локації",
          "name": "Бачити локацію",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location.alerts.read",
          "module": "Локації",
          "name": "Сповіщення про залишки: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location.alerts.manage",
          "module": "Локації",
          "name": "Сповіщення про залишки: налаштовувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "locations.view",
          "module": "Локації",
          "name": "Довідник локацій: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.manage",
          "module": "Локації",
          "name": "Довідник локацій: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.unarchive",
          "module": "Локації",
          "name": "Довідник локацій: відновлювати з архіву",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.read",
          "module": "Залишки",
          "name": "Переглядати залишки",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.adjust",
          "module": "Залишки",
          "name": "Коригувати кількості",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.status",
          "module": "Залишки",
          "name": "Відкривати та закривати інвентаризацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.processes.view",
          "module": "Залишки",
          "name": "Переглядати сторінку інвенторизацій",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.history.read",
          "module": "Залишки",
          "name": "Історія операцій: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.write-off.read",
          "module": "Залишки",
          "name": "Журнал списань Файти: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.write-off.manage",
          "module": "Залишки",
          "name": "Журнал списань Файти: опрацьовувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.read",
          "module": "Залишки",
          "name": "Списання малоцінних ресурсів: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.create",
          "module": "Залишки",
          "name": "Списувати малоцінні ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.read",
          "module": "Залишки",
          "name": "Списання витрат: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.create",
          "module": "Залишки",
          "name": "Списувати витрати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання витрат",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання витрат",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "virtual-storage.read",
          "module": "Облік фактичних надходжень",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.manage",
          "module": "Облік фактичних надходжень",
          "name": "Вести облік",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.tracking.read",
          "module": "Облік фактичних надходжень",
          "name": "Відстежувати переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.write-off-request",
          "module": "Облік фактичних надходжень",
          "name": "Надсилати запити на списання",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.distribution",
          "module": "Облік фактичних надходжень",
          "name": "Розподіляти по ротах",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.appendix-24",
          "module": "Облік фактичних надходжень",
          "name": "Додаток 24",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.estimate-approval",
          "module": "Облік фактичних надходжень",
          "name": "Погодження змін до кошторису",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.isr-requisition",
          "module": "Облік фактичних надходжень",
          "name": "Накладна вимога на ІСР",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.read",
          "module": "Арсенал",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.manage",
          "module": "Арсенал",
          "name": "Адмініструвати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read",
          "module": "Документарний облік",
          "name": "Накладні служби: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "supplier-invoice.manage",
          "module": "Документарний облік",
          "name": "Накладні служби: вести",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "supplier-invoice.close",
          "module": "Документарний облік",
          "name": "Закривати та перевідкривати накладні",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read-all",
          "module": "Документарний облік",
          "name": "Усі накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-documents.configure",
          "module": "Документарний облік",
          "name": "Налаштовувати облік постачальників",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.read",
          "module": "Переміщення",
          "name": "Переглядати переміщення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.create",
          "module": "Переміщення",
          "name": "Видавати та отримувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.update",
          "module": "Переміщення",
          "name": "Редагувати та завершувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.update-in-transit",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.edit-in-transit-any-sender",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі з будь-якої локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.backdate",
          "module": "Переміщення",
          "name": "Проводити переміщення заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.delete",
          "module": "Переміщення",
          "name": "Видаляти переміщення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.reconcile",
          "module": "Переміщення",
          "name": "Зіставляти надходження з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile-service",
          "module": "Переміщення",
          "name": "Зіставляти надходження служби з накладними",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "logistics.view",
          "module": "Переміщення",
          "name": "Логістика: переглядати всі переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.read",
          "module": "Переміщення",
          "name": "Інциденти: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "incident.create",
          "module": "Переміщення",
          "name": "Інциденти: реєструвати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "incident.delete",
          "module": "Переміщення",
          "name": "Інциденти: видаляти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "invoice.read",
          "module": "Переміщення",
          "name": "Накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.read",
          "module": "Переміщення",
          "name": "Генерація накладних: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.create",
          "module": "Переміщення",
          "name": "Генерувати накладні",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.update",
          "module": "Переміщення",
          "name": "Редагувати чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.delete",
          "module": "Переміщення",
          "name": "Видаляти чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.read",
          "module": "Виробництво",
          "name": "Переглядати виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.create",
          "module": "Виробництво",
          "name": "Проводити виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.update",
          "module": "Виробництво",
          "name": "Редагувати виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.delete",
          "module": "Виробництво",
          "name": "Видаляти виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.backdate",
          "module": "Виробництво",
          "name": "Проводити виробництво заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.batch-selection.manage",
          "module": "Виробництво",
          "name": "Налаштовувати вибір партії сировини",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "batch-inspector.read",
          "module": "Виробництво",
          "name": "Інспектор партії",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.read",
          "module": "Розбирання",
          "name": "Переглядати розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.create",
          "module": "Розбирання",
          "name": "Проводити розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.update",
          "module": "Розбирання",
          "name": "Редагувати розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.delete",
          "module": "Розбирання",
          "name": "Видаляти розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.backdate",
          "module": "Розбирання",
          "name": "Проводити розбирання заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.read",
          "module": "Несерійне виробництво",
          "name": "Переглядати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.create",
          "module": "Несерійне виробництво",
          "name": "Створювати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.update",
          "module": "Несерійне виробництво",
          "name": "Редагувати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.delete",
          "module": "Несерійне виробництво",
          "name": "Видаляти несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.backdate",
          "module": "Несерійне виробництво",
          "name": "Змінювати завершене та заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read",
          "module": "Проєктне виробництво",
          "name": "Переглядати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.read-own",
          "module": "Проєктне виробництво",
          "name": "Бачити лише власні записи",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.create",
          "module": "Проєктне виробництво",
          "name": "Створювати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.update",
          "module": "Проєктне виробництво",
          "name": "Редагувати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.delete",
          "module": "Проєктне виробництво",
          "name": "Видаляти проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production-template.read",
          "module": "Проєктне виробництво",
          "name": "Шаблони: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production-template.manage",
          "module": "Проєктне виробництво",
          "name": "Шаблони: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.read",
          "module": "Брак",
          "name": "Переглядати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.create",
          "module": "Брак",
          "name": "Реєструвати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.update",
          "module": "Брак",
          "name": "Редагувати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.delete",
          "module": "Брак",
          "name": "Видаляти брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.dispose",
          "module": "Брак",
          "name": "Списувати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.backdate",
          "module": "Брак",
          "name": "Реєструвати брак заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete-old",
          "module": "Брак",
          "name": "Видаляти старі записи браку",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.read",
          "module": "Майно",
          "name": "Переглядати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.create",
          "module": "Майно",
          "name": "Додавати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.update",
          "module": "Майно",
          "name": "Редагувати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.write-off",
          "module": "Майно",
          "name": "Списувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.write-off",
          "module": "Майно",
          "name": "Списувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.update",
          "module": "Майно",
          "name": "Редагувати майно служби",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.service.manage",
          "module": "Майно",
          "name": "Змінювати службу майна",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.create",
          "module": "Майно",
          "name": "Надсилати запити службам на майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.service-request.decide",
          "module": "Майно",
          "name": "Розглядати запити на майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.responsible.manage",
          "module": "Майно",
          "name": "Призначати відповідальних за майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.assign",
          "module": "Майно",
          "name": "Закріплювати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.read",
          "module": "Майно",
          "name": "Категорії майна: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.manage",
          "module": "Майно",
          "name": "Категорії майна: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-kit-specification.read",
          "module": "Майно",
          "name": "Шаблони комплектів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-kit-specification.manage",
          "module": "Майно",
          "name": "Шаблони комплектів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.read",
          "module": "Співробітники та зміни",
          "name": "Персонал: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.manage",
          "module": "Співробітники та зміни",
          "name": "Персонал: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "shift.read",
          "module": "Співробітники та зміни",
          "name": "Зміни: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "shift.manage",
          "module": "Співробітники та зміни",
          "name": "Зміни: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "planning-shift.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: налаштовувати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: складати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.read",
          "module": "Замовлення",
          "name": "Переглядати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.create",
          "module": "Замовлення",
          "name": "Створювати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.update",
          "module": "Замовлення",
          "name": "Редагувати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.manage",
          "module": "Замовлення",
          "name": "Керувати замовленнями",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "parcel.carry",
          "module": "Замовлення",
          "name": "Кур'єр: перевозити посилки",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.read",
          "module": "Запити",
          "name": "Переглядати запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location-request.create",
          "module": "Запити",
          "name": "Створювати запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location-request.respond",
          "module": "Запити",
          "name": "Відповідати на запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "logistics-request.create",
          "module": "Заявки на транспорт",
          "name": "Створювати заявки на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.manage",
          "module": "Заявки на транспорт",
          "name": "Керувати заявками на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.view",
          "module": "Виробничі замовлення",
          "name": "Список виробничих замовлень",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.read",
          "module": "Виробничі замовлення",
          "name": "Переглядати ВЗ",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production-order.tasks-read",
          "module": "Виробничі замовлення",
          "name": "Переглядати завдання локації",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production-order.create",
          "module": "Виробничі замовлення",
          "name": "Створювати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.update",
          "module": "Виробничі замовлення",
          "name": "Редагувати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.generate",
          "module": "Виробничі замовлення",
          "name": "Генерувати план ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.manage",
          "module": "Виробничі замовлення",
          "name": "Керувати станом ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.delete",
          "module": "Виробничі замовлення",
          "name": "Видаляти ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.allocate",
          "module": "Виробничі замовлення",
          "name": "Розподіляти запити на виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.read",
          "module": "Плани",
          "name": "Плани локації: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.manage",
          "module": "Плани",
          "name": "Плани локації: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.distribute",
          "module": "Плани",
          "name": "Розподіляти план",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.execution.read",
          "module": "Плани",
          "name": "Виконання плану: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "global-plan.read",
          "module": "Плани",
          "name": "Глобальні плани: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.manage",
          "module": "Плани",
          "name": "Глобальні плани: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.generate",
          "module": "Плани",
          "name": "Глобальні плани: генерувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "crews.read",
          "module": "Екіпажі",
          "name": "Екіпажі та точки вильоту: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.read",
          "module": "Техкарти",
          "name": "Переглядати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.create",
          "module": "Техкарти",
          "name": "Створювати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.update",
          "module": "Техкарти",
          "name": "Редагувати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.delete",
          "module": "Техкарти",
          "name": "Видаляти техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map-attachment.manage",
          "module": "Техкарти",
          "name": "Керувати вкладеннями техкарт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.mode",
          "module": "Техкарти",
          "name": "Змінювати режим техкарт локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.edit-locked",
          "module": "Техкарти",
          "name": "Редагувати техкарти без відкриття редагування",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.suggest",
          "module": "Техкарти",
          "name": "Техкарти: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource.read",
          "module": "Довідники",
          "name": "Ресурси: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource.manage",
          "module": "Довідники",
          "name": "Ресурси: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.suggest",
          "module": "Довідники",
          "name": "Ресурси: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.read",
          "module": "Довідники",
          "name": "Категорії ресурсів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.manage",
          "module": "Довідники",
          "name": "Категорії ресурсів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "measurement-unit.read",
          "module": "Довідники",
          "name": "Одиниці вимірювання: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "measurement-unit.manage",
          "module": "Довідники",
          "name": "Одиниці вимірювання: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.read",
          "module": "Довідники",
          "name": "Ціни: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.manage",
          "module": "Довідники",
          "name": "Ціни: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-viewer.read",
          "module": "Довідники",
          "name": "Відстеження ресурсів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reconciliation.read",
          "module": "Довідники",
          "name": "Ресурси Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7587,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20103,
                "name": "eqqty-6f747eeb-service-A-loc_1797598766499_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "reconciliation.manage",
          "module": "Довідники",
          "name": "Ресурси Файти: зіставляти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.read",
          "module": "Довідники",
          "name": "Словники Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.manage",
          "module": "Довідники",
          "name": "Словники Файти: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика переміщень і плану",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "unit-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика підрозділів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "export.read",
          "module": "Аналітика та звіти",
          "name": "Експорт даних",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reports.read",
          "module": "Аналітика та звіти",
          "name": "Звіти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "web-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Сесії користувачів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "audit.read",
          "module": "Аналітика та звіти",
          "name": "Журнал аудиту",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "dashboard_for_boss.read",
          "module": "Аналітика та звіти",
          "name": "Звіт для Шефа",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.log.read",
          "module": "Сповіщення",
          "name": "Журнал сповіщень",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.read",
          "module": "Сповіщення",
          "name": "Отримувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.manage",
          "module": "Сповіщення",
          "name": "Отримувачі: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.templates.read",
          "module": "Сповіщення",
          "name": "Шаблони: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.read",
          "module": "Сповіщення",
          "name": "Підписки: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.manage",
          "module": "Сповіщення",
          "name": "Підписки: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.read",
          "module": "Користувачі та доступ",
          "name": "Користувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.manage",
          "module": "Користувачі та доступ",
          "name": "Користувачі: створювати та редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "access.manage",
          "module": "Користувачі та доступ",
          "name": "Керувати доступом",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        }
      ]
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20100,
      "actorId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20104,
      "actorId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20103,
      "actorId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
      "effective": {
        "equipment.read": true,
        "equipment.update": true
      },
      "expectedGranted": true
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20100,
      "actorId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-category-routes-20261218-r1",
    "test": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
    "evidence": "Role prerequisites",
    "data": {
      "locationId": 20101,
      "actorId": "a0bdb793-5c3c-4ffb-b4e4-fbf697ed824e",
      "effective": {
        "equipment.update": false
      },
      "expectedGranted": false
    }
  },
  {
    "run": "service-head-direct-category-20261218-r2",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Location head role and grants",
    "data": {
      "grants": [
        {
          "id": 7589,
          "userId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
          "username": "autotest-business-unit-owner-30297ad1017e",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20115,
            "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "eqqty-9eb8a049-root-loc_1797599092252_T1 › eqqty-9eb8a049-target-loc_1797599104770_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-18T13:05:24.541413Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ],
      "assignedLocation": {
        "id": 20115,
        "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
        "alias": null,
        "kind": "LOCATION",
        "features": [
          "EQUIPMENT",
          "RELOCATIONS",
          "SERVICE"
        ],
        "milUnitType": null,
        "milUnitNumber": null,
        "relation": "INTERNAL",
        "active": true,
        "identifierNumber": null,
        "accessMode": "FULL_ACCESS",
        "nameForInvoices": null,
        "provider": null,
        "orderHub": null,
        "productionGroup": null,
        "parent": {
          "id": 20112,
          "name": "eqqty-9eb8a049-target-loc_1797599104770_T1",
          "notes": null
        },
        "items": []
      },
      "serviceEffective": [
        {
          "key": "location.read",
          "module": "Локації",
          "name": "Бачити локацію",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location.alerts.read",
          "module": "Локації",
          "name": "Сповіщення про залишки: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location.alerts.manage",
          "module": "Локації",
          "name": "Сповіщення про залишки: налаштовувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "locations.view",
          "module": "Локації",
          "name": "Довідник локацій: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.manage",
          "module": "Локації",
          "name": "Довідник локацій: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.unarchive",
          "module": "Локації",
          "name": "Довідник локацій: відновлювати з архіву",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.read",
          "module": "Залишки",
          "name": "Переглядати залишки",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.adjust",
          "module": "Залишки",
          "name": "Коригувати кількості",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.status",
          "module": "Залишки",
          "name": "Відкривати та закривати інвентаризацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.processes.view",
          "module": "Залишки",
          "name": "Переглядати сторінку інвенторизацій",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.history.read",
          "module": "Залишки",
          "name": "Історія операцій: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.write-off.read",
          "module": "Залишки",
          "name": "Журнал списань Файти: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.write-off.manage",
          "module": "Залишки",
          "name": "Журнал списань Файти: опрацьовувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.read",
          "module": "Залишки",
          "name": "Списання малоцінних ресурсів: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.create",
          "module": "Залишки",
          "name": "Списувати малоцінні ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "inventory.low-value-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.read",
          "module": "Залишки",
          "name": "Списання витрат: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.create",
          "module": "Залишки",
          "name": "Списувати витрати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання витрат",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "expense-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання витрат",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "virtual-storage.read",
          "module": "Облік фактичних надходжень",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.manage",
          "module": "Облік фактичних надходжень",
          "name": "Вести облік",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.tracking.read",
          "module": "Облік фактичних надходжень",
          "name": "Відстежувати переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.write-off-request",
          "module": "Облік фактичних надходжень",
          "name": "Надсилати запити на списання",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.distribution",
          "module": "Облік фактичних надходжень",
          "name": "Розподіляти по ротах",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.appendix-24",
          "module": "Облік фактичних надходжень",
          "name": "Додаток 24",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.estimate-approval",
          "module": "Облік фактичних надходжень",
          "name": "Погодження змін до кошторису",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.isr-requisition",
          "module": "Облік фактичних надходжень",
          "name": "Накладна вимога на ІСР",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.read",
          "module": "Арсенал",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.manage",
          "module": "Арсенал",
          "name": "Адмініструвати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read",
          "module": "Документарний облік",
          "name": "Накладні служби: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "supplier-invoice.manage",
          "module": "Документарний облік",
          "name": "Накладні служби: вести",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "supplier-invoice.close",
          "module": "Документарний облік",
          "name": "Закривати та перевідкривати накладні",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read-all",
          "module": "Документарний облік",
          "name": "Усі накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-documents.configure",
          "module": "Документарний облік",
          "name": "Налаштовувати облік постачальників",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.read",
          "module": "Переміщення",
          "name": "Переглядати переміщення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.create",
          "module": "Переміщення",
          "name": "Видавати та отримувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.update",
          "module": "Переміщення",
          "name": "Редагувати та завершувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.update-in-transit",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.edit-in-transit-any-sender",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі з будь-якої локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.backdate",
          "module": "Переміщення",
          "name": "Проводити переміщення заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.delete",
          "module": "Переміщення",
          "name": "Видаляти переміщення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation.reconcile",
          "module": "Переміщення",
          "name": "Зіставляти надходження з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile-service",
          "module": "Переміщення",
          "name": "Зіставляти надходження служби з накладними",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "logistics.view",
          "module": "Переміщення",
          "name": "Логістика: переглядати всі переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.read",
          "module": "Переміщення",
          "name": "Інциденти: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "incident.create",
          "module": "Переміщення",
          "name": "Інциденти: реєструвати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "incident.delete",
          "module": "Переміщення",
          "name": "Інциденти: видаляти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "invoice.read",
          "module": "Переміщення",
          "name": "Накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.read",
          "module": "Переміщення",
          "name": "Генерація накладних: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.create",
          "module": "Переміщення",
          "name": "Генерувати накладні",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.update",
          "module": "Переміщення",
          "name": "Редагувати чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "relocation-invoice.delete",
          "module": "Переміщення",
          "name": "Видаляти чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.read",
          "module": "Виробництво",
          "name": "Переглядати виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.create",
          "module": "Виробництво",
          "name": "Проводити виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.update",
          "module": "Виробництво",
          "name": "Редагувати виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.delete",
          "module": "Виробництво",
          "name": "Видаляти виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production.backdate",
          "module": "Виробництво",
          "name": "Проводити виробництво заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.batch-selection.manage",
          "module": "Виробництво",
          "name": "Налаштовувати вибір партії сировини",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "batch-inspector.read",
          "module": "Виробництво",
          "name": "Інспектор партії",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.read",
          "module": "Розбирання",
          "name": "Переглядати розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.create",
          "module": "Розбирання",
          "name": "Проводити розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.update",
          "module": "Розбирання",
          "name": "Редагувати розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.delete",
          "module": "Розбирання",
          "name": "Видаляти розбирання",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "disassembly.backdate",
          "module": "Розбирання",
          "name": "Проводити розбирання заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.read",
          "module": "Несерійне виробництво",
          "name": "Переглядати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.create",
          "module": "Несерійне виробництво",
          "name": "Створювати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.update",
          "module": "Несерійне виробництво",
          "name": "Редагувати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.delete",
          "module": "Несерійне виробництво",
          "name": "Видаляти несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "non-series.backdate",
          "module": "Несерійне виробництво",
          "name": "Змінювати завершене та заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read",
          "module": "Проєктне виробництво",
          "name": "Переглядати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.read-own",
          "module": "Проєктне виробництво",
          "name": "Бачити лише власні записи",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.create",
          "module": "Проєктне виробництво",
          "name": "Створювати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.update",
          "module": "Проєктне виробництво",
          "name": "Редагувати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production.delete",
          "module": "Проєктне виробництво",
          "name": "Видаляти проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production-template.read",
          "module": "Проєктне виробництво",
          "name": "Шаблони: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "project-production-template.manage",
          "module": "Проєктне виробництво",
          "name": "Шаблони: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.read",
          "module": "Брак",
          "name": "Переглядати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.create",
          "module": "Брак",
          "name": "Реєструвати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.update",
          "module": "Брак",
          "name": "Редагувати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.delete",
          "module": "Брак",
          "name": "Видаляти брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.dispose",
          "module": "Брак",
          "name": "Списувати брак",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "defect.backdate",
          "module": "Брак",
          "name": "Реєструвати брак заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete-old",
          "module": "Брак",
          "name": "Видаляти старі записи браку",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.read",
          "module": "Майно",
          "name": "Переглядати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.create",
          "module": "Майно",
          "name": "Додавати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.update",
          "module": "Майно",
          "name": "Редагувати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.write-off",
          "module": "Майно",
          "name": "Списувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.write-off",
          "module": "Майно",
          "name": "Списувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.update",
          "module": "Майно",
          "name": "Редагувати майно служби",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.service.manage",
          "module": "Майно",
          "name": "Змінювати службу майна",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.create",
          "module": "Майно",
          "name": "Надсилати запити службам на майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.service-request.decide",
          "module": "Майно",
          "name": "Розглядати запити на майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.responsible.manage",
          "module": "Майно",
          "name": "Призначати відповідальних за майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment.assign",
          "module": "Майно",
          "name": "Закріплювати майно",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.read",
          "module": "Майно",
          "name": "Категорії майна: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.manage",
          "module": "Майно",
          "name": "Категорії майна: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-kit-specification.read",
          "module": "Майно",
          "name": "Шаблони комплектів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-kit-specification.manage",
          "module": "Майно",
          "name": "Шаблони комплектів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.read",
          "module": "Співробітники та зміни",
          "name": "Персонал: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.manage",
          "module": "Співробітники та зміни",
          "name": "Персонал: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "shift.read",
          "module": "Співробітники та зміни",
          "name": "Зміни: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "shift.manage",
          "module": "Співробітники та зміни",
          "name": "Зміни: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "planning-shift.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: налаштовувати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: складати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.read",
          "module": "Замовлення",
          "name": "Переглядати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.create",
          "module": "Замовлення",
          "name": "Створювати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.update",
          "module": "Замовлення",
          "name": "Редагувати замовлення",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "order.manage",
          "module": "Замовлення",
          "name": "Керувати замовленнями",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "parcel.carry",
          "module": "Замовлення",
          "name": "Кур'єр: перевозити посилки",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.read",
          "module": "Запити",
          "name": "Переглядати запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location-request.create",
          "module": "Запити",
          "name": "Створювати запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "location-request.respond",
          "module": "Запити",
          "name": "Відповідати на запити",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "logistics-request.create",
          "module": "Заявки на транспорт",
          "name": "Створювати заявки на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.manage",
          "module": "Заявки на транспорт",
          "name": "Керувати заявками на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.view",
          "module": "Виробничі замовлення",
          "name": "Список виробничих замовлень",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.read",
          "module": "Виробничі замовлення",
          "name": "Переглядати ВЗ",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production-order.tasks-read",
          "module": "Виробничі замовлення",
          "name": "Переглядати завдання локації",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "production-order.create",
          "module": "Виробничі замовлення",
          "name": "Створювати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.update",
          "module": "Виробничі замовлення",
          "name": "Редагувати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.generate",
          "module": "Виробничі замовлення",
          "name": "Генерувати план ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.manage",
          "module": "Виробничі замовлення",
          "name": "Керувати станом ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.delete",
          "module": "Виробничі замовлення",
          "name": "Видаляти ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.allocate",
          "module": "Виробничі замовлення",
          "name": "Розподіляти запити на виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.read",
          "module": "Плани",
          "name": "Плани локації: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.manage",
          "module": "Плани",
          "name": "Плани локації: редагувати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.distribute",
          "module": "Плани",
          "name": "Розподіляти план",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "plan.execution.read",
          "module": "Плани",
          "name": "Виконання плану: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "global-plan.read",
          "module": "Плани",
          "name": "Глобальні плани: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.manage",
          "module": "Плани",
          "name": "Глобальні плани: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.generate",
          "module": "Плани",
          "name": "Глобальні плани: генерувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "crews.read",
          "module": "Екіпажі",
          "name": "Екіпажі та точки вильоту: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.read",
          "module": "Техкарти",
          "name": "Переглядати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.create",
          "module": "Техкарти",
          "name": "Створювати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.update",
          "module": "Техкарти",
          "name": "Редагувати техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map.delete",
          "module": "Техкарти",
          "name": "Видаляти техкарти",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "tech-map-attachment.manage",
          "module": "Техкарти",
          "name": "Керувати вкладеннями техкарт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.mode",
          "module": "Техкарти",
          "name": "Змінювати режим техкарт локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.edit-locked",
          "module": "Техкарти",
          "name": "Редагувати техкарти без відкриття редагування",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.suggest",
          "module": "Техкарти",
          "name": "Техкарти: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource.read",
          "module": "Довідники",
          "name": "Ресурси: переглядати",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource.manage",
          "module": "Довідники",
          "name": "Ресурси: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.suggest",
          "module": "Довідники",
          "name": "Ресурси: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.read",
          "module": "Довідники",
          "name": "Категорії ресурсів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.manage",
          "module": "Довідники",
          "name": "Категорії ресурсів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "measurement-unit.read",
          "module": "Довідники",
          "name": "Одиниці вимірювання: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "measurement-unit.manage",
          "module": "Довідники",
          "name": "Одиниці вимірювання: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.read",
          "module": "Довідники",
          "name": "Ціни: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.manage",
          "module": "Довідники",
          "name": "Ціни: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-viewer.read",
          "module": "Довідники",
          "name": "Відстеження ресурсів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reconciliation.read",
          "module": "Довідники",
          "name": "Ресурси Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "reconciliation.manage",
          "module": "Довідники",
          "name": "Ресурси Файти: зіставляти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.read",
          "module": "Довідники",
          "name": "Словники Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.manage",
          "module": "Довідники",
          "name": "Словники Файти: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика переміщень і плану",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "unit-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика підрозділів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "export.read",
          "module": "Аналітика та звіти",
          "name": "Експорт даних",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reports.read",
          "module": "Аналітика та звіти",
          "name": "Звіти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "web-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Сесії користувачів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "audit.read",
          "module": "Аналітика та звіти",
          "name": "Журнал аудиту",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "dashboard_for_boss.read",
          "module": "Аналітика та звіти",
          "name": "Звіт для Шефа",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.log.read",
          "module": "Сповіщення",
          "name": "Журнал сповіщень",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.read",
          "module": "Сповіщення",
          "name": "Отримувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.manage",
          "module": "Сповіщення",
          "name": "Отримувачі: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.templates.read",
          "module": "Сповіщення",
          "name": "Шаблони: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.read",
          "module": "Сповіщення",
          "name": "Підписки: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.manage",
          "module": "Сповіщення",
          "name": "Підписки: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.read",
          "module": "Користувачі та доступ",
          "name": "Користувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.manage",
          "module": "Користувачі та доступ",
          "name": "Користувачі: створювати та редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "access.manage",
          "module": "Користувачі та доступ",
          "name": "Керувати доступом",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        }
      ],
      "physicalEffective": [
        {
          "key": "location.read",
          "module": "Локації",
          "name": "Бачити локацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location.alerts.read",
          "module": "Локації",
          "name": "Сповіщення про залишки: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location.alerts.manage",
          "module": "Локації",
          "name": "Сповіщення про залишки: налаштовувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.view",
          "module": "Локації",
          "name": "Довідник локацій: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.manage",
          "module": "Локації",
          "name": "Довідник локацій: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "locations.unarchive",
          "module": "Локації",
          "name": "Довідник локацій: відновлювати з архіву",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.read",
          "module": "Залишки",
          "name": "Переглядати залишки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.adjust",
          "module": "Залишки",
          "name": "Коригувати кількості",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.status",
          "module": "Залишки",
          "name": "Відкривати та закривати інвентаризацію",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.processes.view",
          "module": "Залишки",
          "name": "Переглядати сторінку інвенторизацій",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.history.read",
          "module": "Залишки",
          "name": "Історія операцій: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.write-off.read",
          "module": "Залишки",
          "name": "Журнал списань Файти: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.write-off.manage",
          "module": "Залишки",
          "name": "Журнал списань Файти: опрацьовувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.read",
          "module": "Залишки",
          "name": "Списання малоцінних ресурсів: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.create",
          "module": "Залишки",
          "name": "Списувати малоцінні ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "inventory.low-value-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання малоцінних ресурсів",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.read",
          "module": "Залишки",
          "name": "Списання витрат: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.create",
          "module": "Залишки",
          "name": "Списувати витрати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.update",
          "module": "Залишки",
          "name": "Редагувати списання витрат",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "expense-write-off.delete",
          "module": "Залишки",
          "name": "Видаляти списання витрат",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.read",
          "module": "Облік фактичних надходжень",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.manage",
          "module": "Облік фактичних надходжень",
          "name": "Вести облік",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.tracking.read",
          "module": "Облік фактичних надходжень",
          "name": "Відстежувати переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.write-off-request",
          "module": "Облік фактичних надходжень",
          "name": "Надсилати запити на списання",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.distribution",
          "module": "Облік фактичних надходжень",
          "name": "Розподіляти по ротах",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.appendix-24",
          "module": "Облік фактичних надходжень",
          "name": "Додаток 24",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.estimate-approval",
          "module": "Облік фактичних надходжень",
          "name": "Погодження змін до кошторису",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "virtual-storage.isr-requisition",
          "module": "Облік фактичних надходжень",
          "name": "Накладна вимога на ІСР",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.read",
          "module": "Арсенал",
          "name": "Переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "arsenal.manage",
          "module": "Арсенал",
          "name": "Адмініструвати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read",
          "module": "Документарний облік",
          "name": "Накладні служби: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.manage",
          "module": "Документарний облік",
          "name": "Накладні служби: вести",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.close",
          "module": "Документарний облік",
          "name": "Закривати та перевідкривати накладні",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-invoice.read-all",
          "module": "Документарний облік",
          "name": "Усі накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "supplier-documents.configure",
          "module": "Документарний облік",
          "name": "Налаштовувати облік постачальників",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.read",
          "module": "Переміщення",
          "name": "Переглядати переміщення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.create",
          "module": "Переміщення",
          "name": "Видавати та отримувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.update",
          "module": "Переміщення",
          "name": "Редагувати та завершувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.update-in-transit",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.edit-in-transit-any-sender",
          "module": "Переміщення",
          "name": "Редагувати переміщення в дорозі з будь-якої локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.backdate",
          "module": "Переміщення",
          "name": "Проводити переміщення заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.delete",
          "module": "Переміщення",
          "name": "Видаляти переміщення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile",
          "module": "Переміщення",
          "name": "Зіставляти надходження з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation.reconcile-service",
          "module": "Переміщення",
          "name": "Зіставляти надходження служби з накладними",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics.view",
          "module": "Переміщення",
          "name": "Логістика: переглядати всі переміщення",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.read",
          "module": "Переміщення",
          "name": "Інциденти: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.create",
          "module": "Переміщення",
          "name": "Інциденти: реєструвати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "incident.delete",
          "module": "Переміщення",
          "name": "Інциденти: видаляти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "invoice.read",
          "module": "Переміщення",
          "name": "Накладні: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.read",
          "module": "Переміщення",
          "name": "Генерація накладних: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.create",
          "module": "Переміщення",
          "name": "Генерувати накладні",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.update",
          "module": "Переміщення",
          "name": "Редагувати чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "relocation-invoice.delete",
          "module": "Переміщення",
          "name": "Видаляти чернетки накладних",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.read",
          "module": "Виробництво",
          "name": "Переглядати виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.create",
          "module": "Виробництво",
          "name": "Проводити виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.update",
          "module": "Виробництво",
          "name": "Редагувати виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.delete",
          "module": "Виробництво",
          "name": "Видаляти виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.backdate",
          "module": "Виробництво",
          "name": "Проводити виробництво заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production.batch-selection.manage",
          "module": "Виробництво",
          "name": "Налаштовувати вибір партії сировини",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "batch-inspector.read",
          "module": "Виробництво",
          "name": "Інспектор партії",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.read",
          "module": "Розбирання",
          "name": "Переглядати розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.create",
          "module": "Розбирання",
          "name": "Проводити розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.update",
          "module": "Розбирання",
          "name": "Редагувати розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.delete",
          "module": "Розбирання",
          "name": "Видаляти розбирання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "disassembly.backdate",
          "module": "Розбирання",
          "name": "Проводити розбирання заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.read",
          "module": "Несерійне виробництво",
          "name": "Переглядати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.create",
          "module": "Несерійне виробництво",
          "name": "Створювати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.update",
          "module": "Несерійне виробництво",
          "name": "Редагувати несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.delete",
          "module": "Несерійне виробництво",
          "name": "Видаляти несерійне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "non-series.backdate",
          "module": "Несерійне виробництво",
          "name": "Змінювати завершене та заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read",
          "module": "Проєктне виробництво",
          "name": "Переглядати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.read-own",
          "module": "Проєктне виробництво",
          "name": "Бачити лише власні записи",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.create",
          "module": "Проєктне виробництво",
          "name": "Створювати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.update",
          "module": "Проєктне виробництво",
          "name": "Редагувати проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production.delete",
          "module": "Проєктне виробництво",
          "name": "Видаляти проєктне виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production-template.read",
          "module": "Проєктне виробництво",
          "name": "Шаблони: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "project-production-template.manage",
          "module": "Проєктне виробництво",
          "name": "Шаблони: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.read",
          "module": "Брак",
          "name": "Переглядати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.create",
          "module": "Брак",
          "name": "Реєструвати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.update",
          "module": "Брак",
          "name": "Редагувати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete",
          "module": "Брак",
          "name": "Видаляти брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.dispose",
          "module": "Брак",
          "name": "Списувати брак",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.backdate",
          "module": "Брак",
          "name": "Реєструвати брак заднім числом",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "defect.delete-old",
          "module": "Брак",
          "name": "Видаляти старі записи браку",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.read",
          "module": "Майно",
          "name": "Переглядати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.create",
          "module": "Майно",
          "name": "Додавати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.update",
          "module": "Майно",
          "name": "Редагувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.write-off",
          "module": "Майно",
          "name": "Списувати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.write-off",
          "module": "Майно",
          "name": "Списувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.update",
          "module": "Майно",
          "name": "Редагувати майно служби",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service.manage",
          "module": "Майно",
          "name": "Змінювати службу майна",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.create",
          "module": "Майно",
          "name": "Надсилати запити службам на майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.service-request.decide",
          "module": "Майно",
          "name": "Розглядати запити на майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.responsible.manage",
          "module": "Майно",
          "name": "Призначати відповідальних за майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment.assign",
          "module": "Майно",
          "name": "Закріплювати майно",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-category.read",
          "module": "Майно",
          "name": "Категорії майна: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-category.manage",
          "module": "Майно",
          "name": "Категорії майна: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "equipment-kit-specification.read",
          "module": "Майно",
          "name": "Шаблони комплектів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "equipment-kit-specification.manage",
          "module": "Майно",
          "name": "Шаблони комплектів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "employee.read",
          "module": "Співробітники та зміни",
          "name": "Персонал: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "employee.manage",
          "module": "Співробітники та зміни",
          "name": "Персонал: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "shift.read",
          "module": "Співробітники та зміни",
          "name": "Зміни: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "shift.manage",
          "module": "Співробітники та зміни",
          "name": "Зміни: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-shift.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-staff.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: редагувати графіки та відпустки",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-equipment.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: налаштовувати обладнання",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.read",
          "module": "Планування виробничого процесу",
          "name": "Планування: переглядати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "planning-plan.manage",
          "module": "Планування виробничого процесу",
          "name": "Планування: складати плани виробництва",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.read",
          "module": "Замовлення",
          "name": "Переглядати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.create",
          "module": "Замовлення",
          "name": "Створювати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.update",
          "module": "Замовлення",
          "name": "Редагувати замовлення",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "order.manage",
          "module": "Замовлення",
          "name": "Керувати замовленнями",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "parcel.carry",
          "module": "Замовлення",
          "name": "Кур'єр: перевозити посилки",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.read",
          "module": "Запити",
          "name": "Переглядати запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.create",
          "module": "Запити",
          "name": "Створювати запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "location-request.respond",
          "module": "Запити",
          "name": "Відповідати на запити",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.create",
          "module": "Заявки на транспорт",
          "name": "Створювати заявки на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "logistics-request.manage",
          "module": "Заявки на транспорт",
          "name": "Керувати заявками на транспорт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.view",
          "module": "Виробничі замовлення",
          "name": "Список виробничих замовлень",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.read",
          "module": "Виробничі замовлення",
          "name": "Переглядати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.tasks-read",
          "module": "Виробничі замовлення",
          "name": "Переглядати завдання локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.create",
          "module": "Виробничі замовлення",
          "name": "Створювати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.update",
          "module": "Виробничі замовлення",
          "name": "Редагувати ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.generate",
          "module": "Виробничі замовлення",
          "name": "Генерувати план ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.manage",
          "module": "Виробничі замовлення",
          "name": "Керувати станом ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.delete",
          "module": "Виробничі замовлення",
          "name": "Видаляти ВЗ",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "production-order.allocate",
          "module": "Виробничі замовлення",
          "name": "Розподіляти запити на виробництво",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.read",
          "module": "Плани",
          "name": "Плани локації: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.manage",
          "module": "Плани",
          "name": "Плани локації: редагувати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.distribute",
          "module": "Плани",
          "name": "Розподіляти план",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "plan.execution.read",
          "module": "Плани",
          "name": "Виконання плану: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.read",
          "module": "Плани",
          "name": "Глобальні плани: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.manage",
          "module": "Плани",
          "name": "Глобальні плани: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "global-plan.generate",
          "module": "Плани",
          "name": "Глобальні плани: генерувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "crews.read",
          "module": "Екіпажі",
          "name": "Екіпажі та точки вильоту: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.read",
          "module": "Техкарти",
          "name": "Переглядати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.create",
          "module": "Техкарти",
          "name": "Створювати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.update",
          "module": "Техкарти",
          "name": "Редагувати техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.delete",
          "module": "Техкарти",
          "name": "Видаляти техкарти",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map-attachment.manage",
          "module": "Техкарти",
          "name": "Керувати вкладеннями техкарт",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.mode",
          "module": "Техкарти",
          "name": "Змінювати режим техкарт локації",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.edit-locked",
          "module": "Техкарти",
          "name": "Редагувати техкарти без відкриття редагування",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "tech-map.suggest",
          "module": "Техкарти",
          "name": "Техкарти: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.read",
          "module": "Довідники",
          "name": "Ресурси: переглядати",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.manage",
          "module": "Довідники",
          "name": "Ресурси: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource.suggest",
          "module": "Довідники",
          "name": "Ресурси: пропонувати зміни",
          "scopeKind": "LOCATION",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-category.read",
          "module": "Довідники",
          "name": "Категорії ресурсів: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "resource-category.manage",
          "module": "Довідники",
          "name": "Категорії ресурсів: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "measurement-unit.read",
          "module": "Довідники",
          "name": "Одиниці вимірювання: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "measurement-unit.manage",
          "module": "Довідники",
          "name": "Одиниці вимірювання: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.read",
          "module": "Довідники",
          "name": "Ціни: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-price.manage",
          "module": "Довідники",
          "name": "Ціни: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "resource-viewer.read",
          "module": "Довідники",
          "name": "Відстеження ресурсів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reconciliation.read",
          "module": "Довідники",
          "name": "Ресурси Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": true,
          "baseline": false,
          "sources": [
            {
              "grantId": 7589,
              "grantName": "Керівник локації",
              "grantScopeKind": "LOCATION",
              "storage": {
                "id": 20115,
                "name": "eqqty-9eb8a049-service-A-loc_1797599106440_T1",
                "notes": null
              }
            }
          ]
        },
        {
          "key": "reconciliation.manage",
          "module": "Довідники",
          "name": "Ресурси Файти: зіставляти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.read",
          "module": "Довідники",
          "name": "Словники Файти: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "faita-mapping.manage",
          "module": "Довідники",
          "name": "Словники Файти: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика переміщень і плану",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "unit-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Аналітика підрозділів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "export.read",
          "module": "Аналітика та звіти",
          "name": "Експорт даних",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "reports.read",
          "module": "Аналітика та звіти",
          "name": "Звіти",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "web-analytics.read",
          "module": "Аналітика та звіти",
          "name": "Сесії користувачів",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "audit.read",
          "module": "Аналітика та звіти",
          "name": "Журнал аудиту",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "dashboard_for_boss.read",
          "module": "Аналітика та звіти",
          "name": "Звіт для Шефа",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.log.read",
          "module": "Сповіщення",
          "name": "Журнал сповіщень",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.read",
          "module": "Сповіщення",
          "name": "Отримувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.recipients.manage",
          "module": "Сповіщення",
          "name": "Отримувачі: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.templates.read",
          "module": "Сповіщення",
          "name": "Шаблони: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.read",
          "module": "Сповіщення",
          "name": "Підписки: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "notification.subscriptions.manage",
          "module": "Сповіщення",
          "name": "Підписки: редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.read",
          "module": "Користувачі та доступ",
          "name": "Користувачі: переглядати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "users.manage",
          "module": "Користувачі та доступ",
          "name": "Користувачі: створювати та редагувати",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        },
        {
          "key": "access.manage",
          "module": "Користувачі та доступ",
          "name": "Керувати доступом",
          "scopeKind": "GLOBAL",
          "granted": false,
          "baseline": false,
          "sources": []
        }
      ],
      "actorId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
      "role": {
        "id": 3,
        "name": "Керівник локації",
        "description": "Повне ведення обліку та виробництва на локації без дій заднім числом, читання довідників, ведення шаблонів комплектів, ресурсів Файти, накладні постачальників на локації-службі",
        "scopeKind": "LOCATION",
        "system": true,
        "permissionKeys": [
          "location.alerts.manage",
          "equipment.service-request.decide",
          "tech-map.read",
          "order.create",
          "non-series.create",
          "disassembly.update",
          "disassembly.delete",
          "supplier-invoice.read",
          "relocation-invoice.create",
          "equipment.service-request.create",
          "production.delete",
          "project-production.create",
          "shift.read",
          "tech-map.create",
          "inventory.processes.view",
          "location.read",
          "plan.distribute",
          "relocation.create",
          "equipment.create",
          "inventory.write-off.manage",
          "project-production-template.read",
          "reconciliation.read",
          "inventory.low-value-write-off.create",
          "incident.delete",
          "disassembly.read",
          "relocation-invoice.update",
          "plan.execution.read",
          "equipment-category.read",
          "plan.read",
          "expense-write-off.update",
          "relocation.delete",
          "project-production.read",
          "production.read",
          "expense-write-off.create",
          "production.batch-selection.manage",
          "relocation.read",
          "measurement-unit.read",
          "inventory.low-value-write-off.delete",
          "location-request.read",
          "production.update",
          "employee.read",
          "inventory.adjust",
          "defect.create",
          "inventory.read",
          "inventory.history.read",
          "inventory.write-off.read",
          "project-production-template.manage",
          "equipment.assign",
          "tech-map.update",
          "employee.manage",
          "disassembly.create",
          "production.create",
          "project-production.update",
          "project-production.delete",
          "resource.read",
          "resource-category.read",
          "relocation.update-in-transit",
          "production-order.read",
          "expense-write-off.read",
          "location.alerts.read",
          "equipment.update",
          "incident.create",
          "non-series.update",
          "defect.read",
          "equipment.responsible.manage",
          "order.read",
          "tech-map.suggest",
          "non-series.delete",
          "shift.manage",
          "order.update",
          "location-request.respond",
          "defect.update",
          "incident.read",
          "supplier-invoice.manage",
          "relocation-invoice.read",
          "production-order.tasks-read",
          "relocation-invoice.delete",
          "tech-map.delete",
          "plan.manage",
          "location-request.create",
          "defect.delete",
          "relocation.reconcile-service",
          "equipment.service.update",
          "resource.suggest",
          "equipment-kit-specification.read",
          "inventory.low-value-write-off.read",
          "inventory.low-value-write-off.update",
          "defect.dispose",
          "equipment-kit-specification.manage",
          "equipment.read",
          "relocation.update",
          "non-series.read",
          "expense-write-off.delete"
        ],
        "permissionCount": 93,
        "holdersCount": 29
      }
    }
  },
  {
    "run": "service-head-direct-category-20261218-r2",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "expectedGranted": false,
      "effective": {
        "equipment.update": false
      },
      "actorId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
      "locationId": 20112
    }
  },
  {
    "run": "service-head-direct-category-20261218-r2",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "expectedGranted": false,
      "effective": {
        "equipment.update": false
      },
      "actorId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
      "locationId": 20116
    }
  },
  {
    "run": "service-head-direct-category-20261218-r2",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "expectedGranted": true,
      "effective": {
        "equipment.read": true,
        "equipment.update": true
      },
      "actorId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
      "locationId": 20115
    }
  },
  {
    "run": "service-head-direct-category-20261218-r2",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "expectedGranted": false,
      "effective": {
        "equipment.update": false
      },
      "actorId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
      "locationId": 20112
    }
  },
  {
    "run": "service-head-direct-category-20261218-r2",
    "test": "[TC-EQU-SREQ-UI-017] serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets",
    "evidence": "Role prerequisites",
    "data": {
      "expectedGranted": false,
      "effective": {
        "equipment.update": false
      },
      "actorId": "b872b40e-5089-45e7-9a4c-8ff842c06d11",
      "locationId": 20113
    }
  }
]
```
