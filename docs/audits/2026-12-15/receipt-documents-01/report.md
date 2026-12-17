# Документи отримання — остаточний звіт

Дата: 2026-12-15, Europe/Kyiv. ERP: **dev**, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

**Статус роботи агента: частково виконано.** Доступні API/UI-перевірки, документація, cleanup і синхронізація обох TCM завершені. Перевірка збереження історичного файла та звіряння зовнішнього макету заблоковані.

**Уточнена класифікація від 2026-12-16:** 18 PASS, 0 FAIL, 1 BLOCKED серед 19 останніх результатів кейсів. Користувач підтвердив: dev оновлюється копією бази без перенесення файлів. `TC-REL-DOCS-UI-010` заблоковано середовищем; це не дефект продукту й не PASS міграції. Сирий технічний TestNG FAIL збережено в історії. [Підстава й перевірена корекція TCM](../../2026-12-16/receipt-documents-environment-classification-01/report.md). Чинних продуктових дефектів у перевіреній частині не підтверджено; повне проходження фічі не оголошується.

## Останні явні домовленості

- [Вимога REQ-REL-DOCS](../../../REQ-REL-DOCS.md): 5 файлів, сумарно 50 МБ, PDF/JPG/PNG/XLSX, редагування та документи журналу.
- Користувач прийняв **«Разом: X МБ з 50 МБ»**: [погодження лічильника](counter-accepted.md). TC-REL-DOCS-UI-001 повторно виконано — PASS.
- Користувач прийняв **PDF у новій вкладці, XLSX — завантаження без нової вкладки**: [погодження XLSX](xlsx-accepted.md). TC-REL-DOCS-UI-008 повторно виконано — PASS; точні назва і байти XLSX перевірені.
- Історичні FAIL за попередніми очікуваннями залишені в окремих прогонах. Очікування змінено за явними домовленостями користувача.

## Виконання

Останній результат кожного кейсу взятий із його фактичного виконання нижче; нового вигаданого зведеного прогону не створювали. Таблиця зберігає сирі TestNG counts. Для UI-010 поточна TCM-класифікація — BLOCKED через підтверджену особливість оновлення dev.

| Виконання | PASS / FAIL / SKIP | Примітка |
|---|---|---|
| [dev-01](receipt-documents-dev-01-evidence.md) | 12 / 7 / 0 | Початковий контракт; помилки порядку файлів, прямого URL редактора й очікування async popup виправлено в тестах |
| [corrected-02](receipt-documents-corrected-02-evidence.md) | 4 / 2 / 0 | Точне порівняння файлів за назвою/ID; залишкові test errors editor/popup виправлено |
| [final-03](receipt-documents-final-03-evidence.md) | 4 / 1 / 0 | Race 50 МБ, UI overflow, редагування, PDF-popup пройшли; історичні дані недоступні |
| [popup-04](receipt-documents-popup-04-evidence.md) | 0 / 1 / 0 | Розширена перевірка XLSX за початковим очікуванням нової вкладки; згодом поведінку download явно прийнято |
| [counter-05](receipt-documents-counter-05-evidence.md) | 1 / 0 / 0 | Погоджений лічильник |
| [xlsx-06](receipt-documents-xlsx-06-evidence.md) | 1 / 0 / 0 | Погоджені PDF/XLSX, точні окремі файли та ZIP |
| [Суміжна регресія](receipt-documents-expense-regression-02-evidence.md) | 1 / 0 / 0 | TC-EXP-UI-003: create/edit/delete, спільна скрепка, точний PNG, залишки; первинний застарілий locator збережено окремим FAIL |

Остаточний [framework-09](receipt-documents-framework-09.md): **193 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` — PASS. Нові runnable API/UI класи включено у regression, relocations/UI та підтримуваний `receipt-documents` suite. Повна ERP-регресія не запускалася; суміжний scope — списання витрат і перевірки незмінності кількостей/сусідніх отримань у сценаріях фічі.

Конфігураційних збоїв у завершених ERP-прогонах немає. Компіляційні помилки підготовки не зараховано до продукту. Через паралельні зміни в робочому дереві використовувався ізольований знімок тестового коду; для пізніх змін додатково перевірено наявність актуальних assert у bytecode: [джерела й хеші](final-code-snapshot.md). PASS final-03 для попапу стосується PDF; розширений XLSX перевірено окремо в popup-04/xlsx-06.

## Покриття критеріїв

| AC | Результат | Фактичне покриття |
|---|---|---|
| 01 | PASS | API-001, UI-002/003/006: одночасний і повторний вибір, drop, усі чотири формати; GET та точні байти |
| 02 | PASS | API-002/004, UI-002/003: рівно 5, шостий відхилено, перші вільні місця, повідомлення й disabled кнопка/drop |
| 03 | PASS | UI-001/002: усі ×, tooltip і обрізання довгої назви, checkbox у рядку заголовка |
| 04 | PASS | API-003/005/009, UI-001/005: рівно 50 МіБ одним файлом, +1 байт відхилено; 30+21, червоні counter/overflow badge, блокування та відновлення submit |
| 05 | PASS | UI-004: TXT не додано, точне повідомлення; валідний PDF із того самого вибору залишився |
| 06 | PASS | API-002/003/004/005/007/009: серверні 5/50, збережені файли/видалення, атомарність відмов; конкурентні конфліктні та сумісні правки |
| 07 | PASS | API-001, UI-007/008: порожній стан, tooltip, single download, кількість/попап/subtitle, PDF tab, XLSX download за домовленістю, точні файли й ZIP |
| 08 | ЧАСТКОВО / ЗАБЛОКОВАНО | Старий запис і назва видимі в журналі; усі 20 незмінених історичних файлів повернули 404. API-008 перевіряє лише сумісність нового запиту `file`, не доводить історичну міграцію |
| 09 | PASS | API-004/005/006, UI-009: реальна дія Редагувати з журналу, add/remove, повторний GET/відкриття, sibling і кількості незмінні; чужі file ID/scope та anonymous відхилені |

Основний перевірений flow — отримання ресурсів. Окремі форми обладнання/повернення екіпажу не виконувалися; загальний компонент прочитано у Forgejo. Піксельну відповідність макету, всі адаптивні ширини й усі історичні документи не перевірено.

### AC → TC → метод → останній результат і доказ

Префікс кейсів — `TC-REL-DOCS-`; методи у [API](../../../../src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java) та [UI](../../../../src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java).

| AC | TC | Метод | Результат / доказ |
|---|---|---|---|
| AC-01 | API-001 | `fiveFilesRoundTrip` | [PASS](receipt-documents-corrected-02-evidence.md) |
| AC-06 | API-002 | `sixFilesRejectedAtomically` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-06 | API-003 | `sizeBoundaryAndNoPerFileLimit` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-09 | API-004 | `editRespectsCountAndRemovals` | [PASS](receipt-documents-corrected-02-evidence.md) |
| AC-06 | API-005 | `editRespectsStoredBytes` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-09 | API-006 | `fileIdsAndScopeAreIsolated` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-06 | API-007 | `concurrentEditsPreserveLimit` | [PASS](receipt-documents-corrected-02-evidence.md) |
| AC-08 | API-008 | `legacyMultipartStillDownloads` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-03 | UI-001 | `formLayoutAndLongName` | [PASS](receipt-documents-counter-05-evidence.md) |
| AC-02 | UI-002 | `sequentialSelectionsAndRemoval` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-02 | UI-003 | `dropStopsAtFive` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-05 | UI-004 | `unsupportedFormatIsRejected` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-04 | UI-005 | `overflowBlocksUntilRemoved` | [PASS](receipt-documents-final-03-evidence.md) |
| AC-01 | UI-006 | `uiCreatePersistsSupportedFormats` | [PASS](receipt-documents-corrected-02-evidence.md) |
| AC-07 | UI-007 | `singleDownloadAndEmptyState` | [PASS](receipt-documents-dev-01-evidence.md) |
| AC-07 | UI-008 | `popupOpensAndDownloadsAll` | [PASS](receipt-documents-xlsx-06-evidence.md) |
| AC-09 | UI-009 | `uiEditAddsAndRemoves` | [PASS](receipt-documents-final-03-evidence.md) |
| AC-06 | API-009 | `concurrentEditsPreserveTotalBytes` | [PASS](receipt-documents-final-03-evidence.md) |
| AC-08 | UI-010 | `actualPreMigrationReceiptDownloads` | [BLOCKED](../../2026-12-16/receipt-documents-environment-classification-01/report.md) — сирий [TestNG FAIL](receipt-documents-final-03-evidence.md) |

## Історичні файли та умови продовження

Read-only SQL відібрав 20 отримань із одним файлом, активною локацією та `created_at`/`updated_at` до V251; `size_bytes IS NULL` підтверджує старий запис. Час встановлення V251 у БД: `2026-12-09 15:32:21.964459`.

Приклад: отримання **31993**, file **1507**, recipient **32**, назва **«Накладна.png»**. У первинному UI-прогоні назва видима. `GET /api/v1/relocations/31993/files/1507?storageId=32` повертає **404 «Файл не знайдено»**. Усі 20 відібраних файлів повернули 404: [повний список probes](receipt-documents-final-03-evidence.md).

Нові документи того самого dev-середовища завантажуються побайтно коректно. 2026-12-16 користувач пояснив причину відсутності старих файлів: під час оновлення dev копіюється база даних, файлові об’єкти не переносяться. Отримані 404 — відома особливість цього dev-набору даних, а не дефект продукту. Напряму файлове сховище не перевірялося; пояснення середовища отримано від користувача.

Для завершення AC-08 потрібне середовище чи фікстура з узгодженими базою та фізичними файлами до V251. На поточному dev передумова відсутня — BLOCKED. Новий ERP-прогін за незмінних умов не запускався. Історичні записи не створювалися штучно й не змінювалися.

[Макет](https://claude.ai/artifact/9ogLnMfn7qVtjtrn4zUAut#page-dcb81aee8d83): web tool не отримав вміст; браузер показав заголовок «Отримання: документи — UI» і «Увійдіть, щоб побачити дані цього артефакту». Для візуального звіряння потрібен доступ до вмісту Claude.

## Конкурентні дії й ізоляція

Два прогріті клієнти, barrier і підтверджений позитивний часовий overlap: (1) 4 + два append по одному не перевищили 5; (2) 30 МБ + два append по 11 не перевищили 50. Один конфліктний успіх, інший контрольовано відхилено; повторні GET перевірили файли й точні кількості. Правки різних отримань обидві успішні, контрольне отримання незмінне. Клієнтський overlap не доводить overlap транзакцій БД.

## Cleanup

[Усі 11 cleanup fixtures — PASS](cleanup-summary.md). Власні отримання видалені й відсутні на повторному GET, власні ресурси/локації архівовані з `active=false`; прибрано власні нульові stock rows. Контрольні локації та сусідні отримання перевірялися в тестах. Історичні отримання лише читалися. Глобальний orphan sweep вимкнений; сторонні дані не очищалися.

## TCM

Project 1. MCP налаштовані на старі `tcm.lab`/`localhost:8100`, тому використано AI API фактичних погоджених адрес. ERP у кожному прогоні — **dev**, незалежно від середовища TCM. Після запису повторно перевірено REQ, 9 AC, 19 TC, automation links та останні результати: [фінальний readback з уточненням середовища](../../2026-12-16/receipt-documents-environment-classification-01/tcm-final-readback.md).

| TCM | Вимога й 19 кейсів | Суміжна вимога й TC-EXP-UI-003 |
|---|---|---|
| Production | [REQ-REL-DOCS](http://tcm.local/projects/1?feature=228) | [REQ-WMS-EXPENSE](http://tcm.local/projects/1?feature=229) |
| Stage | [REQ-REL-DOCS](http://localhost:18100/projects/1?feature=159) | [REQ-WMS-EXPENSE](http://localhost:18100/projects/1?feature=141) |

Оновлення суміжних записів спочатку відхилила автоматична перевірка дозволів як розширення scope. Після окремого явного погодження користувача оновлення виконано й перевірено; блокування дозволами більше немає.

| Фактичний прогін | Production | Stage |
|---|---|---|
| receipt-documents-dev-01 | [633](http://tcm.local/test-runs/633) | [311](http://localhost:18100/test-runs/311) |
| receipt-documents-corrected-02 | [634](http://tcm.local/test-runs/634) | [312](http://localhost:18100/test-runs/312) |
| receipt-documents-final-03 | [635](http://tcm.local/test-runs/635) | [313](http://localhost:18100/test-runs/313) |
| receipt-documents-popup-04 | [636](http://tcm.local/test-runs/636) | [314](http://localhost:18100/test-runs/314) |
| receipt-documents-counter-05 | [637](http://tcm.local/test-runs/637) | [315](http://localhost:18100/test-runs/315) |
| receipt-documents-xlsx-06 | [638](http://tcm.local/test-runs/638) | [316](http://localhost:18100/test-runs/316) |
| receipt-documents-expense-regression-01 | [630](http://tcm.local/test-runs/630) | [308](http://localhost:18100/test-runs/308) |
| receipt-documents-expense-regression-02 | [631](http://tcm.local/test-runs/631) | [309](http://localhost:18100/test-runs/309) |

## Актуальність продуктового коду

| Репозиторій / Forgejo URL | Робоча гілка / HEAD | Отриманий і прочитаний develop | Результат |
|---|---|---|---|
| `https://forgejo.faita.army/CandyShop/candyshop-backend.git` | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d` | Fetch успішний; дерево брудне, checkout/merge не робили; git show/grep отриманого ref |
| `https://forgejo.faita.army/CandyShop/candyshop-frontend.git` | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681` | Fetch успішний; дерево брудне, checkout/merge не робили; git show/grep отриманого ref |

Local develop не мають комітів поза отриманими Forgejo develop; відстають на 464/571 коміт відповідно. Початковий sandbox fetch не міг записати FETCH_HEAD; дозволений повтор завершився успішно. Для діагностики історичного storage додатково прочитано backend до CPMA-1269: `445295690786fd5e915cfbc57887417a0454df4d`. Рівність розгорнутої ERP отриманим SHA не припускається. Продуктовий код не редагувався.

## Запуск і тестові активи

- [API-тести](../../../../src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java).
- [Fixture](../../../../src/main/java/com/erp/fixtures/ReceiptDocumentsFixture.java), [Page Object](../../../../src/main/java/com/erp/pages/ReceiptDocumentsPage.java).
- [Підтримуваний suite](../../../../src/test/resources/suites/receipt-documents.xml), [runner](../../../../scripts/run_receipt_documents_dev.ps1), [TCM sync](../../../../scripts/sync_tcm_receipt_documents.py), [збір доказів](../../../../scripts/collect_receipt_documents.py).

`powershell -File scripts/run_receipt_documents_dev.ps1` запускає підтримуваний suite на dev із власними даними; TCM/Sheets auto-publication і глобальний sweep вимкнені, публікація виконана окремо з перевіркою endpoint/readback. Для зафіксованих виконань використано ізольований snapshot; для вибіркових повторів — підтримуваний `-Dtest`, без одноразових suite XML.
