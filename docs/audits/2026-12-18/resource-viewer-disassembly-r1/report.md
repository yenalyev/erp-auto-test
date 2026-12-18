# Відстеження ресурсів після розбору — dev, 18.12.2026

Робота агента: завершено основний погоджений сценарій і повний цикл автоматизації/TCM. Стан продукту в перевіреному обсязі: PASS, продуктових дефектів не виявлено. Фінальний прогін: **9 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0; cleanup обох класів — PASS. Framework: **193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest — PASS.

## Контракт і середовище

Користувач підтвердив: «Так, увесь ланцюг походження» — початковий виріб, його сировина за фактичними виробничими партіями й повторне використання складових у новому виробі. [REQ-RVW-DIS](../../../REQ-RVW-DIS.md) містить шість AC.

ERP dev: frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; endpoint звірено конфігурацією та фактичними запитами runner. Production ERP не тестувався. Наявні TCM REQ-RVW прочитано в обох середовищах; відмінності їхніх сторонніх reporting-boundary AC не переписувалися.

## Актуальність SUT

| SUT | Forgejo URL | Checkout: branch / HEAD | Отриманий і прочитаний forgejo/develop | Результат |
|---|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | fd207a5f7134a607eccdc8442c3c9552c9264094 | Fetch успішний; дерево має локальні зміни; develop відстає на 486, локальних комітів поза remote немає; checkout не змінювався |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 4b2dbcc4712361db80da59e513691b5a934f024f | Fetch успішний; дерево має локальні зміни; develop відстає на 587, локальних комітів поза remote немає; checkout не змінювався |

Читання через `git show forgejo/develop`: ResourceViewerDisassemblyTest, ResourceViewerController, ResourceRelocationViewerResponse, frontend relocationResourcesViewer.ts та ResourceRelocationViewPage.tsx. Жодних редагувань SUT не виконано.

## AC → TC → автотест → фактичний результат

Усі зазначені методи виконані у фінальному r3. [TestNG](r3/testng-results.xml), [результати](r3/results.md), [відповіді API, XLSX та скріншоти](r3/evidence.md).

| AC | TC | Метод | Результат і перевірений доказ |
|---|---|---|---|
| AC-01; AC-02 | TC-RVW-DIS-API-001 | recoveredPartsRemainTrackableAndIsolated | PASS: recovered=2 → ordinary=1 → recovered=2; точні ID, один рядок, usage=1, точні підсумки |
| AC-02 | TC-RVW-DIS-API-002 | unrelatedTargetDoesNotLeakRecoveredParts | PASS: сторонній target порожній, повтор правильного target=2; залишки та контрольна накладна незмінні |
| AC-03 | TC-RVW-DIS-API-003 | exportContainsRecoveredComponentAndExactAmount | PASS: прочитаний XLSX має одну точну накладну, part та кількість=2 |
| AC-04 | TC-RVW-DIS-API-004 | anonymousCannotReadRecoveredComponent | PASS: журнал та export — 401/403 для ANONYMOUS |
| AC-05 | TC-RVW-DIS-API-005 | rawMaterialsSurviveDisassemblyAndReuse | PASS: raw=4 для recovered; raw=2 для rebuilt; ordinary raw=2; replay recovered raw=4 |
| AC-05 | TC-RVW-DIS-API-006 | originalItemIsFoundThroughRecoveredAndReusedParts | PASS: whole=2/1; disassembledFrom=whole; parts=[part 2]/[part 1]; ordinary не має whole |
| AC-06 | TC-RVW-DIS-API-007 | ancestryTotalsStayExactAcrossPagesAndPaths | PASS: size=1, два різні точні relocationId, totalElements=2; raw sum=6 на обох сторінках; whole sum=3 |
| AC-03/04 | TC-RVW-DIS-UI-001 | searchAndDownloadRecoveredParts | PASS: системна роль tracker, UI вибір ресурсу/накладної, підсумок=2, UI download та вміст XLSX |
| AC-05 | TC-RVW-DIS-UI-002 | showOriginalItemAndRawAfterReuse | PASS: whole sum=3; два шляхи, дві позначки «З розбору», частини; XLSX має whole=2/1 і точні накладні; наступний UI пошук raw у rebuilt=2 |

API-клас: [ResourceViewerDisassemblyApiTest](../../../../src/test/java/com/erp/tests/functional/resource_viewer/ResourceViewerDisassemblyApiTest.java). UI-клас: [ResourceViewerDisassemblyUiTest](../../../../src/test/java/com/erp/tests/ui/ResourceViewerDisassemblyUiTest.java). Ізоляція даних і cleanup: [fixture](../../../../src/main/java/com/erp/fixtures/ResourceViewerDisassemblyFixture.java).

## Прогони й регресія

- r1: 5 фактичних PASS, 0 FAIL/SKIP методів; **два cleanup configuration FAIL**, отже suite не був успішним. Помилка тестового cleanup, не доказ дефекту відстеження. Збережено [результати](r1/results.md) та окремий TCM-прогін із явною поміткою cleanup FAIL.
- r2: 7 API PASS за фактичними Allure results; перезапуск інструментів перервав UI arrange. Фінального TestNG suite report немає; UI не виконувався, PASS йому не присвоєно. [Фактичні результати](r2/results.md).
- r3: фінальні **9 PASS / 0 FAIL / 0 SKIP**, **0 configuration failures**, cleanup API й UI PASS. [Результати](r3/results.md).
- [Framework final](framework/results.md): 193 PASS, включно з RegressionSuiteCompletenessTest. Обидва класи включені до `resource-viewer-disassembly`, `resource-viewer` і `regression`.

Близька регресія: звичайна партія того самого ресурсу, відсутність чужого предка, сторонній target, ізоляція кешу, пагінація, анонімний доступ, XLSX-контракт. Повні resource-viewer та ERP regression suites не запускалися.

## Cleanup

Фінальний r3 завершив власні накладні, обнулив залишки через чинний StorageFixture, архівував усі 8 власних локацій, 10 ресурсів і 8 карт; повторні GET локацій і ресурсів підтвердили active=false. Гранти відкликано, тестових користувачів деактивовано.

[Відновлення cleanup попередніх спроб](cleanup-recovery.md): усі точні власні накладні FINISHED; 16 локацій і 20 ресурсів неактивні, включно з перерваним UI arrange. Після прийняття накладних на вже архівованих локаціях залишки повторно обнулено, що зняло блокування деактивації ресурсу. Виробнича історія зберігається на ізольованих архівних локаціях. Сторонні ID не змінювалися.

Початкова помилка компіляції Playwright assert виправлена до прогону. Cleanup змінено на завершення власних накладних і архівацію; скасування спожитого виробничого ланцюга більше не використовується як cleanup. Assert бізнес-поведінки не послаблювалися.

## Конкурентність та межі доказу

Перевірювана фіча читає journal/sums/export, не змінює запасів і не генерує номерів; race-сценарій не потрібний. Виробництво й розбір — лише ізольований arrange. Незмінність залишків усіх власних ресурсів та контрольної накладної перевірена.

Шість AC перевірені для ланцюга з одним розбором і повторним використанням у новому виробі. **Не перевірені окремі варіанти:** кілька послідовних розборів, кілька виходів одного розбору та правило максимуму між ними, змішані джерела в одній партії, дробові округлення, цикли/гранична глибина, зміна техкарти після виробництва, fallback без виробничого факту, category-only grouping та автентифікована роль без права viewer. Ці результати не доводять повне покриття всіх варіантів простежування. Reporting-boundary звичайного режиму не перевірявся: сценарії застосовують погоджений пошук за накладними.

## TCM

В обох TCM синхронізовано REQ-RVW-DIS, 6 AC та 9 ACTIVE автоматизованих кейсів із стабільними API/UI automation IDs. Документацію звірено за SHA256; записи повторно прочитано.

- Production: [вимога та AC](http://tcm.local/features/243), фінальний [прогін 801](http://tcm.local/test-runs/801), історичний r1 [800](http://tcm.local/test-runs/800), перерваний r2 [802](http://tcm.local/test-runs/802); [sync readback](tcm-ai-prod-sync.md), [run readback](r3/tcm-ai-prod-run.md).
- Stage: фінальний [прогін 472](http://localhost:18100/test-runs/472), історичний r1 [473](http://localhost:18100/test-runs/473), перерваний r2 [474](http://localhost:18100/test-runs/474); [вимога та AC](http://localhost:18100/features/176), [sync readback](tcm-ai-sync.md), [run readback](r3/tcm-ai-run.md).

Окремі final-readback файли містять точні DB IDs і посилання кейсів для обох TCM; історію спроб збережено.

### Перевірені зв’язки кейсів

| Кейс | Production | Stage | Фінальний статус |
|---|---|---|---|
| TC-RVW-DIS-API-001 | [TC 3090](http://tcm.local/test-cases/3090) | [TC 2035](http://localhost:18100/test-cases/2035) | PASS |
| TC-RVW-DIS-API-002 | [TC 3091](http://tcm.local/test-cases/3091) | [TC 2036](http://localhost:18100/test-cases/2036) | PASS |
| TC-RVW-DIS-API-003 | [TC 3092](http://tcm.local/test-cases/3092) | [TC 2037](http://localhost:18100/test-cases/2037) | PASS |
| TC-RVW-DIS-API-004 | [TC 3093](http://tcm.local/test-cases/3093) | [TC 2038](http://localhost:18100/test-cases/2038) | PASS |
| TC-RVW-DIS-API-005 | [TC 3095](http://tcm.local/test-cases/3095) | [TC 2040](http://localhost:18100/test-cases/2040) | PASS |
| TC-RVW-DIS-API-006 | [TC 3096](http://tcm.local/test-cases/3096) | [TC 2041](http://localhost:18100/test-cases/2041) | PASS |
| TC-RVW-DIS-API-007 | [TC 3097](http://tcm.local/test-cases/3097) | [TC 2042](http://localhost:18100/test-cases/2042) | PASS |
| TC-RVW-DIS-UI-001 | [TC 3094](http://tcm.local/test-cases/3094) | [TC 2039](http://localhost:18100/test-cases/2039) | PASS |
| TC-RVW-DIS-UI-002 | [TC 3098](http://tcm.local/test-cases/3098) | [TC 2043](http://localhost:18100/test-cases/2043) | PASS |
