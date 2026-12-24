# production-before

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 237,
    "featureId": "REQ-LOG-TR",
    "title": "Заявки на транспорт між локаціями",
    "description": "Комірник замовляє перевезення, керівник логістики приймає рішення.",
    "documentation": "# REQ-LOG-TR — Заявки на транспорт між локаціями\n\nДжерело: текст вимог, наданий користувачем 17.12.2026. ERP за замовчуванням: dev.\nКомірник створює й бачить власні заявки, редагує та скасовує лише нові. Керівник логістики бачить усі, приймає, відхиляє з причиною, завершує та скасовує в роботі.\n\n## Критерії приймання\n\n| ID | Погоджена поведінка |\n|---|---|\n| AC-01 | Заявку без звідки, куди, дати, часу погрузки й хоча б одного вантажу не надіслати; незаповнені поля підсвічені. Коментар необов'язковий. |\n| AC-02 | 600 шт по 500 г на палеті дають 300 кг; вага завжди показана в кг. Розміри палет 90×120 і 110×120 беруться з довідника. |\n| AC-03 | Ручна вага палети зберігається при зміні кількості штук, має відповідну ознаку; дія повернення розрахунку відновлює автоматичну вагу. |\n| AC-04 | У кожному з трьох полів «Звідки», «Куди», «Що веземо» можна вибрати доступну довідникову сутність або ввести власний текст. Заявки з довідниковими, кастомними й змішаними значеннями зберігаються та відтворюються при повторному відкритті без змін; адреса текстового місця належить лише цій заявці. Чинна валідація обов’язкових полів і характеристик вантажу зберігається. |\n| AC-05 | Адресу внутрішньої локації у формі змінити не можна. |\n| AC-06 | Нова адреса зовнішньої локації після надсилання доступна наступній заявці, без дублів. Єдина адреса підставляється автоматично. |\n| AC-07 | Зміни назв/адрес місць, назви ресурсу, його ваги одиниці та кількості в довідниках не переписують знімок поданої заявки. |\n| AC-08 | Після прийняття, відхилення чи скасування комірник не редагує заявку; бекенд також це контролює. |\n| AC-09 | Відхилення без причини неможливе, комірник бачить збережену причину. |\n| AC-10 | Застаріле рішення після редагування заявки не зберігається; керівнику пропонується переглянути оновлену. Конкурентні редагування/рішення не втрачають зміни. |\n| AC-11 | Палети одного розміру й ваги групуються; різний розмір або вага дають окремі записи в таблиці. |\n| AC-12 | На планшеті від 744 px немає горизонтальної прокрутки; поля та основні кнопки не нижчі 44 px. |\n| AC-13 | Дати у UI показані як ДД.ММ.РРРР. |\n| AC-14 | Заявки не змінюють/не резервують залишки й не створюють переміщень; сумісні конкурентні заявки мають унікальні номери та ізольовані дані. |\n| AC-15 | Переходи: Нова→В роботі→Виконана/Скасована; Нова→Відхилена керівником; Нова→Скасована автором з підтвердженням. Автор бачить лише свої, менеджер усі. Прямий API не обходить права. |\n| AC-16 | Журнал має вкладки статусів і кількість, сортує найближчу погрузку першою, фільтрує звідки/куди/не пізніше/тип. У рядку немає назв вантажів; деталі містять адреси, автора, коментар і весь вантаж; прийняти/відхилити видно без прокручування. Пошук за повною назвою у фільтрах «Звідки» та «Куди» знаходить доступну активну локацію незалежно від її позиції в довіднику, зокрема поза першими 100 записами; вибір відображає відповідні заявки й виключає заявки з іншою локацією. |\n| AC-17 | Кілька вантажів: палети/довгомір/об'ємний/інше; ручна вага не-палет. Необов'язкові Д×Ш×В через діалог, для палет на рядок, для довгоміру лише Ш×В. Підсумки ваги/палет/об'єму/найдовшого автоматичні. |\n| AC-18 | У зовнішньої локації можна додавати, редагувати й прибирати кілька адрес; прибрані адреси деактивуються, а подані знімки лишаються. |\n| AC-19 | Обидва селектори «Звідки» та «Куди» враховують області видимості локацій користувача/поточного контексту за правилами REQ-REGION: у режимі REGIONS власна та відкриті локації доступні, сторонні приховані; FULL_ACCESS зберігає широку видимість. Дерево, пошук, аліаси, пагінація та прямий API отримання варіантів не обходять обмеження. Після відкликання доступу сутність зникає з повторно завантажених пропозицій. |\n| AC-20 | Селектор «Що веземо» враховує області видимості ресурсів за правилами REQ-REGION: показує дозволені ресурси й приховує сторонні як у залишках, так і в довіднику, включно з пошуком, наступними сторінками та станом без вибраного «Звідки». Контекстом є вибране «Звідки», а до вибору — поточна локація користувача. Відкликання доступу враховується після повторного відкриття/пошуку; прямий API варіантів не розкриває залишків недоступної локації. Довільний текст за AC-04 залишається доступним без прив'язки до прихованої сутності. |\n| AC-21 | Комірник із призначеною роллю користувача «Комірник: заявки на транспорт» може створити валідну заявку через API та реальний UI. Повторний GET підтверджує автора, маршрут, вантаж і статус NEW. Для перевірки призначається саме названа роль, без прямого logistics-request.create grant. |\n| AC-22 | Комірник без цієї ролі та без альтернативного дозволу створення не може створити заявку: пункт/дія створення у UI недоступні, прямий URL не обходить обмеження, валідний POST повертає 403. Наявність RELOCATIONS у локації цього не змінює. Відмова не створює заявку й не змінює існуючі заявки, залишки або переміщення. |\n| AC-23 | Відкликання ролі блокує повтор того самого валідного POST у чинній сесії та надсилання вже відкритої форми. Повернення ролі відновлює створення. Інший комірник без ролі залишається без доступу; існуючі заявки, залишки й переміщення незмінні. |\n\n| AC-24 | Власний текст зберігається навіть за точного збігу з назвою прихованої локації чи ресурсу; збіг не блокує введення й не підтверджує існування сутності. Текст не отримує storageId/resourceId автоматично; адреса, одиниця, вага та залишок прихованої сутності не підставляються. Введення не створює запису в довіднику. Після відкликання доступу кастомне введення залишається доступним. |\n\n## Автоматизація\n\nAPI: `TransportRequestApiTest`, TC-TR-API-001…010. UI: `TransportRequestUiTest`, TC-TR-UI-001…012.\nПідтримуваний suite: `transport-requests`; обидва класи також у `regression`, UI у `ui`.\n\nРетест CPMA-6682: TC-TR-UI-011 («Звідки») та TC-TR-UI-012 («Куди») перевіряють пошук локацій поза першими 100 під окремим керівником логістики. [Прогін dev 17.12.2026](audits/2026-12-17/cpma-6682-r1/report.md): обидва сценарії та суміжний TC-TR-UI-010 — **3 PASS / 0 FAIL / 0 SKIP**, cleanup підтверджено повторними GET. Початковий sandbox-прогін із 3 SKIP через DNS збережено окремо. Production TCM [прогін 767](http://tcm.local/test-runs/767), stage TCM [прогін 439](http://localhost:18100/test-runs/439). Це висновок про CPMA-6682; інші історичні дефекти широкого прогону не ретестувалися.\nРизик перегонів: версія заявки, унікальний номер та дедуплікація спільної адреси. Конкурентні HTTP через barrier, окремий stale snapshot replay; клієнтське перекриття не доводить перекриття транзакцій БД.\n\nТестові локації/ресурс/користувачі створюються динамічно; cleanup закриває власні активні заявки, обнулює лише власні запаси, деактивує ресурс/користувачів і архівує локації. Термінальна історія заявок зберігається, оскільки delete API не передбачений.\n\nПоза scope: дашборд логістики, машина/водій, об'єднання в рейси, зв'язок із переміщеннями, сповіщення.\nМакет https://claude.ai/artifact/Ke3yANfiygP38nMdhjx6Tj недоступний через web; візуальна відповідність макету не підтверджена.\n\nРезультати та фактичні прогалини: [звіт](audits/2026-12-17/transport-requests-r1/report.md).\n\n## Перевірка на dev — 17.12.2026\n\nОстанні фактичні результати 21 кейсу з окремих прогонів: **16 PASS / 5 FAIL / 0 SKIP**. Сукупний штучний прогін не створювався. Виявлено чотири дефекти: API приймає відсутню дату/час і UI не підсвічує їх; фільтр журналу не знаходить локації поза першими 100; на 744 px фільтр має 32 px замість мінімуму44; конкурентне подання з однаковою новою адресою повертає 500 одному валідному запиту. Вимоги й AC не змінені під ці дефекти.\n\nFramework: 193 PASS, включно з RegressionSuiteCompletenessTest. Суміжна архівація/відновлення локацій: 3 PASS. Cleanup усіх завершених прогонів підтверджений; аварійний r4 очищено за точним manifest і repeated GET у r5. Фізичне збереження деактивованого рядка адреси у live БД не перевірялося: публічний API повертає лише активні адреси. API/UI підтвердили прибирання адреси й незмінність старої заявки; soft-delete реалізація підтверджена читанням Forgejo develop. Макет недоступний.\n\nВимоги, AC, кейси та результати збережено в [production TCM](http://tcm.local/features/237) та [stage TCM](http://localhost:18100/features/167). Прогони фічі: production [r2](http://tcm.local/test-runs/720), [r5](http://tcm.local/test-runs/725), [r6](http://tcm.local/test-runs/726); stage [r2](http://localhost:18100/test-runs/392), [r5](http://localhost:18100/test-runs/397), [r6](http://localhost:18100/test-runs/398). Історичні configuration failures r1 збережено окремо.\n\n## Діагностика видимості полів «Звідки» / «Куди» — 17.12.2026\n\nНа dev обидва поля `/logistics/my-requests/create` дозволяють знайти й вибрати контрольну локацію поза областями видимості REGIONS-власника; звичайний контекстний селектор її приховує. [Початковий діагностичний звіт](audits/2026-12-17/transport-location-scope-r1/report.md) збережено як історію. Після діагностики користувач явно погодив: обидва поля, а також «Що веземо» мають враховувати області видимості. Контракт доповнено AC-19/20; він має пріоритет над коментарями поточної реалізації про глобальний логістичний довідник.\n\n## Регресія областей видимості логістичних селекторів\n\nПідтримуваний suite `transport-request-visibility`, також `transport-requests`, `regression`; UI-клас у `ui`. Ізольовані динамічні локації, ресурси, регіони та користувачі; ADMIN для підготовки. Контекст ресурсів: вибране доступне «Звідки», а до вибору — поточна локація користувача. Читання селекторів не змінює залишків; конкурентні інваріанти заявок не змінюються, нова перевірка перегонів для цього scope не потрібна.\n\n- **TC-TR-VIS-API-001 [AC-19]:** `TransportRequestVisibilityApiTest#locationTreeHonorsRegions` — дерево містить власну й відкриту локації, не містить контрольну приховану.\n- **TC-TR-VIS-API-002 [AC-19]:** `TransportRequestVisibilityApiTest#locationSearchHonorsRegions` — пошук за маркером і точною назвою не розкриває приховану локацію.\n- **TC-TR-VIS-API-003 [AC-20]:** `TransportRequestVisibilityApiTest#cargoSearchAndPaginationHonorResourceRegions` — дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.\n- **TC-TR-VIS-API-004 [AC-20]:** `TransportRequestVisibilityApiTest#cargoWithoutDepartureHonorsActorScope` — без storageId немає переходу до глобального довідника прихованих ресурсів.\n- **TC-TR-VIS-API-005 [AC-20]:** `TransportRequestVisibilityApiTest#hiddenLocationStockCannotBeReadThroughCargoOptions` — storageId сторонньої локації не розкриває її залишків через логістичний API.\n- **TC-TR-VIS-API-006 [AC-20]:** `TransportRequestVisibilityApiTest#revokedResourceDisappearsOnRepeatedSearch` — arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.\n- **TC-TR-VIS-API-007 [AC-19, AC-20]:** `TransportRequestVisibilityApiTest#selectorReadsDoNotChangeRequestsOrInventory` — повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.\n- **TC-TR-VIS-API-008 [AC-19, AC-20]:** `TransportRequestVisibilityApiTest#fullAccessAndAdminRetainEligibleOptions` — власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.\n- **TC-TR-VIS-UI-001 [AC-19]:** `TransportRequestVisibilityUiTest#fromPickerHidesOutsideRegionLocation` — реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.\n- **TC-TR-VIS-UI-002 [AC-19]:** `TransportRequestVisibilityUiTest#toPickerHidesOutsideRegionLocation` — та сама перевірка для «Куди».\n- **TC-TR-VIS-UI-003 [AC-24, AC-20]:** `TransportRequestVisibilityUiTest#cargoPickerHidesOutsideRegionResource` — «Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.\n- **TC-TR-VIS-UI-004 [AC-20]:** `TransportRequestVisibilityUiTest#cargoPickerRefreshesAfterResourceRevocation` — ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.\n\nЗвіт нового прогону та фактичне покриття: `docs/audits/2026-12-17/transport-request-visibility-r1/report.md`.\n\nОстанні результати 12 кейсів областей видимості на dev (r2 + цільовий повтор r3): **2 PASS / 10 FAIL / 0 SKIP**, без configuration failures. AC-19/20 мають підтверджений дефект: глобальні локації й ресурси з'являються в селекторах поза областями, ресурс не зникає після відкликання; API також розкриває `stockAmount` прихованої локації. Ізоляція читання та FULL_ACCESS/ADMIN проходять. Збої фокуса тестового helper виправлені та перевірені окремим повтором; вони не класифіковані як продуктовий дефект. Cleanup обох прогонів підтверджено. Первинні AC-01…18 цим запуском не перетестовувалися.\n\nВимоги, 12 кейсів і результати перевірено в обох TCM. Окремі прогони: production [r2](http://tcm.local/test-runs/730), [r3](http://tcm.local/test-runs/731); stage [r2](http://localhost:18100/test-runs/402), [r3](http://localhost:18100/test-runs/403). Синтетичний об'єднаний прогін не створювався.\n\n## Роль користувача «Комірник: заявки на транспорт» (уточнено 18.12.2026)\n\nОстаннє явне уточнення користувача замінює попередню інтерпретацію ролі локації: перевірити створення заявки з названою роллю та відмову без неї. Старі результати location-role не оцінюють цей контракт і не доводять дефекту. AC-21…23 та стабільні TC-TR-ROLE-UI-001…006 оновлено; старі прогони зберігаються як історія попереднього scope.\n\n`TransportRequestRoleTest`, fixture `TransportRequestRoleFixture`, suite `transport-request-role` (також transport-requests/ui/regression). Два окремі комірники на однаковій динамічній локації RELOCATIONS; названу користувацьку роль призначено одному, прямі create grants відсутні. Перевірки API/UI, відмов, відкликання/повернення та ізоляції. Останні фактичні результати шести кейсів (r2+r3): **6 PASS / 0 FAIL / 0 SKIP**, без configuration failures. З названою роллю створення через API та реальний UI успішне; без ролі API403 і UI403; відкликання блокує replay/стару форму, повернення відновлює API-створення. Нових/змінених сторонніх заявок і stock effects немає. Framework: **193 PASS**, включно з RegressionSuiteCompletenessTest; cleanup усіх трьох прогонів підтверджено. Початкові r1/r2 мали виправлені помилки UI-helper, не продуктові дефекти. Роботу завершено; AC-21…23 виконані в уточненому scope.\n\n[Звіт](audits/2026-12-18/transport-request-user-role-r1/report.md).\n\nTCM вимоги/кейси: [production](http://tcm.local/features/237), [stage](http://localhost:18100/features/167). Окремі прогони: API r2 — [production784](http://tcm.local/test-runs/784), [stage456](http://localhost:18100/test-runs/456); UI r3 — [production785](http://tcm.local/test-runs/785), [stage457](http://localhost:18100/test-runs/457). Окремого синтетичного прогону6PASS не створювали. Історія помилок helper: [production783](http://tcm.local/test-runs/783), [stage455](http://localhost:18100/test-runs/455). Широкий транспортний lifecycle/AC-01…20 цим запуском не перетестовувалися.\n\n## Додаткове покриття кастомного введення з областями видимості — 19.12.2026\n\nДжерело: вісім AC користувача для /logistics/my-requests/create. Зв’язок: AC користувача 1 → AC-04; 2 → AC-19; 3 → AC-20; 4/5 → AC-24; 6 → AC-01/04/07; 7 → AC-19/20/24; 8 → AC-14/19/20. Чинні очікування не змінені під відповіді ERP.\n\n- **TC-TR-VIS-API-009 [AC-24, AC-04, AC-14]:** `TransportRequestVisibilityApiTest#customHiddenNamesAndMixedRequestsPersistWithoutBinding` — чотири комбінації custom/dictionary/mixed, приховані назви, точні текстові snapshots без ID, repeated GET і незмінні довідники/залишки/переміщення.\n- **TC-TR-VIS-API-010 [AC-01, AC-24]:** `TransportRequestVisibilityApiTest#customPayloadRetainsValidation` — відсутні mandatory поля та невалідні вантажі відхиляються; неочікувані успіхи tracked для cleanup.\n- **TC-TR-VIS-API-011 [AC-19, AC-24]:** `TransportRequestVisibilityApiTest#revokedLocationDisappearsButCustomTextStillSaves` — відкликання локації, replay tree/search, незалежне збереження її назви текстом.\n- **TC-TR-VIS-API-012 [AC-19]:** `TransportRequestVisibilityApiTest#locationPaginationAndAliasesHonorRegions` — keyset q/after/size=1 та доступні/приховані аліаси.\n- **TC-TR-VIS-UI-005 [AC-24, AC-04, AC-14]:** `TransportRequestVisibilityUiTest#hiddenNamesCanBeTypedWithoutBindingAndReopened` — реальне custom введення трьох прихованих назв без підстановки атрибутів, submit та edit reload.\n- **TC-TR-VIS-UI-006 [AC-04, AC-07, AC-14]:** `TransportRequestVisibilityUiTest#dictionaryAndMixedFieldsSubmitAndReopen` — довідникова й змішана форма через UI, GET і повторне відкриття.\n- **TC-TR-VIS-UI-007 [AC-20]:** `TransportRequestVisibilityUiTest#cargoUsesWorkspaceThenSelectedDeparture` — autocomplete до вибору from і після зміни відправника.\n- **TC-TR-VIS-UI-008 [AC-19, AC-24]:** `TransportRequestVisibilityUiTest#locationRevocationKeepsCustomInputAvailable` — reload після відкликання локації, відсутня entity-option, власний текст доступний.\n\nРоль arrange — ADMIN. Restricted/FULL_ACCESS користувачам додано лише системну роль «Комірник: заявки на транспорт», що дозволяє створення; області видимості контролюються власними REGIONS/FULL_ACCESS локаціями. Дані й батьківські локації динамічні, без fixed ID. Нові заявки tracked та у cleanup переводяться в CANCELLED із repeated GET; історія зберігається.\n\n### Результат 19.12.2026: кастомне введення та видимість\n\nПовний suite: 9 PASS / 13 FAIL / 0 SKIP; уточнення чотирьох кейсів — 0 PASS / 4 FAIL / 0 SKIP. Configuration failures=0. Останній результат кожного з 22 кейсів: 9 PASS / 13 FAIL; це сукупність реальних прогонів, окремий штучний run не створювався. Framework 193 PASS. Кастомне збереження/відсутність binding і незмінність запасів підтверджені, але фіча не виконує всі AC через витік пошукових API/ресурсних опцій, неправильні аліаси, звуження FULL_ACCESS дерева та дату/час. [Звіт і AC traceability](audits/2026-12-19/transport-custom-visibility-r1/report.md). Production прогони [830](http://tcm.local/test-runs/830), [831](http://tcm.local/test-runs/831); stage [502](http://localhost:18100/test-runs/502), [503](http://localhost:18100/test-runs/503).\n",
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
          "TC-TR-UI-001",
          "TC-TR-VIS-API-010"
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
        "text": "У кожному з трьох полів «Звідки», «Куди», «Що веземо» можна вибрати доступну довідникову сутність або ввести власний текст. Заявки з довідниковими, кастомними й змішаними значеннями зберігаються та відтворюються при повторному відкритті без змін; адреса текстового місця належить лише цій заявці. Чинна валідація обов’язкових полів і характеристик вантажу зберігається.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-UI-003",
          "TC-TR-VIS-UI-006"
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
        "text": "Обидва селектори «Звідки» та «Куди» враховують області видимості локацій користувача/поточного контексту за правилами REQ-REGION: у режимі REGIONS власна та відкриті локації доступні, сторонні приховані; FULL_ACCESS зберігає широку видимість. Дерево, пошук, аліаси, пагінація та прямий API отримання варіантів не обходять обмеження. Після відкликання доступу сутність зникає з повторно завантажених пропозицій.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-VIS-API-001",
          "TC-TR-VIS-API-002",
          "TC-TR-VIS-API-007",
          "TC-TR-VIS-API-008",
          "TC-TR-VIS-API-011",
          "TC-TR-VIS-API-012",
          "TC-TR-VIS-UI-001",
          "TC-TR-VIS-UI-002",
          "TC-TR-VIS-UI-008"
        ]
      },
      {
        "id": 1322,
        "acId": "AC-20",
        "text": "Селектор «Що веземо» враховує області видимості ресурсів за правилами REQ-REGION: показує дозволені ресурси й приховує сторонні як у залишках, так і в довіднику, включно з пошуком, наступними сторінками та станом без вибраного «Звідки». Контекстом є вибране «Звідки», а до вибору — поточна локація користувача. Відкликання доступу враховується після повторного відкриття/пошуку; прямий API варіантів не розкриває залишків недоступної локації. Довільний текст за AC-04 залишається доступним без прив'язки до прихованої сутності.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-VIS-API-003",
          "TC-TR-VIS-API-004",
          "TC-TR-VIS-API-005",
          "TC-TR-VIS-API-006",
          "TC-TR-VIS-UI-004",
          "TC-TR-VIS-UI-007"
        ]
      },
      {
        "id": 1358,
        "acId": "AC-21",
        "text": "Комірник із призначеною роллю користувача «Комірник: заявки на транспорт» може створити валідну заявку через API та реальний UI. Повторний GET підтверджує автора, маршрут, вантаж і статус NEW. Для перевірки призначається саме названа роль, без прямого logistics-request.create grant.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-ROLE-UI-001",
          "TC-TR-ROLE-UI-004"
        ]
      },
      {
        "id": 1359,
        "acId": "AC-22",
        "text": "Комірник без цієї ролі та без альтернативного дозволу створення не може створити заявку: пункт/дія створення у UI недоступні, прямий URL не обходить обмеження, валідний POST повертає 403. Наявність RELOCATIONS у локації цього не змінює. Відмова не створює заявку й не змінює існуючі заявки, залишки або переміщення.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-ROLE-UI-002",
          "TC-TR-ROLE-UI-005"
        ]
      },
      {
        "id": 1360,
        "acId": "AC-23",
        "text": "Відкликання ролі блокує повтор того самого валідного POST у чинній сесії та надсилання вже відкритої форми. Повернення ролі відновлює створення. Інший комірник без ролі залишається без доступу; існуючі заявки, залишки й переміщення незмінні.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-ROLE-UI-003",
          "TC-TR-ROLE-UI-006"
        ]
      },
      {
        "id": 1374,
        "acId": "AC-24",
        "text": "Власний текст зберігається навіть за точного збігу з назвою прихованої локації чи ресурсу; збіг не блокує введення й не підтверджує існування сутності. Текст не отримує storageId/resourceId автоматично; адреса, одиниця, вага та залишок прихованої сутності не підставляються. Введення не створює запису в довіднику. Після відкликання доступу кастомне введення залишається доступним.",
        "featureDbId": 237,
        "featureId": "REQ-LOG-TR",
        "featureTitle": "Заявки на транспорт між локаціями",
        "testIds": [
          "TC-TR-VIS-API-009",
          "TC-TR-VIS-UI-003",
          "TC-TR-VIS-UI-005"
        ]
      }
    ]
  },
  "cases": [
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
      "executionStatus": "PASS",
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
      "title": "Названа роль комірника дозволяє створення через API",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-21",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3082,
      "testId": "TC-TR-ROLE-UI-002",
      "title": "Без ролі валідний POST заявки відхилено",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-22",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3083,
      "testId": "TC-TR-ROLE-UI-003",
      "title": "Відкликання та повернення користувацької ролі контролюють API",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-23",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3084,
      "testId": "TC-TR-ROLE-UI-004",
      "title": "Комірник із роллю надсилає заявку через реальний UI",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-21",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3085,
      "testId": "TC-TR-ROLE-UI-005",
      "title": "Без ролі UI і прямий URL не дозволяють створення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-22",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3086,
      "testId": "TC-TR-ROLE-UI-006",
      "title": "Відкликання ролі блокує submit уже відкритої форми",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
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
      "executionStatus": "PASS",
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
      "executionStatus": "FAIL",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3120,
      "testId": "TC-TR-VIS-API-009",
      "title": "чотири комбінації custom/dictionary/mixed, приховані назви, точні текстові snapshots без ID, repeated GET і незмінні довідники/залишки/переміщення.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-24",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3121,
      "testId": "TC-TR-VIS-API-010",
      "title": "відсутні mandatory поля та невалідні вантажі відхиляються; неочікувані успіхи tracked для cleanup.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3122,
      "testId": "TC-TR-VIS-API-011",
      "title": "відкликання локації, replay tree/search, незалежне збереження її назви текстом.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3123,
      "testId": "TC-TR-VIS-API-012",
      "title": "keyset q/after/size=1 та доступні/приховані аліаси.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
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
      "executionStatus": "PASS",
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
      "executionStatus": "PASS",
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
      "acId": "AC-24",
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
    },
    {
      "id": 3124,
      "testId": "TC-TR-VIS-UI-005",
      "title": "реальне custom введення трьох прихованих назв без підстановки атрибутів, submit та edit reload.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-24",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3125,
      "testId": "TC-TR-VIS-UI-006",
      "title": "довідникова й змішана форма через UI, GET і повторне відкриття.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3126,
      "testId": "TC-TR-VIS-UI-007",
      "title": "autocomplete до вибору from і після зміни відправника.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-20",
      "featureId": "REQ-LOG-TR"
    },
    {
      "id": 3127,
      "testId": "TC-TR-VIS-UI-008",
      "title": "reload після відкликання локації, відсутня entity-option, власний текст доступний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-19",
      "featureId": "REQ-LOG-TR"
    }
  ]
}
```
