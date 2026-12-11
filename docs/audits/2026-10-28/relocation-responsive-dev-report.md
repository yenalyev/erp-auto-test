> Оновлення контракту після цього прогону: користувач прийняв виміряні межі та назву «Колонки». Див. [новий звіт](relocation-responsive-accepted-contract-report.md). Наведені нижче FAIL залишаються історичними результатами за попередніми AC.

# Адаптивна таблиця Видано/Отримано — dev, 2026-10-28

## План і контракт

Новий прогін зберігає історію 2026-10-27. Джерело очікувань — повторний запит користувача та уточнення 2026-10-28: для мобільних дій перевіряти видимість і нижнє розташування без числового порога висоти.

ERP frontend https://dev.cukerochka.sbs та backend https://dev.cukerochka.sbs/server; frontend перед запуском повернув HTTP 200. Local TCM http://localhost:18100, production TCM http://tcm.lab, project 1. MCP tcm-ai налаштований на localhost:8100, тому для local TCM використовується явний AI API endpoint 18100. Production — tcm-ai-prod MCP.

ADMIN, Chromium, власні динамічні parent/sender/recipient/supplier та п'ять ресурсів. Перевіряються Видано, Отримано, В дорозі; відкритий sidebar на табличних ширинах. Ризик нового race condition відсутній: зміна стосується компонування, а послідовна регресія Прийняти/Скасувати не змінює контракт конкурентного списання. Інцидент перевіряється відкриттям форми без збереження.

## Ревізії SUT

`git fetch origin` успішний для обох репозиторіїв. Обидва checkout на codex/planerka, містять сторонні зміни; переключення та fast-forward пропущено за процедурою clean-tree. Локальна develop в обох репозиторіях має 0 власних / 4 відсутні коміти щодо origin/develop.

- tk: checkout HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; отриманий та фактично прочитаний `origin/develop` `f3373f71b0e795650452a341cc601c98ff33bb7b`. Прочитано RelocationController.
- tk-ui: checkout HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; отриманий та фактично прочитаний `origin/develop` `787b0a24a264a344173f922b2cdd8515a0bc6dd0`. Прочитано layout hook, responsive table, column visibility та actions.

Код прочитано через `git show origin/develop:path` без зміни продуктових файлів. Відповідність розгорнутого dev цим SHA не підтверджена.

## Трасування AC → TC → метод → фактичний результат

- AC-01 → TC-REL-RESP-UI-001 → fullTable(1920,2048): PASS у початковому прогоні, 1920/2048 px × три вкладки; повні стовпці/примітка/дії; докази TC-001-*.png та full-note PNG.
- AC-02 → TC-002 → compactActions(1536,1919): FAIL на 1919 px, PASS на 1536; три ресурси/два рядки/меню; доказ TC-002-1919-active.png та initial TestNG.
- AC-03 → TC-003 → combinedRoute(1280,1535): FAIL на 1535 px, PASS на 1280; маршрут/дата/два ресурси; доказ TC-003-1535-active.png та initial TestNG.
- AC-04 → TC-004 → routeWithoutNotes(1024,1279): FAIL на 1279 px, PASS на 1024; примітка лише в деталях; доказ TC-004-1279-active.png та initial TestNG.
- AC-05 → TC-005 → mobileCards(375,768,1023): PASS у ретесті TC-005 на всіх трьох ширинах, картки/select/видимі нижні дії без числового порога; докази cards-evidence/TC-005-*.png і cards TestNG. Початкові три FAIL були помилкою селектора тесту.
- AC-06 → TC-001…005 → assertNoOverflow: PASS, 33 стани на 11 ширинах; незалежні вимірювання [overflow-verification](relocation-responsive-overflow-verification.json), кожен PNG має JSON геометрії.
- AC-07 → TC-006/010 → expandedRowPreservesHiddenContentsAndNoteIndicator / expanderAppearsOnlyForHiddenContent: PASS, усі ресурси/повна примітка/обидва індикатори, зайвого expander немає; докази TC-006-expanded.png, TC-010-no-hidden-content.png та initial TestNG.
- AC-08 → TC-007 → everyInformationColumnCanBeHiddenAndChoiceSurvivesReload: FAIL тільки за підписом меню; точні значення кожного прихованого стовпця та reload PASS; докази TC-007-column-options.png, hidden-0…5.png та initial TestNG.
- AC-09 → TC-008 → actionMenuDismissesAndStaysInsideViewport: PASS, Esc/клік/реальна прокрутка/межі viewport; докази TC-008-menu-*.png та initial TestNG.
- AC-10 → TC-009 → actionsRetainBusinessBehaviour(1920,1536,768): PASS, UI, повторний GET, точні залишки та контрольна сутність; докази TC-009-incident/accepted/cancelled-{width}.png та initial TestNG. Інцидент перевірено до відкриття правильної форми; збереження інциденту виключене як незмінена бізнес-логіка.

## Початковий фактичний прогін

2026-10-28 12:52–12:59 Europe/Kyiv. TestNG: 18 викликів, **11 PASS / 7 FAIL / 0 SKIP**, configuration failures 0. За 10 TC: **5 PASS / 5 FAIL**. TC-005 має три помилки тесту (селектор знаходив кнопку замість контейнера картки), не доведений дефект продукту; селектор виправлено; результати окремого ретесту наведено нижче. Початкові результати збережені без зміни фактичних статусів.

Усі 33 стани на 11 ширинах мають documentWidth=viewportWidth; у перевірених контейнерах таблиць горизонтального overflow немає. Це незалежний доказ AC-06 навіть для TC-005, де пізніша перевірка нижнього розміщення завершилася помилкою селектора.

## Підтверджені дефекти

### BUG-REL-RESP-01 — режими перемикаються до визначеної межі (P2)

Кроки: у dev відкрити журнал з розгорнутим sidebar; знайти накладну з п'ятьма ресурсами та довгою приміткою; встановити 1279, 1535, 1919 px; повторити на Видано, Отримано та В дорозі.

Expected: 1279 — примітка лише в деталях; 1535 — Маршрут, дата під номером, два ресурси; 1919 — два рядки примітки, Інцидент/Скасувати у ⋯.

Actual: 1279 — колонка примітки видима; 1535 — Від/До/Надіслано окремими колонками та три ресурси; 1919 — три рядки примітки й три inline-дії. Вплив: порушений контракт щільності таблиці та розміщення дій; горизонтального скролу не виявлено.

Докази: [1279 px](relocation-responsive-dev-evidence/TC-REL-RESP-UI-004-1279-active.png), [1535 px](relocation-responsive-dev-evidence/TC-REL-RESP-UI-003-1535-active.png), [1919 px](relocation-responsive-dev-evidence/TC-REL-RESP-UI-002-1919-active.png); поруч JSON геометрії. Джерело реалізації `useRelocationTableLayout.ts` обирає режим за шириною контейнера з константами 1632/1248/992/736; пряме обмеження screenWidth використано лише для карток. Це узгоджується зі спостереженням зміщених меж; відповідність dev прочитаному SHA не доведена.

### BUG-REL-RESP-02 — меню назване «Колонки» замість «Стовпці» (P3)

Кроки: відкрити журнал і меню налаштувань стовпців. Expected: назва «Стовпці». Actual: «Колонки». Вплив: розбіжність тексту UI з погодженою вимогою. Приховування кожного із шести стовпців, точні значення в деталях і збереження вибору після reload перевірені успішно; TC-007 має лише один FAIL за підписом меню.

[Доказ меню](relocation-responsive-dev-evidence/TC-REL-RESP-UI-007-column-options.png).

## Cleanup основного прогону

`cleanupResponsiveData` PASS, errors=0. Власні локації 5641/5642/5643/5644 повторно GET з active=false; залишки прибрано, п'ять ресурсів архівовано. Історичні переміщення 26817…26825 збережені на архівованих власних локаціях. [Конфігурація й Allure-доказ cleanup](relocation-responsive-dev-initial-cleanup.json).

## Стан завершальних перевірок

Перший framework без завершеного TestNG-звіту був перерваний під час тривалої паузи. Наступний завершений framework: 142 PASS, 0 FAIL, 0 SKIP, completeness PASS; причина паузи першого виконання не встановлена. Після виправлення селектора картки framework завершився з 142 PASS; після додавання описів доведених дефектів ще одна фінальна перевірка дала 142 PASS, 0 FAIL, 0 SKIP, completeness PASS. Ретест TC-005 завершено окремо. Стек діагностованого JVM показував активне AspectJ weaving під час завантаження класів; довга пауза сама по собі не доводить зависання або дефект.

Початковий production TCM-прогін: [242](http://tcm.lab/test-runs/242), 10 matched. Мобільний ретест і фінальні посилання наведено нижче.

## Мобільний ретест і cleanup

Окремий прогін TC-005 2026-10-28 13:01–13:03 Europe/Kyiv: **3 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. На 375/768/1023 px × Видано/Отримано/В дорозі підтверджено картки, select сортування з перевіркою порядку відповідно до API, видимість трьох дій та геометрію їхнього нижнього розташування. Числового порога висоти немає за уточненням користувача.

Cleanup ретесту PASS, errors=0. Власні локації 5653/5654/5655/5656 повторно GET з active=false, залишки прибрано, ресурси 6282…6286 архівовано. Історичні передачі 26845…26847 лишилися на архівованих власних локаціях. [Cleanup ретесту](relocation-responsive-dev-cards-cleanup.json).

## Оцінка продукту та межі перевірки

За останнім виконанням кожного з десяти TC: **6 PASS / 4 FAIL / 0 SKIP**. Це підсумок двох збережених виконань, не вигаданий об'єднаний прогін. За десятьма AC: **6 PASS / 4 FAIL**; FAIL — AC-02/03/04 через межі режимів та AC-08 через підпис меню. Точні значення прихованих стовпців і reload підтверджені. Горизонтального скролу не виявлено. Фіча має доведені дефекти й не відповідає всьому контракту.

Scope: ADMIN, Chromium, власні динамічні локації; збереження вибору для того самого користувача після reload. Зміна користувача, інші браузери та міжпристроєва синхронізація не перевірялися. Повна ERP-регресія не запускалася; суміжна регресія включає Інцидент/Прийняти/Скасувати на desktop/compact/mobile з точними залишками та контролем незмінності сусідньої передачі. Збереження інциденту й повна RBAC-матриця не входили до scope презентаційної зміни.

## Код та докази

- [UI-тести](../../../src/test/java/com/erp/tests/ui/RelocationResponsiveUiTest.java), [Page Object](../../../src/main/java/com/erp/pages/RelocationResponsivePage.java), [fixture](../../../src/main/java/com/erp/fixtures/RelocationResponsiveFixture.java). Клас уже включений до regression.xml, ui.xml і relocations.xml.
- [Початковий TestNG](relocation-responsive-dev-initial-testng.xml), [результати](relocation-responsive-dev-initial-results.json), [докази](relocation-responsive-dev-evidence/).
- [Ретест карток TestNG](relocation-responsive-dev-cards-testng.xml), [результати](relocation-responsive-dev-cards-results.json), [докази](relocation-responsive-cards-evidence/).
- [Framework після виправлення селектора](relocation-responsive-framework-final-testng.xml), [підсумок](relocation-responsive-framework-final-results.json).

Запуски: підтримуваний suite relocations, groups=relocation-responsive для основного виконання та groups=relocation-responsive-cards для ретесту; env=dev, use.database=false, suite.artifact.sweep=false. Звітність TCM/Google Sheets listener вимкнена; фактичні TCM-результати опубліковані окремо через дозволені API зі стабільними remoteRunId. Остаточні framework і ретест зберігають build через test.output.directory; рання властивість surefire.reportsDirectory не змінила каталог, тому XML негайно скопійовано з target/surefire-reports після відповідних виконань.

## TCM

Production: [REQ/AC та кейси](http://tcm.lab/projects/1?feature=185), [основний прогін 242](http://tcm.lab/test-runs/242), [ретест карток 243](http://tcm.lab/test-runs/243). [Повторне читання та перевірка production](relocation-responsive-production-final-verification.json): документація, 10 AC, 10 ACTIVE automated TC, зв'язки AC → TC → automation, фактичні статуси та executedAt, environment=dev.


Local: [REQ/AC та кейси](http://localhost:18100/projects/1?feature=180), [основний прогін 303](http://localhost:18100/test-runs/303), [ретест карток 304](http://localhost:18100/test-runs/304). [Повторне читання та перевірка local](relocation-responsive-local-final-verification.json): документація, 10 AC, 10 ACTIVE automated TC, зв'язки, статуси й executedAt кожного результату збігаються з фактичними payload. Несинхронізованих записів немає.

## Завершення роботи агента

**Роботу завершено в описаному scope, виявлено дефекти продукту.** Усі десять AC мають фактичну оцінку й докази; тестову помилку виправлено та перевірено окремим ретестом, обидва cleanup PASS, TCM production/local синхронізовано та повторно прочитано. Останній [framework після описів дефектів](relocation-responsive-framework-metadata-testng.xml) — 142 PASS; [підсумок](relocation-responsive-framework-metadata-results.json). Продуктовий код не редагувався. Фіча не прийнята: чотири AC залишаються FAIL.

## Посилання на синхронізовані кейси

- TC-REL-RESP-UI-001 (AC-01, PASS): [production](http://tcm.lab/test-cases/2232), [local](http://localhost:18100/test-cases/2141).
- TC-REL-RESP-UI-002 (AC-02, FAIL): [production](http://tcm.lab/test-cases/2233), [local](http://localhost:18100/test-cases/2142).
- TC-REL-RESP-UI-003 (AC-03, FAIL): [production](http://tcm.lab/test-cases/2234), [local](http://localhost:18100/test-cases/2143).
- TC-REL-RESP-UI-004 (AC-04, FAIL): [production](http://tcm.lab/test-cases/2235), [local](http://localhost:18100/test-cases/2144).
- TC-REL-RESP-UI-005 (AC-05, PASS): [production](http://tcm.lab/test-cases/2236), [local](http://localhost:18100/test-cases/2145).
- TC-REL-RESP-UI-006 (AC-07, PASS): [production](http://tcm.lab/test-cases/2237), [local](http://localhost:18100/test-cases/2146).
- TC-REL-RESP-UI-007 (AC-08, FAIL): [production](http://tcm.lab/test-cases/2238), [local](http://localhost:18100/test-cases/2147).
- TC-REL-RESP-UI-008 (AC-09, PASS): [production](http://tcm.lab/test-cases/2239), [local](http://localhost:18100/test-cases/2148).
- TC-REL-RESP-UI-009 (AC-10, PASS): [production](http://tcm.lab/test-cases/2240), [local](http://localhost:18100/test-cases/2149).
- TC-REL-RESP-UI-010 (AC-07, PASS): [production](http://tcm.lab/test-cases/2241), [local](http://localhost:18100/test-cases/2150).
