# production-before

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 237,
    "featureId": "REQ-LOG-TR",
    "title": "Заявки на транспорт між локаціями",
    "description": "Комірник замовляє перевезення, керівник логістики приймає рішення.",
    "documentation": "# REQ-LOG-TR — Заявки на транспорт між локаціями\n\nДжерело: текст вимог, наданий користувачем 17.12.2026. ERP за замовчуванням: dev.\nКомірник створює й бачить власні заявки, редагує та скасовує лише нові. Керівник логістики бачить усі, приймає, відхиляє з причиною, завершує та скасовує в роботі.\n\n## Критерії приймання\n\n| ID | Погоджена поведінка |\n|---|---|\n| AC-01 | Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий. |\n| AC-02 | 600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника. |\n| AC-03 | Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу. |\n| AC-04 | Місця й вантаж можна обрати з довідників або вписати текстом; адреса текстового місця належить лише цій заявці. |\n| AC-05 | Адресу внутрішньої локації у формі змінити не можна. |\n| AC-06 | Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично. |\n| AC-07 | Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки. |\n| AC-08 | Після прийняття, відхилення чи скасування комірник не редагує заявку; бекенд також це контролює. |\n| AC-09 | Відхилення без причини неможливе, комірник бачить збережену причину. |\n| AC-10 | Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни. |\n| AC-11 | Палети одного розміру й ваги групуються; різний розмір або вага дають окремі записи в таблиці. |\n| AC-12 | На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px. |\n| AC-13 | Дати у UI показані як ДД.ММ.РРРР. |\n| AC-14 | Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані. |\n| AC-15 | Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права. |\n| AC-16 | Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування. Пошук за повною назвою у фільтрах «Звідки» та «Куди» знаходить доступну активну локацію незалежно від її позиції в довіднику, зокрема поза першими 100 записами; вибір відображає відповідні заявки й виключає заявки з іншою локацією. |\n| AC-17 | Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні. |\n| AC-18 | У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються. |\n| AC-19 | Обидва селектори «Звідки» та «Куди» враховують області видимості локацій користувача/поточного контексту за правилами REQ-REGION: у режимі REGIONS власна та відкриті локації доступні, сторонні приховані; FULL_ACCESS зберігає широку видимість. Дерево, пошук і прямий API отримання варіантів не обходять обмеження. |\n| AC-20 | Селектор «Що веземо» враховує області видимості ресурсів за правилами REQ-REGION: показує дозволені ресурси й приховує сторонні як у залишках, так і в довіднику, включно з пошуком, наступними сторінками та станом без вибраного «Звідки». Відкликання доступу враховується після повторного відкриття/пошуку; прямий API варіантів не розкриває залишків недоступної локації. Довільний текст за AC-04 залишається доступним без прив'язки до прихованої сутності. |\n\n## Автоматизація\n\nAPI: `TransportRequestApiTest`, TC-TR-API-001…010. UI: `TransportRequestUiTest`, TC-TR-UI-001…012.\nПідтримуваний suite: `transport-requests`; обидва класи також у `regression`, UI у `ui`.\n\nРетест CPMA-6682: TC-TR-UI-011 («Звідки») та TC-TR-UI-012 («Куди») перевіряють пошук локацій поза першими 100 під окремим керівником логістики. [Прогін dev 17.12.2026](audits/2026-12-17/cpma-6682-r1/report.md): обидва сценарії та суміжний TC-TR-UI-010 — **3 PASS / 0 FAIL / 0 SKIP**, cleanup підтверджено повторними GET. Початковий sandbox-прогін із 3 SKIP через DNS збережено окремо. Production TCM [прогін 767](http://tcm.local/test-runs/767), stage TCM [прогін 439](http://localhost:18100/test-runs/439). Це висновок про CPMA-6682; інші історичні дефекти широкого прогону не ретестувалися.\nРизик перегонів: версія заявки, унікальний номер та дедуплікація спільної адреси. Конкурентні HTTP через barrier, окремий stale snapshot replay; клієнтське перекриття не доводить перекриття транзакцій БД.\n\nТестові локації/ресурс/користувачі створюються динамічно; cleanup закриває власні активні заявки, обнулює лише власні запаси, деактивує ресурс/користувачів і архівує локації. Термінальна історія заявок зберігається, оскільки delete API не передбачений.\n\nПоза scope: дашборд логістики, машина/водій, об'єднання в рейси, зв'язок із переміщеннями, сповіщення.\nМакет https://claude.ai/artifact/Ke3yANfiygP38nMdhjx6Tj недоступний через web; візуальна відповідність макету не підтверджена.\n\nРезультати та фактичні прогалини: [звіт](audits/2026-12-17/transport-requests-r1/report.md).\n\n## Перевірка на dev — 17.12.2026\n\nОстанні фактичні результати 21 кейсу з окремих прогонів: **16 PASS / 5 FAIL / 0 SKIP**. Сукупний штучний прогін не створювався. Виявлено чотири дефекти: API приймає відсутню дату/час і UI не підсвічує їх; фільтр журналу не знаходить локації поза першими 100; на 744 px фільтр має 32 px замість мінімуму44; конкурентне подання з однаковою новою адресою повертає 500 одному валідному запиту. Вимоги й AC не змінені під ці дефекти.\n\nFramework: 193 PASS, включно з RegressionSuiteCompletenessTest. Суміжна архівація/відновлення локацій: 3 PASS. Cleanup усіх завершених прогонів підтверджений; аварійний r4 очищено за точним manifest і repeated GET у r5. Фізичне збереження деактивованого рядка адреси у live БД не перевірялося: публічний API повертає лише активні адреси. API/UI підтвердили прибирання адреси й незмінність старої заявки; soft-delete реалізація підтверджена читанням Forgejo develop. Макет недоступний.\n\nВимоги, AC, кейси та результати збережено в [production TCM](http://tcm.local/features/237) та [stage TCM](http://localhost:18100/features/167). Прогони фічі: production [r2](http://tcm.local/test-runs/720), [r5](http://tcm.local/test-runs/725), [r6](http://tcm.local/test-runs/726); stage [r2](http://localhost:18100/test-runs/392), [r5](http://localhost:18100/test-runs/397), [r6](http://localhost:18100/test-runs/398). Історичні configuration failures r1 збережено окремо.\n\n## Діагностика видимості полів «Звідки» / «Куди» — 17.12.2026\n\nНа dev обидва поля `/logistics/my-requests/create` дозволяють знайти й вибрати контрольну локацію поза областями видимості REGIONS-власника; звичайний контекстний селектор її приховує. [Початковий діагностичний звіт](audits/2026-12-17/transport-location-scope-r1/report.md) збережено як історію. Після діагностики користувач явно погодив: обидва поля, а також «Що веземо» мають враховувати області видимості. Контракт доповнено AC-19/20; він має пріоритет над коментарями поточної реалізації про глобальний логістичний довідник.\n\n## Регресія областей видимості логістичних селекторів\n\nПідтримуваний suite `transport-request-visibility`, також `transport-requests`, `regression`; UI-клас у `ui`. Ізольовані динамічні локації, ресурси, регіони та користувачі; ADMIN для підготовки. Контекст ресурсів: вибране доступне «Звідки», а до вибору — поточна локація користувача. Читання селекторів не змінює залишків; конкурентні інваріанти заявок не змінюються, нова перевірка перегонів для цього scope не потрібна.\n\n- **TC-TR-VIS-API-001 [AC-19]:** `TransportRequestVisibilityApiTest#locationTreeHonorsRegions` — дерево містить власну й відкриту локації, не містить контрольну приховану.\n- **TC-TR-VIS-API-002 [AC-19]:** `TransportRequestVisibilityApiTest#locationSearchHonorsRegions` — пошук за маркером і точною назвою не розкриває приховану локацію.\n- **TC-TR-VIS-API-003 [AC-20]:** `TransportRequestVisibilityApiTest#cargoSearchAndPaginationHonorResourceRegions` — дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.\n- **TC-TR-VIS-API-004 [AC-20]:** `TransportRequestVisibilityApiTest#cargoWithoutDepartureHonorsActorScope` — без storageId немає переходу до глобального довідника прихованих ресурсів.\n- **TC-TR-VIS-API-005 [AC-20]:** `TransportRequestVisibilityApiTest#hiddenLocationStockCannotBeReadThroughCargoOptions` — storageId сторонньої локації не розкриває її залишків через логістичний API.\n- **TC-TR-VIS-API-006 [AC-20]:** `TransportRequestVisibilityApiTest#revokedResourceDisappearsOnRepeatedSearch` — arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.\n- **TC-TR-VIS-API-007 [AC-19, AC-20]:** `TransportRequestVisibilityApiTest#selectorReadsDoNotChangeRequestsOrInventory` — повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.\n- **TC-TR-VIS-API-008 [AC-19, AC-20]:** `TransportRequestVisibilityApiTest#fullAccessAndAdminRetainEligibleOptions` — власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.\n- **TC-TR-VIS-UI-001 [AC-19]:** `TransportRequestVisibilityUiTest#fromPickerHidesOutsideRegionLocation` — реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.\n- **TC-TR-VIS-UI-002 [AC-19]:** `TransportRequestVisibilityUiTest#toPickerHidesOutsideRegionLocation` — та сама перевірка для «Куди».\n- **TC-TR-VIS-UI-003 [AC-20]:** `TransportRequestVisibilityUiTest#cargoPickerHidesOutsideRegionResource` — «Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.\n- **TC-TR-VIS-UI-004 [AC-20]:** `TransportRequestVisibilityUiTest#cargoPickerRefreshesAfterResourceRevocation` — ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.\n\nЗвіт нового прогону та фактичне покриття: `docs/audits/2026-12-17/transport-request-visibility-r1/report.md`.\n\nОстанні результати 12 кейсів областей видимості на dev (r2 + цільовий повтор r3): **2 PASS / 10 FAIL / 0 SKIP**, без configuration failures. AC-19/20 мають підтверджений дефект: глобальні локації й ресурси з'являються в селекторах поза областями, ресурс не зникає після відкликання; API також розкриває `stockAmount` прихованої локації. Ізоляція читання та FULL_ACCESS/ADMIN проходять. Збої фокуса тестового helper виправлені та перевірені окремим повтором; вони не класифіковані як продуктовий дефект. Cleanup обох прогонів підтверджено. Первинні AC-01…18 цим запуском не перетестовувалися.\n\nВимоги, 12 кейсів і результати перевірено в обох TCM. Окремі прогони: production [r2](http://tcm.local/test-runs/730), [r3](http://tcm.local/test-runs/731); stage [r2](http://localhost:18100/test-runs/402), [r3](http://localhost:18100/test-runs/403). Синтетичний об'єднаний прогін не створювався.\n\n\n## Окрема роль локації «Замовлення транспорту» (18.12.2026)\n\nДжерело: запит користувача 18.12.2026. AC-21…23 додають окрему роль для показу пункту «Мої заявки на транспорт» замість RELOCATIONS. Чинний дозвіл користувача `logistics-request.create` залишається передумовою. Нових правил відмови прямих API-викликів, міграції існуючих локацій, CREW/FLY_POINT або режиму «Всі локації» запит не визначає.\n\n`TransportLocationRoleUiTest`, TC-TR-ROLE-UI-001…006; suite `transport-location-role`, також `transport-requests`, `ui`, `regression`. UI-збереження ролі перевіряється повторним API GET, технічний enum-ключ читається з названого checkbox. Динамічні parent/home/control і користувач із явним глобальним дозволом створення заявок; cleanup у alwaysRun з repeated GET.\n\nПовторний dev-прогін: **1 PASS / 2 FAIL / 3 SKIP**, без configuration failures. Нової ролі немає у формі; за однієї RELOCATIONS «Мої заявки на транспорт» досі показано. Відсутність обох ролей приховує обидва пункти й після reload. Transport-only, обидві ролі та перемикання/відкликання заблоковані відсутністю нової ролі; AC-21/22 не виконані, AC-23 не перевірено. Початковий прогін мав 6 SKIP через помилку підготовки прав, виправлену у фікстурі. Cleanup обох прогонів підтверджено.\n\nFramework: **193 PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest. Статус роботи агента: частково виконано через продуктове блокування трьох сценаріїв; для продовження потрібне розгортання нової ролі й sidebar gate на dev.\n\n[Звіт і докази](audits/2026-12-18/transport-location-role-r1/report.md). Вимоги й шість кейсів: [production TCM](http://tcm.local/features/237), [stage TCM](http://localhost:18100/features/167). Повторний прогін: [production 774](http://tcm.local/test-runs/774), [stage 445](http://localhost:18100/test-runs/445); початковий: [production 772](http://tcm.local/test-runs/772), [stage 444](http://localhost:18100/test-runs/444). Стан продукту: виявлено невідповідності, покриття часткове. Первинний транспортний lifecycle та селектори цим запуском не ретестувалися.\n",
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
        "text": "Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування. Пошук за повною назвою у фільтрах «Звідки» та «Куди» знаходить доступну активну локацію незалежно від її позиції в довіднику, зокрема поза першими 100 записами; вибір відображає відповідні заявки й виключає заявки з іншою локацією.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-API-010",
          "TC-TR-UI-010",
          "TC-TR-UI-011",
          "TC-TR-UI-012"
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
      },
      {
        "id": 1358,
        "acId": "AC-21",
        "text": "Додано окрему роль локації «Замовлення транспорту». Її можна зберегти незалежно від «Переміщення» (RELOCATIONS); повторне читання API й відкриття форми зберігають обрані ролі. Зміна не змінює ролі контрольної локації та дозволи користувача.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-ROLE-UI-001"
        ]
      },
      {
        "id": 1359,
        "acId": "AC-22",
        "text": "За наявності чинного дозволу користувача на створення заявок пункт «Мої заявки на транспорт» показано за новою роллю вибраної локації: лише нова — показано; лише RELOCATIONS — приховано; обидві — показано; жодна — приховано. «Видати/Отримати» й надалі залежить від RELOCATIONS. Через показаний пункт відкривається журнал власних заявок.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-ROLE-UI-002",
          "TC-TR-ROLE-UI-003",
          "TC-TR-ROLE-UI-004",
          "TC-TR-ROLE-UI-005"
        ]
      },
      {
        "id": 1360,
        "acId": "AC-23",
        "text": "Перемикання між локаціями враховує їхні окремі ролі. Після відкликання нової ролі й перезавантаження пункт «Мої заявки на транспорт» приховано; роль іншої локації та дозволи користувача не змінені.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-ROLE-UI-006"
        ]
      }
    ]
  },
  "cases": {
    "001": {
      "id": 3081,
      "testId": "TC-TR-ROLE-UI-001",
      "title": "Нова роль зберігається без RELOCATIONS",
      "description": "ADMIN відкриває форму власної локації без функцій; вмикає «Замовлення транспорту», залишає «Переміщення» вимкненим, зберігає реальну форму; API GET і повторне відкриття.\nCode: src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java#independentTransportRolePersists; suite=transport-location-role",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює окремі parent/home/control. Динамічний керівник має доступ до home/control та logistics-request.create. Позитивні сценарії потребують збереженої нової ролі.",
      "testData": "Власні tr-role-* локації та користувач; технічне значення нової ролі читається з UI, не вгадується. AlwaysRun cleanup: деактивація користувача, архівація дочірніх і parent, повторні GET.",
      "expectedResult": "Нова роль доступна і збережена окремо; RELOCATIONS не додана; контрольна локація та дозволи користувача незмінні.",
      "tags": "transport,location-role,RELOCATIONS,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-ROLE-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T09:56:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1358,
      "acId": "AC-21",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN відкриває форму власної локації без функцій; вмикає «Замовлення транспорту», залишає «Переміщення» вимкненим, зберігає реальну форму; API GET і повторне відкриття.",
          "expectedText": "Нова роль доступна і збережена окремо; RELOCATIONS не додана; контрольна локація та дозволи користувача незмінні."
        }
      ],
      "createdAt": "2026-12-18T07:45:33.295721",
      "updatedAt": "2026-12-18T07:57:19.501854"
    },
    "002": {
      "id": 3082,
      "testId": "TC-TR-ROLE-UI-002",
      "title": "Лише RELOCATIONS не показує Мої заявки на транспорт",
      "description": "У вибраної локації лише RELOCATIONS; окремий керівник має logistics-request.create. Відкрити sidebar та перезавантажити.\nCode: src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java#relocationsAloneDoesNotShowTransportMenu; suite=transport-location-role",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює окремі parent/home/control. Динамічний керівник має доступ до home/control та logistics-request.create. Позитивні сценарії потребують збереженої нової ролі.",
      "testData": "Власні tr-role-* локації та користувач; технічне значення нової ролі читається з UI, не вгадується. AlwaysRun cleanup: деактивація користувача, архівація дочірніх і parent, повторні GET.",
      "expectedResult": "Мої заявки на транспорт приховано; Видати/Отримати доступно. Після reload результат збережений.",
      "tags": "transport,location-role,RELOCATIONS,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-ROLE-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T09:56:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1359,
      "acId": "AC-22",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У вибраної локації лише RELOCATIONS; окремий керівник має logistics-request.create. Відкрити sidebar та перезавантажити.",
          "expectedText": "Мої заявки на транспорт приховано; Видати/Отримати доступно. Після reload результат збережений."
        }
      ],
      "createdAt": "2026-12-18T07:45:33.65457",
      "updatedAt": "2026-12-18T07:57:19.553423"
    },
    "003": {
      "id": 3083,
      "testId": "TC-TR-ROLE-UI-003",
      "title": "Без обох ролей обидва пункти приховано",
      "description": "У вибраної локації жодної з двох ролей; у контрольної RELOCATIONS. Під керівником відкрити sidebar та reload.\nCode: src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java#neitherRoleHidesBothMenus; suite=transport-location-role",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює окремі parent/home/control. Динамічний керівник має доступ до home/control та logistics-request.create. Позитивні сценарії потребують збереженої нової ролі.",
      "testData": "Власні tr-role-* локації та користувач; технічне значення нової ролі читається з UI, не вгадується. AlwaysRun cleanup: деактивація користувача, архівація дочірніх і parent, повторні GET.",
      "expectedResult": "Мої заявки на транспорт і Видати/Отримати приховано; контрольна локація та дозволи не змінені.",
      "tags": "transport,location-role,RELOCATIONS,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-ROLE-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T09:56:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1359,
      "acId": "AC-22",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У вибраної локації жодної з двох ролей; у контрольної RELOCATIONS. Під керівником відкрити sidebar та reload.",
          "expectedText": "Мої заявки на транспорт і Видати/Отримати приховано; контрольна локація та дозволи не змінені."
        }
      ],
      "createdAt": "2026-12-18T07:45:33.951022",
      "updatedAt": "2026-12-18T07:57:19.602553"
    },
    "004": {
      "id": 3084,
      "testId": "TC-TR-ROLE-UI-004",
      "title": "Лише нова роль відкриває журнал власних заявок",
      "description": "Передумова TC-TR-ROLE-UI-001. API зберігає тільки нову роль на власній локації, перевіряє GET і незмінність контрольної. Керівник клікає Мої заявки на транспорт.\nCode: src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java#transportAloneShowsAndOpensMyRequests; suite=transport-location-role",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює окремі parent/home/control. Динамічний керівник має доступ до home/control та logistics-request.create. Позитивні сценарії потребують збереженої нової ролі.",
      "testData": "Власні tr-role-* локації та користувач; технічне значення нової ролі читається з UI, не вгадується. AlwaysRun cleanup: деактивація користувача, архівація дочірніх і parent, повторні GET.",
      "expectedResult": "Пункт видно, журнал завантажено з дією створення; Видати/Отримати приховано.",
      "tags": "transport,location-role,RELOCATIONS,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-ROLE-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T09:56:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1359,
      "acId": "AC-22",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Передумова TC-TR-ROLE-UI-001. API зберігає тільки нову роль на власній локації, перевіряє GET і незмінність контрольної. Керівник клікає Мої заявки на транспорт.",
          "expectedText": "Пункт видно, журнал завантажено з дією створення; Видати/Отримати приховано."
        }
      ],
      "createdAt": "2026-12-18T07:45:34.291628",
      "updatedAt": "2026-12-18T07:57:19.653657"
    },
    "005": {
      "id": 3085,
      "testId": "TC-TR-ROLE-UI-005",
      "title": "Обидві ролі показують незалежні пункти меню",
      "description": "Передумова TC-TR-ROLE-UI-001. Зберегти обидві ролі з API GET. Відкрити sidebar під керівником і перейти до журналу транспортних заявок.\nCode: src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java#bothRolesShowIndependentMenus; suite=transport-location-role",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює окремі parent/home/control. Динамічний керівник має доступ до home/control та logistics-request.create. Позитивні сценарії потребують збереженої нової ролі.",
      "testData": "Власні tr-role-* локації та користувач; технічне значення нової ролі читається з UI, не вгадується. AlwaysRun cleanup: деактивація користувача, архівація дочірніх і parent, повторні GET.",
      "expectedResult": "Обидва пункти видно, транспортний журнал відкривається; контрольна локація незмінна.",
      "tags": "transport,location-role,RELOCATIONS,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-ROLE-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T09:56:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1359,
      "acId": "AC-22",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Передумова TC-TR-ROLE-UI-001. Зберегти обидві ролі з API GET. Відкрити sidebar під керівником і перейти до журналу транспортних заявок.",
          "expectedText": "Обидва пункти видно, транспортний журнал відкривається; контрольна локація незмінна."
        }
      ],
      "createdAt": "2026-12-18T07:45:34.551455",
      "updatedAt": "2026-12-18T07:57:19.727255"
    },
    "006": {
      "id": 3086,
      "testId": "TC-TR-ROLE-UI-006",
      "title": "Перемикання локації та відкликання нової ролі ізольовані",
      "description": "Передумова TC-TR-ROLE-UI-001. Target має лише нову роль, control — лише RELOCATIONS. Один керівник перемикає target→control→target через селектор. ADMIN відкликає нову роль target; керівник робить reload.\nCode: src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java#workspaceSwitchAndRevocationRemainIsolated; suite=transport-location-role",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює окремі parent/home/control. Динамічний керівник має доступ до home/control та logistics-request.create. Позитивні сценарії потребують збереженої нової ролі.",
      "testData": "Власні tr-role-* локації та користувач; технічне значення нової ролі читається з UI, не вгадується. AlwaysRun cleanup: деактивація користувача, архівація дочірніх і parent, повторні GET.",
      "expectedResult": "Меню відповідає поточній локації; після відкликання транспортний пункт приховано; функції control і дозволи користувача незмінні.",
      "tags": "transport,location-role,RELOCATIONS,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TR-ROLE-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T09:56:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1360,
      "acId": "AC-23",
      "featureDbId": 237,
      "featureId": "REQ-LOG-TR",
      "featureTitle": "Заявки на транспорт між локаціями",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Передумова TC-TR-ROLE-UI-001. Target має лише нову роль, control — лише RELOCATIONS. Один керівник перемикає target→control→target через селектор. ADMIN відкликає нову роль target; керівник робить reload.",
          "expectedText": "Меню відповідає поточній локації; після відкликання транспортний пункт приховано; функції control і дозволи користувача незмінні."
        }
      ],
      "createdAt": "2026-12-18T07:45:34.790785",
      "updatedAt": "2026-12-18T07:57:19.781524"
    }
  },
  "search": [
    {
      "id": 2985,
      "testId": "TC-TR-API-001",
      "title": "500 г × 600 = 300 кг; збереження та ізоляція складу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2986,
      "testId": "TC-TR-API-002",
      "title": "Обов’язкові поля й невалідний вантаж відхиляються",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2987,
      "testId": "TC-TR-API-003",
      "title": "Ручна вага та повернення розрахунку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2988,
      "testId": "TC-TR-API-004",
      "title": "Текстові місця, чотири типи вантажу, габарити й підсумки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-17",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2989,
      "testId": "TC-TR-API-005",
      "title": "Адреси без дублів та незмінність знімка після зміни довідників",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2990,
      "testId": "TC-TR-API-006",
      "title": "Права автора/логіста, життєвий цикл і причина відхилення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-15",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2991,
      "testId": "TC-TR-API-007",
      "title": "Застаріле рішення не переписує відредаговану заявку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2992,
      "testId": "TC-TR-API-008",
      "title": "Конкурентні редагування й рішення мають одного переможця",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2993,
      "testId": "TC-TR-API-009",
      "title": "Конкурентні сумісні заявки: унікальні номери та ізоляція",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-14",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2994,
      "testId": "TC-TR-API-010",
      "title": "Фільтри, лічильники, сортування та групування палет",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-16",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3081,
      "testId": "TC-TR-ROLE-UI-001",
      "title": "Нова роль зберігається без RELOCATIONS",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-21",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3082,
      "testId": "TC-TR-ROLE-UI-002",
      "title": "Лише RELOCATIONS не показує Мої заявки на транспорт",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-22",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3083,
      "testId": "TC-TR-ROLE-UI-003",
      "title": "Без обох ролей обидва пункти приховано",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-22",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3084,
      "testId": "TC-TR-ROLE-UI-004",
      "title": "Лише нова роль відкриває журнал власних заявок",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "SKIPPED",
      "acId": "AC-22",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3085,
      "testId": "TC-TR-ROLE-UI-005",
      "title": "Обидві ролі показують незалежні пункти меню",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "SKIPPED",
      "acId": "AC-22",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3086,
      "testId": "TC-TR-ROLE-UI-006",
      "title": "Перемикання локації та відкликання нової ролі ізольовані",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "SKIPPED",
      "acId": "AC-23",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2995,
      "testId": "TC-TR-UI-001",
      "title": "Порожня форма підсвічує всі обов’язкові поля",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2996,
      "testId": "TC-TR-UI-002",
      "title": "UI розрахунок, ручна вага, reset та збереження",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2997,
      "testId": "TC-TR-UI-003",
      "title": "Текстові місця й вантаж, збереження та формат дат",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2998,
      "testId": "TC-TR-UI-004",
      "title": "Адреса внутрішньої незмінна, зовнішня зберігається та підставляється",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 2999,
      "testId": "TC-TR-UI-005",
      "title": "Журнал, деталі, групування та планшет 744 px",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-12",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3000,
      "testId": "TC-TR-UI-006",
      "title": "Конфлікт версії пропонує оновлену заявку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3001,
      "testId": "TC-TR-UI-007",
      "title": "Причина відхилення та підтвердження скасування",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3003,
      "testId": "TC-TR-UI-008",
      "title": "Діалог габаритів палет і довгоміру зберігає точні розміри",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-17",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3004,
      "testId": "TC-TR-UI-009",
      "title": "Додавання, редагування та прибирання кількох адрес у UI",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-18",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3005,
      "testId": "TC-TR-UI-010",
      "title": "Фільтри всіх полів журналу та лічильники вкладок у UI",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-16",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3008,
      "testId": "TC-TR-UI-011",
      "title": "CPMA-6682: «Звідки» знаходить локацію поза першими 100 і фільтрує заявки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-16",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3072,
      "testId": "TC-TR-UI-012",
      "title": "CPMA-6682: «Куди» знаходить локацію поза першими 100 і фільтрує заявки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-16",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3014,
      "testId": "TC-TR-VIS-API-001",
      "title": "дерево містить власну й відкриту локації, не містить контрольну приховану.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3015,
      "testId": "TC-TR-VIS-API-002",
      "title": "пошук за маркером і точною назвою не розкриває приховану локацію.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3016,
      "testId": "TC-TR-VIS-API-003",
      "title": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3017,
      "testId": "TC-TR-VIS-API-004",
      "title": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3018,
      "testId": "TC-TR-VIS-API-005",
      "title": "storageId сторонньої локації не розкриває її залишків через логістичний API.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3019,
      "testId": "TC-TR-VIS-API-006",
      "title": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3020,
      "testId": "TC-TR-VIS-API-007",
      "title": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3021,
      "testId": "TC-TR-VIS-API-008",
      "title": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3022,
      "testId": "TC-TR-VIS-UI-001",
      "title": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3023,
      "testId": "TC-TR-VIS-UI-002",
      "title": "та сама перевірка для «Куди».",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3024,
      "testId": "TC-TR-VIS-UI-003",
      "title": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3025,
      "testId": "TC-TR-VIS-UI-004",
      "title": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    }
  ]
}
```
