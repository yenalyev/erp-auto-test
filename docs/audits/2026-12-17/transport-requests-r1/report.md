# Заявки на транспорт між локаціями — 17.12.2026

**ERP dev:** https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Конфігурацію та фактичні URL запитів перевірено.

**Результат продукту:** виявлено 4 дефекти. За останнім фактичним виконанням кожного з 21 кейсу: **16 PASS / 5 FAIL / 0 SKIP**. Це підсумок окремих прогонів, а не новий сукупний прогін.

**Статус роботи агента:** доступні API/UI перевірки, framework, суміжна регресія, cleanup і синхронізація TCM виконані. Повна перевірка частково заблокована: недоступний макет; збереження неактивного рядка адреси у live БД не підтверджене публічним API. Фічу повністю перевіреною не оголошуємо.

Контракт: [REQ-LOG-TR](../../../REQ-LOG-TR.md), текст користувача від 17.12.2026. Вимоги не змінювалися під фактичні дефекти. Макет https://claude.ai/artifact/Ke3yANfiygP38nMdhjx6Tj недоступний через web.

## Код і покриття

- [API-тести](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java): 10 сценаріїв, бізнес-логіка, права, знімки, ізоляція, версії та перегони.
- [UI-тести](../../../../src/test/java/com/erp/tests/ui/TransportRequestUiTest.java): 11 сценаріїв, справжні форми/календар/фільтри/діалоги/підтвердження, збереження та screenshots.
- [Fixture](../../../../src/main/java/com/erp/fixtures/TransportRequestFixture.java), [Page Object](../../../../src/main/java/com/erp/pages/TransportRequestsPage.java), [підтримуваний suite](../../../../src/test/resources/suites/transport-requests.xml), [runner](../../../../scripts/run_transport_requests_dev.ps1).
- Обидва runnable класи зареєстровано в regression.xml, UI також у ui.xml. Продуктовий код не редагували.
- [Повна трасованість 21 кейсу](traceability.md): AC → TC → метод → фактичний результат/прогін/доказ, прямі посилання на кейси обох TCM.

## AC → TC → фактичний результат

Префікс кожного TC нижче — `TC-TR-`. Методи наведено у traceability.md. PASS стосується виконаних перевірок, а не невиконаної механічної матриці всіх комбінацій.

| AC | Кейси | Підсумок і межі |
|---|---|---|
| AC-01 | API-002, UI-001 | **FAIL**: loadingDate/loadingTime можна пропустити в API; у порожній UI-формі вони не підсвічені. Решта перевірених обов'язкових полів і негативного вантажу відхиляється. |
| AC-02 | API-001, UI-002 | PASS: 600×500 г = 300 кг; палетні розміри завантажено з довідника, persisted GET і вага у кг. |
| AC-03 | API-003, UI-002 | PASS: ручна вага/ознака зберігаються при зміні pieces; reset повертає розрахунок; реальний submit і GET. |
| AC-04 | API-004, UI-003 | PASS: текстові місця, окремі адреси, текстовий вантаж та збереження. Вибір ресурсу зі складу/довідника також перевірено. |
| AC-05 | API-005, UI-004 | PASS: поле internal disabled; API не дозволяє підмінити адресу внутрішньої локації. |
| AC-06 | API-005, UI-004, API-009 | Послідовні save/reuse, нормалізація без дубля й автопідстановка єдиної адреси PASS. Одночасне створення двох заявок з новою адресою має дефект D4; після нього лишається одна адреса без дубля. |
| AC-07 | API-005 | PASS: зміна назви локації, назви/ваги ресурсу, редагування/прибирання адреси не переписують збережену заявку; зміни довідників перечитані. |
| AC-08 | API-006, UI-007 | PASS: backend забороняє редагування після переходів; прямий edit route UI заблокований для прийнятої, відхиленої й скасованої заявки. |
| AC-09 | API-006, UI-007 | PASS: порожня причина блокує відхилення; автор бачить збережену причину. |
| AC-10 | API-007, API-008, UI-006 | PASS: stale accept/decline/cancel → 409; barrier edit/accept має одного переможця, HTTP overlap, persisted стан і незмінний sibling; UI пропонує й показує оновлену заявку. |
| AC-11 | API-010, UI-005 | Групування PASS: однакові size/weight об'єднуються, різні мають окремі записи; рядок без назв вантажів, деталі з повним складом. UI-005 загалом FAIL пізніше через висоту фільтра. |
| AC-12 | UI-005 | **FAIL**: на 744 px logistics-filter-from має 32 px замість мінімуму44. До цього перевірено відсутність горизонтального overflow у формі й журналі, висоту основних полів/submit форми ≥44 і дії над згином на desktop. Після першого FAIL розміри решти manager controls не асерчені. |
| AC-13 | UI-003 | PASS: дата календаря й own journal у форматі ДД.ММ.РРРР. |
| AC-14 | API-001, API-009 | Основне створення: склад/резервування/журнали переміщень незмінні. Сумісні конкурентні internal заявки у r2 PASS. Нова спільна адреса: **FAIL 500/200** у r5/r6; r6 GET підтвердив одну успішну заявку, одну адресу, унікальний номер, відсутність phantom другого запиту й незмінні контрольні залишки. |
| AC-15 | API-006, UI-007 | PASS: життєвий цикл, own-only, недоступність manage автору/чужих деталей іншому автору, anonymous denial, скасування лише після підтвердження, відмова від підтвердження не мутує NEW. |
| AC-16 | API-010, UI-005, UI-010, UI-011 | Сортування, API counters/totals, чотири UI-фільтри й вкладки PASS на доступних локаціях; **FAIL** пошуку чинної локації поза першими100. Прямий API q знаходить її, preload без q не містить. |
| AC-17 | API-004, UI-002, UI-008 | PASS: чотири типи вантажу, змішані підсумки, валідація довгоміру, optional dims; справжній діалог палети Д×Ш×В і LONG лише Ш×В, submit та GET. |
| AC-18 | API-005, UI-009 | API/UI add/edit/remove кількох адрес і незмінність поданого snapshot PASS. **Частково**: API приховує inactive; soft-delete реалізацію прочитано у Forgejo, фізичне збереження рядка в live БД не перевіряли. |

Перегони виконано з прогрітою сесією та barrier; збережені start/end, перевірене клієнтське перекриття. Це не доводить перекриття транзакцій БД. На доведеному дефекті перегони припинено; r6 додав перевірку стану після відмови, а не повторював незмінний сценарій заради зеленого результату.

## Фактичні прогони та перевірки

| Виконання | PASS / FAIL / SKIP | Configuration failures | Примітка |
|---|---|---|---|
| [r1](transport-requests-dev-r1-evidence.md) | 0 / 0 / 17 | 2 | Помилка fixture: не завантажені одиниці/категорії. Виправлено; cleanup PASS. |
| [r2](transport-requests-dev-r2-evidence.md) | 12 / 5 / 0 | 0 | Підтримуваний transport-requests suite. API 9/1; UI 3/4. Три UI flow зупинив дефект first100. |
| r3 | тестів не було | — | Помилка передачі -Dtest у PowerShell; виправлено масив аргументів. Прогін TCM не вигадувався. |
| r4 | TestNG XML відсутній | аварія JVM run | Паралельна компіляція у спільні classes спричинила NoClassDefFoundError ще у setup. Не дефект ERP. Збережено dump/Allure та recovery manifest. |
| [r5](transport-requests-dev-r5-evidence.md) | 9 / 4 / 0 | 0 | 13 нових/зачеплених сценаріїв; recovery r4. Один FAIL — помилковий selector dialog замість alertdialog, виправлений у r6. |
| [r6](transport-requests-dev-r6-evidence.md) | 1 / 1 / 0 | 0 | UI-007 PASS після виправлення; race зі спільною новою адресою FAIL, перевірений persisted стан. |
| [Framework](framework-evidence.md) | 193 / 0 / 0 | 0 | RegressionSuiteCompletenessTest PASS, runnable класів поза regression немає. Локальні mock HTTP перевірки, не ERP. |
| [Суміжна регресія](transport-storage-regression-r2-evidence.md) | 3 / 0 / 0 | 0 | StorageDeactivationTest: архівація, відновлення, повторне використання імені. |

За останнім результатом кожного кейсу окремо: API 8 PASS / 2 FAIL; UI 8 PASS / 3 FAIL. Незмінні FAIL обов'язкових полів після r2 повторно не запускалися. Цільові запуски через -Dtest не завантажують suite XML listeners; фактичні результати синхронізовано окремим скриптом.

Раніше зупинені framework-r1/storage-regression-r1 не виконали тестів: їхню компіляцію припинено після виявлення конфлікту спільного build directory. Підсумок базується на завершених r2 цих перевірок. Runner тепер утримує exclusive lock на build directory; подальші виконання були послідовні.

## Дефекти

**D1 — Відсутні обов'язкові дата/час погрузки.** Валідний POST заявки без loadingDate або без loadingTime → 200 і NEW. Expected: 400, без запису. У порожній UI-формі дата/час не підсвічені. Докази: API-002/UI-001, r2. Вплив: заявки без даних планування. П'ять FAIL кейсів не означають п'ять різних дефектів.

**D2 — Фільтр локацій журналу обрізаний першими100.** Створити чинну локацію з пізньою за алфавітом назвою та заявку; у manager Звідки шукати цю назву. Expected: опція й фільтрація заявки. Actual: «Не знайдено»; API q повертає локацію, preload size=100 — ні. UI-011 r5; початкові UI-005/006/007 r2 блокувалися цим дефектом. Для незалежних flow створено ранні 000-локації, окремий failing regression на довільну пізню локацію збережено.

**D3 — Висота фільтрів менша 44 px на планшеті.** Відкрити журнал на 744 px. Expected: поля/основні кнопки ≥44 px. Actual: logistics-filter-from 32 px. UI-005 r5, screenshot та boundingBox assertion.

**D4 — Конкурентна нова адреса дає 500 валідній заявці.** Два одночасні POST однакової нової адреси зовнішньої локації у незалежних заявках. Expected: 200/200, два унікальні номери, одна адреса. Actual: 500/200, одна збережена заявка й адреса. API-009 r5/r6; r6 підтвердив overlap, усі outcomes і GET стану. Код add виконує find→save, міграція містить unique active index; це узгоджується з гонкою вставки, але серверні DB-логи не читалися, точну SQL-причину не заявляємо доведеною.

## Cleanup

- У r1, r2, r5, r6 cleanup обох класів PASS. В audit evidence збережені маркери/ID та readback active=false для ресурсів/локацій. Три runtime актори r2 деактивовані чинною UserFixture: три успішні HTTP200 update, помилок cleanup немає; окремий GET після цих update у r2 не асерчено. Fixture доповнено явним readback акторів для наступних рольових запусків.
- Після аварійного r4 використано [manifest](transport-requests-dev-r4-recovery-manifest.md), отриманий з exact fixture attachments цієї сесії. Перед мутаціями звірено кожний ID і маркер. У r5 repeated GET підтвердив архівацію всіх 8 локацій і деактивацію 2 ресурсів r4; 10 recovery readbacks збережено.
- Власні позитивні залишки обнулено, лише власні локації архівовано. Термінальні заявки зберігаються як історія: DELETE API немає. Адреси архівованих локацій не видаються за фізично видалені. Сторонні дані не видаляли.
- Orphan sweep вимкнено; працював tracked cleanup. Продуктових виправлень не робили. Після r4 додано lock, автоматичний stash/reset не застосовували.

## TCM

Production http://tcm.local, stage http://localhost:18100, project1. MCP налаштовані на старі tcm.lab/localhost:8100, тому використовували AI API точних endpoint. Вимоги/18 AC/21 automation case записані з read-before-write та readback. Історичні результати збережені, remoteRunId захищає від дублів. Непідтверджених PASS немає.

| Артефакти | Production | Stage |
|---|---|---|
| REQ / AC / кейси | [REQ-LOG-TR](http://tcm.local/features/237) | [REQ-LOG-TR](http://localhost:18100/features/167) |
| Окремі кейси | [21 пряме посилання](traceability.md) | [21 пряме посилання](traceability.md) |
| r1: skips/configuration errors | [717](http://tcm.local/test-runs/717) | [389](http://localhost:18100/test-runs/389) |
| r2: підтримуваний suite | [720](http://tcm.local/test-runs/720) | [392](http://localhost:18100/test-runs/392) |
| r5: нові сценарії/ретест | [725](http://tcm.local/test-runs/725) | [397](http://localhost:18100/test-runs/397) |
| r6: цільовий ретест | [726](http://tcm.local/test-runs/726) | [398](http://localhost:18100/test-runs/398) |
| Суміжна регресія локацій | [728](http://tcm.local/test-runs/728) | [400](http://localhost:18100/test-runs/400) |

Фінальне читання: [production](production-final-readback.md) і [stage](stage-final-readback.md). Суміжний прогін збережено окремо під REQ-STR. Framework не публікували як ERP test run.

## Актуальність коду Forgejo

Fetch обох remotes успішний (після дозволеного виходу за sandbox). Checkout не оновлювали: обидва дерева містять сторонні локальні зміни, гілка codex/planerka. Читали git show/git grep forgejo/develop. URL origin GitLab не використовували як джерело develop.

| SUT | Forgejo URL | HEAD робочого дерева | Отриманий та прочитаний develop | Локальна develop: локальні / вхідні коміти |
|---|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | ce3be478a26e9ed2bab044d93a2235bd7d3aa00c | 0 / 478 |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 5a59a6f972e75f7e4e5c1710197644422079fe25 | 0 / 581 |

Ці ревізії не є доказом розгортання; висновки про dev базуються на фактичних запитах і UI. Поза scope: дашборд логістики, водій/машина, рейси, зв'язок із переміщенням, сповіщення.
