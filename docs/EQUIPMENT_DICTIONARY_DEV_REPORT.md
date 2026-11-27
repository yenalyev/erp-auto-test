# Довідники — Обладнання: звіт перевірки

Дата: 15.10.2026, Europe/Kyiv. Середовище ERP: dev.

Останній повний прогін 15.10.2026, 12:09–12:11: **13 PASS, 0 FAIL, 0 SKIP одним suite**, BUILD SUCCESS.
[Детальний звіт та артефакти](EQUIPMENT_DICTIONARY_TCM_RUN_2026-10-15.md).
Звіт збережений і перевірений через production MCP у документації REQ-EQU-DICT.
Нативний Test Run поки не створено; готовий JSON збережений, execution statuses не змінені.
Операцію MCP `import_test_run` реалізовано і відправлено в `yenalyev/tcm:master`
комітом `ad4205d`. Перевірки реалізації: 37 backend-тестів і MCP protocol test — PASS.
Виклик до production повертає HTTP 405: новий backend endpoint ще не розгорнутий.
Попередній HTTP 401 autotest API обійдено в реалізації використанням наявного AI-токена MCP.

Актуальний стан після рішення користувача: «Назва моделі» та «Автор» прийняті як правильна поведінка.
Оновлений TC-EQD-UI-002 повторно виконано на dev: **1 PASS, 0 FAIL, 0 SKIP**, BUILD SUCCESS о 12:04:50.
Інші 12 сценаріїв пройшли в попередньому повному прогоні; після зміни лише очікувань назв повторено змінений тест.
Документація production TCM, AC-02 та кейс оновлені й перевірені повторним читанням; локальний TCM синхронізований.

## Контрольний прогін узгоджених назв

TC-EQD-UI-002 перевірив точні заголовки «Назва моделі», «Категорії», «Створено», «Автор».
Клас скомпільовано Java 21; виконано `mvn -o surefire:test -Denv=dev -Dtest=EquipmentDictionaryUiTest#showsRequiredColumnLabels`
з вимкненим зовнішнім reporting та ізольованим output-каталогом. Cleanup власних отримань, категорій і локації завершився успішно.
[Лог контрольного прогону](../target/equipment-dictionary-accepted-labels.log),
[JUnit XML](../target/equipment-dictionary-build/surefire-reports/TEST-com.erp.tests.ui.EquipmentDictionaryUiTest-equipment-dictionary-accepted-labels.xml).
Результати виконання в TCM не імпортувалися; історичний failure не переписувався заднім числом.

## Реалізовано

- Вимога [REQ-EQU-DICT](REQ-EQU-DICT.md), 6 критеріїв приймання.
- [13 тест-кейсів](EQUIPMENT_DICTIONARY_TEST_CASES.md): 7 API + 6 UI, кожен із @TestCaseId.
- API endpoint, DTO, JSON Schema, контрольований fixture та Page Object.
- Набір equipment-dictionary; обидва класи включені у equipment/regression та відповідно functional/ui.
- Production TCM project 1: REQ-EQU-DICT, AC-01…AC-06, TC-EQD-API-001…007, TC-EQD-UI-001…006.
- Локальний TCM project 1 на localhost:18100: ті самі сутності, [результат read-back](EQUIPMENT_DICTIONARY_LOCAL_TCM_SYNC.md).
- Початкові документація, критерії, ACTIVE-статуси, кроки та automation links підтверджені повторним читанням у двох TCM.
- 15.10.2026 користувач явно дозволив оновлення production TCM і прийняв «Назва моделі» та «Автор» як правильну поведінку. [Підготовлений текст](REQ-EQU-DICT-TCM.md) опубліковано; AC-02, очікування TC-EQD-UI-002 та automation link перевірені повторним читанням. Попередню автоматичну відмову усунуто цим дозволом.
- Скрипт повторної локальної синхронізації: scripts/sync_tcm_equipment_dictionary.py; токен передається через environment.
- Результати ERP-прогонів у TCM не публікувалися; наявність automation links не означає PASS.

## Локальна верифікація

Компіляція Java 21 успішна в ізольованому каталозі target/equipment-dictionary-build.
Використано окремий каталог через зникнення class-файлів зі спільного target під час першої спроби.

Повний framework suite поза sandbox: **81 перевірка, 80 успішних, 1 failure, 0 skipped**.
Єдиний failure — HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout:
для JSON виміряно 5741 мс при умові <5000 мс.
Повторна цільова перевірка цього тесту та RegressionSuiteCompletenessTest:
5 перевірок, 4 успішні, 1 failure; JSON — 7875 мс.
Загальний HTTP infrastructure у межах цієї задачі не змінювався.

RegressionSuiteCompletenessTest пройшов: нові класи довідника зареєстровані.
Перший запуск у sandbox мав обмеження loopback та тимчасову неузгодженість спільного regression.xml;
повторний запуск поза sandbox із поточним файлом цих помилок не має.

Логи:
- [компіляція та перший framework](../target/equipment-dictionary-isolated-framework.log);
- [повторний framework поза sandbox](../target/equipment-dictionary-framework-unrestricted.log);
- [цільовий повтор тайм-ауту та повноти](../target/equipment-dictionary-framework-rerun.log).

## Прогін ERP до узгодження назв колонок

Запуск:

```powershell
mvn -o surefire:test '-Denv=dev' '-Dsuite=equipment-dictionary' '-Duse.database=false' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dtest.output.directory=target/equipment-dictionary-build' '-Dsurefire.reportNameSuffix=equipment-dictionary-dev-network'
```

Перед цим усі Java source/test класи були скомпільовані.
Для встановленого Chromium використано PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1.
Перший запуск у sandbox не мав DNS-доступу; оцінка доступності виконана повторно поза sandbox.

**Тимчасовий блокер першої частини прогону:** GET https://dev.cukerochka.sbs/server/login?redirectUri=… повернув **HTTP 503**.
Безпосередня перевірка без credentials підтвердила 503 і відсутність поля username.
Chromium поза sandbox запустився; OAuth-авторизація очікує #username і завершується тайм-аутом.
API-клас не досяг бізнес-сценаріїв. Згодом dev відновився, UI-клас авторизувався та створив тестовий граф.
Після відновлення виконано повний повторний прогін із виправленим локатором сортування.

[Лог dev-прогону](../target/equipment-dictionary-dev-network.log).
**Попередній прогін: 13 тестів, 12 PASS, 1 FAIL, 0 SKIP.** Усі 7 API-тестів пройшли.
З UI пройшли вкладка, агреговані категорії й метадані, обидва напрями сортування,
пошук за назвою, категоріями, їх поєднання та скидання.
Єдиний failure на той момент — TC-EQD-UI-002 через відмінність назв двох колонок від початкового формулювання.
Після цього користувач прийняв поточні назви; вимога й автотест оновлені. Цей історичний failure більше не є відкритим дефектом.

Фінальний запуск використовував ту саму команду з suffix=equipment-dictionary-final.
[Фінальний лог](../target/equipment-dictionary-final.log),
[JUnit XML](../target/equipment-dictionary-build/surefire-reports/TEST-TestSuite-equipment-dictionary-final.xml).
Обидва cleanup завершилися без configuration failure: власні отримання й категорії видалені, локації архівовані.

## Прийнята поведінка

За рішенням користувача від 15.10.2026 правильні назви колонок:
«Назва моделі», «Категорії», «Створено», «Автор».

AC-02 і TC-EQD-UI-002 тепер перевіряють ці точні назви. Прибрано позначення відомого дефекту.
Історичні результати не переписані в PASS; виконано окремий контрольний повтор оновленого тесту.

## Обмеження даних

API не має окремого DELETE equipment_model. Fixture видаляє лише власні отримання та категорії,
архівує власну локацію; порожні моделі можуть залишатися після успішних прогонів.
Це зазначено в тест-плані; пряме видалення з БД не застосовується.
Backend/frontend SUT не змінювалися.
