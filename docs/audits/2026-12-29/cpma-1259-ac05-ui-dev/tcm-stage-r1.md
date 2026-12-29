# Перевірка TCM · stage

```json
{
  "endpoint": "http://localhost:18100",
  "feature": "REQ-SUPPLIER-INVOICE-FLOW",
  "documentationVerified": true,
  "criterion": {
    "id": 706,
    "acId": "AC-05",
    "text": "Комплект є обладнанням. Рядок накладної прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. У формі приймання без шаблону можна прийняти одну з двох погоджених складових і зберегти другу як очікувану. Накладна залишається відкритою до доукомплектування. З інтерфейсу можна пізніше прийняти другу складову до того самого комплекту. Якщо решту умов закриття виконано, накладна закривається. Після повторного відкриття видно актуальний склад і статус накладної.",
    "featureDbId": 149,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "featureTitle": "Improvement — документообіг накладних",
    "testIds": [
      "TC-SIF-API-011",
      "TC-SIF-API-012",
      "TC-SIF-API-031",
      "TC-SIF-UI-008",
      "TC-SIF-UI-021"
    ]
  },
  "runId": 519,
  "environment": "dev",
  "cases": [
    {
      "id": 1652,
      "testId": "TC-SIF-UI-008",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#kitCompositionPopupReturnsAndLatePartClosesInvoice",
      "executionStatus": "PASS",
      "automation": true,
      "acId": "AC-05"
    },
    {
      "id": 3141,
      "testId": "TC-SIF-UI-021",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#receivePlainKitAndCompleteInvoiceThroughUi",
      "executionStatus": "PASS",
      "automation": true,
      "acId": "AC-05"
    }
  ]
}
```
