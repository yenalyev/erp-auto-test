# Генерація накладних без переміщення на dev

ERP `https://dev.cukerochka.sbs` · 4 грудня 2026 · suite `manual-invoice` і точкові UI-ретести.

Поля **«Хто видав»** і **«Відповідальний»** працюють як опційні текстові поля. Довільні значення зберігаються, їх можна очистити. Генерація основної та догенерація зворотньої з порожніми полями пройшли.

**Уточнення `AC-04`.** «Копіювати» відкриває заповнену форму. «Зберегти чернетку» створює окремий запис, а «Скасувати» до збереження повертає до журналу без копії. Початкові `FAIL` у `r1` і `r2` зафіксували старе очікування створення запису під час кліку. Користувач підтвердив поточну поведінку ERP як валідну. [Чинний AC-04](../../../REQ-REL-MANUAL-INVOICE.md) · [Форма одразу після копіювання](copy-prefilled.png)

## Контракт і покриття

- `AC-01` → `TC-MAN-INV-API-001`, `TC-MAN-INV-UI-001`, `TC-MAN-INV-UI-004` → `draftPersistsOptionalFreeTextAndAllowsClearing`, `draftFormSupportsFreeTextAndEmptyPeople`, `emptyPeopleAllowGenerationAndBothPrintActions` → **PASS**. Перевірено пропуск, довільний текст, очищення через PUT і повторний GET. [Порожні редактори](optional-people.png) · [Догенерація без відповідального](return-optional.png)
- `AC-02` → `TC-MAN-INV-API-002`, `TC-MAN-INV-API-004`, `TC-MAN-INV-UI-002` → `overstockDraftIsListedWithoutNumberOrPrint`, `generationRechecksStockAndKeepsInvoiceAtExactBalance`, `overstockShowsValidationAndStillSavesDraft` → **PASS**. При запасі 8 кількість 9 лишається у чернетці. Генерація допускає рівно 8. Після дій початковий і контрольний залишки збігаються. [Попередження](overstock.png)
- `AC-03` → `TC-MAN-INV-API-005`, `TC-MAN-INV-UI-004` → `lateReturnPersistsFreeTextAndPrintsA4WithoutQuantity`, `emptyPeopleAllowGenerationAndBothPrintActions` → **PASS**. Окремий запит і дія журналу додають зворотню до того самого документа. Типова дата, номенклатура та `-П` підтверджені повторним GET. Повторний запит повертає `409`.
- `AC-04` → `TC-MAN-INV-UI-003` → `copyDraftRebuildsDefaultsAndValidatesAvailableStock` → **PASS у r4**. Контрольні запити журналу показали початковий набір ID після відкриття форми та після скасування. Після повторного копіювання і збереження з’явилась рівно одна чернетка з власним ID і без номера. Перевірено актуальні типові поля, склад, ресурси, кількість `9` за запасу `8`, ознаку зворотньої та стан вихідного документа. Для згенерованої накладної відкриття заповненої форми перевірено в `TC-MAN-INV-UI-004`. Окрему перевірку зв’язку з джерелом на рівні БД залишено поза обсягом прогону. [Після скасування](copy-cancel-r4.png) · [Після збереження](copy-saved-r4.png)
- `AC-05` → `TC-MAN-INV-API-005`, `TC-MAN-INV-UI-004`, `TC-MAN-INV-UI-002` → `lateReturnPersistsFreeTextAndPrintsA4WithoutQuantity`, `emptyPeopleAllowGenerationAndBothPrintActions`, `overstockShowsValidationAndStillSavesDraft` → **PASS**. Обидва файли мають одну сторінку A4 `595.304 × 841.89 pt`. Рядки видачі містять `7.625`, обидві клітинки кількості зворотньої порожні. Запити PDF чернетки повертають `404`. [Рядок видачі](invoice-issue-1.png) · [Рядок повернення](invoice-return-1.png)
- `AC-06` → `TC-MAN-INV-API-002`, `TC-MAN-INV-UI-005` → `overstockDraftIsListedWithoutNumberOrPrint`, `journalFiltersAndExpandsResources` → **PASS**. API перевірив пошук за локацією, автором, ресурсом і датою. UI підтвердив три показані позиції, розгортання і згортання четвертої, пошук, очищення, висхідне сортування й фільтрацію за періодом. [Розгорнутий перелік](journal-expanded.png)
- `AC-07` → `TC-MAN-INV-API-006` → `concurrentGenerationUsesUniqueNumbersAndRejectsDoubleSubmit` → **PASS**. Клієнтські запити перекрилися приблизно на 489 і 555 мс. Для різних чернеток отримано `200` і `200` з різними номерами. Для одного ID отримано `200` і `409`. Повторний GET підтвердив номер і кількість. Перекриття клієнтів фіксує одночасність запитів, а часової шкали транзакцій БД немає.
- `AC-08` → `TC-MAN-INV-API-003`, `TC-MAN-INV-UI-005` → `invoicePermissionFollowsLocationScope`, `journalFiltersAndExpandsResources` → **PASS**. Керівник із грантом локації створив і прочитав власну чернетку. Сторонні GET і POST повернули `403`. Після вибору контрольного складу без фічефлага кнопка створення й пункт меню стали недоступні.

## Прогони dev

- `r1` — **9 PASS, 2 FAIL, 0 SKIP**. Копія не з’явилася в журналі. Перевірка згортання помилково натискала `Escape`, а порівняння кількостей у копії враховувало різний масштаб одного числа.
- `r2` — **2 PASS, 2 FAIL, 0 SKIP**. Після виправлення порівняння чисел у кейсі копії лишився один `FAIL` за старим очікуванням. У перевірці журналу пройшло згортання штатною кнопкою, а очікування висхідного порядку після одного кліку не врахувало проміжний стан сортування.
- `r3` — **1 PASS, 0 FAIL, 0 SKIP**. Пройшла розширена перевірка журналу. Підсумок за останнім результатом кожного кейсу перед уточненням `AC-04` був **10 PASS, 1 FAIL, 0 SKIP**. [Перелік методів і статусів](results.md)
- `r4` — **2 PASS, 0 FAIL, 0 SKIP**. Пройшли оновлене копіювання та суміжне збереження чернетки з перевищенням запасу. [Витяг результатів](results.md#dev-r4)

## Перевірки автотестів

Фінальний `framework` — **191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` підтвердив реєстрацію класів у regression. Суміжне покриття включає доступ, журнал, залишки й друк цього типу накладних. [Витяг результатів](results.md#framework)

## Очищення

Видалено тестові чернетки та посіви запасів. `cleanupInvoiceStock` пройшов у всіх чотирьох прогонах. Повторні GET звірили `active=false` для 20 власних локацій. За погодженням сім згенерованих документів із попередніх прогонів залишилися в архівованих локаціях `15046`, `15050` і `15054`.

## Синхронізація TCM

- **Production TCM** — повторно прочитано вимогу, 8 AC, 11 кейсів і результати прогонів ERP dev. [Вимога](http://tcm.local/features/212) · [Копіювання](http://tcm.local/test-cases/2658) · [r1](http://tcm.local/test-runs/477) · [r2](http://tcm.local/test-runs/478) · [r3](http://tcm.local/test-runs/479) · [r4](http://tcm.local/test-runs/480)
- **Stage TCM** — повторно прочитано вимогу, 8 AC, 11 кейсів і результати тих самих прогонів ERP dev. [Вимога](http://localhost:18100/features/136) · [Копіювання](http://localhost:18100/test-cases/1504) · [r1](http://localhost:18100/test-runs/174) · [r2](http://localhost:18100/test-runs/175) · [r3](http://localhost:18100/test-runs/176) · [r4](http://localhost:18100/test-runs/177)

## Джерела та середовище

Макет Claude вимагає входу. Контракт перевірено за описом користувача, отриманим кодом Forgejo та dev. [Макет](https://claude.ai/artifact/BATLCsLQbBhXzsEBN6t7n5#play-15dd8cd198dd)

- Backend `tk`. Підтверджено `git fetch forgejo`, гілка робочої копії `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Отримано й прочитано `forgejo/develop` `f3da14f5c86a6925040e4b9e8d4e200530c0db52`. Локальна `develop` має `0` власних комітів і відстає на `356`. Через локальні зміни читався отриманий ref. Перевірено `RelocationInvoiceController`, `RelocationInvoiceValidator`, `ManualRelocationInvoiceFacade`, `RelocationInvoiceService` та міграцію `V243`. [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend `tk-ui`. Підтверджено `git fetch forgejo`, гілка робочої копії `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Отримано й прочитано `forgejo/develop` `ee0c69ee12571a2ae0a90fb0f3dc17a1149792e2`. Локальна `develop` має `0` власних комітів і відстає на `461`. Через локальні зміни читався отриманий ref. Перевірено сторінки журналу й форми, `useRelocationInvoiceForm`, `ReturnInvoiceDialog` і обробник відкриття PDF. [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)
