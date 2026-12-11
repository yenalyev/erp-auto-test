# Історія переміщень екіпажів — перевірка 15.10.2026

## Зміни

Додано 22 сценарії з `@TestCaseId`: `TC-CMOV-API-001..012`, `TC-CMOV-UI-001..008`, `TC-CMOV-SRC-001..002`. Чотири набори невалідної дати належать одному API-кейсу. API-контракти й навігаційний UI-сценарій працюють без JDBC; решта використовує власні dev-дані. Source E2E має окремий opt-in для глобального `syncTeams`.

Класи: `CrewMovesApiTest`, `CrewMovesContractTest`, `CrewMovesSourceE2eTest`, `CrewMovesUiTest`, `CrewMovesNavigationUiTest`. Додано `CrewMovesFixture`, `CrewMovesSourceFixture`, `CrewMovesPage`, JSON-схему, три endpoint definitions та suite `crew-moves`. Класи включено в `regression`, UI-класи також у `ui`. Документація: `docs/REQ-CREW-005-crew-movement-history.md`; повторювана синхронізація: `scripts/sync_tcm_crew_moves.py`.

Власний простір історичних тестів створюється з можливістю `CREWS`: без неї UI приховує розділ навіть для адміністратора. Read-only UI-тест обирає доступний CREWS-простір через той самий список `storages/names/my-units`, який використовує клієнт.

## Фактичні результати

- Компіляція нових fixtures/Page Object та фінальних п’яти тестових класів успішна. Окремий `javac --release 21` використовував зібрані класи фреймворку й Maven classpath. Це дозволило перевірити поточні зміни, поки інші файли спільного checkout змінювалися паралельно.
- `CrewMovesContractTest` виконано через TestNG на `https://dev.cukerochka.sbs`: **3 PASS, 0 FAIL, 0 SKIP**, 15.10.2026 10:19 за Europe/Kiev. Перевірені схема сторінки, число необроблених періодів на всіх сторінках вибраної області та 400 для некоректних фільтрів. Це протокольні read-only перевірки; вони не доводять створення нових подій.
- DEV API/UI-прогін із `use.database=true` і `ssh.enabled=true` не пройшов DB pre-flight: SSH `10.0.4.27:22`, `timeout: socket is not established`. Тестові бізнес-дії з JDBC не виконувалися. Не позначати їх PASS або FAIL продукту за цим запуском.
- Перший навігаційний UI-прогін потрапив у виробничий простір без `CREWS` і був перенаправлений. Це помилка вибору передумови тесту; вибір простору виправлено. Повторна перевірка з виправленим кодом зупинилася на браузерному OAuth-вході (тайм-аут очікування `#username`); успіх UI не підтверджено.
- Повний локальний `mvn -o test -Dsuite=framework` виконав **81 перевірку: 79 PASS, 2 FAIL, 0 SKIP**. Нові класи скомпілювалися й не входять до списку відсутніх у регресії.

Framework failures поза змінами crew-moves:

1. `HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout[JSON]`: 5114 мс за очікуваного `<5000`.
2. `RegressionSuiteCompletenessTest`: відсутні `EquipmentUnitHistoryApiTest`, `ManualInputBatchAccountingApiTest`, `ResourceViewerNamedListsApiTest`, `ResourceViewerPm414ApiTest`, `ManualInputBatchAccountingUiTest`, `RelocationFutureDateUiTest`, `ResourceViewerNamedListsUiTest`. Реєстрацію сторонніх сценаріїв у цій задачі не змінено.

Проміжні загальні Maven-компіляції також перетиналися з незавершеними змінами інших файлів: неправильний import у `PlanAnalyticsRowsSnapshot`, відсутній на момент компіляції `PlanAnalyticsPage.dataRowCells`, помилка анотації в `EquipmentDictionaryApiTest`. Ці файли не виправлялися в межах задачі; у фінальній перевірці власні класи компілювалися окремо. Результат «весь проєкт зелений» не заявляється.

Локальні артефакти запусків, які не потрібно публікувати як документацію:

- `target/crew-moves-owned-compile.log`, `target/crew-moves-owned-test-classes`;
- `target/crew-moves-read-only.log`, `target/crew-moves-read-only/testng-results.xml`;
- `target/crew-moves-navigation-final.log`, `target/crew-moves-navigation-final/testng-results.xml`;
- `target/crew-moves-dev.log`;
- `target/crew-moves-framework.log`, `target/crew-moves-verification/surefire-reports`.

## Висновки щодо реалізації

Таба й API історії реалізовані. Історія — агреговані періоди зі `storage_a`, пошук нечутливий до регістру, датний фільтр використовує включний перетин. Ігнорування встановлює спільну дату обробки екіпажу; воно має зберігати залишки й фактичну прив’язку. Дії відкривають наявні форми видачі між точками й надзвичайної події.

Дві розбіжності встановлено читанням коду, а не успішним runtime-відтворенням:

- `AppSidebar` не відображає кількість переміщень; badge реалізовано лише біля таби.
- Обробка нового польоту створює списання, але не змінює батьківську точку екіпажу за позицією польоту. В історії немає окремого джерела події польоту. Для обох вимог залишено тести очікуваної поведінки, без послаблення assertion.

Модель з точністю до дня та можливість зменшення дати обробки описані як ризики в документації; окремі runtime-висновки для цих меж не зроблені.

## TCM

Production: нова фіча `REQ-CREW-005`, DB id `150`, parent `REQ-CREW`. У dev використовується виключно `http://localhost:18100`; production змінюється через MCP `tcm-ai-prod`. Сторонні результати запусків не перезаписуються.

Для обох середовищ створено документацію, 8 AC й автоматизаційні зв’язки кейсів. Зміни перевіряються повторним читанням; остаточні JSON-звіти поруч із цим файлом містять числові ID, перевірки зв’язків і хеші документації. Прогони не імпортувалися у TCM: запис документації й automation links не є доказом PASS. Код `tk`/`tk-ui` не змінювався.
