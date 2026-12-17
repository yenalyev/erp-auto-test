# TCM readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 219,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "title": "Improvement — документообіг накладних",
    "description": "Погоджений контракт 2026-12-08: будь-який порядок документа й товару, часткове покриття, комплекти, окреме закриття та виправлення. Уточнення 2026-12-14: ручна сума без ціни, пріоритет після повторного відкриття, автоматичний fallback.",
    "documentation": "# REQ-SUPPLIER-INVOICE-FLOW — Документообіг накладних\n\nПогоджений контракт користувача від 2026-12-08. Середовище перевірки ERP: dev.\n\nМета: комірник приймає ресурси й обладнання та прив’язує накладну незалежно від порядку їх надходження. Одна накладна покриває кілька надходжень у різні дні; користувач бачить зіставлення та наступні дії.\n\n## Критерії приймання\n\n- **AC-01. Разом.** У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.\n- **AC-02. Товар перший.** «Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.\n- **AC-03. Документ перший.** Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.\n- **AC-04. Розбіжності.** Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.\n- **AC-05. Комплекти.** Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.\n- **AC-06. Окреме закриття.** Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.\n- **AC-07. Перевідкриття.** На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.\n- **AC-08. Інтерфейс.** Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.\n- **AC-09. Поля рядка накладної.** На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.\n- **AC-10. Ручна сума.** Погоджений контракт 2026-12-14: під час створення та редагування можна вручну ввести суму позиції, зокрема `99.99` без ціни за одиницю. Ціна необов’язкова й залишається порожньою після збереження. До ручного введення діє автоматичний розрахунок кількість × ціна: `2 × 10.25 = 20.50`, після зміни кількості на `3` — `30.75`. Ручна сума `99.99` замінює автоматичну й має пріоритет над подальшими змінами кількості та ціни, включно з першим введенням ціни. Після збереження та повторного відкриття картка, форма редагування й API повертають ту саму суму та порожню ціну за її відсутності; пріоритет ручної суми зберігається. Цей контракт замінює формулювання AC-10 від 2026-12-11.\n\nДля AC-09 контракт доповнено 2026-12-11, для AC-10 — 2026-12-14. Приклади: код `00070196896`, од. `ящ.`, сорт `ІІ / А`, кількість `2`, ціна `10.25`, ручна сума `99.99`. Точні правила округлення, максимальна сума та обов'язковість суми окремо не задані; їх не вважаємо підтвердженими AC.\n\n### Деталізація AC-10 від 2026-12-14\n\n1. Створення й редагування без ціни: ручна сума `99.99` зберігається, ціна залишається порожньою.\n2. Без ручного вводу зміна кількості `2 → 3` за ціни `10.25` оновлює суму `20.50 → 30.75`.\n3. Ручне введення `99.99` замінює автоматичні `20.50`.\n4. Зміна кількості, перше введення та зміна ціни не перезаписують ручні `99.99`.\n5. Повторне відкриття картки/редактора й API підтверджують суму, порожню ціну та подальший пріоритет ручного вводу.\n\nAPI-контракт отриманого Forgejo develop використовує `manualSum` у запиті й відповіді та `sum` як підсумкову суму. Це технічне зіставлення полів, а не зміна бізнес-очікувань.\n\n## Ризики та перевірки\n\n### AC-11. Нова модель майна з рядка накладної\n\nScope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.\n\nАвтоматизація AC-11: `TC-SIF-API-024…029`, `TC-SIF-UI-015…018` у чинних `SupplierInvoiceFlowApiTest` / `SupplierInvoiceFlowUiTest`. Ідентифікація виділена в окремі API/UI кейси, щоб дефект редактора не блокував її перевірку. План і фактичні докази: `docs/audits/2026-12-15/invoice-new-equipment-20261215-r1/`. Конкурентний сценарій обов'язковий через спільну унікальну назву; HTTP overlap не доводить перекриття транзакцій БД.\n\nОбов’язкові перегони: подвійне зіставлення спільного залишку, сумісні зіставлення, створення однакового supplier + number. HTTP-перекриття фіксується; воно не доводить одночасність транзакцій БД.\n\nПрава: ADMIN для arrange, окремий користувач з правами лише на створену локацію, anonymous. Дані мають унікальний маркер; cleanup скасовує власні внесені документи, видаляє чернетки й надходження, архівує власні довідники/локації та перевіряє GET. Скасовані накладні залишаються як історія тесту.\n\nКод ERP є доказом реалізації, не джерелом очікувань; розгорнута ревізія dev невідома. Зміни SUT не дозволені.\n",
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
        "text": "Scope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.",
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
      "executionStatusAt": "2026-12-15T15:57:10",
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
      "updatedAt": "2026-12-15T14:04:20.393718"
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
      "executionStatusAt": "2026-12-15T15:56:16",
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
      "updatedAt": "2026-12-15T14:04:20.44498"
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
      "expectedResult": "Збережена нова ACTIVE модель і правильний зв’язок; ті самі ID накладної/рядка, оригінальна назва й сусідній рядок незмінні. На дефекті HTTP 500 кейс має FAIL.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:56:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UNKNOWN із контрольним рядком → повний GET snapshot → заміна першого рядка новим equipmentModelName → PUT → GET.",
          "expectedText": "Збережена нова ACTIVE модель і правильний зв’язок; ті самі ID накладної/рядка, оригінальна назва й сусідній рядок незмінні. На дефекті HTTP 500 кейс має FAIL."
        }
      ],
      "createdAt": "2026-12-15T13:48:44.781824",
      "updatedAt": "2026-12-15T14:04:20.495009"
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
      "executionStatusAt": "2026-12-15T15:55:12",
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
      "updatedAt": "2026-12-15T14:04:20.549836"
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
      "executionStatusAt": "2026-12-15T15:56:39",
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
      "updatedAt": "2026-12-15T14:04:20.599432"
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
      "executionStatusAt": "2026-12-15T15:58:26",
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
      "updatedAt": "2026-12-15T14:04:20.649118"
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
      "executionStatusAt": "2026-12-15T15:57:31",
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
      "updatedAt": "2026-12-15T14:04:20.701385"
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
      "expectedResult": "Нова ACTIVE модель збережена; оригінальна документарна назва, ID рядка та контрольний рядок незмінні. На дефекті HTTP 500 кейс має FAIL.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T15:58:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1218,
      "acId": "AC-11",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Чернетка UNKNOWN із контрольним рядком → картка → редагування → Майно → Створити модель → save/reopen.",
          "expectedText": "Нова ACTIVE модель збережена; оригінальна документарна назва, ID рядка та контрольний рядок незмінні. На дефекті HTTP 500 кейс має FAIL."
        }
      ],
      "createdAt": "2026-12-15T13:49:54.21011",
      "updatedAt": "2026-12-15T14:04:20.754834"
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
      "executionStatusAt": "2026-12-15T16:01:47",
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
      "updatedAt": "2026-12-15T14:05:45.781022"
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
      "executionStatusAt": "2026-12-15T16:02:05",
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
      "updatedAt": "2026-12-15T14:05:45.854212"
    }
  ],
  "verified": true
}
```
