# TCM before full execution import

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 219,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "title": "Improvement — документообіг накладних",
    "description": "Погоджений контракт 2026-12-08: будь-який порядок документа й товару, часткове покриття, комплекти, окреме закриття та виправлення. Уточнення 2026-12-14: ручна сума без ціни, пріоритет після повторного відкриття, автоматичний fallback.",
    "documentation": "# REQ-SUPPLIER-INVOICE-FLOW — Документообіг накладних\n\nПогоджений контракт користувача від 2026-12-08. Середовище перевірки ERP: dev.\n\nМета: комірник приймає ресурси й обладнання та прив’язує накладну незалежно від порядку їх надходження. Одна накладна покриває кілька надходжень у різні дні; користувач бачить зіставлення та наступні дії.\n\n## Критерії приймання\n\n- **AC-01. Разом.** У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.\n- **AC-02. Товар перший.** «Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.\n- **AC-03. Документ перший.** Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.\n- **AC-04. Розбіжності.** Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.\n- **AC-05. Комплекти.** Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.\n- **AC-06. Окреме закриття.** Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.\n- **AC-07. Перевідкриття.** На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.\n- **AC-08. Інтерфейс.** Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.\n- **AC-09. Поля рядка накладної.** На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.\n- **AC-10. Ручна сума.** Погоджений контракт 2026-12-14: під час створення та редагування можна вручну ввести суму позиції, зокрема `99.99` без ціни за одиницю. Ціна необов’язкова й залишається порожньою після збереження. До ручного введення діє автоматичний розрахунок кількість × ціна: `2 × 10.25 = 20.50`, після зміни кількості на `3` — `30.75`. Ручна сума `99.99` замінює автоматичну й має пріоритет над подальшими змінами кількості та ціни, включно з першим введенням ціни. Після збереження та повторного відкриття картка, форма редагування й API повертають ту саму суму та порожню ціну за її відсутності; пріоритет ручної суми зберігається. Цей контракт замінює формулювання AC-10 від 2026-12-11.\n\nДля AC-09 контракт доповнено 2026-12-11, для AC-10 — 2026-12-14. Приклади: код `00070196896`, од. `ящ.`, сорт `ІІ / А`, кількість `2`, ціна `10.25`, ручна сума `99.99`. Точні правила округлення, максимальна сума та обов'язковість суми окремо не задані; їх не вважаємо підтвердженими AC.\n\n### Деталізація AC-10 від 2026-12-14\n\n1. Створення й редагування без ціни: ручна сума `99.99` зберігається, ціна залишається порожньою.\n2. Без ручного вводу зміна кількості `2 → 3` за ціни `10.25` оновлює суму `20.50 → 30.75`.\n3. Ручне введення `99.99` замінює автоматичні `20.50`.\n4. Зміна кількості, перше введення та зміна ціни не перезаписують ручні `99.99`.\n5. Повторне відкриття картки/редактора й API підтверджують суму, порожню ціну та подальший пріоритет ручного вводу.\n\nAPI-контракт отриманого Forgejo develop використовує `manualSum` у запиті й відповіді та `sum` як підсумкову суму. Це технічне зіставлення полів, а не зміна бізнес-очікувань.\n\n## Ризики та перевірки\n\n### AC-11. Нова модель майна з рядка накладної\n\nУточнення сценарію редагування від 2026-12-16: чернетка з невідомою позицією та ще одним ресурсним рядком → картка → «Редагувати» → змінити невідому позицію на «Майно» → ввести нову назву → «Створити модель» → «Зберегти». UI та API мають успішно зберегти нову модель довідника й прив’язати її до того самого рядка. Бухгалтерська назва та інший рядок залишаються незмінними; повторне відкриття картки й редактора показує збережені дані. Обов’язкова регресія: `TC-SIF-API-026`, `TC-SIF-UI-017`.\n\nScope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.\n\nАвтоматизація AC-11: `TC-SIF-API-024…029`, `TC-SIF-UI-015…018` у чинних `SupplierInvoiceFlowApiTest` / `SupplierInvoiceFlowUiTest`. Ідентифікація виділена в окремі API/UI кейси, щоб дефект редактора не блокував її перевірку. План і фактичні докази: `docs/audits/2026-12-15/invoice-new-equipment-20261215-r1/`. Конкурентний сценарій обов'язковий через спільну унікальну назву; HTTP overlap не доводить перекриття транзакцій БД.\n\nОбов’язкові перегони: подвійне зіставлення спільного залишку, сумісні зіставлення, створення однакового supplier + number. HTTP-перекриття фіксується; воно не доводить одночасність транзакцій БД.\n\nПрава: ADMIN для arrange, окремий користувач з правами лише на створену локацію, anonymous. Дані мають унікальний маркер; cleanup скасовує власні внесені документи, видаляє чернетки й надходження, архівує власні довідники/локації та перевіряє GET. Скасовані накладні залишаються як історія тесту.\n\nКод ERP є доказом реалізації, не джерелом очікувань; розгорнута ревізія dev невідома. Зміни SUT не дозволені.\n",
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
      },
      {
        "id": 1218,
        "acId": "AC-11",
        "text": "Уточнення сценарію редагування від 2026-12-16: чернетка з невідомою позицією та ще одним ресурсним рядком → картка → «Редагувати» → змінити невідому позицію на «Майно» → ввести нову назву → «Створити модель» → «Зберегти». UI та API мають успішно зберегти нову модель довідника й прив’язати її до того самого рядка. Бухгалтерська назва та інший рядок залишаються незмінними; повторне відкриття картки й редактора показує збережені дані. Обов’язкова регресія: `TC-SIF-API-026`, `TC-SIF-UI-017`.\n\nScope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-024",
          "TC-SIF-API-025",
          "TC-SIF-API-026",
          "TC-SIF-API-027",
          "TC-SIF-API-028",
          "TC-SIF-API-029",
          "TC-SIF-UI-015",
          "TC-SIF-UI-016",
          "TC-SIF-UI-017",
          "TC-SIF-UI-018"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2703,
      "testId": "TC-SIF-API-001",
      "title": "Ресурси й накладна зберігаються разом",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#goodsAndInvoiceAreSavedTogether",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "CLOSED; matched=4; COVERED; оригінальна назва; sibling=0.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:56:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1161,
      "acId": "AC-01",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive multipart supplierInvoice + invoiceLineIndex; повторні GET invoice/documents/stock.",
          "expectedText": "CLOSED; matched=4; COVERED; оригінальна назва; sibling=0."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.000983",
      "updatedAt": "2026-12-15T14:05:16.823841"
    },
    {
      "id": 2704,
      "testId": "TC-SIF-API-002",
      "title": "Внесення з надходження одразу закриває обидва записи",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#invoiceFromReceiptClosesBothImmediately",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "CLOSED та COVERED; sourceReceipt правильний.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:27:50",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти 4 без документа; створити накладну sourceRelocationId; GET обох.",
          "expectedText": "CLOSED та COVERED; sourceReceipt правильний."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.191794",
      "updatedAt": "2026-12-11T15:05:30.023022"
    },
    {
      "id": 2705,
      "testId": "TC-SIF-API-003",
      "title": "Чернетка й приймання за накладною в різні дні",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#draftIsReadBackAndCoversReceiptsOnDifferentDays",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:56:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1163,
      "acId": "AC-03",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "DRAFT 8 → enter → receive 3 вчора → receive 5 сьогодні; GET після кожного.",
          "expectedText": "Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.351497",
      "updatedAt": "2026-12-15T14:05:16.871373"
    },
    {
      "id": 2706,
      "testId": "TC-SIF-API-004",
      "title": "Дубль з надходження незалежно від дати",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Дубль знайдений; 400/409; попередня накладна незмінна, кількість не покрита.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:26:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Документ три дні тому; duplicate без date; create sourceRelocationId з тим самим номером сьогодні.",
          "expectedText": "Дубль знайдений; 400/409; попередня накладна незмінна, кількість не покрита."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.5662",
      "updatedAt": "2026-12-11T15:06:25.651669"
    },
    {
      "id": 2707,
      "testId": "TC-SIF-API-005",
      "title": "Невідомий рядок, ідентифікація та звільнення зв’язку",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Оригінальна назва; NEEDS_IDENTIFICATION; 2/4; після unlink covered=0 available=4.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:43:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1164,
      "acId": "AC-04",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UNKNOWN → identify → match 2/4 → unlink; GET накладної, надходження й кандидатів.",
          "expectedText": "Оригінальна назва; NEEDS_IDENTIFICATION; 2/4; після unlink covered=0 available=4."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.776842",
      "updatedAt": "2026-12-11T15:06:53.284884"
    },
    {
      "id": 2708,
      "testId": "TC-SIF-API-006",
      "title": "Надходження закривається раніше накладної",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#receiptAndInvoiceCloseIndependently",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Receipt COVERED; invoice ENTERED matched=3; close відхилений без зміни стану.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:28:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1166,
      "acId": "AC-06",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 3; invoice 5 from receipt; explicit close; GET.",
          "expectedText": "Receipt COVERED; invoice ENTERED matched=3; close відхилений без зміни стану."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.976118",
      "updatedAt": "2026-12-11T15:07:21.151638"
    },
    {
      "id": 2709,
      "testId": "TC-SIF-API-007",
      "title": "Видалення після перевідкриття звільняє лише свій рядок",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED, released=2 і причина. Явний unlink фіксує MATCH_REMOVED (API-005).",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:57:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1167,
      "acId": "AC-07",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 5; match rows 2+3; close; reopen з причиною; UI-shaped positions лишає рядок 3, видаляє 2, додає UNKNOWN.",
          "expectedText": "Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED, released=2 і причина. Явний unlink фіксує MATCH_REMOVED (API-005)."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.142094",
      "updatedAt": "2026-12-15T14:05:16.91829"
    },
    {
      "id": 2710,
      "testId": "TC-SIF-API-008",
      "title": "Anonymous і користувач без документарних прав",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні. Повний PUT snapshot із manualSum=99.99 також відхилений для anonymous/scoped owner без зміни даних.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:56:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1168,
      "acId": "AC-08",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN arrange; anonymous GET; створений location owner на власній локації пробує cancel; GET. Anonymous і scoped owner також надсилають повний PUT snapshot із manualSum=99.99.",
          "expectedText": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.348947",
      "updatedAt": "2026-12-15T14:05:16.964839"
    },
    {
      "id": 2711,
      "testId": "TC-SIF-API-009",
      "title": "Конкурентне й сумісне покриття спільного надходження",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Рівно один конфліктний успіх; сумісні успішні; covered 4/5; stock=5; HTTP overlap>0.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:36:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти; barrier; 4+4 на 5; unlink; barrier 2+3 на 5; GET.",
          "expectedText": "Рівно один конфліктний успіх; сумісні успішні; covered 4/5; stock=5; HTTP overlap>0."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.53755",
      "updatedAt": "2026-12-11T15:07:21.911023"
    },
    {
      "id": 2715,
      "testId": "TC-SIF-API-010",
      "title": "Обладнання з serial і бухгалтерською назвою приймається разом",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#equipmentSerialAndAccountingNamePersistWithInvoice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "CLOSED; одна конкретна equipment ID у match та units; оригінальна назва.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:27:13",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1161,
      "acId": "AC-01",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Equipment receipts multipart з invoiceLineIndex і serial; GET invoice/documents.",
          "expectedText": "CLOSED; одна конкретна equipment ID у match та units; оригінальна назва."
        }
      ],
      "createdAt": "2026-12-08T08:16:33.842484",
      "updatedAt": "2026-12-11T15:07:22.912051"
    },
    {
      "id": 2716,
      "testId": "TC-SIF-API-011",
      "title": "Комплект зберігає версію шаблону та приймає пізню складову",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#kitUsesReceivedTemplateVersionAndClosesAfterLatePart",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Спочатку KIT_INCOMPLETE/ENTERED; після складової CLOSED; templateVersion=v1; PART_RECEIVED в історії.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-011"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T16:49:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1165,
      "acId": "AC-05",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Шаблон v1 з двома складовими; прийняти одну; створити v2 із третьою; прийняти пізню складову v1 до того самого kit.",
          "expectedText": "Спочатку KIT_INCOMPLETE/ENTERED; після складової CLOSED; templateVersion=v1; PART_RECEIVED в історії."
        }
      ],
      "createdAt": "2026-12-08T08:16:34.04535",
      "updatedAt": "2026-12-15T14:58:31.300912"
    },
    {
      "id": 2717,
      "testId": "TC-SIF-API-012",
      "title": "Комплект без шаблону дотримується погодженого складу",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Приймання дозволене; до повноти ENTERED; пізня складова закриває накладну.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:28:31",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1165,
      "acId": "AC-05",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти комплект без шаблону з погодженими двома частинами, одна пізніше; прийняти її в той самий kit.",
          "expectedText": "Приймання дозволене; до повноти ENTERED; пізня складова закриває накладну."
        }
      ],
      "createdAt": "2026-12-08T08:16:34.24974",
      "updatedAt": "2026-12-11T15:07:23.419942"
    },
    {
      "id": 2718,
      "testId": "TC-SIF-API-013",
      "title": "Конкурентне внесення одного номера не створює дубль",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentDuplicateCreationHasOnePersistedInvoice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; один 2xx, інший 400/409; рівно одна накладна; matched=covered=2.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-013"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:26:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти; однаковий snapshot; barrier create sourceRelocationId; GET registry/invoice/receipt.",
          "expectedText": "HTTP overlap>0; один 2xx, інший 400/409; рівно одна накладна; matched=covered=2."
        }
      ],
      "createdAt": "2026-12-08T08:16:34.436319",
      "updatedAt": "2026-12-11T15:07:23.652059"
    },
    {
      "id": 2723,
      "testId": "TC-SIF-API-014",
      "title": "Serial обирає конкретну раніше прийняту одиницю",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#serialSelectsOnlyTheRequestedPreviouslyReceivedUnit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "SERIAL кандидат B; invoice CLOSED; match лише B; A covered=0, B covered=1.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-014"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:29:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти дві одиниці однієї моделі; suggestions за serial B; внести накладну з цього надходження; GET.",
          "expectedText": "SERIAL кандидат B; invoice CLOSED; match лише B; A covered=0, B covered=1."
        }
      ],
      "createdAt": "2026-12-08T08:24:30.820426",
      "updatedAt": "2026-12-11T15:07:24.869993"
    },
    {
      "id": 2725,
      "testId": "TC-SIF-API-015",
      "title": "Неоднозначні одиниці однієї моделі вимагають підтвердження",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#ambiguousEquipmentRequiresUserConfirmationBeforeMatching",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "До підтвердження matched=0 і ENTERED; після ручного вибору зіставлено тільки вибрану одиницю.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-015"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:47:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти дві одиниці однієї моделі; накладна з надходження на одну без serial/inventory; GET; користувач обирає другу.",
          "expectedText": "До підтвердження matched=0 і ENTERED; після ручного вибору зіставлено тільки вибрану одиницю."
        }
      ],
      "createdAt": "2026-12-08T08:47:28.558574",
      "updatedAt": "2026-12-11T15:07:25.398661"
    },
    {
      "id": 2747,
      "testId": "TC-SIF-API-016",
      "title": "Код, одиниця документа, сорт та десяткова ціна зберігаються",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#documentFieldsAndDecimalPricePersistWithoutChangingCatalogue",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Точні значення збережені; початкові нулі та Unicode не втрачені; контрольний рядок, каталог і запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-016"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:32:13",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку з двома рядками; код 00070196896, од. ящ., сорт ІІ / А, ціна 1057800.50; повторний GET накладної, каталогу й залишків.",
          "expectedText": "Точні значення збережені; початкові нулі та Unicode не втрачені; контрольний рядок, каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:07:25.53698",
      "updatedAt": "2026-12-14T15:45:13.652178"
    },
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:32:53",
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
      "updatedAt": "2026-12-14T15:45:13.698263"
    },
    {
      "id": 2749,
      "testId": "TC-SIF-API-018",
      "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#editingDocumentFieldsPreservesMatchedReceiptAndSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Код/одиниця оновлені, сорт порожній; price, match ID/amount, covered=4 та stock=4 незмінні; sibling invoice незмінна.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-018"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:17:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 4; invoice from receipt; reopen; positions із збереженими id/kind/amount, новим кодом/одиницею й очищеним сортом; GET усіх сутностей.",
          "expectedText": "Код/одиниця оновлені, сорт порожній; price, match ID/amount, covered=4 та stock=4 незмінні; sibling invoice незмінна."
        }
      ],
      "createdAt": "2026-12-11T15:07:47.301133",
      "updatedAt": "2026-12-16T10:19:21.778311"
    },
    {
      "id": 2750,
      "testId": "TC-SIF-API-019",
      "title": "Необов’язкові поля та нульова ціна підтримуються",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#optionalDocumentFieldsAndZeroPriceRemainValid",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Без реквізитів збереження дозволене, поля порожні; нульова ціна збережена як 0; каталог і запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-019"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:33:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити два рядки: без нових реквізитів/ціни та з unitPrice=0; повторний GET.",
          "expectedText": "Без реквізитів збереження дозволене, поля порожні; нульова ціна збережена як 0; каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:08:15.025375",
      "updatedAt": "2026-12-14T15:45:13.791737"
    },
    {
      "id": 2752,
      "testId": "TC-SIF-API-020",
      "title": "Конкурентні правки реквізитів не втрачають дані",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні. Ручні суми 99.99/88.88 зберігаються разом із кодом переможця без змішування; незалежні накладні зберігають кожна свою суму.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-020"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:17:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти, barrier, одна версія positions, різні коди одного рядка; потім одночасні правки двох різних накладних; GET усіх записів. Обидва конкурентні payload містять різні manualSum=99.99/88.88; перевірити sum та manualSum переможця разом із кодом.",
          "expectedText": "HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:10:58.188515",
      "updatedAt": "2026-12-16T10:19:21.829595"
    },
    {
      "id": 2776,
      "testId": "TC-SIF-API-021",
      "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#manualSumWithoutPriceSurvivesCreateAndFullEdit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-021"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:40:14",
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
      "updatedAt": "2026-12-14T15:47:02.804022"
    },
    {
      "id": 2777,
      "testId": "TC-SIF-API-022",
      "title": "Автоматична сума оновлюється до ручного введення",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#automaticSumUpdatesUntilManualOverrideIsSaved",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-022"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:39:10",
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
      "updatedAt": "2026-12-14T15:47:02.849897"
    },
    {
      "id": 2778,
      "testId": "TC-SIF-API-023",
      "title": "Редагування суми перевідкритої позиції без ціни зберігає зіставлення",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#positionsManualSumWithoutPricePreservesCoverageAndSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-023"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:33:51",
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
      "updatedAt": "2026-12-14T15:45:13.993781"
    },
    {
      "id": 2831,
      "testId": "TC-SIF-API-024",
      "title": "Нова модель зберігається, наявна назва повторно використовується",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#newModelPersistsAndExistingNameIsReused",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Одна ACTIVE модель; обидві накладні посилаються на її ID; назва документа, serial та контрольний рядок збережені; запаси незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-024"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:11:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart draft із equipmentModelName і контрольним рядком; GET моделі й накладної; entered накладна з назвою в іншому регістрі та пробілами.",
          "expectedText": "Одна ACTIVE модель; обидві накладні посилаються на її ID; назва документа, serial та контрольний рядок збережені; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:48:16.955908",
      "updatedAt": "2026-12-16T10:14:52.464881"
    },
    {
      "id": 2832,
      "testId": "TC-SIF-API-025",
      "title": "Невалідні рядки не залишають моделей чи накладних",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#invalidNewModelRequestsAreAtomic",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Запити відхилені 4xx; нових моделей/накладних немає; архівний запис і контрольні дані незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-025"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:10:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Порожня назва; архівна власна модель; нова назва разом із невалідним другим рядком; після кожного GET каталогу/реєстру/контрольної накладної.",
          "expectedText": "Запити відхилені 4xx; нових моделей/накладних немає; архівний запис і контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:48:30.869426",
      "updatedAt": "2026-12-16T10:14:52.550824"
    },
    {
      "id": 2833,
      "testId": "TC-SIF-API-026",
      "title": "Редагування рядка прив’язує нову модель",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#editCreatesNewModelWithoutChangingSiblings",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-026"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:10:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку UNKNOWN та контрольний ресурсний рядок; отримати повний snapshot із GET; змінити тільки UNKNOWN на EQUIPMENT з equipmentModelName, equipmentModelId=null; PUT із id/version; повторний GET накладної та каталогу.",
          "expectedText": "Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:48:44.781824",
      "updatedAt": "2026-12-16T10:14:52.605492"
    },
    {
      "id": 2834,
      "testId": "TC-SIF-API-027",
      "title": "Конкурентні накладні не дублюють і не змішують моделі",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentNewModelNamesRemainUniqueAndIsolated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Обидві незалежні накладні збережені; спільна назва має один ID, різні — різні ID; payload не змішані; позитивний overlap у кожній фазі, контроль незмінний.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-027"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:09:27",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прогріти два API клієнти; barrier create двох різних накладних із однією новою назвою; повторити з двома різними назвами; зберегти інтервали HTTP, GET усіх успіхів та моделей.",
          "expectedText": "Обидві незалежні накладні збережені; спільна назва має один ID, різні — різні ID; payload не змішані; позитивний overlap у кожній фазі, контроль незмінний."
        }
      ],
      "createdAt": "2026-12-15T13:48:58.671892",
      "updatedAt": "2026-12-16T10:14:52.657447"
    },
    {
      "id": 2835,
      "testId": "TC-SIF-API-028",
      "title": "Нова назва не обходить права накладної",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#newModelNameCannotBypassInvoicePermissions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "401/403/404; жодної нової моделі чи накладної, контрольний snapshot і каталог/запаси незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-028"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:11:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює динамічні локації та контрольну накладну; anonymous і створений owner тільки recipient надсилають create з новою моделлю та update чужої накладної.",
          "expectedText": "401/403/404; жодної нової моделі чи накладної, контрольний snapshot і каталог/запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:49:12.559462",
      "updatedAt": "2026-12-16T10:14:52.709573"
    },
    {
      "id": 2839,
      "testId": "TC-SIF-API-029",
      "title": "Ідентифікація UNKNOWN створює нову модель",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#identifyCreatesNewModelWithoutChangingControlInvoice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Нова ACTIVE модель з правильним зв’язком; ті самі ID накладної/рядка та бухгалтерська назва; контрольний документ і запаси незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-029"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:10:25",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна контрольна накладна; UNKNOWN з бухгалтерською назвою → identify EQUIPMENT з новим equipmentModelName → повторний GET.",
          "expectedText": "Нова ACTIVE модель з правильним зв’язком; ті самі ID накладної/рядка та бухгалтерська назва; контрольний документ і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T14:01:28.770686",
      "updatedAt": "2026-12-16T10:14:52.760272"
    },
    {
      "id": 2712,
      "testId": "TC-SIF-UI-001",
      "title": "Чернетка створюється та відкривається з реєстру",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#draftCreatedThroughUiReopensFromRegistry",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:57:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1163,
      "acId": "AC-03",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма: supplier/service/UNKNOWN → save draft; реєстр → Відкрити накладну.",
          "expectedText": "DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.705188",
      "updatedAt": "2026-12-15T14:05:17.015857"
    },
    {
      "id": 2713,
      "testId": "TC-SIF-UI-002",
      "title": "Excel preview і підтвердження приймання з накладною",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#excelPreviewAndReceiveSaveInvoiceTogether",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:39:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1161,
      "acId": "AC-01",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальне завантаження XLSX → preview → source → apply → service → submit; GET.",
          "expectedText": "Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.904031",
      "updatedAt": "2026-12-11T15:07:22.420315"
    },
    {
      "id": 2714,
      "testId": "TC-SIF-UI-003",
      "title": "Додавання й видалення рядка на перевідкритій картці",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#reopenedCardSupportsAddingAndRemovingPositions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Обидві кнопки доступні; попередження про звільнення; matched/covered=0 після GET.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:41:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1167,
      "acId": "AC-07",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Картка → reopen з причиною → Додати позицію → save → Редагувати позиції → видалити покритий рядок → save.",
          "expectedText": "Обидві кнопки доступні; попередження про звільнення; matched/covered=0 після GET."
        }
      ],
      "createdAt": "2026-12-08T08:10:23.117873",
      "updatedAt": "2026-12-11T15:07:22.690448"
    },
    {
      "id": 2719,
      "testId": "TC-SIF-UI-004",
      "title": "Excel обладнання переносить serial і назви та зберігає накладну",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:39:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1161,
      "acId": "AC-01",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальний equipment XLSX upload; preview форми; дві serial/назви; service; submit; GET.",
          "expectedText": "Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:16:34.589898",
      "updatedAt": "2026-12-11T15:07:23.917175"
    },
    {
      "id": 2720,
      "testId": "TC-SIF-UI-005",
      "title": "Приймання з картки підставляє тільки залишок",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#receivingFromInvoicePrefillsOnlyOutstandingQuantity",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Номер підставлено; постачальник підставлено; кількість 5; та сама накладна CLOSED.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:45:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1163,
      "acId": "AC-03",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Invoice 8, прийнято 3; картка → Прийняти ресурси за накладною; submit 5; GET.",
          "expectedText": "Номер підставлено; постачальник підставлено; кількість 5; та сама накладна CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:16:34.794284",
      "updatedAt": "2026-12-11T15:07:24.173955"
    },
    {
      "id": 2721,
      "testId": "TC-SIF-UI-006",
      "title": "Контроль блокує дубль будь-якої дати з поверненням із preview",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Submit disabled; дубль іншої дати знайдений; повернення зберігає форму; з картки надходження є Внести накладну.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:38:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний supplier docsTracking; receive без документа; старіша накладна; Контроль → Внести → номер дубля → переглянути → назад; popup надходження.",
          "expectedText": "Submit disabled; дубль іншої дати знайдений; повернення зберігає форму; з картки надходження є Внести накладну."
        }
      ],
      "createdAt": "2026-12-08T08:24:30.42773",
      "updatedAt": "2026-12-11T15:07:24.404414"
    },
    {
      "id": 2722,
      "testId": "TC-SIF-UI-007",
      "title": "Реєстр показує чотири статуси, причину уваги й дію кожного рядка",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Чотири правильні українські статуси; кожен рядок має Відкрити накладну; UNKNOWN має Потрібна ідентифікація.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:40:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1168,
      "acId": "AC-08",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власні DRAFT/ENTERED UNKNOWN/CLOSED/CANCELLED; реєстр; фільтр маркером.",
          "expectedText": "Чотири правильні українські статуси; кожен рядок має Відкрити накладну; UNKNOWN має Потрібна ідентифікація."
        }
      ],
      "createdAt": "2026-12-08T08:24:30.62123",
      "updatedAt": "2026-12-11T15:07:24.64032"
    },
    {
      "id": 2724,
      "testId": "TC-SIF-UI-008",
      "title": "Склад комплекту й пізня складова в попапах із поверненням",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#kitCompositionPopupReturnsAndLatePartClosesInvoice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Видно обидві складові; cancel зберігає поточний попап; UI submit додає складову в той самий kit; invoice CLOSED.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T10:50:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1165,
      "acId": "AC-05",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти комплект за v1 з однією відкладеною складовою; картка → надходження → попап складу → пізня складова → cancel → повторити й submit.",
          "expectedText": "Видно обидві складові; cancel зберігає поточний попап; UI submit додає складову в той самий kit; invoice CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:47:28.377911",
      "updatedAt": "2026-12-11T15:07:25.123909"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:41:17",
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
      "updatedAt": "2026-12-14T15:47:02.950289"
    },
    {
      "id": 2753,
      "testId": "TC-SIF-UI-010",
      "title": "Картка та UI-редагування документарних реквізитів",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:34:54",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої накладної з надходження й контрольної накладної; картка показує код/од./сорт/ціну; reopen → Редагувати позиції → змінити код/од., очистити сорт → save → reload; GET.",
          "expectedText": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:13:45.125216",
      "updatedAt": "2026-12-14T15:45:14.08754"
    },
    {
      "id": 2754,
      "testId": "TC-SIF-UI-011",
      "title": "UI зберігає накладну з порожніми необов’язковими реквізитами",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#blankOptionalDocumentFieldsCanBeSavedThroughUi",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Збереження дозволене; реквізити порожні, ціна відсутня; у відповідних колонках картки прочерки; каталог і запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-011"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:34:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN: назва й кількість; код/од./сорт/ціна порожні; save draft; GET та повторне відкриття.",
          "expectedText": "Збереження дозволене; реквізити порожні, ціна відсутня; у відповідних колонках картки прочерки; каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:13:45.360031",
      "updatedAt": "2026-12-14T15:45:14.131916"
    },
    {
      "id": 2779,
      "testId": "TC-SIF-UI-012",
      "title": "Створення й редагування ручної суми без ціни",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#manualSumWithoutPricePersistsAcrossUiCreateAndEdit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-012"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:41:41",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN без ціни: sum=99.99 → save → картка → редагування; змінити кількість, вперше ввести ціну 10.25 та знову очистити її, sum залишається 99.99; потім sum=88.88 → save → повторне відкриття й GET.",
          "expectedText": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-14T15:28:17.703974",
      "updatedAt": "2026-12-14T15:47:02.997511"
    },
    {
      "id": 2780,
      "testId": "TC-SIF-UI-013",
      "title": "UI автоматично перераховує суму до ручного введення",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#automaticSumRecalculatesThroughUiAndAfterReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-013"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:34:08",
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
      "updatedAt": "2026-12-14T15:45:14.227455"
    },
    {
      "id": 2781,
      "testId": "TC-SIF-UI-014",
      "title": "Редактор позицій дозволяє ввести суму без ціни",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#positionsDialogSavesManualSumWithoutPrice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольна накладна, covered=2 та stock=2 незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-014"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T17:42:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої позиції з надходження без ціни; картка → перевідкрити з причиною → Редагувати позиції → sum=99.99 → save → reload → знову редактор; GET.",
          "expectedText": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольна накладна, covered=2 та stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-14T15:28:18.084731",
      "updatedAt": "2026-12-14T15:47:03.056342"
    },
    {
      "id": 2836,
      "testId": "TC-SIF-UI-015",
      "title": "Модель створюється у формі накладної й відкривається повторно",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#newModelCanBeCreatedAndReopenedThroughInvoiceUi",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Одна ACTIVE модель після save; ENTERED; та сама назва/ID, бухгалтерська назва, serial і кількість після повторного відкриття; до save моделі немає.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-015"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:13:27",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реєстр → нова накладна → Майно → пошук унікальної назви → Створити модель → badge нова; до save перевірити відсутність моделі; прикріпити PNG → Внести → реєстр → картка → редактор.",
          "expectedText": "Одна ACTIVE модель після save; ENTERED; та сама назва/ID, бухгалтерська назва, serial і кількість після повторного відкриття; до save моделі немає."
        }
      ],
      "createdAt": "2026-12-15T13:49:26.441634",
      "updatedAt": "2026-12-16T10:14:52.81049"
    },
    {
      "id": 2837,
      "testId": "TC-SIF-UI-016",
      "title": "Скасування нової моделі не створює записів; наявний вибір працює",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Скасована назва не збережена, накладна не створена; опція створення для точного активного збігу відсутня; DRAFT використовує наявний ID без дубля.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-016"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:12:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна наявна модель; форма з другою новою назвою → Створити → Скасувати → GET; нова форма → пошук наявної → вибір → save draft → повторне відкриття.",
          "expectedText": "Скасована назва не збережена, накладна не створена; опція створення для точного активного збігу відсутня; DRAFT використовує наявний ID без дубля."
        }
      ],
      "createdAt": "2026-12-15T13:49:40.348903",
      "updatedAt": "2026-12-16T10:14:52.861306"
    },
    {
      "id": 2838,
      "testId": "TC-SIF-UI-017",
      "title": "Редагування створює модель реальними UI діями",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#editNewModelThroughInvoiceUi",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-017"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:18:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку UNKNOWN з оригінальною бухгалтерською назвою та ресурсним рядком; відкрити картку й редактор; змінити вид на Майно, ввести нову назву й вибрати Створити модель; зберегти; повторно відкрити картку та редактор.",
          "expectedText": "Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:49:54.21011",
      "updatedAt": "2026-12-16T10:19:21.883756"
    },
    {
      "id": 2840,
      "testId": "TC-SIF-UI-018",
      "title": "Ідентифікація створює модель реальними UI діями",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#identifyNewModelThroughInvoiceUi",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.",
      "testData": null,
      "expectedResult": "Зв’язок із новою ACTIVE моделлю збережений; бухгалтерська назва та ID рядка незмінні; контрольна накладна й запаси незмінні.",
      "tags": "supplier-invoice,new-model,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-018"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:13:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UNKNOWN → картка → Визначити → Майно → пошук нової назви → Створити модель → submit/reload.",
          "expectedText": "Зв’язок із новою ACTIVE моделлю збережений; бухгалтерська назва та ID рядка незмінні; контрольна накладна й запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T14:01:42.630842",
      "updatedAt": "2026-12-16T10:14:52.965811"
    }
  ],
  "expectedCount": 47,
  "missing": [],
  "automationMissing": []
}
```
