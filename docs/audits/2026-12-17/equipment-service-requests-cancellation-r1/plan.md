# Ретест прийнятої вимоги скасованого запиту

ERP dev. AC-05 → UI-005 → cancelledRequestShowsCancelledStatusAndNoDecisions: реальні badge/confirmation, GET CANCELLED і canDecide/canCancel=false, видимий Скасовано, прийняття/відхилення приховані або disabled, без очікування пояснення. Повторний GET запиту, фізичні поля та контроль незмінні. API-003 → cancelRejectResendAndAcceptPersist — близька регресія cancel/replay/незалежних рішень.

Підтримуваний suite equipment-service-requests, group equipment-service-cancellation-contract. Після Java зміни — framework/RegressionSuiteCompletenessTest. 34 активні кейси лишаються; решта 32 не ретестуються. Старий UI-005/r5 позначається історичним контрактом зі збереженням FAIL/часу/помилки. Нові визначення та фактичний прогін синхронізуються в обох TCM.

Динамічні fixture-локації/служби/майно, cleanup скасовує власні NEW, видаляє requests/receipts/equipment, архівує моделі/локації з GET. Незворотних переміщень немає. Перевіряється sequential cancel/replay, нових race-інваріантів зміна не додає.
