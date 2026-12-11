# Парсинг Excel-накладних — dev, 24.11.2026

**Робота агента: завершено обране покриття 15 сценаріїв, виявлено продуктовий дефект. Стан продукту: 14 PASS / 1 FAIL / 0 SKIP за останнім фактичним результатом кожного кейсу; фіча має race-дефект запам'ятовування зіставлень.** Це підсумок r4 та окремого ретесту r6, не вигаданий єдиний прогін. [Результати з походженням кожного статусу](latest-results-with-provenance.json).

Контракт — [REQ-REL-INVOICE-IMPORT](../../../REQ-REL-INVOICE-IMPORT.md); користувач явно дозволив відновити його з коду. ERP: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; endpoint додатково підтверджено фактичними HTTP-запитами прогонів. Production ERP не тестувався. Повне покриття всіх Excel-макетів та кожної гілки коду не заявляється; конкретні межі наведено нижче.

## Ревізії SUT

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, незбережені зміни. Локальний develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`; fetch forgejo успішний, отримано і прочитано `forgejo/develop=a3097385fa34194c763313ddeae0d1423adf31a3`; develop відстає на 219, власних комітів 0. Checkout не оновлено через незбережені зміни.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, незбережені зміни. Локальний develop `3d7bbc089eb320b8918e7a43f79492023f13a836`; fetch forgejo успішний, отримано і прочитано `forgejo/develop=4a8c035e607ab4144e3d4708d143b9bbce427341`; develop відстає на 309, власних комітів 0. Checkout не оновлено через незбережені зміни.

Читання SUT — через `git show`/`git grep` отриманих refs. У межах цієї роботи файли SUT не змінювалися. Ці SHA не підтверджують ревізію розгорнутого dev.

Під час фінальної звірки спільний backend `forgejo/develop` уже вказував на `da7e4b23f3ea528d343b317451fc218c3cd8ed59` після стороннього оновлення ref. `git diff a3097385..da7e4b23` підтвердив відсутність змін у прочитаних invoiceimport parser/matcher/reader, InvoiceParseFacade/Validator, RelocationController, InvoiceController, ResourceReconciliationService/Facade та ParseInvoiceIT. Критичний метод saveReconciliation додатково прочитано за pinned SHA `a3097385...`; контракт тестів не змінився. Frontend ref лишився `4a8c035e...`.

## AC → TC → метод → результат

- AC-01 → TC-REL-IP-API-001/002 → InvoiceImportApiTest.xlsxPreservesInvoiceValues / xlsPreservesInvoiceValues → **PASS, r4**. Базовий 7-колонковий шаблон, XLSX/XLS, metadata, десяткові значення, footer. Доказ: відповідні методи [TestNG r4](invoice-import-dev-20261124-r4/testng-results.xml) та Invoice parse response в [індексі](invoice-import-dev-20261124-r4-results.json).
- AC-02 → TC-REL-IP-API-003/008 → partialRowsRemainAvailable / accountingAliasOverridesNameSuggestions → **PASS виконаних варіантів, r4; часткове покриття AC**. Точне ім'я, MATCHED/UNMATCHED/unrecognized, SUGGESTED та пріоритет ACCOUNTING alias при replay того самого файлу. Кілька точних однакових назв не включені в цей ризик-орієнтований прогін; для повного AC потрібен окремий сценарій неоднозначного exact match. Доказ: TestNG та parse responses r4.
- AC-03 → TC-REL-IP-API-004/005/006 → unsupportedFileIsRejected / brokenWorkbookIsRejected / emptyWorkbookIsRejected → **PASS, r4**. HTTP 400, errors.field=file, стан незмінний; докази Invalid invoice response та TestNG r4.
- AC-04 → TC-REL-IP-API-007 → recipientPermissionIsEnforced → **PASS, r4**. Новий owner має 200 на власній recipient та 403 на control; користувач не admin. Кожний API сценарій перевіряє незмінність каталогу, залишків і журналу. Доказ: TestNG r4 та cleanup actor enabled=false.
- AC-05 → TC-REL-IP-UI-001/002 → uploadPreviewAndCancel / resolveRowsAndApplyToForm → **PASS, r4**. Справжнє завантаження; preview/cancel, unknown/delete та quantity validation. Доказ: [preview](invoice-import-dev-20261124-r4/562ae2e2-7eff-42c6-94b6-36afa728c9bd-attachment.png), [форма після apply](invoice-import-dev-20261124-r4/fd673f0a-1a43-4a74-8f28-6a1705128e62-attachment.png), TestNG r4.
- AC-06 → TC-REL-IP-UI-002/004, TC-REL-IP-API-010 → resolveRowsAndApplyToForm / rememberedMappingAndReceiptPersist / concurrentAccountingMappingsStayUnique → **UI PASS: r4/r6; конкурентний сценарій FAIL: r4**. Перенесення без remember; ручний candidate із remember; replay; UI submit; GET партії/залишку й побайтове читання оригінального файлу пройшли. Однакові mapping запити — 200/500, сумісні — 200/200; дублювання немає. Докази: [TestNG r6](invoice-import-dev-20261124-r6/testng-results.xml), [індекс r6](invoice-import-dev-20261124-r6-results.json), race-докази нижче.
- AC-07 → TC-REL-IP-UI-003/005, TC-REL-IP-API-009 → invalidUploadDoesNotCallParser / unknownTemplateHasNoApplicableRows / unknownTemplateReturnsUnrecognizedRows → **PASS виконаних варіантів, r4; часткове runtime-покриття AC**. Формат, >25MiB без HTTP parse, невідомий шаблон із unrecognizedRows пройшли. Кнопка без отримувача прочитана в коді, runtime-сценарій виключено: штатна форма бере отримувача з workspace, стабільний UI flow без нього не надається. Доказ: TestNG та UI screenshots r4. Code review цього guard не позначено як виконаний автотест.

## Безпека прогону та регресія

Новий підтримуваний suite `invoice-import`; обидва класи включені до `regression.xml`. Maven запускається з `env=dev`, `use.database=false`, `ssh.enabled=false`, `suite.artifact.sweep=false`, `tcm.enabled=false`, `google.sheets.enabled=false`. Окреме явне завантаження результатів у TCM з readback. Parse не змінює спільного стану, тому конкурентний сценарій парсингу не потрібен. Підготовка створює власні локації/ресурси/актора, cleanup деактивує лише відстежені ID та перевіряє їх повторним GET.

Для збереження ACCOUNTING mappings прочитано `references/concurrency.md`. Використано прогріту сесію, CyclicBarrier, System.nanoTime для початку/кінця запитів, перевірку перекриття, повторний GET та cleanup усіх mappings на власних ресурсах, включно з неочікуваними дублікатами. Перекриття HTTP не доводить перекриття транзакцій БД.

Після змін тестового коду suite `framework` пройшов: 156 PASS, зокрема RegressionSuiteCompletenessTest. Після появи сторонніх нових тестів у спільному checkout додатковий фінальний RegressionSuiteCompletenessTest також пройшов: 1 PASS. Повна ERP-регресія не потрібна для доданого покриття, не запускалася.

## Історія виконань

- r1/r2: компіляція зупинилася до ERP. Виправлено власні помилки неоднозначного assert, доступу до private provider та ланцюжка void Playwright assertion. Початковий каскад помилок у EntityChangeRequestApiTest зник після зміни, яка з'явилася у спільному checkout; цей файл у межах цієї роботи не редагувався. Це не продуктові дефекти й не TCM-прогони.
- r3: **0 PASS / 5 FAIL / 10 SKIPPED**, 10 configuration failures arrangeImport. Причина — наша fixture використовувала непідтримуваний `storageId` для журналу замість `receiverIds`; власне парсинг не перевірено. Фільтр виправлено. TestNG Maven summary рахує 16 tests / 6 failures / 10 skipped з урахуванням конфігураційного збою; 15 бізнес-методів мають наведені вище статуси.
- r3 cleanup: **45 локацій active=false та 30 ресурсів active=false**, підтверджено окремими Allure readback-вкладеннями; cleanup configuration failures немає. [Результати та докази](invoice-import-dev-20261124-r3-results.json), [санітизований TestNG](invoice-import-dev-20261124-r3/testng-results.xml). Текст помилки прибрано від сторонніх рядків загального журналу; причина збережена.
- r3 TCM: [production run 343](http://tcm.local/test-runs/343), [stage run 430](http://localhost:18100/test-runs/430). У кожному matched=15, unmatched/out-of-scope=0; результати перечитано. Історичний збій не позначено продуктовим дефектом.
- r4: **13 PASS / 2 FAIL / 0 SKIPPED**, configuration failures немає. API — 9 PASS / 1 FAIL; UI — 4 PASS / 1 FAIL. Продуктовий FAIL — TC-REL-IP-API-010. TC-REL-IP-UI-004 упав через власний тестовий endpoint: спроба читати згенеровану PDF-накладну замість оригінального вкладення. Файл був прикріплений, отримання та ручне зіставлення збережені; ретест із `/invoice/{id}/external-invoice?storageId=...` записується окремо.
- r4 cleanup: **45 локацій active=false, 30 ресурсів active=false, 1 актор enabled=false**. Власне отримання видалено, залишки повернулися до нуля, ACCOUNTING mappings на власних ресурсах видалені й перечитані як порожні; cleanup failures немає. [Результати й індекс доказів](invoice-import-dev-20261124-r4-results.json), [TestNG](invoice-import-dev-20261124-r4/testng-results.xml).
- r4 TCM: [production run 344](http://tcm.local/test-runs/344), [stage run 431](http://localhost:18100/test-runs/431); matched=15, unmatched/out-of-scope=0, readback підтверджено.
- Framework: **156 PASS / 0 FAIL / 0 SKIP**, configuration failures немає. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [TestNG доказ](framework-testng-results.xml). Python sync/report скрипти компілюються; whitespace перевірки власних файлів пройшли.
- r5: до TestNG не дійшло через сторонній новий `InventoryRevertUiTest`: відсутні `InventoryProcessesPage.showRequested()` / `revertAction(Long)` у snapshot компіляції. Ці сторонні файли не редагувалися. Не створено фіктивного TCM-прогону. Остаточні власні API/UI класи, їхні BaseTest/BaseFunctionalTest/BaseUITest, наявний UiScreenshotListener і RegressionSuiteCompletenessTest скомпільовано окремо `javac --release 21 -parameters` з тим самим Maven classpath та Lombok 1.18.40. Першу таку компіляцію доповнено пропущеним test-scope screenshot listener; фінальна — exit=0. `javap` підтвердив INVOICE_GET_EXTERNAL_DOWNLOAD у фінальному UI bytecode. Це обхід незавершеної сторонньої компіляції, без послаблення assert або зміни SUT.
- r6: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures немає. Через Maven Surefire виконано лише `InvoiceImportUiTest#rememberedMappingAndReceiptPersist`. GET оригінального вкладення — 200, байти ідентичні XLSX; номер/дата, одна партія з amount=1234.5, accResourceId=marker-A, paidAmount=3086.25; stock recipient=1234.5, sibling/control=0. Cleanup видалив отримання й mappings, перевірив stock=0 та архівацію 3 локацій/2 ресурсів. [Результат та докази r6](invoice-import-dev-20261124-r6-results.json). Race не повторювався.
- r6 TCM: [production run 347](http://tcm.local/test-runs/347), [stage run 434](http://localhost:18100/test-runs/434); matched=1, unmatched/out-of-scope=0, readback підтверджено. Підсумок останніх статусів 15 кейсів — 14 PASS / 1 FAIL, зі збереженням усіх попередніх прогонів.
- Фінальна перевірка повноти поточного regression.xml: **1 PASS**, [TestNG](completeness-final-testng.xml). Після цього тестовий Java-код не змінювався.

## Виявлений продуктовий дефект

**Одночасне запам'ятовування однакового ACCOUNTING зіставлення повертає HTTP 500 одному клієнту.** TC-REL-IP-API-010; dev, 24.11.2026 10:08:47 Europe/Kyiv.

Два POST `/resources/reconciliations` зі спільного початкового стану, `source=ACCOUNTING`, `externalId=IP56266feec439-same`, `resourceIds=[7175]` запущено через barrier з прогрітою ADMIN-сесією. Фактичне перекриття HTTP приблизно 497,6 мс. Статуси **200/500**, відповідь 500 — `Something went wrong`. GET показав рівно один mapping. Сумісна пара зі спільним externalId `IP56266feec439-shared` та ресурсами 7175/7176 перекривалася приблизно на 593,1 мс, дала **200/200**, рівно один mapping для кожного ресурсу. Каталог, залишки та журнал незмінні. Усі mappings прибрано.

Очікування — ідемпотентне збереження тієї самої трійки `source/externalId/resourceId`, обидва запити успішні, один mapping. У source `ResourceReconciliationService.saveReconciliation` спочатку читає `findByUniqueMapping`, потім робить `save`; V50 містить `UNIQUE(source, external_id, resource_id)`. Це вказує на можливий конфлікт конкурентного insert без обробки; причина на рівні БД/серверного stacktrace не підтверджена. Перекриття HTTP не доводить перекриття транзакцій.

Вплив: паралельні імпорти, що запам'ятовують те саме зіставлення, можуть отримати серверну помилку й попередження про незбережені зіставлення. Втрати залишків або дублювання mapping у цьому прогоні не виявлено. SUT не виправлявся; assert очікуваної поведінки залишається FAIL. Незмінний race не повторювався.

Докази: [HTTP 500](invoice-import-dev-20261124-r4/b6bf13ed-e033-496f-af6e-a601e483e4e8-attachment.txt); час, payload і GET readback — у [індексі r4](invoice-import-dev-20261124-r4-results.json).

## Тести та межі покриття

- [API клас](../../../../src/test/java/com/erp/tests/functional/invoice/InvoiceImportApiTest.java), [UI клас](../../../../src/test/java/com/erp/tests/ui/InvoiceImportUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/InvoiceImportFixture.java), [підтримуваний suite](../../../../src/test/resources/suites/invoice-import.xml).
- Зачеплена регресія входить у сценарії: незмінність каталогу/журналу/контрольної локації; зовнішнє отримання й відкат його залишку під час cleanup. Повна ERP-регресія та legacy генерація PDF не запускалися — SUT не змінювався.
- Не доведено підтримку всіх довільних Excel-макетів, військової багаторядкової шапки, формул/кількох аркушів; не виконано окремі runtime-сценарії рівно 25 MiB, кількох однакових точних назв і кнопки без workspace-отримувача. Останній стан штатна форма не надає: отримувач береться з workspace. Це межі ризик-орієнтованого покриття, не PASS неперевірених варіантів.

## TCM вимоги та кейси

- [Production: REQ, 7 AC та 15 automation=true кейсів](http://tcm.local/projects/1?feature=197), [readback](tcm-production-records.json).
- [Stage: REQ, 7 AC та 15 automation=true кейсів](http://localhost:18100/projects/1?feature=194), [readback](tcm-stage-records.json).

Фінальні статуси всіх 15 кейсів та незмінний текст усіх 7 AC звірено з фактичними прогонами: [production readback](tcm-production-final-readback.json), [stage readback](tcm-stage-final-readback.json). Докази доступні в цьому audit-каталозі; зовнішній Allure URL не вигадувався.

Конектори мають старі TCM_BASE_URL (`localhost:8100`, `tcm.lab`), тому використано прямий AI API правильних endpoints `http://tcm.local` і `http://localhost:18100`; токени у докази не додавалися.
