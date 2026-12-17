# Classification evidence

```json
{
  "parentFeatureId": "REQ-EQU-SREQ",
  "groups": [
    {
      "id": "IMP-EQU-SREQ-LIFECYCLE",
      "title": "Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно",
      "document": "docs/IMP-EQU-SREQ-LIFECYCLE.md",
      "description": "Об’єднаний імпрув трьох підтверджених розбіжностей: списання редактором, доставка потрібних сповіщень та причина SUPERSEDED. Вихідні REQ/AC/TC, автоматизація і фактичні FAIL збережені.",
      "directCases": [
        "TC-EQU-SREQ-API-010",
        "TC-EQU-SREQ-API-009",
        "TC-EQU-SREQ-API-015",
        "TC-EQU-SREQ-API-016",
        "TC-EQU-SREQ-API-018",
        "TC-EQU-SREQ-UI-014",
        "TC-EQU-SREQ-API-014"
      ],
      "regressionCases": [
        "TC-EQU-SREQ-API-017",
        "TC-EQU-SREQ-API-020"
      ]
    },
    {
      "id": "IMP-EQU-SREQ-REMOTE-CATEGORY",
      "title": "Імпрув: UI-категоризація майна служби незалежно від фізичної локації",
      "document": "docs/IMP-EQU-SREQ-REMOTE-CATEGORY.md",
      "description": "Окремий імпрув UI-категоризації віддаленого позначеного майна з правами на службу без update фізичної локації. UI-016 FAIL та суміжний UI-015 PASS збережені у власному scope.",
      "directCases": [
        "TC-EQU-SREQ-UI-016"
      ],
      "regressionCases": [
        "TC-EQU-SREQ-UI-015"
      ]
    }
  ],
  "classificationOnly": true,
  "casePrimaryLinksPreserved": true
}
```
