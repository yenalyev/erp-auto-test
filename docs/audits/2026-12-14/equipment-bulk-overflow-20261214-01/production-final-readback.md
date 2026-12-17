# Остаточна звірка вимоги, AC-02 та UI-001

```json
{
  "endpoint": "http://tcm.local",
  "projectId": 1,
  "featureDbId": 221,
  "documentationMatches": true,
  "documentationSha256": "3f34b9330b8cb4f4e0d8b6c11feb085db5b0ddddd34550cf0dbcfa41b2fa83b9",
  "acceptanceCriterion": {
    "id": 1182,
    "acId": "AC-02",
    "text": "AC-02. Список. Модалка «Редагування виділеного майна», підзаголовок про N одиниць; підсумок X позицій · N од. Назва обрізається з …, праворуч кількість. До 3 позицій видно всі, понад 3 — перші 3 і «Ще N позицій…». Розгорнутий список до приблизно 196 px, далі прокручується; посилання «Згорнути». Кожне відкриття починається зі згорнутого списку. Для 10 позицій / 11 одиниць і назви 120–130 символів у Chromium 1280×720 рядки, кількості, блок джерел, бейджі та кнопки залишаються всередині горизонтальних меж модалки до й після розгортання, прокрутки та повторного відкриття; горизонтального переповнення немає (уточнення користувача 14.12.2026).",
    "featureDbId": 221,
    "featureId": "REQ-EQU-BULK-EDIT",
    "featureTitle": "CPMA-5854: Масове редагування майна",
    "testIds": [
      "TC-EQU-BULK-UI-001"
    ]
  },
  "testCase": {
    "id": 2759,
    "testId": "TC-EQU-BULK-UI-001",
    "title": "Довга назва: межі модалки, ellipsis і розгортання списку",
    "description": "EquipmentBulkEditUiTest#groupedCountCollapsedListScrollAndReopen; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-01,AC-02",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
    "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
    "expectedResult": "Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану.",
    "tags": "equipment,bulk-edit,CPMA-5854,automated",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-EQU-BULK-UI-001"
    ],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-14T18:17:30",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1182,
    "acId": "AC-02",
    "featureDbId": 221,
    "featureId": "REQ-EQU-BULK-EDIT",
    "featureTitle": "CPMA-5854: Масове редагування майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Chromium 1280×720. Реально вибрати 10 позицій/11 одиниць із повною назвою 126 символів; відкрити, натиснути Ще 7 позицій…, прокрутити, скасувати й відкрити повторно.",
        "expectedText": "Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану."
      },
      {
        "stepOrder": 2,
        "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
        "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
      }
    ],
    "createdAt": "2026-12-11T15:18:47.472207",
    "updatedAt": "2026-12-14T16:23:34.604051"
  }
}
```
