# production-final-readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 237,
    "featureId": "REQ-LOG-TR",
    "title": "Заявки на транспорт між локаціями",
    "description": "Комірник замовляє перевезення, керівник логістики приймає рішення.",
    "documentation": "# REQ-LOG-TR — Заявки на транспорт між локаціями\n\nДжерело: текст вимог, наданий користувачем 17.12.2026. ERP за замовчуванням: dev.\nКомірник створює й бачить власні заявки, редагує та скасовує лише нові. Керівник логістики бачить усі, приймає, відхиляє з причиною, завершує та скасовує в роботі.\n\n## Критерії приймання\n\n| ID | Погоджена поведінка |\n|---|---|\n| AC-01 | Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий. |\n| AC-02 | 600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника. |\n| AC-03 | Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу. |\n| AC-04 | Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці. |\n| AC-05 | Адресу внутрішньої локації у формі змінити не можна. |\n| AC-06 | Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично. |\n| AC-07 | Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки. |\n| AC-08 | Після прийняття, відхилення чи скасування комірник не редагує заявку; бекенд також це контролює. |\n| AC-09 | Відхилення без причини неможливе, комірник бачить збережену причину. |\n| AC-10 | Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни. |\n| AC-11 | Палети одного розміру й ваги групуються; різний розмір або вага дають окремі записи в таблиці. |\n| AC-12 | На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px. |\n| AC-13 | Дати у UI показані як ДД.ММ.РРРР. |\n| AC-14 | Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані. |\n| AC-15 | Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права. |\n| AC-16 | Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування. |\n| AC-17 | Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні. |\n| AC-18 | У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються. |\n| AC-19 | Обидва селектори «Звідки» та «Куди» враховують області видимості локацій користувача/поточного контексту за правилами REQ-REGION: у режимі REGIONS власна та відкриті локації доступні, сторонні приховані; FULL_ACCESS зберігає широку видимість. Дерево, пошук і прямий API отримання варіантів не обходять обмеження. |\n| AC-20 | Селектор «Що веземо» враховує області видимості ресурсів за правилами REQ-REGION: показує дозволені ресурси й приховує сторонні як у залишках, так і в довіднику, включно з пошуком, наступними сторінками та станом без вибраного «Звідки». Відкликання доступу враховується після повторного відкриття/пошуку; прямий API варіантів не розкриває залишків недоступної локації. Довільний текст за AC-04 залишається доступним без прив'язки до прихованої сутності. |\n\n## Автоматизація\n\nAPI: `TransportRequestApiTest`, TC-TR-API-001…010. UI: `TransportRequestUiTest`, TC-TR-UI-001…011.\nПідтримуваний suite: `transport-requests`; обидва класи також у `regression`, UI у `ui`.\nРизик перегонів: версія заявки, унікальний номер та дедуплікація спільної адреси. Конкурентні HTTP через barrier, окремий stale snapshot replay; клієнтське перекриття не доводить перекриття транзакцій БД.\n\nТестові локації/ресурс/користувачі створюються динамічно; cleanup закриває власні активні заявки, обнулює лише власні запаси, деактивує ресурс/користувачів і архівує локації. Термінальна історія заявок зберігається, оскільки delete API не передбачений.\n\nПоза scope: дашборд логістики, машина/водій, об'єднання в рейси, зв'язок із переміщеннями, сповіщення.\nМакет https://claude.ai/artifact/Ke3yANfiygP38nMdhjx6Tj недоступний через web; візуальна відповідність макету не підтверджена.\n\nРезультати та фактичні прогалини: [звіт](audits/2026-12-17/transport-requests-r1/report.md).\n\n## Перевірка на dev — 17.12.2026\n\nОстанні фактичні результати 21 кейсу з окремих прогонів: **16 PASS / 5 FAIL / 0 SKIP**. Сукупний штучний прогін не створювався. Виявлено чотири дефекти: API приймає відсутню дату/час і UI не підсвічує їх; фільтр журналу не знаходить локації поза першими 100; на 744 px фільтр має 32 px замість мінімуму44; конкурентне подання з однаковою новою адресою повертає 500 одному валідному запиту. Вимоги й AC не змінені під ці дефекти.\n\nFramework: 193 PASS, включно з RegressionSuiteCompletenessTest. Суміжна архівація/відновлення локацій: 3 PASS. Cleanup усіх завершених прогонів підтверджений; аварійний r4 очищено за точним manifest і repeated GET у r5. Фізичне збереження деактивованого рядка адреси у live БД не перевірялося: публічний API повертає лише активні адреси. API/UI підтвердили прибирання адреси й незмінність старої заявки; soft-delete реалізація підтверджена читанням Forgejo develop. Макет недоступний.\n\nВимоги, AC, кейси та результати збережено в [production TCM](http://tcm.local/features/237) та [stage TCM](http://localhost:18100/features/167). Прогони фічі: production [r2](http://tcm.local/test-runs/720), [r5](http://tcm.local/test-runs/725), [r6](http://tcm.local/test-runs/726); stage [r2](http://localhost:18100/test-runs/392), [r5](http://localhost:18100/test-runs/397), [r6](http://localhost:18100/test-runs/398). Історичні configuration failures r1 збережено окремо.\n\n## Діагностика видимості полів «Звідки» / «Куди» — 17.12.2026\n\nНа dev обидва поля `/logistics/my-requests/create` дозволяють знайти й вибрати контрольну локацію поза областями видимості REGIONS-власника; звичайний контекстний селектор її приховує. [Початковий діагностичний звіт](audits/2026-12-17/transport-location-scope-r1/report.md) збережено як історію. Після діагностики користувач явно погодив: обидва поля, а також «Що веземо» мають враховувати області видимості. Контракт доповнено AC-19/20; він має пріоритет над коментарями поточної реалізації про глобальний логістичний довідник.\n\n## Регресія областей видимості логістичних селекторів\n\nПідтримуваний suite `transport-request-visibility`, також `transport-requests`, `regression`; UI-клас у `ui`. Ізольовані динамічні локації, ресурси, регіони та користувачі; ADMIN для підготовки. Контекст ресурсів: вибране доступне «Звідки», а до вибору — поточна локація користувача. Читання селекторів не змінює залишків; конкурентні інваріанти заявок не змінюються, нова перевірка перегонів для цього scope не потрібна.\n\n- **TC-TR-VIS-API-001 [AC-19]:** `TransportRequestVisibilityApiTest#locationTreeHonorsRegions` — дерево містить власну й відкриту локації, не містить контрольну приховану.\n- **TC-TR-VIS-API-002 [AC-19]:** `TransportRequestVisibilityApiTest#locationSearchHonorsRegions` — пошук за маркером і точною назвою не розкриває приховану локацію.\n- **TC-TR-VIS-API-003 [AC-20]:** `TransportRequestVisibilityApiTest#cargoSearchAndPaginationHonorResourceRegions` — дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.\n- **TC-TR-VIS-API-004 [AC-20]:** `TransportRequestVisibilityApiTest#cargoWithoutDepartureHonorsActorScope` — без storageId немає переходу до глобального довідника прихованих ресурсів.\n- **TC-TR-VIS-API-005 [AC-20]:** `TransportRequestVisibilityApiTest#hiddenLocationStockCannotBeReadThroughCargoOptions` — storageId сторонньої локації не розкриває її залишків через логістичний API.\n- **TC-TR-VIS-API-006 [AC-20]:** `TransportRequestVisibilityApiTest#revokedResourceDisappearsOnRepeatedSearch` — arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.\n- **TC-TR-VIS-API-007 [AC-19, AC-20]:** `TransportRequestVisibilityApiTest#selectorReadsDoNotChangeRequestsOrInventory` — повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.\n- **TC-TR-VIS-API-008 [AC-19, AC-20]:** `TransportRequestVisibilityApiTest#fullAccessAndAdminRetainEligibleOptions` — власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.\n- **TC-TR-VIS-UI-001 [AC-19]:** `TransportRequestVisibilityUiTest#fromPickerHidesOutsideRegionLocation` — реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.\n- **TC-TR-VIS-UI-002 [AC-19]:** `TransportRequestVisibilityUiTest#toPickerHidesOutsideRegionLocation` — та сама перевірка для «Куди».\n- **TC-TR-VIS-UI-003 [AC-20]:** `TransportRequestVisibilityUiTest#cargoPickerHidesOutsideRegionResource` — «Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.\n- **TC-TR-VIS-UI-004 [AC-20]:** `TransportRequestVisibilityUiTest#cargoPickerRefreshesAfterResourceRevocation` — ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.\n\nЗвіт нового прогону та фактичне покриття: `docs/audits/2026-12-17/transport-request-visibility-r1/report.md`.\n\nОстанні результати 12 кейсів областей видимості на dev (r2 + цільовий повтор r3): **2 PASS / 10 FAIL / 0 SKIP**, без configuration failures. AC-19/20 мають підтверджений дефект: глобальні локації й ресурси з'являються в селекторах поза областями, ресурс не зникає після відкликання; API також розкриває `stockAmount` прихованої локації. Ізоляція читання та FULL_ACCESS/ADMIN проходять. Збої фокуса тестового helper виправлені та перевірені окремим повтором; вони не класифіковані як продуктовий дефект. Cleanup обох прогонів підтверджено. Первинні AC-01…18 цим запуском не перетестовувалися.\n\nВимоги, 12 кейсів і результати перевірено в обох TCM. Окремі прогони: production [r2](http://tcm.local/test-runs/730), [r3](http://tcm.local/test-runs/731); stage [r2](http://localhost:18100/test-runs/402), [r3](http://localhost:18100/test-runs/403). Синтетичний об'єднаний прогін не створювався.\n",
    "module": "LOG",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1303,
        "acId": "AC-01",
        "text": "Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-002",
          "TC-TR-UI-001"
        ]
      },
      {
        "id": 1304,
        "acId": "AC-02",
        "text": "600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-001"
        ]
      },
      {
        "id": 1305,
        "acId": "AC-03",
        "text": "Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-003",
          "TC-TR-UI-002"
        ]
      },
      {
        "id": 1306,
        "acId": "AC-04",
        "text": "Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-003"
        ]
      },
      {
        "id": 1307,
        "acId": "AC-05",
        "text": "Адресу внутрішньої локації у формі змінити не можна.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1308,
        "acId": "AC-06",
        "text": "Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-004"
        ]
      },
      {
        "id": 1309,
        "acId": "AC-07",
        "text": "Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-005"
        ]
      },
      {
        "id": 1310,
        "acId": "AC-08",
        "text": "Після прийняття, відхилення чи скасування комірник не редагує заявку; бекенд також це контролює.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1311,
        "acId": "AC-09",
        "text": "Відхилення без причини неможливе, комірник бачить збережену причину.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-007"
        ]
      },
      {
        "id": 1312,
        "acId": "AC-10",
        "text": "Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-007",
          "TC-TR-API-008",
          "TC-TR-UI-006"
        ]
      },
      {
        "id": 1313,
        "acId": "AC-11",
        "text": "Палети одного розміру й ваги групуються; різний розмір або вага дають окремі записи в таблиці.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1314,
        "acId": "AC-12",
        "text": "На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-005"
        ]
      },
      {
        "id": 1315,
        "acId": "AC-13",
        "text": "Дати у UI показані як ДД.ММ.РРРР.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": []
      },
      {
        "id": 1316,
        "acId": "AC-14",
        "text": "Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-009"
        ]
      },
      {
        "id": 1317,
        "acId": "AC-15",
        "text": "Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-006"
        ]
      },
      {
        "id": 1318,
        "acId": "AC-16",
        "text": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-010",
          "TC-TR-UI-010",
          "TC-TR-UI-011"
        ]
      },
      {
        "id": 1319,
        "acId": "AC-17",
        "text": "Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-004",
          "TC-TR-UI-008"
        ]
      },
      {
        "id": 1320,
        "acId": "AC-18",
        "text": "У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-009"
        ]
      },
      {
        "id": 1321,
        "acId": "AC-19",
        "text": "Обидва селектори «Звідки» та «Куди» враховують області видимості локацій користувача/поточного контексту за правилами REQ-REGION: у режимі REGIONS власна та відкриті локації доступні, сторонні приховані; FULL_ACCESS зберігає широку видимість. Дерево, пошук і прямий API отримання варіантів не обходять обмеження.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-VIS-API-001",
          "TC-TR-VIS-API-002",
          "TC-TR-VIS-API-007",
          "TC-TR-VIS-API-008",
          "TC-TR-VIS-UI-001",
          "TC-TR-VIS-UI-002"
        ]
      },
      {
        "id": 1322,
        "acId": "AC-20",
        "text": "Селектор «Що веземо» враховує області видимості ресурсів за правилами REQ-REGION: показує дозволені ресурси й приховує сторонні як у залишках, так і в довіднику, включно з пошуком, наступними сторінками та станом без вибраного «Звідки». Відкликання доступу враховується після повторного відкриття/пошуку; прямий API варіантів не розкриває залишків недоступної локації. Довільний текст за AC-04 залишається доступним без прив'язки до прихованої сутності.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-VIS-API-003",
          "TC-TR-VIS-API-004",
          "TC-TR-VIS-API-005",
          "TC-TR-VIS-API-006",
          "TC-TR-VIS-UI-003",
          "TC-TR-VIS-UI-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 3014,
      "testId": "TC-TR-VIS-API-001",
      "title": "дерево містить власну й відкриту локації, не містить контрольну приховану.",
      "description": "дерево містить власну й відкриту локації, не містить контрольну приховану.\nAC: AC-19\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#locationTreeHonorsRegions\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "дерево містить власну й відкриту локації, не містить контрольну приховану.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:53:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1321,
      "acId": "AC-19",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "дерево містить власну й відкриту локації, не містить контрольну приховану.",
          "expectedText": "дерево містить власну й відкриту локації, не містить контрольну приховану."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:49.778768",
      "updatedAt": "2026-12-17T13:58:34.111976"
    },
    {
      "id": 3015,
      "testId": "TC-TR-VIS-API-002",
      "title": "пошук за маркером і точною назвою не розкриває приховану локацію.",
      "description": "пошук за маркером і точною назвою не розкриває приховану локацію.\nAC: AC-19\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#locationSearchHonorsRegions\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "пошук за маркером і точною назвою не розкриває приховану локацію.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:53:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1321,
      "acId": "AC-19",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "пошук за маркером і точною назвою не розкриває приховану локацію.",
          "expectedText": "пошук за маркером і точною назвою не розкриває приховану локацію."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:50.146903",
      "updatedAt": "2026-12-17T13:58:34.450134"
    },
    {
      "id": 3016,
      "testId": "TC-TR-VIS-API-003",
      "title": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.",
      "description": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.\nAC: AC-20\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#cargoSearchAndPaginationHonorResourceRegions\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:52:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1322,
      "acId": "AC-20",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.",
          "expectedText": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:50.49311",
      "updatedAt": "2026-12-17T13:58:34.807862"
    },
    {
      "id": 3017,
      "testId": "TC-TR-VIS-API-004",
      "title": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
      "description": "без storageId немає переходу до глобального довідника прихованих ресурсів.\nAC: AC-20\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#cargoWithoutDepartureHonorsActorScope\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:52:50",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1322,
      "acId": "AC-20",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
          "expectedText": "без storageId немає переходу до глобального довідника прихованих ресурсів."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:50.827329",
      "updatedAt": "2026-12-17T13:58:35.192245"
    },
    {
      "id": 3018,
      "testId": "TC-TR-VIS-API-005",
      "title": "storageId сторонньої локації не розкриває її залишків через логістичний API.",
      "description": "storageId сторонньої локації не розкриває її залишків через логістичний API.\nAC: AC-20\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#hiddenLocationStockCannotBeReadThroughCargoOptions\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "storageId сторонньої локації не розкриває її залишків через логістичний API.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:53:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1322,
      "acId": "AC-20",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "storageId сторонньої локації не розкриває її залишків через логістичний API.",
          "expectedText": "storageId сторонньої локації не розкриває її залишків через логістичний API."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:51.120232",
      "updatedAt": "2026-12-17T13:58:35.586074"
    },
    {
      "id": 3019,
      "testId": "TC-TR-VIS-API-006",
      "title": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.",
      "description": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.\nAC: AC-20\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#revokedResourceDisappearsOnRepeatedSearch\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:53:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1322,
      "acId": "AC-20",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.",
          "expectedText": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:51.432669",
      "updatedAt": "2026-12-17T13:58:35.952455"
    },
    {
      "id": 3020,
      "testId": "TC-TR-VIS-API-007",
      "title": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.",
      "description": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.\nAC: AC-19, AC-20\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#selectorReadsDoNotChangeRequestsOrInventory\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:59:25",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1321,
      "acId": "AC-19",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.",
          "expectedText": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:51.772793",
      "updatedAt": "2026-12-17T14:01:47.720714"
    },
    {
      "id": 3021,
      "testId": "TC-TR-VIS-API-008",
      "title": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
      "description": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.\nAC: AC-19, AC-20\nCode: src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java#fullAccessAndAdminRetainEligibleOptions\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TR-VIS-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:52:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1321,
      "acId": "AC-19",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
          "expectedText": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:52.080657",
      "updatedAt": "2026-12-17T13:58:36.731833"
    },
    {
      "id": 3022,
      "testId": "TC-TR-VIS-UI-001",
      "title": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.",
      "description": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.\nAC: AC-19\nCode: src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#fromPickerHidesOutsideRegionLocation\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-VIS-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:55:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1321,
      "acId": "AC-19",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.",
          "expectedText": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:52.40524",
      "updatedAt": "2026-12-17T13:58:37.090814"
    },
    {
      "id": 3023,
      "testId": "TC-TR-VIS-UI-002",
      "title": "та сама перевірка для «Куди».",
      "description": "та сама перевірка для «Куди».\nAC: AC-19\nCode: src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#toPickerHidesOutsideRegionLocation\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "та сама перевірка для «Куди».",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-VIS-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T15:55:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1321,
      "acId": "AC-19",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "та сама перевірка для «Куди».",
          "expectedText": "та сама перевірка для «Куди»."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:52.73847",
      "updatedAt": "2026-12-17T13:58:37.448252"
    },
    {
      "id": 3024,
      "testId": "TC-TR-VIS-UI-003",
      "title": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
      "description": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.\nAC: AC-20\nCode: src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#cargoPickerHidesOutsideRegionResource\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-VIS-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:00:25",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1322,
      "acId": "AC-20",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
          "expectedText": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:53.083425",
      "updatedAt": "2026-12-17T14:01:47.768182"
    },
    {
      "id": 3025,
      "testId": "TC-TR-VIS-UI-004",
      "title": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
      "description": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.\nAC: AC-20\nCode: src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java#cargoPickerRefreshesAfterResourceRevocation\nSuite: transport-request-visibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює динамічні parent/REGIONS/FULL_ACCESS/visible/hidden локації, ресурси й регіони; окремі власники прив’язані лише до власних створених локацій.",
      "testData": "Ізольований маркер tr-vis; дозволений, відкликаний та прихований ресурс; приховані ID отримано лише ADMIN для негативних перевірок. Cleanup alwaysRun з повторними GET.",
      "expectedResult": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
      "tags": "transport,logistics,visibility,regions,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-VIS-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:00:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1322,
      "acId": "AC-20",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольованого користувача та контрольні дозволені/приховані сутності; звірити звичайні контекстні селектори.",
          "expectedText": "Передумови доступу відповідають власним ID та регіонам."
        },
        {
          "stepOrder": 2,
          "actionText": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
          "expectedText": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незалежний дозволений контроль і незмінність запасів; прибрати лише створені дані з GET readback.",
          "expectedText": "Ізоляція й cleanup підтверджені; дефект дає FAIL погодженого assertion."
        }
      ],
      "createdAt": "2026-12-17T13:49:53.423385",
      "updatedAt": "2026-12-17T14:01:47.821304"
    }
  ],
  "latestExecutionStatuses": {
    "TC-TR-VIS-API-003": "FAIL",
    "TC-TR-VIS-API-004": "FAIL",
    "TC-TR-VIS-API-008": "PASS",
    "TC-TR-VIS-API-005": "FAIL",
    "TC-TR-VIS-API-002": "FAIL",
    "TC-TR-VIS-API-001": "FAIL",
    "TC-TR-VIS-API-006": "FAIL",
    "TC-TR-VIS-UI-003": "FAIL",
    "TC-TR-VIS-UI-004": "FAIL",
    "TC-TR-VIS-UI-001": "FAIL",
    "TC-TR-VIS-UI-002": "FAIL",
    "TC-TR-VIS-API-007": "PASS"
  },
  "verified": true
}
```
