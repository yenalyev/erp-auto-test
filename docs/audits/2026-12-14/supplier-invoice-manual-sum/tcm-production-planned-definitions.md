# TCM readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 219,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "title": "Improvement — документообіг накладних",
    "description": "Погоджений контракт 2026-12-08: будь-який порядок документа й товару, часткове покриття, комплекти, окреме закриття та виправлення. Уточнення 2026-12-14: ручна сума без ціни, пріоритет після повторного відкриття, автоматичний fallback.",
    "documentation": "# REQ-SUPPLIER-INVOICE-FLOW — Документообіг накладних\n\nПогоджений контракт користувача від 2026-12-08. Середовище перевірки ERP: dev.\n\nМета: комірник приймає ресурси й обладнання та прив’язує накладну незалежно від порядку їх надходження. Одна накладна покриває кілька надходжень у різні дні; користувач бачить зіставлення та наступні дії.\n\n## Критерії приймання\n\n- **AC-01. Разом.** У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.\n- **AC-02. Товар перший.** «Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.\n- **AC-03. Документ перший.** Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.\n- **AC-04. Розбіжності.** Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.\n- **AC-05. Комплекти.** Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.\n- **AC-06. Окреме закриття.** Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.\n- **AC-07. Перевідкриття.** На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.\n- **AC-08. Інтерфейс.** Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.\n- **AC-09. Поля рядка накладної.** На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.\n- **AC-10. Ручна сума.** Погоджений контракт 2026-12-14: під час створення та редагування можна вручну ввести суму позиції, зокрема `99.99` без ціни за одиницю. Ціна необов’язкова й залишається порожньою після збереження. До ручного введення діє автоматичний розрахунок кількість × ціна: `2 × 10.25 = 20.50`, після зміни кількості на `3` — `30.75`. Ручна сума `99.99` замінює автоматичну й має пріоритет над подальшими змінами кількості та ціни, включно з першим введенням ціни. Після збереження та повторного відкриття картка, форма редагування й API повертають ту саму суму та порожню ціну за її відсутності; пріоритет ручної суми зберігається. Цей контракт замінює формулювання AC-10 від 2026-12-11.\n\nДля AC-09 контракт доповнено 2026-12-11, для AC-10 — 2026-12-14. Приклади: код `00070196896`, од. `ящ.`, сорт `ІІ / А`, кількість `2`, ціна `10.25`, ручна сума `99.99`. Точні правила округлення, максимальна сума та обов'язковість суми окремо не задані; їх не вважаємо підтвердженими AC.\n\n### Деталізація AC-10 від 2026-12-14\n\n1. Створення й редагування без ціни: ручна сума `99.99` зберігається, ціна залишається порожньою.\n2. Без ручного вводу зміна кількості `2 → 3` за ціни `10.25` оновлює суму `20.50 → 30.75`.\n3. Ручне введення `99.99` замінює автоматичні `20.50`.\n4. Зміна кількості, перше введення та зміна ціни не перезаписують ручні `99.99`.\n5. Повторне відкриття картки/редактора й API підтверджують суму, порожню ціну та подальший пріоритет ручного вводу.\n\nAPI-контракт отриманого Forgejo develop використовує `manualSum` у запиті й відповіді та `sum` як підсумкову суму. Це технічне зіставлення полів, а не зміна бізнес-очікувань.\n\n## Ризики та перевірки\n\nОбов’язкові перегони: подвійне зіставлення спільного залишку, сумісні зіставлення, створення однакового supplier + number. HTTP-перекриття фіксується; воно не доводить одночасність транзакцій БД.\n\nПрава: ADMIN для arrange, окремий користувач з правами лише на створену локацію, anonymous. Дані мають унікальний маркер; cleanup скасовує власні внесені документи, видаляє чернетки й надходження, архівує власні довідники/локації та перевіряє GET. Скасовані накладні залишаються як історія тесту.\n\nКод ERP є доказом реалізації, не джерелом очікувань; розгорнута ревізія dev невідома. Зміни SUT не дозволені.\n",
    "module": "SUPPLIER",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1161,
        "acId": "AC-01",
        "text": "У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-001",
          "TC-SIF-API-010",
          "TC-SIF-UI-002",
          "TC-SIF-UI-004"
        ]
      },
      {
        "id": 1162,
        "acId": "AC-02",
        "text": "«Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-002",
          "TC-SIF-API-004",
          "TC-SIF-API-009",
          "TC-SIF-API-013",
          "TC-SIF-API-014",
          "TC-SIF-API-015",
          "TC-SIF-UI-006"
        ]
      },
      {
        "id": 1163,
        "acId": "AC-03",
        "text": "Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-003",
          "TC-SIF-UI-001",
          "TC-SIF-UI-005"
        ]
      },
      {
        "id": 1164,
        "acId": "AC-04",
        "text": "Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-005"
        ]
      },
      {
        "id": 1165,
        "acId": "AC-05",
        "text": "Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-011",
          "TC-SIF-API-012",
          "TC-SIF-UI-008"
        ]
      },
      {
        "id": 1166,
        "acId": "AC-06",
        "text": "Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-006"
        ]
      },
      {
        "id": 1167,
        "acId": "AC-07",
        "text": "На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-007",
          "TC-SIF-UI-003"
        ]
      },
      {
        "id": 1168,
        "acId": "AC-08",
        "text": "Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-008",
          "TC-SIF-UI-007"
        ]
      },
      {
        "id": 1179,
        "acId": "AC-09",
        "text": "На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-016",
          "TC-SIF-API-018",
          "TC-SIF-API-019",
          "TC-SIF-API-020",
          "TC-SIF-UI-010",
          "TC-SIF-UI-011"
        ]
      },
      {
        "id": 1180,
        "acId": "AC-10",
        "text": "Погоджений контракт 2026-12-14: під час створення та редагування можна вручну ввести суму позиції, зокрема `99.99` без ціни за одиницю. Ціна необов’язкова й залишається порожньою після збереження. До ручного введення діє автоматичний розрахунок кількість × ціна: `2 × 10.25 = 20.50`, після зміни кількості на `3` — `30.75`. Ручна сума `99.99` замінює автоматичну й має пріоритет над подальшими змінами кількості та ціни, включно з першим введенням ціни. Після збереження та повторного відкриття картка, форма редагування й API повертають ту саму суму та порожню ціну за її відсутності; пріоритет ручної суми зберігається. Цей контракт замінює формулювання AC-10 від 2026-12-11.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-017",
          "TC-SIF-API-021",
          "TC-SIF-API-022",
          "TC-SIF-API-023",
          "TC-SIF-UI-009",
          "TC-SIF-UI-012",
          "TC-SIF-UI-013",
          "TC-SIF-UI-014"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2748,
      "testId": "TC-SIF-API-017",
      "title": "Ручна сума має пріоритет над ціною",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#manualSumIsPersistedInsteadOfRecalculated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum=manualSum=99.99, amount=2, unitPrice=10.25; сусідні дані незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-017"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T13:48:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart create amount=2, unitPrice=10.25, manualSum=99.99; повторний GET та контрольна накладна.",
          "expectedText": "sum=manualSum=99.99, amount=2, unitPrice=10.25; сусідні дані незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:07:25.726075",
      "updatedAt": "2026-12-14T15:28:16.699014"
    },
    {
      "id": 2776,
      "testId": "TC-SIF-API-021",
      "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#manualSumWithoutPriceSurvivesCreateAndFullEdit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити без ціни з manualSum=99.99; GET; реальний повний snapshot PUT з id/version, новою кількістю; потім перше введення та зміна ціни, кожного разу GET.",
          "expectedText": "До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні."
        }
      ],
      "createdAt": "2026-12-14T15:28:16.888773",
      "updatedAt": "2026-12-14T15:28:16.914574"
    },
    {
      "id": 2777,
      "testId": "TC-SIF-API-022",
      "title": "Автоматична сума оновлюється до ручного введення",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#automaticSumUpdatesUntilManualOverrideIsSaved",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Create 2×10.25 без manualSum; GET; snapshot PUT amount=3; GET; manualSum=99.99; GET; PUT amount=4/price=5 з відновленим snapshot.",
          "expectedText": "sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний."
        }
      ],
      "createdAt": "2026-12-14T15:28:17.092461",
      "updatedAt": "2026-12-14T15:28:17.116139"
    },
    {
      "id": 2778,
      "testId": "TC-SIF-API-023",
      "title": "Редагування суми перевідкритої позиції без ціни зберігає зіставлення",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#positionsManualSumWithoutPricePreservesCoverageAndSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Накладна з надходження з двома рядками й без ціни; reopen; positions snapshot з manualSum=99.99 для першого; повторний GET.",
          "expectedText": "sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні."
        }
      ],
      "createdAt": "2026-12-14T15:28:17.281709",
      "updatedAt": "2026-12-14T15:28:17.309317"
    },
    {
      "id": 2751,
      "testId": "TC-SIF-UI-009",
      "title": "Ручна сума замінює автоматичну та переживає зміни й повторне відкриття",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#manualSumCanBeEnteredAndSurvivesSaveAndReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Поле editable; ручна сума 99.99 на всіх кроках, у картці та GET; manualSum=99.99 після save/reopen.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T13:49:54",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма 2×10.25 → manual 99.99 → amount=3/price=5 → save; реєстр → картка → редагування → amount=4/price=7 → save; GET.",
          "expectedText": "Поле editable; ручна сума 99.99 на всіх кроках, у картці та GET; manualSum=99.99 після save/reopen."
        }
      ],
      "createdAt": "2026-12-11T15:08:42.760489",
      "updatedAt": "2026-12-14T15:28:17.563561"
    },
    {
      "id": 2779,
      "testId": "TC-SIF-UI-012",
      "title": "Створення й редагування ручної суми без ціни",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#manualSumWithoutPricePersistsAcrossUiCreateAndEdit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN без ціни: sum=99.99 → save → картка → редагування; змінити кількість, потім sum=88.88 → save → повторне відкриття й GET.",
          "expectedText": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-14T15:28:17.703974",
      "updatedAt": "2026-12-14T15:28:17.721758"
    },
    {
      "id": 2780,
      "testId": "TC-SIF-UI-013",
      "title": "UI автоматично перераховує суму до ручного введення",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#automaticSumRecalculatesThroughUiAndAfterReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма: amount=2, price=10.25, sum не вводити; amount=3 → save; картка → редагування → amount=4 → save; GET.",
          "expectedText": "Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі."
        }
      ],
      "createdAt": "2026-12-14T15:28:17.881541",
      "updatedAt": "2026-12-14T15:28:17.904255"
    },
    {
      "id": 2781,
      "testId": "TC-SIF-UI-014",
      "title": "Редактор позицій дозволяє ввести суму без ціни",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#positionsDialogSavesManualSumWithoutPrice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольний рядок незмінний.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange внесеної позиції без ціни; картка → Редагувати позиції → sum=99.99 → save → reload → знову редактор; GET.",
          "expectedText": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольний рядок незмінний."
        }
      ],
      "createdAt": "2026-12-14T15:28:18.084731",
      "updatedAt": "2026-12-14T15:28:18.11091"
    }
  ],
  "verification": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-10"
      ]
    },
    "testCases": {
      "created": [
        "TC-SIF-API-021",
        "TC-SIF-API-022",
        "TC-SIF-API-023",
        "TC-SIF-UI-012",
        "TC-SIF-UI-013",
        "TC-SIF-UI-014"
      ],
      "updated": [
        "TC-SIF-API-017",
        "TC-SIF-UI-009"
      ]
    },
    "verification": {
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 5384,
      "documentationSha256": "1ab6f52c645ba1a466cddf212136d6f0e5a2de18bfc558d028521f58c94f3614",
      "sourceDocumentationSha256": "1ab6f52c645ba1a466cddf212136d6f0e5a2de18bfc558d028521f58c94f3614",
      "requiredAcPresent": true,
      "managedAcCount": 1,
      "managedCaseCount": 8,
      "automatedCaseCount": 2,
      "manualCaseCount": 6,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-SIF-API-017": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-017"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-021": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "DRAFT",
          "apiAutomationIds": [],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-022": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "DRAFT",
          "apiAutomationIds": [],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-023": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "DRAFT",
          "apiAutomationIds": [],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-UI-009": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-009"
          ],
          "stepCount": 1
        },
        "TC-SIF-UI-012": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "DRAFT",
          "apiAutomationIds": [],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-UI-013": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "DRAFT",
          "apiAutomationIds": [],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-UI-014": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-10",
          "status": "DRAFT",
          "apiAutomationIds": [],
          "uiAutomationIds": [],
          "stepCount": 1
        }
      }
    }
  },
  "verified": true
}
```
