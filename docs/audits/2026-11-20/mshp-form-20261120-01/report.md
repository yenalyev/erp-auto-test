# Списання МШП — зміни форми, dev, 20.11.2026

ERP dev: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. Час Europe/Kyiv. Production ERP не тестувався.

**Стан продукту:** усі три запитані зміни підтверджені в реальному UI створення й редагування. Нові перевірки фічі: **13 PASS / 0 FAIL / 0 SKIP**, 7 стабільних TC, 6 AC. Дефектів ERP у перевіреному scope не виявлено. Поточні результати всіх16 кейсів фічі та регресії PASS; це індекс останніх реальних виконань, а не окремий вигаданий прогін.

**Статус роботи агента: частково виконано.** Тестування, регресія, перевірки коду, докази та cleanup завершені. Production TCM недоступний через DNS tcm.lab; синхронізація туди лишається невиконаною. Local TCM відновлено; вимоги/кейси та всі фактичні прогони синхронізовані з readback.

## AC → TC → метод → результат і доказ

Усі перевірки були заплановані перед виконанням. Повні ID мають префікс TC-MSHP-FORM-. Клас [LowValueWriteOffFormChangesTest](../../../../src/test/java/com/erp/tests/ui/LowValueWriteOffFormChangesTest.java).

- **AC-01 → UI-001 → removedPartyFieldsAreAbsent: PASS ×2** (create/edit). Відсутні editable inputs учасників та підписи Видав, Прийняв, обидва Звання. Реальні переходи, скріншоти перед assert. [Форма](form-filled.png).
- **AC-02 → UI-002 → reasonIsRequired: PASS ×2.** Окреме видиме поле з точним підписом Причина списання. Валідна кількість і порожня/пробільна причина не створюють POST/PUT, журнал і залишки незмінні; непорожнє значення дозволяє підтвердження. **API-001 → missingReasonIsRejectedAtomically: PASS ×3** (відсутнє/порожнє/пробільне reason), HTTP400, без нових ID та зміни запасів.
- **AC-03 → UI-003 → notesLabelReplacesComment: PASS ×2.** Точний label Примітки пов’язаний із textarea, Коментар відсутній; при редагуванні значення збігається з повторним GET comment підготовленого запису.
- **AC-04 → UI-004 → reasonAndNotesPersistThroughUi: PASS.** Через UI створено1.5 із15 із різними причиною й багаторядковими примітками; фактичний POST, GET, reopen підтверджують обидва значення. UI змінює лише ці метадані, PUT/GET підтверджує нові тексти; запас13.5 не списується повторно, контроль B18. Скасування повертає15. API-ключ не вигадувався: reason підтвердили валідація dev і реально розгорнутий bundle, потім фактичний UI payload.
- **AC-05 → API-002 → concurrentMissingReasonsCannotDebitStock: PASS.** Два запити без причини отримали400/400; точні залишки й журнали A/B незмінні. Barrier і клієнтське перекриття перевірені.
- **AC-06 → API-003 → concurrentValidReasonsPreserveBalances: PASS ×2.** Сумісні3+3 із15: початкові409/200; після GET підтверджено лише один успіх і запас12, повторено лише відхилений запит →200; кінцеві два записи, точні різні reason/comment, запас9. Конфліктні10+10:200/409, один запис, запас5. Контроль B18 незмінний. GET кожного прийнятого запису; скасування відновлює15. [Інтервали та persisted state](concurrency-proof.json). Клієнтське перекриття доведене; перекриття транзакцій БД не доводиться.

Повні фактичні [виконання, статуси й параметри](mshp-form-dev-20261120-02/results.json), [TestNG](mshp-form-dev-20261120-02/testng.xml), [redacted HTTP/GET/UI/cleanup докази](mshp-form-dev-20261120-02/evidence/).

## Регресія та історія прогонів

- **01, початкова спроба: 0 PASS / 0 FAIL / 20 SKIP**, configuration failures6: три setup і три cleanup. Це помилки тестових fixtures, не результати ERP-сценаріїв. Старий write-off payload без reason відхилено400; cleanup не відкрив інвентаризацію без нового enum reason. Після звірки реального dev контракту fixtures виправлені. Власні залишкові артефакти прибрані окремим recovery. [Результати01](mshp-form-dev-20261120-01/results.json), [TestNG01](initial-testng.xml), [cleanup recovery](initial-cleanup-recovery.md).
- **02, підтримуваний low-value-write-off-form suite: 24 PASS / 2 FAIL / 0 SKIP**, configuration failures0; усі3 cleanup PASS. Фіча13/13 PASS. Регресія11PASS/2FAIL: два FAIL — застарілий bytecode LowValueWriteOffTest, який ще звертався до low-value-write-off-description або не заповнював reason. Перевірка javap встановила причину; вихідний код повторно скомпільовано в окремий build. Очікування не послаблювалися.
- **03, вибірковий ретест двох UI-регресій: 2 PASS / 0 FAIL / 0 SKIP**, configuration failures0, cleanup PASS. [Результати03](mshp-form-ui-retest-20261120-03/results.json), [TestNG03](mshp-form-ui-retest-20261120-03/testng.xml). Запуск -Dtest не завантажує suite listeners; імпорт результатів явний.
- **Фінальний framework03: 145 PASS / 0 FAIL / 0 SKIP**, configuration failures0; allRunnableErpTestsAreRegisteredInRegressionSuite PASS. [TestNG](framework-final-testng.xml), [структурований підсумок](framework-final-results.json). Виконаний на точних фінальних compiled classes; після нього Java-код не змінювався.

Регресія охопила multi-resource дробові дельти/GET/скасування (TC-MSHP-API-003), явну партію та повернення (API-005), динамічні права Бухгалтера й актора без права (API-008), same-day edit/невалідну дельту/чужу локацію (API-009), FIFO API та UI4/6/10 із10 (API-010/UI-011), попартійний UI edit (UI-012), кнопку/валідацію/скасування (UI-005) і наскрізне UI-створення (UI-007). Останні два PASS у03 замінюють лише поточний висновок; їхні історичні FAIL02 збережені. [Індекс останніх реальних результатів16 TC](latest-result-index.json).

## Реалізація тестових активів

- [LowValueWriteOffPage](../../../../src/main/java/com/erp/pages/LowValueWriteOffPage.java): новий стабільний reason testid, notes через пов’язаний label, відсутність учасників за input names і точними labels. InputField не має label association для reason, тому його label перевіряється окремо від testid; тест не залежить від CSS-ланцюжків.
- [LowValueWriteOffFixture](../../../../src/main/java/com/erp/fixtures/LowValueWriteOffFixture.java): реальний reason/comment payload без actors; синхронізовано тільки tracking після HTTP, не конкурентні запити; manifest зберігається також окремо за marker, щоб класи не перезаписували облік чужого fixture.
- [InventoryProcessRequest](../../../../src/main/java/com/erp/models/request/InventoryProcessRequest.java) і [InventoryFixture](../../../../src/main/java/com/erp/fixtures/InventoryFixture.java): підтверджений у dev bundle PARTIAL_RECOUNT для часткового переобліку власних нульових рядків. Це виправлення підготовки/cleanup, не зміна ERP.
- [LowValueWriteOffTest](../../../../src/test/java/com/erp/tests/ui/LowValueWriteOffTest.java): API-контроль reason замість прибраних учасників; старі UI005/UI007 використовують валідну причину й нові Примітки. [FIFO/UI edit](../../../../src/test/java/com/erp/tests/ui/LowValueWriteOffEditTest.java) виконаний із тією самою оновленою fixture.
- Новий клас зареєстрований у low-value-write-off, ui та regression; створено підтримуваний [domain suite форми](../../../../src/test/resources/suites/low-value-write-off-form.xml), оновлено чинний runner. Перевірка повноти suite PASS. Продуктові tk/tk-ui не редагувалися.

Повторюваний повний запуск з новим RunId:

```powershell
.\scripts\run_low_value_write_off_dev.ps1 -Suite low-value-write-off-form -RunId mshp-form-dev-NEW
```

У01 була повна компіляція, у02 — повторна test-compile628 main/429 test файлів; уточнені page/test та фінальний старий UI-клас скомпільовані javac21 на отриманому classpath, тоді виконано підтримуваний surefire suite/вибірковий ретест. Одноразових XML немає. Python скрипти синтаксично перевірені py_compile. Для cleanup додано reason у InventoryProcessRequest та PARTIAL_RECOUNT у спільний InventoryFixture; реальні відкриття/закриття інвентаризації й видалення нульових рядків підтверджені cleanup та recovery. Окремий повний inventory suite не запускався.

## Cleanup

Початкові3 fixture:9 локацій/12 ресурсів підтверджено recovery лише за точними ID/іменами успішних відповідей01; перед мутаціями operations/receives порожні й усі stock0. Нульові рядки прибрані, GET active=false перевірені. [Доказ](initial-cleanup-recovery.md), [вихідні manifest](initial-recovery/).

У02 всі3 cleanup PASS; у03 cleanup PASS. Видалені власні списання з GET404, власні надходження відкочені, нульові рядки прибрані, власні ресурси та локації архівовані з повторними GET. Створені рольові користувачі деактивовані й перевірені GET. Окремі marker manifests з operations={} і receives={} збережені в evidence-каталогах кожного прогону. Неприбраних артефактів цих виконань немає. Фіксовані ID локацій і OWNER_1 не використовуються; масовий sweep вимкнений.

## Джерела SUT і межі висновку

Fetch origin успішний для tk/tk-ui. Обидва робочі дерева містять сторонні зміни; checkout/ff не виконано, stash/reset/history rewrite не застосовувалися. Локальні develop мають0 комітів поза origin/develop.

- tk: codex/planerka; HEAD6a68b563ff5365ac38b79e34ad2c56f1e898ae7b,102 dirty paths; прочитаний remote e135111830cb2f6f9d4a34700df91d83942a075a.
- tk-ui: codex/planerka; HEAD06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9,78 dirty paths; прочитаний remote077c4e3e165461cf0c68d9b82929bbb4653daa46.

Робочий HEAD не дорівнює remote; свіжість checkout не заявляється. Прочитаний origin/develop ще не містить змін, але реально розгорнутий dev API й публічний bundle index-XsH6OQ6G.js уже містять reason та нову форму. SHA розгорнутого backend невідомий. [Фактичний клієнтський контракт](deployed-contract.md) і реальні API/UI докази визначають реалізацію; джерело очікувань — запит користувача. [Вимога](../../../REQ-MSHP-FORM.md).

Повна ERP-регресія, експорт/друк, застарілі записи попередніх днів і нові бізнес-ліміти причини поза цим scope. Максимум1000 у bundle — реалізаційна межа; користувач її не задавав, тому нового бізнес-assert на цей ліміт немає. Рольова матриця ширша за Бухгалтера/актора без права не повторювалась.

## TCM

Local http://localhost:18100, project1: спочатку backend перезапускався через зупинений наявний PostgreSQL. Запущено tcm-local-postgres-1 без зміни даних/конфігурації; обидва сервіси healthy. Вимога [REQ-MSHP-FORM189 і7 кейсів](http://localhost:18100/features/189) збережена й перечитана; також оновлені3 зачеплені кейси REQ-MSHP. Автоматизація активна, stable IDs збережені. [Readback вимог/кейсів/прогонів](local-tcm-verified.json). Дочірні прогони: [406 — початкові6 SKIP](http://localhost:18100/test-runs/406), [407 —7 PASS кейсів фічі](http://localhost:18100/test-runs/407). Батьківська регресія: [408 — початкові7 SKIP](http://localhost:18100/test-runs/408), [409 —7 PASS/2 FAIL тестової збірки](http://localhost:18100/test-runs/409), [410 —2 PASS ретест](http://localhost:18100/test-runs/410). Імпорти matched для всіх переданих ID, unmatched/outOfScope0; run statuses прочитані й звірені. [Фінальне окреме читання16 кейсів і5 прогонів](local-tcm-final-readback.json) підтверджує останні PASS та automation links. До REQ-MSHP додано вузьке уточнення поточної форми, AC батьківської вимоги не змінені.

Production http://tcm.lab: MCP fetch failed, прямий GET — Errno11001 getaddrinfo failed. Вимоги/кейси/результати цього виклику в production не збережені. [Конкретне блокування й команда продовження](production-tcm-blocker.md), [підготовлені вимоги/кейси](tcm-pending-payload.json). Умова завершення повного циклу — відновити production DNS/доступ і застосувати pending з readback. Непідтверджених production PASS немає.
