# Обладнання: коментарі двох історій — ретест 29.10.2026

**Пізніше уточнення контракту 29.10.2026:** користувач прийняв складений коментар приймання A B як нову норму. Другий описаний нижче дефект більше не є дефектом; баг надходження залишається чинним. Результати нижче збережені як історія попереднього контракту. [Чинна домовленість і оновлені активи](equipment-comments-receive-norm-acceptance.md). Новий ERP-прогін цим уточненням не виконувався.

ERP: **dev**, UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Дата й час — Europe/Kyiv. Поточне зведення після виправлення тестових помилок: **37 сценаріїв — 31 PASS / 6 FAIL / 0 SKIP**, конфігураційних помилок у чотирьох ERP-прогонах немає. Шість FAIL відтворюють два продуктові дефекти. Фіча не проходить приймання.

Перевірено всі дев'ять операцій через API та реальні UI-клітинки «Коментар» у картці одиниці й «Історії операцій → Обладнання», з повторним відкриттям, reload обох сторінок і повторними GET. Сім операцій мають правильний власний текст в обох історіях: закріплення, повернення, ремонт, повернення з ремонту, списання, зняття зі списання, передавання. Для зняття зі списання API використовує новий рядок `ADDED`.

## Виявлені розбіжності

- **Надходження:** рядок `ADDED` присутній в обох історіях, але `comment=null` замість введеного `items[].description`. Обидва UI показують порожній коментар; reload не відновлює текст. TC-EQC-API-005, TC-EQC-UI-005 та параметр ADDED у TC-EQC-UI-008 дають FAIL.
- **Приймання:** поле коментаря вже є, операція успішна і запис `RECEIVED` вже присутній в обох історіях. Власний текст зберігається як конкатенація коментаря передавання та коментаря приймання. За порожнього поля приймання рядок успадковує `setup send`. Це порушує незалежність коментарів. TC-EQC-API-005, два параметри TC-EQC-UI-007 та параметр RECEIVED у TC-EQC-UI-008 дають FAIL.

Результат відрізняється від початкового опису: відсутність записів закріплення/повернення/ремонту/повернення з ремонту та поля приймання на поточному dev не відтворюється. Очікування щодо власного точного тексту не змінювалися під реалізацію.

## AC → TC → автотест → результат

Стабільні REQ/AC/TC ID збережено. [Контракт і відповідність шести AC запиту](../../REQ-EQU-COMMENT.md), [план до завершення виконання](equipment-comments-retest-20261029-1622-plan.md).

- **AC1 — FAIL:** записи є для 9/9 операцій; власний точний коментар — для 7/9. TC-EQC-UI-008 → `EquipmentCommentUiTest#operationCommentAppearsInBothHistories`, дев'ять параметрів. Доказ: [поточні спостереження API/UI/reload](equipment-comments-current-20261029-1642-observations.json).
- **AC2 — FAIL:** клітинки «Коментар» обох історій звірено з власним унікальним текстом; ADDED має null, RECEIVED містить попередній текст плюс власний. Ті самі дев'ять параметрів TC-EQC-UI-008.
- **AC3 — PASS у перевірених кроках:** реальне поле приймання видиме й редаговане; обидві UI-операції з порожнім і введеним текстом успішні. TC-EQC-UI-007 → `receiveOffersOptionalComment(false/true)`; загальний статус обох параметрів FAIL через неправильний збережений коментар, а не через відсутність поля чи блокування виконання. [Фактичні UI-результати](equipment-comments-ui-verified-20261029-1640-summary.json).
- **AC4 — FAIL:** різні коментарі закріплення/повернення зберігаються правильно, TC-EQC-API-004 → `assignmentAndReturnHaveOptionalComment` — 3 PASS. Попередні записи обох історій та контрольна одиниця незмінні у дев'яти сценаріях TC-EQC-UI-008. Незалежність передавання/приймання порушена: TC-EQC-API-005 та TC-EQC-UI-007 FAIL.
- **AC5 — FAIL як загальна вимога:** сім операцій зберігають точний текст після reopen/reload; для ADDED і RECEIVED після reload відтворюється той самий дефект. TC-EQC-UI-002 PASS; TC-EQC-UI-008 — 7 PASS / 2 FAIL.
- **AC6 — PASS у виконаному покритті:** п'ять API-варіантів відсутньої/порожньої/пробільної причини списання відхилено без мутацій; UI має placeholder «Вкажіть причину», блокує порожню причину, скасування не змінює історію. Для решти операцій відсутній/порожній коментар дозволений; UI передавання та приймання перевірено окремо з порожнім і введеним текстом. TC-EQC-API-001/003/004/005, TC-EQC-UI-001/003/004/005/006/007. Помилки точного збереження у частині цих кейсів віднесено до AC1/2/4/5.

Додаткова регресія: TC-EQC-API-006 — anonymous відмова без мутації, PASS; TC-EQC-API-007 — два конкурентні невалідні списання зі спільного snapshot, barrier і часовим перекриттям, PASS. Це не повна матриця ролей і не доказ перекриття транзакцій БД. Повну ERP-регресію не запускали; scope — підтримуваний `equipment-comments` suite й цільові ретести.

## Виконання та виправлення тестів

- Основний suite: **35 виконань, 28 PASS / 7 FAIL / 0 SKIP**. [TestNG](equipment-comments-main-20261029-1622-testng.xml), [summary](equipment-comments-main-20261029-1622-summary.json), [Allure-докази](equipment-comments-main-20261029-1622-evidence).
- Ретест body повернення `{}`: **3 PASS**. [TestNG](equipment-comments-retest-20261029-1630-testng.xml), [докази](equipment-comments-retest-20261029-1630-evidence).
- Розширені UI-сценарії: **5 виконань, 2 PASS / 3 FAIL**. Порожній/непорожній send PASS; два receive падали на тестовому GET без дат, SENT — на порівнянні динамічного номера накладної. [TestNG](equipment-comments-ui-check-20261029-1635-testng.xml), [докази](equipment-comments-ui-check-20261029-1635-evidence).
- Після виправлення цих перевірок: **3 виконання, 1 PASS / 2 FAIL**. SENT PASS; два receive FAIL саме через власний збережений текст. [TestNG](equipment-comments-ui-verified-20261029-1640-testng.xml), [докази](equipment-comments-ui-verified-20261029-1640-evidence).
- [Поточні 37 сценаріїв із походженням кожного результату](equipment-comments-current-20261029-1642-summary.json) — зведення останніх фактичних виконань, **не новий TestNG-запуск**. Два старі UI-методи без параметрів замінено новими варіантами `withComment=false/true`; старі спроби й їхні FAIL збережено. Разом виконано 46 ERP-викликів тестів у чотирьох спробах.
- Остаточний **framework: 145 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. [TestNG](equipment-comments-retest-20261029-1622-framework-verified-testng.xml). API/UI-класи зареєстровані в `equipment-comments`, `equipment` та `regression`.
- Окрема початкова sandbox-спроба: **35 SKIP, 70 configuration failures** через `ERR_NAME_NOT_RESOLVED` під час browser login/cleanup. Це інфраструктурне блокування до створення ERP-даних, а не дефект продукту. [TestNG](equipment-comments-sandbox-20261029-1618-testng.xml). Виконання з мережевим доступом відбулося в окремих директоріях.

Зміни тестів: receive тепер надсилає клієнтський `{state, resolutionComment, receivedDate, version}` зі snapshot журналу; порожній return — `{}`; GET історії містить діапазон дат. Додано перевірку попередніх рядків глобальної історії, повторний API GET після reload і прямі UI-варіанти порожнього передавання/приймання. Повторне порівняння історії ігнорує лише `invoiceNumber`, який генерується при відкритті накладної; перевірки точного коментаря й решти полів збережено. Продуктовий код не редагувався.

Код: [API-тести](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentCommentApiTest.java), [UI-тести](../../../src/test/java/com/erp/tests/ui/EquipmentCommentUiTest.java), [fixture](../../../src/main/java/com/erp/fixtures/EquipmentCommentFixture.java), [DTO приймання](../../../src/main/java/com/erp/models/request/RelocationUpdateRequest.java).

## Основні докази після reload

- Надходження: [картка одиниці](equipment-comments-main-20261029-1622-evidence/d675cae6-c690-4ba7-8799-eaf841f731d8-attachment.png), [Історія операцій](equipment-comments-main-20261029-1622-evidence/084bd02e-f56c-4728-a290-66ef0e03896d-attachment.png).
- Приймання: [картка одиниці](equipment-comments-main-20261029-1622-evidence/8bbcecd1-5653-4de4-893c-e8c4f5198c40-attachment.png), [Історія операцій](equipment-comments-main-20261029-1622-evidence/e5c06496-848e-4b09-9b3c-11eca0ac8332-attachment.png).

У каталогах доказів також збережено raw JSON історій, HTML фактичних таблиць, усі чотири UI-стани кожної операції, результат, fixture cleanup і concurrency timing.

## Cleanup і TCM

Усі **46 cleanup-маніфестів мають `errors=0`**; власні локації перевірено повторним GET як неактивні. Власний транзит завершено, обладнання списано, моделі архівовано; співробітників і можливі до видалення fixture-залежності прибрано. Історичні переміщення та залежні категорії переміщеного обладнання збережено для історії. Глобальний orphan sweep вимкнений; чужі й невідомі дані не змінювалися.

Вимоги та 15 ACTIVE автоматизованих кейсів синхронізовані без нових REQ/TC-дублів:

- Production: [REQ-EQU-COMMENT](http://tcm.lab/projects/1?feature=190), [TC-EQC-API-005](http://tcm.lab/test-cases/2282), [TC-EQC-UI-007](http://tcm.lab/test-cases/2308), [TC-EQC-UI-008](http://tcm.lab/test-cases/2309).
- Local: [REQ-EQU-COMMENT](http://localhost:18100/projects/1?feature=185), [TC-EQC-API-005](http://localhost:18100/test-cases/2191), [TC-EQC-UI-007](http://localhost:18100/test-cases/2217), [TC-EQC-UI-008](http://localhost:18100/test-cases/2218).
- Окремі фактичні спроби: production [313](http://tcm.lab/test-runs/313), [314](http://tcm.lab/test-runs/314), [315](http://tcm.lab/test-runs/315), [316](http://tcm.lab/test-runs/316); local [374](http://localhost:18100/test-runs/374), [375](http://localhost:18100/test-runs/375), [376](http://localhost:18100/test-runs/376), [377](http://localhost:18100/test-runs/377).
- Поточне зведення фактичних результатів: [production 317](http://tcm.lab/test-runs/317), [local 378](http://localhost:18100/test-runs/378). Рівень TCM-кейсів: 11 PASS / 4 FAIL; параметри всередині кейсів дають 31 PASS / 6 FAIL. Повторний імпорт має той самий remoteRunId; час виконання зведення — останнє фактичне завершення відповідного сценарію (reported start + recorded duration), щоб частковий PASS лише параметра SENT не підміняв FAIL усього TC-EQC-UI-008.
- Фінальне читання production: [run і всі кейси](equipment-comments-current-20261029-1642-verified-prod-result-sync.json). Local: [run](equipment-comments-current-20261029-1642-verified-local-result-sync.json), [вимога та всі кейси](equipment-comments-current-20261029-1642-local-case-readback.json). Для обох імпортів unmatched/outOfScope порожні.

Свіжість коду: обидва fetch успішні; checkout не оновлено через локальні зміни. Прочитано backend `origin/develop` `8de83ab27570db8c35646fab34fa1ead94183696`, frontend `e8c21aede2c39a4042a62ea9dab8a58fe8d154de`; HEAD, гілки та перевірки наведено в плані. Ці SHA не доводять ревізію розгорнутого сервера: висновки ґрунтуються на фактичному dev API/UI.

Статус роботи агента: **завершено** тестування, докази, cleanup і синхронізацію обох TCM; повторно прочитано всі 15 статусів, automation flags та документацію вимоги. Статус продукту: виявлено два дефекти, AC1/2/4/5 FAIL, AC3/6 PASS у зазначеному покритті.
