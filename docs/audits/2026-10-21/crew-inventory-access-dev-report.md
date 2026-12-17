# Перевірка проведення інвентаризації з двома ролями

21.10.2026, ERP dev `https://dev.cukerochka.sbs`, часовий пояс Europe/Kiev (UTC+03:00).

**Результат: 5 PASS, 2 FAIL, 0 SKIPPED.** Для звичайної локації без підлокацій обидві ролі дозволяють проведення через API та UI. Успадковані права на екіпажі й точці вильоту також працюють. За відсутності успадкування доступ до дочірніх локацій коректно заборонено. Прямі права лише на CREW або FLY_POINT дозволяють API-проведення, але UI перенаправляє користувача на аналітику.

## Покриття

- `TC-CREW-INV-ACCESS-001` — **FAIL**: прямі ролі на FLY_POINT, UI перенаправляє на `/analytics/production`.
- `TC-CREW-INV-ACCESS-002` — **FAIL**: прямі ролі на вільному CREW, те саме перенаправлення UI.
- `TC-CREW-INV-ACCESS-003` — **PASS**: обидві ролі SUBTREE на предку, проведення на FLY_POINT через API та UI.
- `TC-CREW-INV-ACCESS-004` — **PASS**: обидві ролі SUBTREE на предку, проведення на CREW через API та UI.
- `TC-CREW-INV-ACCESS-005` — **PASS**: обидві ролі LOCATION на предку без успадкування; проведення на FLY_POINT відхилено з 403, редактор недоступний.
- `TC-CREW-INV-ACCESS-006` — **PASS**: той самий негативний сценарій для CREW.
- `TC-CREW-INV-ACCESS-007` — **PASS**: звичайний UNIT без дітей, прямі обидві ролі, проведення через API та UI.

У позитивних сценаріях підтверджені R: 10→6, незмінний S=4, контрольний склад K/R=7, CLOSED, автор U, точний коментар і єдина розбіжність R=-4. Повторний PUT без нового OPEN повертає 403 й не змінює завершений процес. У негативних сценаріях повний OPEN процес і залишки незмінні.

## Відтворений дефект UI

1. Створити нового користувача з рівно двома ролями «Екіпажі: облік» та «Керівник локації» безпосередньо на вільному CREW або FLY_POINT зі сферою LOCATION.
2. Не надавати користувачу додаткового доступу до звичайної робочої локації. Перевірити ефективне `inventory.adjust=true` на цілі.
3. Адміністратором створити та погодити OPEN інвентаризацію.
4. Як користувач відкрити `/inventory?storageId={targetId}`.

Очікується доступ до залишків і форми проведення цілі. Фактично UI переходить на `/analytics/production`; обидва кейси FAIL.

Перед UI-перевіркою ті самі користувачі успішно виконали API PUT=200. Перечитування підтвердило потрібні залишки, CLOSED, автора, коментар і розбіжність; повторний PUT=403. Після цього для UI був відкритий окремий новий процес. Отже, помилка 403 на першому API-проведенні OPEN у цих перевірках не відтворилася; підтверджений збій доступу виникає на маршруті UI.

Докази: [API точки вильоту](crew-inventory-access-evidence/TC-CREW-INV-ACCESS-001-api-permission.md), [скріншот точки](crew-inventory-access-evidence/TC-CREW-INV-ACCESS-001-00.png), [API екіпажу](crew-inventory-access-evidence/TC-CREW-INV-ACCESS-002-api-permission.md), [скріншот екіпажу](crew-inventory-access-evidence/TC-CREW-INV-ACCESS-002-00.png). Успішне проведення звичайної локації: [форма](crew-inventory-access-evidence/TC-CREW-INV-ACCESS-007-01.png), [закритий процес](crew-inventory-access-evidence/TC-CREW-INV-ACCESS-007-02.png).

Очікувану поведінку в автотестах збережено. Backend `tk` та frontend `tk-ui` не змінювалися.

## Документація та TCM

[Правила, передумови, кроки й карта автоматизації](../../CREW_INVENTORY_ACCESS_TEST_PLAN.md).

У project 1, feature `REQ-CREW-INVENTORY` збережені документація, AC-25/26 та сім ACTIVE кейсів із `automation=true` і UI automation ID. Шість наявних кейсів уточнено відповідно до фактичних кроків автотестів; додано 007 для звичайної локації.

- [Production TCM](http://tcm.lab/projects/1?feature=146): run **149**, COMPLETED, environment **dev**, 7/7 збігів, без unmatched/out-of-scope. [Перевірка збережених кейсів](crew-inventory-access-tcm-prod-sync.json), [результати](crew-inventory-access-tcm-prod-run.json).
- [Stage TCM](http://localhost:18100/projects/1?feature=146): run **211**, COMPLETED, environment **dev**, ті самі сім статусів. [Перевірка збережених кейсів](crew-inventory-access-tcm-stage-sync.json), [результати](crew-inventory-access-tcm-stage-run.json).

Адреси TCM позначають системи зберігання тестів; ERP-тести виконувались лише на dev.

## Виконання та очищення

Фінальний запуск: `scripts/run_crew_inventory_access_dev.ps1 -RunId crew-inventory-access-dev-20261021-final`. Maven exit code 1 відповідає двом падінням UI; пропущених тестів і configuration/cleanup failures немає. [Фактичні результати та посилання на Allure](crew-inventory-access-dev-results.json).

Першу спробу не використано як фінальний прогін: cleanup намагався деактивувати ресурс із нульовими рядками залишків і отримав 400. Очищення виправлено: рядки видаляються перед архівацією локацій і деактивацією ресурсів. Точні власні дані першої спроби також прибрано після перевірки ID та унікальних назв: [підтвердження](crew-inventory-access-initial-cleanup.json). У фінальному прогоні очищення всіх власних користувачів, процесів, локацій і ресурсів завершилося без помилок; масове очищення вимкнено.

Обов'язковий suite `framework`: **100 PASS, 0 FAIL, 0 SKIPPED**, включно з `RegressionSuiteCompletenessTest`. [Результат](crew-inventory-access-framework-results.json). Python-скрипти перевірено через `py_compile`.
