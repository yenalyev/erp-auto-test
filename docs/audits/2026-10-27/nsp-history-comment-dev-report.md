# Історія операцій — «Використано» — коментар несерійного виробу

Це історичний початковий прогін. Актуальний прогін після переходу на ADMIN і динамічні локації: [оновлений звіт і повний скріншот](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-dev-report.md).

27.10.2026, Europe/Kyiv. ERP **dev**: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Прогін `nsp-history-comment-dev-20261027-02` завершено о 13:25:10.

## Результат

**5 PASS / 0 FAIL / 0 SKIP**, configuration failures: **0**. Framework: **112 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`.

На dev поле «Опис операції» відповідного несерійного виробництва правильно відображається в колонці «Коментар» рядків «Використано». У покритих сценаріях продуктових дефектів не виявлено.

## Перевірені сценарії

- `TC-NSP-HIST-CMT-API-001` — IN_PROGRESS: точні описи для двох використаних ресурсів і сусідньої операції; OWNER_1 та ADMIN бачать однакові власні рядки; стороння локація їх не містить. Списання 4 і 6, сусідня операція 1; залишки 25 і 24 після надходження по 30.
- `TC-NSP-HIST-CMT-API-002` — ті самі перевірки для DONE. Опис повторно прочитано з виробництва та історії.
- `TC-NSP-HIST-CMT-API-003` — PUT зі snapshot GET зі зміненим, потім порожнім описом. Коментар оновлюється й очищується; кількість рядків, залишки, ресурс, дата, локації, надходження та сусідня операція незмінні.
- `TC-NSP-HIST-CMT-UI-001` — OWNER_1 відкриває історію, повторно відкриває її та натискає картку «Використано». Точний текст перевіряється в клітинці «Коментар» кожного ресурсу, окремо від опису сусідньої операції.
- `TC-NSP-HIST-CMT-UI-002` — ADMIN: DONE з порожнім описом, потім snapshot PUT зі зміненим описом і повторне відкриття UI. Порожній опис не замінюється назвою виробу; `<b>текст</b>` та `&` показуються як текст.

## Автотести та запуск

- [API-тести](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/non_series_production/NonSeriesHistoryCommentApiTest.java).
- [UI-тести](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/NonSeriesHistoryCommentUiTest.java).
- [Ізольована fixture та cleanup](C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/NonSeriesHistoryCommentFixture.java).
- [Контракт і покриття AC-20](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/REQ-OPER-HIST-NSP-COMMENT.md).
- [Підтримуваний suite](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/resources/suites/operation-history-non-series-comment.xml). Класи включено також до `regression`, `non-series-production`, UI-клас — до `ui`.

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_nsp_history_comment_dev.ps1 -RunId nsp-history-comment-dev-20261027-02
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_nsp_history_comment_dev.ps1 -Suite framework -RunId nsp-history-comment-framework-20261027-01
```

Використано реальні API та Chrome headless, чинні рольові сесії. JDBC/SSH, публікацію suite listeners і глобальний orphan sweep вимкнено. Результати TCM імпортовано окремо після перевірки фактичного виконання.

Перша спроба `...-01` не виконала тести через помилковий імпорт AssertJ у нових класах. Імпорт виправлено; наведені вище результати отримано після виправлення. Цю технічну спробу не опубліковано як ERP-прогін.

## Cleanup і докази

Усі **5 `cleanupCommentData` PASS**. Власні 10 несерійних записів та 10 надходжень видалено; GET видалених виробництв повернув 404, залишки власних 10 ресурсів дорівнюють нулю; ресурси деактивовано з перевіркою в архіві. Cleanup виконувався після кожного методу; загальне очищення сторонніх даних не запускалося.

- [TestNG XML фічі](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-testng.xml).
- [Фактичні результати, час виконання та cleanup](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-results.json).
- [TestNG XML framework](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-framework-20261027-01-testng.xml).
- [UI після фільтра «Використано»](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-evidence/25e2386e-7c7a-422d-b491-45d82975c68e-attachment.png).
- [UI з порожнім описом](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-evidence/248a4027-b66d-4312-aa42-17d3796ac3b4-attachment.png).
- [UI після зміни опису DONE](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-evidence/e2d1a11b-79e0-44a7-a276-4a1f1e3009ce-attachment.png).

У каталозі `nsp-history-comment-dev-20261027-02-evidence` збережено 7 UI-скріншотів, Allure results, lifecycle containers, очищені від секретів HTTP-транскрипти, створені ID та окремі підтвердження cleanup. На viewport 1280 частина правої колонки на скріншотах обрізана горизонтальним контейнером; точний повний текст перевірено в клітинках DOM та підтверджено API-відповідями.

## TCM — вимога, кейси та результати

Оновлено наявну `REQ-OPER-HIST` (feature 37), додано `AC-20` і п'ять ACTIVE автоматизованих кейсів із стабільними API/UI IDs, class#method та посиланням на контракт. До й після змін об'єкти прочитано; після прогону звірено статуси, прив'язки й automation=true. Історичні прогони збережено; `remoteRunId=nsp-history-comment-dev-20261027-02` спільний для цього виконання.

Production TCM:

- [Вимога й AC-20](http://tcm.lab/projects/1?feature=37), AC DB ID 895.
- Кейси: [API-001](http://tcm.lab/test-cases/2189), [API-002](http://tcm.lab/test-cases/2190), [API-003](http://tcm.lab/test-cases/2191), [UI-001](http://tcm.lab/test-cases/2192), [UI-002](http://tcm.lab/test-cases/2193).
- [Прогін 179](http://tcm.lab/test-runs/179): COMPLETED, environment=dev, **5 PASS**, matched=5, unmatched=0, outOfScope=0.
- [Readback вимоги й кейсів](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-tcm-prod-readback.json), [readback прогону](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-tcm-prod-run.json).

Local TCM:

- [Вимога й AC-20](http://localhost:18100/projects/1?feature=37), AC DB ID 855.
- Кейси: [API-001](http://localhost:18100/test-cases/2098), [API-002](http://localhost:18100/test-cases/2099), [API-003](http://localhost:18100/test-cases/2100), [UI-001](http://localhost:18100/test-cases/2101), [UI-002](http://localhost:18100/test-cases/2102).
- [Прогін 240](http://localhost:18100/test-runs/240): COMPLETED, environment=dev, **5 PASS**, matched=5, unmatched=0, outOfScope=0.
- [Readback вимоги й кейсів](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-tcm-local-readback.json), [readback прогону](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dev-20261027-02-tcm-local-run.json).

Production змінено через `tcm-ai-prod`, фактичний endpoint `http://tcm.lab`; local — через API `http://localhost:18100`. MCP `tcm-ai` налаштований на інший порт, тому для local записів його не використано. Local AI import повертав 405; перший fallback import — 500. Після завантаження підтримуваного AC suite fallback import з тим самим remoteRunId успішний; фінальний запис повторно перевірено. Несинхронізованих записів цього прогону немає.

## Межі висновку

Покрито вимогу відображення опису та зазначену суміжну регресію. Не виконувались production ERP, повна ERP-регресія, повна RBAC-матриця, UI-створення виробництва та Excel — вони не є предметом цієї зміни. Початкова гіпотеза про відсутній comment у локальному backend-коді на dev не підтвердилася: розгорнута версія повертає потрібні значення.
