# Злиття всіх поточних змін автотестів у master

Дата: 11.12.2026, Europe/Kyiv. Репозиторій: `yenalyev/erp-auto-test`.

## Склад

Ізольована гілка `codex/all-pending-tests-20261211` створена від актуального `origin/master` `fae31ed3a09564f8445624a698c06e828a398eb8`. Зміни вихідного checkout на базі `4bbf3d5c0c11fab0fb5d347fb7c4d75117ea7398` зафіксовані окремим snapshot `54724413ae72bebf272193af92f98c1e64f8c945` через тимчасовий Git index. Вихідний checkout, його гілка й index збережені.

У snapshot відібрано 8722 шляхи коду, ресурсів, suite, скриптів, вимог і Markdown-звітів. Частина вже була у master. Перед додаванням цього звіту фактична різниця з master — 8648 файлів, 26,8 MiB; з них 8443 історичні Markdown-файли аудиту. Основні домени: отримання й накладні, документообіг, історія/сортування залишків, обладнання, виробничі зміни, виконання плану, техкарти, користувачі й MFA, CPMA-1272.

Локальні `.tmp`, IDE workspace та сирі JSON/XML/PNG/XLSX результати прогонів залишені у вихідному checkout; історичні Markdown-звіти зберігають посилання на ці локальні докази. Вони не є частиною release-коду. Перевірка відібраних файлів не знайшла відомих активних credentials із конфігурації або токенів за перевіреними шаблонами.

## Об’єднання

37 новіших комітів master збережено. Розв’язано 12 конфліктів. Збережені профільні defaults і fallback master, API `createNamed` та новий builder `testProfile`; нові overloads UserFixture реєструють створений ID до bootstrap. Очищення локацій зберігає перевірку власності, retry оновлення ієрархії та обробку 404 із повторним GET. Повторна архівація у TechMapMultiOutputFixture не дублюється. Усі додані класи suite збережені; дубль EquipmentUnitHistoryApiTest прибрано.

Усі suite XML успішно прочитані, повторних реєстрацій класів немає, конфліктних маркерів у Java немає. `git diff --cached --check` для коду, scripts, pom та навичок пройшов.

## Перевірки

- Компіляція 688 main і 510 test Java-файлів — PASS.
- Підтримуваний suite `framework`: **221 PASS / 0 FAIL / 0 SKIP**. Фактичний `testng-results.xml` перевірено; RegressionSuiteCompletenessTest — PASS. Результати: `target/release-framework`, лог `target/release-framework.log` у release worktree.
- Повтор CPMA-1272 на dev з об’єднаної збірки: **3 PASS / 0 FAIL / 0 SKIP**, configuration failures 0, cleanup PASS. Перевірено фактичний TestNG XML; результати `target/release-cpma`, 20 скріншотів ключових кроків у `target/release-cpma/evidence`.
- Повна ERP-регресія не входила до цього запиту на злиття; історичні PASS/FAIL інших фіч не переоцінювалися за результатами framework.

## Публікація

Ціль публікації — `master` через pull request з гілки `codex/all-pending-tests-20261211`. Перед публікацією перевірено 221 framework і 3 UI-тести. Остаточний SHA та факт злиття фіксуються у GitHub pull request.
