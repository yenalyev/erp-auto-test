# production-final-readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 90,
    "featureId": "REQ-NOTIF",
    "title": "Система сповіщень",
    "description": "Адміністративні та персональні підписки, браузерні події замовлень, журнал і зовнішня доставка сповіщень.",
    "documentation": "# REQ-NOTIF — Сповіщення\n\n## Призначення\n\nФункція охоплює адміністративні шаблони та підписки, персональну вкладку\n«Мої сповіщення», браузерні сповіщення і доставку через chatbot.\n\n## Зміна каталогу шаблонів\n\n- Шаблони `invoice_generated` і `tech_map_mode_changed` видалені та не повинні\n  повертатися ні в `GET /api/v1/notifications/templates`, ні в персональній\n  конфігурації `GET /api/v1/notifications/my`.\n- Додано `order_created` з описом «Нове замовлення».\n- Додано `production_order_created` з описом «Нове виробниче замовлення».\n\n## Персональні підписки\n\nКористувач відкриває «Мої сповіщення» з меню профілю, вмикає потрібний шаблон\nта, за потреби, обмежує підписку доступними локаціями. Стан зберігається через\n`POST /api/v1/notifications/my`, читається через `GET /api/v1/notifications/my`\nі видаляється через `DELETE /api/v1/notifications/my`.\n\nПоточна рольова модель:\n\n- адміністратор замовлень бачить і вмикає «Нове замовлення»;\n- окремої ролі адміністратора виробничих замовлень ще немає, тому «Нове\n  виробниче замовлення» перевіряється під глобальним `Admin`;\n- після появи окремої ролі UI-сценарій необхідно перевести на користувача з\n  `production-order.manage`. API-контракт цього дозволу вже покритий окремо.\n\n## Події\n\n- Створення нового замовлення формує браузерне сповіщення `order_created` для\n  підписаного адміністратора замовлень у відповідній локації.\n- Створення нового виробничого замовлення формує браузерне сповіщення\n  `production_order_created` для підписаного користувача у відповідній локації.\n- Керівник локації може підписатися на запити переміщення лише для доступних йому локацій. Вибір конкретної локації охоплює її та дозволені дочірні локації; «Всі локації» охоплюють усі доступні, але не сторонні. Зміна вибору впливає на нові запити, а вимкнення підписки припиняє нові повідомлення.\n- Технічні дані браузерного сповіщення містять щонайменше `template_code` і `storage_name`.\n\n## Acceptance criteria\n\n- **AC-02.** Каталог містить актуальні seeded-шаблони, включно з\n  `order_created` і `production_order_created`, та не містить\n  `invoice_generated` і `tech_map_mode_changed`.\n- **AC-09.** Персональна конфігурація повертає актуальні шаблони; підписку можна\n  створити, прочитати після повторного запиту та видалити.\n- **AC-10.** Після створення замовлення підписаний адміністратор замовлень\n  отримує `order_created` для локації замовлення.\n- **AC-11.** Після створення виробничого замовлення підписаний користувач\n  отримує `production_order_created` для цільової локації.\n- **AC-12.** У «Моїх сповіщеннях» адміністратор замовлень може ввімкнути «Нове\n  замовлення», а глобальний `Admin` — «Нове виробниче замовлення». Після появи\n  окремої виробничої ролі другий сценарій переходить на `production-order.manage`.\n- **AC-13.** Керівник локації отримує повідомлення про запити переміщення лише\n  для доступних йому локацій відповідно до чинного вибору підписки.\n\n## Автоматизоване покриття\n\n- `TC-NOTIF-010` — актуальний каталог шаблонів і відсутність видалених кодів.\n- `TC-NOTIF-040` — персональна підписка адміністратора замовлень.\n- `TC-NOTIF-041` — API-підписка користувача з `production-order.manage`.\n- `TC-NOTIF-042` — видалені коди відсутні у персональній конфігурації.\n- `TC-NOTIF-050` — `order_created` після створення замовлення.\n- `TC-NOTIF-051` — `production_order_created` після створення виробничого замовлення.\n- `TC-NOTIF-UI-020` — UI-підписка адміністратора замовлень.\n- `TC-NOTIF-UI-021` — UI-підписка глобального `Admin` на виробничі замовлення.\n\n## Результат dev-перевірки\n\nAPI-сценарії `TC-NOTIF-010`, `TC-NOTIF-040`, `TC-NOTIF-041`,\n`TC-NOTIF-042`, `TC-NOTIF-050` і `TC-NOTIF-051` пройшли. UI-сценарій\n`TC-NOTIF-UI-020` пройшов. Перевірка виробничої підписки під глобальним\n`Admin` пройшла; варіант з довільним користувачем, якому вручну видано лише\n`production-order.manage`, не показує рядок у поточному UI і лишається\nмайбутньою перевіркою після появи окремої ролі.\n\n\n## Автопідписка служб: погоджений контракт — 19.12.2026\n\nОстаннє явне уточнення користувача: прив’язка автопідписки до Менеджер служби є правильною поведінкою. Воно замінює попереднє очікування автопідписки від Керівник локації. Допустиме створення підписки під час першого входу. Основні тести: тільки Менеджер служби; доставка: обидві штатні ролі. Ручні permission grants не додаються. Прогін dev-r3 виконував попередній контракт і є лише історією; його FAIL не є дефектом нового контракту.\n\nAC-14: Новий користувач зі штатною роллю «Менеджер служби» на службі автоматично отримує WEB_PUSH підписки підсистеми «Запити на службу» для своєї служби без ручного POST підписки; допустиме створення під час першого входу. Власна служба не включає сторонні служби, батьківську або фізичну локацію. Новий запит до A доставляється користувачу служби A з ролями Керівник локації + Менеджер служби, але не B.\n\nAC-15: Новий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». «Керівник локації» на службі без «Менеджер служби» також не запускає цю автопідписку. Створення користувача не змінює підписки контрольного користувача.\n\nAC-16: Повторний вхід зберігає одного WEB_PUSH отримувача й одну підписку на кожну подію, з точним об’єднанням власних служб без дублів. Сумісне конкурентне призначення «Менеджер служби» на A/B вже створеному користувачу зберігає обидва grants та обидві служби в підписках; контрольний користувач незмінний.\n\nКоди подій: equipment_service_request_created/cancelled/accepted/rejected/comment/comment_location. Історичні прогони 820/821 (prod) та 492/493 (stage) перевіряли лише негативні сценарії й не доводять позитивний контракт.\n",
    "module": "NOTIF",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-INTEGRATION",
    "acceptanceCriteria": [
      {
        "id": 365,
        "acId": "AC-01",
        "text": "Адміністратор може додати, переглянути та змінити отримувача сповіщень. Контактні дані у відповіді приховані частково; замість видалення отримувача можна вимкнути.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-001",
          "TC-NOTIF-002",
          "TC-NOTIF-003",
          "TC-NOTIF-004",
          "TC-NOTIF-005",
          "TC-NOTIF-006"
        ]
      },
      {
        "id": 366,
        "acId": "AC-02",
        "text": "Каталог містить чинні шаблони сповіщень, зокрема «Нове замовлення» та «Нове виробниче замовлення», з описом і станом кожного. Застарілі шаблони про сформовану накладну та зміну режиму техкарти відсутні.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-010"
        ]
      },
      {
        "id": 367,
        "acId": "AC-05",
        "text": "Користувач без права на сповіщення не може відкривати або змінювати їхні налаштування, шаблони, підписки та журнал.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-RBAC-001"
        ]
      },
      {
        "id": 368,
        "acId": "AC-06",
        "text": "На сторінці «Сповіщення» доступні вкладки «Отримувачі», «Шаблони», «Підписки» й «Журнал сповіщень». Нового отримувача можна додати через діалог.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-UI-001",
          "TC-NOTIF-UI-002",
          "TC-NOTIF-UI-003",
          "TC-NOTIF-UI-004"
        ]
      },
      {
        "id": 369,
        "acId": "AC-04",
        "text": "Журнал сповіщень показує вид події, стан доставки, кількість спроб, імена отримувачів та час подій. Текст повідомлення й контактні адреси в журналі не розкриваються.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-030"
        ]
      },
      {
        "id": 370,
        "acId": "AC-03",
        "text": "Для отримувача й виду події зберігається одна підписка: повторне налаштування оновлює її. Порожній вибір локацій означає всі доступні локації. Підписку можна вимкнути, зокрема повторною дією без помилки.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-020",
          "TC-NOTIF-021",
          "TC-NOTIF-022",
          "TC-NOTIF-023",
          "TC-NOTIF-024"
        ]
      },
      {
        "id": 371,
        "acId": "AC-07",
        "text": "Спеціальні символи в назвах локацій і ресурсів не спотворюють текст сповіщення, зокрема його форматування у WhatsApp.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-ESC-001",
          "TC-NOTIF-ESC-002",
          "TC-NOTIF-ESC-003"
        ]
      },
      {
        "id": 445,
        "acId": "AC-08",
        "text": "Дія «Перейти» у сповіщенні про вхідне переміщення відкриває журнал для локації відправника: у розділі переміщень її обрано в робочому просторі, а в логістиці — у фільтрі відправника.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-UI-010",
          "TC-NOTIF-UI-011",
          "TC-NOTIF-UI-012"
        ]
      },
      {
        "id": 589,
        "acId": "AC-09",
        "text": "У «Моїх сповіщеннях» користувач бачить чинні персональні шаблони. Підписку на нове звичайне або виробниче замовлення можна ввімкнути, перевірити й вимкнути; застарілі види подій відсутні.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-040",
          "TC-NOTIF-041",
          "TC-NOTIF-042"
        ]
      },
      {
        "id": 590,
        "acId": "AC-10",
        "text": "Після створення замовлення підписаний адміністратор замовлень отримує браузерне сповіщення «Нове замовлення» із зазначенням локації замовлення.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-050"
        ]
      },
      {
        "id": 591,
        "acId": "AC-11",
        "text": "Після створення виробничого замовлення підписаний користувач отримує браузерне сповіщення «Нове виробниче замовлення» із зазначенням цільової локації.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-051"
        ]
      },
      {
        "id": 592,
        "acId": "AC-12",
        "text": "У «Моїх сповіщеннях» адміністратор замовлень може ввімкнути повідомлення «Нове замовлення», а глобальний адміністратор — «Нове виробниче замовлення». Для виробничих замовлень окремої адміністративної ролі наразі немає.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-UI-020",
          "TC-NOTIF-UI-021"
        ]
      },
      {
        "id": 672,
        "acId": "AC-13",
        "text": "Керівник локації підписується на повідомлення про запити на переміщення лише для доступних йому локацій. При виборі конкретної локації повідомлення стосуються її та дозволених дочірніх локацій; «Всі локації» охоплюють усі доступні, але не сторонні. Зміна вибору застосовується до нових запитів, вимкнення підписки припиняє нові повідомлення.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-060",
          "TC-NOTIF-061",
          "TC-NOTIF-062",
          "TC-NOTIF-063",
          "TC-NOTIF-064",
          "TC-NOTIF-UI-022",
          "TC-NOTIF-UI-023"
        ]
      },
      {
        "id": 1371,
        "acId": "AC-15",
        "text": "Новий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». «Керівник локації» на службі без «Менеджер служби» також не запускає цю автопідписку. Створення користувача не змінює підписки контрольного користувача.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-002",
          "TC-NOTIF-SERVICE-AUTO-003",
          "TC-NOTIF-SERVICE-AUTO-007"
        ]
      },
      {
        "id": 1372,
        "acId": "AC-14",
        "text": "Новий користувач зі штатною роллю «Менеджер служби» на службі автоматично отримує WEB_PUSH підписки підсистеми «Запити на службу» для своєї служби без ручного POST підписки; допустиме створення під час першого входу. Власна служба не включає сторонні служби, батьківську або фізичну локацію. Новий запит до A доставляється користувачу служби A з ролями Керівник локації + Менеджер служби, але не B.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-001",
          "TC-NOTIF-SERVICE-AUTO-006"
        ]
      },
      {
        "id": 1373,
        "acId": "AC-16",
        "text": "Повторний вхід зберігає одного WEB_PUSH отримувача й одну підписку на кожну подію, з точним об’єднанням власних служб без дублів. Сумісне конкурентне призначення «Менеджер служби» на A/B вже створеному користувачу зберігає обидва grants та обидві служби в підписках; контрольний користувач незмінний.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система сповіщень",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-004",
          "TC-NOTIF-SERVICE-AUTO-005"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 3113,
      "testId": "TC-NOTIF-SERVICE-AUTO-001",
      "title": "Менеджер служби автоматично підписаний після першого входу",
      "description": "Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → ADMIN snapshot persisted підписок ще до API binding/повторної авторизації → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#serviceManagerIsSubscribedOnFirstLogin",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "Шість подій Запити на службу мають рівно одну WEB_PUSH підписку тільки на A; для менеджера B тільки B. Немає ручного POST підписок, ролі Керівник локації чи permission grants. Контроль B незмінний.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:54:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1372,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → ADMIN snapshot persisted підписок ще до API binding/повторної авторизації → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.",
          "expectedText": "Шість подій Запити на службу мають рівно одну WEB_PUSH підписку тільки на A; для менеджера B тільки B. Немає ручного POST підписок, ролі Керівник локації чи permission grants. Контроль B незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:11.554175",
      "updatedAt": "2026-12-19T08:56:14.995868"
    },
    {
      "id": 3111,
      "testId": "TC-NOTIF-SERVICE-AUTO-002",
      "title": "Новий користувач без ролей не отримує підписку на запити служби",
      "description": "Створити контрольного користувача, прочитати його підписки. Створити новий профіль без access grants, виконати перший browser login та повторні GET /notifications/my.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#newUserWithoutServiceRoleIsNotSubscribed",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; повторний GET дає той самий результат, підписки контрольного користувача незмінні.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:49:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1371,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити контрольного користувача, прочитати його підписки. Створити новий профіль без access grants, виконати перший browser login та повторні GET /notifications/my.",
          "expectedText": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; повторний GET дає той самий результат, підписки контрольного користувача незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:14:56.750991",
      "updatedAt": "2026-12-19T08:53:12.326761"
    },
    {
      "id": 3112,
      "testId": "TC-NOTIF-SERVICE-AUTO-003",
      "title": "Керівник фізичної локації без доступу до служб не отримує підписку служби",
      "description": "Створити власні parent, служби A/B та фізичну локацію без SERVICE. Створити профіль, призначити лише Керівник локації на фізичну локацію до першого входу. Увійти браузером та повторно прочитати персональні підписки.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#physicalLocationHeadIsNotSubscribedToServiceRequests",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Доступ до служб A/B не надано.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:50:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1371,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власні parent, служби A/B та фізичну локацію без SERVICE. Створити профіль, призначити лише Керівник локації на фізичну локацію до першого входу. Увійти браузером та повторно прочитати персональні підписки.",
          "expectedText": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Доступ до служб A/B не надано."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:14:57.010711",
      "updatedAt": "2026-12-19T08:53:12.626378"
    },
    {
      "id": 3114,
      "testId": "TC-NOTIF-SERVICE-AUTO-004",
      "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
      "description": "Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → ADMIN snapshot ще до API binding → GET → evict session → новий browser login → GET та ADMIN readback.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "По одній WEB_PUSH підписці на кожну з шести подій, у кожній рівно A/B без повторів та зайвих локацій. Отримувач один; grants незмінні.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:54:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1373,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → ADMIN snapshot ще до API binding → GET → evict session → новий browser login → GET та ADMIN readback.",
          "expectedText": "По одній WEB_PUSH підписці на кожну з шести подій, у кожній рівно A/B без повторів та зайвих локацій. Отримувач один; grants незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:12.418689",
      "updatedAt": "2026-12-19T08:56:15.076409"
    },
    {
      "id": 3115,
      "testId": "TC-NOTIF-SERVICE-AUTO-005",
      "title": "Конкурентні grants керівника на A/B зберігають обидві області підписок",
      "description": "Новий користувач без ролей проходить перший login. Прогріти ADMIN auth; barrier → два одночасні POST grants штатного Менеджер служби на A/B. Зберегти HTTP timings/responses і перевірити overlap, grants, GET персональних та ADMIN підписок.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#concurrentServiceGrantsPreserveBothScopes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "Обидва POST 200, збережено два штатні grants без прямих permission keys. Шість підписок рівно з A/B та без дублів. Контрольний користувач без ролей незмінний. Клієнтське перекриття не доводить перекриття БД.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:47:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1373,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий користувач без ролей проходить перший login. Прогріти ADMIN auth; barrier → два одночасні POST grants штатного Менеджер служби на A/B. Зберегти HTTP timings/responses і перевірити overlap, grants, GET персональних та ADMIN підписок.",
          "expectedText": "Обидва POST 200, збережено два штатні grants без прямих permission keys. Шість підписок рівно з A/B та без дублів. Контрольний користувач без ролей незмінний. Клієнтське перекриття не доводить перекриття БД."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:12.644609",
      "updatedAt": "2026-12-19T08:53:13.227424"
    },
    {
      "id": 3116,
      "testId": "TC-NOTIF-SERVICE-AUTO-006",
      "title": "Новий запит доставляється тільки своєму керівнику без ручної підписки",
      "description": "Нові користувачі з двома штатними ролями Керівник локації + Менеджер служби на власній A/B проходять перший login. ADMIN створює реальний запит на A з власним майном фізичної локації. 15с зберігати всі відповіді destructive browser endpoint; повторний GET request/equipment/control.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "A отримав рівно одне повідомлення з request_id; B — нуль. Request NEW, майно й контроль незмінні. Ручних підписок немає. PASS доставки не замінює перевірку persisted підписки TC-001.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:48:13",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1372,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Нові користувачі з двома штатними ролями Керівник локації + Менеджер служби на власній A/B проходять перший login. ADMIN створює реальний запит на A з власним майном фізичної локації. 15с зберігати всі відповіді destructive browser endpoint; повторний GET request/equipment/control.",
          "expectedText": "A отримав рівно одне повідомлення з request_id; B — нуль. Request NEW, майно й контроль незмінні. Ручних підписок немає. PASS доставки не замінює перевірку persisted підписки TC-001."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:12.871929",
      "updatedAt": "2026-12-19T08:53:13.522906"
    },
    {
      "id": 3117,
      "testId": "TC-NOTIF-SERVICE-AUTO-007",
      "title": "Керівник локації на службі без Менеджер служби не запускає автопідписку",
      "description": "Новий профіль → тільки Керівник локації на SERVICE A без Менеджер служби → перший browser login → персональні та ADMIN GET підписок і grants.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#serviceLocationHeadWithoutManagerDoesNotTriggerSubscription",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Менеджер служби не призначений.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:51:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1371,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий профіль → тільки Керівник локації на SERVICE A без Менеджер служби → перший browser login → персональні та ADMIN GET підписок і grants.",
          "expectedText": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Менеджер служби не призначений."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:45:54.695484",
      "updatedAt": "2026-12-19T08:53:13.8391"
    }
  ],
  "runs": [
    {
      "id": 823,
      "name": "AUTO service-auto-subscription-dev-r4",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 140,
      "testPlanName": "AUTO TP REQ-NOTIF",
      "startedAt": "2026-12-19T08:52:42.833451",
      "completedAt": "2026-12-19T08:52:43.275786",
      "createdAt": "2026-12-19T08:52:42.833567",
      "items": [
        {
          "id": 23033,
          "testId": "TC-NOTIF-010",
          "title": "Актуальний каталог шаблонів сповіщень",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-010",
          "executedAt": "2026-12-19T10:52:09"
        },
        {
          "id": 23034,
          "testId": "TC-NOTIF-SERVICE-AUTO-001",
          "title": "Менеджер служби автоматично підписаний після першого входу",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-001",
          "executedAt": "2026-12-19T10:51:29"
        },
        {
          "id": 23035,
          "testId": "TC-NOTIF-SERVICE-AUTO-002",
          "title": "Новий користувач без ролей не отримує підписку на запити служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-002",
          "executedAt": "2026-12-19T10:49:40"
        },
        {
          "id": 23036,
          "testId": "TC-NOTIF-SERVICE-AUTO-003",
          "title": "Керівник фізичної локації без доступу до служб не отримує підписку служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-003",
          "executedAt": "2026-12-19T10:50:12"
        },
        {
          "id": 23037,
          "testId": "TC-NOTIF-SERVICE-AUTO-004",
          "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-004",
          "executedAt": "2026-12-19T10:50:36"
        },
        {
          "id": 23038,
          "testId": "TC-NOTIF-SERVICE-AUTO-005",
          "title": "Конкурентні grants керівника на A/B зберігають обидві області підписок",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-005",
          "executedAt": "2026-12-19T10:47:34"
        },
        {
          "id": 23039,
          "testId": "TC-NOTIF-SERVICE-AUTO-006",
          "title": "Новий запит доставляється тільки своєму керівнику без ручної підписки",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-006",
          "executedAt": "2026-12-19T10:48:13"
        },
        {
          "id": 23040,
          "testId": "TC-NOTIF-SERVICE-AUTO-007",
          "title": "Керівник локації на службі без Менеджер служби не запускає автопідписку",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-007",
          "executedAt": "2026-12-19T10:51:06"
        }
      ]
    },
    {
      "id": 824,
      "name": "AUTO service-auto-subscription-dev-r5",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 140,
      "testPlanName": "AUTO TP REQ-NOTIF",
      "startedAt": "2026-12-19T08:56:14.894448",
      "completedAt": "2026-12-19T08:56:15.067417",
      "createdAt": "2026-12-19T08:56:14.894572",
      "items": [
        {
          "id": 23041,
          "testId": "TC-NOTIF-SERVICE-AUTO-001",
          "title": "Менеджер служби автоматично підписаний після першого входу",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-001",
          "executedAt": "2026-12-19T10:54:43"
        },
        {
          "id": 23042,
          "testId": "TC-NOTIF-SERVICE-AUTO-004",
          "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-NOTIF-SERVICE-AUTO-004",
          "executedAt": "2026-12-19T10:54:01"
        }
      ]
    }
  ],
  "firstLoginSnapshotsVerified": 3,
  "frameworkPass": 193,
  "cleanupVerified": true,
  "verified": true
}
```
