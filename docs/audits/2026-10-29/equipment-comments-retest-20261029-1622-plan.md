# Обладнання: коментарі двох історій — план ретесту 29.10.2026

Ідентифікатор: `equipment-comments-20261029-1622`. Середовище ERP: `dev`, frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`.

Поточний запит задає шість AC; відповідність стабільним REQ/AC/TC наведена в [контракті](../../REQ-EQU-COMMENT.md). Усі нижченаведені перевірки заплановані; до отримання TestNG/Allure результатів статус не означає PASS.

- AC1/2: TC-EQC-UI-008, `EquipmentCommentUiTest#operationCommentAppearsInBothHistories`, дев'ять параметрів: записи, точні власні коментарі API та UI-клітинок двох історій.
- AC3: TC-EQC-UI-007, `receiveOffersOptionalComment`: реальний діалог приймання, введення тексту, submit і повторний GET.
- AC4: TC-EQC-API-004/005, `assignmentAndReturnHaveOptionalComment` / `receiptSendReceiveHaveOptionalComment`; TC-EQC-UI-008: різні тексти пар операцій; snapshot попередніх записів обох історій до/після.
- AC5: TC-EQC-UI-002/008: reopen/reload обох сторінок та повторний GET, збережені скриншоти й raw історії.
- AC6: TC-EQC-API-001/003/004/005, TC-EQC-UI-001/003/004/005/006/007: обов'язковість причини, placeholder, порожні/відсутні опціональні коментарі, реальні UI-форми.
- Суміжна регресія: anonymous відмова та конкурентні невалідні списання (TC-EQC-API-006/007), незмінність контрольного обладнання, cleanup із повторним GET локацій. Для самого відображення історій окремі перегони не потрібні: зміна не вводить спільних залишків чи нумерації. Клієнтське перекриття конкурентного сценарію не доводить перекриття транзакцій БД.
- Framework suite, включно з `RegressionSuiteCompletenessTest`, після змін тестового коду. Повна ERP-регресія не потрібна для цієї локальної зміни покриття.

Використано наявний підтримуваний `equipment-comments` suite; глобальний orphan sweep, TCM listener та Google Sheets вимкнено. Тільки власні динамічні локації й ADMIN; власний tracked cleanup залишається увімкненим. Публікація фактичного нового виконання в обидва TCM — окремо після перевірки результатів.

Попередня спроба `equipment-comments-20261029-1618` має інфраструктурне блокування `net::ERR_NAME_NOT_RESOLVED` в sandbox під час login; вона не є доказом дефекту продукту. Наступна спроба має мережевий доступ та окрему директорію доказів.

Читання контракту: backend checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, fetched `origin/develop` `8de83ab27570db8c35646fab34fa1ead94183696`; frontend checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, fetched `origin/develop` `e8c21aede2c39a4042a62ea9dab8a58fe8d154de`. Fetch успішний, локальна develop не має власних комітів (0/18 і 0/19), але обидва дерева брудні, тому checkout/merge не виконано. Прочитано immutable `origin/develop`, а не локальні продуктові зміни. Ревізія deploy цим не доведена.

Зміни тестів: правильний receive `resolutionComment` та `version` зі snapshot, варіант порожнього коментаря в API, перевірки попередніх рядків глобального журналу та повторного API-читання після UI reload. Продуктовий код не редагувався.
