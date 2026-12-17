# Дані TCM

~~~json
{
  "endpoint": "http://localhost:18100",
  "featureId": 82,
  "feature": "REQ-ADM-USERS",
  "acceptanceCriteria": {
    "AC-04": {
      "id": 536,
      "acId": "AC-04",
      "text": "Довгі логін та ім'я зі званням переносяться в межах своїх комірок. Повні значення залишаються видимими, а посилання на профіль працює.",
      "featureDbId": 82,
      "featureId": "REQ-ADM-USERS",
      "featureTitle": "Користувачі та ролі",
      "testIds": [
        "TC-UI-USR-TABLE-001"
      ]
    },
    "AC-05": {
      "id": 537,
      "acId": "AC-05",
      "text": "«Логін», «Ім'я · звання», «Статус», «Створено» й «Остання активність» сортують відфільтровані результати в обох напрямках. Для імені порядок визначають ім'я та прізвище.",
      "featureDbId": 82,
      "featureId": "REQ-ADM-USERS",
      "featureTitle": "Користувачі та ролі",
      "testIds": [
        "TC-UI-USR-TABLE-002"
      ]
    },
    "AC-06": {
      "id": 538,
      "acId": "AC-06",
      "text": "На широкому екрані таблиця використовує доступну ширину та показує окремі колонки. Зі звуженням споріднені поля об'єднуються, а на малих екранах записи відображаються картками. Дані й сортування доступні без горизонтальної прокрутки таблиці чи картки, за аналогією з «Видано/Отримано».",
      "featureDbId": 82,
      "featureId": "REQ-ADM-USERS",
      "featureTitle": "Користувачі та ролі",
      "testIds": [
        "TC-UI-USR-TABLE-003"
      ]
    }
  },
  "cases": {
    "TC-UI-USR-TABLE-001": {
      "id": 1331,
      "testId": "TC-UI-USR-TABLE-001",
      "featureId": "REQ-ADM-USERS",
      "acId": "AC-04",
      "title": "Перенесення довгого логіна й імені зі званням",
      "expectedResult": "Обидва значення займають кілька рядків і повністю поміщаються в комірках. Посилання відкриває профіль.",
      "uiAutomationIds": [
        "TC-UI-USR-TABLE-001"
      ],
      "automation": true
    },
    "TC-UI-USR-TABLE-002": {
      "id": 1332,
      "testId": "TC-UI-USR-TABLE-002",
      "featureId": "REQ-ADM-USERS",
      "acId": "AC-05",
      "title": "Сортування користувачів за п'ятьма колонками в обидва боки",
      "expectedResult": "Для кожної колонки працюють asc і desc. Ім'я і прізвище є ключами імені. Відсутня активність не виключає запис із видачі.",
      "uiAutomationIds": [
        "TC-UI-USR-TABLE-002"
      ],
      "automation": true
    },
    "TC-UI-USR-TABLE-003": {
      "id": 1333,
      "testId": "TC-UI-USR-TABLE-003",
      "featureId": "REQ-ADM-USERS",
      "acId": "AC-06",
      "title": "Адаптивність таблиці користувачів і доступність сортування",
      "expectedResult": "Таблиця ширша на 2048 px, групує поля на проміжних ширинах і переходить у картки нижче. Поля доступні без горизонтальної прокрутки. Сортування карток впливає на порядок і зберігається після resize.",
      "uiAutomationIds": [
        "TC-UI-USR-TABLE-003"
      ],
      "automation": true
    }
  },
  "verified": true
}
~~~
