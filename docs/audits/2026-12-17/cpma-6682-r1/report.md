# CPMA-6682 — пошук локацій у журналі транспортних заявок

Середовище: ERP dev, https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Джерело очікування: CPMA-6682 з повідомлення користувача, уточнення REQ-LOG-TR / AC-16; область доступності лишається за AC-19.

## Заплановане покриття

| AC / перевірка | TC → метод TransportRequestUiTest | Статус до запуску |
|---|---|---|
| AC-16: повна назва активної доступної локації поза першими 100, «Звідки», вибір та ізоляція результатів | TC-TR-UI-011 → managerCanFilterLocationBeyondFirstHundred | Заплановано |
| AC-16: той самий сценарій для «Куди» | TC-TR-UI-012 → managerCanFilterDestinationBeyondFirstHundred | Заплановано |
| AC-16: немає збігів, пошук не змінює застосований фільтр, скидання, повторний пошук, незмінність двох збережених заявок | TC-TR-UI-011/012, спільний helper verifyLateLocationFilter | Заплановано |
| AC-16: звичайні from/to/type/date фільтри та лічильники | TC-TR-UI-010 → managerFiltersAndStatusCountersFollowUiActions | Заплановано, суміжна регресія |

UI-011/012 виконуються під окремим динамічним керівником з logistics-request.manage. ADMIN лише готує ізольовані локації та заявки. До UI перевіряються фактичні API-передумови: відповідь size=100 містить рівно 100 записів без цільової локації; q=повна назва повертає її; fromStorageId/toStorageId повертає лише цільову заявку. Усі API-відповіді та браузерні запити додаються до Allure. Дані cleanup відстежує чинний TransportRequestFixture, з повторними GET.

Новий конкурентний запис спільного стану відсутній: предмет перевірки — читання довідника і фільтрація. Генерація номерів та lifecycle не змінюються, окремий конкурентний mutation-тест у цьому scope не потрібний. Широку матрицю RBAC/областей видимості покриває окремий transport-request-visibility suite; у цьому прогоні перевіряється дозволений менеджер.

## Актуальність коду

Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git. Робоча гілка codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b. Fetch після отримання доступу до Git metadata завершився Authentication failed (credentials incorrect/expired). Локальний forgejo/develop і фактично прочитана ревізія: fdc3e7fe52d4e33c501d031e115560d4700c7bc0. Свіжість backend не підтверджено. Локальна develop має 0 власних комітів та відстає на 484; дерево з користувацькими змінами, checkout не оновлювався.

Frontend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git. Робоча гілка codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9. Fetch успішний; отримана й прочитана ревізія forgejo/develop: 2a98f1857cf2a63ef5ccb789ae09b5f440a0e4c8. Локальна develop має 0 власних комітів та відстає на 586; через змінене дерево checkout не оновлювався. ManagerFilters використовує два useLocationPicker з q, debounce 300 ms і курсором after; наявність коду не доводить його розгортання на dev.

Прочитані файли: frontend src/pages/logistics-requests/components/ManagerFilters.tsx, pages/LogisticsRequestsPage.tsx, useLocationPicker.ts, src/components/faceted-filter.tsx; backend logistic/controller/LogisticsLocationController.java, logistic/service/LogisticsLocationService.java. API підтримує q і size до 100, повертає активні локації.

## Результат

CPMA-6682 **не відтворився** на ERP dev у прогоні cpma-6682-dev-20261217-r2 (17.12.2026, приблизно 18:06–18:08 Europe/Kyiv). Статус продукту в погодженому scope: PASS. Статус роботи агента: **завершено**; framework і TCM перевірено, фіналізація документації 18.12.2026 Europe/Kyiv.

| Перевірка AC-16 | TC → метод | Фактичний результат та доказ |
|---|---|---|
| Повна назва поза першими 100, «Звідки», вибір цільової заявки й виключення контрольної | TC-TR-UI-011 → managerCanFilterLocationBeyondFirstHundred | PASS; локація 19149, заявка 61; [API, браузерні запити, Allure, cleanup](cpma-6682-dev-20261217-r2-evidence.md), [скриншот пошуку](cpma-6682-dev-20261217-r2/66dde630-2fd2-4618-a2b3-56a71f1852c4-attachment.png) |
| Та сама перевірка «Куди» | TC-TR-UI-012 → managerCanFilterDestinationBeyondFirstHundred | PASS; локація 19148, заявка 59; [докази](cpma-6682-dev-20261217-r2-evidence.md), [скриншот пошуку](cpma-6682-dev-20261217-r2/47d92b8e-1c5c-409b-a416-517557bf5e61-attachment.png) |
| Немає збігів, пошук не змінює застосований фільтр, скидання та повторний пошук; saved snapshots незмінні | TC-TR-UI-011/012 → verifyLateLocationFilter | PASS у кожному сценарії; по 4 явні UI-скриншоти та автоматичний final state, повторні GET двох заявок |
| Звичайні from/to/type/date фільтри та лічильники | TC-TR-UI-010 → managerFiltersAndStatusCountersFollowUiActions | PASS; [докази](cpma-6682-dev-20261217-r2-evidence.md) |

Підсумок фактичного r2: **3 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. API під менеджером підтвердив рівно 100 початкових записів без target і знаходження target через q; браузер для обох полів надсилав q з повною назвою. Вибір давав одну цільову заявку, лічильник 1, без контрольної. Усі 13 скриншотів збережено разом із доказами.

Початковий r1: **0 PASS / 0 FAIL / 3 SKIP**, чотири FAIL-рядки конфігурації TestNG (arrangeTransportUi та session ×3): sandbox DNS, net::ERR_NAME_NOT_RESOLVED на login ERP dev. Це інфраструктурний збій до підготовки даних, не відтворення дефекту. [Докази r1](cpma-6682-dev-20261217-r1-evidence.md). Повтор виконаний поза sandbox зі збереженням r1; незмінні продуктові збої не повторювалися.

## Cleanup

cleanupTransportUi r2 — PASS. Запити 59–65 переведено у CANCELLED з repeated GET; термінальна історія зберігається (API видалення заявок немає). Ресурс 18790 — active=false; локації 19138, 19139, 19140, 19141, 19148, 19149 — active=false; створений permission actor — enabled=false. Власні запаси очищені перед архівацією. Всі ID належать цьому fixture; сторонні дані не очищалися. R1 не встиг створити дані, його cleanup hook також PASS. Повні readback — у [доказах r2](cpma-6682-dev-20261217-r2-evidence.md).

## Автоматизація й запуск

- [Тести](../../../../src/test/java/com/erp/tests/ui/TransportRequestUiTest.java): розширений UI-011, доданий UI-012, спільний helper із менеджером і контрольною заявкою. [Page object](../../../../src/main/java/com/erp/pages/TransportRequestsPage.java): реальний пошук поля журналу.
- Клас уже зареєстрований у transport-requests.xml, ui.xml та regression.xml; новий runnable клас не створювався.
- Runner: scripts/run_transport_requests_dev.ps1, env=dev, TestSelection='TransportRequestUiTest#managerCanFilterLocationBeyondFirstHundred+managerCanFilterDestinationBeyondFirstHundred+managerFiltersAndStatusCountersFollowUiActions'; r2 — SkipCompile, BuildId=cpma-6682-build, RunId=cpma-6682-dev-20261217-r2. DB/SSH, глобальний sweep і автоматичні сторонні репортери вимкнені; tracked cleanup увімкнений.
- Сукупний штучний ERP-прогін не створювали. Maven r2 exit 0; результат підтверджено TestNG XML, Allure JSON, API та UI, а не лише кодом завершення процесу.
- Python sync-скрипт компілюється; git diff --check для змінених файлів проходить. Framework suite: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures 0; RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite — PASS. [Фактичні результати framework](framework-results.md). Нових змін Java після цього запуску не було.

Scope обмежено CPMA-6682 і близькою регресією фільтрів. Решта AC-16 (сортування, склад деталей, групування, всі статусні переходи) та AC-19/20 (повна матриця видимості) не ретестувалися; покриття цього прогону не означає повне покриття широкої REQ-LOG-TR. Інші дефекти широкого початкового прогону не переоцінювалися. Продуктові файли не змінювалися.

## TCM

Обидва endpoint перевірено прямим AI API з окремими токенами середовищ, без виведення токенів. Уточнено наявний AC-16; ID фічі/кейсів та зв'язки збережено, дубль вимоги не створювався. Збережені документація, AC, два кейси, automation IDs і результати повторно прочитані.

| Артефакт | Production TCM | Stage TCM |
|---|---|---|
| REQ-LOG-TR / AC-16 | [вимога 237](http://tcm.local/features/237) | [вимога 167](http://localhost:18100/features/167) |
| TC-TR-UI-011 | [кейс 3008](http://tcm.local/test-cases/3008) | [кейс 1942](http://localhost:18100/test-cases/1942) |
| TC-TR-UI-012 | [кейс 3072](http://tcm.local/test-cases/3072) | [кейс 2012](http://localhost:18100/test-cases/2012) |
| r1: 3 SKIPPED, DNS | [прогін 766](http://tcm.local/test-runs/766) | [прогін 438](http://localhost:18100/test-runs/438) |
| r2: 3 PASS | [прогін 767](http://tcm.local/test-runs/767) | [прогін 439](http://localhost:18100/test-runs/439) |

Локальні readback: [production контракт](production-contract-readback.md), [stage контракт](stage-contract-readback.md), [production r2](production-cpma-6682-dev-20261217-r2-run-readback.md), [stage r2](stage-cpma-6682-dev-20261217-r2-run-readback.md). Кожний імпорт має власний remoteRunId; повтор того самого виконання не створює дубль. Фінальний документаційний запис з підсумком ретесту збережено й повторно прочитано 18.12.2026: [production фінальна перевірка](production-final-readback.md), [stage фінальна перевірка](stage-final-readback.md). Підтверджено актуальні документацію, AC-16, усі три кейси та незмінність окремих r1/r2 прогонів. Незавершених дій у погодженому scope немає; невиконана широка регресія та непідтверджена свіжість backend явно зазначені вище.
