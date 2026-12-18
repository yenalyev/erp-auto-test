# TCM definitions readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 219,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "title": "Improvement — документообіг накладних",
    "description": "CPMA-1259: контракт повторно надано 2026-12-18. Будь-який порядок документа й товару, часткове покриття, комплекти, окреме закриття та виправлення.",
    "documentation": "# REQ-SUPPLIER-INVOICE-FLOW — Документообіг накладних\n\nДжерело базового контракту: Jira CPMA-1259 (reporter: vector, створено 2026-12-03), повний текст надано користувачем повторно 2026-12-18. Середовище перевірки ERP: dev. AC-01…08 відповідають цьому запиту; наступні AC зберігають раніше погоджені уточнення як суміжну регресію.\n\nМета: комірник приймає ресурси й обладнання та прив’язує накладну незалежно від порядку їх надходження. Одна накладна покриває кілька надходжень у різні дні; користувач бачить зіставлення та наступні дії.\n\n## Критерії приймання\n\n- **AC-12. Форма без горизонтального скролу.** У вікні «Внести накладну» з надходження всі поля, позиції та кнопки, включно з «Внести й зіставити», поміщаються по горизонталі без прокрутки й обрізання. Вимога користувача від 2026-12-16 та скріншот 1083×834. Перевірки на 1083×834, 768×900 і 1366×900 захищають адаптивність; форма з реєстру, довга назва та додавання/видалення позиції — суміжна регресія. Вертикальна прокрутка довгої форми дозволена. Скасування не створює накладну/модель і не змінює надходження, контрольну накладну та залишки. Автотести: `TC-SIF-UI-019`, `TC-SIF-UI-020`.\n\n- **AC-01. Разом.** У формах приймання ресурсів і обладнання є Excel-імпорт із preview. Заповнюються реквізити, позиції, кількості й серійні номери за наявності. Назва документа зберігається як бухгалтерська назва; позиція зіставляється з довідником. Одна дія зберігає накладну, надходження й однозначні зіставлення.\n- **AC-02. Товар перший.** «Внести накладну» доступне з картки надходження та «Контроль → Прийнято без документів». Дубль визначається парою постачальник + номер незалежно від дати; створення блокується з переглядом наявної. «Внести й зіставити» атомарно зберігає новий документ і зв’язки. Решта кандидатів — того самого постачальника; serial допомагає вибрати одиницю, неоднозначність підтверджує користувач.\n- **AC-03. Документ перший.** Накладну можна внести або зберегти чернеткою та відкрити з реєстру. Приймання за нею підставляє реквізити й непокритий залишок; підтвердження прив’язує прийняті позиції до наявної накладної, зокрема в різні дні.\n- **AC-04. Розбіжності.** Невідомий рядок зберігає оригінальну назву й ознаку «Потрібна ідентифікація». Можна вибрати/змінити позицію довідника та зняти неправильний зв’язок; звільнена кількість повторно доступна. Часткове покриття видно з обох сторін.\n- **AC-05. Комплекти.** Комплект є обладнанням; рядок прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Пізніша складова додається до того самого комплекту. До повноти документ відкритий.\n- **AC-06. Окреме закриття.** Надходження «Закрито за документами», коли покрито всі фактично прийняті кількості. Накладна закрита лише після зіставлення всіх рядків і повної комплектації. При внесенні з надходження обидві перевірки виконуються під час збереження.\n- **AC-07. Перевідкриття.** На картці є «Додати позицію» та «Редагувати позиції» для видалення. Збереження звільняє лише кількість видаленого рядка. Причина перевідкриття, додавання, видалення й зняття зв’язків є в історії.\n- **AC-08. Інтерфейс.** Стиль чинних форм ERP; «Відкрити накладну» в кожному рядку реєстру. Деталі надходження, складу комплекту й уточнення — попапи з поверненням. Статуси: Чернетка, Внесено, Закрито, Скасовано; для внесеної показана причина уваги.\n- **AC-09. Поля рядка накладної.** На `/supplier-invoices` можна ввести та побачити після повторного відкриття код номенклатури, одиницю виміру за документом, категорію (сорт), вартість за одиницю та суму. Код, одиниця, сорт і ціна необов'язкові. Код з початковими нулями та український текст зберігаються; документарна одиниця не змінює одиницю довідника. Після редагування документарних полів зберігаються зіставлення, покриття й залишки та дані сусідніх рядків/накладних.\n- **AC-10. Ручна сума.** Погоджений контракт 2026-12-14: під час створення та редагування можна вручну ввести суму позиції, зокрема `99.99` без ціни за одиницю. Ціна необов’язкова й залишається порожньою після збереження. До ручного введення діє автоматичний розрахунок кількість × ціна: `2 × 10.25 = 20.50`, після зміни кількості на `3` — `30.75`. Ручна сума `99.99` замінює автоматичну й має пріоритет над подальшими змінами кількості та ціни, включно з першим введенням ціни. Після збереження та повторного відкриття картка, форма редагування й API повертають ту саму суму та порожню ціну за її відсутності; пріоритет ручної суми зберігається. Цей контракт замінює формулювання AC-10 від 2026-12-11.\n\nДля AC-09 контракт доповнено 2026-12-11, для AC-10 — 2026-12-14. Приклади: код `00070196896`, од. `ящ.`, сорт `ІІ / А`, кількість `2`, ціна `10.25`, ручна сума `99.99`. Точні правила округлення, максимальна сума та обов'язковість суми окремо не задані; їх не вважаємо підтвердженими AC.\n\n### Деталізація AC-10 від 2026-12-14\n\n1. Створення й редагування без ціни: ручна сума `99.99` зберігається, ціна залишається порожньою.\n2. Без ручного вводу зміна кількості `2 → 3` за ціни `10.25` оновлює суму `20.50 → 30.75`.\n3. Ручне введення `99.99` замінює автоматичні `20.50`.\n4. Зміна кількості, перше введення та зміна ціни не перезаписують ручні `99.99`.\n5. Повторне відкриття картки/редактора й API підтверджують суму, порожню ціну та подальший пріоритет ручного вводу.\n\nAPI-контракт отриманого Forgejo develop використовує `manualSum` у запиті й відповіді та `sum` як підсумкову суму. Це технічне зіставлення полів, а не зміна бізнес-очікувань.\n\n## Ризики та перевірки\n\n### AC-11. Нова модель майна з рядка накладної\n\nУточнення сценарію редагування від 2026-12-16: чернетка з невідомою позицією та ще одним ресурсним рядком → картка → «Редагувати» → змінити невідому позицію на «Майно» → ввести нову назву → «Створити модель» → «Зберегти». UI та API мають успішно зберегти нову модель довідника й прив’язати її до того самого рядка. Бухгалтерська назва та інший рядок залишаються незмінними; повторне відкриття картки й редактора показує збережені дані. Обов’язкова регресія: `TC-SIF-API-026`, `TC-SIF-UI-017`.\n\nScope підтверджено користувачем 2026-12-15: `/supplier-invoices`, нова модель майна, ERP dev. У рядку виду «Майно» можна ввести відсутню модель і вибрати «Створити модель», зберегти накладну та після повторного відкриття побачити ту саму модель у рядку й довіднику. Це створення моделі довідника; фізичне приймання майна залишається окремою дією. До збереження та після скасування форми модель не створюється. Чернетка та внесена накладна підтримують цей сценарій; чинний вибір наявної моделі працює.\n\nПеревірки цілісності чинного каталогу: збереження не створює дубль активної моделі з тією самою назвою (включно з крайніми пробілами й регістром); порожня назва та архівна модель не дають створити валідну позицію. Відхилений запит не залишає нових моделей/накладних. Повторні збереження, редагування й ідентифікація невідомого рядка зберігають коректний зв'язок моделі та бухгалтерську назву. Сусідні рядки, документи й запаси не змінюються. Чинні права накладних не обходяться через `equipmentModelName`. Одночасні незалежні накладні з однаковою новою назвою посилаються на одну модель; різні назви не змішуються. Ці перевірки захищають інваріанти каталогу; конкретний текст помилок і HTTP-протокол конкурентної відмови не є новими UX-вимогами.\n\nАвтоматизація AC-11: `TC-SIF-API-024…029`, `TC-SIF-UI-015…018` у чинних `SupplierInvoiceFlowApiTest` / `SupplierInvoiceFlowUiTest`. Ідентифікація виділена в окремі API/UI кейси, щоб дефект редактора не блокував її перевірку. План і фактичні докази: `docs/audits/2026-12-15/invoice-new-equipment-20261215-r1/`. Конкурентний сценарій обов'язковий через спільну унікальну назву; HTTP overlap не доводить перекриття транзакцій БД.\n\nОбов’язкові перегони: подвійне зіставлення спільного залишку, сумісні зіставлення, створення однакового supplier + number. HTTP-перекриття фіксується; воно не доводить одночасність транзакцій БД.\n\nІзоляція постачальника (AC-02): однаковий номер дозволений для різних постачальників. Кандидати й пропозиції не включають надходження іншого постачальника; пряме зіставлення з ним відхиляється без зміни обох накладних, покриття й запасів. Автотест `TC-SIF-API-030` використовує власні динамічні локації й повторні GET. Підготовка обладнання та UI-вибір джерела постачання використовують чинний `VOLUNTEER` замість вилученого `FUND`; очікування документообігу незмінні.\n\nПрава: ADMIN для arrange, окремий користувач з правами лише на створену локацію, anonymous. Дані мають унікальний маркер; cleanup скасовує власні внесені документи, видаляє чернетки й надходження, архівує власні довідники/локації та перевіряє GET. Скасовані накладні залишаються як історія тесту.\n\nКод ERP є доказом реалізації, не джерелом очікувань; розгорнута ревізія dev невідома. Зміни SUT не дозволені.\n",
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
          "TC-SIF-API-030",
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
      },
      {
        "id": 1254,
        "acId": "AC-12",
        "text": "У вікні «Внести накладну» з надходження всі поля, позиції та кнопки, включно з «Внести й зіставити», поміщаються по горизонталі без прокрутки й обрізання. Вимога користувача від 2026-12-16 та скріншот 1083×834. Перевірки на 1083×834, 768×900 і 1366×900 захищають адаптивність; форма з реєстру, довга назва та додавання/видалення позиції — суміжна регресія. Вертикальна прокрутка довгої форми дозволена. Скасування не створює накладну/модель і не змінює надходження, контрольну накладну та залишки. Автотести: `TC-SIF-UI-019`, `TC-SIF-UI-020`.",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "testIds": [
          "TC-SIF-UI-019",
          "TC-SIF-UI-020"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:37:05",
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
      "updatedAt": "2026-12-18T07:40:11.526416"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:36:51",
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
      "updatedAt": "2026-12-18T07:40:39.331357"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:36:39",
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
      "updatedAt": "2026-12-18T07:41:07.218022"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:33:47",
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
      "updatedAt": "2026-12-18T07:41:35.035891"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:41:14",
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
      "updatedAt": "2026-12-18T07:42:02.873616"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:40:17",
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
      "updatedAt": "2026-12-18T07:42:30.759743"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:37:26",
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
      "updatedAt": "2026-12-18T07:42:58.600261"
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
      "expectedResult": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:36:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1168,
      "acId": "AC-08",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN arrange; anonymous GET; створений location owner на власній локації пробує cancel; GET.",
          "expectedText": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.348947",
      "updatedAt": "2026-12-18T07:43:26.429891"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:30:46",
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
      "updatedAt": "2026-12-18T07:43:26.723347"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:37:45",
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
      "updatedAt": "2026-12-18T07:43:27.03242"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:44:50",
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
      "updatedAt": "2026-12-18T07:43:27.325407"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:48:52",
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
      "updatedAt": "2026-12-18T07:43:27.58088"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:35:18",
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
      "updatedAt": "2026-12-18T07:43:27.833019"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-011"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:37:11",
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
      "updatedAt": "2026-12-18T07:43:28.132909"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:37:42",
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
      "updatedAt": "2026-12-18T07:43:28.396591"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-013"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:31:41",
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
      "updatedAt": "2026-12-18T07:43:28.672487"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:44:36",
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
      "updatedAt": "2026-12-18T07:43:28.9282"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:47:45",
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
      "updatedAt": "2026-12-18T07:43:29.185936"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:42:55",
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
      "updatedAt": "2026-12-18T07:43:29.475545"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:48:16",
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
      "updatedAt": "2026-12-18T07:43:29.749227"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-014"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:41:01",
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
      "updatedAt": "2026-12-18T07:43:29.987198"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:45:42",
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
      "updatedAt": "2026-12-18T07:43:30.243082"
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
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-015"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:29:32",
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
      "updatedAt": "2026-12-18T07:43:38.61561"
    },
    {
      "id": 3074,
      "testId": "TC-SIF-API-030",
      "title": "Ізоляція постачальників у дублях, кандидатах та зіставленнях",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#supplierScopesDuplicateNumbersCandidatesAndMatches",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Однаковий номер дозволений різним постачальникам; чужих кандидатів немає; чужий match відхилений без змін; лише валідний match покриває 4; запас=4, контроль=0.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1259",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-030"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1162,
      "acId": "AC-02",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два власні постачальники; один номер; надходження першого; кандидати й suggestions другого; replay чужого match; GET обох; валідне зіставлення першого.",
          "expectedText": "Однаковий номер дозволений різним постачальникам; чужих кандидатів немає; чужий match відхилений без змін; лише валідний match покриває 4; запас=4, контроль=0."
        }
      ],
      "createdAt": "2026-12-18T07:44:06.459891",
      "updatedAt": "2026-12-18T07:44:06.506698"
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
        "AC-12",
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05",
        "AC-06",
        "AC-07",
        "AC-08",
        "AC-09",
        "AC-10"
      ]
    },
    "testCases": {
      "created": [
        "TC-SIF-API-030"
      ],
      "updated": [
        "TC-SIF-API-001",
        "TC-SIF-API-002",
        "TC-SIF-API-003",
        "TC-SIF-API-004",
        "TC-SIF-API-005",
        "TC-SIF-API-006",
        "TC-SIF-API-007",
        "TC-SIF-API-008",
        "TC-SIF-API-009",
        "TC-SIF-UI-001",
        "TC-SIF-UI-002",
        "TC-SIF-UI-003",
        "TC-SIF-API-010",
        "TC-SIF-API-011",
        "TC-SIF-API-012",
        "TC-SIF-API-013",
        "TC-SIF-UI-004",
        "TC-SIF-UI-005",
        "TC-SIF-UI-006",
        "TC-SIF-UI-007",
        "TC-SIF-API-014",
        "TC-SIF-UI-008",
        "TC-SIF-API-015"
      ]
    },
    "verification": {
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 8861,
      "documentationSha256": "5919380f442493d3999ef42e1d9eb7f98b1f8ab1dd684e5691721b133a573c29",
      "sourceDocumentationSha256": "5919380f442493d3999ef42e1d9eb7f98b1f8ab1dd684e5691721b133a573c29",
      "requiredAcPresent": true,
      "managedAcCount": 11,
      "managedCaseCount": 24,
      "automatedCaseCount": 24,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-SIF-API-001": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-002": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-003": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-004": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-004"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-005": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-005"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-006": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-006"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-007": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-07",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-007"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-008": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-08",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-008"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-009": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-009"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-UI-001": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-001"
          ],
          "stepCount": 1
        },
        "TC-SIF-UI-002": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-002"
          ],
          "stepCount": 1
        },
        "TC-SIF-UI-003": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-07",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-003"
          ],
          "stepCount": 1
        },
        "TC-SIF-API-010": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-010"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-011": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-011"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-012": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-012"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-013": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-013"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-UI-004": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-004"
          ],
          "stepCount": 1
        },
        "TC-SIF-UI-005": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-005"
          ],
          "stepCount": 1
        },
        "TC-SIF-UI-006": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-006"
          ],
          "stepCount": 1
        },
        "TC-SIF-UI-007": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-08",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-007"
          ],
          "stepCount": 1
        },
        "TC-SIF-API-014": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-014"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-UI-008": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-SIF-UI-008"
          ],
          "stepCount": 1
        },
        "TC-SIF-API-015": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-015"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-SIF-API-030": {
          "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-SIF-API-030"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        }
      }
    }
  },
  "verified": true
}
```
