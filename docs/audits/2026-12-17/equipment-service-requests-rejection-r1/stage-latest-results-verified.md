# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 1837,
      "testId": "TC-EQU-SREQ-API-003",
      "title": "Скасування, відмова з причиною та повторне надсилання",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancelRejectResendAndAcceptPersist",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "CANCELLED не приймається; blank reason відхиляється без змін; REJECTED зберігає причину й особисте Не моє; повторний запит дозволений; ACCEPTED ставить лише позначку й більше не скасовується.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:22:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 795,
      "acId": "AC-06",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Arrange→cancel→replay→reject(reason)→preview→resend→accept; payload decisions {items:[{id,version,decision,reason}]} із GET snapshot. Повторні GET статусів, незмінність контролю, бізнес-полів та особистий Не моє.",
          "expectedText": "CANCELLED не приймається; blank reason відхиляється без змін; REJECTED зберігає причину й особисте Не моє; повторний запит дозволений; ACCEPTED ставить лише позначку й більше не скасовується."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:08:38.551809",
      "updatedAt": "2026-12-17T08:23:42.95342"
    },
    {
      "id": 1851,
      "testId": "TC-EQU-SREQ-UI-006",
      "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Порожня причина блокує збереження disabled кнопкою без обов’язкового пояснювального тексту. Змістовна причина зберігається, статус REJECTED, майно вільне й у особистому Не моє, локація бачить причину; контроль та фізичні поля незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:22:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 795,
      "acId": "AC-06",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Уточнення користувача 17.12.2026: реальний UI Відхилити. Для empty та whitespace причина не дозволяє submit: кнопка disabled, GET request/equipment і контроль незмінні. Текст помилки не перевіряється, бо не потрібен. Ввести змістовну причину: кнопка enabled, натиснути й перевірити REJECTED/reason/особистий Не моє через API та причину у таблиці локації; screenshot і контроль.",
          "expectedText": "Порожня причина блокує збереження disabled кнопкою без обов’язкового пояснювального тексту. Змістовна причина зберігається, статус REJECTED, майно вільне й у особистому Не моє, локація бачить причину; контроль та фізичні поля незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:15:07.300422",
      "updatedAt": "2026-12-17T08:23:43.004533"
    }
  ],
  "readbackVerified": true
}
```
