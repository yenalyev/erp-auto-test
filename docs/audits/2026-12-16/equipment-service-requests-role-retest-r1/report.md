# Ретест списання та зняття позначки з належними правами

**Чинне групування задач — два імпруви (17.12.2026):** списання/сповіщення/причина SUPERSEDED об’єднані в IMP-EQU-SREQ-LIFECYCLE; віддалена UI-категоризація — окремий IMP-EQU-SREQ-REMOTE-CATEGORY. Фактичні результати й докази нижче збережені як історія перевірки. [Актуальна класифікація та TCM](../../2026-12-17/equipment-service-requests-improvements-r1/report.md).

**Уточнення 17.12.2026:** порівняння категорій скасовано користувачем. Відсутність профільного попередження не є дефектом. Актуальні результати й перелік дефектів — [звіт перевірки закріплення](../../2026-12-17/equipment-service-requests-marking-r1/report.md). Нижче збережена історія попередньої перевірки.

**Поточний підсумок: 36 активних кейсів, 28 PASS / 8 FAIL; задачі згруповано у 2 імпруви, фактичні розбіжності ще не виправлені.**

**Уточнення скасування 17.12.2026:** для скасованого запиту достатньо статусу «Скасовано» та недоступних рішень. Окреме пояснення не потрібне, його відсутність вилучена з дефектів. [Актуальний контракт і ретест](../../2026-12-17/equipment-service-requests-cancellation-r1/report.md). Нижче також збережені історичні підсумки попереднього етапу.


**Поточний підсумок: 34 активні кейси, 25 PASS / 9 FAIL, 5 груп продуктових дефектів; UI-006 та API-003 — PASS.**

**Уточнення причини 17.12.2026:** для порожньої причини достатньо disabled кнопки; окремий текст валідації не потрібен. Відсутність цього тексту вилучена з дефектів. [Актуальний контракт і ретест](../../2026-12-17/equipment-service-requests-rejection-r1/report.md). Історичні очікування й результати нижче не переписують факти виконання.


**Поточний підсумок після прийняття dashboard: 34 активні кейси, 24 PASS / 10 FAIL, 6 груп дефектів. UI-013 — PASS.**

**Уточнення dashboard 17.12.2026:** агрегований блок «Нові запити на майно: N» з переходом до списку прийнято. Окремі картки не потрібні; їх відсутність не є дефектом або блокуванням. [Актуальний контракт і UI-ретест](../../2026-12-17/equipment-service-requests-dashboard-r1/report.md). Нижче також збережений історичний стан попереднього етапу.


**Історичний підсумок попереднього ретесту 17.12.2026: 34 активні кейси, 23 PASS / 11 FAIL.** Нижче також збережені історичні підсумки цього етапу.

**Уточнення користувача 17.12.2026:** SUPERSEDED прийнято; причина має бути «Прийнято службою <назва служби>». Напис «Видано» для ISSUED прийнято. Попередні висновки про неправильний статус/напис більше не актуальні. [Нові очікування й ретест](../../2026-12-17/equipment-service-requests-superseded-r1/report.md); первісні результати нижче збережені як історія.


**Актуальний scope:** надсилання без обраної служби відкладено користувачем і не є дефектом або блокуванням. TC-EQU-SREQ-API-002 вилучено з активної автоматизації; історичний FAIL збережено. [Поточний підсумок](../equipment-service-requests-scope-r1/report.md): **34 активні кейси, 22 PASS / 12 FAIL**, 8 груп продуктових дефектів. Старі підсумки нижче описують стан попереднього етапу.


ERP **dev**, 16.12.2026, Europe/Kyiv. [План і scope](plan.md), [35 кейсів і чинні AC](contract.md), [попередній звіт](../equipment-service-requests-completion-r1/report.md). Цей прогін уточнює лише рольові висновки; бізнес-обмеження AC-10/11 не скасовані.

## Передумови та очікування

Усі локації, служби A/B, користувачі й одиниці створені динамічно. Перед мутаціями API effective permissions підтверджує потрібні grants та їх відсутність у негативних акторів; доказ **Role prerequisites**.

| AC / TC / метод | Виправлена передумова та перевірки |
|---|---|
| AC-10 / API-011 / onlyMarkingServiceCanRemoveItsMark | B має decide B і update/read на фізичній target, але не service.manage: відмова й незмінність. A має decide A та update/read/service.manage на target: multipart serviceId=null, GET позначки й фізичних полів, контроль, повернення у free A/B. |
| AC-11 / API-020 / administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment | A має decide A та update/read саме на фізичній target. ADMIN free та A marked: PUT RETIRED/comment, повторні GET, змінюються лише status/похідний state. Позначка A, решта полів і контроль незмінні; перед cleanup власні одиниці відновлюються AVAILABLE із GET. |
| AC-11 / API-010 / locationEditorCannotWriteOffFreeOrMarkedEquipment | Редактор target має equipment.update, але не service.manage й decide A. Очікувана відмова списання free/marked збережена; несподіваний RETIRED відновлюється ADMIN перед cleanup. |
| AC-08/09/10 / API-004 / notMineIsPrivateAndClaimChangesOnlyService | Близька регресія позначки, особистого «Не моє», повернення та незмінності фізичних полів/контролю. |
| AC-13 / API-006 / scopedRolesCannotCrossLocationOrService | Близька регресія ізоляції ролей, чужих локацій/служб та anonymous. |

Повний префікс TC: `TC-EQU-SREQ-`. Виправлений позитивний API-011 не доводить заборону B з делегованим адміністративним manage; B у цьому сценарії такого права не має. Додавання спеціального grant не доводить доступність зняття лише за decide служби без прав на фізичну локацію. Ці межі явно збережені в TCM-кейсі; бізнес-вимога щодо відповідальної служби лишається чинною.

## Помилки тестів і продуктові дефекти

Історичні **API-011/r2** та **API-020/completion-r1** мали неповні передумови. Перший не надав A equipment.service.manage на фізичній локації; другий надав equipment.update на службу A замість фізичної локації. Попередні 400/403 не доводять відповідні продуктові дефекти. Позитивні сценарії повторені з належними правами окремим прогоном: **обидва PASS**. Попередні висновки про неможливість списання/зняття позначки авторизованою A відкликано як помилки передумов тестів, а не продуктові дефекти.

У production і stage TCM первісні FAIL позначені **ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ**. Збережені статус FAIL, початковий executedAt, первісна помилка, ідентичність прогону та всі інші його результати. Докази: `production-history-classification-TC-EQU-SREQ-API-011.md`, `production-history-classification-TC-EQU-SREQ-API-020.md` та відповідні `stage-*.md`.

API-010 повторює початковий негативний сценарій без послаблення очікування. Його результат дозволяє відокремити реальний обхід правила списання від помилкового позитивного 403. Решта відомих розбіжностей зі сповіщеннями, SUPERSEDED і UI не ретестуються цим scope; історичні докази збережені у попередніх звітах.

## Джерела та середовища

[Endpoint і SUT metadata](source-and-endpoints.md): frontend dev=200, анонімний API=401, обидва TCM endpoints=200. Production ERP не тестувався. Останні прочитані cached refs: backend `3a7351663a3a5d83e8066a1ad18fc08bbe2e0176`, frontend `7dcd16e0fed1d145671253ff2188378ebc8f2cf5`. Попередній Forgejo fetch відхилений через Authentication failed; незмінну невдалу спробу не повторювали. Dirty checkout не перемикався; свіжість refs і версія розгортання не підтверджені. Продуктовий код не змінювався.

Підтримуваний suite **equipment-service-requests**, group **equipment-service-role-retest**. Після зміни Java-коду — framework suite та RegressionSuiteCompletenessTest. Повна ERP-регресія не запускалась; інші 30 кейсів фічі зберігають походження з попередніх виконань.


## Фактичні результати

Прогін **role-r1: 4 PASS / 1 FAIL / 0 SKIP**, configuration failures **0**; усі п'ять cleanup та globalTeardown **PASS**. Maven exit=1 відповідає доведеному продуктовому FAIL API-010, а не помилці компіляції чи середовища. Доказ: [TestNG/Allure, відповіді, effective grants і cleanup](role-r1-results.md), [підсумок](execution-summary.md), [фактичний payload нового прогону](run-payloads.md).

| TC | Фактичний результат | Доказ |
|---|---|---|
| API-011 | **PASS**: B без manage отримує відмову; A з належними update/read/manage знімає власну позначку. Одиниця 4049 на локації 17939: service A=17942 → null, AVAILABLE/ISSUED і фізичні поля незмінні; повернулася у free A/B; контроль 4050 незмінний. | Role prerequisites, Edit service, Unmark role readback у role-r1-results. |
| API-020 | **PASS**: ADMIN free 4042 і A marked 4043 отримали 200 та GET=RETIRED; фізична локація 17921 незмінна, у marked збережено службу A=17924. Решта полів і контроль 4044 незмінні. Обидві власні одиниці відновлені AVAILABLE з GET до cleanup. | Role prerequisites, Write-off by marking service, Write-off role readback. |
| API-010 | **FAIL — продуктовий дефект**: локаційний редактор має update target, не має service.manage і decide A. Для free і marked повернулося 200 замість відмови; GET підтвердив RETIRED. Перед cleanup обидві власні одиниці відновлені ADMIN. | Effective Role prerequisites, Write-off by location marked=false/true та чотири незалежні soft assertion failures. |
| API-004 | **PASS**: особисте приховування, повернення, claim, контроль і фізичні поля. | Фактичний результат і cleanup у role-r1-results. |
| API-006 | **PASS**: scoped creator/decider, чужі локації/служби й anonymous; контроль незмінний. | Create requests/Decisions і фактичний результат у role-r1-results. |

Фінальний [framework — 193 PASS / 0 FAIL / 0 SKIP](framework-results.md), зокрема RegressionSuiteCompletenessTest. [Хеші перевіреного Java-коду й suites](tested-source-hashes.md). Інші 30 кейсів не ретестовано; [поточні 35 кейсів із походженням](combined-latest-results.md): **22 PASS / 13 FAIL / 0 SKIP**. AC-10 та AC-11 в цілому лишаються FAIL через інші підтверджені розбіжності; PASS рольових позитивів не закриває їх повністю.

## Cleanup

Цей прогін не створював незворотних переміщень. Видалено **11 власних одиниць** і їх receipts; власні моделі архівовані, категорії видалені, **30 власних локацій/служб** архівовані з GET, тестові актори disabled, рольові сесії відновлені. Request 52 та owned equipment після каскадного видалення перевірені GET. У всіх Service request cleanup та Equipment quantity cleanup **errors=0**, retained retired history=[] для кожного сценарію. Жодних чужих даних не очищали; suite sweep вимкнено. Раніше retained історія переміщень з інших прогонів не змінювалася.

## TCM

Вимоги/AC збережені за чинним бізнес-контрактом, передумови кейсів API-011/020 уточнені без дублювання стабільних ID. Історичні помилкові FAIL позначені окремо; нове виконання опубліковане новим прогоном з remoteRunId equipment-service-requests-dev-20261216-role-r1.

| Запис | Production TCM | Stage TCM |
|---|---|---|
| REQ / 14 AC / 35 кейсів | [REQ-EQU-SREQ](http://tcm.local/features/230) | [REQ-EQU-SREQ](http://localhost:18100/features/160) |
| Новий role-r1, 4 PASS / 1 FAIL | [691](http://tcm.local/test-runs/691) | [363](http://localhost:18100/test-runs/363) |
| Історичний API-011, FAIL з поясненням помилки тесту | [675](http://tcm.local/test-runs/675) | [348](http://localhost:18100/test-runs/348) |
| Історичний API-020, FAIL з поясненням помилки тесту | [684](http://tcm.local/test-runs/684) | [356](http://localhost:18100/test-runs/356) |

Виправлений ретест погодженого scope завершений. Продуктовий код не виправляли; зовнішні issues не створювали. Залежні переходи/read/invalidation сповіщень залишаються заблокованими відсутністю доставки за попереднім прогоном; вони не є предметом цього рольового ретесту.


Синхронізація **завершена в обох TCM**. Перечитано уточнені визначення 35 кейсів, фактичні 5 результатів нового прогону й усі 35 поточних executionStatus: **22 PASS / 13 FAIL / 0 SKIP**. [Production readback](production-all-feature-results-verified.md), [stage readback](stage-all-feature-results-verified.md), [прямі посилання на кожен кейс](tcm-case-links.md). Чотири readback історичної класифікації підтвердили незмінність FAIL/часу/прогону та первісних помилок.
