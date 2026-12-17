# Регіони: архівні локації та ресурси — dev

**Актуалізація після погодження правила:** користувач прийняв приглушену назву локації без перекреслення та бейдж «Неактивна». Дефект 1 нижче більше не є дефектом за чинним контрактом. Цей звіт і його прогони залишені як історичні результати початкових очікувань; [чинний контракт і результати ретесту](accepted-location-rule.md). Очікування для ресурсів не змінене.

24.11.2026, Europe/Kyiv. ERP: https://dev.cukerochka.sbs; API root: https://dev.cukerochka.sbs/server. Фактичні endpoints підтверджено конфігурацією та логом прогону. Production ERP не використовувався.

**Продукт: виявлено два дефекти.** Фінальний ретест: **6 PASS / 3 FAIL / 0 SKIP**, 9 виконань п’яти TC; configuration failures=0. За агрегованими TC: **2 PASS / 3 FAIL**. Framework: **157 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`.

**Робота агента: частково виконано.** Погоджений scope списків, автотести, dev-прогін, докази, cleanup і stage TCM завершені. Production TCM не синхронізовано через підтверджену помилку DNS `tcm.local`; умова продовження — відновити доступ до цього endpoint. Продуктовий код не змінювався, дефектні asserts залишені активними.

## Реалізація та запуски

- [REQ/AC та план](../../../REQ-REGION-ARCHIVE-MARKING.md).
- [Тести](../../../../src/test/java/com/erp/tests/ui/StorageRegionArchiveMarkingUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/RegionArchiveMarkingFixture.java), [Page Object](../../../../src/main/java/com/erp/pages/RegionArchiveMarkingPage.java).
- [Підтримуваний suite](../../../../src/test/resources/suites/region-archive-marking.xml); клас також у `regression`, `ui`, `storage-regions`. [Runner](../../../../scripts/run_region_archive_marking.ps1) зберігає окремі каталоги прогонів і завантажує suite listeners.
- Maven `test-compile` на Java 21: BUILD SUCCESS. Початкову спробу під типовим JDK перервано до тестування; дані ERP вона не створювала.
- Перший dev-прогін `region-archive-marking-dev-r1`: **3 PASS / 6 FAIL / 0 SKIP**, configuration failures=0. П’ять FAIL — несумісний із Playwright прапорець regex; ще один — застаріла UI cookie після API re-login. Це помилки тесту, а не продуктові дефекти. Три перевірки вилучення — PASS. [XML](region-archive-marking-dev-r1/testng-results.xml), [результати](region-archive-marking-dev-r1-results.md).
- Помилки виправлено: підтримуваний CASE_INSENSITIVE та синхронізація UI із поточною API-сесією перед навігацією. Змінені Page Object і тест перекомпільовано `javac --release 21 -encoding UTF-8 -proc:none` із classpath успішної Maven-компіляції та `dependency:build-classpath`.
- Фінальний dev-прогін `region-archive-marking-dev-r2`, підтримуваний suite через `mvn -o surefire:test`: **6 PASS / 3 FAIL / 0 SKIP**. [XML](region-archive-marking-dev-r2/testng-results.xml), [усі результати з причинами](region-archive-marking-dev-r2-results.md), [скріншоти, DOM/CSS та cleanup](region-archive-marking-dev-r2-evidence.md). Allure також містить 6 passed / 3 failed, без broken. У цьому прямому javac-запуску частина параметризованих назв Allure-кроків не підставила аргументи; окремі доказові attachments містять фактичні назви, CSS, DOM та фази перевірки.
- Фінальний framework на остаточних тестових класах: **157 PASS**, [XML](framework/testng-results.xml). XML suite валідні, `git diff --check` для змінених suite пройшов.
- Обидва UI-прогони: `env=dev`, `use.database=false`, `ssh.enabled=false`, `suite.artifact.sweep=false`, `tcm.enabled=false`, `google.sheets.enabled=false`, `framework.browser.channel=chrome`. Результати TCM імпортовано окремо після перевірки TestNG/Allure, а не виведено зі статусу Maven.

## AC → TC → метод → фактичний результат

До запуску всі зв’язки були заплановані у REQ. Остаточні результати:

- **AC-01 — FAIL:** TC-RAM-UI-001 → `archivedLocationsAreMarked`, TC-RAM-UI-002 → `archivedMembersAreMarked`. В обох вкладках рядок лишається видимим, але computed CSS не має line-through, бейдж має текст «Неактивна». [Локації](region-archive-marking-dev-r2/cde484f2-20ca-40bd-9f4b-68d6fea830bd-attachment.png), [учасники](region-archive-marking-dev-r2/2fffa804-9e71-40d4-aba3-10521ada298d-attachment.png).
- **AC-02 — FAIL:** TC-RAM-UI-003 → `archivedResourcesAreMarked`. GET ресурсу підтверджує active=false; у регіоні назва звичайна й немає бейджа «Архів». [Скріншот](region-archive-marking-dev-r2/940296bc-eb73-4506-a66c-d28b3f4940bc-attachment.png), [DOM/CSS](region-archive-marking-dev-r2/cf150f26-9dc5-4c67-9ad9-609ffb40ef1c-attachment.md).
- **AC-03 — PASS:** активні контролі у TC-001/002/003 не перекреслені й без архівного бейджа. TC-RAM-UI-004 → `restorationKeepsMembershipAndActiveAppearance`: **3 PASS** (locations/members/resources), API archive/unarchive + повторні GET, точний склад до/після однаковий, UI reload показує активне оформлення. [Докази](region-archive-marking-dev-r2-evidence.md).
- **AC-04 — FAIL:** TC-001/002/003 проходять реальні UI пошук, reset та reload. Архівний запис знаходиться, контроль повертається після reset, але потрібне оформлення відсутнє в усіх чотирьох фазах. Кожен TC має 8 продуктових soft-assert невідповідностей: дві ознаки × initial/filtered/reset/reload; це **3 FAIL**, а не 24 окремі TC. DOM/CSS кожної фази — в [індексі](region-archive-marking-dev-r2-evidence.md).
- **AC-05 — PASS:** TC-RAM-UI-005 → `archivedRowsRemainRemovable`: **3 PASS**. Checkbox архівного рядка → UI «Видалити» → HTTP 200; повторний GET повертає тільки control. Контрольний API-рядок повністю незмінний; target залишається архівним, control — активним.

## Дефект 1: архівні локації та учасники не мають погодженого оформлення

Кроки:

1. ADMIN створює власний FULL_ACCESS регіон та дві локації, додає їх як locations або members.
2. Архівує target із `regionUnenrollmentScope=KEEP_ALL`, перевіряє GET active=false.
3. Відкриває регіон і відповідну вкладку; виконує пошук за назвою, reset та reload.

**Expected:** назва архівної локації перекреслена, поруч бейдж «Архів»; active control без цих ознак.

**Actual:** назва приглушена, без перекреслення; бейдж «Неактивна». Дефект стабільний у всіх перевірених фазах. Вплив: регіони не використовують узгоджене позначення архіву зі словника локацій. TC-001/002 та скріншоти вище.

## Дефект 2: архівний ресурс у регіоні візуально не відрізняється від активного

Кроки:

1. ADMIN створює власний RESOURCES регіон та два ресурси, додає їх до регіону.
2. Архівує target і перевіряє GET ресурсу active=false, control active=true.
3. Відкриває вкладку «Ресурси»; виконує пошук, reset та reload.

**Expected:** перекреслена назва target та бейдж «Архів»; control зі звичайним оформленням.

**Actual:** обидва ресурси мають звичайні назви; у target немає архівного бейджа. Вплив: користувач не може розпізнати архівний ресурс у складі регіону. TC-003, screenshot і DOM/CSS вище.

Причини в оглянутому Forgejo-коді узгоджуються зі спостереженнями: RegionStorageTab показує «Неактивна» без line-through; RegionResourcesTab та backend region-resource DTO не передають/не використовують active. [Обидві ревізії, fetch та точні SHA](source-review.md). Код не є доказом розгорнутої ревізії; дефекти доведено живим dev-прогоном.

## Cleanup, ізоляція та межі

Обидва dev-прогони: **9/9 cleanupMarking PASS**, configuration failures=0. Власні регіони видалені (GET=404); створені локації й ресурси архівовані (GET active=false). Підтверджені ID є в [доказах першого прогону](region-archive-marking-dev-r1-evidence.md) та [ретесту](region-archive-marking-dev-r2-evidence.md). Сторонні дані не видалялися, масовий sweep вимкнено. Контрольні сутності й незмінність складу перевірялися до cleanup.

Перевірено ADMIN у власних регіонах, FULL_ACCESS для локацій та RESOURCES для ресурсів. Вкладку REGIONS не дублювали (спільний компонент), інші ролі, recipient поза таблицею складу, історію, діалоги додавання, пагінацію понад 25 записів і мобільний viewport не перевіряли. Вони не визначені новими AC; повна ERP-регресія не запускалася. Конкурентний сценарій не потрібен для відображення похідного стану; stock/резервування/унікальні номери не змінюються.

## TCM

Синхронізацію виконано за [явно викликаним скілом](../../../../.agents/skills/test-feature/SKILL.md).

- Stage: [вимога з 5 AC](http://localhost:18100/projects/1?feature=198). [Readback документації та полів кейсів](stage-contract-readback.md): automation=true, стабільні IDs та зв’язки перевірені.
- Кейси: [TC-001](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-001), [TC-002](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-002), [TC-003](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-003), [TC-004](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-004), [TC-005](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-005).
- Історичний [прогін 455](http://localhost:18100/test-runs/455): 1 PASS / 4 FAIL за агрегованими TC; причини помилок тесту збережено. [Readback](region-archive-marking-dev-r1-stage-run-verified.md).
- Фінальний [прогін 456](http://localhost:18100/test-runs/456): **2 PASS / 3 FAIL** за TC, environment=dev. Це відповідає 6 PASS / 3 FAIL параметризованим виконанням. [Readback прогону і executionStatus усіх 5 кейсів](region-archive-marking-dev-r2-stage-run-verified.md). AI import повертав 405; використано підтримуваний `/api/autotest/runs` після перевірки scope; unmatched/outOfScope відсутні.
- Production TCM `http://tcm.local`, project 1: **DNS getaddrinfo failed** поза sandbox. Вимога, AC, кейси та прогони там не синхронізовані. [Причина](prod-sync-blocked.md), [payload ретесту](region-archive-marking-dev-r2-prod-run-blocked.md), [скрипт відновлення синхронізації](../../../../scripts/sync_tcm_region_archive_marking.py). Після відновлення DNS: `python scripts/sync_tcm_region_archive_marking.py --sync --run-dir target/region-archive-marking-dev-r2`; remoteRunId стабільний, повторна публікація не має створювати дубль.

Фіча не має загального PASS: AC-01/02/04 порушені. Продуктовий ретест потрібен після виправлень SUT; решта процесу заблокована лише доступом до production TCM.
