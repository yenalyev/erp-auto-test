# Adjacent contract readback

```json
{
  "endpoint": "http://tcm.local",
  "before": {
    "id": 176,
    "featureId": "REQ-REL-COL",
    "title": "Експорт даних — Переміщення: порядок колонок, групи та kind",
    "description": "Ретест фіксу: Категорія перед Назва; Од. виміру; Попартійно у Видано/Отримано; Включити партії та техкарти у глобальному експорті. Контракт 27.10.2026.",
    "documentation": "# REQ-REL-COL — Експорт даних → Переміщення: колонки\n\n## Контракт\n\nЕкран `/export-analytics`, тип «Переміщення», кнопка «Експорт в Excel».\nЗапит `GET /api/v1/export-analytics/export-relocation?start=YYYY-MM-DD&end=YYYY-MM-DD`.\nАктуальний UI додатково передає `include_batches=false`; API за замовчуванням також агрегує партії.\nАркуш `Переміщення`; спільний контракт з Видано/Отримано та Логістикою описано у [REQ-EDIT_REL-011](REQ-REL-EXPORT-REFACTOR.md).\nБез include_batches або з false — один рядок позиції; true додає деталізацію партій.\n\n- **AC-01:** Точний порядок без партій: ID; Надіслано; Отримано; Відправник; Група відправника; Отримувач; Група отримувача; Тип отримувача; Категорія; Назва; Кількість; Од. виміру; Накладна; Статус; Примітки; Постачальник; Тип БЧ; Тип Носія; Завод; Вага. При include_batches=true після Од. виміру додаються Партія; Тех карта. Заголовки унікальні.\n- **AC-02:** Тип отримувача відповідає kind саме отримувача: LOCATION → Локація, FLY_POINT → Точка вильоту, CREW → Екіпаж. Тип і група не підміняють одне одного.\n- **AC-03:** Група отримувача визначається ієрархією саме отримувача. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Правило перевіряється для всіх трьох kind.\n- **AC-04:** Група відправника визначається ієрархією саме відправника. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Відправник і отримувач різних груп не обмінюються значеннями.\n- **AC-05:** Excel відповідає повним вкладкам Видано й Отримано за той самий період: ті самі позиції, кількості, назви, категорії, статуси. За include_batches=false кілька партій ресурсу не множать рядки; два різні переміщення з однаковими видимими полями залишаються двома записами. Повторний експорт стабільний.\n- **AC-06:** Період у UI передається як start/end. Чекбокс «Включити партії та техкарти» вимкнений за замовчуванням; false/true передаються як include_batches. Включний поточний день містить контрольні переміщення, наступний день їх не містить. Реальний download містить 20 колонок і 8 власних позицій без партій, 22 колонки й 12 рядків з партіями; повернення false відновлює 8 позицій без втрати легітимних дублів.\n\n## Дані й незалежне очікування\n\n`RelocationExportColumnsFixture` створює лише власні локації та два унікальні ресурси.\nОдна позиція містить дві партії 1.25 + 2.5 = 3.75, друга — 4.75.\nБазовий набір: три kind та повторна передача на першу локацію, 4 переміщення / 8 позицій.\nМатриця: 4 групи × 3 kind, відправник завжди іншої групи, 12 переміщень / 24 позиції.\nМатриця читає PostgreSQL (`storage`, `business_unit_filter`, `cukrarnia_storage`) через\n`RemainderExportParents`; SQL нічого не змінює. Налаштування груп залишаються спільними.\nБез JDBC два групові кейси явно SKIP, це не вважається підтвердженням груп.\n\nOracle для дублів: сторінки API, які живлять вкладки «Видано» та «Отримано», читаються\nдо кінця з size=2; порівнюються ID переміщень між перспективами й очікуваними ID.\nПотім позиції розгортаються в multiset (ID переміщення, відправник, отримувач, ресурс, кількість),\nтож зайві рядки, пропуски та видалення легітимного однакового запису дають FAIL.\nUI додатково перевіряє видимі кількості та 4/2 записи на власних робочих локаціях.\nXLSX і скриншоти додаються до Allure. Dev забороняє видалення завершеної історії.\nCleanup обнуляє та видаляє власні рядки залишків, архівує ресурси й локації;\nзавершені переміщення залишаються в історії, їхні ID додаються до Allure.\nПомилки cleanup не приховуються.\n\n## Тест-кейси\n\n### TC-REL-COL-API-001 — Назви та точний порядок колонок [AC-01]\n1. Експортувати поточний день як ADMIN.\n2. Відкрити аркуш Переміщення і порівняти всі заголовки.\nОчікування: Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку.\n\n### TC-REL-COL-API-002 — Kind отримувача в кожному рядку [AC-02]\n1. Створити завершені передачі на LOCATION, FLY_POINT і CREW.\n2. Експортувати день і знайти позиції за власними відправниками, отримувачами й ресурсами.\nОчікування: Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації.\n\n### TC-REL-COL-API-003 — Групи отримувача для матриці 4 × 3 [AC-03]\n1. Прочитати поточні корені груп через read-only JDBC; створити по три kind у кожній групі.\n2. Передати два ресурси з іншої групи й перевірити Група отримувача в кожній позиції Excel.\nОчікування: Всі 24 позиції мають точні ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші за ієрархією отримувача.\n\n### TC-REL-COL-API-004 — Група відправника незалежна від отримувача [AC-04]\n1. Використати матрицю різних груп відправника й отримувача.\n2. Перевірити Група відправника для кожного ресурсу кожної передачі.\nОчікування: Всі 24 позиції мають групу відправника: ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші.\n\n### TC-REL-COL-API-005 — Регресія дублів і звірка обох вкладок [AC-05]\n1. Створити чотири завершені передачі, включно з двома однаковими за отримувачем і кількостями.\n2. Прочитати всі сторінки Видано й Отримано з size=2 та порівняти ID і позиції.\n3. Двічі експортувати той самий період; порівняти multisets позицій і кількості.\nОчікування: Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу.\n\n### TC-REL-COL-API-006 — Включний період та виключення сусіднього дня [AC-06]\n1. Експортувати start=end=сьогодні для чотирьох контрольних передач.\n2. Експортувати start=end=завтра.\nОчікування: Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений.\n\n### TC-REL-COL-UI-001 — Реальний download із Експорт даних [AC-06]\n1. Як ADMIN відкрити Експорт даних, вибрати Переміщення й поточний день.\n2. Натиснути Експорт в Excel; перевірити GET, точні start/end, include_batches=false та файл .xlsx.\n3. Прочитати завантажений файл і порівняти заголовки, kind та позиції з обома журналами.\nОчікування: Реальний XLSX містить правильні 20 колонок, три kind та рівно 8 контрольних позицій.\n\n### TC-REL-COL-UI-002 — Звірка видимих Видано й Отримано з Excel [AC-05]\n1. Відкрити Видано за сьогодні, вибрати власного відправника через Від кого: звірити 4 записи й кількості 3.75/4.75.\n2. Відкрити Отримано, вибрати власного LOCATION отримувача через Кому: звірити 2 окремі записи з кількостями 3.75/4.75.\n3. Завантажити глобальний Excel за сьогодні й порівняти позиції з повними API-списками обох вкладок.\nОчікування: Кількості та записи в обох UI-вкладках збігаються з Excel, два однакові переміщення не зливаються.\n\n### TC-REL-COL-UI-003 — Чекбокс глобального експорту та обидва режими [AC-06]\n1. Відкрити Експорт даних → Переміщення за сьогодні й перевірити точний підпис чекбокса та початковий false.\n2. Завантажити файл, увімкнути чекбокс, завантажити файл, вимкнути й повторно завантажити.\n3. Перевірити include_batches=false/true/false, заголовки, 8/12/8 власних рядків і суми кількостей за ID та ресурсом.\nОчікування: 20/22/20 колонок; партії лише в true; усі кількості збережені, сторонні рядки не зараховані до власних.\n\n## Запуск\n\n`powershell -File scripts/run_relocation_export_columns_dev.ps1`\n\nАбо Java 21: `mvn test -Denv=dev -Dsuite=relocation-export-columns -Duse.database=true -Dssh.enabled=false -Dframework.browser.channel=chrome`.\nОкремий output-каталог runner захищає результати сусідніх запусків.\nДля повтору лише UI: `powershell -File scripts/run_relocation_export_columns_dev.ps1 -Suite relocation-export-columns-ui`.\nTCM: REQ-REL-COL, 6 AC, 6 API та 3 UI кейси; середовище результатів — dev в обох TCM.\n\n22.10.2026 користувач підтвердив, що «ПМ без Цукрарня» і «СБС без ПМ» є правильними\nназвами. Очікування перевіряють ці точні рядки; скорочення до ПМ/СБС прибрано.\n\n## Повторний dev-прогін 22.10.2026 після погодження назв\n\nПовний набір завершився **8 PASS, 0 FAIL, 0 SKIP** в одному ізольованому запуску\n`target/rel-columns-approved-groups-20261022`. Обидві групові перевірки пройшли для\nматриці 4 групи × 3 kind; порядок колонок, кількості, відсутність дублів, період,\nреальний download та звірка видимих Видано/Отримано також пройшли.\nУсі конфігураційні методи й cleanup завершилися успішно: власні залишки очищено,\nресурси й локації архівовано, завершена історія збережена за правилами ERP.\n[Звіт](audits/2026-10-22/relocation-export-columns-dev-report.md),\n[результати](audits/2026-10-22/relocation-export-columns-dev-results.json).\n\n## Попередній прогін до уточнення назв\n\nІсторичні результати 8 кейсів: 6 PASS, 2 FAIL, 0 BLOCKED. Порядок колонок, три kind,\nперіод, регресія дублів, реальний download та видимі Видано/Отримано підтверджені.\nОбидва групові кейси мали FAIL через старе очікування коротких підписів ПМ / СБС.\n22.10.2026 це очікування виправлено за підтвердженням користувача; попередній опис\nрозбіжності більше не є відкритим дефектом. Старі результати збережено як історію.\nПісля нічної паузи dev ERP та PostgreSQL тимчасово відхиляли з’єднання. Доступ\nвідновився 22.10; окремий повтор періоду й двох UI-кейсів завершився 3 PASS.\nПомилки читання формату, include_batches і вибору UI-фільтрів виправлено та перевірено.\n\n[Звіт](audits/2026-10-21/relocation-export-columns-dev-report.md),\n[машинні результати](audits/2026-10-21/relocation-export-columns-dev-results.json),\n[розбіжність груп](audits/2026-10-21/relocation-export-columns-group-label-mismatch.md).\nДля додаткового мережево перерваного запуску виконано recovery cleanup 20 власних\nлокацій і 4 ресурсів. Точні ID доведені успішними POST-відповідями в\n[manifest](audits/2026-10-21/relocation-export-columns-pending-cleanup.json).\nВиконано `powershell -File scripts/run_relocation_export_cleanup.ps1`.\n[Recovery-звіт](audits/2026-10-21/relocation-export-columns-cleanup-recovery.json)\nпідтверджує порожні залишки та архівний стан усіх 20 локацій і 4 ресурсів.\nЗавершену історію збережено за правилами API.\n",
    "module": "REL",
    "priority": "CRITICAL",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-EDIT_REL",
    "acceptanceCriteria": [
      {
        "id": 849,
        "acId": "AC-01",
        "text": "Точний порядок без партій: ID; Надіслано; Отримано; Відправник; Група відправника; Отримувач; Група отримувача; Тип отримувача; Категорія; Назва; Кількість; Од. виміру; Накладна; Статус; Примітки; Постачальник; Тип БЧ; Тип Носія; Завод; Вага. При include_batches=true після Од. виміру додаються Партія; Тех карта. Заголовки унікальні.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-001"
        ]
      },
      {
        "id": 850,
        "acId": "AC-02",
        "text": "Тип отримувача відповідає kind саме отримувача: LOCATION → Локація, FLY_POINT → Точка вильоту, CREW → Екіпаж. Тип і група не підміняють одне одного.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-002"
        ]
      },
      {
        "id": 851,
        "acId": "AC-03",
        "text": "Група отримувача визначається ієрархією саме отримувача. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Правило перевіряється для всіх трьох kind.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-003"
        ]
      },
      {
        "id": 852,
        "acId": "AC-04",
        "text": "Група відправника визначається ієрархією саме відправника. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Відправник і отримувач різних груп не обмінюються значеннями.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-004"
        ]
      },
      {
        "id": 853,
        "acId": "AC-05",
        "text": "Excel відповідає повним вкладкам Видано й Отримано за той самий період: ті самі позиції, кількості, назви, категорії, статуси. За include_batches=false кілька партій ресурсу не множать рядки; два різні переміщення з однаковими видимими полями залишаються двома записами. Повторний експорт стабільний.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-005",
          "TC-REL-COL-UI-002"
        ]
      },
      {
        "id": 854,
        "acId": "AC-06",
        "text": "Період у UI передається як start/end. Чекбокс «Включити партії та техкарти» вимкнений за замовчуванням; false/true передаються як include_batches. Включний поточний день містить контрольні переміщення, наступний день їх не містить. Реальний download містить 20 колонок і 8 власних позицій без партій, 22 колонки й 12 рядків з партіями; повернення false відновлює 8 позицій без втрати легітимних дублів.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-006",
          "TC-REL-COL-UI-001",
          "TC-REL-COL-UI-003"
        ]
      }
    ]
  },
  "casesBefore": [
    {
      "id": 2083,
      "testId": "TC-REL-COL-API-001",
      "title": "Назви та точний порядок колонок",
      "description": "1. Експортувати поточний день як ADMIN.\n2. Відкрити аркуш Переміщення і порівняти всі заголовки.\nОчікування: Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку.\n\nАвтотест: [src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java](src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:56:21.825077",
      "executionStatusComment": null,
      "acceptanceCriterionId": 849,
      "acId": "AC-01",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати поточний день як ADMIN.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Відкрити аркуш Переміщення і порівняти всі заголовки.",
          "expectedText": "Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку."
        }
      ],
      "createdAt": "2026-10-21T14:58:48.265488",
      "updatedAt": "2026-12-07T14:56:21.857659"
    },
    {
      "id": 2084,
      "testId": "TC-REL-COL-API-002",
      "title": "Kind отримувача в кожному рядку",
      "description": "1. Створити завершені передачі на LOCATION, FLY_POINT і CREW.\n2. Експортувати день і знайти позиції за власними відправниками, отримувачами й ресурсами.\nОчікування: Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації.\n\nАвтотест: [src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java](src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:56:21.863368",
      "executionStatusComment": null,
      "acceptanceCriterionId": 850,
      "acId": "AC-02",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити завершені передачі на LOCATION, FLY_POINT і CREW.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Експортувати день і знайти позиції за власними відправниками, отримувачами й ресурсами.",
          "expectedText": "Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації."
        }
      ],
      "createdAt": "2026-10-21T14:58:50.200004",
      "updatedAt": "2026-12-07T14:56:21.895377"
    },
    {
      "id": 2085,
      "testId": "TC-REL-COL-API-003",
      "title": "Групи отримувача для матриці 4 × 3",
      "description": "1. Прочитати поточні корені груп через read-only JDBC; створити по три kind у кожній групі.\n2. Передати два ресурси з іншої групи й перевірити Група отримувача в кожній позиції Excel.\nОчікування: Всі 24 позиції мають точні ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші за ієрархією отримувача.\n\nАвтотест: [src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java](src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Всі 24 позиції мають точні ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші за ієрархією отримувача.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-10-27T16:14:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 851,
      "acId": "AC-03",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прочитати поточні корені груп через read-only JDBC; створити по три kind у кожній групі.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Передати два ресурси з іншої групи й перевірити Група отримувача в кожній позиції Excel.",
          "expectedText": "Всі 24 позиції мають точні ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші за ієрархією отримувача."
        }
      ],
      "createdAt": "2026-10-21T14:58:52.206263",
      "updatedAt": "2026-10-27T14:21:19.948546"
    },
    {
      "id": 2086,
      "testId": "TC-REL-COL-API-004",
      "title": "Група відправника незалежна від отримувача",
      "description": "1. Використати матрицю різних груп відправника й отримувача.\n2. Перевірити Група відправника для кожного ресурсу кожної передачі.\nОчікування: Всі 24 позиції мають групу відправника: ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші.\n\nАвтотест: [src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java](src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Всі 24 позиції мають групу відправника: ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-10-27T16:14:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 852,
      "acId": "AC-04",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Використати матрицю різних груп відправника й отримувача.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити Група відправника для кожного ресурсу кожної передачі.",
          "expectedText": "Всі 24 позиції мають групу відправника: ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші."
        }
      ],
      "createdAt": "2026-10-21T14:58:54.085943",
      "updatedAt": "2026-10-27T14:21:19.984188"
    },
    {
      "id": 2087,
      "testId": "TC-REL-COL-API-005",
      "title": "Регресія дублів і звірка обох вкладок",
      "description": "1. Створити чотири завершені передачі, включно з двома однаковими за отримувачем і кількостями.\n2. Прочитати всі сторінки Видано й Отримано з size=2 та порівняти ID і позиції.\n3. Двічі експортувати той самий період; порівняти multisets позицій і кількості.\nОчікування: Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу.\n\nАвтотест: [src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java](src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:56:21.901275",
      "executionStatusComment": null,
      "acceptanceCriterionId": 853,
      "acId": "AC-05",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чотири завершені передачі, включно з двома однаковими за отримувачем і кількостями.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати всі сторінки Видано й Отримано з size=2 та порівняти ID і позиції.",
          "expectedText": null
        },
        {
          "stepOrder": 3,
          "actionText": "Двічі експортувати той самий період; порівняти multisets позицій і кількості.",
          "expectedText": "Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу."
        }
      ],
      "createdAt": "2026-10-21T14:58:59.107591",
      "updatedAt": "2026-12-07T14:56:21.935516"
    },
    {
      "id": 2088,
      "testId": "TC-REL-COL-API-006",
      "title": "Включний період та виключення сусіднього дня",
      "description": "1. Експортувати start=end=сьогодні для чотирьох контрольних передач.\n2. Експортувати start=end=завтра.\nОчікування: Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений.\n\nАвтотест: [src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java](src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:56:21.942142",
      "executionStatusComment": null,
      "acceptanceCriterionId": 854,
      "acId": "AC-06",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати start=end=сьогодні для чотирьох контрольних передач.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Експортувати start=end=завтра.",
          "expectedText": "Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений."
        }
      ],
      "createdAt": "2026-10-21T14:59:00.911355",
      "updatedAt": "2026-12-07T14:56:21.979765"
    },
    {
      "id": 2089,
      "testId": "TC-REL-COL-UI-001",
      "title": "Реальний download із Експорт даних",
      "description": "1. Як ADMIN відкрити Експорт даних, вибрати Переміщення й поточний день.\n2. Натиснути Експорт в Excel; перевірити GET, точні start/end, include_batches=false та файл .xlsx.\n3. Прочитати завантажений файл і порівняти заголовки, kind та позиції з обома журналами.\nОчікування: Реальний XLSX містить правильні 20 колонок, три kind та рівно 8 контрольних позицій.\n\nАвтотест: [src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java](src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Реальний XLSX містить правильні 20 колонок, три kind та рівно 8 контрольних позицій.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-COL-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-10-27T16:17:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 854,
      "acId": "AC-06",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Як ADMIN відкрити Експорт даних, вибрати Переміщення й поточний день.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Натиснути Експорт в Excel; перевірити GET, точні start/end, include_batches=false та файл .xlsx.",
          "expectedText": null
        },
        {
          "stepOrder": 3,
          "actionText": "Прочитати завантажений файл і порівняти заголовки, kind та позиції з обома журналами.",
          "expectedText": "Реальний XLSX містить правильні 20 колонок, три kind та рівно 8 контрольних позицій."
        }
      ],
      "createdAt": "2026-10-21T14:59:03.346744",
      "updatedAt": "2026-10-27T14:21:20.093046"
    },
    {
      "id": 2090,
      "testId": "TC-REL-COL-UI-002",
      "title": "Звірка видимих Видано й Отримано з Excel",
      "description": "1. Відкрити Видано за сьогодні, вибрати власного відправника через Від кого: звірити 4 записи й кількості 3.75/4.75.\n2. Відкрити Отримано, вибрати власного LOCATION отримувача через Кому: звірити 2 окремі записи з кількостями 3.75/4.75.\n3. Завантажити глобальний Excel за сьогодні й порівняти позиції з повними API-списками обох вкладок.\nОчікування: Кількості та записи в обох UI-вкладках збігаються з Excel, два однакові переміщення не зливаються.\n\nАвтотест: [src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java](src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "Кількості та записи в обох UI-вкладках збігаються з Excel, два однакові переміщення не зливаються.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-COL-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-10-27T16:18:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 853,
      "acId": "AC-05",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити Видано за сьогодні, вибрати власного відправника через Від кого: звірити 4 записи й кількості 3.75/4.75.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Відкрити Отримано, вибрати власного LOCATION отримувача через Кому: звірити 2 окремі записи з кількостями 3.75/4.75.",
          "expectedText": null
        },
        {
          "stepOrder": 3,
          "actionText": "Завантажити глобальний Excel за сьогодні й порівняти позиції з повними API-списками обох вкладок.",
          "expectedText": "Кількості та записи в обох UI-вкладках збігаються з Excel, два однакові переміщення не зливаються."
        }
      ],
      "createdAt": "2026-10-21T14:59:05.180602",
      "updatedAt": "2026-10-27T14:21:20.123851"
    },
    {
      "id": 2207,
      "testId": "TC-REL-COL-UI-003",
      "title": "Чекбокс глобального експорту та обидва режими",
      "description": "1. Відкрити Експорт даних → Переміщення за сьогодні й перевірити точний підпис чекбокса та початковий false.\n2. Завантажити файл, увімкнути чекбокс, завантажити файл, вимкнути й повторно завантажити.\n3. Перевірити include_batches=false/true/false, заголовки, 8/12/8 власних рядків і суми кількостей за ID та ресурсом.\nОчікування: 20/22/20 колонок; партії лише в true; усі кількості збережені, сторонні рядки не зараховані до власних.\n\nАвтотест: [src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java](src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java)",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Java 21; Chrome; ADMIN; динамічно створені батьківські та дочірні локації й ізольовані ресурси.",
      "testData": "Див. docs/REQ-REL-COL.md",
      "expectedResult": "20/22/20 колонок; партії лише в true; усі кількості збережені, сторонні рядки не зараховані до власних.",
      "tags": "relocation,excel,refactor,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-COL-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-10-27T16:18:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 854,
      "acId": "AC-06",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити Експорт даних → Переміщення за сьогодні й перевірити точний підпис чекбокса та початковий false.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Завантажити файл, увімкнути чекбокс, завантажити файл, вимкнути й повторно завантажити.",
          "expectedText": null
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити include_batches=false/true/false, заголовки, 8/12/8 власних рядків і суми кількостей за ID та ресурсом.",
          "expectedText": "20/22/20 колонок; партії лише в true; усі кількості збережені, сторонні рядки не зараховані до власних."
        }
      ],
      "createdAt": "2026-10-27T11:35:08.525138",
      "updatedAt": "2026-10-27T14:21:20.157392"
    }
  ],
  "sync": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05",
        "AC-06"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-REL-COL-API-001",
        "TC-REL-COL-API-002",
        "TC-REL-COL-API-003",
        "TC-REL-COL-API-004",
        "TC-REL-COL-API-005",
        "TC-REL-COL-API-006",
        "TC-REL-COL-UI-001",
        "TC-REL-COL-UI-002",
        "TC-REL-COL-UI-003"
      ]
    },
    "verification": {
      "featureId": "REQ-REL-COL",
      "parentFeatureId": "REQ-EDIT_REL",
      "status": "ACTIVE",
      "documentationLength": 10118,
      "documentationSha256": "74993b70902ea16e76ad00dbc4d2f481525f8e6bb91bc011070ededce4d5ce4a",
      "sourceDocumentationSha256": "74993b70902ea16e76ad00dbc4d2f481525f8e6bb91bc011070ededce4d5ce4a",
      "requiredAcPresent": true,
      "managedAcCount": 6,
      "managedCaseCount": 9,
      "automatedCaseCount": 9,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-REL-COL-API-001": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-COL-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 2
        },
        "TC-REL-COL-API-002": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-COL-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 2
        },
        "TC-REL-COL-API-003": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-COL-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 2
        },
        "TC-REL-COL-API-004": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-COL-API-004"
          ],
          "uiAutomationIds": [],
          "stepCount": 2
        },
        "TC-REL-COL-API-005": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-COL-API-005"
          ],
          "uiAutomationIds": [],
          "stepCount": 3
        },
        "TC-REL-COL-API-006": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-COL-API-006"
          ],
          "uiAutomationIds": [],
          "stepCount": 2
        },
        "TC-REL-COL-UI-001": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-COL-UI-001"
          ],
          "stepCount": 3
        },
        "TC-REL-COL-UI-002": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-COL-UI-002"
          ],
          "stepCount": 3
        },
        "TC-REL-COL-UI-003": {
          "featureId": "REQ-REL-COL",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-COL-UI-003"
          ],
          "stepCount": 3
        }
      }
    }
  },
  "feature": {
    "id": 176,
    "featureId": "REQ-REL-COL",
    "title": "Експорт даних — Переміщення: порядок колонок, групи та kind",
    "description": "Група отримувача після Отримувач, новий Тип отримувача (kind), Група відправника після Видав; регресія дублів із повною звіркою Видано/Отримано.",
    "documentation": "# REQ-REL-COL — Експорт даних → Переміщення: колонки\n\n## Контракт\n\nЕкран `/export-analytics`, тип «Переміщення», кнопка «Експорт в Excel».\nЗапит `GET /api/v1/export-analytics/export-relocation?start=YYYY-MM-DD&end=YYYY-MM-DD`.\nАктуальний UI додатково передає `include_batches=false`; API за замовчуванням також агрегує партії.\nАркуш `Переміщення`; спільний контракт з Видано/Отримано та Логістикою описано у [REQ-EDIT_REL-011](REQ-REL-EXPORT-REFACTOR.md).\nБез include_batches або з false — один рядок позиції; true додає деталізацію партій.\n\n- **AC-01:** Точний порядок без партій: ID; Надіслано; Отримано; Відправник; Група відправника; Отримувач; Група отримувача; Тип отримувача; Категорія; Назва; Назва в накладній; Кількість; Од. виміру; Накладна; Статус; Примітки; Постачальник; Тип БЧ; Тип Носія; Завод; Вага. При include_batches=true після Од. виміру додаються Партія; Тех карта. Заголовки унікальні.\n- **AC-02:** Тип отримувача відповідає kind саме отримувача: LOCATION → Локація, FLY_POINT → Точка вильоту, CREW → Екіпаж. Тип і група не підміняють одне одного.\n- **AC-03:** Група отримувача визначається ієрархією саме отримувача. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Правило перевіряється для всіх трьох kind.\n- **AC-04:** Група відправника визначається ієрархією саме відправника. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Відправник і отримувач різних груп не обмінюються значеннями.\n- **AC-05:** Excel відповідає повним вкладкам Видано й Отримано за той самий період: ті самі позиції, кількості, назви, категорії, статуси. За include_batches=false кілька партій ресурсу не множать рядки; два різні переміщення з однаковими видимими полями залишаються двома записами. Повторний експорт стабільний.\n- **AC-06:** Період у UI передається як start/end. Чекбокс «Включити партії та техкарти» вимкнений за замовчуванням; false/true передаються як include_batches. Включний поточний день містить контрольні переміщення, наступний день їх не містить. Реальний download містить 21 колонку і 8 власних позицій без партій, 23 колонки й 12 рядків з партіями; повернення false відновлює 8 позицій без втрати легітимних дублів.\n\n## Дані й незалежне очікування\n\n`RelocationExportColumnsFixture` створює лише власні локації та два унікальні ресурси.\nВідправник має попартійний облік цих ресурсів. Іменовані партії створює інвентаризація,\nа у видаткове переміщення потрапляють перевірені UUID і кількості з інвентарю.\nОдна позиція містить дві партії 1.25 + 2.5 = 3.75, друга — 4.75.\nБазовий набір: три kind та повторна передача на першу локацію, 4 переміщення / 8 позицій.\nМатриця: 4 групи × 3 kind, відправник завжди іншої групи, 12 переміщень / 24 позиції.\nМатриця читає PostgreSQL (`storage`, `business_unit_filter`, `cukrarnia_storage`) через\n`RemainderExportParents`; SQL нічого не змінює. Налаштування груп залишаються спільними.\nБез JDBC два групові кейси явно SKIP, це не вважається підтвердженням груп.\n\nOracle для дублів: сторінки API, які живлять вкладки «Видано» та «Отримано», читаються\nдо кінця з size=2; порівнюються ID переміщень між перспективами й очікуваними ID.\nПотім позиції розгортаються в multiset (ID переміщення, відправник, отримувач, ресурс, кількість),\nтож зайві рядки, пропуски та видалення легітимного однакового запису дають FAIL.\nUI додатково перевіряє видимі кількості та 4/2 записи на власних робочих локаціях.\nXLSX і скриншоти додаються до Allure. Dev забороняє видалення завершеної історії.\nПісля тестів фікстура вимикає попартійний облік для тестових ресурсів, видаляє власні рядки\nзалишків та архівує ресурси й локації. ID завершених переміщень додаються до Allure.\nПомилки cleanup не приховуються.\n\n## Тест-кейси\n\n### TC-REL-COL-API-001 — Назви та точний порядок колонок [AC-01]\n1. Експортувати поточний день як ADMIN.\n2. Відкрити аркуш Переміщення і порівняти всі заголовки.\nОчікування: Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку.\n\n### TC-REL-COL-API-002 — Kind отримувача в кожному рядку [AC-02]\n1. Створити завершені передачі на LOCATION, FLY_POINT і CREW.\n2. Експортувати день і знайти позиції за власними відправниками, отримувачами й ресурсами.\nОчікування: Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації.\n\n### TC-REL-COL-API-003 — Групи отримувача для матриці 4 × 3 [AC-03]\n1. Прочитати поточні корені груп через read-only JDBC; створити по три kind у кожній групі.\n2. Передати два ресурси з іншої групи й перевірити Група отримувача в кожній позиції Excel.\nОчікування: Всі 24 позиції мають точні ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші за ієрархією отримувача.\n\n### TC-REL-COL-API-004 — Група відправника незалежна від отримувача [AC-04]\n1. Використати матрицю різних груп відправника й отримувача.\n2. Перевірити Група відправника для кожного ресурсу кожної передачі.\nОчікування: Всі 24 позиції мають групу відправника: ПМ без Цукрарня, СБС без ПМ, Цукрарня або Інші.\n\n### TC-REL-COL-API-005 — Регресія дублів і звірка обох вкладок [AC-05]\n1. Створити чотири завершені передачі, включно з двома однаковими за отримувачем і кількостями.\n2. Прочитати всі сторінки Видано й Отримано з size=2 та порівняти ID і позиції.\n3. Двічі експортувати той самий період; порівняти multisets позицій і кількості.\nОчікування: Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу.\n\n### TC-REL-COL-API-006 — Включний період та виключення сусіднього дня [AC-06]\n1. Експортувати start=end=сьогодні для чотирьох контрольних передач.\n2. Експортувати start=end=завтра.\nОчікування: Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений.\n\n### TC-REL-COL-UI-001 — Реальний download із Експорт даних [AC-06]\n1. Як ADMIN відкрити Експорт даних, вибрати Переміщення й поточний день.\n2. Натиснути Експорт в Excel; перевірити GET, точні start/end, include_batches=false та файл .xlsx.\n3. Прочитати завантажений файл і порівняти заголовки, kind та позиції з обома журналами.\nОчікування: Реальний XLSX містить правильні 21 колонку, три kind та рівно 8 контрольних позицій.\n\n### TC-REL-COL-UI-002 — Звірка видимих Видано й Отримано з Excel [AC-05]\n1. Відкрити «Видано» за сьогодні. Замінити початковий фільтр «Від кого» на створеного відправника й звірити ID і кількості 3.75/4.75 у кожному з чотирьох переміщень.\n2. Відкрити «Отримано». Замінити початковий фільтр «Кому» на створеного отримувача типу LOCATION і звірити ID та кількості 3.75/4.75 у кожному з двох переміщень.\n3. Завантажити глобальний Excel за сьогодні й порівняти позиції з повними API-списками обох вкладок.\nОчікування: Кількості та записи в обох UI-вкладках збігаються з Excel, два однакові переміщення не зливаються.\n\n### TC-REL-COL-UI-003 — Чекбокс глобального експорту та обидва режими [AC-06]\n1. Відкрити Експорт даних → Переміщення за сьогодні й перевірити точний підпис чекбокса та початковий false.\n2. Завантажити файл, увімкнути чекбокс, завантажити файл, вимкнути й повторно завантажити.\n3. Перевірити include_batches=false/true/false, заголовки, 8/12/8 власних рядків і суми кількостей за ID та ресурсом.\nОчікування: 21/23/21 колонка; партії лише в true; усі кількості збережені, сторонні рядки не зараховані до власних.\n\n## Запуск\n\n`powershell -File scripts/run_relocation_export_columns_dev.ps1`\n\nАбо Java 21: `mvn test -Denv=dev -Dsuite=relocation-export-columns -Duse.database=true -Dssh.enabled=false -Dframework.browser.channel=chrome`.\nОкремий output-каталог runner захищає результати сусідніх запусків.\nДля повтору лише UI: `powershell -File scripts/run_relocation_export_columns_dev.ps1 -Suite relocation-export-columns-ui`.\nTCM: REQ-REL-COL, 6 AC, 6 API та 3 UI кейси; середовище результатів — dev в обох TCM.\n\n22.10.2026 користувач підтвердив, що «ПМ без Цукрарня» і «СБС без ПМ» є правильними\nназвами. Очікування перевіряють ці точні рядки; скорочення до ПМ/СБС прибрано.\n\n## Повторний dev-прогін 22.10.2026 після погодження назв\n\nПовний набір завершився **8 PASS, 0 FAIL, 0 SKIP** в одному ізольованому запуску\n`target/rel-columns-approved-groups-20261022`. Обидві групові перевірки пройшли для\nматриці 4 групи × 3 kind; порядок колонок, кількості, відсутність дублів, період,\nреальний download та звірка видимих Видано/Отримано також пройшли.\nУсі конфігураційні методи й cleanup завершилися успішно: власні залишки очищено,\nресурси й локації архівовано, завершена історія збережена за правилами ERP.\n[Звіт](audits/2026-10-22/relocation-export-columns-dev-report.md),\n[результати](audits/2026-10-22/relocation-export-columns-dev-results.json).\n\n## Попередній прогін до уточнення назв\n\nІсторичні результати 8 кейсів: 6 PASS, 2 FAIL, 0 BLOCKED. Порядок колонок, три kind,\nперіод, регресія дублів, реальний download та видимі Видано/Отримано підтверджені.\nОбидва групові кейси мали FAIL через старе очікування коротких підписів ПМ / СБС.\n22.10.2026 це очікування виправлено за підтвердженням користувача; попередній опис\nрозбіжності більше не є відкритим дефектом. Старі результати збережено як історію.\nПісля нічної паузи dev ERP та PostgreSQL тимчасово відхиляли з’єднання. Доступ\nвідновився 22.10; окремий повтор періоду й двох UI-кейсів завершився 3 PASS.\nПомилки читання формату, include_batches і вибору UI-фільтрів виправлено та перевірено.\n\n[Звіт](audits/2026-10-21/relocation-export-columns-dev-report.md),\n[машинні результати](audits/2026-10-21/relocation-export-columns-dev-results.json),\n[розбіжність груп](audits/2026-10-21/relocation-export-columns-group-label-mismatch.md).\nДля додаткового мережево перерваного запуску виконано recovery cleanup 20 власних\nлокацій і 4 ресурсів. Точні ID доведені успішними POST-відповідями в\n[manifest](audits/2026-10-21/relocation-export-columns-pending-cleanup.json).\nВиконано `powershell -File scripts/run_relocation_export_cleanup.ps1`.\n[Recovery-звіт](audits/2026-10-21/relocation-export-columns-cleanup-recovery.json)\nпідтверджує порожні залишки та архівний стан усіх 20 локацій і 4 ресурсів.\nЗавершену історію збережено за правилами API.\n",
    "module": "REL",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-EDIT_REL",
    "acceptanceCriteria": [
      {
        "id": 849,
        "acId": "AC-01",
        "text": "Точний порядок без партій: ID; Надіслано; Отримано; Відправник; Група відправника; Отримувач; Група отримувача; Тип отримувача; Категорія; Назва; Назва в накладній; Кількість; Од. виміру; Накладна; Статус; Примітки; Постачальник; Тип БЧ; Тип Носія; Завод; Вага. При include_batches=true після Од. виміру додаються Партія; Тех карта. Заголовки унікальні.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-001"
        ]
      },
      {
        "id": 850,
        "acId": "AC-02",
        "text": "Тип отримувача відповідає kind саме отримувача: LOCATION → Локація, FLY_POINT → Точка вильоту, CREW → Екіпаж. Тип і група не підміняють одне одного.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-002"
        ]
      },
      {
        "id": 851,
        "acId": "AC-03",
        "text": "Група отримувача визначається ієрархією саме отримувача. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Правило перевіряється для всіх трьох kind.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-003"
        ]
      },
      {
        "id": 852,
        "acId": "AC-04",
        "text": "Група відправника визначається ієрархією саме відправника. Погоджені 22.10.2026 точні значення: ПМ без Цукрарня, СБС без ПМ, Цукрарня, Інші. Відправник і отримувач різних груп не обмінюються значеннями.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-004"
        ]
      },
      {
        "id": 853,
        "acId": "AC-05",
        "text": "Excel відповідає повним вкладкам Видано й Отримано за той самий період: ті самі позиції, кількості, назви, категорії, статуси. За include_batches=false кілька партій ресурсу не множать рядки; два різні переміщення з однаковими видимими полями залишаються двома записами. Повторний експорт стабільний.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-005",
          "TC-REL-COL-UI-002"
        ]
      },
      {
        "id": 854,
        "acId": "AC-06",
        "text": "Період у UI передається як start/end. Чекбокс «Включити партії та техкарти» вимкнений за замовчуванням; false/true передаються як include_batches. Включний поточний день містить контрольні переміщення, наступний день їх не містить. Реальний download містить 21 колонку і 8 власних позицій без партій, 23 колонки й 12 рядків з партіями; повернення false відновлює 8 позицій без втрати легітимних дублів.",
        "featureDbId": 176,
        "featureId": "REQ-REL-COL",
        "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
        "testIds": [
          "TC-REL-COL-API-006",
          "TC-REL-COL-UI-001",
          "TC-REL-COL-UI-003"
        ]
      }
    ]
  },
  "readbackVerified": true
}
```
