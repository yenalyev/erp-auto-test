# Доступ до Інспектора партій — 28.10.2026

## Остаточний висновок

Роботу завершено. На ERP **dev** доступ Відділу якості та Бухгалтерії до повного маршруту партії по всіх локаціях підтверджено; дефектів доступу не виявлено.

- Фінальний batch-inspector suite: **16 PASS / 0 FAIL / 0 SKIP**; нові перевірки доступу — **9/9**. Окрема помилка cleanup ресурсу виправлена й не прихована в історії.
- Ретест остаточного cleanup: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**, cleanupAccessScenario **PASS**, BUILD SUCCESS.
- [Framework](batch-inspector-access-framework.md): **142 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest **PASS**.
- [Cleanup попередніх прогонів](batch-inspector-access-cleanup-recovery.md) підтверджений GET: локації архівовані, ресурси й користувачі деактивовані, grants відкликані, запаси нульові. Незворотна історія завершених тестових переміщень збережена.
- Загальна компіляція repo була зачеплена паралельними змінами несерійного виробництва. Для цього scope виконана ізольована компіляція актуальних тестів, page object, fixture та всіх framework тестів; стандартні suites і перевірка повноти regression збережені.

[Автотести](../../../src/test/java/com/erp/tests/ui/BatchInspectorAccessTest.java), [fixture](../../../src/main/java/com/erp/fixtures/BatchInspectorAccessFixture.java), [page object](../../../src/main/java/com/erp/pages/BatchInspectorPage.java), [підтримуваний suite](../../../src/test/resources/suites/batch-inspector.xml), [вимога](../../REQ-WMS-012-batch-inspector.md).


## Контракт і scope

ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Production ERP не тестується.
Користувач підтвердив повний перегляд усіх локацій для Відділу якості та Бухгалтерії.
Фактична назва системної ролі бухгалтерії: «Бухгалтер». Admin зберігає доступ; власник локації без дозволеної ролі та анонімний клієнт не мають доступу.

## Ревізії SUT

- tk: гілка codex/planerka, прочитаний HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; fetch origin успішний; origin/develop bb936cf155d61cd68143f5e51fb732df80fc1106. Локальна develop: 0 власних / 10 remote-комітів. Перехід і merge не виконані через dirty tree. Контракт BatchController і SystemRoles додатково прочитаний через git show origin/develop.
- tk-ui: гілка codex/planerka, прочитаний HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; fetch origin успішний; origin/develop a48aebb80dc6ddc43eec4af05474542a254949e5. Локальна develop: 0 власних / 11 remote-комітів. Перехід і merge не виконані через dirty tree. Sidebar додатково прочитаний через git show origin/develop.
- Продуктові файли не редагувалися; свіжість поточного checkout не підтверджена. Remote-код не доводить deployment. AGENTS.md у коренях робочого repo та SUT не знайдено.

## Покриття до запуску

TCM AC-04 = локальний AC-08; суміжні AC-01/AC-05 перевіряються на зовнішній партії з частковим рухом.

- AC-04 → TC-WMS-012-015 → businessRolesReadFullRouteAcrossLocations (2 ролі): заплановано.
- AC-04/AC-05 → TC-WMS-012-016 → businessRolesNavigateSearchAndReload (2 ролі): заплановано.
- AC-04 → TC-WMS-012-017 → revokedRoleLosesAccess (2 ролі): заплановано.
- AC-04/AC-05 → TC-WMS-012-018 → adminRetainsNavigationAndFullRoute: заплановано.
- AC-04 → TC-WMS-012-007 → ownerAndAnonymousCannotReadBatch: заплановано.
- AC-04 → TC-WMS-012-013 → ownerCannotNavigateOrOpenDirectUrl: заплановано.

AC-02 (виробнича дата/техкарта), AC-03 (унікальність назв), міграція legacy та повна функціональна регресія inspector поза зміною доступу; попередня історія не означає поточний PASS.
Race condition: read-only доступ, нових конкурентних мутацій немає.

## Підготовка

Три динамічні локації: origin, control, зовнішній постачальник. Ізольований ресурс, партія 11 одиниць, частковий рух 4 на control. Бухгалтер має лише системну роль на origin; control не входить до її location grant. Відділ якості має реальну глобальну системну роль. Очікувані залишки 7+4; повний контракт порівнюється з Admin. Cleanup завершується повторним GET архівації й деактивації користувачів та перевіркою відсутності grants і залишків; завершена історія руху зберігається.

## Історичний стан підготовки

Тести реалізовані; compile та прогони очікуються. Production TCM REQ-WMS-012, AC-04, TC-007/013/015–018 оновлено; readback очікується. Конфігурація local MCP вказує 8100, а погоджений local TCM — 18100: для синхронізації потрібен прямий API 18100.

## Спроба 1

`target/batch-inspector-access-20261028-attempt1/maven.log`: testCompile зупинився до запуску тестів через сторонній NonSeriesTransferUiTest → відсутній NonSeriesTransferPage у snapshot компіляції. Під час наступної перевірки Page вже з’явився у робочому дереві. Це конкурентна зміна тестових активів іншої роботи, не дефект ERP. Прогін у TCM не вигадується. Початкова компіляція в target/batch-inspector-access-compile.log успішна.

Production та local TCM визначення повторно прочитані; усі шість кейсів automation=true, AC-04, зв’язки з кодом збережені. Local endpoint 18100 підтверджено; MCP 8100 для local не використовується. Деталі: [local TCM](batch-inspector-access-local-tcm.md).

## Ізольована збірка та проміжні прогони

- Спроба 2: сторонній NonSeriesTransferApiTest послався на метод untrackProduction, якого не було в snapshot уже скомпільованого fixture. Повторів незмінної загальної збірки не виконувалося.
- Ізольована збірка: dependencies Maven; main-класи з успішного main compile спроби 2; javac актуальних BatchInspectorPage/AccessFixture, трьох BatchInspector тестів і всіх framework тестів; стандартний Surefire із підтримуваним batch-inspector.xml. Команди: target/run-batch-inspector-focused.ps1, target/run-batch-inspector-final.ps1.
- Sandbox: 0 PASS / 0 FAIL / 16 SKIP + configuration failures DNS ERR_NAME_NOT_RESOLVED. Жодних даних ERP не створено; звіт [sandbox](batch-inspector-access-20261028-focused-results.md). Production TCM run 262; local import через старий autotest writer.
- Dev preflight поза sandbox: users/me без сесії повернув 401; endpoint підтверджено логами ConfigProvider та BaseTest.
- Перший мережевий dev прогін: 12 PASS / 4 FAIL / 0 SKIP; окремо 1 configuration failure cleanup. [Докази](batch-inspector-access-20261028-dev-results.md). API двох ролей, обидва UI-пошуки/direct URL/reload, Admin, відмова API власнику й аноніму та відкликання обох ролей пройшли.
- Три API FAIL були помилкою schema: origin був required у storage-item-batch-list-schema.json, але його немає в DTO remote bb936cf та фактичній відповіді. Раніше це зафіксовано в MANUAL_RESOURCE_BATCH_ACCOUNTING_DEV_REPORT.md, розділ «Виправлені припущення тестів». Виправлено лише required origin; UUID лишається обов’язковим, origin за наявності валідується. Бізнес-очікування не послаблено.
- Четвертий FAIL: власник правильно бачив 403, але тест чекав неіснуючий текст «Недостатньо прав». Переведено на чинний AccessForbiddenPage. Скриншот підтверджує правильний екран відмови.
- Cleanup: backend забороняє видаляти FINISHED переміщення. Cleanup виправлено на штатне очищення фізичних залишків і архівацію динамічних локацій; завершена історія двох власних рухів зберігається для аудиту. Користувачі деактивуються, grants відкликаються, ресурс деактивується; результати перевіряються GET.
- Framework: sandbox блокує loopback mock-серверів; поза sandbox 142 PASS / 0 FAIL / 0 SKIP, BUILD SUCCESS. Повтор після остаточних виправлень очікується.

## Фінальний бізнес-прогін і cleanup

- Підтримуваний batch-inspector suite: **16 PASS / 0 FAIL / 0 SKIP**, у тому числі **9/9** виконань нового доступу. Configuration failure був лише в cleanup ресурсу: нульові складські рядки блокували DELETE. [TestNG та скриншоти](batch-inspector-access-20261028-final-results.md).
- Cleanup доповнено штатним InventoryFixture.removeResourceFromStorage до архівації. Після нього DELETE ресурсу перевіряє HTTP 2xx та повторний GET active=false.
- Окремий ретест остаточного fixture: **2 PASS / 0 FAIL / 0 SKIP**, **configuration failures=0**, cleanupAccessScenario=PASS. Повторні GET підтвердили активні grants відсутні, користувачі вимкнені, усі три локації архівовані, ресурс деактивований, запас партії порожній. [Результат ретесту](batch-inspector-access-20261028-cleanup-retest-results.md).
- Попередні дані двох dev прогонів відновлено й перевірено окремо: шість локацій active=false; два ресурси active=false; шість користувачів disabled і grants=[]; обидві партії stock=[]. [Readback](batch-inspector-access-cleanup-recovery.md).
- Завершені незворотні записи власних рухів збережені в аудитній історії архівованих локацій. Сторонні дані не видалялися. Продуктових дефектів доступу не виявлено.

### Підсумок AC → TC → метод → доказ

- TCM AC-04 / локальний AC-08 → TC-015 / businessRolesReadFullRouteAcrossLocations → **2/2 PASS**, обидві реальні ролі бачать повний модельований API-контракт як Admin, контрольну локацію поза grant Бухгалтера, невідома назва порожня; фінальний suite + cleanup ретест.
- AC-04/AC-05 → TC-016 / businessRolesNavigateSearchAndReload → **2/2 PASS**, реальні UI навігація/пошук/not-found/direct URL/reload, ресурс, два рухи і залишки 7+4. Скриншоти search та reload для обох ролей у фінальному результаті.
- AC-04 → TC-017 / revokedRoleLosesAccess → **2/2 PASS**, та сама API-сесія після revoke повертає 403 без назви партії.
- AC-04/AC-05 → TC-018 / adminRetainsNavigationAndFullRoute → **PASS**, Admin бачить вкладку, дані й незмінний API.
- AC-04 → TC-007 / ownerAndAnonymousCannotReadBatch → **PASS**, відповідно 403/401 без витоку даних.
- AC-04 → TC-013 / ownerCannotNavigateOrOpenDirectUrl → **PASS**, приховані entry point і вкладка, прямий URL має чинний 403 екран без картки партії.
- Суміжні TCM AC-01/AC-02/AC-03/AC-05 → TC-001/003/004/005/009/010/014 → **7/7 PASS** у фінальному suite; UUID, частковий рух, дата/техкарта, унікальність назви, відображення, unknown state та інтерактивність номера накладної. TC-014 використовує чинний UI mock: реальний download і вміст накладної не перевірялися та не входять до зміни доступу.
- Первинна міграція/backfill, всі види виробництва/legacy-конфліктів і повна ERP регресія поза цим scope.

## TCM — перевірені записи

- Production: [REQ-WMS-012, AC-04 та кейси](http://tcm.lab/projects/1?feature=137); [фінальний бізнес-прогін 270](http://tcm.lab/test-runs/270) — 13/13 кейсів PASS, що відповідають 16 параметризованим виконанням; [ретест cleanup 271](http://tcm.lab/test-runs/271) — 1 кейс PASS / 2 рольові виконання. Обидва прогони прочитані назад.
- Local: [REQ-WMS-012, AC-04 та кейси](http://localhost:18100/projects/1?feature=137); [фінальний бізнес-прогін 331](http://localhost:18100/test-runs/331) — 13/13 PASS. [Ретест cleanup 332](http://localhost:18100/test-runs/332) — 1 кейс PASS / 2 рольові виконання. Усі поля й статуси перевірено GET у [local readback](batch-inspector-access-local-tcm.md).
- Збережено історію: production 262 (sandbox SKIP), 266 (проміжні тестові помилки), 270 (фінальні бізнес-статуси), 271 (cleanup ретест). Попередні прогони не переписувалися.
- Оновлено без дублів: REQ-WMS-012, чинний AC-04, TC-WMS-012-007/013 та нові TC-WMS-012-015–018; усі automation=true, зв’язки зі стабільними ID й класом BatchInspectorAccessTest. Local писався лише через 18100; production — через tcm-ai-prod. HTTP 405 local AI import оброблено штатним local autotest writer, без підміни production token.

Посилання на кейси доступу:

http://tcm.lab: [TC-WMS-012-007](http://tcm.lab/test-cases/by-test-id/TC-WMS-012-007), [TC-WMS-012-013](http://tcm.lab/test-cases/by-test-id/TC-WMS-012-013), [TC-WMS-012-015](http://tcm.lab/test-cases/by-test-id/TC-WMS-012-015), [TC-WMS-012-016](http://tcm.lab/test-cases/by-test-id/TC-WMS-012-016), [TC-WMS-012-017](http://tcm.lab/test-cases/by-test-id/TC-WMS-012-017), [TC-WMS-012-018](http://tcm.lab/test-cases/by-test-id/TC-WMS-012-018)

http://localhost:18100: [TC-WMS-012-007](http://localhost:18100/test-cases/by-test-id/TC-WMS-012-007), [TC-WMS-012-013](http://localhost:18100/test-cases/by-test-id/TC-WMS-012-013), [TC-WMS-012-015](http://localhost:18100/test-cases/by-test-id/TC-WMS-012-015), [TC-WMS-012-016](http://localhost:18100/test-cases/by-test-id/TC-WMS-012-016), [TC-WMS-012-017](http://localhost:18100/test-cases/by-test-id/TC-WMS-012-017), [TC-WMS-012-018](http://localhost:18100/test-cases/by-test-id/TC-WMS-012-018)

### Остаточний аудит legacy fixtures

Виявлено додаткові локації старих BatchInspectorApiTest і BatchInspectorUiTest; належність доведено успішними POST у Allure саме цих двох класів, а не за самим префіксом назви. Перша широка спроба recovery була відхилена automatic approval review як потенційно стороння зміна shared-dev stock; жодна її дія не виконалася. Після read-only перевірки provenance дозволено лише вісім точних ID з перевіркою точних назв перед мутацією. Parent 2151 та інші бізнес-локації не входять до cleanup.

У підтримуваному runner увімкнено штатний suite.artifact.sweep=true: за поточним TestArtifactCleanup/TestArtifactRegistry це лише повтор cleanup ID, створених успішними POST поточного SessionClient, без пошуку чи видалення чужих даних за префіксом.

Local TCM остаточно прочитаний після імпорту: run 331 — 13/13 PASS; run 332 — 1/1 PASS. Production run 270 — 13/13 PASS; run 271 — 1/1 PASS. Стан усіх 13 кейсів REQ-WMS-012 у production — PASS.

[Cleanup усіх восьми legacy локацій](batch-inspector-access-legacy-cleanup.md) завершений успішно: active=false та нульові залишки підтверджені повторними GET. Разом із дев’ятьма локаціями нових рольових сценаріїв трьох dev-виконань усі **17 створених локацій** прибрані з активних даних. Три ізольовані batch-access ресурси й дев’ять бізнес-користувачів нових сценаріїв перевірені cleanup/recovery; шість ресурсів старої виробничої регресії отримали HTTP 200 на DELETE. Завершена історія переміщень збережена на архівованих тестових локаціях. Незавершених cleanup-дій немає.

Остаточний статус агента: **завершено**. Стан продукту у перевіреному scope: **доступ працює**, дефектів не виявлено. Синхронізація вимог, AC, кейсів та фактичних результатів в обох TCM підтверджена readback.
