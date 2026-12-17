# Ретест вимоги до порожньої причини

ERP dev. AC-06 → TC-EQU-SREQ-UI-006 → rejectionRequiresReasonAndLocationShowsIt: реальні empty/whitespace disabled без вимоги тексту; readback NEW/equipment/control незмінний; valid reason enabled, REJECTED/reason, особисте Не моє та причина у таблиці локації. Близька регресія API-003 → cancelRejectResendAndAcceptPersist: backend не приймає порожню причину, валідні незалежні рішення зберігаються.

Підтримуваний suite equipment-service-requests, group equipment-service-rejection-contract; після Java зміни — framework/RegressionSuiteCompletenessTest. 34 активні кейси збережені; решта 32 не ретестуються. Старий UI-006/r2 зберігається як історичний FAIL за попередньою вимогою. Нові визначення й фактичний прогін синхронізуються в обох TCM.

Власні динамічні локації/служби/майно, cleanup скасовує NEW, видаляє requests/receipts/equipment, архівує моделі/локації з GET. Незворотних переміщень немає. Нова перевірка не додає конкурентних інваріантів; race create/claim уже покриті попередніми API-007/013.
