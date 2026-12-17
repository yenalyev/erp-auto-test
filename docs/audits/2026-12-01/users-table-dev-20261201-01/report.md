# Доступ → Користувачі · перевірка CPMA-1243

ERP dev, 1 грудня 2026, Europe/Kyiv. Браузер відкривав `https://dev.cukerochka.sbs/users`, API працював через `https://dev.cukerochka.sbs/server`. Перевірка від імені ADMIN охопила три критерії [REQ-ADM-USERS](../../../REQ-ADM-USERS-TABLE.md).

Цільовий прогін завершився з **7 PASS, 1 FAIL, 0 SKIP** без помилок конфігурації. Серед трьох сценаріїв фічі **2 PASS і 1 FAIL**. Ще п'ять PASS належать регресії списку, пошуку, відкриття та редагування профілю й навігації з бічного меню. [Зведення TestNG](users-table-dev-20261201-03-testng-summary.md)

## AC-04 · Перенесення логіна й імені зі званням

**FAIL** · `TC-UI-USR-TABLE-001` · `UsersAdminUiTest.longLoginAndNameWrap`.

На 2048 і 1280 CSS px нерозривний довгий логін та довге ім'я займали кілька рядків. Межі тексту вкладалися в комірки. Клік по перенесеному логіну відкрив профіль. [2048 px](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-001-01.png) · [1280 px](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-001-02.png)

### Дефект · Звання зникає після збереження профілю на dev

1. Створити ізольований профіль через `POST /api/v1/users` із непорожнім `rank` і заповненими обов'язковими полями.
2. Перечитати профіль за ID. Зберегти те саме звання через `PUT /api/v1/users/{id}` та повторити GET.
3. Знайти профіль за логіном у таблиці на 2048 і 1280 CSS px.

Очікування — GET повертає збережене звання, а таблиця показує його поруч з ім'ям. Фактично після POST і PUT зі статусом 200 GET повернув `rank: null`, а обидві версії таблиці показали тільки ім'я. Через це перенесення комбінації «ім'я зі званням» неможливо підтвердити. [Доказ API](api-cleanup-framework.md) · [Стан таблиці](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-001-02.png)

## AC-05 · Сортування п'яти колонок

**PASS** · `TC-UI-USR-TABLE-002` · `UsersAdminUiTest.sortsFilteredUsersByAllFiveColumns`.

Перевірено десять дій сортування, по дві для «Логін», «Ім'я · звання», «Статус», «Створено» й «Остання активність». Кожна змінила запит і порядок відфільтрованих рядків. Два користувачі з однаковим ім'ям перевірили сортування за прізвищем. Для останньої активності звірено порядок двох різних реальних часових значень та наявність третього запису без активності. [Сортування за іменем](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-002-05.png) · [Сортування за активністю](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-002-11.png)

## AC-06 · Адаптивність таблиці

**PASS** · `TC-UI-USR-TABLE-003` · `UsersAdminUiTest.adaptsUsersTableAcrossViewports`.

- **2048 px** — 9 окремих колонок і ширина таблиці 1774 CSS px. [Скріншот](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-003-01.png)
- **1536 px** — 8 колонок, дві дати об'єднані в одну колонку з меню сортування. Ширина таблиці 1262 CSS px, на 512 менше. [Скріншот](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-003-02.png)
- **1280 px** — 5 колонок. Серед об'єднаних полів логін і статус, для обох доступне сортування. [Скріншот](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-003-03.png)
- **768 і 375 px** — картки з полями та селектом сортування. Сортування за логіном змінило порядок карток і збереглося після повернення до 2048 px. [768 px](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-003-04.png) · [375 px](users-table-dev-20261201-03-screenshots/TC-UI-USR-TABLE-003-05.png)

На 375 px виміряно 1 CSS px горизонтального переповнення в межах допуску. На решті ширин отримано 0. Обрано репрезентативні ширини з огляду на спільну логіку адаптації з «Видано/Отримано». Точні пороги переходу та згорнутий sidebar поза цим вимірюванням.

## Суміжна регресія та cleanup

- Перший прогін suite `users` дав 1 PASS, 16 FAIL, 0 SKIP. Нові сценарії заблокував HTTP 400 на фікстурах без обов'язкових `businessUnit` і `notes`. Фікстури оновлено. Другий прогін дав 12 PASS, 5 FAIL, 0 SKIP. Помилки селекторів таблиці та зникле звання розібрано в цільовому прогоні. [Спроба 01](users-table-dev-20261201-01-testng-summary.md) · [Спроба 02](users-table-dev-20261201-02-testng-summary.md)
- У суміжних тестах скидання пароля 8 PASS і 1 FAIL. `TC-USR-RESET-006` на одному із двох одночасних запитів для ізольованого профілю отримав HTTP 500. Кейс очікує 200 або контрольований 409. [Результат у production TCM](http://tcm.local/test-runs/433)
- Фінальний suite `framework` дав 190 PASS, 0 FAIL, 0 SKIP. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` пройшов. Початковий локальний framework-прогін перервали після збою loopback. Повтор із loopback завершився успішно.
- У цільовому прогоні всі 6 профілів фічі деактивовано й перечитано за ID. Cleanup трьох нових сценаріїв і п'яти регресійних кейсів пройшов. Для цієї глобальної таблиці окремі локації не потрібні. Сортування та resize не змінюють профілі, тож для CPMA-1243 окремий сценарій перегонів не потрібний. [Зведення TestNG](users-table-dev-20261201-03-testng-summary.md) · [Підтвердження cleanup](api-cleanup-framework.md)

## Forgejo

- Frontend. [Репозиторій](https://forgejo.faita.army/CandyShop/candyshop-frontend.git). Робоча гілка `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` мала локальні зміни. Fetch пройшов, `forgejo/develop` оновлено до `24cf9453bebe6e6e55c4d8e5505bada190598863`. Читав цю ревізію через `git show`. Checkout не оновлювався.
- Backend. [Репозиторій](https://forgejo.faita.army/CandyShop/candyshop-backend.git). Робоча гілка `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` мала локальні зміни. Fetch відхилено через помилку автентифікації. Для читання використано кешований `forgejo/develop` на `bf437d43b9261f8a9055b80d18cf21b99038c765`. Свіжість backend-ревізії не підтверджено. Висновки щодо продукту спираються на відповіді ERP dev.

## TCM

- **Production** — [REQ-ADM-USERS](http://tcm.local/features/82), [перенесення](http://tcm.local/test-cases/by-test-id/TC-UI-USR-TABLE-001), [сортування](http://tcm.local/test-cases/by-test-id/TC-UI-USR-TABLE-002), [адаптивність](http://tcm.local/test-cases/by-test-id/TC-UI-USR-TABLE-003), [фінальний прогін 434](http://tcm.local/test-runs/434). Попередні спроби збережено окремо [431](http://tcm.local/test-runs/431) і [432](http://tcm.local/test-runs/432). [Звірка вимог](prod-contract.md) · [звірка фінального прогону](users-table-dev-20261201-03-prod-users-run.md)
- **Stage** — [REQ-ADM-USERS](http://localhost:18100/features/82), [перенесення](http://localhost:18100/test-cases/by-test-id/TC-UI-USR-TABLE-001), [сортування](http://localhost:18100/test-cases/by-test-id/TC-UI-USR-TABLE-002), [адаптивність](http://localhost:18100/test-cases/by-test-id/TC-UI-USR-TABLE-003), [фінальний прогін 131](http://localhost:18100/test-runs/131). Попередні спроби [129](http://localhost:18100/test-runs/129) і [130](http://localhost:18100/test-runs/130). [Звірка вимог](stage-contract.md) · [звірка фінального прогону](users-table-dev-20261201-03-stage-users-run.md)
- Stage повернув HTTP 400 `Feature not found` для `REQ-ADM-USERS-RESET`. Окремий прогін суміжного скидання пароля доступний у production TCM. Для його публікації в stage потрібен наявний запис `REQ-ADM-USERS-RESET` із прив'язаними кейсами.
