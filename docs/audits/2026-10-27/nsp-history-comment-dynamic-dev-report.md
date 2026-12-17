# Коментар несерійного виробу — динамічні локації

27.10.2026, Europe/Kyiv. ERP dev: `https://dev.cukerochka.sbs`, backend `/server`. Прогін `nsp-history-comment-dynamic-dev-20261027-01` завершено о 14:18:04.

## Результат

**5 PASS / 0 FAIL / 0 SKIP**, configuration failures: **0**. Framework після змін: **112 PASS**, зокрема `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`.

Опис несерійної операції правильно показується в «Коментар» для IN_PROGRESS і DONE; зміна та очищення опису, повторне відкриття й UI-фільтр «Використано» працюють. Кількість списання та сусідні записи не змінюються. Продуктових дефектів у перевірених сценаріях не виявлено.

## Зміна підготовки даних

Відповідно до уточнення користувача прибрано OWNER_1 та configured owner-storage IDs із fixture і API/UI класів цього набору. Усі дії виконує ADMIN. Кожний метод створює дві власні незалежні root-локації LOCATION з `RELOCATIONS`, `PRODUCE`, `INTERNAL`, `FULL_ACCESS`, без існуючого parent. На першій створюються власні ресурси, надходження, основне й сусіднє несерійне виробництво; друга перевіряє ізоляцію історії.

Ресурси, виробництва, історія, залишки та UI workspace використовують ID створених локацій. `NonSeriesProductionFixture` отримала overloads із явною роллю для GET виробництва та залишку; цей набір викликає їх як ADMIN. UI viewport 1920×1080 показує всю колонку «Коментар».

- [Fixture динамічних локацій і cleanup](C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/NonSeriesHistoryCommentFixture.java).
- [API-тести](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/non_series_production/NonSeriesHistoryCommentApiTest.java).
- [UI-тести](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/NonSeriesHistoryCommentUiTest.java).
- [Уточнений контракт і п'ять стабільних TC IDs](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/REQ-OPER-HIST-NSP-COMMENT.md).

Suite `operation-history-non-series-comment`; класи також залишаються в `regression`, domain/UI suites. Реальні API та Chrome headless; JDBC/SSH і загальний sweep вимкнено. Повна ERP-регресія та production ERP не запускалися.

## Cleanup

Усі **5 `cleanupCommentData` PASS**. Видалено 10 власних виробництв і 10 надходжень, прибрано власні залишки, деактивовано 10 ресурсів та 10 створених локацій. Кожну локацію повторно прочитано з `active=false`.

Створені та архівовані ID локацій: **5370, 5371, 5372, 5373, 5374, 5375, 5380, 5381, 5382, 5383**. У UI-сценарії на скріншоті вибрана нова локація **5380**.

- [Ідентифікатори локацій і підтвердження cleanup](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-locations-cleanup.json).
- [Фактичні результати й cleanup](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-dev-20261027-01-results.json).
- [TestNG фічі](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-dev-20261027-01-testng.xml), [TestNG framework](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-framework-testng.xml).

## TCM

Оновлено передумови, дані й кроки існуючих п'яти кейсів `REQ-OPER-HIST / AC-20` для ADMIN та динамічних локацій. TC IDs, AC, automation=true та API/UI links збережено; дублікати кейсів не створювалися. Після запису повторно прочитано й звірено поля кейсів та результати.

- Production TCM: [вимога й кейси](http://tcm.lab/projects/1?feature=37), [прогін 196](http://tcm.lab/test-runs/196) — COMPLETED, environment=dev, **5 PASS**, matched=5, unmatched=0, outOfScope=0. [Readback вимоги й кейсів](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-tcm-prod-readback.json), [readback прогону](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-dev-20261027-01-tcm-prod-run.json).
- Local TCM: [вимога й кейси](http://localhost:18100/projects/1?feature=37), [прогін 257](http://localhost:18100/test-runs/257) — COMPLETED, environment=dev, **5 PASS**, matched=5, unmatched=0, outOfScope=0. [Readback вимоги й кейсів](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-tcm-local-readback.json), [readback прогону](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-dev-20261027-01-tcm-local-run.json).

Production записано через `tcm-ai-prod` на `http://tcm.lab`; local — через API `http://localhost:18100`. Спільний `remoteRunId=nsp-history-comment-dynamic-dev-20261027-01` відноситься саме до нового виконання. Несинхронізованих записів немає.

Попередній широкий UI-знімок отримано до зміни підготовки даних: окремий фактичний UI-прогін мав 1 PASS і успішний cleanup ([prod 194](http://tcm.lab/test-runs/194), [local 253](http://localhost:18100/test-runs/253)). Початковий повний прогін ([prod 179](http://tcm.lab/test-runs/179), [local 240](http://localhost:18100/test-runs/240)) також збережено як історію. Наведений нижче новий знімок належить до динамічного прогону 196/257.

## Скріншот

ADMIN, нова локація `nsp-hist-comment-main--loc_1793103428289_T1` (5380), операції «Використано». Праворуч повністю видно опис основної та окремий опис сусідньої операції.

![Опис несерійної операції у колонці Коментар на динамічній локації](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/nsp-history-comment-dynamic-visible.png)
