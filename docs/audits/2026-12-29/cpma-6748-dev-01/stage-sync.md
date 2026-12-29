# CPMA-6748 · Синхронізація stage TCM завершена

29.12.2026 о 11:48:15 за Києвом POST /api/ai/projects/1/features повернув HTTP 500. Журнал контейнера tcm-local-postgres-1 о 09:48:15.679 UTC зафіксував порушення NOT NULL у revisions.created_at. GET після помилки не знайшов REQ-EQU-CASE. Запис кейсів та прогонів без вимоги не виконувався.

О 12:02 за Києвом у локальній базі tcm для public.revisions.created_at вже діяло NOT NULL DEFAULT CURRENT_TIMESTAMP, як у V12__revisions.sql. RevisionJournal.write використовує INSERT без явного created_at. Рядок зі значенням за замовчуванням зберігається успішно. Змін до коду TCM чи схеми під час повторної перевірки не вносили.

У проєкті 1 перед імпортом не було вимоги, кейсів чи прогонів із цими зовнішніми ID. Повторне читання через AI API підтвердило збереження вимоги, критерію, кроків і прив’язок автотестів. Перевірка revisions та revision_changes у PostgreSQL підтвердила записи CREATE за 29.12.2026.

| Ревізія | Об’єкт | ID stage | created_at, UTC |
|---|---|---|---|
| 1521 | REQ-EQU-CASE | 243 | 10:03:16.516442 |
| 1522 | AC-01 | 1368 | 10:03:21.459178 |
| 1523 | TC-EQU-CASE-API-001 | 3136 | 10:03:26.438275 |
| 1524 | TC-EQU-CASE-API-002 | 3137 | 10:03:31.880057 |
| 1525 | TC-EQU-CASE-API-003 | 3138 | 10:03:37.480858 |
| 1526 | TC-EQU-CASE-UI-001 | 3139 | 10:03:42.412224 |

Повторний GET [№514](http://localhost:18100/test-runs/514) підтвердив 1 PASS і 3 FAIL через помилки автотестів. GET [№515](http://localhost:18100/test-runs/515) підтвердив 4 PASS. Збережено історичні remoteRunId та середовище dev. Нижче наведені дані синхронізації без внутрішніх ID середовища.

## Вимога

```json
{
  "featureId": "REQ-EQU-CASE",
  "module": "EQU",
  "priority": "HIGH",
  "status": "ACTIVE",
  "title": "CPMA-6748 — Зміна регістру літер у назвах майна",
  "description": "CPMA-6748. Користувач із правом редагування майна може змінити тільки регістр літер назви й зберегти введене написання.",
  "documentation": "# REQ-EQU-CASE — Регістр літер у назві майна\n\nCPMA-6748. Користувач із правом редагування майна може змінити тільки регістр літер назви й зберегти введене написання.\n\n**AC-01.** Після збереження та оновлення сторінки «Майно» відображаються Delta замість DELTA і Philips замість PHILIPS. Повторне читання за ID повертає саме введену назву.\n\n## Перевірки AC-01\n\nADMIN створює окремі локації, постачальника, категорію й одиниці майна. Однаковий у межах сценарію префікс відокремлює назви від спільного довідника. Під час редагування префікс не змінюється.\n\n| TC-EQU-CASE | Метод | Сценарій | Очікуваний результат |\n|---|---|---|---|\n| API-001 | preservesSpellingAndModel | Змінити DELTA на Delta через повну форму PUT. Додати одиницю з написанням dELTa. | Повторні GET підтверджують точний регістр обох одиниць на кожному етапі, збереження ID моделі без дублів та незмінність іншої моделі. |\n| API-002 | respectsLocationPermissions | Актор із правом редагування на робочій локації пробує змінити PHILIPS на контрольній і МАЯК на робочій. | На контрольній локації 403 та незмінні дані. На робочій 200 та назва Маяк без інших змін. |\n| API-003 | concurrentEditsPreserveOneSpelling | Одночасно надіслати два PUT одного запису зі спільного знімка, спершу однакові написання, потім різні. | Час запитів перетинається. Є успішне збереження, допустимий контрольований конфлікт. Одна модель із написанням успішного запиту, контроль незмінний. |\n| UI-001 | reloadShowsEnteredNames | У списку «Майно» відкрити одиницю, натиснути «Редагувати», змінити DELTA на Delta, зберегти. Повторити для PHILIPS → Philips. Оновити сторінку. | Після оновлення у списку видно точні назви Delta і Philips. GET кожного ID підтверджує написання. |\n\nAPI-001 додатково перевіряє створення, API-002 та API-003 перевіряють суміжні ризики. Ці перевірки не задають нових бізнес-критеріїв. Для одночасних змін порядок переможців не визначений. Перетин HTTP-запитів не доводить перетину транзакцій БД.\n"
}
```

## Критерій

```json
{
  "featureId": "REQ-EQU-CASE",
  "acKey": "AC-01",
  "text": "Після збереження та оновлення сторінки «Майно» відображаються Delta замість DELTA і Philips замість PHILIPS. Повторне читання за ID повертає саме введену назву."
}
```

## Кейси

```json
[
  {
    "testId": "TC-EQU-CASE-API-001",
    "title": "Регістр і спільна модель при редагуванні та створенні майна",
    "acKey": "AC-01",
    "description": "EquipmentNameCaseApiTest#preservesSpellingAndModel · CPMA-6748",
    "preconditions": "ADMIN створює окремі локації, постачальника, категорію й одиниці майна. Однаковий у межах сценарію префікс відокремлює назви від спільного довідника. Під час редагування префікс не змінюється.",
    "testData": "Унікальний префікс eqqty-UUID, власна категорія, окрема модель контролю.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "testType": "FUNCTIONAL",
    "status": "ACTIVE",
    "tags": "equipment,CPMA-6748",
    "expectedResult": "Повторні GET підтверджують точний регістр обох одиниць на кожному етапі, збереження ID моделі без дублів та незмінність іншої моделі.",
    "automation": true,
    "apiAutomationIds": [
      "TC-EQU-CASE-API-001"
    ],
    "uiAutomationIds": [],
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Змінити DELTA на Delta через повну форму PUT. Додати одиницю з написанням dELTa.",
        "expectedText": "Повторні GET підтверджують точний регістр обох одиниць на кожному етапі, збереження ID моделі без дублів та незмінність іншої моделі."
      },
      {
        "stepOrder": 2,
        "actionText": "Прибрати власні дані та перевірити архівацію локацій через GET.",
        "expectedText": "Усі створені локації неактивні, одиниці майна видалені."
      }
    ],
    "featureId": "REQ-EQU-CASE"
  },
  {
    "testId": "TC-EQU-CASE-API-002",
    "title": "Права на зміну регістру назви в межах локації",
    "acKey": "AC-01",
    "description": "EquipmentNameCaseApiTest#respectsLocationPermissions · CPMA-6748",
    "preconditions": "ADMIN створює окремі локації, постачальника, категорію й одиниці майна. Однаковий у межах сценарію префікс відокремлює назви від спільного довідника. Під час редагування префікс не змінюється.",
    "testData": "Унікальний префікс eqqty-UUID, власна категорія, окрема модель контролю.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "testType": "FUNCTIONAL",
    "status": "ACTIVE",
    "tags": "equipment,CPMA-6748",
    "expectedResult": "На контрольній локації 403 та незмінні дані. На робочій 200 та назва Маяк без інших змін.",
    "automation": true,
    "apiAutomationIds": [
      "TC-EQU-CASE-API-002"
    ],
    "uiAutomationIds": [],
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Актор із правом редагування на робочій локації пробує змінити PHILIPS на контрольній і МАЯК на робочій.",
        "expectedText": "На контрольній локації 403 та незмінні дані. На робочій 200 та назва Маяк без інших змін."
      },
      {
        "stepOrder": 2,
        "actionText": "Прибрати власні дані та перевірити архівацію локацій через GET.",
        "expectedText": "Усі створені локації неактивні, одиниці майна видалені."
      }
    ],
    "featureId": "REQ-EQU-CASE"
  },
  {
    "testId": "TC-EQU-CASE-API-003",
    "title": "Конкурентне редагування регістру однієї назви",
    "acKey": "AC-01",
    "description": "EquipmentNameCaseApiTest#concurrentEditsPreserveOneSpelling · CPMA-6748",
    "preconditions": "ADMIN створює окремі локації, постачальника, категорію й одиниці майна. Однаковий у межах сценарію префікс відокремлює назви від спільного довідника. Під час редагування префікс не змінюється.",
    "testData": "Унікальний префікс eqqty-UUID, власна категорія, окрема модель контролю.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "testType": "FUNCTIONAL",
    "status": "ACTIVE",
    "tags": "equipment,CPMA-6748",
    "expectedResult": "Час запитів перетинається. Є успішне збереження, допустимий контрольований конфлікт. Одна модель із написанням успішного запиту, контроль незмінний.",
    "automation": true,
    "apiAutomationIds": [
      "TC-EQU-CASE-API-003"
    ],
    "uiAutomationIds": [],
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Одночасно надіслати два PUT одного запису зі спільного знімка, спершу однакові написання, потім різні.",
        "expectedText": "Час запитів перетинається. Є успішне збереження, допустимий контрольований конфлікт. Одна модель із написанням успішного запиту, контроль незмінний."
      },
      {
        "stepOrder": 2,
        "actionText": "Прибрати власні дані та перевірити архівацію локацій через GET.",
        "expectedText": "Усі створені локації неактивні, одиниці майна видалені."
      }
    ],
    "featureId": "REQ-EQU-CASE"
  },
  {
    "testId": "TC-EQU-CASE-UI-001",
    "title": "Delta і Philips у списку майна після оновлення сторінки",
    "acKey": "AC-01",
    "description": "EquipmentNameCaseUiTest#reloadShowsEnteredNames · CPMA-6748",
    "preconditions": "ADMIN створює окремі локації, постачальника, категорію й одиниці майна. Однаковий у межах сценарію префікс відокремлює назви від спільного довідника. Під час редагування префікс не змінюється.",
    "testData": "Унікальний префікс eqqty-UUID, власна категорія, окрема модель контролю.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "testType": "UI",
    "status": "ACTIVE",
    "tags": "equipment,CPMA-6748",
    "expectedResult": "Після оновлення у списку видно точні назви Delta і Philips. GET кожного ID підтверджує написання.",
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-EQU-CASE-UI-001"
    ],
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "У списку «Майно» відкрити одиницю, натиснути «Редагувати», змінити DELTA на Delta, зберегти. Повторити для PHILIPS → Philips. Оновити сторінку.",
        "expectedText": "Після оновлення у списку видно точні назви Delta і Philips. GET кожного ID підтверджує написання."
      },
      {
        "stepOrder": 2,
        "actionText": "Прибрати власні дані та перевірити архівацію локацій через GET.",
        "expectedText": "Усі створені локації неактивні, одиниці майна видалені."
      }
    ],
    "featureId": "REQ-EQU-CASE"
  }
]
```

## Прогони

```json
[
  {
    "remoteRunId": "cpma-6748-dev-20261229-run2",
    "runName": "CPMA-6748 · run2 · 3 помилки автотестів, UI пройдено",
    "environment": "dev",
    "suite": "equipment-name-case",
    "results": [
      {
        "testCaseId": "TC-EQU-CASE-UI-001",
        "status": "PASS",
        "executedAt": "2026-12-29T11:51:51",
        "durationMs": 27648,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-CASE-API-003",
        "status": "FAIL",
        "executedAt": "2026-12-29T11:50:37",
        "durationMs": 8083,
        "errorMessage": "Помилка автотесту. Обидва PUT успішні (200/200), але containsOnly вимагав також 409. Докази у docs/audits/2026-12-29/cpma-6748-dev-01/run2.md"
      },
      {
        "testCaseId": "TC-EQU-CASE-API-001",
        "status": "FAIL",
        "executedAt": "2026-12-29T11:51:00",
        "durationMs": 4323,
        "errorMessage": "Помилка автотесту. GET повернув точне нове написання в name та modelName, але тест очікував старе значення modelName. Докази у docs/audits/2026-12-29/cpma-6748-dev-01/run2.md"
      },
      {
        "testCaseId": "TC-EQU-CASE-API-002",
        "status": "FAIL",
        "executedAt": "2026-12-29T11:51:16",
        "durationMs": 21899,
        "errorMessage": "Помилка автотесту. GET повернув точне нове написання в name та modelName, але тест очікував старе значення modelName. Докази у docs/audits/2026-12-29/cpma-6748-dev-01/run2.md"
      }
    ]
  },
  {
    "remoteRunId": "cpma-6748-dev-20261229-run3",
    "runName": "CPMA-6748 · Регістр назв майна · run3",
    "environment": "dev",
    "suite": "equipment-name-case",
    "results": [
      {
        "testCaseId": "TC-EQU-CASE-UI-001",
        "status": "PASS",
        "executedAt": "2026-12-29T11:55:32",
        "durationMs": 23279,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-CASE-API-003",
        "status": "PASS",
        "executedAt": "2026-12-29T11:54:10",
        "durationMs": 11675,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-CASE-API-001",
        "status": "PASS",
        "executedAt": "2026-12-29T11:54:35",
        "durationMs": 7451,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-CASE-API-002",
        "status": "PASS",
        "executedAt": "2026-12-29T11:54:55",
        "durationMs": 23386,
        "errorMessage": null
      }
    ]
  }
]
```
