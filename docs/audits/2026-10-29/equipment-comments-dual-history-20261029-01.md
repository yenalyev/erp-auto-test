# Поточний ретест коментарів обладнання у двох історіях — 29.10.2026

Перевірку завершено на dev. **Результат: FAIL — погоджений improvement реалізовано частково.** Коментар нової операції коректний в обох історіях для 3 із 9 операцій; для решти 6 є розбіжності. Причина списання обов'язкова, погоджений placeholder працює. Зняття зі списання тепер має власний запис і коментар.

Поточний підсумок останніх фактичних виконань: **32 сценарії: 21 PASS / 11 FAIL / 0 SKIP**. Це зведення з повторних запусків, а не додатковий прогін; 11 FAIL не означає 11 окремих дефектів. У TCM — 15 кейсів: 9 PASS / 6 FAIL. Framework: 142 PASS / 0 FAIL / 0 SKIP, включно з RegressionSuiteCompletenessTest.

Логічний run ID: equipment-comments-dual-history-20261029-01-final. Історичні спроби збережено окремо.

## Погоджений контракт

Коментар кожної операції відображається і в картці одиниці обладнання → «Історія», і в «Історії операцій» для обладнання. Текст власний для кожної операції, однаковий у двох розділах, зберігається після повторного відкриття/reload. Списання потребує змістовної причини; placeholder «Вкажіть причину» погоджено користувачем. Для інших операцій коментар опціональний.

Перелік: надходження, закріплення, повернення, ремонт, повернення з ремонту, списання, зняття зі списання, передавання, приймання. Нові записи/коментарі перевіряються окремо від первинного ADDED та попередніх операцій. Код SUT є доказом реалізації, не джерелом очікувань.

## Середовище та код

- ERP dev: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server — підтверджено конфігурацією до запуску.
- tk: codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; fetched origin/develop f77f09c9888d0d1e12d22f52bf8f90b22bc9d3d4. 67 локальних змін, локальна develop має 0 комітів поза origin/develop. Перемикання/merge не виконано через брудне дерево. Прочитано immutable fetched origin/develop; робочий checkout не оновлений.
- tk-ui: codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; fetched origin/develop 89b17bb131ee24e541f16bdce28b14fba76e9e3c. 51 локальна зміна, локальна develop має 0 комітів поза origin/develop. Перемикання/merge не виконано через брудне дерево. Прочитано immutable fetched origin/develop; робочий checkout не оновлений.
- Локальний SUT не редагується. Нові API/UI-дані створюються ADMIN на власних динамічних локаціях, tracked cleanup перевіряє архівацію GET. Глобальний sweep вимикається.

## AC → TC → автотест: покриття

- AC-01 → TC-EQC-API-001, TC-EQC-UI-001 → rejectsMissingWriteOffReason / writeOffRequiresReasonAndCanBeCancelled: валідація, погоджений placeholder, скасування без мутації.
- AC-02 → TC-EQC-API-002, TC-EQC-UI-002 → persistsWriteOffReason / writeOffReasonSurvivesReload: текст причини, повторний GET/reload, контроль.
- AC-03 → TC-EQC-API-003, TC-EQC-UI-003 → repairAndRestoreHaveOptionalComment / otherStatusActionsOfferOptionalComment: ремонт/повернення/зняття зі списання, з текстом і без.
- AC-04 → TC-EQC-API-004, TC-EQC-UI-004 → assignmentAndReturnHaveOptionalComment / assignmentAndReturnExposeOptionalComments: власні тексти закріплення й повернення.
- AC-05 → TC-EQC-API-005, TC-EQC-UI-005/006/007 → receiptSendReceiveHaveOptionalComment / receiptOffersOptionalComment / sendPersistsOptionalComment / receiveOffersOptionalComment: опціональність і незалежні тексти надходження/передавання/приймання.
- AC-06 → TC-EQC-API-006/007 → commentCannotBypassPermissions / concurrentInvalidWriteOffsCannotMutate: anonymous відмова, інваріант обов'язкової причини при двох конкурентних запитах із barrier.
- AC-07 → TC-EQC-UI-008 → operationCommentAppearsInBothHistories (9 параметрів): GET обох історій, реальні UI-клітинки Коментар, повторне відкриття/reload, попередні записи та контрольна одиниця незмінні.

Для ретесту відображення новий окремий race не потрібен: немає зміни спільних залишків/нумерації; існуючий конкурентний сценарій валідації причини збережено. Клієнтське перекриття запитів не доводить перекриття транзакцій БД. Повна ERP-регресія поза scope; підтримуваний equipment-comments suite є суміжною регресією. Після зміни тестового коду потрібен framework suite та RegressionSuiteCompletenessTest.

## Фактичне відображення коментарів

Кожну операцію виконано з власним унікальним текстом. Перевірено GET обох історій та реальні клітинки «Коментар» в UI, потім повторено відкриття після reload. Нижче результати відображення нового коментаря; вони однакові до і після reload.

- **Надходження / ADDED — FAIL.** Запис є в обох історіях, `comment=null`; введений при надходженні текст не відображається.
- **Закріплення / ASSIGNED — FAIL.** В історії одиниці запис є, `comment=null`. У глобальній «Історії операцій» відповідного запису немає.
- **Повернення / RETURNED — FAIL.** В історії одиниці запис є, `comment=null`. У глобальній історії запису немає. Повторний реальний UI-ввід і повернення успішні, причина FAIL — саме відсутній коментар, не технічний timeout.
- **Ремонт / BROKEN — FAIL.** В історії одиниці текст правильний. У глобальній історії запису ремонту немає.
- **Повернення з ремонту / REPAIRED — FAIL.** В історії одиниці текст правильний. У глобальній історії відповідного запису немає.
- **Списання / WRITE_OFF — PASS.** В обох історіях власний точний текст, зокрема після reload.
- **Зняття зі списання / RESTORED — PASS.** В обох історіях новий запис із власним точним коментарем; API позначає його типом ADDED. Порівняно з 28.10 цю розбіжність усунуто.
- **Передавання / SENT — PASS.** В обох історіях власний точний текст, зокрема після reload.
- **Приймання / RECEIVED — FAIL.** У формі немає окремого поля коментаря. В історії одиниці запис RECEIVED відсутній. Глобальний запис є, але містить попередній коментар передавання замість окремого тексту приймання, переданого API.

Нові рядки відрізнялися від попередніх за типом операції та timestamp; перевірено незмінність попередніх записів історії одиниці й контрольного обладнання. Окремого порівняння старих рядків глобального журналу до/після не виконували: висновок щодо глобальної історії стосується нового коментаря та його повторного відображення.

AC-01, AC-02, AC-03 — PASS у зазначеному покритті; AC-04, AC-05, AC-07 — FAIL. AC-06 — PASS для anonymous та двох конкурентних невалідних списань; це не повна перевірка всіх ролей. П'ять невалідних варіантів причини не змінюють одиницю та історію. Опціональні порожні API-коментарі не блокують інші операції; проблема — збереження/відображення введеного тексту та відсутнє UI-поле приймання.

## Виконання й докази

- Основний equipment-comments: 32 виконання, 18 PASS / 14 FAIL / 0 SKIP. [Первинний TestNG XML](equipment-comments-dual-history-20261029-01-testng.xml), [підсумок](equipment-comments-dual-history-20261029-01-summary.json), [Allure-докази](equipment-comments-dual-history-20261029-01-evidence).
- Перша цільова спроба: 10 виконань, 0 PASS / 10 FAIL. 9 технічних timeout через селектор/очікування таблиці, 1 продуктова невдача UI повернення (`comment=null`). [XML](equipment-comments-dual-history-20261029-01-retest-testng.xml), [підсумок](equipment-comments-dual-history-20261029-01-retest-summary.json), [докази](equipment-comments-dual-history-20261029-01-retest-evidence).
- Після виправлення селектора: контрольне списання — 1 PASS; решта 8 операцій — 2 PASS / 6 FAIL. Разом усі 9 перевірено повторно без технічних помилок. [Контрольний XML](equipment-comments-dual-history-20261029-01-ui-diagnostic-testng.xml), [XML решти операцій](equipment-comments-dual-history-20261029-01-ui-final-testng.xml), [докази контролю](equipment-comments-dual-history-20261029-01-ui-diagnostic-evidence), [докази 8 операцій](equipment-comments-dual-history-20261029-01-ui-final-evidence).
- [Поточні 32 сценарії з походженням кожного результату](equipment-comments-dual-history-20261029-01-final-summary.json), [9 спостережень: API, UI та reload](equipment-comments-dual-history-20261029-01-final-observations.json). Зведення обирає останній фактичний результат за class/method/parameters; первинні невдачі не переписуються. Технічні невдачі відображення не вважаються продуктовими дефектами.
- [Останній framework XML — 142 PASS](equipment-comments-dual-history-20261029-01-framework-testng.xml). Повна компіляція test-compile успішна; після правок UI-клас повторно скомпільовано, останню версію виконано в окремому output. Python-скрипти перевірено py_compile. Повна ERP-регресія не запускалася.

Скриншоти чотирьох станів кожної операції, raw JSON історій та HTML фактичних таблиць збережено у відповідних evidence-каталогах. У первинному evidence також є `Concurrent intervals` із barrier/timing/statuses; конкурентний кейс PASS.

Тестовий код: [API](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentCommentApiTest.java), [UI із 9 параметрами](../../../src/test/java/com/erp/tests/ui/EquipmentCommentUiTest.java), [власна fixture](../../../src/main/java/com/erp/fixtures/EquipmentCommentFixture.java). Suite `equipment-comments` залишається включеним у `equipment` та `regression`. Для точкового відтворення підтримано `-Dequipment.history.operations=WRITE_OFF` або перелік через кому; без цієї властивості запускаються всі 9 операцій.

## TCM та cleanup

- [Production вимога — 190](http://tcm.lab/projects/1?feature=190), [local вимога — 185](http://localhost:18100/projects/1?feature=185): 7 AC; новий AC-07 і TC-EQC-UI-008 активні, UI automation прив'язана. [Production readback](equipment-comments-dual-history-20261029-01-final-prod-metadata-readback.json), [local readback](equipment-comments-dual-history-20261029-01-local-metadata-readback.json).
- Основний фактичний прогін: [production 278](http://tcm.lab/test-runs/278), [local 339](http://localhost:18100/test-runs/339). Зведений поточний результат: [production 279](http://tcm.lab/test-runs/279), [local 340](http://localhost:18100/test-runs/340). У фінальному імпорті звірено readback усіх 15 кейсів і кожен PASS/FAIL; unmatched та outOfScope порожні. [Production результат](equipment-comments-dual-history-20261029-01-final-prod-result-sync.json), [local результат](equipment-comments-dual-history-20261029-01-final-local-result-sync.json).
- Чотири спроби мають 32 + 10 + 1 + 8 = 51 cleanup-маніфест, у кожному `errors=0`; конфігураційних помилок немає. Fixture завершує власні транзитні переміщення, списує й архівує обладнання та GET-перевіряє неактивність власних локацій. Історичні переміщення та залежні категорії переміщеного обладнання залишено для збереження історії. Чужі дані й старі fixture цією перевіркою не змінювалися.

Fetched SHA вище описують прочитаний source snapshot, а не доведену ревізію розгорнутого сервера; висновок ґрунтується на фактичному dev API/UI.
