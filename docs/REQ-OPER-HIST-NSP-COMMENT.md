# Історія операцій — «Використано» — коментар несерійного виробу

Вимога користувача від 27.10.2026: у колонці «Коментар» для несерійного виробу відображати «Опис операції».

Пов'язана вимога: `REQ-OPER-HIST`, `AC-20`. Середовище: ERP dev, `https://dev.cukerochka.sbs`, backend `/server`. Production ERP не запускається.

## Контракт і межі

- Для кожного використаного ресурсу `USED` коментар дорівнює `NonSeriesProduction.description`, а не назві виробу. Перевіряються IN_PROGRESS і DONE та два ресурси однієї операції.
- Текст з українськими літерами, лапками та символами `<>&` зберігається як текст. Повторне відкриття й UI-фільтр «Використано» не змінюють його.
- Порожній необов'язковий опис показується порожнім. Окремий сусідній запис має власний опис.
- Регресійне очікування: PUT зі snapshot GET та зміненим/очищеним description оновлює коментар без додаткового списання; кількості, ресурс, дата, локації та сусідні записи залишаються незмінними.
- Перевірки API й UI виконуються як ADMIN на двох власних динамічних локаціях. Повторне читання історії стабільне; окрема контрольна локація не містить рядків першої. Це перевірка ізоляції даних, а не повна RBAC-матриця.
- API підготовлює операції; вимога до клітинки колонки перевіряється реальним Playwright UI. Створення/редагування через UI та Excel не входять до цієї зміни.

## Кейси й автотести

- `TC-NSP-HIST-CMT-API-001`: `NonSeriesHistoryCommentApiTest#inProgressDescriptionAppearsOnEveryUsedResource` — два ресурси, сусідня операція, повторне читання ADMIN, окрема контрольна локація.
- `TC-NSP-HIST-CMT-API-002`: `NonSeriesHistoryCommentApiTest#doneDescriptionAppearsOnEveryUsedResource` — та сама перевірка для DONE.
- `TC-NSP-HIST-CMT-API-003`: `NonSeriesHistoryCommentApiTest#editingAndClearingDescriptionPreservesUsageAndSibling` — snapshot PUT, повторне читання, очищення, незмінність залишків і сусідів.
- `TC-NSP-HIST-CMT-UI-001`: `NonSeriesHistoryCommentUiTest#descriptionSurvivesReloadAndUsedCardFilter` — точна клітинка «Коментар», повторне відкриття і фільтр «Використано» у списку операцій.
- `TC-NSP-HIST-CMT-UI-002`: `NonSeriesHistoryCommentUiTest#emptyAndEditedDoneDescriptionAreRenderedAsText` — DONE, порожнє значення, зміна опису, повторне відкриття як ADMIN.

Suite: `operation-history-non-series-comment`; класи також у `non-series-production`, `ui` (UI-клас), `regression`. Після зміни тестів запускається `framework`, зокрема `RegressionSuiteCompletenessTest`.

## Дані й cleanup

Кожний метод як ADMIN створює дві незалежні root-локації LOCATION з RELOCATIONS/PRODUCE та FULL_ACCESS без конфігураційних owner-storage IDs або існуючої батьківської локації. На першій створює два власні ресурси, окремі надходження та два несерійні записи; друга є негативним контролем ізоляції. IDs фіксуються відразу після успішного створення. Cleanup завжди намагається видалити власні виробництва й надходження, прибрати власні рядки залишків, деактивувати ресурси та обидві локації з readback; помилки не приховуються. Загальний orphan sweep вимкнений. UI viewport 1920×1080 показує всю колонку «Коментар».

## Джерела контракту

- `tk-ui/src/pages/non-series-production/NonSeriesProductionFormPage.tsx`: payload містить description.
- `tk-ui/src/pages/operation-history/components/OperationHistoryTable.tsx`: клітинка показує `item.comment ?? ''`.
- `tk/src/main/java/org/pm/tk/service/ResourceOperationHistoryService.java`: `apply(NonSeriesProduction)` створює USED без comment у поточному локальному коді. Це гіпотеза причини, результат dev визначається прогоном.
