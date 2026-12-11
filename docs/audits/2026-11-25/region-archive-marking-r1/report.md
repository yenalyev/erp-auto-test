# Регіони: архівні локації та ресурси — ретест dev

**Історичний контракт.** Після цього прогону користувач 25.11.2026 прийняв приглушену назву ресурсу й «Неактивний», без перекреслення, як правильне оформлення. Дефект нижче знято через явну зміну вимоги. Статуси цього прогону зберігаються; [актуальний ретест і синхронізація](../region-archive-marking-accepted-resource-rule/report.md).

25.11.2026, Europe/Kyiv. ERP: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Endpoint підтверджено конфігурацією й фактичним логом прогону; production ERP не використовувався.

**Продукт: виявлено дефект оформлення архівного ресурсу.** Suite фічі: **8 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. За п’ятьма стабільними TC: **4 PASS / 1 FAIL**. Framework остаточно: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, RegressionSuiteCompletenessTest=PASS.

**Робота агента: частково виконано.** Автотести, dev-прогін, суміжна регресія, докази й cleanup завершені. Нове оновлення TCM і публікацію прогону заблокувала автоматична перевірка дозволів. Підготовлено конкретний payload та перевірено обидва TCM read-only; умова завершення — підтвердження публікації, запис і GET readback.

## Що змінено й виконано

- Доповнено [чинний REQ/AC і трасування TC](../../../REQ-REGION-ARCHIVE-MARKING.md) повторним запитом користувача й точним сценарієм двох активних ресурсів.
- Посилено [наявний UI тест](../../../../src/test/java/com/erp/tests/ui/StorageRegionArchiveMarkingUiTest.java): baseline двох активних записів перед archive, скріншот після reload. Дублів кейсів не додано.
- [Fixture](../../../../src/main/java/com/erp/fixtures/RegionArchiveMarkingFixture.java) зберігає окремі GET докази фактичного active. [Page Object](../../../../src/main/java/com/erp/pages/RegionArchiveMarkingPage.java) перевіряє обидві форми «Неактивна/Неактивний», щоб активні ресурси не могли пройти з неправильним статусним бейджем.
- [TCM скрипт](../../../../scripts/sync_tcm_region_archive_marking.py) отримав окремий audit-dir і prepare-only для збереження payload та доказів без запитів TCM. Prepare-only перевірено з mock: sync/publish не викликалися. Python syntax і git diff --check пройшли.
- Java 21, Maven offline test-compile: BUILD SUCCESS. Підтримуваний [suite](../../../../src/test/resources/suites/region-archive-marking.xml) запущено [runner](../../../../scripts/run_region_archive_marking.ps1), без одноразових XML. Новий run ID `region-archive-marking-dev-20261125-r1`; попередні прогони не змінено.
- `env=dev`, `use.database=false`, `ssh.enabled=false`, `suite.artifact.sweep=false`, `tcm.enabled=false`, `google.sheets.enabled=false`, `framework.browser.channel=chrome`. Публікація планується окремо після перевірки фактичних XML/Allure.
- Клас фічі присутній у regression/ui/storage-regions/region-archive-marking. Під час framework-прогону з’явився сторонній новий `RelocationAmountSeparatorsUiTest`, відсутній у regression; додано тільки його реєстрацію в master suite. Сам клас не змінювався й не запускався в цьому завданні.

## AC → TC → метод → фактичний результат

До запуску всі перевірки були [заплановані](plan.md). Усі методи — `StorageRegionArchiveMarkingUiTest`.

- **AC-01 — PASS.** TC-RAM-UI-001 → `archivedLocationsAreMarked`; TC-RAM-UI-002 → `archivedMembersAreMarked`: архівні локації видимі, приглушені, без перекреслення, з «Неактивна». Активні контролі звичайні. Перевірено initial/filter/reset/reload.
- **AC-02 — FAIL.** TC-RAM-UI-003 → `archivedResourcesAreMarked`: API target=11970 active=false, control=11971 active=true. Архівний ресурс приглушений, має «Неактивний», без перекреслення та без «Архів».
- **AC-03 — PASS.** Baseline й активні контролі TC-001/002/003 без архівних ознак. TC-RAM-UI-004 → `restorationKeepsMembershipAndActiveAppearance`: 3 PASS, locations/members/resources; archive → unarchive, повторні GET, точний склад незмінний, активне оформлення після reload.
- **AC-04 — FAIL для ресурсів; PASS для локацій/учасників.** TC-001/002/003 виконали реальні UI пошук/reset/reload. Для ресурсу неправильне оформлення в усіх чотирьох фазах. Дві обов’язкові ознаки відсутні, присутній альтернативний бейдж: 12 soft-assert невідповідностей у межах одного FAIL, а не 12 окремих TC.
- **AC-05 — PASS.** TC-RAM-UI-005 → `archivedRowsRemainRemovable`: 3 PASS; UI checkbox → вилучення, повторний GET містить тільки control, контрольний API-рядок без змін; target залишається архівним, control активним.

Фактичні докази: [TestNG XML](region-archive-marking-dev-20261125-r1/testng-results.xml), [статуси TC й параметризованих виконань](region-archive-marking-dev-20261125-r1-results.md), [скріншоти, DOM/CSS, GET і cleanup](region-archive-marking-dev-20261125-r1-evidence.md). Allure: 8 passed / 1 failed, без broken/skipped.

## Дефект: архівний ресурс має «Неактивний» замість погодженого оформлення

Кроки відтворення під ADMIN:

1. Створити власний регіон із режимом RESOURCES та додати два активні ресурси.
2. Відкрити «Ресурси» й переконатися, що обидва оформлені як активні.
3. Архівувати target; повторним GET підтвердити target active=false, control active=true.
4. Відкрити вкладку «Ресурси», виконати пошук за назвою, reset і reload.

**Expected:** назва target перекреслена, поруч «Архів»; активний control має звичайне оформлення.

**Actual 25.11:** target приглушений, поруч «Неактивний», назва не перекреслена, «Архів» немає. Стан не змінюється після пошуку/reset/reload; active control без статусних бейджів. Порівняно з описом користувача візуальне розрізнення вже з’явилося, однак AC-02 досі порушений; початкове твердження «обидва однакові» поточний dev не підтверджує.

Докази: [baseline](region-archive-marking-dev-20261125-r1/8d5c453a-5459-4a45-b431-4c23208ba9bc-attachment.png), [після archive](region-archive-marking-dev-20261125-r1/08a05fab-58bd-485a-9110-8bd7d89e014d-attachment.png), [після reload](region-archive-marking-dev-20261125-r1/1e4c769f-2927-41f4-86f4-8a5aaba1a07c-attachment.png), [DOM/CSS initial](region-archive-marking-dev-20261125-r1/4c5387e3-6da4-45af-b97f-faf7c1e6bdb0-attachment.md), [DOM/CSS reload](region-archive-marking-dev-20261125-r1/d21b595f-1f7f-4caf-828a-3aae1476a534-attachment.md), [GET target active=false](region-archive-marking-dev-20261125-r1/6d8fa9b3-6868-43ab-ae31-051fcfaf3da9-attachment.md).

Вплив: ресурс можна відрізнити за приглушенням, але користувач не бачить погодженого явного позначення архіву. Свідчення узгоджуються зі свіжим [Forgejo кодом](source-review.md); код не доводить SHA розгорнутого dev. Очікування й failing assert збережено; продуктовий код не редагувався. Зовнішній issue не створювався.

## Framework та перевірки тестового коду

- Перша спроба в sandbox: 142 PASS / 0 test FAIL / 17 SKIP, 2 configuration FAIL (`startLocalServer`, `startLocalTcm`: Unable to establish loopback connection). [XML](region-archive-marking-framework-20261125-r1/testng-results.xml). Це інфраструктура, не дефект ERP.
- Друга спроба з доступом до loopback: 158 PASS / 1 FAIL / 0 SKIP; configuration failures=0. [XML](region-archive-marking-framework-20261125-r2/testng-results.xml). Єдиний FAIL комплектності — новий сторонній relocation клас, створений під час прогону.
- Після додавання його реєстрації фінальний повний framework: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`=PASS. [Фінальний XML](region-archive-marking-framework-20261125-r3/testng-results.xml). Повтори зумовлені встановленою причиною й зміною suite; продуктовий FAIL не повторювався заради зеленого статусу.

## Cleanup та межі

**9/9 cleanupMarking PASS**, configuration failures=0. Власні регіони видалені з GET=404, усі створені локації та ресурси архівовані з GET active=false. Перевірені ID й readback у [доказах](region-archive-marking-dev-20261125-r1-evidence.md). Сторонні дані не видалялися; масовий orphan sweep вимкнено.

Перевірено ADMIN, власні динамічні локації/recipient, FULL_ACCESS для локацій та RESOURCES для ресурсів; фіксовані owner/storage ID не використовувалися. Нові правила доступу не заявлені. Інші ролі, історія, діалоги додавання, мобільний viewport, REGIONS-дубль спільної вкладки й пагінація понад 25 записів не входять до погоджених AC. Повна ERP-регресія не запускалася; суміжна регресія — фільтри, відновлення, вилучення й ізоляція всіх трьох типів списків. Окремий race-сценарій не потрібен для похідного відображення стану.

## TCM: підготовлено, публікацію заблоковано

Обидва endpoint перевірено read-only. Stage: [існуючий REQ/5 AC](http://localhost:18100/projects/1?feature=198); production: [існуючий REQ/5 AC](http://tcm.local/projects/1?feature=200). [Readback stage](stage-before.md), [readback production](prod-before.md). Це стан ДО змін цього виклику; чинний прогін сюди ще не імпортований.

Кейси TC-RAM-UI-001–005 існують в обох TCM, automation=true. Цільовий дефект: [stage TC-003](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-003), [production TC-003](http://tcm.local/test-cases/by-test-id/TC-RAM-UI-003). Повний readback усіх п’яти — у файлах вище.

Автоматична перевірка дозволів відхилила запис REQ/AC/кейсів у двох TCM, вимагаючи підтвердження конкретного payload і destinations. Запис не обходився. Раннє мережеве блокування sandbox не є поточним блокером: read-only обох TCM поза sandbox успішний. Внутрішній дефект початкової реалізації prepare-only виправлено; її виконання в sandbox завершилося на GET, записів не було. Остаточний режим перевірено mock-перехопленням — sync/publish не викликаються.

Підготовлено [конкретний перелік змін](tcm-proposed-changes.md), [контрактний payload](tcm-pending-contract.md), [stage run payload](region-archive-marking-dev-20261125-r1-stage-run-pending.md) і [production run payload](region-archive-marking-dev-20261125-r1-prod-run-pending.md). Новий remoteRunId стабільний, environment=dev, 4 PASS / 1 FAIL за TC; історія не переписується. [Причина та умова продовження](tcm-permission-blocked.md).

Після підтвердження: виконати `python scripts/sync_tcm_region_archive_marking.py --sync --run-dir target/region-archive-marking-dev-20261125-r1 --audit-dir docs/audits/2026-11-25/region-archive-marking-r1`, потім перевірити збережені документацію, AC, поля кейсів, статуси прогону й executionStatus кожного TC. До цього синхронізація й робота агента залишаються частково виконаними; фіча не має загального PASS через AC-02 та ресурсну частину AC-04.
