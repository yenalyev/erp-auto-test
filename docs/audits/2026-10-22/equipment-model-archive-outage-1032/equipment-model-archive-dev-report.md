# Архівація моделі обладнання на dev

22.10.2026: **10 PASS / 4 FAIL / 0 SKIP**. BUILD FAILURE; помилок setup/cleanup: 1.

Suite: Equipment Model Archive. Початок: 2026-10-22T10:30:08 EEST; завершення: 2026-10-22T10:32:03 EEST (Europe/Kyiv). 6 API-кейсів мають 7 виконань через AVAILABLE/IN_REPAIR; 7 UI-кейсів мають 7 виконань.

## Перевірене покриття

Архівація без несписаного обладнання; атомарна заборона для залишку й активної видачі; списання останньої одиниці; відмова повторної архівації; збереження метаданих та історичної одиниці; статус із назвою, категорією та пагінацією; початковий ACTIVE; скасування й підтвердження діалогу; reload; disabled-кнопка з поясненням; справжній автокомпліт і позитивний вибір активної моделі; повторна серверна валідація після появи залишку.

## Результати кейсів

- TC-EQA-API-003: PASS; виконань 1; 8138 мс.
- TC-EQA-API-001: PASS; виконань 1; 3938 мс.
- TC-EQA-API-004: PASS; виконань 1; 5689 мс.
- TC-EQA-API-005: PASS; виконань 1; 6491 мс.
- TC-EQA-API-002: PASS; виконань 2; 7228 мс.
- TC-EQA-API-006: PASS; виконань 1; 4262 мс.
- TC-EQA-UI-006: PASS; виконань 1; 6763 мс.
- TC-EQA-UI-003: PASS; виконань 1; 4485 мс.
- TC-EQA-UI-004: PASS; виконань 1; 7126 мс.
- TC-EQA-UI-001: FAIL; виконань 1; 2617 мс.
- TC-EQA-UI-007: FAIL; виконань 1; 281 мс.
- TC-EQA-UI-005: FAIL; виконань 1; 289 мс.
- TC-EQA-UI-002: FAIL; виконань 1; 278 мс.

Останні чотири UI-сценарії завершились помилкою підготовки даних: dev повернув HTTP 503 `no available server` на POST обладнання та PUT статусу. Вони не дійшли до перевірки архівації. HTTP 503 також перервав cleanup UI fixture. Це збережені FAIL, без перетворення на SKIP.

## Регресія довідника

**13 PASS / 0 FAIL / 0 SKIP**, BUILD SUCCESS. Перевірено старі пошук, категорії, сортування, пагінацію та метадані з новими колонками. Кейси TC-EQD-UI-002 і TC-EQD-UI-003 актуалізовано в коді та обох TCM.

## Очищення та попередні спроби

Перша спроба мала 14 PASS, але завершилася помилкою cleanup: CREATED внутрішню видачу не можна видалити. Cleanup виправлено: завершити видачу, списати одиницю, видалити незалежні отримання, архівувати моделі й власні локації. Історія FINISHED, її отримання та категорія зберігаються через правила API. Усі моделі cleanup перевіряє як ARCHIVED з equipmentCount=0. Попередні спроби recovery із configuration failure та SKIP не імпортовано як успішні прогони. Маніфест recovery обмежений двома власними переміщеннями 25709 і 25727; IDs звірено з фактичними відповідями API.

## TCM та докази

Документація, 4 AC та 13 кейсів з automation links прочитані назад після публікації: [prod TCM](http://tcm.lab/projects/1?feature=177), [stage TCM](http://localhost:18100/projects/1?feature=172). 13 підсумкових run items відображають 14 фактичних виконань; для двох AVAILABLE/IN_REPAIR зберігається гірший статус і сумарний час. Прогони мають environment=dev.

Очищення поточного UI fixture **не завершено через 503**. Очікують відновлення власні локації 4840/4841, категорія 39 та 6 одиниць із моделями `eqarchive-59c7ee34`. API fixture очищено; recovery обох переміщень першої спроби завершено. [Точний маніфест залишених даних](equipment-model-archive-pending-cleanup.json).

- Prod TCM: Test Run 162; імпорт і readback перевірені.
- Stage TCM: Test Run 223; імпорт і readback перевірені.

[Результати JSON](equipment-model-archive-dev-results.json), [TestNG XML](equipment-model-archive-dev-testng.xml), [регресія](equipment-model-archive-dictionary-regression.json), [скриншоти й cleanup](equipment-model-archive-evidence/).

Локальні Maven/Surefire/Allure: `C:\Users\gigam\IdeaProjects\erp-auto-test\target\equipment-model-archive-dev-20261022-verified`. Повторний запуск: `powershell -ExecutionPolicy Bypass -File scripts/run_equipment_model_archive_dev.ps1`.
