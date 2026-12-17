# Контекст виконання

```json
{
  "run": "personal-provider-20261217-dev-r2",
  "command": "powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_equipment_provider_dev.ps1 -RunId personal-provider-20261217-dev-r2 -Suite equipment-provider",
  "runtimeEndpoints": [
    "12:56:19.605 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs",
    "12:56:19.606 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server",
    "12:56:19.712 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server"
  ],
  "flags": {
    "suite.artifact.sweep": false,
    "use.database": false,
    "ssh.enabled": false,
    "tcm.enabled": false,
    "google.sheets.enabled": false,
    "framework.browser.channel": "chrome"
  },
  "sourceSha256": {
    "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java": "1d4ac57cd16201b1ed622dda5238e93092ee0997cf8e12d3ebb6c14953bc331f",
    "src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java": "f34584c604ffedac92de05dc79afb58d31f8fe40bb8665a3bc7e50dd8b6de886",
    "src/main/java/com/erp/fixtures/PersonalProviderFixture.java": "b743b64555ec2d7fbcd6f4c56aec3222c2a87d4ba2990ecc70513f1b4337bdf6",
    "src/main/java/com/erp/fixtures/KitReceiptFixture.java": "335ac8c7d888fcdd8c58fe9c81ed64446a72b2bb74a392e528e28629ecfb890a",
    "src/main/java/com/erp/fixtures/SupplierInvoiceFlowFixture.java": "99021f0906567ba71e12905899241326edeb1a784aa35ffaf40e1c7a8fd3fedd",
    "src/main/java/com/erp/fixtures/InvoiceImportFixture.java": "405d3c48c29089ac0453f22c8677823f16ebdc988fd774da90ed9134cb36d636",
    "src/test/resources/suites/equipment-provider.xml": "ab0e1afd7a02a3ff03bff78d18a4acb31088537f1a0ac32f555b83c32297d1da",
    "scripts/run_equipment_provider_dev.ps1": "cb7c7129984b791cd56399216722ae429489154f4384a4c0d70cdc3c8f342d80"
  },
  "changesThisInvocation": "Existing tests reused; requirement and audit updated. SUT not edited."
}
```
