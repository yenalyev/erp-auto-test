# Classification evidence

```json
{
  "acs": [
    {
      "key": "AC-01",
      "text": "Уточнення користувача 16.12.2026: кожна одиниця майна має окремий запит. Керівник локації через «Редагувати вибране» надсилає N незалежних запитів на N вільних одиниць одній службі; у кожного власний унікальний номер, статус «Новий» і коментар. Рядок майна показує бейдж саме свого запиту; сторінка не змінюється. Це уточнення має пріоритет над агрегатною моделлю в оригінальному описі нижче."
    },
    {
      "key": "AC-02",
      "text": "Майно зі службою або активним запитом виключається зі зведення й кількості; якщо все непридатне, список служби disabled із поясненням. «Не змінювати» не створює запиту, інші зміни зберігаються."
    },
    {
      "key": "AC-03",
      "text": "Попередня відмова цієї служби дає попередження без блокування повторного надсилання. Категорії майна з категоріями служби не порівнюються; профільне попередження не потрібне. Служба самостійно проставляє власні категорії після закріплення майна."
    },
    {
      "key": "AC-04",
      "text": "Запит адресується одній обраній службі. Одна одиниця має не більше одного активного запиту й однієї позначки служби."
    },
    {
      "key": "AC-05",
      "text": "Локація скасовує окремий запит, поки він Новий. Скасований запит має видимий статус Скасовано (CANCELLED), прийняття та відхилення недоступні. Окремий текст пояснення скасування не потрібен. Після рішення скасування недоступне."
    },
    {
      "key": "AC-06",
      "text": "Рішення зберігається незалежно для кожного запиту/одиниці. Для відмови обов'язкова причина: за порожньої причини кнопка збереження неактивна, окремий текст валідації не потрібен. Прийнята одиниця отримує позначку; відхилена залишається вільною з особистим Не моє та причиною у таблиці локації. Збереження всіх рішень разом не вимагається."
    },
    {
      "key": "AC-07",
      "text": "Кожен запит має власний статус Новий, Прийнято, Відхилено, Скасовано або Закрито (SUPERSEDED). Якщо одиницю активного запиту A позначила інша служба B, запит A стає SUPERSEDED з причиною «Прийнято службою <назва B>». Моє своєї служби приймає саме її запит; сусідні запити не змінюються. Спільні На розгляді/Частково не потрібні."
    },
    {
      "key": "AC-08",
      "text": "Служба бачить вільне майно всіх локацій із пошуком та фільтрами локації/типу. «Моє» працює для рядка й вибраних. Для позиції свого запиту замість «Не моє» доступне «Відхилити в запиті»."
    },
    {
      "key": "AC-09",
      "text": "«Не моє» особисте для служби: майно приховане лише в неї, доступне у «Показати «Не моє» (N)» напівпрозоро; «Повернути в список» знімає приховування. Інші служби та локація бачать вільне майно."
    },
    {
      "key": "AC-10",
      "text": "Позначка не змінює фізичну локацію, власника, відповідального, стан і фізичний статус майна. У таблиці локації використовується похідний state: для ISSUED напис «Видано» є коректною погодженою поведінкою. Позначене й власне майно разом входять у Майно служби, лічильники, Де майно служби та фільтри. Зняти позначку може тільки відповідна авторизована служба; після цього майно вільне. Служба з equipment.update на себе може через UI призначити свою категорію позначеному віддаленому майну без equipment.update на фізичну локацію; фізичні дані й контроль незмінні."
    },
    {
      "key": "AC-11",
      "text": "Позначене майно списує тільки відповідна служба; вільне — тільки адміністратор. При переміщенні майна A на локацію B, коли B стає власником, позначка A автоматично знімається. Уточнення користувача: відповідальна служба може змінитися A → B на тій самій локації; фізичне переміщення не є передумовою."
    },
    {
      "key": "AC-12",
      "text": "Сповіщення лише в дзвіночку: новий запит/скасування — усім користувачам робочого простору служби; рішення/«Моє» з запиту — керівнику локації. Ініціатор не отримує сповіщення; самостійні «Моє»/«Не моє» й зняття позначки не сповіщають. Після рішення повідомлення колег неактуальні. Переходи й тексти відповідають оригінальному опису. На dashboard у Потребує уваги показано єдиний агрегований блок «Нові запити на майно: N» з посиланням «Розглянути» до списку запитів служби. Окремі картки кожного запиту не потрібні."
    },
    {
      "key": "AC-13",
      "text": "Права перевіряються на API: локація створює/скасовує тільки свої запити; служба вирішує тільки адресовані їй запити. Чужі локації/служби та anonymous не обходять ізоляцію."
    },
    {
      "key": "AC-14",
      "text": "Застарілий snapshot не спричиняє часткового запису: якщо майно вже у запиті/зі службою, створення відхиляється з назвою майна й номером запиту. Якщо майно активного запиту A позначила інша служба B, запит A закривається як SUPERSEDED з причиною «Прийнято службою <назва B>». Replay рішення A не змінює позначку B або причину. Конкурентні створення/позначки зберігають інваріанти; контрольні сутності незмінні."
    }
  ],
  "cases": [
    {
      "id": "TC-EQU-SREQ-API-001",
      "ac": "AC-01",
      "title": "Окремий запит для кожної одиниці масового вибору",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#threeUnitsCreateThreeIndependentRequests",
      "steps": "Актуальна вимога, підтверджена користувачем 16.12.2026: окремий запит на кожну одиницю. Реальний POST {serviceId,comment,equipmentIds:[a,b,c]} створює три незалежні NEW з унікальними ID, власним equipmentId, спільною адресованою службою та коментарем. GET кожного request і незмінність майна/контролю.",
      "expected": "Три одиниці дають три унікальні NEW, кожен має свій equipmentId, обрану службу й коментар. GET списку/кожного запиту узгоджені. Бізнес-поля майна й контроль незмінні."
    },
    {
      "id": "TC-EQU-SREQ-API-003",
      "ac": "AC-06",
      "title": "Скасування, відмова з причиною та повторне надсилання",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancelRejectResendAndAcceptPersist",
      "steps": "Arrange→cancel→replay→reject(reason)→preview→resend→accept; payload decisions {items:[{id,version,decision,reason}]} із GET snapshot. Повторні GET статусів, незмінність контролю, бізнес-полів та особистий Не моє.",
      "expected": "CANCELLED не приймається; blank reason відхиляється без змін; REJECTED зберігає причину й особисте Не моє; повторний запит дозволений; ACCEPTED ставить лише позначку й більше не скасовується."
    },
    {
      "id": "TC-EQU-SREQ-API-004",
      "ac": "AC-09",
      "title": "Особисте «Не моє», повернення та позначка без зміни майна",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#notMineIsPrivateAndClaimChangesOnlyService",
      "steps": "Не моє і повернення ізольовані між A/B. Моє без запиту прибирає майно зі вільного списку обох служб, змінює лише службу. Повтор claim іншою службою контрольовано відхиляється. Контроль двох локацій незмінний.",
      "expected": "Не моє приховує лише для A; B бачить вільну одиницю; повернення відновлює A. Позначка A змінює лише службу, B не може її перехопити; контроль незмінний."
    },
    {
      "id": "TC-EQU-SREQ-API-005",
      "ac": "AC-14",
      "title": "Застарілі preview і рішення не дають часткового запису",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#stalePreviewAndDecisionCannotPartiallyPersist",
      "steps": "Збережений preview→інша служба позначила одну одиницю→replay POST на дві одиниці. Жодного нового запиту/часткового запису. Застаріле рішення не переписує прийнятий стан; GET request/equipment/control.",
      "expected": "Конфліктний POST не створює жодного запиту; після прийняття stale рішення відхиляється. GET усіх записів і контролю підтверджує атомарність."
    },
    {
      "id": "TC-EQU-SREQ-API-006",
      "ac": "AC-13",
      "title": "Ізоляція прав локації, служби та неавторизованого читання",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#scopedRolesCannotCrossLocationOrService",
      "steps": "Два власні актори: creator тільки на target і decider тільки на A. Creator не створює запит із control та не приймає його; decider приймає A, не B. Anonymous не читає деталі. GET усіх сусідів та request після відмов.",
      "expected": "Creator створює лише для власної локації та не приймає; змішаний вибір відхиляється атомарно. Decider A приймає A, не змінює B; anonymous не читає. GET підтверджує ізоляцію."
    },
    {
      "id": "TC-EQU-SREQ-API-007",
      "ac": "AC-14",
      "title": "Конкурентні запити й позначки мають одного переможця",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentRequestsAndClaimsHaveOneWinner",
      "steps": "Реальні конкурентні HTTP через barrier з прогрітою сесією: create проти create і claim A проти B на один snapshot. Рівно один успіх; controlled loser; повторні GET одного активного запиту/служби і контролю. HTTP overlap не доводить overlap транзакцій БД.",
      "expected": "У кожній парі конфліктних HTTP є перекриття, один успіх і контрольована відмова другого. Зберігається один активний запит або одна позначка; контроль незмінний."
    },
    {
      "id": "TC-EQU-SREQ-API-008",
      "ac": "AC-07",
      "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimAcceptsRequestAndHideCannotBypassRejectionReason",
      "steps": "Моє на одиниці активного запиту приймає саме цей запит. Не моє на одиниці запиту відхиляється без причини; інша одиниця/запит незмінні; прийнятий request не скасовується.",
      "expected": "Не моє без причини не закриває активний запит. Моє приймає тільки відповідний запит; canCancel=false; сусідній запит й одиниця незмінні."
    },
    {
      "id": "TC-EQU-SREQ-API-009",
      "ac": "AC-12",
      "title": "Новий запит сповіщає всіх користувачів простору служби",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#newRequestNotifiesEveryServiceWorkspaceUser",
      "steps": "Два власні користувачі служби A мають decide/read у workspace. ADMIN надсилає новий запит. Обидва повинні отримати browser notification з request_id; підписка не вимагається контрактом. Readback після 15 с, незмінність майна. Перевіряє лише new-request частину сповіщень; подальші події окремо.",
      "expected": "Обидва користувачі служби отримують по одному сповіщенню про створений запит з request_id і переходом до розгляду. Перевіряється лише подія new-request."
    },
    {
      "id": "TC-EQU-SREQ-API-010",
      "ac": "AC-11",
      "title": "Локаційний редактор не списує вільне та позначене майно",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "steps": "Локаційний editor з equipment.update на власній target не є службою. Не може списати вільне та позначене службою A майно. Реальний PUT /status {status:RETIRED,comment}. Soft asserts з GET: очікувані відмови не змінюють майно. Якщо продукт прийняв, ADMIN відновлює тільки власну одиницю перед receipt cleanup.",
      "expected": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup."
    },
    {
      "id": "TC-EQU-SREQ-API-011",
      "ac": "AC-10",
      "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark",
      "steps": "Позначити одиницю A на фізичній target. B має decide B і update/read на target, але effective equipment.service.manage=false: multipart edit serviceId=null відхилено, GET незмінний. A має decide A та update/read/service.manage на target, effective права підтверджені API: той самий multipart edit успішний. GET лише service=null, фізичні поля й контроль незмінні, free A/B містять одиницю. Старий 400 A без manage — помилка передумови. Не перевіряє B з делегованим адміністративним manage.",
      "expected": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B."
    },
    {
      "id": "TC-EQU-SREQ-API-012",
      "ac": "AC-10",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "steps": "Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.",
      "expected": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний."
    },
    {
      "id": "TC-EQU-SREQ-API-013",
      "ac": "AC-14",
      "title": "Сумісні конкурентні запити мають різні номери й свої одиниці",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment",
      "steps": "Сумісні конкурентні create зі спільною службою та різними одиницями. Прогріта сесія, barrier і HTTP overlap; обидва успішні, номери унікальні, GET кожного містить лише свій equipmentId, майно/контроль незмінні. Перевіряє shared numbering без змішування payload; overlap транзакцій БД не доводиться.",
      "expected": "Обидва сумісні перекриті HTTP успішні; request ID унікальні; GET кожного містить лише відповідну одиницю; майно й контроль незмінні."
    },
    {
      "id": "TC-EQU-SREQ-API-014",
      "ac": "AC-14",
      "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimSupersedesRequestWithTakingServiceReason",
      "steps": "Уточнення користувача 17.12.2026: зберегти NEW snapshot A, B виконує Моє. GET A: SUPERSEDED і точна причина Прийнято службою <назва B>. Replay застарілого ACCEPTED відхиляється без переписування B/причини; фізичні поля, сусідній NEW і контроль незмінні.",
      "expected": "Статус SUPERSEDED прийнятний; reason точно Прийнято службою <динамічна назва B>. Replay не змінює closure/reason, B та контроль. Старі REJECTED/null більше не є очікуванням."
    },
    {
      "id": "TC-EQU-SREQ-UI-001",
      "ac": "AC-01",
      "title": "UI масового вибору створює незалежні запити без переходу",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkEditCreatesIndependentRequestsWithoutNavigation",
      "steps": "Оновлена користувачем вимога: реальні UI вибір 3 одиниць→Редагувати вибране→служба+коментар→Зберегти без переходу. Очікуються 3 незалежні запити, кожна одиниця має власний badge з номером та службою. GET усіх request, незмінність бізнес-полів і контролю.",
      "expected": "Реальне UI надсилання 3 одиниць створює 3 незалежні NEW із коментарем і власним badge; URL не змінюється; бізнес-поля й контроль незмінні."
    },
    {
      "id": "TC-EQU-SREQ-UI-002",
      "ac": "AC-02",
      "title": "UI виключає непридатне майно та зберігає інші зміни",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#eligibilityAndNoChangePreserveExistingRequests",
      "steps": "Змішаний UI вибір: free + already marked + active request. Preview виключає зайві; після відправлення новий запит лише на free. Усі неeligible: служба disabled. Default Не змінювати зберігає provider без створення запитів.",
      "expected": "У запит входить лише free; marked/pending виключені з підписами. При всіх непридатних служба disabled з поясненням; provider зберігається без нових запитів."
    },
    {
      "id": "TC-EQU-SREQ-UI-003",
      "ac": "AC-08",
      "title": "UI пошуку, «Не моє», повернення й «Моє»",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi",
      "steps": "Служба A: UI пошук→Не моє→приховані→Повернути в список→Моє+підтвердження. GET підтверджує особисту ізоляцію A/B і незмінність локації/відповідального/стану/контролю. API лише arrange та readback.",
      "expected": "Реальні UI дії приховують, відновлюють і позначають одиницю A; B до позначки бачить її вільною. GET підтверджує незмінність бізнес-полів і контролю."
    },
    {
      "id": "TC-EQU-SREQ-UI-004",
      "ac": "AC-03",
      "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionWarningDoesNotBlockResend",
      "steps": "Попередній REJECTED із причиною not our responsibility; вибрати цю одиницю й службу у реальному bulk UI. Попередження попередньої відмови показане, submit enabled; після збереження новий незалежний NEW persisted. Категорії не порівнюються, профільна перевірка не вимагається.",
      "expected": "Попередження про відмову й можливість повторного надсилання видимі; створено новий NEW, попередній REJECTED збережений. Відсутність категорійного попередження не є дефектом."
    },
    {
      "id": "TC-EQU-SREQ-UI-005",
      "ac": "AC-05",
      "title": "Скасований запит показує Скасовано без доступних рішень",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestShowsCancelledStatusAndNoDecisions",
      "steps": "Уточнення користувача 17.12.2026: реальні badge cancel і confirmation. GET CANCELLED, canDecide=false/canCancel=false, майно без служби. У просторі служби відкрити той самий request: статус Скасовано видимий, Прийняти/Відхилити приховані або disabled. Пояснювальний текст не перевіряється. Screenshot, повторні GET request/equipment та контроль незмінні.",
      "expected": "Скасовано/CANCELLED і недоступні рішення достатні; окреме пояснення не обов’язкове. Фізичні поля, майно й контроль незмінні; навігація не змінює скасований запит."
    },
    {
      "id": "TC-EQU-SREQ-UI-006",
      "ac": "AC-06",
      "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt",
      "steps": "Уточнення користувача 17.12.2026: реальний UI Відхилити. Для empty та whitespace причина не дозволяє submit: кнопка disabled, GET request/equipment і контроль незмінні. Текст помилки не перевіряється, бо не потрібен. Ввести змістовну причину: кнопка enabled, натиснути й перевірити REJECTED/reason/особистий Не моє через API та причину у таблиці локації; screenshot і контроль.",
      "expected": "Порожня причина блокує збереження disabled кнопкою без обов’язкового пояснювального тексту. Змістовна причина зберігається, статус REJECTED, майно вільне й у особистому Не моє, локація бачить причину; контроль та фізичні поля незмінні."
    },
    {
      "id": "TC-EQU-SREQ-UI-007",
      "ac": "AC-10",
      "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel",
      "steps": "Уточнення користувача 17.12.2026: одиниця на L має AVAILABLE/ISSUED. Створити й прийняти запит A; відкрити реальну таблицю локації та знайти одиницю. UI: служба A й точний напис Видано. GET: локація, відповідальний, status, state та інші перевірені поля незмінні; screenshot.",
      "expected": "У колонці служби A; для state=ISSUED коректний напис Видано. Фізичні поля, AVAILABLE та ISSUED незмінні. Очікування напису На локації скасоване користувачем."
    },
    {
      "id": "TC-EQU-SREQ-API-015",
      "ac": "AC-12",
      "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService",
      "steps": "Новий запит і скасування: creator target, два користувачі A та ізольований B. Обидві події реально створюються незалежно від наявності попереднього сповіщення. Destructive browser pulls накопичуються 15 с; позитив обом A, відсутність ініціатору/B; GET CANCELLED та незмінність майна.",
      "expected": "New і cancelled доставляються обом користувачам A; creator та ізольований B не отримують. Request=CANCELLED, майно без позначки й без зміни бізнес-полів."
    },
    {
      "id": "TC-EQU-SREQ-API-016",
      "ac": "AC-12",
      "title": "Рішення прийняття й відмови сповіщають керівника локації",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#acceptAndRejectNotifyLocationAndPreserveSiblingRequests",
      "steps": "A окремо приймає один запит і відхиляє інший з причиною; третій NEW незмінний. Події рішення повинні надійти creator локації, не ініціатору A та не B. Кожне вікно destructive pulls зберігається, відсутність new-request не блокує рішення. GET позначки/reason/контролю.",
      "expected": "Після кожного рішення creator має відповідне сповіщення з номером запиту; ініціатор A та B не отримують. ACCEPTED/REJECTED/reason збережені; сусідній NEW і майно незмінні."
    },
    {
      "id": "TC-EQU-SREQ-API-017",
      "ac": "AC-12",
      "title": "Дії без запиту й зняття позначки не створюють сповіщень",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#directHideRestoreClaimAndUnmarkCreateNoNotifications",
      "steps": "Дії без запиту: Не моє/повернення/Моє/зняття власною службою не створюють сповіщень для creator/A/B. A має явний equipment.service.manage для реального multipart зняття (окремий відомий дефект без цього grant збережено). GET бізнес-полів і контролю; усі destructive pulls зберігаються.",
      "expected": "Не моє, повернення, Моє без запиту й дозволене зняття A не надсилають нічого creator/A/B; GET показує лише очікувану позначку та її зняття, контроль незмінний."
    },
    {
      "id": "TC-EQU-SREQ-API-018",
      "ac": "AC-12",
      "title": "Моє з активного запиту окремо сповіщає керівника локації",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimFromRequestNotifiesLocationWithoutAffectingSibling",
      "steps": "Моє з активного запиту: A claim реального equipmentIds snapshot приймає тільки власний request. Creator отримує спеціальне сповіщення про прийняття назви із запиту; A/B не отримують. Контрольний request NEW і майно незмінні. New-request не є передумовою перевірки цієї події.",
      "expected": "Claim приймає лише свій request, creator отримує подію прийняття конкретного майна із запиту; A та B не отримують. Сусідній NEW і майно незмінні."
    },
    {
      "id": "TC-EQU-SREQ-API-020",
      "ac": "AC-11",
      "title": "Адміністратор і відповідна служба списують дозволене майно",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
      "steps": "Користувач A має decide A та equipment.update/read на фізичній target; effective права прочитані. ADMIN списує free, A списує marked A: PUT RETIRED/comment. GET обох одиниць і контролю: змінюються лише status/похідний state; позначка, локація, відповідальний та інші поля незмінні. ADMIN відновлює лише власні одиниці AVAILABLE перед cleanup з GET. Старий 403 при grant update лише на A — помилка передумови.",
      "expected": "ADMIN free і авторизована A marked повертають 200; GET=RETIRED, позначка A й фізичні поля збережені, контроль незмінний. Перед cleanup власні одиниці AVAILABLE. Негативний обхід списання локаційним редактором окремо API-010."
    },
    {
      "id": "TC-EQU-SREQ-API-021",
      "ac": "AC-14",
      "title": "Конфліктні масові позначки атомарно відхиляються",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects",
      "steps": "Bulk mark snapshot [free, owned-by-B] від A: claim/hide повинні атомарно відхилятися без часткового запису. Повторні GET обох одиниць, приватні списки A/B і контроль; happy bulk дії окремо покриває реальний UI.",
      "expected": "Claim/hide зі змішаним free та marked-by-B повертають контрольовану відмову, не змінюють жодної одиниці, списків вільного/прихованого A і позначки B."
    },
    {
      "id": "TC-EQU-SREQ-UI-008",
      "ac": "AC-08",
      "title": "Фільтри вільного майна комбінуються й скидаються",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeFiltersSearchLocationCategoryAndResetShowExactIds",
      "steps": "Реальні free-equipment фільтри: пошук назви, інвентарного та S/N; власні target/control і дві категорії. Комбінації location+category, порожній перетин, reset. Перевіряються точні DOM ID, а не лише count; жодні дані не мутують.",
      "expected": "UI пошук за назвою/інвентарним/SN, location/category, порожній перетин і reset показують точні очікувані ID; snapshots усіх одиниць незмінні."
    },
    {
      "id": "TC-EQU-SREQ-UI-009",
      "ac": "AC-09",
      "title": "Масові Не моє, повернення та Моє ізольовані між службами",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService",
      "steps": "UI масові Не моє→повернути→Моє на target/control. Збільшення особистого лічильника на 2, напівпрозорість прихованих рядків, незмінність B і невибраного контролю. Вибір через checkbox; реальні POST без підміни, GET точних ID та бізнес-полів.",
      "expected": "Дві вибрані одиниці приховані лише A, counter+2, приховані рядки напівпрозорі; bulk restore відновлює; bulk claim позначає лише вибрані, B та невибраний контроль ізольовані."
    },
    {
      "id": "TC-EQU-SREQ-UI-010",
      "ac": "AC-07",
      "title": "Вкладки запитів і масові рішення зберігають незалежні статуси",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#requestTabsAndBulkDecisionsPreserveIndependentStatuses",
      "steps": "Запити UI Нові/Розглянуті/Усі: 4 NEW і контрольні ACCEPTED/REJECTED/CANCELLED. Масово прийняти 2, відхилити решту 2 з причиною; точні ID усіх вкладок і GET кожного статусу. Окремі рішення не змінюють сусідні запити; жодних агрегатних статусів не очікується.",
      "expected": "Нові/Розглянуті/Усі показують точні ID; bulk accept/reject змінюють тільки вибрані запити, причина зберігається, контрольні ACCEPTED/REJECTED/CANCELLED незмінні."
    },
    {
      "id": "TC-EQU-SREQ-UI-011",
      "ac": "AC-08",
      "title": "Відхилити в запиті відкриває правильну картку",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectInRequestOpensCorrectRequestAndPersistsReason",
      "steps": "У вільному майні свого запиту немає Не моє, натомість Відхилити в запиті реально відкриває саме його картку. Причина введена й збережена через UI; GET=REJECTED, особисте приховування й сусідня вільна одиниця незмінна.",
      "expected": "Замість Не моє є Відхилити в запиті; клік відкриває саме цей request. Причина, REJECTED та особисте приховування збережені; сусіднє майно незмінне."
    },
    {
      "id": "TC-EQU-SREQ-UI-012",
      "ac": "AC-10",
      "title": "Власне й позначене майно входять у всі основні фільтри служби",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations",
      "steps": "Майно служби: власна одиниця на A разом з двома позначеними на target/control. UI вкладки all/stock/issued/repair, location/category/model/search/reset, точні DOM ID, власне+позначене=3. Непозначений контроль не з'являється, бізнес-поля незмінні.",
      "expected": "Три одиниці видно разом; stock/issued/repair, location, дві категорії, model, inventory і reset повертають точні ID. Непозначений контроль відсутній, бізнес-поля незмінні."
    },
    {
      "id": "TC-EQU-SREQ-UI-013",
      "ac": "AC-12",
      "title": "Агрегований блок нових запитів відкриває список служби",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardAggregateNewRequestBlockOpensExactRequestList",
      "steps": "Уточнення користувача 17.12.2026: створити два власні NEW, зберегти GET snapshots. Dashboard: кнопка Запити має count=2 і відкриває точні ID. У Потребує уваги є агрегований блок Нові запити на майно: 2. Реально натиснути посилання Розглянути: відкривається список з обома ID. Screenshot після завантаження блоку та після переходу; повторні GET requests/equipment незмінні. Окремі картки не вимагаються.",
      "expected": "Єдиний блок Нові запити на майно: 2 і посилання Розглянути до /equipment/service/requests. Перехід відкриває правильний список служби з обома requests; count і snapshots незмінні. Відсутність індивідуальних карток не є дефектом."
    },
    {
      "id": "TC-EQU-SREQ-UI-014",
      "ac": "AC-12",
      "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#realBellNavigationAndColleagueInvalidationRequireActualDeliveries",
      "steps": "Реальні сповіщення колеги A2 у дзвіночку: new-request має вести до своєї картки й прибиратись після переходу. Друге new-request після рішення A1 повинно стати неактуальним у A2. Жодних mock/ін'єкцій сповіщень; якщо new-request не доставлено, рішення все одно зберігаються, а залежні переходи позначаються недосяжними у доказі й тест FAIL.",
      "expected": "Реальні new-request доставлені A2; Перейти відкриває свій request і позначає прочитаним. Після рішення A1 інший запит стає неактуальним у A2. Без реальної доставки залежні перевірки заблоковані й тест FAIL."
    },
    {
      "id": "TC-EQU-SREQ-API-019",
      "ac": "AC-11",
      "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
      "source": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "steps": "Спершу реальний multipart edit змінює відповідальну службу A → B на тій самій локації. Повторні GET: локація, відповідальний, стан, статус та інші фізичні поля незмінні; A більше не обліковує одиницю, B обліковує, старий актор A не може повернути свою позначку, контроль A незмінний. Потім ADMIN повертає A для незалежної фази. Контракт умовний: майно переміщено до B І B стала власником. Реальні send→GET version→FINISHED, зберегти стан після отримання; потім реальний multipart edit зі snapshot ставить власника B. A більше не обліковує одиницю, B обліковує; контроль A незмінний; старий актор A не може повернути свою позначку. Не стверджує, що саме отримання автоматично змінює власника. Незворотна історія retained, одиниця RETIRED, моделі/локації archived з GET.",
      "expected": "На тій самій локації відповідальна служба стає B, A втрачає належність без окремого unmark, фізичні поля та контроль незмінні, старому актору A заборонено повернути позначку. Після реального send/receive одиниця на B. Коли B явно стає власником, A більше не обліковує одиницю, B обліковує; старий актор A не повертає свою позначку. Контроль A та фізичні поля після зміни власника незмінні. Історичні записи retained, одиниця RETIRED, власні моделі й локації archived з GET."
    },
    {
      "id": "TC-EQU-SREQ-UI-015",
      "ac": "AC-10",
      "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "steps": "Створити дві віддалені одиниці різних загальних категорій, власну одиницю на A й контроль. Scoped A має decide/read/update на A, не має update на фізичних target/control. Через реальний UI прийняти запит і виконати Моє без запиту. У bulk UI на власній одиниці A створити та призначити свою категорію; тим самим actor через PUT categories/equipment призначити її двом віддаленим позначеним одиницям. GET serviceCategory/count=3, загальні категорії/фізичні поля й контроль незмінні; B не бачить категорії A. UI-призначення категорії віддаленим одиницям не покривається.",
      "expected": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data."
    },
    {
      "id": "TC-EQU-SREQ-UI-016",
      "ac": "AC-10",
      "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
      "source": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "steps": "ADMIN створює власні A/B/target/control, marked remote на target, marked own на A та untouched control. Scoped A має read/update на A, read на target, явно не update на target/control. Через UI створити категорію служби, перевірити remote/own у Майно служби, відкрити деталі remote. У довіднику категорій натиснути реальне посилання на 2 одиниці без категорії; обрати remote, Редагувати вибране, категорія служби, Зберегти. Жодного API assign. Повторні GET категорії/майна й control, screenshots, cleanup.",
      "expected": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом."
    }
  ],
  "retiredCases": [
    {
      "id": "TC-EQU-SREQ-API-002",
      "title": "Відкладено: запит без конкретної служби",
      "reason": "Вимогу надсилання всім службам вилучено з поточного scope рішенням користувача 16.12.2026: служби вже бачать усе вільне майно. Кейс лишається лише для історії прогонів; попередній FAIL більше не є актуальним продуктовим дефектом."
    }
  ],
  "improvements": [
    {
      "id": "IMP-EQU-SREQ-LIFECYCLE",
      "title": "Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно",
      "document": "docs/IMP-EQU-SREQ-LIFECYCLE.md",
      "description": "Об’єднаний імпрув трьох підтверджених розбіжностей: списання редактором, доставка потрібних сповіщень та причина SUPERSEDED. Вихідні REQ/AC/TC, автоматизація і фактичні FAIL збережені.",
      "directCases": [
        "TC-EQU-SREQ-API-010",
        "TC-EQU-SREQ-API-009",
        "TC-EQU-SREQ-API-015",
        "TC-EQU-SREQ-API-016",
        "TC-EQU-SREQ-API-018",
        "TC-EQU-SREQ-UI-014",
        "TC-EQU-SREQ-API-014"
      ],
      "regressionCases": [
        "TC-EQU-SREQ-API-017",
        "TC-EQU-SREQ-API-020"
      ]
    },
    {
      "id": "IMP-EQU-SREQ-REMOTE-CATEGORY",
      "title": "Імпрув: UI-категоризація майна служби незалежно від фізичної локації",
      "document": "docs/IMP-EQU-SREQ-REMOTE-CATEGORY.md",
      "description": "Окремий імпрув UI-категоризації віддаленого позначеного майна з правами на службу без update фізичної локації. UI-016 FAIL та суміжний UI-015 PASS збережені у власному scope.",
      "directCases": [
        "TC-EQU-SREQ-UI-016"
      ],
      "regressionCases": [
        "TC-EQU-SREQ-UI-015"
      ]
    }
  ]
}
```
