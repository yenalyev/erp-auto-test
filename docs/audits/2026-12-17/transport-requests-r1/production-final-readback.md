# production-final-readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 237,
    "featureId": "REQ-LOG-TR",
    "title": "Заявки на транспорт між локаціями",
    "description": "Комірник замовляє перевезення, керівник логістики приймає рішення.",
    "documentation": "# REQ-LOG-TR — Заявки на транспорт між локаціями\n\nДжерело: текст вимог, наданий користувачем 17.12.2026. ERP за замовчуванням: dev.\nКомірник створює й бачить власні заявки, редагує та скасовує лише нові. Керівник логістики бачить усі, приймає, відхиляє з причиною, завершує та скасовує в роботі.\n\n## Критерії приймання\n\n| ID | Погоджена поведінка |\n|---|---|\n| AC-01 | Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий. |\n| AC-02 | 600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника. |\n| AC-03 | Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу. |\n| AC-04 | Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці. |\n| AC-05 | Адресу внутрішньої локації у формі змінити не можна. |\n| AC-06 | Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично. |\n| AC-07 | Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки. |\n| AC-08 | Після прийняття, відхилення чи скасування комірник не редагує заявку; бекенд також це контролює. |\n| AC-09 | Відхилення без причини неможливе, комірник бачить збережену причину. |\n| AC-10 | Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни. |\n| AC-11 | Палети одного розміру й ваги групуються; різний розмір або вага дають окремі записи в таблиці. |\n| AC-12 | На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px. |\n| AC-13 | Дати у UI показані як ДД.ММ.РРРР. |\n| AC-14 | Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані. |\n| AC-15 | Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права. |\n| AC-16 | Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування. |\n| AC-17 | Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні. |\n| AC-18 | У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються. |\n\n## Автоматизація\n\nAPI: `TransportRequestApiTest`, TC-TR-API-001…010. UI: `TransportRequestUiTest`, TC-TR-UI-001…011.\nПідтримуваний suite: `transport-requests`; обидва класи також у `regression`, UI у `ui`.\nРизик перегонів: версія заявки, унікальний номер та дедуплікація спільної адреси. Конкурентні HTTP через barrier, окремий stale snapshot replay; клієнтське перекриття не доводить перекриття транзакцій БД.\n\nТестові локації/ресурс/користувачі створюються динамічно; cleanup закриває власні активні заявки, обнулює лише власні запаси, деактивує ресурс/користувачів і архівує локації. Термінальна історія заявок зберігається, оскільки delete API не передбачений.\n\nПоза scope: дашборд логістики, машина/водій, об'єднання в рейси, зв'язок із переміщеннями, сповіщення.\nМакет https://claude.ai/artifact/Ke3yANfiygP38nMdhjx6Tj недоступний через web; візуальна відповідність макету не підтверджена.\n\nРезультати та фактичні прогалини: [звіт](audits/2026-12-17/transport-requests-r1/report.md).\n\n## Перевірка на dev — 17.12.2026\n\nОстанні фактичні результати 21 кейсу з окремих прогонів: **16 PASS / 5 FAIL / 0 SKIP**. Сукупний штучний прогін не створювався. Виявлено чотири дефекти: API приймає відсутню дату/час і UI не підсвічує їх; фільтр журналу не знаходить локації поза першими 100; на 744 px фільтр має 32 px замість мінімуму44; конкурентне подання з однаковою новою адресою повертає 500 одному валідному запиту. Вимоги й AC не змінені під ці дефекти.\n\nFramework: 193 PASS, включно з RegressionSuiteCompletenessTest. Суміжна архівація/відновлення локацій: 3 PASS. Cleanup усіх завершених прогонів підтверджений; аварійний r4 очищено за точним manifest і repeated GET у r5. Фізичне збереження деактивованого рядка адреси у live БД не перевірялося: публічний API повертає лише активні адреси. API/UI підтвердили прибирання адреси й незмінність старої заявки; soft-delete реалізація підтверджена читанням Forgejo develop. Макет недоступний.\n\nВимоги, AC, кейси та результати збережено в [production TCM](http://tcm.local/features/237) та [stage TCM](http://localhost:18100/features/167). Прогони фічі: production [r2](http://tcm.local/test-runs/720), [r5](http://tcm.local/test-runs/725), [r6](http://tcm.local/test-runs/726); stage [r2](http://localhost:18100/test-runs/392), [r5](http://localhost:18100/test-runs/397), [r6](http://localhost:18100/test-runs/398). Історичні configuration failures r1 збережено окремо.\n",
    "module": "LOG",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1303,
        "acId": "AC-01",
        "text": "Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-002",
          "TC-TR-UI-001"
        ]
      },
      {
        "id": 1304,
        "acId": "AC-02",
        "text": "600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-001"
        ]
      },
      {
        "id": 1305,
        "acId": "AC-03",
        "text": "Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-003",
          "TC-TR-UI-002"
        ]
      },
      {
        "id": 1306,
        "acId": "AC-04",
        "text": "Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-003"
        ]
      },
      {
        "id": 1307,
        "acId": "AC-05",
        "text": "Адресу внутрішньої локації у формі змінити не можна.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1308,
        "acId": "AC-06",
        "text": "Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-004"
        ]
      },
      {
        "id": 1309,
        "acId": "AC-07",
        "text": "Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-005"
        ]
      },
      {
        "id": 1310,
        "acId": "AC-08",
        "text": "Після прийняття, відхилення чи скасування комірник не редагує заявку; бекенд також це контролює.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1311,
        "acId": "AC-09",
        "text": "Відхилення без причини неможливе, комірник бачить збережену причину.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-007"
        ]
      },
      {
        "id": 1312,
        "acId": "AC-10",
        "text": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-007",
          "TC-TR-API-008",
          "TC-TR-UI-006"
        ]
      },
      {
        "id": 1313,
        "acId": "AC-11",
        "text": "Палети одного розміру й ваги групуються; різний розмір або вага дають окремі записи в таблиці.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1314,
        "acId": "AC-12",
        "text": "На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-005"
        ]
      },
      {
        "id": 1315,
        "acId": "AC-13",
        "text": "Дати у UI показані як ДД.ММ.РРРР.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1316,
        "acId": "AC-14",
        "text": "Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-009"
        ]
      },
      {
        "id": 1317,
        "acId": "AC-15",
        "text": "Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-006"
        ]
      },
      {
        "id": 1318,
        "acId": "AC-16",
        "text": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-010",
          "TC-TR-UI-010",
          "TC-TR-UI-011"
        ]
      },
      {
        "id": 1319,
        "acId": "AC-17",
        "text": "Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-004",
          "TC-TR-UI-008"
        ]
      },
      {
        "id": 1320,
        "acId": "AC-18",
        "text": "У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-009"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2985,
      "testId": "TC-TR-API-001",
      "title": "500 г × 600 = 300 кг; збереження та ізоляція складу",
      "description": "Клієнтський POST from/to,loadingDate,loadingTime,cargo[type,resourceId,pallets[count,palletSizeId,piecesPerPallet,weightManual]],comment. 600×500г=300кг/палета. GET snapshot; усі scoped inventory та журнали до/після незмінні.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#calculatedWeightPersistsWithoutInventoryEffects",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:40:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1304,
      "acId": "AC-02",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Клієнтський POST from/to,loadingDate,loadingTime,cargo[type,resourceId,pallets[count,palletSizeId,piecesPerPallet,weightManual]],comment. 600×500г=300кг/палета. GET snapshot; усі scoped inventory та журнали до/після незмінні.",
          "expectedText": "600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника."
        }
      ],
      "createdAt": "2026-12-17T11:21:46.754898",
      "updatedAt": "2026-12-17T11:44:20.098602"
    },
    {
      "id": 2986,
      "testId": "TC-TR-API-002",
      "title": "Обов’язкові поля й невалідний вантаж відхиляються",
      "description": "POST без кожного обов'язкового поля, з порожнім вантажем і негативними характеристиками. Контракт вимагає loadingDate/time; не погоджувати пропуск із реалізацією. Перевірити відсутність phantom через my list.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#requiredFieldsAndInvalidCargoAreRejected",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:26:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1303,
      "acId": "AC-01",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST без кожного обов'язкового поля, з порожнім вантажем і негативними характеристиками. Контракт вимагає loadingDate/time; не погоджувати пропуск із реалізацією. Перевірити відсутність phantom через my list.",
          "expectedText": "Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий."
        }
      ],
      "createdAt": "2026-12-17T11:21:47.086221",
      "updatedAt": "2026-12-17T11:32:13.362764"
    },
    {
      "id": 2987,
      "testId": "TC-TR-API-003",
      "title": "Ручна вага та повернення розрахунку",
      "description": "Ручні 250кг з weightManual=true, зміна pieces 600→800 з GET version. Вага незмінна. Replay weightManual=false повертає 400кг. Контрольний request незмінний.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#manualWeightSurvivesPiecesChangeAndResetRecalculates",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:26:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1305,
      "acId": "AC-03",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ручні 250кг з weightManual=true, зміна pieces 600→800 з GET version. Вага незмінна. Replay weightManual=false повертає 400кг. Контрольний request незмінний.",
          "expectedText": "Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу."
        }
      ],
      "createdAt": "2026-12-17T11:21:47.389881",
      "updatedAt": "2026-12-17T11:32:13.408862"
    },
    {
      "id": 2988,
      "testId": "TC-TR-API-004",
      "title": "Текстові місця, чотири типи вантажу, габарити й підсумки",
      "description": "Текстові місця/адреси, вантаж усіх типів; optional dimensions. GET точних сум ваги, палет, об'єму, найбільшої довжини. Довгомір із lengthCm у dims відхиляється.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#typedPlacesMixedCargoAndDimensionsPersist",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:27:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1319,
      "acId": "AC-17",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Текстові місця/адреси, вантаж усіх типів; optional dimensions. GET точних сум ваги, палет, об'єму, найбільшої довжини. Довгомір із lengthCm у dims відхиляється.",
          "expectedText": "Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні."
        }
      ],
      "createdAt": "2026-12-17T11:21:47.726407",
      "updatedAt": "2026-12-17T11:32:13.456422"
    },
    {
      "id": 2989,
      "testId": "TC-TR-API-005",
      "title": "Адреси без дублів та незмінність знімка після зміни довідників",
      "description": "Нова зовнішня адреса зберігається без дубля при whitespace/case; вибір наступною заявкою. PUT/DELETE адреси та зміна resource ваги не переписують поданий snapshot. Internal typed address ігнорується.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#addressesAndResourceChangesDoNotRewriteSubmittedSnapshot",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:40:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1309,
      "acId": "AC-07",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Нова зовнішня адреса зберігається без дубля при whitespace/case; вибір наступною заявкою. PUT/DELETE адреси та зміна resource ваги не переписують поданий snapshot. Internal typed address ігнорується.",
          "expectedText": "Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки."
        }
      ],
      "createdAt": "2026-12-17T11:21:48.052628",
      "updatedAt": "2026-12-17T11:44:20.147218"
    },
    {
      "id": 2990,
      "testId": "TC-TR-API-006",
      "title": "Права автора/логіста, життєвий цикл і причина відхилення",
      "description": "Keeper створює NEW, manager accept→complete та accept→cancel; keeper відхилення без reason не може обійти й після NEW не редагує. Own-only видимість і заборона manage у creator. Усі ролі на динамічних даних.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#rolesLifecycleAndDeclineReasonAreEnforced",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:26:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1317,
      "acId": "AC-15",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Keeper створює NEW, manager accept→complete та accept→cancel; keeper відхилення без reason не може обійти й після NEW не редагує. Own-only видимість і заборона manage у creator. Усі ролі на динамічних даних.",
          "expectedText": "Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права."
        }
      ],
      "createdAt": "2026-12-17T11:21:48.359112",
      "updatedAt": "2026-12-17T11:32:13.562157"
    },
    {
      "id": 2991,
      "testId": "TC-TR-API-007",
      "title": "Застаріле рішення не переписує відредаговану заявку",
      "description": "Arrange snapshot→update comment with version→replay accept/decline/cancel old version. Кожне рішення 409, GET не змінено. Sibling request незмінний.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#staleDecisionsCannotOverwriteEditedRequest",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:27:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1312,
      "acId": "AC-10",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Arrange snapshot→update comment with version→replay accept/decline/cancel old version. Кожне рішення 409, GET не змінено. Sibling request незмінний.",
          "expectedText": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни."
        }
      ],
      "createdAt": "2026-12-17T11:21:48.691126",
      "updatedAt": "2026-12-17T11:32:13.607657"
    },
    {
      "id": 2992,
      "testId": "TC-TR-API-008",
      "title": "Конкурентні редагування й рішення мають одного переможця",
      "description": "Два клієнти зі спільним snapshot, warmed session, barrier: update проти accept. Рівно один 200 та один 409, HTTP intervals overlap, GET без lost update/змішаного запису. Client overlap не доводить DB overlap.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#concurrentEditAndDecisionHaveOneWinner",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:26:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1312,
      "acId": "AC-10",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два клієнти зі спільним snapshot, warmed session, barrier: update проти accept. Рівно один 200 та один 409, HTTP intervals overlap, GET без lost update/змішаного запису. Client overlap не доводить DB overlap.",
          "expectedText": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни."
        }
      ],
      "createdAt": "2026-12-17T11:21:49.010852",
      "updatedAt": "2026-12-17T11:32:13.652483"
    },
    {
      "id": 2993,
      "testId": "TC-TR-API-009",
      "title": "Конкурентні сумісні заявки: унікальні номери та ізоляція",
      "description": "Concurrent creates: сумісні заявки з barrier зберігають унікальні номери та власні snapshots. Не впливають на inventory/relocations.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:46:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1316,
      "acId": "AC-14",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Concurrent creates: сумісні заявки з barrier зберігають унікальні номери та власні snapshots. Не впливають на inventory/relocations.",
          "expectedText": "Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані."
        }
      ],
      "createdAt": "2026-12-17T11:21:49.319542",
      "updatedAt": "2026-12-17T11:48:12.322857"
    },
    {
      "id": 2994,
      "testId": "TC-TR-API-010",
      "title": "Фільтри, лічильники, сортування та групування палет",
      "description": "Ізольований from/to фільтр, loadingBefore включно, cargoTypes, сортування nearest first, counters/totals і групування палет. Stock/catalog cargo options не змінюють залишки.\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java#managerFiltersCountersGroupingAndCargoOptions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:26:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1318,
      "acId": "AC-16",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ізольований from/to фільтр, loadingBefore включно, cargoTypes, сортування nearest first, counters/totals і групування палет. Stock/catalog cargo options не змінюють залишки.",
          "expectedText": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування."
        }
      ],
      "createdAt": "2026-12-17T11:21:49.677031",
      "updatedAt": "2026-12-17T11:32:13.74277"
    },
    {
      "id": 2995,
      "testId": "TC-TR-UI-001",
      "title": "Порожня форма підсвічує всі обов’язкові поля",
      "description": "Порожня форма: submit, підсвітка всіх mandatory полів, відсутність POST; screenshot до assert. Дата/час є обов'язковими за погодженим AC.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#missingFieldsAreHighlightedWithoutSubmitting",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:29:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1303,
      "acId": "AC-01",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Порожня форма: submit, підсвітка всіх mandatory полів, відсутність POST; screenshot до assert. Дата/час є обов'язковими за погодженим AC.",
          "expectedText": "Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий."
        }
      ],
      "createdAt": "2026-12-17T11:21:49.974114",
      "updatedAt": "2026-12-17T11:32:13.787338"
    },
    {
      "id": 2996,
      "testId": "TC-TR-UI-002",
      "title": "UI розрахунок, ручна вага, reset та збереження",
      "description": "Реальні input: ресурс 500г, 600 шт→300кг, ручна вага250, pieces800 не змінює; reset→400. Збереження реальним submit і повторний GET.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#palletWeightManualOverrideResetAndSave",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:42:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1305,
      "acId": "AC-03",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальні input: ресурс 500г, 600 шт→300кг, ручна вага250, pieces800 не змінює; reset→400. Збереження реальним submit і повторний GET.",
          "expectedText": "Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу."
        }
      ],
      "createdAt": "2026-12-17T11:21:50.280349",
      "updatedAt": "2026-12-17T11:44:20.240245"
    },
    {
      "id": 2997,
      "testId": "TC-TR-UI-003",
      "title": "Текстові місця й вантаж, збереження та формат дат",
      "description": "Вписати обидва місця/адреси й вантаж без довідника, тип OTHER, зберегти; GET snapshot точних текстів/ваги. UI date dd.MM.yyyy.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#typedPlacesAndCargoSubmitAndDatesUseDayFirst",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:42:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1306,
      "acId": "AC-04",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Вписати обидва місця/адреси й вантаж без довідника, тип OTHER, зберегти; GET snapshot точних текстів/ваги. UI date dd.MM.yyyy.",
          "expectedText": "Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці."
        }
      ],
      "createdAt": "2026-12-17T11:21:50.612603",
      "updatedAt": "2026-12-17T11:44:20.286126"
    },
    {
      "id": 2998,
      "testId": "TC-TR-UI-004",
      "title": "Адреса внутрішньої незмінна, зовнішня зберігається та підставляється",
      "description": "Internal address disabled; зовнішня нова адреса з UI submit доступна в наступній формі й підставляється як єдина. Не створювати дубль.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#internalAddressLockedAndExternalAddressReused",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:41:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1308,
      "acId": "AC-06",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Internal address disabled; зовнішня нова адреса з UI submit доступна в наступній формі й підставляється як єдина. Не створювати дубль.",
          "expectedText": "Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично."
        }
      ],
      "createdAt": "2026-12-17T11:21:50.926269",
      "updatedAt": "2026-12-17T11:44:20.330543"
    },
    {
      "id": 2999,
      "testId": "TC-TR-UI-005",
      "title": "Журнал, деталі, групування та планшет 744 px",
      "description": "Journal: own location filter, table hides cargo names; separate pallet groups for size/weight, details full cargo, actions above fold. Tablet 744px no horizontal overflow, fields/main buttons >=44px.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#managerGroupsDetailsAndTabletLayout",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:41:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1314,
      "acId": "AC-12",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Journal: own location filter, table hides cargo names; separate pallet groups for size/weight, details full cargo, actions above fold. Tablet 744px no horizontal overflow, fields/main buttons >=44px.",
          "expectedText": "На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px."
        }
      ],
      "createdAt": "2026-12-17T11:21:51.241561",
      "updatedAt": "2026-12-17T11:44:20.374524"
    },
    {
      "id": 3000,
      "testId": "TC-TR-UI-006",
      "title": "Конфлікт версії пропонує оновлену заявку",
      "description": "Manager відкрив snapshot; автор змінює заявку API із version; manager реально натискає accept. UI пропонує Переглянути оновлену, рішення не збережено; review оновлює деталі.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#staleManagerDecisionOffersUpdatedRequest",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:42:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1312,
      "acId": "AC-10",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Manager відкрив snapshot; автор змінює заявку API із version; manager реально натискає accept. UI пропонує Переглянути оновлену, рішення не збережено; review оновлює деталі.",
          "expectedText": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни."
        }
      ],
      "createdAt": "2026-12-17T11:21:51.591036",
      "updatedAt": "2026-12-17T11:44:20.418945"
    },
    {
      "id": 3001,
      "testId": "TC-TR-UI-007",
      "title": "Причина відхилення та підтвердження скасування",
      "description": "Decline dialog missing reason blocked; submit reason, own declined tab shows it. My NEW cancel requires confirmation; cancel dialog dismissal leaves persisted NEW.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#declineReasonVisibleAndCancellationRequiresConfirmation",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Відхилення без причини неможливе, комірник бачить збережену причину.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:46:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1311,
      "acId": "AC-09",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Decline dialog missing reason blocked; submit reason, own declined tab shows it. My NEW cancel requires confirmation; cancel dialog dismissal leaves persisted NEW.",
          "expectedText": "Відхилення без причини неможливе, комірник бачить збережену причину."
        }
      ],
      "createdAt": "2026-12-17T11:21:51.894633",
      "updatedAt": "2026-12-17T11:48:12.376216"
    },
    {
      "id": 3003,
      "testId": "TC-TR-UI-008",
      "title": "Діалог габаритів палет і довгоміру зберігає точні розміри",
      "description": "Діалог габаритів через піктограму: палета Д×Ш×В, LONG лише Ш×В, збереження кількох вантажів і repeated GET точних dims та totals.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#dimensionsDialogPersistsPalletAndLongCargo",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:41:13",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1319,
      "acId": "AC-17",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Діалог габаритів через піктограму: палета Д×Ш×В, LONG лише Ш×В, збереження кількох вантажів і repeated GET точних dims та totals.",
          "expectedText": "Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні."
        }
      ],
      "createdAt": "2026-12-17T11:27:10.944347",
      "updatedAt": "2026-12-17T11:44:20.522153"
    },
    {
      "id": 3004,
      "testId": "TC-TR-UI-009",
      "title": "Додавання, редагування та прибирання кількох адрес у UI",
      "description": "Реальні UI дії у діалозі зовнішньої локації: додати дві адреси, зберегти, змінити одну, прибрати другу, повторно відкрити та звірити API. Існуючий snapshot не переписується.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#multipleExternalAddressesCanBeManagedInDialog",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:42:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1320,
      "acId": "AC-18",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальні UI дії у діалозі зовнішньої локації: додати дві адреси, зберегти, змінити одну, прибрати другу, повторно відкрити та звірити API. Існуючий snapshot не переписується.",
          "expectedText": "У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються."
        }
      ],
      "createdAt": "2026-12-17T11:27:11.269942",
      "updatedAt": "2026-12-17T11:44:20.573516"
    },
    {
      "id": 3005,
      "testId": "TC-TR-UI-010",
      "title": "Фільтри всіх полів журналу та лічильники вкладок у UI",
      "description": "Реальні фільтри журналу from/to/type/loadingBefore, вкладки та counters; контрольна заявка з іншого from виключена. Дата межі включена; nearest first підтверджено API окремо.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#managerFiltersAndStatusCountersFollowUiActions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:41:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1318,
      "acId": "AC-16",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальні фільтри журналу from/to/type/loadingBefore, вкладки та counters; контрольна заявка з іншого from виключена. Дата межі включена; nearest first підтверджено API окремо.",
          "expectedText": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування."
        }
      ],
      "createdAt": "2026-12-17T11:27:11.587922",
      "updatedAt": "2026-12-17T11:44:20.61708"
    },
    {
      "id": 3008,
      "testId": "TC-TR-UI-011",
      "title": "Фільтр знаходить чинну локацію поза першими 100 записами",
      "description": "Відомий дефект: manager preload getLocations(size=100) обрізає довідник; UI пошук локальний і не знаходить чинну локацію поза першими100. Створити пізню за алфавітом owned location та її заявку, шукати в реальному фільтрі, очікувати доступну опцію.\nCode: src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#managerCanFilterLocationBeyondFirstHundred",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ізольовані динамічні локації, ресурс500г; ADMIN для arrange, явні ролі для RBAC.",
      "testData": null,
      "expectedResult": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування.",
      "tags": "transport,logistics,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-UI-011"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:41:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1318,
      "acId": "AC-16",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відомий дефект: manager preload getLocations(size=100) обрізає довідник; UI пошук локальний і не знаходить чинну локацію поза першими100. Створити пізню за алфавітом owned location та її заявку, шукати в реальному фільтрі, очікувати доступну опцію.",
          "expectedText": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування."
        }
      ],
      "createdAt": "2026-12-17T11:32:12.576866",
      "updatedAt": "2026-12-17T11:44:20.675399"
    }
  ],
  "runs": [
    {
      "id": 717,
      "url": "http://tcm.local/test-runs/717"
    },
    {
      "id": 720,
      "url": "http://tcm.local/test-runs/720"
    },
    {
      "id": 725,
      "url": "http://tcm.local/test-runs/725"
    },
    {
      "id": 726,
      "url": "http://tcm.local/test-runs/726"
    },
    {
      "id": 728,
      "url": "http://tcm.local/test-runs/728"
    }
  ],
  "verified": true
}
```
