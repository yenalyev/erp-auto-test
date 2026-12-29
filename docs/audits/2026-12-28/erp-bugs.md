# Розбіжності ERP у локальному UI-прогоні

28 грудня 2026 · [Зведення](ui-regression.md) · [Матриця методів](ui-triage.md)

Спостереження зіставлені з вимогами, зафіксованими в автотестах, на погоджених ревізіях. Пріоритети запропоновані для перевірки командою. Запис у цьому переліку не означає, що створено зовнішній тікет або встановлено першопричину. Посилання XML ведуть до локальних результатів, ідентифікатори — до коду сценаріїв.

## Розбіжності з вимогами автотестів

### Підтвердження чужого переміщення

**Пріоритет високий.** Два тестові склади належать до спільної області CREWS, комірники отримали окремі набори локацій. Комірник А не може редагувати передачу Б, однак підтвердження тієї самої передачі повернуло HTTP 200 і FINISHED замість очікуваного 403.

Перевірити авторизацію при зміні стану. Тест перервано на прийманні, скасування в цьому сценарії не перевірене.

[TC-REL-EDIT-SCOPE-002](../../../src/test/java/com/erp/tests/ui/BattalionRelocationEditUiTest.java#L426) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · BattalionRelocationEditUiTest.java:434)

### Втрата десяткового роздільника

**Пріоритет високий.** У полі кількості форми видачі ввести 1,5. Очікувана нормалізація до 1.5, у полі отримано 15.

У RelocationItemRow.tsx, рядки 271–277, нативне поле number передає значення без нормалізації коми. Контроль із крапкою проходить. Збій зафіксовано в Chromium під час введення клавішами. Збереження кількості на сервері не перевірялося.

[TC-UI-WMS-ITEM-004](../../../src/test/java/com/erp/tests/ui/RelocationSendFormItemsUiTest.java#L172) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · RelocationSendFormItemsUiTest.java:186)

### У втрати потрапляє відправлена кількість

**Пріоритет високий.** Відправлено 10, прийнято 4. Для WRITE_OFF очікується залишок 6, у вкладці «Втрачено» отримано 10.

У lost-relocation-columns.tsx використано спільне поле itemsField. Воно передає items у RelocationListCell, де відображається item.amount. Звірити це поле відповіді зі списанням. Розбіжність у вкладці не доводить помилки балансу складу.

[TC-UI-INC-PD-003](../../../src/test/java/com/erp/tests/ui/RelocationIncidentUITest.java#L304) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · RelocationIncidentUITest.java:325)

### Зведення виконання змішує одиниці

**Пріоритет високий.** Для плану зі штучними виробами і вагою «Зроблено / Ціль» показує 32 / 32 замість 7 / 7 за умовою TC-PLN-005.

У StatisticsFacade.java, рядки 206–220, перевірка isCountableUnit обмежує тільки totalProduced. Поля totalProducedGoal і totalGoal враховують і кілограми. Саме ці два значення відображає PlanKpiStrip.tsx, рядки 111–113. Водночас ExecutionTable.tsx, рядок 70, відбирає штучні одиниці. Узгодити обидва підсумки.

[TC-PLN-005](../../../src/test/java/com/erp/tests/ui/PlanExecutionUiTest.java#L367) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-2/surefire-2/testng-results.xml) · PlanExecutionUiTest.java:408)

### Пізня відповідь скидає фільтр плану

**Пріоритет середній.** Затримати першу відповідь, відфільтрувати три матеріали, потім завершити попередній запит. Повертається також четвертий контрольний продукт.

Відтворено з керованою затримкою в тесті. Перевірити, до якої вибірки застосовується масова дія.

[TC-UI-PLANEXEC-017](../../../src/test/java/com/erp/tests/ui/PlanExecutionImprovementUiTest.java#L264) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-3/surefire-2/testng-results.xml) · PlanExecutionImprovementUiTest.java:287)

### Зміна локації не звужує список інвентаризацій адміністратора

**Пріоритет середній.** Перейти з усіх локацій на А. Залишається рядок іншої гілки, GET з parentStorageId=A не надійшов. Контроль зі спостерігачем проходить.

У InventoryProcessesPage.tsx, рядок 99, для isAdmin завжди обирається undefined. Відоме розходження з TC-INV-ADMIN-UI-005.

[TC-INV-ADMIN-UI-005](../../../src/test/java/com/erp/tests/ui/InventoryAdminUiTest.java#L96) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-4/surefire-1/testng-results.xml) · InventoryAdminUiTest.java:160)

### Дата видачі на межі київської доби

**Пріоритет середній.** При переведенні контрольованого часу за київську північ у браузері UTC форма показала 11.10.2026 замість 12.10.2026.

У dateTimeUtil.ts, рядки 34–40, getTodayStr використовує зміщення браузера. Форму перевірено на 21:30 UTC 11 жовтня, коли в Києві вже 12 жовтня. Звірити початкове значення і межу календаря за Europe/Kyiv.

[TC-UI-REL-DATE-001](../../../src/test/java/com/erp/tests/ui/RelocationFutureDateUiTest.java#L36) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · RelocationFutureDateUiTest.java:49)

### У бічному меню немає кількості переміщень

**Пріоритет середній.** Після створення руху та при перезавантаженні іншої вкладки очікувані лічильники 1 і 3, в обох випадках бічне меню повертає порожній текст.

Перевірка відрізняє лічильник вкладки від бічного меню. Уточнити збереження обох за поточним дизайном.

[TC-CMOV-UI-009](../../../src/test/java/com/erp/tests/ui/CrewMovesUiTest.java#L205) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-4/surefire-3/testng-results.xml) · CrewMovesUiTest.java:234) · [TC-CMOV-UI-006](../../../src/test/java/com/erp/tests/ui/CrewMovesUiTest.java#L176) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-4/surefire-3/testng-results.xml) · CrewMovesUiTest.java:184)

### Форма браку обрізає список файлів

**Пріоритет середній.** Вибрати або перетягнути шість малих документів у межах сумарного ліміту. В обох випадках прийнято п’ять.

Спільний компонент documentLimits.ts задає MAX_DOCUMENTS=5. Узгодити ліміт для браку з контрактом і сервером.

[TC-DEF-ATT-UI-03](../../../src/test/java/com/erp/tests/ui/DefectAttachmentsUiTest.java#L73) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-4/surefire-3/testng-results.xml) · DefectAttachmentsUiTest.java:78) · [TC-DEF-ATT-UI-02](../../../src/test/java/com/erp/tests/ui/DefectAttachmentsUiTest.java#L56) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-4/surefire-3/testng-results.xml) · DefectAttachmentsUiTest.java:69)

### Автозбереження шаблону комплекту

**Пріоритет середній.** Обрати «Без шаблону». За AC4 прапорець автоматичного збереження має бути увімкнений. У KitReceiptSection.tsx доступна лише окрема кнопка створення шаблону.

Підтвердити актуальність AC4. Тест зберігає перевірку початкового стану.

[TC-KIT-RCV-UI-002](../../../src/test/java/com/erp/tests/ui/KitReceiptUiTest.java#L52) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-3/surefire-1/testng-results.xml) · KitReceiptUiTest.java:55)

### Повтор серійного номера між комплектами

**Пріоритет середній.** Після видалення дубля в межах першого комплекту збереження дозволене. При додаванні того самого номера в інший комплект кнопка блокується.

AC8 передбачає попередження зі збереженням. Звірити бізнес-правило унікальності між комплектами.

[TC-KIT-RCV-UI-006](../../../src/test/java/com/erp/tests/ui/KitReceiptUiTest.java#L102) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-3/surefire-1/testng-results.xml) · KitReceiptUiTest.java:111)

### Легенда графа перекриває назву

**Пріоритет низький.** Відкрити граф версії техкарти з десятьма виходами. Десятий підпис перетинається з легендою.

Перевірити вільне місце під легенду за розміром вікна тесту.

[TC-TM-GRAPH-UI-007](../../../src/test/java/com/erp/tests/ui/TechMapGraphUiTest.java#L128) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-4/surefire-2/testng-results.xml) · TechMapGraphPage.java:60)

### Висота фільтра на планшеті

**Пріоритет низький.** Елемент logistics-filter-from має 32 px замість очікуваних щонайменше 44 px.

Критерій стосується цільового планшетного режиму.

[TC-TR-UI-005](../../../src/test/java/com/erp/tests/ui/TransportRequestUiTest.java#L75) ([XML R7](../../../target/ui-audit-1226-r7/runs/d2f0ba76-6230-4f0f-8c28-e71f4d579bf0/worker-1/surefire-9/testng-results.xml) · TransportRequestUiTest.java:90)

## Потребують підтвердження правил доступу

### Маскування назв локацій

У журналі API для стороннього відправника повернув назву замість _приховано_. У фільтрах відправника й одержувача відрізняються псевдоніми та фактичні назви.

Перевірити ефективні права акторів та правила REGIONS і FULL_ACCESS. Потрібне підтвердження меж видимості.

[TC-UI-CREW-014](../../../src/test/java/com/erp/tests/ui/CrewJournalNameVisibilityUiTest.java#L201) ([XML R8](../../../target/ui-audit-1226-r8/runs/7a1e9608-058c-4d0c-931b-7384b15a21bc/worker-4/surefire-2/testng-results.xml) · CrewJournalNameVisibilityUiTest.java:253) · [TC-REL-FLT-VIS-UI-006](../../../src/test/java/com/erp/tests/ui/RelocationFilterVisibilityUiTest.java#L129) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · RelocationFilterVisibilityUiTest.java:176) · [TC-REL-FLT-VIS-UI-005](../../../src/test/java/com/erp/tests/ui/RelocationFilterVisibilityUiTest.java#L119) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · RelocationFilterVisibilityUiTest.java:176)

### Видимість підказок вантажу

У списку лишається контрольний ресурс поза очікуваною областю та ресурс після відкликання доступу. При зміні локації отримано три варіанти замість двох.

Розрізнити дозволи каталогу, області вибраного складу і кеш. Створення заявки з недоступним ресурсом цими перевірками не доведено.

[TC-TR-VIS-UI-003](../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#L36) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-2/surefire-3/testng-results.xml) · TransportRequestVisibilityUiTest.java:41) · [TC-TR-VIS-UI-004](../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#L45) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-2/surefire-3/testng-results.xml) · TransportRequestVisibilityUiTest.java:56) · [TC-TR-VIS-UI-007](../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#L100) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-2/surefire-3/testng-results.xml) · TransportRequestVisibilityUiTest.java:114)

### Склад бачить рухи точок

Журнали в обраній локації містять рухи, які за сценарієм мають бути видимими тільки на інших рівнях.

Відокремити успадкування області CREWS від власних операцій складу.

[TC-UI-REL-EDIT-012](../../../src/test/java/com/erp/tests/ui/BattalionRelocationEditUiTest.java#L322) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · BattalionRelocationEditUiTest.java:364) · [TC-UI-REL-EDIT-015](../../../src/test/java/com/erp/tests/ui/BattalionRelocationEditUiTest.java#L394) ([XML R6](../../../target/ui-audit-1226-r6/runs/add5ffd3-3e4f-4858-a000-01a097ec6a0a/worker-1/surefire-1/testng-results.xml) · BattalionRelocationEditUiTest.java:576)

## Що не зараховано як доведені дефекти ERP

- Недоступні старі файли в локальному сховищі, відсутні довідникові дані та недоставлені сповіщення.
- Таймаути переходів, локаторів або сесій без незалежного підтвердження порушення вимоги.
- Помилка підготовки надходження без постачальника, технічні статуси dry-run і розбіжності, які не повторилися.

Решту перевірок, для яких не вистачає доказів або потрібне уточнення чинної вимоги, наведено в [матриці](ui-triage.md).
