# Пошук ресурсів за назвою — 2026-12-22

## Запит і межі

Користувач повідомив, що ресурс не знаходиться у **словнику ресурсів**,
попросив спробувати різні варіанти та уточнив точний запит:
`Кришка ОЯБ-125 3,0мм`.

На наданому скриншоті видно дві назви з різним написанням одиниці виміру.
Скриншот не показує поле пошуку, адресу, фільтри або ID. Точні збережені
символи назв та середовище скриншота не підтверджено.
Ціль перевірки за замовчуванням: dev, https://dev.cukerochka.sbs/resources;
backend: https://dev.cukerochka.sbs/server.

## Доступність і статус

- ERP: HTTP-перевірка кореневої адреси завершилася `No such host is known`.
  Відтворення на розгорнутому застосунку заблоковане DNS у поточному середовищі.
- Production TCM, http://tcm.local, project 1: DNS `No such host is known`.
- Stage TCM, http://localhost:18100, project 1: timeout за 5 секунд.
- TCM-конекторів у поточній сесії не виявлено. Оновлення вимог, кейсів,
  синхронізація та readback не виконані; зовнішніх PASS не публікували.
- Продуктовий дефект **не підтверджений**. Немає фактичної відповіді пошуку
  на запит користувача, тому нижче наведено лише висновки з доступного коду.

## Контракт і спостереження з коду

Фронтенд `src/pages/resources/ResourcesListPage.tsx` передає текст як `name`
до GET ресурсів разом зі storageId та іншими активними фільтрами.
`src/components/search-input.tsx` застосовує debounce 300 мс.
Бекенд `ResourceSpecifications.getByParameters` шукає буквальний підрядок
через `lower(name) LIKE '%term%'`, а також у ACCOUNTING externalName.
`ResourceRepository.getPageByFiltersAndAccess` використовує ILIKE для пошуку
з обмеженням доступу. За цим кодом регістр не має значення, але пробіли,
дефіс і кома залишаються частиною підрядка.

Це пояснює можливу різницю між `3,0мм` і `3,0 мм`, але не доводить причину
повідомленого збою. Поточне розгортання, фактичні назви, фільтри та права
користувача не перевірені. Нормалізацію пробілів, транслітерацію чи
взаємозамінність кирилиці/латини як бізнес-вимогу не припускали.

## Підготовлене покриття

Ізольована fixture створює динамічну кореневу FULL_ACCESS локацію, два ресурси
з формами `Кришка ОЯБ-125 3,0 мм` та `Кришка ОЯБ-125 3,0мм (з нарізаною різьбою)`
і контрольну шайбу. Унікальний маркер додається після значущої назви.
Жодні сторонні ресурси зі скриншота не редагуються. Сценарії виконують реальні
UI-дії, очікують відповідь на точний запит, перевіряють UI, API та незмінність
створених сутностей. Додаткові збіги від майбутньої нормалізації не заборонені.

| AC | TC | Метод | Перевірка | Фактичний стан |
|---|---|---|---|---|
| AC-01 | TC-RES-NSEARCH-UI-001 | dictionaryFindsLiteralNameVariants | Точний запит `Кришка ОЯБ-125 3,0мм` знаходить буквальний збіг | BLOCKED: DNS ERP |
| AC-02 | TC-RES-NSEARCH-UI-001 | dictionaryFindsLiteralNameVariants | `Кришка ОЯБ-125 3,0 мм`, коротка назва, нижній/верхній регістр, `ОЯБ-125`, `125`, `3,0мм`, `нарізаною різьбою` | BLOCKED: DNS ERP |
| AC-03 | TC-RES-NSEARCH-UI-002 | changingQueryReplacesEmptyResult | Відсутній унікальний запит дає порожній результат; новий запит повертає три ресурси | BLOCKED: DNS ERP |
| AC-04 | обидва TC | assertUnchanged / cleanup | Пошук не змінює дані; архівація власних ресурсів і локації з повторним GET | Не виконано на ERP |

Ризик перегонів залишків/резервів відсутній: предмет перевірки — читання
словника. Конкурентну зміну залишків не включено. Пошук із швидкою зміною
запитів та out-of-order відповіді не оголошено перевіреним.
Ізоляція restricted/RBAC, production ERP і реальні записи користувача поза
виконаним scope. Для відтворення потрібні адреса середовища скриншота та
доступ до нього; dev залишається погодженим типовим середовищем.

## Код і запуск

- Fixture: `src/main/java/com/erp/fixtures/ResourceNameSearchFixture.java`.
- Тести: `src/test/java/com/erp/tests/ui/ResourceNameSearchUiTest.java`.
- Підтримуваний suite: `src/test/resources/suites/resource-name-search.xml`.
- Клас також включено до `ui.xml` і `regression.xml`.
- Запуск: `mvn test -Denv=dev -Dsuite=resource-name-search`.
- Framework: `mvn -o test -Dsuite=framework -Dsurefire.reportsDirectory=target/resource-name-search/framework`.

## Походження коду SUT

| Repo | Джерело Forgejo | Робоча гілка / HEAD | Прочитаний наявний ref | Fetch / checkout |
|---|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | forgejo/develop / 95fb2fcbca2021196264ed01b66856eb5e4164b7 | FETCH_HEAD Permission denied; дерево має сторонні зміни; checkout не змінено |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | forgejo/develop / c0ee33e929ac0385cb48109cd6d6710a5dd30923 | FETCH_HEAD Permission denied; дерево має сторонні зміни; checkout не змінено |

Код прочитано через git show/grep на вказаних ref; свіжість не підтверджено.
Продуктовий код не редагували. Сторонні зміни тестового репозиторію збережено.

## TCM: черга на синхронізацію

Після відновлення доступу знайти наявну вимогу пошуку словника та зв'язати
AC-01…04 з двома наведеними TC, не дублюючи REQ. Тексти очікувань беруться
з таблиці вище; automation=true відповідає наявному виконуваному коду,
але не означає PASS. Прочитати об'єкти перед змінами й після них.
До виконання ERP-тестів не створювати вигаданий прогін. Production і stage
TCM синхронізувати окремо з фактичним середовищем ERP dev.

## Підсумок роботи

Частково виконано: підготовлено покриття; live-відтворення і TCM заблоковані.
Локальна компіляція main/test завершилася успішно. Framework suite:
**193 PASS, 0 FAIL, 0 errors, 0 SKIP**, BUILD SUCCESS, 10:15:10 Europe/Kyiv.
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`
— PASS. Доказ: `target/resource-name-search/framework/testng-results.xml`
та `TEST-TestSuite.xml`. `git diff --check` для змінених suites — PASS.

ERP suite не запускався після встановленої DNS-помилки: повтор тієї самої
недоступності не дасть результату пошуку. **0 виконаних ERP-сценаріїв**;
PASS/FAIL/SKIP для фічі не присвоювали. Заплановано 9 варіантів першого
TC і один сценарій зміни запиту. Немає підстав подавати framework PASS
як підтвердження роботи пошуку.

Cleanup ERP: нові дані у dev не створювалися, виконання fixture та її cleanup
ще не перевірені. Попередження cleanup у framework suite належать
локальним тестовим mock-сценаріям, а не ресурсам ERP.
