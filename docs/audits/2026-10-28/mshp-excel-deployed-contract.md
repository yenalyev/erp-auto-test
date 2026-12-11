# Підтверджений контракт dev

28.10.2026, `https://dev.cukerochka.sbs`. Read-only читання JS bundle та UI-завантаження XLSX із пошуком унікального відсутнього маркера; сторонні записи не експортувалися.

- Кнопка `data-testid=low-value-write-off-export`, підпис «Експорт в Excel».
- `GET /server/api/v1/storages/inventory/low-value-resources/export`; HTTP 200.
- Query: `parentStorageId`, `storageIds`, `categoryIds`, `resourceName`, `fromDate`, `toDate`; page/size не передаються.
- Одна вкладка «Списання МШП».
- Колонки: Дата, Локація, Ресурс, Кількість, Од. вимір, Створив, Коментар.
- Порожня вибірка повертає валідний XLSX лише з заголовками.
- Фактичні UI-написи порожньої таблиці та пагінації: «Немає записів», «Наступна».
