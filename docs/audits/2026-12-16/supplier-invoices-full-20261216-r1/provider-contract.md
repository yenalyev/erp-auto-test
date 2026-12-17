# Несумісне значення provider у тестових даних

Прочитаний Forgejo develop backend 7a98f91b978b2aad1a2c805f1549447981a25f97, frontend edca5f01d3c5f39cca6722cb7b4ddf1ddb938681. FUND відсутній у поточному enum; BGV має UI назву БГВ. Розгорнутий SHA dev невідомий; спостережуваний факт — 400 із полем provider для поточного тестового запиту.

```java
package org.pm.tk.entity;

public enum EquipmentProvider {
    GOVERNMENT,
    MARIKEIT,
    BGV,
    VOLUNTEER,
    ARSENAL
}

```

```typescript
export type EquipmentProvider = 'GOVERNMENT' | 'MARIKEIT' | 'BGV' | 'ARSENAL' | 'VOLUNTEER';
  BGV: 'БГВ',
  const providers = values.filter((v): v is EquipmentProvider => v !== 'NOT_SET');
```

- `src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java:546`: `"serialNumber",serial,"inventoryNumber",d.marker()+"-INV-1","provider","FUND","invoiceLineIndex",0,`
- `src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java:589`: `var card=Map.<String,Object>of("name",d.marker()+" без шаблону","templateAction","KEEP","provider","FUND","kits",List.of(kit()));`
- `src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java:638`: `Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-A","provider","FUND"),`
- `src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java:639`: `Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-B","provider","FUND")),List.of(),null);`
- `src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java:662`: `Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-ONE","provider","FUND"),`
- `src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java:663`: `Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-TWO","provider","FUND")),List.of(),null);`
- `src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java:382`: `d.equipmentReceipt(List.of(Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-seed","provider","FUND")),List.of(),null);`
- `src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java:396`: `var providers=page.locator("[data-testid^='equipment-create-item-'][data-testid$='-provider-fund']");`
- `src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java:494`: `"templateAction","KEEP","provider","FUND","kits",List.of(kit));`

## Фактичний параметр request у Allure API-015

```
{items=[{serialNumber=IP8b273d433c08-ONE, name=IP8b273d433c08 ambiguous model, provider=FUND, categoryId=558}, {serialNumber=IP8b273d433c08-TWO, name=IP8b273d433c08 ambiguous model, provider=FUND, categoryId=558}], kits=[], invoiceNumber=IP8b273d433c08-equipment, storageId=17176, senderStorageId=17177}
```
