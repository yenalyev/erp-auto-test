# Обладнання: коментарі — перевірка 28.10.2026

> Уточнення від 29.10.2026: користувач прийняв placeholder «Вкажіть причину» як вимогу. EQC-01 виключено з переліку актуальних дефектів і Jira-чернетки. Наведені нижче результати та очікування збережені як історія прогону 28.10.2026; новий PASS без ретесту не оголошується. Чинний контракт: [REQ-EQU-COMMENT](../../REQ-EQU-COMMENT.md).

Роботу агента завершено: виявлено дефекти. Продукт не відповідає всім погодженим AC.

Після ретестів, без повторного підрахунку замінених виконань: **23 сценарії — 15 PASS / 8 FAIL / 0 SKIP**. На рівні 14 TCM-кейсів: **6 PASS / 8 FAIL**. Framework: **142 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest` PASS. Суміжна архівація моделі: **1 PASS**. Остаточні прогони не мають configuration failures; історичні збої збережено окремо.

## Середовище та ревізії

- ERP dev: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Endpoint підтверджено конфігурацією та фактичними запитами прогону.
- `tk`: гілка `codex/planerka`, прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; fetched `origin/develop` `bb936cf155d61cd68143f5e51fb732df80fc1106`. 67 записів змін у робочому дереві; локальна develop не має комітів поза origin/develop. Перемикання/merge не виконувалися через незбережені зміни. Свіжість checkout не підтверджена.
- `tk-ui`: гілка `codex/planerka`, прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; fetched `origin/develop` `a48aebb80dc6ddc43eec4af05474542a254949e5`. 48 записів змін; локальна develop не має комітів поза origin/develop. Перемикання/merge не виконувалися через незбережені зміни. Свіжість checkout не підтверджена.
- SUT не редагувався. У тестовому репозиторії вже є сторонні зміни; вони не належать цьому звіту.
- Після порівняння із dev окремо прочитано immutable `origin/develop` обох SUT за наведеними fetched SHA. У ньому статусний payload уже `{status,comment}`. Тому старий робочий checkout не використано як доказ стану розгортання.

## AC → TC → автотест → результат

- **AC-01 — FAIL** → TC-EQC-API-001 / `EquipmentCommentApiTest#rejectsMissingWriteOffReason` — усі 5 значень PASS; TC-EQC-UI-001 / `EquipmentCommentUiTest#writeOffRequiresReasonAndCanBeCancelled` — порожній/пробільний текст блокуються, скасування без мутації, але placeholder `Вкажіть причину` замість `Причина списання`. Докази: [API](equipment-comments-run2-summary.json), [UI](equipment-comments-final-summary.json), [скріншоти й історія](equipment-comments-final-evidence/).
- **AC-02 — PASS** → TC-EQC-API-002 / `persistsWriteOffReason`; TC-EQC-UI-002 / `writeOffReasonSurvivesReload` — точна причина, Unicode/переноси, GET, статус RETIRED, повторне відкриття після reload, контрольна одиниця незмінна. Докази: [API](equipment-comments-run2-summary.json), [UI та докази](equipment-comments-final-evidence/).
- **AC-03 — FAIL** → TC-EQC-API-003 / `repairAndRestoreHaveOptionalComment`; TC-EQC-UI-003 / `otherStatusActionsOfferOptionalComment` — ремонт і повернення з ремонту з текстом/без тексту PASS; скасування без мутації PASS. Зняття зі списання виконується, але нової операції з коментарем немає. Докази: [API](equipment-comments-run2-summary.json), [UI](equipment-comments-final-summary.json).
- **AC-04 — FAIL** → TC-EQC-API-004 / `assignmentAndReturnHaveOptionalComment`; TC-EQC-UI-004 / `assignmentAndReturnExposeOptionalComments` — опціональність працює, статуси ASSIGNED→AVAILABLE правильні; коментарі ASSIGNED/RETURNED у GET історії null. Докази: [API](equipment-comments-run2-evidence/), [UI](equipment-comments-final-evidence/). Частина assert після першого доведеного FAIL не виконувалась; PASS ізоляції у гілці з текстом не оголошується.
- **AC-05 — FAIL** → TC-EQC-API-005 / `receiptSendReceiveHaveOptionalComment`; TC-EQC-UI-005 / `receiptOffersOptionalComment`; TC-EQC-UI-006 / `sendPersistsOptionalComment`; TC-EQC-UI-007 / `receiveOffersOptionalComment`. Надходження без коментаря та з текстом створюються, але ADDED.comment null; передавання з текстом зберігає SENT.comment (UI PASS); API приймання повертає коментар SENT замість власного. У реальній формі приймання немає поля коментаря — UI FAIL. Submit приймання з текстом неможливий через цей дефект, а не через інфраструктуру. Докази: [API](equipment-comments-run2-summary.json), [UI](equipment-comments-final-summary.json), [форма приймання](equipment-comments-receive-evidence/6619a2e3-9417-4338-97bb-b2ac490da5b7-attachment.png).
- **AC-06 — PASS у визначеному scope** → TC-EQC-API-006 / `commentCannotBypassPermissions`; TC-EQC-API-007 / `concurrentInvalidWriteOffsCannotMutate` — anonymous відхилено без мутацій; обидва одночасні некоректні списання повернули 400, часові інтервали перекрились, одиниця та історія незмінні. Докази: [API](equipment-comments-run2-evidence/), [останній RBAC контроль](equipment-comments-final-summary.json).

Повністю пройдено 2 з 6 AC; для решти 4 доведено розбіжності продукту. Невизначені результати не замінено на PASS.

## Запуски та перевірки framework

- Компіляція початкових змін `mvn -q -DskipTests test-compile`: exit 0. Це не результат перевірки ERP.
- Початкові ізольовані команди перервано до запуску TestNG; вони не є тестовими прогонами.
- Фіча: `mvn -o test -Denv=dev -Dsuite=equipment-comments -Dtest.output.directory=target/equipment-comments-20261028-run1 -Dsuite.artifact.sweep=false -Dtcm.enabled=false`.
- Публікація listener вимкнена, щоб синхронізувати лише перевірені фінальні результати через TCM API зі стабільним remoteRunId. Tracked cleanup активний; глобальний sweep вимкнено для ізоляції від сторонніх даних.
- Перша спроба framework зупинилась на сторонній помилці компіляції `NonSeriesTransferApiTest`: відсутній пакет `com.erp.utils.validation`; під час роботи файл був змінений незалежно від цієї задачі. Після виправлення імпорту в робочому дереві framework запущено повторно.
- Остаточний framework: [142 PASS та RegressionSuiteCompletenessTest](equipment-comments-framework-final-testng.xml). Loopback-помилки попереднього sandbox-прогону усунуто запуском із дозволеним локальним мережевим доступом.
- Основний повторний прогін `run2`: 23 виконання — 11 PASS / 10 FAIL / 2 SKIP, 1 configuration failure cleanup. Його API-частина: 14 виконань — 11 PASS / 3 FAIL. [TestNG](equipment-comments-run2-testng.xml), [summary](equipment-comments-run2-summary.json).
- Стабільний `final`: 11 виконань — 6 PASS / 5 FAIL / 0 SKIP, configuration failures 0. Включає UI, повторний контроль заборони anonymous та суміжний TC-EQA-API-001. [TestNG](equipment-comments-final-testng.xml), [summary](equipment-comments-final-summary.json). Технічний FAIL навігації TC-EQC-UI-007 замінено окремим наступним фактичним виконанням.
- Остаточний `receive`: 1 виконання — 0 PASS / 1 FAIL / 0 SKIP, configuration failures 0. FAIL через відсутнє textarea у відкритій формі приймання. [TestNG](equipment-comments-receive-testng.xml), [summary](equipment-comments-receive-summary.json).
- Історичні `run1`, технічний `retest` і `receive-navigation` збережено. Вони не використовуються замість останнього результату сценарію.
- Позитивний `EquipmentFixture.changeEquipmentStatus` тепер передає причину для RETIRED; raw-helper залишено для негативних сценаріїв. Суміжний `EquipmentModelArchiveApiTest#archivesRetiredModelAndPreservesHistory` / TC-EQA-API-001 — PASS.

## Cleanup

- Остаточні 10 method-fixture cleanup у `final` та cleanup приймання мають `errors=0`; [final](equipment-comments-final-evidence/cleanup.json), [receive](equipment-comments-receive-evidence/cleanup.json).
- Після `run1` і `run2` через раннє UI-відправлення лишилися власні одиниці 2427 і 2479 в дорозі. Вони відновлені за [явним manifest](equipment-comments-recovery-manifest.json) після перевірки маркера, ідентифікаторів, обладнання, маршруту та локацій. Обидві одиниці RETIRED; власні моделі архівні; усі 8 локацій неактивні, перевірено GET. Докази recovery містяться у before-class контейнері [final evidence](equipment-comments-final-evidence/).
- Незалежні надходження видалені, співробітники видалені, моделі архівовані, створені локації архівовані з GET-підтвердженням. Завершені внутрішні переміщення, їхні retired одиниці та пов'язані категорії залишено як історичні зв'язки SUT; активного обладнання чи одиниць у дорозі не залишено.
- Глобальний sweep не запускався; сторонні/невідомі дані не видалялися.

## TCM

- [Production вимога](http://tcm.lab/projects/1?feature=190), [local вимога](http://localhost:18100/projects/1?feature=185).
- 6 AC і 14 кейсів з automation=true записано та повторно прочитано в обох TCM. Поля документації, AC, назви та automation-зв'язки перевірено.
- Вхідні дані: [equipment-comments-tcm-payload.json](equipment-comments-tcm-payload.json); local readback: [equipment-comments-tcm-local-sync.json](equipment-comments-tcm-local-sync.json).
- Основний фактичний прогін: [production 269](http://tcm.lab/test-runs/269), [local 330](http://localhost:18100/test-runs/330).
- Стабільний UI-ретест: [production 274](http://tcm.lab/test-runs/274), [local 335](http://localhost:18100/test-runs/335).
- Суміжна архівація: [production 275](http://tcm.lab/test-runs/275), [local 336](http://localhost:18100/test-runs/336).
- Остання перевірка форми приймання: [production 277](http://tcm.lab/test-runs/277), [local 337](http://localhost:18100/test-runs/337).
- Усі результати прив'язані до ERP dev. Імпорт зі стабільними remoteRunId, unmatched/outOfScope відсутні; вимоги, automation-зв'язки та збережені статуси перевірено повторним GET. [Production readback](equipment-comments-tcm-prod-readback.json); local readback — `equipment-comments-*-local-result-sync.json` поруч зі звітом.
- Канонічні останні статуси всіх 14 кейсів звірено між TCM: 6 PASS / 8 FAIL / 0 SKIPPED. [Local latest](equipment-comments-tcm-local-latest.json), [production latest](equipment-comments-tcm-prod-readback.json).
- Кейси API TC-EQC-API-001…007 і UI TC-EQC-UI-001…007: [production](http://tcm.lab/projects/1?feature=190), [local](http://localhost:18100/projects/1?feature=185). Прямі посилання за business ID: `http://tcm.lab/test-cases/by-test-id/{TC-ID}` та `http://localhost:18100/test-cases/by-test-id/{TC-ID}`.

## Виявлені розбіжності продукту

### EQC-01 — placeholder причини списання не відповідає вимозі

Кроки: відкрити одиницю → «Списати» → прочитати placeholder поля коментаря.

Expected: `Причина списання`. Actual: `Вкажіть причину`. Порожній та пробільний коментар блокуються; скасування не змінює одиницю. Вплив: невідповідність погодженому тексту, функціональна валідація працює. TC-EQC-UI-001.

### EQC-02 — коментар надходження/закріплення/повернення відсутній в історії операцій

Кроки: створити обладнання з текстом у «Опис»; окремо закріпити з note і повернути з іншим note; повторно прочитати історію.

Expected: ADDED, ASSIGNED і RETURNED зберігають власний введений текст. Actual: `comment=null`. Введені дані не потрапляють до історії операцій; поточний note закріплення не є незалежним коментарем кожної операції. Вплив: втрата пояснень у журналі. TC-EQC-API-004/005, TC-EQC-UI-004/005.

### EQC-03 — зняття зі списання губить коментар

Кроки: списати обладнання з причиною → «Зняти зі списання» з опціональним коментарем → GET історії.

Expected: відновлення зберігає власний коментар. Actual: статус стає AVAILABLE, але новий запис історії не створюється; коментар відсутній. Ремонт та повернення з ремонту з текстом працюють. Вплив: немає пояснення відновлення обладнання. TC-EQC-API-003, TC-EQC-UI-003.

### EQC-04 — приймання показує коментар відправлення замість власного

Кроки: передати з `description=C1` → прийняти з `description=C2` → GET історії локації одержувача.

Expected: рядок RECEIVED містить C2, SENT зберігає C1; реальна форма має опціональне поле коментаря. Actual: RECEIVED містить C1; у відкритій формі є дата приймання, але немає поля коментаря. Вплив: користувач не може вказати стан при отриманні, історія приписує отримувачу текст іншої операції. TC-EQC-API-005, TC-EQC-UI-007; [скріншот](equipment-comments-receive-evidence/6619a2e3-9417-4338-97bb-b2ac490da5b7-attachment.png).

## Межі висновків

Тести: [API](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentCommentApiTest.java), [UI](../../../src/test/java/com/erp/tests/ui/EquipmentCommentUiTest.java), [ізольована fixture](../../../src/main/java/com/erp/fixtures/EquipmentCommentFixture.java), [підтримуваний suite](../../../src/test/resources/suites/equipment-comments.xml), [контракт](../../REQ-EQU-COMMENT.md).

- Перевірено ADMIN та заборону anonymous; повну матрицю всіх бізнес-ролей не запускали, оскільки права доступу цією зміною не змінюються.
- Конкурентний сценарій перевіряє інваріант обов'язкової причини. Клієнтські часові інтервали перетинаються; перекриття транзакцій БД не доведено.
- Початкові збої через українські wire-значення, кнопку замість посилання, повторну назву UI-групи та ранній submit combobox є помилками тестів. Вони виправлені; початкові докази збережено окремо.
- Технічний `retest` містив NoClassDefFoundError через паралельну перекомпіляцію його output-каталогу. Цей прогін не є доказом дефектів ERP. Остаточний прогін використовує незмінні класи; framework має окрему копію.
