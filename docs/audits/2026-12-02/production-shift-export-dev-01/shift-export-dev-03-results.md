# TestNG та Allure — shift-export-dev-03

Середовище ERP dev. Висновки ґрунтуються на фактичних статусах TestNG.

- PASSED — 10.
- FAILED — 0.
- SKIPPED — 0.
- Збої конфігурації — 0.

## Кейс і перевірені рядки

- `TC-MFG-XLSX-SHIFT-API-004` — PASS, 10074 мс. `disassembledAnalyticsRepeatsShiftForEveryOutput`.
  Рядки тестової локації — Розібрано — `[[tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17275, tm-mo-f959a297-sheet-_1796223502449_T1, 2, tm-mo-f959a297-A-_1796223502858_T1, 4, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17275, tm-mo-f959a297-sheet-_1796223502449_T1, 2, tm-mo-f959a297-B-_1796223503174_T1, 6, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17276, tm-mo-f959a297-sheet-_1796223502449_T1, 3, tm-mo-f959a297-A-_1796223502858_T1, 6, , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17276, tm-mo-f959a297-sheet-_1796223502449_T1, 3, tm-mo-f959a297-B-_1796223503174_T1, 9, , ]]`.

- `TC-MFG-XLSX-SHIFT-API-002` — PASS, 5675 мс. `disassemblyJournalExportsHistoricalShift`.
  Рядки тестової локації — Розбирання — `[[tm-mo-f959a297-work-loc_1796223500512_T1, 02.12.2026, tm-mo-f959a297-sheet-_1796223502449_T1, Ресурс, 3, tm-mo-f959a297-disassemble, tm-mo-f959a297-dis-blank, , , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02.12.2026, tm-mo-f959a297-sheet-_1796223502449_T1, Ресурс, 2, tm-mo-f959a297-disassemble, tm-mo-f959a297-dis-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4]]`.

- `TC-MFG-XLSX-SHIFT-API-005` — PASS, 27778 мс. `fullAnalyticsExportHasBothShiftAwareSheets`.
  Рядки тестової локації — Вироблено — `[[tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-A-_1796223502858_T1, Ресурс, 6, tm-mo-f959a297-two-outputs, tm-mo-f959a297-A-blank, , , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-B-_1796223503174_T1, Ресурс, 9, tm-mo-f959a297-two-outputs, tm-mo-f959a297-B-blank, , , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-A-_1796223502858_T1, Ресурс, 4, tm-mo-f959a297-two-outputs, tm-mo-f959a297-A-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-B-_1796223503174_T1, Ресурс, 6, tm-mo-f959a297-two-outputs, tm-mo-f959a297-B-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4]]`.
  Рядки тестової локації — Розібрано — `[[tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17275, tm-mo-f959a297-sheet-_1796223502449_T1, 2, tm-mo-f959a297-A-_1796223502858_T1, 4, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17275, tm-mo-f959a297-sheet-_1796223502449_T1, 2, tm-mo-f959a297-B-_1796223503174_T1, 6, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17276, tm-mo-f959a297-sheet-_1796223502449_T1, 3, tm-mo-f959a297-A-_1796223502858_T1, 6, , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, 17276, tm-mo-f959a297-sheet-_1796223502449_T1, 3, tm-mo-f959a297-B-_1796223503174_T1, 9, , ]]`.

- `TC-MFG-XLSX-SHIFT-API-003` — PASS, 5387 мс. `producedAnalyticsRepeatsShiftForEveryOutput`.
  Рядки тестової локації — Вироблено — `[[tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-A-_1796223502858_T1, Ресурс, 6, tm-mo-f959a297-two-outputs, tm-mo-f959a297-A-blank, , , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-B-_1796223503174_T1, Ресурс, 9, tm-mo-f959a297-two-outputs, tm-mo-f959a297-B-blank, , , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-A-_1796223502858_T1, Ресурс, 4, tm-mo-f959a297-two-outputs, tm-mo-f959a297-A-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02-12-2026, tm-mo-f959a297-B-_1796223503174_T1, Ресурс, 6, tm-mo-f959a297-two-outputs, tm-mo-f959a297-B-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4]]`.

- `TC-MFG-XLSX-SHIFT-API-001` — PASS, 5867 мс. `productionJournalExportsHistoricalShift`.
  Рядки тестової локації — Виробництво — `[[tm-mo-f959a297-work-loc_1796223500512_T1, 02.12.2026, tm-mo-f959a297-A-_1796223502858_T1, Ресурс, 4, tm-mo-f959a297-two-outputs, tm-mo-f959a297-A-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02.12.2026, tm-mo-f959a297-B-_1796223503174_T1, Ресурс, 6, tm-mo-f959a297-two-outputs, tm-mo-f959a297-B-shift, Excel tm-mo-f959a297 ⏎ Другий рядок, tm-mo-f959a297-shift-507318, 4], [tm-mo-f959a297-work-loc_1796223500512_T1, 02.12.2026, tm-mo-f959a297-A-_1796223502858_T1, Ресурс, 6, tm-mo-f959a297-two-outputs, tm-mo-f959a297-A-blank, , , ], [tm-mo-f959a297-work-loc_1796223500512_T1, 02.12.2026, tm-mo-f959a297-B-_1796223503174_T1, Ресурс, 9, tm-mo-f959a297-two-outputs, tm-mo-f959a297-B-blank, , , ]]`.

- `TC-MFG-XLSX-SHIFT-UI-004` — PASS, 5898 мс. `disassembledAnalyticsDownloadsSelectedPeriod`.
  [Скриншот](TC-MFG-XLSX-SHIFT-UI-004-1.png)
  Завантажений файл — `Розбір_2026-12-02_2026-12-02.xlsx`.
  Рядки тестової локації — Розібрано — `[[tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17281, tm-mo-a90438b5-sheet-_1796223601061_T1, 2, tm-mo-a90438b5-A-_1796223601574_T1, 4, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17281, tm-mo-a90438b5-sheet-_1796223601061_T1, 2, tm-mo-a90438b5-B-_1796223601937_T1, 6, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17282, tm-mo-a90438b5-sheet-_1796223601061_T1, 3, tm-mo-a90438b5-A-_1796223601574_T1, 6, , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17282, tm-mo-a90438b5-sheet-_1796223601061_T1, 3, tm-mo-a90438b5-B-_1796223601937_T1, 9, , ]]`.

- `TC-MFG-XLSX-SHIFT-UI-002` — PASS, 6850 мс. `disassemblyDownloadMatchesVisibleShift`.
  [Скриншот](TC-MFG-XLSX-SHIFT-UI-002-1.png)
  Завантажений файл — `Розбирання.xlsx`.
  Рядки тестової локації — Розбирання — `[[tm-mo-a90438b5-work-loc_1796223598207_T1, 02.12.2026, tm-mo-a90438b5-sheet-_1796223601061_T1, Ресурс, 3, tm-mo-a90438b5-disassemble, tm-mo-a90438b5-dis-blank, , , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02.12.2026, tm-mo-a90438b5-sheet-_1796223601061_T1, Ресурс, 2, tm-mo-a90438b5-disassemble, tm-mo-a90438b5-dis-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4]]`.

- `TC-MFG-XLSX-SHIFT-UI-005` — PASS, 21796 мс. `fullAnalyticsDownloadContainsBothWorksheets`.
  [Скриншот](TC-MFG-XLSX-SHIFT-UI-005-1.png)
  Завантажений файл — `Експортувати_все_в_один_документ_2026-12-02_2026-12-02.xlsx`.
  Рядки тестової локації — Вироблено — `[[tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-A-_1796223601574_T1, Ресурс, 4, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-A-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-B-_1796223601937_T1, Ресурс, 6, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-B-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-A-_1796223601574_T1, Ресурс, 6, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-A-blank, , , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-B-_1796223601937_T1, Ресурс, 9, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-B-blank, , , ]]`.
  Рядки тестової локації — Розібрано — `[[tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17281, tm-mo-a90438b5-sheet-_1796223601061_T1, 2, tm-mo-a90438b5-A-_1796223601574_T1, 4, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17281, tm-mo-a90438b5-sheet-_1796223601061_T1, 2, tm-mo-a90438b5-B-_1796223601937_T1, 6, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17282, tm-mo-a90438b5-sheet-_1796223601061_T1, 3, tm-mo-a90438b5-A-_1796223601574_T1, 6, , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, 17282, tm-mo-a90438b5-sheet-_1796223601061_T1, 3, tm-mo-a90438b5-B-_1796223601937_T1, 9, , ]]`.

- `TC-MFG-XLSX-SHIFT-UI-003` — PASS, 4396 мс. `producedAnalyticsDownloadsSelectedPeriod`.
  [Скриншот](TC-MFG-XLSX-SHIFT-UI-003-1.png)
  Завантажений файл — `Виробництво_2026-12-02_2026-12-02.xlsx`.
  Рядки тестової локації — Вироблено — `[[tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-A-_1796223601574_T1, Ресурс, 4, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-A-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-B-_1796223601937_T1, Ресурс, 6, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-B-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-A-_1796223601574_T1, Ресурс, 6, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-A-blank, , , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02-12-2026, tm-mo-a90438b5-B-_1796223601937_T1, Ресурс, 9, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-B-blank, , , ]]`.

- `TC-MFG-XLSX-SHIFT-UI-001` — PASS, 4380 мс. `productionDownloadMatchesVisibleShift`.
  [Скриншот](TC-MFG-XLSX-SHIFT-UI-001-1.png)
  Завантажений файл — `Виробництво.xlsx`.
  Рядки тестової локації — Виробництво — `[[tm-mo-a90438b5-work-loc_1796223598207_T1, 02.12.2026, tm-mo-a90438b5-A-_1796223601574_T1, Ресурс, 6, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-A-blank, , , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02.12.2026, tm-mo-a90438b5-B-_1796223601937_T1, Ресурс, 9, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-B-blank, , , ], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02.12.2026, tm-mo-a90438b5-A-_1796223601574_T1, Ресурс, 4, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-A-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4], [tm-mo-a90438b5-work-loc_1796223598207_T1, 02.12.2026, tm-mo-a90438b5-B-_1796223601937_T1, Ресурс, 6, tm-mo-a90438b5-two-outputs, tm-mo-a90438b5-B-shift, Excel tm-mo-a90438b5 ⏎ Другий рядок, tm-mo-a90438b5-shift-605691, 4]]`.

