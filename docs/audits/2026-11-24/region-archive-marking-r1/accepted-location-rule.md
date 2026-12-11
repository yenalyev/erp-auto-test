# Погоджене правило оформлення архівних локацій

24.11.2026, Europe/Kyiv. Джерело: явне уточнення користувача «назва локації приглушена, але не перекреслена. Поруч відображається бейдж “Неактивна” замість “Архів” — цей кейс залишаємо як зафіксоване правило».

## Чинні очікування

- На вкладках «Локації» та «Учасники» архівна локація видима, назва приглушена без перекреслення, бейдж «Неактивна»; бейджа «Архів» немає.
- Активна та розархівована локація не приглушена, без перекреслення й статусних бейджів.
- Для архівного ресурсу залишаються перекреслена назва й бейдж «Архів».

Це погоджена зміна бізнес-контракту, не виправлення SUT. Попередній дефект локацій знято на підставі уточнення вимоги. Історичні прогони 455/456 та [попередній звіт](report.md) не переписуються.

Оновлено [REQ/AC і TC](../../../REQ-REGION-ARCHIVE-MARKING.md), [Page Object](../../../../src/main/java/com/erp/pages/RegionArchiveMarkingPage.java) та [автотести](../../../../src/test/java/com/erp/tests/ui/StorageRegionArchiveMarkingUiTest.java). TC-RAM-UI-001/002 та пов’язані AC-01/03/04 мають той самий ID. Під час ретесту колір перевіряється за обчисленим CSS кольором muted-токена теми, перекреслення — computed text-decoration, бейдж — за текстом. Фільтр/reset/reload та active controls збережені.

## Ретест

Підтримуваний suite `region-archive-marking` виконано на ERP dev (`https://dev.cukerochka.sbs`, API root `https://dev.cukerochka.sbs/server`), окремий run ID `region-archive-marking-dev-accepted-location-rule`. Фактичні TestNG та Allure: **8 PASS / 1 FAIL / 0 SKIP**, configuration failures=0; агреговано **4 PASS / 1 FAIL** за п’ятьма TC. [XML](region-archive-marking-dev-accepted-location-rule/testng-results.xml), [результати](region-archive-marking-dev-accepted-location-rule-results.md), [скріншоти, DOM/CSS і cleanup](region-archive-marking-dev-accepted-location-rule-evidence.md).

Трасування після погодження правила:

- **AC-01 — PASS:** TC-RAM-UI-001 → `archivedLocationsAreMarked`, TC-RAM-UI-002 → `archivedMembersAreMarked`. Підтверджено приглушення, відсутність перекреслення, бейдж «Неактивна» та відсутність «Архів» на обох вкладках, включно з пошуком/reset/reload.
- **AC-02 — FAIL:** TC-RAM-UI-003 → `archivedResourcesAreMarked`. Архівний ресурс досі без перекреслення та бейджа «Архів»; початковий дефект ресурсів залишається чинним.
- **AC-03 — PASS:** активні контролі TC-001/002/003 та TC-RAM-UI-004 → `restorationKeepsMembershipAndActiveAppearance`: 3 PASS (locations/members/resources), точний склад незмінний, після unarchive активні локації не приглушені, без статусних бейджів та перекреслення.
- **AC-04 — частково PASS, дефект ресурсів:** TC-001/002 — правильне оформлення у всіх чотирьох фазах; TC-003 — оформлення ресурсів порушене у всіх фазах. Фільтри, reset і повторне завантаження виконані реальними UI-діями.
- **AC-05 — PASS:** TC-RAM-UI-005 → `archivedRowsRemainRemovable`: 3 PASS, вилучено тільки обраний зв’язок, control незмінний.

Framework `region-archive-marking-framework-accepted-location-rule`: **157 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`; [XML](framework-accepted-location-rule/testng-results.xml). Змінені Page Object і тест скомпільовані Java 21 з `--release 21 -parameters -encoding UTF-8 -proc:none` та classpath попередньої успішної Maven-компіляції. Частина назв Allure-кроків залишила шаблони параметрів; доказові attachments містять фактичні значення, фази та CSS/DOM. Python sync-скрипт пройшов перевірку синтаксису.

Cleanup: **9/9 PASS**. Для власних регіонів повторний GET=404; для створених локацій і ресурсів — active=false. Сторонні дані не видалялися; масовий sweep вимкнений. Production ERP не використовується. Межі ролей, viewport і регресії з [історичного звіту](report.md) збережені.

## Синхронізація контракту та історії

Stage: [REQ/AC і кейси](http://localhost:18100/projects/1?feature=198), [перевірені поля](stage-contract-readback.md). Production: [REQ/AC і кейси](http://tcm.local/projects/1?feature=200), [перевірені поля](prod-contract-readback.md). У кожному TCM — п’ять чинних AC, п’ять ACTIVE автоматизованих кейсів зі збереженими TC-RAM-UI-001–005; правила локацій та ресурсів відокремлені.

Попереднє DNS-блокування production TCM знято. Збережену історію імпортовано без зміни фактичних статусів: перший прогін [stage 455](http://localhost:18100/test-runs/455) / [production 362](http://tcm.local/test-runs/362), ретест початкового контракту [stage 456](http://localhost:18100/test-runs/456) / [production 363](http://tcm.local/test-runs/363). [Readback першого production-прогону](region-archive-marking-dev-r1-prod-run-verified.md), [другого](region-archive-marking-dev-r2-prod-run-verified.md). Тепер ці історичні FAIL не оцінюють нове погоджене правило.

Новий прогін за погодженим правилом: [stage 457](http://localhost:18100/test-runs/457) / [production 364](http://tcm.local/test-runs/364), в обох **4 PASS / 1 FAIL** за TC, environment=dev. Перевірено run items, відсутність unmatched/outOfScope та executionStatus усіх п’яти кейсів: TC-001/002/004/005 — PASS, TC-003 — FAIL. [Stage readback](region-archive-marking-dev-accepted-location-rule-stage-run-verified.md), [production readback](region-archive-marking-dev-accepted-location-rule-prod-run-verified.md).

**Робота агента завершена:** правило, автотести, ретест, framework, cleanup та обидва TCM синхронізовані. **Стан продукту:** залишився один дефект оформлення ресурсів. Продуктовий код не змінювався.
