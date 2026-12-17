# Скасований запит: статус і недоступні рішення

**Чинне групування задач — два імпруви (17.12.2026):** списання/сповіщення/причина SUPERSEDED об’єднані в IMP-EQU-SREQ-LIFECYCLE; віддалена UI-категоризація — окремий IMP-EQU-SREQ-REMOTE-CATEGORY. Фактичні результати й докази нижче збережені як історія перевірки. [Актуальна класифікація та TCM](../../2026-12-17/equipment-service-requests-improvements-r1/report.md).

**Уточнення 17.12.2026:** порівняння категорій скасовано користувачем. Відсутність профільного попередження не є дефектом. Актуальні результати й перелік дефектів — [звіт перевірки закріплення](../../2026-12-17/equipment-service-requests-marking-r1/report.md). Нижче збережена історія попередньої перевірки.

Уточнення користувача 17.12.2026: скасованому запиту достатньо статусу **«Скасовано»** та **недоступних рішень**. Окреме пояснення скасування не потрібне; його відсутність вилучена з продуктових дефектів.

[REQ-EQU-SREQ](../../../REQ-EQU-SREQ.md), AC-05 та стабільний TC-EQU-SREQ-UI-005 оновлено. [34 активні кейси](contract.md), [план ретесту](plan.md). UI-тест cancelledRequestShowsCancelledStatusAndNoDecisions виконує справжнє скасування через badge/confirmation, перевіряє CANCELLED/canDecide=false/canCancel=false, видимий статус і приховані або disabled прийняття/відхилення, повторні GET та контроль. Наявність/відсутність пояснювального тексту не перевіряється. API-003 перевіряє cancel/replay і незалежні рішення.

ERP dev; production ERP не тестується. [Джерела й endpoints](source-and-endpoints.md) походять із поточного сеансу; останній Forgejo fetch не отримав credentials, незмінну невдалу спробу не повторювали. Cached refs/dirty checkout не доводять свіжість розгортання. Продуктовий код не змінюється.

Підтримуваний suite equipment-service-requests, group equipment-service-cancellation-contract. Framework/RegressionSuiteCompletenessTest після Java зміни. Решта 32 кейсів не ретестуються; відкладений API-002 не відновлюється. Нові результати, cleanup та readback обох TCM завершені й звірені; підсумок нижче. Старий UI-005/r5 зберігає історичний FAIL, час і первісну фактичну помилку з поясненням зміни контракту.


## Фактичні результати

**cancellation-r1: 2 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. [TestNG/Allure, API відповіді, screenshots та cleanup](cancellation-r1-results.md), [підсумок](execution-summary.md), [payload нового прогону](run-payloads.md).

| AC / TC | Фактичний результат |
|---|---|
| AC-05 / UI-005 | **PASS**: реальні badge/confirmation скасували request 68. GET=CANCELLED, canDecide=false, canCancel=false. У просторі служби видимий «Скасовано», Прийняти/Відхилити недоступні. Повторний GET скасованого request, перевірені фізичні поля та контроль незмінні. |
| AC-03/05/06/07 / API-003 | **PASS**: cancel/replay/reject/resend/accept збережені. Після скасування replay ACCEPTED відхилено без зміни майна; після прийняття cancel теж відхилено. Валідна причина зберігається, порожня не приймається, незалежні запити/контроль збережені. |

[Скасований запит зі статусом і недоступними рішеннями](screenshots/cancellation-r1/b48b48f3-4a42-43a0-b886-f13a67233c30-attachment.png). Окремий пояснювальний текст не перевіряється ані на наявність, ані на відсутність: користувач його не вимагає.

Фінальний [framework — 193 PASS](framework-results.md), включно з RegressionSuiteCompletenessTest. [Хеші перевірених джерел](tested-source-hashes.md). Продуктовий код не змінювався; PASS отримано після явної зміни вимоги та фактичного UI/API повтору.

## Актуальні дефекти й блокування

Відсутність пояснювального тексту скасування **вилучено з продуктових дефектів**. Залишається **4 групи**:

1. Локаційний редактор обходить обмеження списання free/marked.
2. Не доставляються потрібні сповіщення про запити.
3. Для SUPERSEDED не зберігається причина «Прийнято службою <назва служби>».
4. **Скасована вимога:** попередження категорії поза профілем служби. Не належить до актуальних дефектів.

[Поточні 34 активні кейси](combined-latest-results.md): **26 PASS / 8 FAIL / 0 SKIP** за останніми виконаннями. Решта 32 кейсів цим прогоном не ретестувалася; походження доказів збережене. Прийняті раніше disabled причина, агрегований dashboard, SUPERSEDED і «Видано», виправлені рольові передумови та відкладений API-002 до дефектів не повертаються.

Блокування лишаються лише для залежних переходів/read/invalidation реальних сповіщень за відсутньої доставки відповідно до попередніх доказів. UI-відображення причини SUPERSEDED окремо не перевіряли. Прийнятий сценарій скасування PASS і блокувань не створює.

## Cleanup та історія

Обидва cleanup та globalTeardown **PASS**. 4 власні одиниці equipment і receipts видалено; власні моделі архівовані, категорії видалені, 12 власних локацій/служб архівовані з GET. Requests 65/66/67/68 і equipment після cascade перевірені GET. Cleanup attachments мають errors=0 та retained retired history=[]. Незворотних переміщень не створено, сторонні дані не очищалися, suite sweep вимкнено.

Старий UI-005/r5 в обох TCM має пояснення **ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ**. Збережено FAIL, час, первісну помилку, ідентичність прогону й інші його результати: production/stage-history-classification-TC-EQU-SREQ-UI-005.md.

## TCM

| Запис | Production | Stage |
|---|---|---|
| REQ / AC / 34 активні кейси | [REQ-EQU-SREQ](http://tcm.local/features/230) | [REQ-EQU-SREQ](http://localhost:18100/features/160) |
| Новий cancellation-r1 — 2 PASS | [695](http://tcm.local/test-runs/695) | [367](http://localhost:18100/test-runs/367) |
| Історичний UI-005/r5 з поясненням зміни | [678](http://tcm.local/test-runs/678) | [351](http://localhost:18100/test-runs/351) |

Синхронізація **завершена в обох TCM**: AC-05, документація й UI-005 перечитані; 2 нові PASS та всі 34 поточні executionStatus звірені з фактичними виконаннями. [Production readback](production-all-feature-results-verified.md), [stage readback](stage-all-feature-results-verified.md). Старі прогони не видалено, нових issues не створювали.
