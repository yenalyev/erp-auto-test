# Доказ витоку в змішаному експорті

Джерело: збережений XLSX `mixed-diagnostic/allure/53a18093-124c-40f9-9b78-46b59067380e-attachment.xlsx`.

Запит: `GET /server/api/v1/export-analytics/disassemble?storageIds=7527&storageIds=7528&product=<власний input>`.

Ізольований читач має `disassembly.read` на 7527; effective permission на 7528 false.
Лише 7528 → 403. Змішаний запит → 200 та три рядки замість двох дозволених.

Колонки: Дата, Локація, Продукт, Категорія продукту, Об'єм, Тех. карта, Партія, Примітки.

- dis-xlsx-main--loc_1795511702551_T3: ресурс `dis-xlsx-a866afaa-input-_1795511703393_T3`, обсяг **2.5**.
- dis-xlsx-main--loc_1795511702551_T3: ресурс `dis-xlsx-a866afaa-input-_1795511703393_T3`, обсяг **4.0**.
- dis-xlsx-other--loc_1795511702972_T3: ресурс `dis-xlsx-a866afaa-input-_1795511703393_T3`, обсяг **7.0**.

Третій рядок із контрольної чужої локації 7528 (7 одиниць) не повинен бути розкритий.
