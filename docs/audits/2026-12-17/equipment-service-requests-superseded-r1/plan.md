# Повтор перевірки уточненого контракту 17.12.2026

ERP dev; одна група equipment-service-contract-retest у підтримуваному equipment-service-requests suite.

| AC | TC → метод | Очікування до запуску |
|---|---|---|
| AC-07/14 | API-014 → otherServiceClaimSupersedesRequestWithTakingServiceReason | SUPERSEDED + точна причина з динамічною назвою B, stale replay без змін; сусідній NEW/контроль. |
| AC-10 | UI-007 → markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel | Реальні UI навігація/пошук: Видано для ISSUED, GET фізичних полів незмінний. |
| AC-14 | API-005 → stalePreviewAndDecisionCannotPartiallyPersist | Близька регресія stale preview/decision, без часткового запису. |
| AC-05/07/08 | API-008 → claimAcceptsRequestAndHideCannotBypassRejectionReason | Claim власного запиту ACCEPTED, hide не обходить причину, контроль. |

34 активні кейси залишаються; відкладений API-002 не відновлюється. Точні бізнес-очікування змінено лише за явним уточненням користувача. Незмінні історичні FAIL API-014/UI-007 позначають попередній контракт, а не поточний дефект статусу/напису. Новий FAIL через відсутню reason, якщо він буде, є окремою конкретною невідповідністю.

Дані fixture створюються динамічно з власним маркером; cleanup скасовує NEW, видаляє receipts/одиниці, архівує моделі/локації, перевіряє GET. Незворотних transfer у цьому scope немає. Race інваріанти create/claim покриті попередніми API-007/013; тут перевіряються sequential replay та ізоляція. Після Java змін — framework/RegressionSuiteCompletenessTest. Новий прогін, документація й результати синхронізуються в обох TCM.
