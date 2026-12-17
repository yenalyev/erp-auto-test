# Запити на внутрішнє переміщення батальйонів — dev

Перевірка розпочата 2026-11-24, продовжена 2026-11-25 (Europe/Kyiv).
Стан початкового тестування: перевірки, cleanup, докази й синхронізація TCM виконані.
Після уточнення від 2026-11-25 чинним залишається дефект доступу до вкладки
запитів (403). Створення запиту понад залишок — погоджена очікувана поведінка.

## Уточнення від 2026-11-25

Користувач погодив створення запиту з кількістю, більшою за залишок постачальника.
Попередження не блокує збереження; зменшення залишку після підготовки payload
саме по собі також не блокує запит. Нуль і від'ємні значення відхиляються.
[Поточний контракт AC-05](../../../REQ-BAT-INTERNAL-REQUESTS.md).

Історичні прогони й їхні PASS/FAIL збережено. FAIL TC-BIR-API-005 та
TC-BIR-UI-002 отримані за попереднім контрактом і більше не є підтвердженням
дефекту кількості. Автотести потребують адаптації; нового прогону за уточненим
контрактом немає. [Рішення та TCM](../battalion-internal-requests-contract-update/report.md).

## Контракт і зміни тестів

[Погоджені 8 AC та 14 тест-кейсів](../../../REQ-BAT-INTERNAL-REQUESTS.md).
9 API сценаріїв, 5 UI сценаріїв, підтримуваний suite
`battalion-internal-requests`, реєстрація у `regression.xml`, `relocations.xml`, `ui.xml`.

- [API тести](../../../../src/test/java/com/erp/tests/functional/relocation/BattalionInternalRequestApiTest.java).
- [UI тести](../../../../src/test/java/com/erp/tests/ui/BattalionInternalRequestUiTest.java).
- [Фікстура](../../../../src/main/java/com/erp/fixtures/BattalionInternalRequestFixture.java).
- [Page object](../../../../src/main/java/com/erp/pages/BattalionInternalRequestPage.java).

Усі батьківські локації, батальйони й склади створюються динамічно через ADMIN.
Ізольовано ресурси двох категорій і три користувачі зі scoped grants.
Запитувач не має доступу до inventory постачальника. У звичайному UI потоці
комірнику надано базові права свого складу; TC-BIR-UI-005 окремо перевіряє
лише `location-request.read/create` без `relocation.read`.

ERP frontend: `https://dev.cukerochka.sbs`, backend:
`https://dev.cukerochka.sbs/server`; фактичні URL звірено з логами прогонів.
Production ERP не тестувався.

## Результати та історія

Історичний результат кожного з 14 кейсів за початковим контрактом: **11 PASS / 3 FAIL / 0 SKIP**.
Це зведення окремих реальних прогонів і вибіркових ретестів, а не один
суцільний прогін. У фінальних прогонів configuration failures немає.
[Точне TC → метод → результат → прогін](final-coverage.md).

- Остаточний API ретест: **8 PASS / 1 FAIL / 0 SKIP**, configuration failures немає.
  [Методи, HTTP, конкурентні інтервали та cleanup](api-final-results.md).
- Базовий UI прогін: **1 PASS / 4 FAIL / 0 SKIP**, configuration failures немає.
  За початковим контрактом два FAIL класифікувалися як продуктові (кількість і доступ), два — як помилки нового тесту
  (читання readonly input через text та locator кількості). Обидві тестові
  помилки виправлено. Вибірковий ретест відкриття відправлення — PASS;
  наскрізне створення — PASS після виправлення взаємодії з popup.
  [Початкові UI докази](ui-base-results.md).
  [Ретест відкриття відправлення](ui-retest-results.md),
  [PASS створення, категорії, залишків, постачальників і коментаря](ui-create-final-results.md).
- Framework: **157 PASS / 0 FAIL / 0 SKIP**, зокрема
  `RegressionSuiteCompletenessTest` PASS на остаточному коді.
  [Фінальний framework-прогін](framework-verified-results.md).
- Суміжна регресія: `battalion-relocation-access`, чотири сценарії
  LOCATION/SUBTREE та журналу батальйону — **4 PASS** за останніми результатами.
  TC-BAT-REL-001 PASS у [прогоні r2](battalion-regression-r2-results.md),
  TC-BAT-REL-002/003/004 PASS у [вибірковому ретесті](battalion-regression-retest-results.md).
  Виправлено один locator наявного тесту: точний accessible name вкладки
  не враховував видимий лічильник. Assertions даних/прав не послаблювались.
- Повну ERP-регресію не запускали: зміни обмежені тестовими активами домену;
  продуктовий код не змінювався.

Попередні спроби збережено окремо: [історія 24 листопада](../../2026-11-24/battalion-internal-requests-r1/report.md),
[r3](dev-r3-results.md), [мережева спроба суміжної регресії](battalion-regression-r1-results.md).
Помилки нового cleanup (nullable relocationId та спроба видалити FINISHED
внутрішню історію) виправлено. Мережеві UnknownHost/Connection refused
не класифікуються як продуктові дефекти. Незмінні доведені продуктові
FAIL не перезапускаються заради зеленого результату.

## Погоджена поведінка та чинний дефект

1. **Запит понад залишок зберігається — очікувана поведінка за уточненням від 2026-11-25.** TC-BIR-API-005: постачальник має 10,
   POST batch amount=11 повернув 200 і створив запит №28; після зміни залишку
   до 2 повторне надсилання збереженого payload amount=7 теж повернуло 200,
   запит №29. UI TC-BIR-UI-002 також створив №31 з amount=11 при залишку 10.
   Збереження цих додатних кількостей дозволене. Нуль і від'ємні
   значення відхиляються. Фізичні залишки створення запиту не змінює.
2. **Права запитів не відкривають вкладку без relocation.read.**
   TC-BIR-UI-005: актор має `location-request.read/create` на власному складі,
   API створення та читання доступні, але `/relocations?tab=requests` показує
   403. За погодженим AC-01 користувач із правами запитів має бачити свої запити.
   З базовим `relocation.read` звичайний UI потік доступний.

Скріншоти: [11 при залишку 10](ui-base/screenshots/83acb706-ad63-4fb7-b4c6-d874a60560ba-attachment.png),
[403 за наявності прав запитів](ui-base/screenshots/5f50fca9-9976-4090-af60-82f4f7b47951-attachment.png).

Для дефекту доступу очікувана поведінка не змінилася. Для кількості змінено
погоджений контракт; історичні assertions та результати не перетворюються на PASS
без адаптації автотестів і нового виконання.

## AC → TC → виконання й докази

- **AC-01:** TC-BIR-API-001 `creationPermissionIsScoped` PASS;
  TC-BIR-UI-005 FAIL (403), TC-BIR-UI-001 PASS у фінальному ретесті.
- **AC-02:** TC-BIR-API-002 `suppliersAndSourcesStayInBattalion` PASS:
  обидва напрями вибору, виключення іншого батальйону, атомарна відмова mixed batch.
  TC-BIR-UI-001 PASS: реальний список інших постачальників містить корінь
  свого батальйону та не містить склад/корінь іншого батальйону.
- **AC-03:** TC-BIR-UI-001: відбір категорії та виключення контрольного ресурсу
  PASS у повному сценарії: вибір категорії, пошук ресурсу, контрольний ресурс іншої категорії відсутній.
- **AC-04:** TC-BIR-API-003 `stockIsVisibleWithoutSupplierInventoryGrant` PASS:
  власні 3, постачальник 10, сторонні 99 не видимі; inventory постачальника 403.
  TC-BIR-UI-001 PASS: readonly inputs перевірено за value.
- **AC-05:** історичні TC-BIR-API-005 FAIL і TC-BIR-UI-002 FAIL належать старим очікуванням. Перевищення та підготовлений payload після зменшення залишку тепер дозволені. Документацію кейсів оновлено; поточні автотести потребують адаптації та нового прогону. Фактичні HTTP й ID початкового виконання збережено в API/UI доказах.
- **AC-06:** TC-BIR-API-004 `commentsAndListsPersist` PASS: початковий note,
  наступний коментар, повторний GET і доступ сторін. TC-BIR-UI-001 PASS:
  UI note збережено та повторно прочитано через GET.
- **AC-07:** TC-BIR-API-004/006/007 PASS: вхідні/вихідні, права відповідача,
  обов'язкова причина, збережений DECLINED; send → receive → DONE та точні дельти.
  TC-BIR-UI-003/004 PASS; TC-BIR-UI-005 FAIL.
- **AC-08:** TC-BIR-API-008/009 PASS. Barrier, два прогріті клієнти, збережені
  payload зі спільного snapshot і підтверджене перекриття клієнтських інтервалів.
  Два сумісні запити отримують різні ID, Δstock=0. Два відправлення по 7 з 10
  дають одне успішне відправлення та контрольовану відмову другого, залишок 3.
  Повторні GET підтверджують NEW/SHIPPED та незмінність контрольних ресурсів
  і стороннього батальйону. Клієнтське перекриття не доводить перекриття транзакцій БД.

## Cleanup

Остаточний API cleanup пройшов без configuration failures: власні запити
закриті, переміщення завершені, власні залишки обнулені, локації архівовані
та перевірені повторними GET. FINISHED внутрішня історія зберігається;
її видалення не підтримується контрактом. Власні ресурси переміщені до чинної
категорії й деактивовані, власні порожні категорії видалені.

Для мережевої суміжної спроби підтверджено cleanup 7 локацій і 1 ресурсу:
[POST-власність](regression-r1-ownership-proof.md),
[повторне читання](regression-r1-cleanup-recovery.md).
Дані попередніх спроб фічі прибрані за збереженими успішними POST snapshots;
сторонні дані не видалялися. Cleanup усіх спроб звірено:
API final, UI base, UI retest і UI create final — кожен має 6 локацій та
2 ресурси з GET active=false; r3 — 12 локацій і 4 ресурси з GET active=false.
У суміжному r2 — 28 локацій і 4 ресурси, у ретесті — 21 локація і 3 ресурси
з GET active=false. Фінальні cleanup hooks PASS; внутрішня завершена історія
збережена за контрактом.

## Ревізії SUT та TCM

Повні URL Forgejo, гілки, SHA робочих дерев, отримані/прочитані SHA та
результати fetch наведено в [попередній частині звіту](../../2026-11-24/battalion-internal-requests-r1/report.md#ревізії-sut).
Backend fetch відхилено через credentials, свіжість не підтверджено;
прочитано збережений `87f7f38f6ece9a0eb3863be2dd0144255c912fa5`.
Frontend fetch успішний, прочитано `a691d7b085645e1b56c1f315808a3b0f4338a577`.
Обидва checkout змінені; їх не перемикали й не скидали.

- [Production TCM вимога й AC](http://tcm.local/projects/1?feature=201).
- [Stage TCM вимога й AC](http://localhost:18100/projects/1?feature=199).
- Кейси: `TC-BIR-API-001…009`, `TC-BIR-UI-001…005`, ACTIVE,
  зі стабільними API/UI automation ID та повторним читанням записів.
- [Production фінальний API прогін 368](http://tcm.local/test-runs/368).
- [Stage фінальний API прогін 460](http://localhost:18100/test-runs/460).
- UI base: [prod 369](http://tcm.local/test-runs/369), [stage 462](http://localhost:18100/test-runs/462).
- Ретест відкриття відправлення: [prod 372](http://tcm.local/test-runs/372), [stage 465](http://localhost:18100/test-runs/465).
- Фінальне UI створення: [prod 373](http://tcm.local/test-runs/373), [stage 466](http://localhost:18100/test-runs/466).
- Суміжна регресія r2: [prod 371](http://tcm.local/test-runs/371), [stage 464](http://localhost:18100/test-runs/464).
- Фінальний регресійний ретест: [prod 374](http://tcm.local/test-runs/374), [stage 467](http://localhost:18100/test-runs/467).

У кожному TCM збережено всі 8 AC; кожен має пов'язаний кейс. TC-BIR-UI-001
має primary AC-03, інші його AC явно перелічені в описі та traceability вище.
Остаточний readback вимог, automation IDs, результатів прогонів і статусів
усіх 14 кейсів підтверджено: [production](prod-final-verification.md),
[stage](stage-final-verification.md). Обидва TCM: 8 AC, кожен пов'язаний із кейсом;
14 ACTIVE автоматизованих кейсів; збережені executionStatus початкових прогонів — 11 PASS / 3 FAIL. Для двох кейсів AC-05 ці FAIL є історичними після зміни контракту; вони не означають чинний дефект кількості.
Наведені вище snapshots належать початковому контракту. Поточні тексти AC-05
і двох кейсів після уточнення перевірено окремо:
[production](../battalion-internal-requests-contract-update/prod-after.md),
[stage](../battalion-internal-requests-contract-update/stage-after.md).
[Історичний stage r3](stage-r3-history-verified.md) теж прочитано й звірено:
його результати збережені, а статуси кейсів відображають новіші ретести.

Використано AI API `http://tcm.local` і `http://localhost:18100`, project 1.
MCP-конектори вказували на старі адреси `tcm.lab` / `localhost:8100` і не
використовувалися для записів. Історичні прогони не замінюються новими.

## Кейси TCM

- TC-BIR-API-001: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-001), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-001).
- TC-BIR-API-002: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-002), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-002).
- TC-BIR-API-003: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-003), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-003).
- TC-BIR-API-004: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-004), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-004).
- TC-BIR-API-005: історичний FAIL за попереднім AC-05; очікування уточнено, потрібна адаптація автотесту — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-005), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-005).
- TC-BIR-API-006: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-006), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-006).
- TC-BIR-API-007: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-007), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-007).
- TC-BIR-API-008: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-008), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-008).
- TC-BIR-API-009: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-API-009), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-API-009).
- TC-BIR-UI-001: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-UI-001), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-UI-001).
- TC-BIR-UI-002: історичний FAIL за попереднім AC-05; очікування уточнено, потрібна адаптація автотесту — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-UI-002), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-UI-002).
- TC-BIR-UI-003: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-UI-003), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-UI-003).
- TC-BIR-UI-004: PASS — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-UI-004), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-UI-004).
- TC-BIR-UI-005: FAIL — [prod](http://tcm.local/test-cases/by-test-id/TC-BIR-UI-005), [stage](http://localhost:18100/test-cases/by-test-id/TC-BIR-UI-005).
