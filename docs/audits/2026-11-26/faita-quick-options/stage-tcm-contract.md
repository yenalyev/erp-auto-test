# Повторне читання вимоги та кейсів TCM

```json
{
  "endpoint": "http://localhost:18100",
  "id": 157,
  "criterion": {
    "id": 1053,
    "acId": "AC-02",
    "text": "форма співставлення пропонує «Невідомий ресурс з ЖБД», «Невідоме БЧ з ЖБД» і «Невідомий ініціатор з ЖБД». Натискання опції одразу підставляє відповідний ресурс у поле «Ресурс». Збереження потребує окремої дії.",
    "featureDbId": 157,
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
      "id": 2505,
      "testId": "TC-FMAP-UI-026",
      "description": "FaitaMappingQuickOptionsUiTest#selectUnknownResource. Створення й редагування у вкладках «Амуніція» та «Ініціатори».",
      "acId": "AC-02",
      "uiAutomationIds": [
        "TC-FMAP-UI-026"
      ],
      "automation": true
    },
    {
      "id": 2506,
      "testId": "TC-FMAP-UI-027",
      "description": "FaitaMappingQuickOptionsUiTest#selectUnknownWarhead. Створення й редагування у вкладках «Амуніція» та «Ініціатори».",
      "acId": "AC-02",
      "uiAutomationIds": [
        "TC-FMAP-UI-027"
      ],
      "automation": true
    },
    {
      "id": 2507,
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
