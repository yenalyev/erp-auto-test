# Історія запиту на інвентаризацію · CPMA-1251

ERP dev, 02.12.2026. Перевірено UI `https://dev.cukerochka.sbs` й API `https://dev.cukerochka.sbs/server`. Міграцію V240 виконано окремо на локальному PostgreSQL 17. ERP production не використовувався.

## Результат перевірки фічі

- **Історія на dev — 13 PASS / 1 FAIL / 0 SKIP** за останнім виконанням кожного кейса. [Повторний API/UI-прогін](inventory-history-r2-results.json) · [фінальний ретест комірника](inventory-stock-r3-results.json).
- **Міграція V240 — 1 PASS / 0 FAIL / 0 SKIP.** [Результат і перенесені події](migration-results.json).
- **Експорт XLSX — 7 PASS / 0 FAIL / 0 SKIP.** [Результати, знімки екрана та перевірені книги](inventory-process-export-results.json).
- Початково UI-автотести шукали заголовок за ARIA-роллю та кнопку відкриття на рядку з дією «Застосувати». Роль комірника потребувала права `location.read` на тестову локацію. API порівнював точність до наносекунди. Після виправлення цих умов повторні тести пройшли. Порівняння часу POST/PUT і GET допускає різницю до 1 мікросекунди через точність PostgreSQL. Два послідовні GET порівнюються точно. [Початковий прогін](inventory-expanded-comments-results.json).

## Дефект на dev

### Один запит на інвентаризацію застосовується двічі при одночасному підтвердженні

1. На власній тестовій локації з залишком 10 створити запит на зміну ресурсу +2.
2. Відредагувати запит до +4. Для того самого процесу у стані REQUESTED одночасно надіслати дві дії «Застосувати» з різними коментарями.
3. Прочитати процес і залишок після обох відповідей.

**Очікувано** — одна відповідь `200` та одна `409`, одна подія APPLIED з коментарем успішної дії, підсумковий залишок 14.

**Фактично** — дві відповіді `200`, дві події APPLIED з різними коментарями (ID 24731 і 24732), залишок **18**. HTTP-виклики перекривалися, часові інтервали відображають вимір клієнта.

**Вплив** — одночасне підтвердження подвоює зміну облікового залишку та записує обидва підтвердження як успішні.

[HTTP-інтервали, збережені події й залишки для TC-INV-COMMENTS-API-004](inventory-history-r2-results.json).

## Покриття критеріїв REQ-INV-COMMENTS

- **AC-01** — `TC-INV-COMMENTS-UI-001…003`, `InventoryExpandedCommentsUiTest`, PASS. Відкрито картки завершеного, відхиленого й вручну закритого процесів. Картку із запитаними змінами та стрілкою редагування також відкрито в `InventoryEventUiTest#rejectApplyAndRevertDialogsRetainTheHistory`, PASS. [UI-докази](inventory-history-r2-results.json).
- **AC-02** — `TC-INV-COMMENTS-UI-004…005`, `InventoryExpandedCommentsUiTest`, PASS. Перевірено порожні коментарі та довгі багаторядкові українські тексти. [UI-докази](inventory-history-r2-results.json).
- **AC-03** — `TC-INV-COMMENTS-UI-006`, `filteringAndReloadKeepCommentsWithTheirProcess`, PASS. Перевірено фільтр, очищення, перезавантаження, належність історії та незмінність API-записів. [Результат](inventory-history-r2-results.json).
- **AC-04** — `TC-INV-COMMENTS-API-001…004`, `InventoryEventApiTest`, 3 PASS і 1 FAIL. Послідовні дії зберігають попередні події, автора, час і коментарі. Перевірено зміну +2 → +4, повторне читання журналу та складу, точний відкат і повторне відкриття. Паралельне застосування дало подвійний запис і зміну залишку. [Результати й докази](inventory-history-r2-results.json).
- **AC-05** — `TC-INV-COMMENTS-UI-007…008`, `InventoryEventUiTest`, 2 PASS. Комірник з правами на власну локацію відкрив три картки зі «Залишків» і побачив синій блок на обох сторінках. Право читання контрольної локації відсутнє. [Результати і скриншоти](inventory-stock-r3-results.json).
- **AC-06** — `TC-INV-COMMENTS-UI-009…010`, `InventoryEventUiTest`, 2 PASS. Перевірено історію над полем коментаря у п’яти діалогах, успішне закриття з порожнім полем та збереження коментарів після скасування. [Результати й скриншоти](inventory-history-r2-results.json).
- **AC-07** — `TC-INV-COMMENTS-API-005`, `InventoryEventMigrationTest#transfersLegacyHistoryInOrderWithoutDuplicates`, PASS на PostgreSQL 17. SQL із Forgejo двічі виконано на тимчасових таблицях. Звірено коментарі, авторів, час і порядок подій для чотирьох історичних процесів. Транзакцію відкочено і контейнер зупинено. [Результат і перенесені рядки](migration-results.json).

## Свіжість продуктового коду

- Backend `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. `git fetch forgejo` оновив `forgejo/develop` до `279ed5287620fc38907c2b1efe492baab46dff9a`. Прочитано цю саму ревізію. Робоча гілка `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` має незбережені локальні зміни. Локальна `develop` мала 0 власних комітів і відставала на 349. Перемикання гілки й fast-forward пропущено через стан робочого дерева.
- Frontend `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. `git fetch forgejo` оновив `forgejo/develop` до `317617b5ccf4cb1a35a26bf75a525ae481943bc3`. Прочитано цю саму ревізію. Робоча гілка `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` має незбережені локальні зміни. Локальна `develop` мала 0 власних комітів і відставала на 445. Перемикання гілки й fast-forward пропущено через стан робочого дерева.

## Експорт REQ-INV-EXPORT

- **AC-01** — `TC-INV-EXPORT-API-001`, `completeWorkbookPreservesMetadataAndMergedDifferences`, PASS. Звірено 16 заголовків, метадані, авторів, час, коментарі, редагування +2 → +4, числові розбіжності, об’єднання рядків та текстовий тип клітинок. Попередніх колонок коментарів рішення й проведення немає.
- **AC-02** — `API-002…003`, `API-005`, `UI-002`, 4 PASS. Перевірено статус, автора, дати, фільтри ресурсу і категорії, порожній і відновлений експорт.
- **AC-03** — `API-004`, `UI-001`, 2 PASS. Браузер завантажив книгу, пагінація її не обрізає, повторне завантаження після reload зберігає правильний склад.

[TestNG, Allure та вкладення XLSX](inventory-process-export-results.json).

## Суміжні перевірки

- Скасування `REQ-INV-REVERT` — **14 PASS / 0 FAIL / 0 SKIP** за 11 кейсами. AC-01 та AC-02 підтверджено через точний rollback і відмови для недозволених станів та процесів. AC-03 і AC-04 підтверджено через повторний цикл та перевірку прав локації. AC-05 пройшов сценарії двох скасувань, сумісної видачі й атомарної відмови. AC-06 пройшов три UI-кейси, включно зі збереженням історії після reload. [Перевірки та докази](inventory-revert-results.json) · [production TCM](http://tcm.local/test-runs/458) · [stage TCM](http://localhost:18100/test-runs/155).
- Сценарії погодження, відхилення, підрахунку та закриття у наявних API/UI-тестах — **13 PASS / 0 FAIL / 0 SKIP**. Сім пов’язаних кейсів REQ-WMS-003 збережено й перечитано. Додаткову перевірку компактної історії відхилення збережено в доказах прогону. [Результати](adjacent-results.json) · [production TCM](http://tcm.local/test-runs/459) · [stage TCM](http://localhost:18100/test-runs/156).
- `framework` на JDK 21 — **191 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest` підтвердив реєстрацію runnable тестів у `regression.xml`. [Результати](framework-results.json).
- Підтримувані скрипти підготували 7 AC і 15 кейсів та розібрали 14 dev-результатів повторного прогону. Міграція має окремий запуск з базою даних.

## TCM

- Production TCM, project 1. [Історія й кейси](http://tcm.local/features/178), [експорт](http://tcm.local/features/172), [скасування](http://tcm.local/features/198). Прогони [початковий dev](http://tcm.local/test-runs/451), [повторний dev](http://tcm.local/test-runs/454), [ретест комірника](http://tcm.local/test-runs/456), [експорт dev](http://tcm.local/test-runs/457) та [міграція PostgreSQL 17](http://tcm.local/test-runs/450). [Повторне читання вимог і кейсів](tcm-prod-sync.json).
- Stage TCM, project 1. [Історія й кейси](http://localhost:18100/features/125), [експорт](http://localhost:18100/features/126), [скасування](http://localhost:18100/features/127). Прогони [початковий dev](http://localhost:18100/test-runs/148), [повторний dev](http://localhost:18100/test-runs/151), [ретест комірника](http://localhost:18100/test-runs/152), [експорт dev](http://localhost:18100/test-runs/153) та [міграція PostgreSQL 17](http://localhost:18100/test-runs/147). [Повторне читання вимог і кейсів](tcm-stage-sync.json).
- В обох TCM перечитано 33 кейси історії, експорту й скасування та сім кейсів REQ-WMS-003, їхні прив’язки до AC й automation IDs. Результати звірено повторним GET з відповідними середовищами виконання. Конектори вказували на старі адреси, тому використано AI API погоджених endpoint.

## Cleanup

- Повторні GET на ERP dev підтвердили, що 52 локації початкового й повторного прогонів історії архівовані й порожні, 64 ресурси деактивовані, 6 користувачів вимкнені. [Докази](cleanup-history-readback.json).
- Після ретесту комірника й експорту повторні GET підтвердили 11 архівованих порожніх локацій, 14 деактивованих ресурсів та 3 вимкнених користувачів. [Докази](cleanup-stock-export-readback.json).
- Після суміжних сценаріїв і скасування повторні GET підтвердили 46 архівованих порожніх локацій, 59 деактивованих ресурсів та 4 вимкнених користувачі. У всіх прогонах відсутні помилки конфігурації чи cleanup. [Докази](cleanup-regression-readback.json).

## Висновок

Перевірку виконано. Основні сценарії історії, UI, міграція та XLSX пройшли. Подвійне застосування запиту на dev порушує AC-04 і змінює обліковий залишок понад погоджену дельту.
