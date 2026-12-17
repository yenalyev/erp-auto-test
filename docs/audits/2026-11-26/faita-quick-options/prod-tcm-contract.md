# Повторне читання вимоги та кейсів TCM

```json
{
  "endpoint": "http://tcm.local",
  "id": 160,
  "criterion": {
    "id": 1079,
    "acId": "AC-02",
    "text": "форма співставлення пропонує «Невідомий ресурс з ЖБД», «Невідоме БЧ з ЖБД» і «Невідомий ініціатор з ЖБД». Натискання опції одразу підставляє відповідний ресурс у поле «Ресурс». Збереження потребує окремої дії.",
    "featureDbId": 160,
    "featureId": "REQ-FAITA-MAP",
    "featureTitle": "Словник мапінгу Файта — Цукерка для витрат",
    "testIds": [
      "TC-FMAP-UI-026",
      "TC-FMAP-UI-027",
      "TC-FMAP-UI-028"
    ]
  },
  "cases": [
    {
      "id": 2572,
      "testId": "TC-FMAP-UI-026",
      "description": "FaitaMappingQuickOptionsUiTest#selectUnknownResource. Створення й редагування у вкладках «Амуніція» та «Ініціатори».",
      "acId": "AC-02",
      "uiAutomationIds": [
        "TC-FMAP-UI-026"
      ],
      "automation": true
    },
    {
      "id": 2573,
      "testId": "TC-FMAP-UI-027",
      "description": "FaitaMappingQuickOptionsUiTest#selectUnknownWarhead. Створення й редагування у вкладках «Амуніція» та «Ініціатори».",
      "acId": "AC-02",
      "uiAutomationIds": [
        "TC-FMAP-UI-027"
      ],
      "automation": true
    },
    {
      "id": 2574,
      "testId": "TC-FMAP-UI-028",
      "description": "FaitaMappingQuickOptionsUiTest#selectUnknownInitiator. Створення й редагування у вкладках «Амуніція» та «Ініціатори».",
      "acId": "AC-02",
      "uiAutomationIds": [
        "TC-FMAP-UI-028"
      ],
      "automation": true
    }
  ]
}
```
