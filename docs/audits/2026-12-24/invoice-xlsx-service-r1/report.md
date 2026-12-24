# XLSX накладна — керівник служби, 24.12.2026

Статус роботи: частково виконано, виконання ERP-сценарію заблоковане середовищем. Стан продукту не визначено.

## Контракт і покриття

Погоджено користувачем: одного імпортованого XLSX достатньо для збереження накладної без фото/PDF; інші дозволені формати залишаються дозволеними.

AC-06 → TC-REL-IP-UI-006 → `InvoiceImportUiTest#serviceHeadSavesReceiptWithOnlyImportedXlsx`: штатний Керівник локації лише на власній SERVICE; імпорт справжнього XLSX через UI, apply, submit, повторне читання накладної, download під тим самим керівником, точне порівняння байтів, перевірка кількості та незмінності контрольної локації й сусіднього ресурсу. Фактичний результат: SKIP, сценарій не почався. Права, збереження, оригінал і stock не перевірені. Наявні сценарії імпорту й документів не запускалися через той самий блокер.

Цей сценарій не додає конкурентного редагування вкладень; відповідна матриця належить REQ-REL-DOCS. Штатне створення отримання не змінює контракту конкурентних операцій із залишками.

## Виконання

ERP endpoint конфігурації: `https://dev.cukerochka.sbs`, backend `/server`. До UI dev не дійшли.

Компіляція main і test Java успішна в offline Maven. Звичайний Maven спочатку заблокувався на записі metadata в read-only `C:\Users\gigam\.m2`; offline режим усунув цю перешкоду.

Feature TestNG: **0 PASS, 0 FAIL, 1 SKIP**, 2 configuration failures (`baseTestClassSetup`, залежний `testSetup`). Chromium build v1155 відсутній; Playwright не зміг завантажити його: DNS ENOTFOUND для cdn.playwright.dev та playwright.download.prss.microsoft.com. Перший setup повідомляє, що PlaywrightSessionProvider не ініціалізований. Це інфраструктурний блокер, не доказ дефекту XLSX.

Доказ: [feature-testng.xml](feature-testng.xml). `cleanupImport` PASS без створення fixture: сценарій не почався, створених цим сценарієм ERP ID немає; перевірка cleanup після реального створення ще не виконана.

Клас уже зареєстрований у `invoice-import.xml` та `regression.xml`; новий метод успадковує реєстрацію. Перевірка framework описана у framework-results.md після завершення прогону.

## Код SUT

Fetch обох Forgejo remote заблоковано: `.git/FETCH_HEAD: Permission denied`. Обидва checkout мають сторонні локальні зміни, не змінювалися. Свіжість коду й відповідність розгорнутому dev не підтверджено.

| Репозиторій | Forgejo URL | Гілка checkout | HEAD | Наявний cached develop |
|---|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka | 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 95fb2fcbca2021196264ed01b66856eb5e4164b7 |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka | 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | c0ee33e929ac0385cb48109cd6d6710a5dd30923 |

Прочитано frontend cached `forgejo/develop`, `useRelocationCreateInput.ts#applyInvoiceImport`: реквізити й рядки переносяться, але ця функція не додає файл у documents. Це лише підказка для наступного runtime дослідження, не підтверджений дефект dev. Backend бізнес-код не читався.

## TCM

Production `http://tcm.local`: GET feature заблоковано DNS getaddrinfo failed. Stage `http://localhost:18100`: GET feature заблоковано WinError 10060. Жодні вимоги, кейси або результати на цих endpoint не змінено; вигаданий прогін не публікувався. Докази: production-sync.md, stage-sync.md. Підготовлено вузький повторюваний script `scripts/sync_tcm_invoice_xlsx_service.py`, який читає записи до змін і перевіряє їх після; фактичні результати слід публікувати лише після відновлення доступу.

Для продовження потрібні доступний Chromium для Playwright, мережевий доступ до dev і обох TCM. Повторити feature-сценарій, суміжну регресію та readback синхронізації; продуктовий код у цій роботі не змінено.
