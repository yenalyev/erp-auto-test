# Перевірка TCM · production

```json
{
  "endpoint": "http://tcm.local",
  "feature": "REQ-SUPPLIER-INVOICE-FLOW",
  "documentationVerified": true,
  "criterion": {
    "id": 1165,
    "acId": "AC-05",
    "text": "Комплект є обладнанням. Рядок накладної прив’язується до конкретного прийнятого комплекту. Закриття звіряє фактичний склад із зафіксованою під час приймання версією шаблону або погодженим складом без шаблону. Без шаблону дозволено прийняти одну з двох погоджених складових і зберегти другу як очікувану. Накладна залишається відкритою до доукомплектування. Другу складову можна пізніше прийняти до того самого комплекту. Якщо решту умов закриття виконано, накладна закривається.",
    "featureDbId": 219,
    "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
    "featureTitle": "Improvement — документообіг накладних",
    "testIds": [
      "TC-SIF-API-011",
      "TC-SIF-API-012",
      "TC-SIF-API-031",
      "TC-SIF-UI-008"
    ]
  },
  "runId": 839,
  "environment": "dev",
  "cases": [
    {
      "id": 3138,
      "testId": "TC-SIF-API-031",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentLatePartsPreserveAgreedKit",
      "executionStatus": "PASS",
      "automation": true,
      "acId": "AC-05"
    },
    {
      "id": 2716,
      "testId": "TC-SIF-API-011",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#kitUsesReceivedTemplateVersionAndClosesAfterLatePart",
      "executionStatus": "PASS",
      "automation": true,
      "acId": "AC-05"
    },
    {
      "id": 2717,
      "testId": "TC-SIF-API-012",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart",
      "executionStatus": "PASS",
      "automation": true,
      "acId": "AC-05"
    },
    {
      "id": 2724,
      "testId": "TC-SIF-UI-008",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#kitCompositionPopupReturnsAndLatePartClosesInvoice",
      "executionStatus": "PASS",
      "automation": true,
      "acId": "AC-05"
    }
  ]
}
```
