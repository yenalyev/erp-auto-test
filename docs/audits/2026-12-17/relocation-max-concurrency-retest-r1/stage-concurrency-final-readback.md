# stage-concurrency-final-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 17,
    "featureId": "REQ-WMS-001-01-03",
    "title": "Блок \"Список продукції\"",
    "description": "@Owner може обирати що він відправляє з своїх наявних залишків. Не можна відправити те чого у тебе немає, не можна відправити запаси з негативними залишками, не можна відправити більше ніж в тебе є в наявності",
    "documentation": "\n\n## Швидке наповнення total партії — CPMA-6644\n\n# Видача ресурсів — швидке наповнення total партії\n\nФіча CPMA-6644. TCM: `REQ-WMS-001-01-03`, AC-10–AC-14; наявні AC-01–AC-09 зберігаються.\nДжерело опису взаємодії: запит користувача та довідка видачі `src/help/relocation.ts`\nу Forgejo frontend develop `5a59a6f972e75f7e4e5c1710197644422079fe25`.\nКод реалізації — доказ, а не підстава змінювати очікування на дефекті.\n\n| AC | Очікувана поведінка | TC / автоматизація |\n|---|---|---|\n| AC-10 | «макс» заповнює кількість вибраної партії її доступним залишком; дробова точність зберігається, повторний клік не додає кількість і не змінює сусідні поля. | TC-REL-QF-UI-001 / maximumFillsOnlyTargetBatchAndRecalculatesTotal |\n| AC-11 | Вибір наступної партії заповнює максимумом лише попередні порожні поля. Нова партія залишається порожньою; ручні 0 і дробові значення зберігаються. Зняття вибору не запускає автозаповнення. | TC-REL-QF-UI-002 / nextBatchFillsOnlyPreviousEmptyValues |\n| AC-12 | Загальна кількість дорівнює сумі вибраних партій і перераховується після зміни/зняття вибору. Згортання зберігає дані; перевищення залишку блокує підтвердження. | TC-REL-QF-UI-003 / collapseRemovalAndOverLimitPreserveValues |\n| AC-13 | Підтвердження зберігає точні UUID і кількості вибраних партій, списує лише їх та не змінює контрольні залишки. Заповнення чернетки не змінює склад. Права обмежені створеною локацією. | TC-REL-QF-UI-004 / confirmedQuickFillPersistsExactBatchesAndStock; TC-REL-QF-API-003 / batchPayloadHonorsCreatedLocationPermissions |\n| AC-14 | Два конкурентні запити не можуть двічі списати максимум тієї самої партії; сумісні запити в межах залишку зберігаються без втрати змін. | TC-REL-QF-API-001 / concurrentMaximumCannotDoubleSpendBatch; TC-REL-QF-API-002 / compatibleConcurrentBatchIssuesBothPersist |\n\nUI перевіряється реальними кліками Playwright; API-підготовка використовує ADMIN і власні root/sender/recipient/control/supplier.\nПовторний GET перевіряє збережене переміщення, залишки, ізоляцію та архівацію локацій.\nКонкурентні запити стартують через barrier після прогрітої авторизації; зберігаються клієнтські інтервали.\nПерекриття клієнтських інтервалів не доводить перекриття транзакцій БД.\n\nПеревірка охоплює звичайну видачу склад → склад. Видача на екіпаж/точку та редагування\nвикористовують спільний компонент, але їхні окремі наскрізні маршрути цим прогоном не підтверджуються.\n\n## Перевірка CPMA-6644 — 17.12.2026\n\nERP dev. Актуальний підсумок семи кейсів за окремими прогонами: 6 PASS / 1 FAIL / 0 SKIP; новий сукупний прогін не створювався. AC-10–AC-13 підтверджені; AC-14 має FAIL: конкурентна видача максимуму повертає HTTP 500 замість контрольованої відмови. GET підтвердив одноразове списання та незмінність інших партій. Перші UI-помилки були помилками тестових передумов і очікувача відповіді; цільовий ретест збереження PASS. Cleanup останнього ретесту PASS. Невідстежену видачу 33702 попереднього UI-запуску завершено окремим recovery; усі 5 його локацій архівовані, 2 ресурси неактивні, залишки нульові, перевірено GET. Історичний configuration failure попереднього запуску збережено. Framework: 193 PASS. Окремі маршрути екіпажу/точки не виконувалися. Докази: docs/audits/2026-12-17/relocation-batch-quick-fill-r1/report.md.\n\nПрогони: [380](http://localhost:18100/test-runs/380), [383](http://localhost:18100/test-runs/383), [384](http://localhost:18100/test-runs/384).\n\n## Конкурентна видача максимуму — контракт ретесту\n\nДва користувачі з правом видачі у незалежних сесіях одночасно надсилають максимум тієї самої партії: одна видача успішна, друга отримує контрольовану бізнес-помилку про недостатній або змінений залишок без HTTP 500. Партія списується один раз; контрольні партії незмінні. Сумісні конкурентні видачі у межах залишку зберігаються без втрати змін, змішування партій чи часткового запису.\n\nTC-REL-QF-API-001 та TC-REL-QF-API-002; docs\\audits\\2026-12-17\\relocation-max-concurrency-retest-r1\\report.md.\n\n## Ретест CPMA-6677 — 17.12.2026\n\nERP dev. Новий ретест двома незалежними користувачами: HTTP 200 + HTTP 400 з бізнес-повідомленням про недостатній залишок; HTTP 500 не відтворено. Одноразове списання 100 і незмінність партій 12.5 та 3.25 підтверджені GET. Сумісні конкурентні видачі та права на власні локації PASS. Останній результат кожного з трьох API-кейсів: 3 PASS / 0 FAIL / 0 SKIP за двома окремими прогонами. Перший прогін містить 1 FAIL через помилку нового тестового шаблону: «залишк» не розпізнавав слово «залишок»; після виправлення цільовий повтор PASS. Історичні результати збережено; це не новий сукупний прогін. Обидва tracked cleanup PASS, configuration failures 0. Framework 193 PASS; RegressionSuiteCompletenessTest PASS. Історичний дефект 500 із попереднього прогону не описує поточний результат. UI-кліки «макс», екіпажі/точки та повна ERP-регресія цим ретестом не виконувалися. Докази: docs\\audits\\2026-12-17\\relocation-max-concurrency-retest-r1\\report.md.\n\nПрогони: [416](http://localhost:18100/test-runs/416), [417](http://localhost:18100/test-runs/417).\n",
    "module": "WMS",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 3,
    "parentFeatureId": "REQ-WMS-001-01",
    "acceptanceCriteria": [
      {
        "id": 23,
        "acId": "AC-01",
        "text": "Показуються тільки вироби з залишком > 0 на поточному складі",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-WMS-004"
        ]
      },
      {
        "id": 24,
        "acId": "AC-02",
        "text": "Пошук по назві виробу - автокомпліт",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 25,
        "acId": "AC-03",
        "text": "В селекті \"оберіть ресурс\" показується назва ресурсу, поточний залишок, одиниці виміру",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 26,
        "acId": "AC-04",
        "text": "В полі кількість можна ввести дробне число (0,25) на розкладках клавіатури Укр та Eng",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 27,
        "acId": "AC-05",
        "text": "Не можна ввести більше 1 рядка для кожного виробу (не можна ввести вата-5, а потім додати ще один рядок вата-5)",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 28,
        "acId": "AC-06",
        "text": " Поле одиниць виміру по дефолту порожнє, після вибору в селекті \"Оберіть ресурс\" - заповнюється (одиниця вимірювання виробу)",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 29,
        "acId": "AC-07",
        "text": "Можна видалити рядок - форма буде в робочому стані",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 30,
        "acId": "AC-08",
        "text": "Не можна в рядок блоку \"Список продукції\" записати видачу продукції в більшій кількості ніж є в наявності",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 31,
        "acId": "AC-09",
        "text": "Не можна видалити всі рядки з блоку \"Список продукції\"",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 819,
        "acId": "AC-10",
        "text": "У видачі клік «макс» заповнює кількість вибраної партії її доступним залишком, включно з дробовим. Повторний клік не додає кількість; сусідні поля не змінюються.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-REL-QF-UI-001"
        ]
      },
      {
        "id": 820,
        "acId": "AC-11",
        "text": "Вибір наступної партії заповнює максимумом лише попередні порожні кількості. Нова партія залишається порожньою. Ручні 0 та дробові значення зберігаються; зняття вибору не запускає автозаповнення.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-REL-QF-UI-002"
        ]
      },
      {
        "id": 821,
        "acId": "AC-12",
        "text": "Загальна кількість ресурсу дорівнює сумі вибраних партій і перераховується після зміни/зняття вибору. Згортання зберігає значення; перевищення залишку блокує підтвердження.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-REL-QF-UI-003"
        ]
      },
      {
        "id": 822,
        "acId": "AC-13",
        "text": "Підтвердження швидко заповненої видачі зберігає точні UUID і кількості вибраних партій, списує лише їх та не змінює контрольні залишки. Чернетка не змінює склад. Прямий API-запит не обходить права на локацію відправника.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-REL-QF-API-003",
          "TC-REL-QF-UI-004"
        ]
      },
      {
        "id": 823,
        "acId": "AC-14",
        "text": "Два користувачі з правом видачі у незалежних сесіях одночасно надсилають максимум тієї самої партії: одна видача успішна, друга отримує контрольовану бізнес-помилку про недостатній або змінений залишок без HTTP 500. Партія списується один раз; контрольні партії незмінні. Сумісні конкурентні видачі у межах залишку зберігаються без втрати змін, змішування партій чи часткового запису.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-REL-QF-API-001",
          "TC-REL-QF-API-002"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1903,
      "testId": "TC-REL-QF-API-001",
      "title": "Конкурентна видача максимуму не списує партію двічі",
      "description": "src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java#concurrentMaximumCannotDoubleSpendBatch; docs/REQ-RELOCATION-BATCH-QUICK-FILL.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні root/sender/recipient/control/supplier; партії 100, 12.5, 3.25. Підготовка ADMIN; два різні створені користувачі мають право видачі на власних sender/recipient; незалежні сесії прогріті до barrier.",
      "testData": null,
      "expectedResult": "Одна відповідь HTTP 200, друга 400/409/412 зі змістовною бізнес-помилкою про залишок, без Something went wrong. Партія 100 списана рівно один раз; партії 12.5 і 3.25 незмінні.",
      "tags": "relocation,batch,quick-fill,CPMA-6644,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-QF-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:34:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 823,
      "acId": "AC-14",
      "featureDbId": 17,
      "featureId": "REQ-WMS-001-01-03",
      "featureTitle": "Блок \"Список продукції\"",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зі спільного snapshot сформувати два payload з однаковим batchUuid: 100 і 100.",
          "expectedText": "Повний клієнтський payload."
        },
        {
          "stepOrder": 2,
          "actionText": "Одночасно POST /server/api/v1/relocations/send?generateInvoice=false через CyclicBarrier двома незалежними користувачами; зафіксувати перекриття.",
          "expectedText": "Одна відповідь HTTP 200, друга 400/409/412 зі змістовною бізнес-помилкою про залишок, без Something went wrong. Партія 100 списана рівно один раз; партії 12.5 і 3.25 незмінні."
        },
        {
          "stepOrder": 3,
          "actionText": "Повторний GET успішних видач, партій та контрольних залишків; cleanup усіх прийнятих видач і GET архівації власних локацій.",
          "expectedText": "Точний облік; ізоляція; cleanup без помилок."
        }
      ],
      "createdAt": "2026-12-17T10:28:15.149288",
      "updatedAt": "2026-12-17T14:35:03.819947"
    },
    {
      "id": 1904,
      "testId": "TC-REL-QF-API-002",
      "title": "Сумісні конкурентні видачі зберігаються без втрати змін",
      "description": "src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java#compatibleConcurrentBatchIssuesBothPersist; docs/REQ-RELOCATION-BATCH-QUICK-FILL.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні root/sender/recipient/control/supplier; партії 100, 12.5, 3.25. Підготовка ADMIN; два різні створені користувачі мають право видачі на власних sender/recipient; незалежні сесії прогріті до barrier.",
      "testData": null,
      "expectedResult": "Обидві відповіді HTTP 200; два GET підтверджують точні UUID та кількості 2.5 і 3.25. Партія 12.5 зменшена рівно на 5.75, інші партії незмінні.",
      "tags": "relocation,batch,quick-fill,CPMA-6644,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-QF-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:29:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 823,
      "acId": "AC-14",
      "featureDbId": 17,
      "featureId": "REQ-WMS-001-01-03",
      "featureTitle": "Блок \"Список продукції\"",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зі спільного snapshot сформувати два payload з однаковим batchUuid: 2.5 і 3.25 з партії 12.5.",
          "expectedText": "Повний клієнтський payload."
        },
        {
          "stepOrder": 2,
          "actionText": "Одночасно POST /server/api/v1/relocations/send?generateInvoice=false через CyclicBarrier двома незалежними користувачами; зафіксувати перекриття.",
          "expectedText": "Обидві відповіді HTTP 200; два GET підтверджують точні UUID та кількості 2.5 і 3.25. Партія 12.5 зменшена рівно на 5.75, інші партії незмінні."
        },
        {
          "stepOrder": 3,
          "actionText": "Повторний GET успішних видач, партій та контрольних залишків; cleanup усіх прийнятих видач і GET архівації власних локацій.",
          "expectedText": "Точний облік; ізоляція; cleanup без помилок."
        }
      ],
      "createdAt": "2026-12-17T10:28:21.57196",
      "updatedAt": "2026-12-17T14:32:03.702142"
    },
    {
      "id": 1905,
      "testId": "TC-REL-QF-API-003",
      "title": "Права видачі обмежені власними динамічними локаціями",
      "description": "src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java#batchPayloadHonorsCreatedLocationPermissions; docs/REQ-RELOCATION-BATCH-QUICK-FILL.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні root/sender/recipient/control/supplier, ресурси та партії власного виробництва 100, 12.5, 3.25; підготовка ADMIN.",
      "testData": null,
      "expectedResult": "Підтвердження швидко заповненої видачі зберігає точні UUID і кількості вибраних партій, списує лише їх та не змінює контрольні залишки. Чернетка не змінює склад. Прямий API-запит не обходить права на локацію відправника.",
      "tags": "relocation,batch,quick-fill,CPMA-6644,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-QF-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:29:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 822,
      "acId": "AC-13",
      "featureDbId": 17,
      "featureId": "REQ-WMS-001-01-03",
      "featureTitle": "Блок \"Список продукції\"",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Права видачі обмежені власними динамічними локаціями — виконати batchPayloadHonorsCreatedLocationPermissions на ізольованих даних.",
          "expectedText": "Підтвердження швидко заповненої видачі зберігає точні UUID і кількості вибраних партій, списує лише їх та не змінює контрольні залишки. Чернетка не змінює склад. Прямий API-запит не обходить права на локацію відправника."
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити точні кількості, UUID, повторний GET і контрольні залишки; cleanup та GET архівації.",
          "expectedText": "Сусідні сутності незмінні; власні залишки очищено, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T10:28:27.958476",
      "updatedAt": "2026-12-17T14:32:03.73466"
    }
  ],
  "runs": [
    {
      "id": 416,
      "url": "http://localhost:18100/test-runs/416"
    },
    {
      "id": 417,
      "url": "http://localhost:18100/test-runs/417"
    }
  ],
  "verified": true
}
```
