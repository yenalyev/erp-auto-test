# Перевірка відповідального та тимчасового використання — 17.12.2026

Статус роботи агента: частково виконано — виявлено дефекти; частину сценаріїв заблоковано відсутнім UI, API-контракт уточнено користувачем. ERP dev: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Перед запуском endpoint відповів 401 на неавторизований `/api/v1/users/me`. Browser form login та ApiExecutor використовують конфігурацію середовища; секрети не включено до доказів.

## Джерело контракту та актуальність коду

Контракт: [REQ-EQU-RESP](../../../REQ-EQU-RESP.md), опис користувача 17.12.2026. Продуктовий код не редагувався.

| Репозиторій | Forgejo URL | Checkout гілка / HEAD | Remote develop / фактично прочитано | Результат |
|---|---|---|---|---|
| Backend `../tk` | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka`, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `ce3be478a26e9ed2bab044d93a2235bd7d3aa00c` | fetch успішний; checkout має локальні зміни, тому читання `git show/grep forgejo/develop`; локальний develop має 0 власних комітів і відстає на 478 |
| Frontend `../tk-ui` | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka`, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `5a59a6f972e75f7e4e5c1710197644422079fe25` | fetch: Authentication failed, свіжість не підтверджено; checkout має локальні зміни; читання наявного remote ref; локальний develop має 0 власних комітів і відстає на 581 |

Локальний код не доводить, що ці ревізії розгорнуто на dev. GitLab origin не використовувався як джерело develop.

## Простежуваність перед запуском

| AC | TC → метод | Запланована перевірка / межа |
|---|---|---|
| AC-01 | TC-EQU-RESP-API-001 → filteredSelectionUpdatesOnlyMarkedAsset; API-002 → responsibleLifecyclePreservesTemporaryUse; UI-001 → serviceBulkHasResponsibleAndMixedWarning | API змішана вибірка та lifecycle; UI поле й варіанти. UI попередження X/Y не покрите: поточна вітрина містить лише своє позначене майно. |
| AC-02 | API-003 → serviceCannotAssignOrReturnTemporaryUse; UI-001 | Точний 403 на видачу/повернення, GET незмінності; приховане поле у service bulk. |
| AC-03 | API-004 → locationOwnerCanUseUnmarkedButCannotChangeResponsible; UI-002 → ownerBulkShowsReadOnlyResponsibleAndTemporaryUse | Динамічний owner, своє непозначене майно, чужа локація, заборона responsible; UI readonly та видача. |
| AC-04 | API-007 → candidatesAndIndependentFilters; UI-003 → columnsAndIndependentUiFilters; UI-004 → downloadedExcelContainsBothPeopleInTheirColumns | Незалежні API/UI фільтри, заголовки, справжній UI download і POI-комірки XLSX. |
| AC-05 | API-006 → returnAllowsRelocationAndKeepsResponsible | Блокування одиниці при movement/write-off. Комплект з виданим компонентом ще не покрито. |
| AC-06 | API-006 | Return→send→receive, повторні GET, responsible збережений. |
| AC-07 | API-005 → removingServiceClearsOnlyResponsible | Multipart edit зі snapshot, serviceId=null; responsible очищений, assignee незмінний. |
| AC-08 | UI-005 → serviceCanOpenNewPersonRequestForm | Лише entrypoint і поля форми; відправлення, дзвіночок і needs-attention не перевірені. Backend API запиту особи не знайдений у прочитаному develop. |
| AC-09 | Немає виконуваного повного lifecycle | Оброблено, коментар, сповіщення службі й зникнення пункту не перевірені; потрібен контракт/реалізація API та доступний UI. Не підмінюється PASS тесту форми. |
| AC-10 | API-007 | Особи всіх локацій та прив'язка локації. Створення особи ролями й UI підпис ПІБ+локація ще не покриті. |
| AC-11 | API-008 → concurrentIndependentFieldsDoNotLoseUpdates | Два HTTP через barrier, overlap інтервалів, GET обох полів і контролю. Межа: overlap транзакцій БД не доведено. |
| AC-12 | API-002 частково | Незалежність полів; міграція зі старого розгорнутого стану не перевірена, legacy snapshot відсутній. |

Стабільний префікс усіх скорочених TC у таблиці: `TC-EQU-RESP-`. Наявність виконуваного методу не означає фактичного виконання AC.

## Запуск та докази

- Фіча: `target/equipment-responsibility-dev-r1/maven.log`, `surefire-reports/testng-results.xml`, `allure-results/` у цій директорії запуску.
- Framework: `target/equipment-responsibility-framework/`; включає RegressionSuiteCompletenessTest.
- Налаштування: Java 21, suite=equipment-responsibility, env=dev; database/ssh вимкнено, browser channel=chrome. Suite sweep вимкнено; tracked cleanup залишається.
- Повна ERP регресія не запускалася; суміжна регресія включена в сценарій return→move та перевірки незмінності контролю. Додаткові наявні lifecycle-тести будуть запущені за результатами фічі.

## TCM

Production: `http://tcm.local`, stage: `http://localhost:18100`, project 1. MCP налаштовані на застарілі tcm.lab / localhost:8100, тому використано AI API за потрібними адресами. Перед записом проведено пошук по «тимчасовому», «відповідального», «нову особу», «закріплене за»; релевантного окремого набору не знайдено. GET списку features не підтримується (405); адресний GET нового REQ перевіряє існування. Секрети не записуються.

Синхронізатор: `scripts/sync_tcm_equipment_responsibility.py`. Зберігає before/readback для вимоги та кожного кейсу; результати імпортує лише з фактичного TestNG XML з окремим remoteRunId.

## Фактичний підсумок

[Повна простежуваність TC → метод → прогін → доказ](final-results.md): останні результати 16 виконуваних кейсів — **10 PASS / 6 FAIL / 0 SKIP**, з них 1 PASS на локальній синтетичній PostgreSQL, 9 PASS / 6 FAIL на ERP dev. Це 6 підтверджених failing сценаріїв продукту. API-001 повторено після явного уточнення користувача: відфільтрований payload PASS; попередній 404 не є дефектом. Виправлені помилки permission keys у попередніх спробах не оголошуються дефектами ERP.

Остаточна загальна збірка: 713 main і 534 test Java-файли, успіх. [Framework](framework.md): **193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. Після останніх UI-змін окремий javac успішний; виконано саме змінені сценарії. Перша спроба r1 зупинилась на сторонньому невалідному import TransportRequestFixture без виконання тестів; після його незалежного виправлення загальна збірка успішна. Для dev-прогонів використовувались окремі скомпільовані каталоги та підтримуваний suite; цільові ретести — дозволений `-Dtest` з ручним імпортом фактичного XML.

| AC | Фактичний результат і межа |
|---|---|
| AC-01 | API-010 PASS: непозначене майно не змінюється. API-002 PASS lifecycle. UI-001 FAIL: після вибору одиниці немає «Редагувати вибране». X/Y warning та змішане UI-збереження заблоковані; UI-008 DRAFT. API-001/r8 PASS: відфільтрований payload змінює лише дозволене майно. Користувач підтвердив: UI відсіює сторонні ID, raw змішаний список API може відхилити. Історичний 404 не є дефектом. |
| AC-02 | API-003 PASS: служба не видає/повертає тимчасове використання, точний 403 і незмінність GET. Приховування поля у потрібній service bulk-формі не досягнуто через відсутню дію. |
| AC-03 | API-004 PASS: owner видає/повертає непозначене майно своєї локації; чужа локація та зміна відповідального заборонені. UI-002 FAIL: у bulk керівника відсутній «Відповідальний», наступна перевірка тимчасового поля заблокована. |
| AC-04 | API-007 PASS незалежні фільтри. UI-003 FAIL: обидва значення в єдиній колонці «Відповідальна особа». UI-004 FAIL: у завантаженому XLSX немає «У тимчасовому використанні»; «Відповідальний» фактично містить temporary assignee, responsible у «Відповідальна особа служби». Реальний вміст: [комірки Excel](excel-cell-readback.md). UI-фільтри не пройдено через попередній failing assert колонок. |
| AC-05 | API-006 PASS: видача блокує переміщення/списання одиниці без зміни snapshot. Стан комплекту з окремо виданим компонентом не підготовлено: публічні API забороняють призначати компонент у комплекті та включати вже призначений компонент. API-011 DRAFT; потрібен погоджений відтворюваний arrange legacy-стану, прямий запис в ERP БД не робився. |
| AC-06 | API-006 PASS: return → send → receive, нова локація збережена, відповідальний той самий, контроль незмінний. |
| AC-07 | API-005 FAIL: service=null, currentAssignee незмінний, але responsiblePerson лишається. Доказ: r3, власна одиниця 4222, remote-person 489. |
| AC-08 | UI-005 FAIL: у відкритому responsible dialog немає «Запит на нову особу». Повні поля форми, відправлення, дзвіночок і needs-attention не виконані. UI-006 DRAFT, заблокований entrypoint і відсутнім відомим API/cleanup запитів. |
| AC-09 | Не виконано: створення/обробка запиту, коментар, сповіщення та зникнення очікування залежать від недоступного flow AC-08. UI-007 DRAFT з точними кроками й планом Java; не видається за автоматизований PASS. |
| AC-10 | API-007 PASS: активні люди всіх динамічних локацій, відповідні ID локацій. API-009 PASS: служба не створює, owner створює лише на своїй локації, ADMIN створив arrange. UI відображення ПІБ з локацією окремим assert не підтверджено. |
| AC-11 | API-008 PASS: overlap HTTP через barrier, обидві незалежні зміни збережено, контроль незмінний. Це один зразок конкурентного виконання, а не доказ усіх interleavings чи overlap транзакцій БД. |
| AC-12 | MIG-001 PASS: оригінальна V268 двічі з незмінністю legacy snapshot, nullable/FK. Синтетична локальна БД, без production rollout. Незалежність полів підтверджено API-002; перейменування колонок не виконане за AC-04. |

## Спостережені невідповідності

| Спостереження | Відтворення | Очікується | Фактично / вплив |
|---|---|---|---|
| Зняття служби залишає відповідального | Призначити обидві особи → multipart edit з serviceId=null → GET | Responsible=null, temporary незмінний | Відповідальний лишився після втрати служби; неправильне довгострокове закріплення. API-005/r3. |
| Bulk-форми не реалізують потрібне розділення | Служба вибирає одиницю; owner відкриває Редагувати вибране | Service bulk із responsible; owner responsible readonly і temporary editable | У служби немає потрібної bulk-дії, у owner немає відповідального; операції user story недоступні. UI-001/r7, UI-002/r4. |
| Вітрина об'єднує поля в одну колонку | Відкрити assets з обома заповненими полями | Дві окремі названі колонки | Є одна «Відповідальна особа», temporary показано «Використовує: …» у ній; незалежний перегляд за контрактом відсутній. UI-003/r4. |
| Excel має неправильні заголовки/значення | Експорт в Excel для одиниці з різними людьми | Responsible у «Відповідальний», temporary у «У тимчасовому використанні» | Старий temporary у «Відповідальний», responsible у «Відповідальна особа служби»; файл вводить в оману. UI-004/r4, XLSX і cell-readback. |
| Немає дії запиту нової особи | Відкрити responsible dialog служби | «+ Запит на нову особу…» і форма | Дія відсутня; унеможливлено повний запит/обробку й сповіщення. UI-005/r6. |

Це факти розбіжностей для звіту, зовнішні баг-тікети не створювалися. Тексти для передачі команді наведено в чаті.

## Cleanup та регресія

**42/42 AfterMethod cleanup PASS** у dev-спробах r2/r3/r4/r5/r6/r7/r8, усі equipment/service manifests мають errors=0. Повторні GET підтвердили архівацію створених parent/target/control/supplier/service локацій, деактивацію permission actors і людей, видалення власних отримань та звичайного майна, архівацію порожніх моделей. Для сценарію завершеного переміщення очікувано збережено immutable історію та retired одиницю 4229; її локації архівовано, це tracked історичний артефакт, а не неприбране активне майно. Точний manifest — у r3/evidence.md. Перший login timeout стався до створення root; cleanup цього неповного arrange також PASS. PostgreSQL міграції працював з --rm, без мережі й томів.

Суміжна регресія: видача/повернення, статуси, блокування переміщення/списання, приймання переміщення, незмінність сусіднього майна, права довідника й cleanup. Повну ERP-регресію не запускали; невиконані частини фічі явно перелічено вище.

## Остаточна синхронізація TCM

Вимоги/12 AC, 16 виконуваних кейсів та 4 DRAFT для заблокованого продовження існують в обох TCM. DRAFT не мають automation=true; кожен містить план Java та конкретну залежність. Історичні прогони збережені; виправлення метаданих того самого виконання використовує той самий remoteRunId.

- [Production REQ, AC і кейси](http://tcm.local/features/236).
- [Stage REQ, AC і кейси](http://localhost:18100/features/166).
- Детальна таблиця посилань кейсів та прогонів: [TCM links](tcm-links.md).
- Фінальна перевірка завершена: [production readback](production-final-readback.md), [stage readback](stage-final-readback.md). В обох збережено 10 PASS / 6 FAIL / 0 SKIP для 16 виконуваних кейсів; 4 DRAFT без неправдивої автоматизації. Усі items і фактичні часи виконання звірено з XML, історичні remoteRunId збережені. Останній погоджений API-retеst: [production 727](http://tcm.local/test-runs/727), [stage 399](http://localhost:18100/test-runs/399).

Робота агента **частково виконана**. Продукт має підтверджені невідповідності; фіча не оголошується повністю перевіреною. Для продовження потрібні реалізовані bulk/request UI, відтворюваний arrange комплекту; питання змішаного API вже уточнено. Погоджені бізнес-вимоги не підмінялися поведінкою коду.
