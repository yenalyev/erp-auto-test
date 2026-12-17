# TCM before full execution import

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 149,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "title": "Improvement — документообіг накладних",
    "description": "Погоджений контракт 2026-12-08: будь-який порядок документа й товару, часткове покриття, комплекти, окреме закриття та виправлення. Доповнення 2026-12-11: реквізити рядків та сума, що вводиться вручну.",
    "documentation": "# REQ-SUPPLIER-INVOICE-FLOW — Документообіг накладних\n\nПогоджений контракт користувача від 2026-12-08. Середовище перевірки ERP: dev.\n\nМета: комірник приймає ресурси й обладнання та прив’язує накладну незалежно від порядку їх надходження. Одна накладна покриває кілька надходжень у різні дні; користувач бачить зіставлення та наступні дії.\n\n## Критерії приймання\n\n- **AC-01. Разом.** У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.\n- **AC-02. Товар перший.** «Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.\n- **AC-03. Документ перший.** Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.\n- **AC-04. Розбіжності.** Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.\n- **AC-05. Комплекти.** Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.\n- **AC-06. Окреме закриття.** Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.\n- **AC-07. Перевідкриття.** На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.\n- **AC-08. Інтерфейс.** Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.\n- **AC-09. Поля рядка накладної.** На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.\n- **AC-10. Ручна сума.** Погоджений контракт 2026-12-14: під час створення та редагування можна вручну ввести суму позиції, зокрема `99.99` без ціни за одиницю. Ціна необов’язкова й залишається порожньою після збереження. До ручного введення діє автоматичний розрахунок кількість × ціна: `2 × 10.25 = 20.50`, після зміни кількості на `3` — `30.75`. Ручна сума `99.99` замінює автоматичну й має пріоритет над подальшими змінами кількості та ціни, включно з першим введенням ціни. Після збереження та повторного відкриття картка, форма редагування й API повертають ту саму суму та порожню ціну за її відсутності; пріоритет ручної суми зберігається. Цей контракт замінює формулювання AC-10 від 2026-12-11.\n\nДля AC-09 контракт доповнено 2026-12-11, для AC-10 — 2026-12-14. Приклади: код `00070196896`, од. `ящ.`, сорт `ІІ / А`, кількість `2`, ціна `10.25`, ручна сума `99.99`. Точні правила округлення, максимальна сума та обов'язковість суми окремо не задані; їх не вважаємо підтвердженими AC.\n\n### Деталізація AC-10 від 2026-12-14\n\n1. Створення й редагування без ціни: ручна сума `99.99` зберігається, ціна залишається порожньою.\n2. Без ручного вводу зміна кількості `2 → 3` за ціни `10.25` оновлює суму `20.50 → 30.75`.\n3. Ручне введення `99.99` замінює автоматичні `20.50`.\n4. Зміна кількості, перше введення та зміна ціни не перезаписують ручні `99.99`.\n5. Повторне відкриття картки/редактора й API підтверджують суму, порожню ціну та подальший пріоритет ручного вводу.\n\nAPI-контракт отриманого Forgejo develop використовує `manualSum` у запиті й відповіді та `sum` як підсумкову суму. Це технічне зіставлення полів, а не зміна бізнес-очікувань.\n\n## Ризики та перевірки\n\n### AC-11. Нова модель майна з рядка накладної\n\nУточнення сценарію редагування від 2026-12-16: чернетка з невідомою позицією та ще одним ресурсним рядком → картка → «Редагувати» → змінити невідому позицію на «Майно» → ввести нову назву → «Створити модель» → «Зберегти». UI та API мають успішно зберегти нову модель довідника й прив’язати її до того самого рядка. Бухгалтерська назва та інший рядок залишаються незмінними; повторне відкриття картки й редактора показує збережені дані. Обов’язкова регресія: `TC-SIF-API-026`, `TC-SIF-UI-017`.\n\nScope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.\n\nАвтоматизація AC-11: `TC-SIF-API-024…029`, `TC-SIF-UI-015…018` у чинних `SupplierInvoiceFlowApiTest` / `SupplierInvoiceFlowUiTest`. Ідентифікація виділена в окремі API/UI кейси, щоб дефект редактора не блокував її перевірку. План і фактичні докази: `docs/audits/2026-12-15/invoice-new-equipment-20261215-r1/`. Конкурентний сценарій обов'язковий через спільну унікальну назву; HTTP overlap не доводить перекриття транзакцій БД.\n\nОбов’язкові перегони: подвійне зіставлення спільного залишку, сумісні зіставлення, створення однакового supplier + number. HTTP-перекриття фіксується; воно не доводить одночасність транзакцій БД.\n\nПрава: ADMIN для arrange, окремий користувач з правами лише на створену локацію, anonymous. Дані мають унікальний маркер; cleanup скасовує власні внесені документи, видаляє чернетки й надходження, архівує власні довідники/локації та перевіряє GET. Скасовані накладні залишаються як історія тесту.\n\nКод ERP є доказом реалізації, не джерелом очікувань; розгорнута ревізія dev невідома. Зміни SUT не дозволені.\n",
    "module": "SUPPLIER",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 702,
        "acId": "AC-01",
        "text": "У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.",
        "featureDbId": 149,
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
        "id": 703,
        "acId": "AC-02",
        "text": "«Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.",
        "featureDbId": 149,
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
        "id": 704,
        "acId": "AC-03",
        "text": "Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.",
        "featureDbId": 149,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-003",
          "TC-SIF-UI-001",
          "TC-SIF-UI-005"
        ]
      },
      {
        "id": 705,
        "acId": "AC-04",
        "text": "Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.",
        "featureDbId": 149,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-005"
        ]
      },
      {
        "id": 706,
        "acId": "AC-05",
        "text": "Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.",
        "featureDbId": 149,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-011",
          "TC-SIF-API-012",
          "TC-SIF-UI-008"
        ]
      },
      {
        "id": 707,
        "acId": "AC-06",
        "text": "Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.",
        "featureDbId": 149,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-006"
        ]
      },
      {
        "id": 708,
        "acId": "AC-07",
        "text": "На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.",
        "featureDbId": 149,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-007",
          "TC-SIF-UI-003"
        ]
      },
      {
        "id": 709,
        "acId": "AC-08",
        "text": "Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.",
        "featureDbId": 149,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-API-008",
          "TC-SIF-UI-007"
        ]
      },
      {
        "id": 729,
        "acId": "AC-09",
        "text": "На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.",
        "featureDbId": 149,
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
        "id": 730,
        "acId": "AC-10",
        "text": "Останнє явне уточнення користувача 2026-12-11: «сума має вводитися вручну». Сума рядка доступна для введення; після збереження та повторного відкриття зберігається введене значення, зокрема відмінне від кількість × ціна. Зміна кількості або ціни не повинна підміняти вже введену суму. Попереднє погодження автоматичного розрахунку скасовано цим уточненням.",
        "featureDbId": 149,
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
        "id": 763,
        "acId": "AC-11",
        "text": "Уточнення сценарію редагування від 2026-12-16: чернетка з невідомою позицією та ще одним ресурсним рядком → картка → «Редагувати» → змінити невідому позицію на «Майно» → ввести нову назву → «Створити модель» → «Зберегти». UI та API мають успішно зберегти нову модель довідника й прив’язати її до того самого рядка. Бухгалтерська назва та інший рядок залишаються незмінними; повторне відкриття картки й редактора показує збережені дані. Обов’язкова регресія: `TC-SIF-API-026`, `TC-SIF-UI-017`.\n\nScope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.",
        "featureDbId": 149,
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
      "id": 1631,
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
      "acceptanceCriterionId": 702,
      "acId": "AC-01",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive multipart supplierInvoice + invoiceLineIndex; повторні GET invoice/documents/stock.",
          "expectedText": "CLOSED; matched=4; COVERED; оригінальна назва; sibling=0."
        }
      ],
      "createdAt": "2026-12-08T08:10:59.269822",
      "updatedAt": "2026-12-15T14:03:58.052145"
    },
    {
      "id": 1632,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти 4 без документа; створити накладну sourceRelocationId; GET обох.",
          "expectedText": "CLOSED та COVERED; sourceReceipt правильний."
        }
      ],
      "createdAt": "2026-12-08T08:11:03.487105",
      "updatedAt": "2026-12-08T08:48:17.687729"
    },
    {
      "id": 1633,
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
      "acceptanceCriterionId": 704,
      "acId": "AC-03",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "DRAFT 8 → enter → receive 3 вчора → receive 5 сьогодні; GET після кожного.",
          "expectedText": "Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED."
        }
      ],
      "createdAt": "2026-12-08T08:11:07.666745",
      "updatedAt": "2026-12-15T14:03:58.09197"
    },
    {
      "id": 1634,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Документ три дні тому; duplicate без date; create sourceRelocationId з тим самим номером сьогодні.",
          "expectedText": "Дубль знайдений; 400/409; попередня накладна незмінна, кількість не покрита."
        }
      ],
      "createdAt": "2026-12-08T08:11:11.829451",
      "updatedAt": "2026-12-08T08:48:26.059185"
    },
    {
      "id": 1635,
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
      "acceptanceCriterionId": 705,
      "acId": "AC-04",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UNKNOWN → identify → match 2/4 → unlink; GET накладної, надходження й кандидатів.",
          "expectedText": "Оригінальна назва; NEEDS_IDENTIFICATION; 2/4; після unlink covered=0 available=4."
        }
      ],
      "createdAt": "2026-12-08T08:11:15.988244",
      "updatedAt": "2026-12-08T08:49:36.758676"
    },
    {
      "id": 1636,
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
      "acceptanceCriterionId": 707,
      "acId": "AC-06",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 3; invoice 5 from receipt; explicit close; GET.",
          "expectedText": "Receipt COVERED; invoice ENTERED matched=3; close відхилений без зміни стану."
        }
      ],
      "createdAt": "2026-12-08T08:11:20.18696",
      "updatedAt": "2026-12-08T08:48:34.433812"
    },
    {
      "id": 1637,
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
      "acceptanceCriterionId": 708,
      "acId": "AC-07",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 5; match rows 2+3; close; reopen з причиною; UI-shaped positions лишає рядок 3, видаляє 2, додає UNKNOWN.",
          "expectedText": "Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED, released=2 і причина. Явний unlink фіксує MATCH_REMOVED (API-005)."
        }
      ],
      "createdAt": "2026-12-08T08:11:24.423377",
      "updatedAt": "2026-12-15T14:03:58.128478"
    },
    {
      "id": 1638,
      "testId": "TC-SIF-API-008",
      "title": "Anonymous і користувач без документарних прав",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні.",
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
      "acceptanceCriterionId": 709,
      "acId": "AC-08",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN arrange; anonymous GET; створений location owner на власній локації пробує cancel; GET.",
          "expectedText": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні."
        }
      ],
      "createdAt": "2026-12-08T08:11:28.669614",
      "updatedAt": "2026-12-15T14:03:58.165219"
    },
    {
      "id": 1639,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти; barrier; 4+4 на 5; unlink; barrier 2+3 на 5; GET.",
          "expectedText": "Рівно один конфліктний успіх; сумісні успішні; covered 4/5; stock=5; HTTP overlap>0."
        }
      ],
      "createdAt": "2026-12-08T08:11:32.883997",
      "updatedAt": "2026-12-08T08:48:46.905185"
    },
    {
      "id": 1643,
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
      "acceptanceCriterionId": 702,
      "acId": "AC-01",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Equipment receipts multipart з invoiceLineIndex і serial; GET invoice/documents.",
          "expectedText": "CLOSED; одна конкретна equipment ID у match та units; оригінальна назва."
        }
      ],
      "createdAt": "2026-12-08T08:18:01.911237",
      "updatedAt": "2026-12-08T08:49:03.592069"
    },
    {
      "id": 1644,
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
      "acceptanceCriterionId": 706,
      "acId": "AC-05",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Шаблон v1 з двома складовими; прийняти одну; створити v2 із третьою; прийняти пізню складову v1 до того самого kit.",
          "expectedText": "Спочатку KIT_INCOMPLETE/ENTERED; після складової CLOSED; templateVersion=v1; PART_RECEIVED в історії."
        }
      ],
      "createdAt": "2026-12-08T08:18:06.080297",
      "updatedAt": "2026-12-15T14:58:55.775938"
    },
    {
      "id": 1645,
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
      "acceptanceCriterionId": 706,
      "acId": "AC-05",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти комплект без шаблону з погодженими двома частинами, одна пізніше; прийняти її в той самий kit.",
          "expectedText": "Приймання дозволене; до повноти ENTERED; пізня складова закриває накладну."
        }
      ],
      "createdAt": "2026-12-08T08:18:10.284578",
      "updatedAt": "2026-12-08T08:49:11.925595"
    },
    {
      "id": 1646,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти; однаковий snapshot; barrier create sourceRelocationId; GET registry/invoice/receipt.",
          "expectedText": "HTTP overlap>0; один 2xx, інший 400/409; рівно одна накладна; matched=covered=2."
        }
      ],
      "createdAt": "2026-12-08T08:18:14.550627",
      "updatedAt": "2026-12-08T08:49:16.095324"
    },
    {
      "id": 1651,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти дві одиниці однієї моделі; suggestions за serial B; внести накладну з цього надходження; GET.",
          "expectedText": "SERIAL кандидат B; invoice CLOSED; match лише B; A covered=0, B covered=1."
        }
      ],
      "createdAt": "2026-12-08T08:26:26.257051",
      "updatedAt": "2026-12-08T08:49:37.139789"
    },
    {
      "id": 1653,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти дві одиниці однієї моделі; накладна з надходження на одну без serial/inventory; GET; користувач обирає другу.",
          "expectedText": "До підтвердження matched=0 і ENTERED; після ручного вибору зіставлено тільки вибрану одиницю."
        }
      ],
      "createdAt": "2026-12-08T08:49:45.4908",
      "updatedAt": "2026-12-08T08:51:32.198938"
    },
    {
      "id": 1699,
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
      "executionStatusAt": "2026-12-11T17:09:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку з двома рядками; код 00070196896, од. ящ., сорт ІІ / А, ціна 1057800.50; повторний GET накладної, каталогу й залишків.",
          "expectedText": "Точні значення збережені; початкові нулі та Unicode не втрачені; контрольний рядок, каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:09:39.02218",
      "updatedAt": "2026-12-11T15:14:15.143963"
    },
    {
      "id": 1700,
      "testId": "TC-SIF-API-017",
      "title": "Введена сума зберігається незалежно від кількості й ціни",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#manualSumIsPersistedInsteadOfRecalculated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Після GET sum=99.99, а не 20.50; контрольна накладна, каталог і залишки незмінні.",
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
      "executionStatusAt": "2026-12-11T17:10:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart create: lines[0] amount=2, unitPrice=10.25, sum=99.99; повторний GET. Окрема контрольна накладна до/після.",
          "expectedText": "Після GET sum=99.99, а не 20.50; контрольна накладна, каталог і залишки незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:09:43.167669",
      "updatedAt": "2026-12-11T15:14:15.232753"
    },
    {
      "id": 1701,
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
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 4; invoice from receipt; reopen; positions із збереженими id/kind/amount, новим кодом/одиницею й очищеним сортом; GET усіх сутностей.",
          "expectedText": "Код/одиниця оновлені, сорт порожній; price, match ID/amount, covered=4 та stock=4 незмінні; sibling invoice незмінна."
        }
      ],
      "createdAt": "2026-12-11T15:09:47.320582",
      "updatedAt": "2026-12-16T10:19:54.705942"
    },
    {
      "id": 1702,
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
      "executionStatusAt": "2026-12-11T17:10:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити два рядки: без нових реквізитів/ціни та з unitPrice=0; повторний GET.",
          "expectedText": "Без реквізитів збереження дозволене, поля порожні; нульова ціна збережена як 0; каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:09:51.496634",
      "updatedAt": "2026-12-11T15:14:15.393971"
    },
    {
      "id": 1698,
      "testId": "TC-SIF-API-020",
      "title": "Конкурентні правки реквізитів не втрачають дані",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні.",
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
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти, barrier, одна версія positions, різні коди одного рядка; потім одночасні правки двох різних накладних; GET усіх записів.",
          "expectedText": "HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:09:34.798328",
      "updatedAt": "2026-12-16T10:19:54.731279"
    },
    {
      "id": 1826,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити без ціни з manualSum=99.99; GET; реальний повний snapshot PUT з id/version, новою кількістю; потім перше введення та зміна ціни, кожного разу GET.",
          "expectedText": "До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:34:50.782309",
      "updatedAt": "2026-12-16T10:34:50.830546"
    },
    {
      "id": 1828,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Create 2×10.25 без manualSum; GET; snapshot PUT amount=3; GET; manualSum=99.99; GET; PUT amount=4/price=5 з відновленим snapshot.",
          "expectedText": "sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний."
        }
      ],
      "createdAt": "2026-12-16T10:34:57.184222",
      "updatedAt": "2026-12-16T10:34:57.238123"
    },
    {
      "id": 1829,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Накладна з надходження з двома рядками й без ціни; reopen; positions snapshot з manualSum=99.99 для першого; повторний GET.",
          "expectedText": "sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:35:03.540114",
      "updatedAt": "2026-12-16T10:35:03.573189"
    },
    {
      "id": 1772,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart draft із equipmentModelName і контрольним рядком; GET моделі й накладної; entered накладна з назвою в іншому регістрі та пробілами.",
          "expectedText": "Одна ACTIVE модель; обидві накладні посилаються на її ID; назва документа, serial та контрольний рядок збережені; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:47:09.622968",
      "updatedAt": "2026-12-16T10:15:25.508338"
    },
    {
      "id": 1773,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Порожня назва; архівна власна модель; нова назва разом із невалідним другим рядком; після кожного GET каталогу/реєстру/контрольної накладної.",
          "expectedText": "Запити відхилені 4xx; нових моделей/накладних немає; архівний запис і контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:47:11.7244",
      "updatedAt": "2026-12-16T10:15:25.543604"
    },
    {
      "id": 1774,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку UNKNOWN та контрольний ресурсний рядок; отримати повний snapshot із GET; змінити тільки UNKNOWN на EQUIPMENT з equipmentModelName, equipmentModelId=null; PUT із id/version; повторний GET накладної та каталогу.",
          "expectedText": "Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:47:13.822043",
      "updatedAt": "2026-12-16T10:15:25.579637"
    },
    {
      "id": 1775,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прогріти два API клієнти; barrier create двох різних накладних із однією новою назвою; повторити з двома різними назвами; зберегти інтервали HTTP, GET усіх успіхів та моделей.",
          "expectedText": "Обидві незалежні накладні збережені; спільна назва має один ID, різні — різні ID; payload не змішані; позитивний overlap у кожній фазі, контроль незмінний."
        }
      ],
      "createdAt": "2026-12-15T13:47:15.945016",
      "updatedAt": "2026-12-16T10:15:25.612428"
    },
    {
      "id": 1776,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює динамічні локації та контрольну накладну; anonymous і створений owner тільки recipient надсилають create з новою моделлю та update чужої накладної.",
          "expectedText": "401/403/404; жодної нової моделі чи накладної, контрольний snapshot і каталог/запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:47:18.047397",
      "updatedAt": "2026-12-16T10:15:25.644064"
    },
    {
      "id": 1780,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна контрольна накладна; UNKNOWN з бухгалтерською назвою → identify EQUIPMENT з новим equipmentModelName → повторний GET.",
          "expectedText": "Нова ACTIVE модель з правильним зв’язком; ті самі ID накладної/рядка та бухгалтерська назва; контрольний документ і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:59:52.410514",
      "updatedAt": "2026-12-16T10:15:25.673308"
    },
    {
      "id": 1640,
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
      "acceptanceCriterionId": 704,
      "acId": "AC-03",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма: supplier/service/UNKNOWN → save draft; реєстр → Відкрити накладну.",
          "expectedText": "DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис."
        }
      ],
      "createdAt": "2026-12-08T08:11:37.047796",
      "updatedAt": "2026-12-15T14:03:58.207934"
    },
    {
      "id": 1641,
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
      "acceptanceCriterionId": 702,
      "acId": "AC-01",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальне завантаження XLSX → preview → source → apply → service → submit; GET.",
          "expectedText": "Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED."
        }
      ],
      "createdAt": "2026-12-08T08:11:41.280913",
      "updatedAt": "2026-12-08T08:48:55.268801"
    },
    {
      "id": 1642,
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
      "acceptanceCriterionId": 708,
      "acId": "AC-07",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Картка → reopen з причиною → Додати позицію → save → Редагувати позиції → видалити покритий рядок → save.",
          "expectedText": "Обидві кнопки доступні; попередження про звільнення; matched/covered=0 після GET."
        }
      ],
      "createdAt": "2026-12-08T08:11:45.455802",
      "updatedAt": "2026-12-08T08:48:59.433162"
    },
    {
      "id": 1647,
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
      "acceptanceCriterionId": 702,
      "acId": "AC-01",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальний equipment XLSX upload; preview форми; дві serial/назви; service; submit; GET.",
          "expectedText": "Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:18:18.696706",
      "updatedAt": "2026-12-08T08:49:20.294034"
    },
    {
      "id": 1648,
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
      "acceptanceCriterionId": 704,
      "acId": "AC-03",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Invoice 8, прийнято 3; картка → Прийняти ресурси за накладною; submit 5; GET.",
          "expectedText": "Номер підставлено; постачальник підставлено; кількість 5; та сама накладна CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:18:22.873672",
      "updatedAt": "2026-12-08T08:49:36.861449"
    },
    {
      "id": 1649,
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
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний supplier docsTracking; receive без документа; старіша накладна; Контроль → Внести → номер дубля → переглянути → назад; popup надходження.",
          "expectedText": "Submit disabled; дубль іншої дати знайдений; повернення зберігає форму; з картки надходження є Внести накладну."
        }
      ],
      "createdAt": "2026-12-08T08:26:17.823638",
      "updatedAt": "2026-12-08T08:49:28.675012"
    },
    {
      "id": 1650,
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
      "acceptanceCriterionId": 709,
      "acId": "AC-08",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власні DRAFT/ENTERED UNKNOWN/CLOSED/CANCELLED; реєстр; фільтр маркером.",
          "expectedText": "Чотири правильні українські статуси; кожен рядок має Відкрити накладну; UNKNOWN має Потрібна ідентифікація."
        }
      ],
      "createdAt": "2026-12-08T08:26:22.090684",
      "updatedAt": "2026-12-08T08:49:32.859439"
    },
    {
      "id": 1652,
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
      "acceptanceCriterionId": 706,
      "acId": "AC-05",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти комплект за v1 з однією відкладеною складовою; картка → надходження → попап складу → пізня складова → cancel → повторити й submit.",
          "expectedText": "Видно обидві складові; cancel зберігає поточний попап; UI submit додає складову в той самий kit; invoice CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:49:41.301187",
      "updatedAt": "2026-12-08T08:52:30.045062"
    },
    {
      "id": 1703,
      "testId": "TC-SIF-UI-009",
      "title": "Ручне введення суми у формі та повторне відкриття",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#manualSumCanBeEnteredAndSurvivesSaveAndReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Сума доступна для редагування й залишається 99.99 у формі, GET та картці; решта реквізитів точні. Відомий ризик: доступний код показує розраховану суму в div.",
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
      "executionStatusAt": "2026-12-11T17:12:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN: заповнити всі п’ять полів; amount=2, price=10.25, ручна sum=99.99; змінити amount=3 і price=5; save draft; відкрити з реєстру.",
          "expectedText": "Сума доступна для редагування й залишається 99.99 у формі, GET та картці; решта реквізитів точні. Відомий ризик: доступний код показує розраховану суму в div."
        }
      ],
      "createdAt": "2026-12-11T15:09:55.672987",
      "updatedAt": "2026-12-11T15:14:15.537778"
    },
    {
      "id": 1704,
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
      "executionStatusAt": "2026-12-11T17:16:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої накладної з надходження й контрольної накладної; картка показує код/од./сорт/ціну; reopen → Редагувати позиції → змінити код/од., очистити сорт → save → reload; GET.",
          "expectedText": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:09:59.848713",
      "updatedAt": "2026-12-11T15:18:01.786054"
    },
    {
      "id": 1705,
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
      "executionStatusAt": "2026-12-11T17:11:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN: назва й кількість; код/од./сорт/ціна порожні; save draft; GET та повторне відкриття.",
          "expectedText": "Збереження дозволене; реквізити порожні, ціна відсутня; у відповідних колонках картки прочерки; каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:10:04.063612",
      "updatedAt": "2026-12-11T15:14:15.675521"
    },
    {
      "id": 1830,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN без ціни: sum=99.99 → save → картка → редагування; змінити кількість, вперше ввести ціну 10.25 та знову очистити її, sum залишається 99.99; потім sum=88.88 → save → повторне відкриття й GET.",
          "expectedText": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:35:09.935496",
      "updatedAt": "2026-12-16T10:35:09.966372"
    },
    {
      "id": 1831,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма: amount=2, price=10.25, sum не вводити; amount=3 → save; картка → редагування → amount=4 → save; GET.",
          "expectedText": "Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі."
        }
      ],
      "createdAt": "2026-12-16T10:35:16.236182",
      "updatedAt": "2026-12-16T10:35:16.252497"
    },
    {
      "id": 1832,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої позиції з надходження без ціни; картка → перевідкрити з причиною → Редагувати позиції → sum=99.99 → save → reload → знову редактор; GET.",
          "expectedText": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольна накладна, covered=2 та stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:35:22.540225",
      "updatedAt": "2026-12-16T10:35:22.560814"
    },
    {
      "id": 1777,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реєстр → нова накладна → Майно → пошук унікальної назви → Створити модель → badge нова; до save перевірити відсутність моделі; прикріпити PNG → Внести → реєстр → картка → редактор.",
          "expectedText": "Одна ACTIVE модель після save; ENTERED; та сама назва/ID, бухгалтерська назва, serial і кількість після повторного відкриття; до save моделі немає."
        }
      ],
      "createdAt": "2026-12-15T13:47:20.169371",
      "updatedAt": "2026-12-16T10:15:25.705325"
    },
    {
      "id": 1778,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна наявна модель; форма з другою новою назвою → Створити → Скасувати → GET; нова форма → пошук наявної → вибір → save draft → повторне відкриття.",
          "expectedText": "Скасована назва не збережена, накладна не створена; опція створення для точного активного збігу відсутня; DRAFT використовує наявний ID без дубля."
        }
      ],
      "createdAt": "2026-12-15T13:47:22.254784",
      "updatedAt": "2026-12-16T10:15:25.737434"
    },
    {
      "id": 1779,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку UNKNOWN з оригінальною бухгалтерською назвою та ресурсним рядком; відкрити картку й редактор; змінити вид на Майно, ввести нову назву й вибрати Створити модель; зберегти; повторно відкрити картку та редактор.",
          "expectedText": "Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:47:24.349612",
      "updatedAt": "2026-12-16T10:19:54.761824"
    },
    {
      "id": 1781,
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
      "acceptanceCriterionId": 763,
      "acId": "AC-11",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UNKNOWN → картка → Визначити → Майно → пошук нової назви → Створити модель → submit/reload.",
          "expectedText": "Зв’язок із новою ACTIVE моделлю збережений; бухгалтерська назва та ID рядка незмінні; контрольна накладна й запаси незмінні."
        }
      ],
      "createdAt": "2026-12-15T13:59:54.567742",
      "updatedAt": "2026-12-16T10:15:25.805347"
    }
  ],
  "expectedCount": 47,
  "missing": [],
  "automationMissing": []
}
```
