# Повторне виготовлення за день та автоматична партія

27.10.2026, Europe/Kyiv. ERP **dev**: https://dev.cukerochka.sbs, API `/server`.

## Результат

За актуальними виконаннями **8 нових автоматизованих сценаріїв PASS**: 5 API та 3 UI. Дефектів продукту за виконаними перевірками не підтверджено. Повну ERP-регресію не запускали.

- Основний suite: **4 PASS / 2 FAIL / 0 SKIP**, configuration failures 0. Два UI-тести передчасно читали асинхронну пропозицію номера.
- Після виправлення очікування повторено лише ці два UI-тести: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures 0.
- Додаткові конкурентні API-сценарії: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures 0; по 3 раунди.
- Framework: **129 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest` — PASS.

## Що перевірено

- Через UI послідовно збережено A/A → B/A → B/B → A/B за одну дату без ручного номера; нові записи отримали різні автоматичні партії. Окремо повторено зміни першої та другої груп.
- Повторні GET підтвердили партії, рецепти, дату, кількість; списання відповідало вибраним ресурсам, попередні записи й контрольна локація не змінювалися.
- API: різні рецепти в різних партіях; повторення сумісного рецепта; атомарна відмова конфліктного bulk; відмова запису на локацію без прав.
- Перегони різних рецептів з одним номером: у кожному з 3 раундів один POST отримав 200, другий 400; у партії лише рецепт переможця, списання один раз.
- Перегони сумісних рецептів: у кожному з 3 раундів обидва POST отримали 200, два різні записи, одна партія з кількістю 2 та точне подвійне списання без lost update.

[Докази шести конкурентних раундів](alternative-batches-concurrency-evidence.md).
Межа базової перевірки: підтверджено перекриття клієнтських HTTP-інтервалів; перекриття транзакцій БД та високе навантаження не вимірювалися. Конкурентний номер моделювався спільним `batchNumber` у двох реальних клієнтських payload. Подальший [додатковий прогін двох реальних UI-форм та інспектора](alternative-batches-ui-race-inspector-final-report.md) завершився 2 PASS; він доповнює ці базові результати.

## Автотести та скіл

- [ProductionAlternativeBatchApiTest](../../../src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java): TC-PROD-ALT-DAY-API-001…005.
- [ProductionAlternativeBatchUiTest](../../../src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java): TC-PROD-ALT-DAY-UI-001…003.
- [Ізольована fixture](../../../src/main/java/com/erp/fixtures/ProductionAlternativeBatchFixture.java).
- [Вимоги та кейси](../../REQ-MFG-002-03-alternative-batches.md).
- [Підтримуваний feature suite](../../../src/test/resources/suites/production-alternative-batches.xml); класи також у production/regression, UI — в ui.
- [test-feature/SKILL.md](../../../.agents/skills/test-feature/SKILL.md): додано обов’язкові перевірки перегонів за ризику порушення залишків, унікальних номерів, резервувань або конкурентного редагування. Barrier, перекриття HTTP, точні інваріанти, cleanup усіх успішних відповідей і межа доказів зазначені явно. Штатний `quick_validate.py`: **Skill is valid!**

## Cleanup

Успішні створення відстежувалися до assert; записи й тестові отримання видалено. Нульові складські рядки прибрано через `removed=true`; власні локації архівовано з повторним GET `active=false`; ресурси й користувачі деактивовано. Захищена остання виробнича зміна залишається на архівованій тестовій локації.

Початкова версія cleanup залишила нульові рядки й 12 активних ресурсів; [окреме відновлення cleanup](alternative-batches-attempt1-cleanup-recovery.md) підтвердило 0 рядків, 4 архівовані локації та 12 неактивних ресурсів. У наступних прогонах configuration failures 0. Історичні завершені операції API не очищалися фізично.

## TCM

REQ-MFG-002-03, AC-03 (повторні виготовлення) і AC-04 (перегони); AC-02 уточнено для явно введеної наявної партії. Усі 8 нових кейсів ACTIVE, automation=true, з посиланнями на код; останні статуси PASS у кожному TCM.

- Production: [вимоги та кейси](http://tcm.lab/projects/1?feature=118), [основний прогін 212](http://tcm.lab/test-runs/212), [UI-ретест 215](http://tcm.lab/test-runs/215), [перегони 216](http://tcm.lab/test-runs/216). [Перевірка read-back](alternative-batches-prod-verification.md).
- Local: [вимоги та кейси](http://localhost:18100/projects/1?feature=118), [основний прогін 273](http://localhost:18100/test-runs/273), [UI-ретест 276](http://localhost:18100/test-runs/276), [перегони 277](http://localhost:18100/test-runs/277). [Перевірка read-back](alternative-batches-local-verification.md).

Історію збережено без заміни прогонів. Початкові спроби 1/2 містили помилки тестової підготовки, зайвий критерій зміни номера до збереження та надто широкий перехоплювач POST; вони не доводять дефект продукту. Формат номера й момент появи нового номера до збереження не регламентовано вимогою. Local MCP налаштований на інший порт, тому local синхронізація виконана через погоджений `localhost:18100`; AI import 405 обійдено підтримуваним autotest API з перевіреним планом. Незавершеної синхронізації немає.

## Фактичні результати й докази

- [Основний suite](alternative-batches-dev-20261027-attempt3.md).
- [UI-ретест і скріншоти](alternative-batches-dev-20261027-retest.md).
- [Конкурентний прогін](alternative-batches-dev-20261027-race.md).
- [Framework та TestNG XML](alternative-batches-framework.md).
- Початкова історія: [спроба 1](alternative-batches-dev-20261027-attempt1.md), [спроба 2](alternative-batches-dev-20261027-attempt2.md).

## Додаткові UI-перевірки після базового прогону

Наступний [ретест після запланованого 400](alternative-batches-retry-after-400-final-report.md) — 1 PASS, framework 130 PASS: повторне відкриття з журналу пропонує нову автоматичну партію, відхилена альтернатива успішно зберігається з 200; є рівно два записи й точне списання лише успішних виготовлень. Окремі прогони production 224 / local 285.

[UI-перегони та інспектор партій](alternative-batches-ui-race-inspector-final-report.md): 2 PASS, framework 130 PASS; у production та local тепер 10 ACTIVE автоматизованих кейсів з останнім PASS. Дві форми отримали один автоматичний номер і надіслали запити з підтвердженим мережевим перекриттям: 200 + 400, рівно один запис і одноразове списання. Інспектор під ADMIN розділяє дві валідні партії та показує лише рецепт переможця після перегонів. Нові прогони: production 223, local 284. Наведені вище 8 кейсів і номери прогонів описують базовий етап; детальна збережена історія й нові докази — у додатковому звіті.
