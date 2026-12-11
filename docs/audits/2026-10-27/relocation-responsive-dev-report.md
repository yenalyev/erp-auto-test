# Адаптивна таблиця Видано/Отримано — dev, 2026-10-27

## Висновок

Горизонтального скролу немає у **33 UI-станах на 11 ширинах**, але контракт перемикання режимів порушений на **1279, 1535 та 1919 px**. Меню назване «Колонки» замість «Стовпці».

За останнім виконанням кожного з 10 кейсів: **5 PASS / 5 FAIL / 0 SKIP**. Три FAIL стосуються меж режимів; один — підпису меню; ще один — незатвердженого припущення про мінімум 40 px для кнопок. Фіча не оголошується повністю перевіреною або прийнятою.

## Контракт і середовище

ERP: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Chromium/Playwright; відкрите бічне меню на табличних ширинах. Вкладки Видано, Отримано, В дорозі. ADMIN; динамічні власні parent/sender/recipient/supplier та п'ять ресурсів. Накладні з довгою приміткою й п'ятьма позиціями та контрольний короткий рядок.

[Контракт REQ-REL-RESP](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/REQ-REL-RESP.md). Зміна презентаційна; нового інваріанта конкурентної зміни залишків немає. Бізнес-дії перевірені послідовно як регресія.

## Фактичні виконання

| Виконання | PASS | FAIL | SKIP | Configuration failures | Пояснення |
|---|---:|---:|---:|---:|---|
| initial | 0 | 0 | 18 | 1 | Фікстура не замовляла номер накладної; виправлена |
| retest | 0 | 18 | 0 | 0 | Helper знімав уже вибраний фільтр; виправлений |
| final | 4 | 14 | 0 | 0 | Regex селектора та ізоляція налаштувань між кейсами; виправлені |
| verified | 6 | 12 | 0 | 0 | Inferred accessibility role заголовків; замінено на видимі native TH |
| complete — основний | 9 | 9 | 0 | 0 | Повна матриця; уточнення 001/007 перевірені окремо |
| details — 006/007/010 | 2 | 1 | 0 | 0 | FAIL лише через підпис меню |
| notes — 001 | 2 | 0 | 0 | 0 | Повний текст доступний у деталях на 1920/2048 px |
| framework | 130 | 0 | 0 | 0 | RegressionSuiteCompletenessTest PASS |

Виконання збережені окремо, без вигаданого об'єднаного TCM-прогону. Початкові FAIL/SKIP лишилися в історії. Ранні FAIL 001 припускали inline-збільшення примітки; остаточний assert перевіряє доступність повного необрізаного тексту після кліку, включно з розгорнутим рядком.

## Режими та межі

| Ширина | Фактична поведінка |
|---:|---|
| 375 / 768 / 1023 | Картки, select сортування, дії внизу; висота кнопок 32 px |
| 1024 | Маршрут без приміток — PASS |
| 1279 | FAIL: колонка Примітки ще видима |
| 1280 | Маршрут, дата під номером, два ресурси + решта — PASS |
| 1535 | FAIL: Від/До/дата ще окремі; три ресурси замість двох |
| 1536 | Компактні дії, два рядки примітки, три ресурси — PASS |
| 1919 | FAIL: три inline-дії та три рядки примітки |
| 1920 / 2048 | Повна таблиця, примітка до трьох рядків; повний текст доступний після кліку — PASS ретесту |

В усіх 33 станах documentWidth дорівнює viewport; зафіксовані контейнери таблиць не мають горизонтального overflow.

## Позитивно підтверджено

- Деталі розгортаються/згортаються; доступні всі п'ять ресурсів і повна примітка. Індикатор прихованої примітки та мітка біля номера є.
- У короткого рядка без прихованих даних зайвого розгортання немає.
- Кожен із шести інформаційних стовпців приховується; значення доступні у деталях, вибір переживає reload.
- Меню ⋯ закривається за Esc, зовнішнім кліком і реальною прокруткою sidebar. Біля краю viewport 1536×520 bounding box меню цілком у межах екрана.
- Інцидент / Прийняти / Скасувати перевірені на 1920, 1536 і 768 px. FINISHED/CANCELLED підтверджені повторним GET, точними залишками та незмінністю контрольної передачі й контрольного ресурсу.
- Select сортування карток надсилає запит; порядок карток збігається з відповіддю API.

## Підтверджені дефекти

### BUG-REL-RESP-01 — неправильні режими на межах діапазонів (P2)

**Кроки:** 1. У dev відкрити sidebar та журнал. 2. Знайти накладну з п'ятьма ресурсами й довгою приміткою. 3. Окремо встановити 1919, 1535, 1279 px.

**Expected:** 1919 — компактні дії, два рядки примітки; 1535 — Маршрут, дата під номером, два ресурси; 1279 — примітка лише у деталях.

**Actual:** 1919 — три inline-дії та три рядки; 1535 — окремі Від/До/дата й три ресурси; 1279 — примітка лишається стовпцем. Відтворено на трьох вкладках.

**Вплив:** порушені щільність інформації та розміщення дій за заданими ширинами. Горизонтального скролу при цьому немає.

**Докази:** [1919 px](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-complete-evidence/TC-REL-RESP-UI-002-1919-active.png), [1535 px](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-complete-evidence/TC-REL-RESP-UI-003-1535-active.png), [1279 px](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-complete-evidence/TC-REL-RESP-UI-004-1279-active.png). Поруч із кожним PNG збережено JSON геометрії viewport.

### BUG-REL-RESP-02 — «Колонки» замість «Стовпці» (P3)

**Кроки:** відкрити журнал та меню налаштувань стовпців.

**Expected:** підпис «Стовпці», як у вимозі. **Actual:** «Колонки». Функції приховування, деталей та збереження після reload працюють.

**Вплив:** розбіжність UI-тексту з контрактом. [Доказ](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-details-evidence/TC-REL-RESP-UI-007-column-options.png).

## Уточнення й межі покриття

«Великі кнопки» не мають заданого числового розміру. Автотест використовує **робочий мінімум 40 px**; питання користувачу відкрите. Фактичні **32 px** дають FAIL 005 за цим припущенням, але це **не підтверджений продуктовий дефект розміру**. [Картка 375 px](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-complete-evidence/TC-REL-RESP-UI-005-375-active.png).

Виконано ADMIN/Chromium. Збереження перевірене для того самого користувача після reload; зміна користувача, інший браузер і міжпристроєва синхронізація не перевірялися. Повну ERP-регресію не запускали.

## Cleanup

Усі **7 cleanup PASS**; помилок cleanup немає. Кожна створена локація повторно прочитана через GET з active=false. Власні залишки прибрані, ресурси архівовані; історичні переміщення лишилися на архівованих тестових локаціях. [Перевірка cleanup](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-cleanup-verification.json).

На початку C: був заповнений і збирання зупинялося до браузера. Згенеровані кеші поточного запуску очищені, build-артефакти оборотно стиснені NTFS; попередні звіти та докази збережені. Після відновлення місця всі потрібні виконання завершені.

## Код та докази

[Тести](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/RelocationResponsiveUiTest.java), [Page Object](C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/RelocationResponsivePage.java), [fixture](C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/RelocationResponsiveFixture.java). Клас включений до relocations.xml, ui.xml, regression.xml. Групи: relocation-responsive, relocation-responsive-details, relocation-responsive-notes.

[Основний результат](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-complete-results.json), [TestNG XML](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-complete-testng.xml), [деталі](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-details-results.json), [примітка](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-dev-notes-results.json), [framework 130 PASS](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-framework-results.json), [completeness XML](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-framework-testng.xml).

Запуск: `mvn test '-Denv=dev' '-Dsuite=relocations' '-Dgroups=relocation-responsive' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dsuite.artifact.sweep=false' '-Duse.database=false'`. Публікацію виконано окремо через дозволені API зі стабільними remoteRunId та фактичними executedAt.

## TCM — синхронізовано та повторно прочитано

Production: [REQ/AC і кейси](http://tcm.lab/projects/1?feature=185); [основний 229](http://tcm.lab/test-runs/229), [деталі 230](http://tcm.lab/test-runs/230), [примітка 231](http://tcm.lab/test-runs/231). Історія: 225–228.

Local: [REQ/AC і кейси](http://localhost:18100/projects/1?feature=180); [основний 290](http://localhost:18100/test-runs/290), [деталі 291](http://localhost:18100/test-runs/291), [примітка 292](http://localhost:18100/test-runs/292). Історія: 286–289.

Перевірені документація, 10 AC, 10 ACTIVE автоматизованих кейсів, зв'язки AC → TC → UI automation, статуси й час кожного результату, environment=dev. AC-06 перевіряється спільним assertNoOverflow у 001–005. Несинхронізованих записів немає.

| TC | AC | Останній статус | Production | Local |
|---|---|---|---|---|
| TC-REL-RESP-UI-001 | AC-01 | PASS | [2232](http://tcm.lab/test-cases/2232) | [2141](http://localhost:18100/test-cases/2141) |
| TC-REL-RESP-UI-002 | AC-02 | FAIL | [2233](http://tcm.lab/test-cases/2233) | [2142](http://localhost:18100/test-cases/2142) |
| TC-REL-RESP-UI-003 | AC-03 | FAIL | [2234](http://tcm.lab/test-cases/2234) | [2143](http://localhost:18100/test-cases/2143) |
| TC-REL-RESP-UI-004 | AC-04 | FAIL | [2235](http://tcm.lab/test-cases/2235) | [2144](http://localhost:18100/test-cases/2144) |
| TC-REL-RESP-UI-005 | AC-05 | FAIL | [2236](http://tcm.lab/test-cases/2236) | [2145](http://localhost:18100/test-cases/2145) |
| TC-REL-RESP-UI-006 | AC-07 | PASS | [2237](http://tcm.lab/test-cases/2237) | [2146](http://localhost:18100/test-cases/2146) |
| TC-REL-RESP-UI-007 | AC-08 | FAIL | [2238](http://tcm.lab/test-cases/2238) | [2147](http://localhost:18100/test-cases/2147) |
| TC-REL-RESP-UI-008 | AC-09 | PASS | [2239](http://tcm.lab/test-cases/2239) | [2148](http://localhost:18100/test-cases/2148) |
| TC-REL-RESP-UI-009 | AC-10 | PASS | [2240](http://tcm.lab/test-cases/2240) | [2149](http://localhost:18100/test-cases/2149) |
| TC-REL-RESP-UI-010 | AC-07 | PASS | [2241](http://tcm.lab/test-cases/2241) | [2150](http://localhost:18100/test-cases/2150) |

[Read-back production](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-production-final-verification.json), [read-back local](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/relocation-responsive-local-final-verification.json).

