import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery is limited to exact IDs recorded by this receipt amount execution. */
public class VerifyReceiptAmountCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var manifest = new ObjectMapper().readTree(Files.readString(Path.of(args[0])));
        String marker = manifest.get("marker").asText();
        assertThat(marker).startsWith("receipt-");
        assertThat(manifest.get("locationIds").size()).isEqualTo(5);
        List<String> rows = new ArrayList<>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var resources = new ResourceFixture(context, api);
            // Verify all ownership before changing anything.
            for (var id : manifest.get("locationIds"))
                assertThat(storages.getById(UserRole.ADMIN, id.asLong()).getName()).startsWith(marker);
            for (var id : manifest.get("resourceIds"))
                assertThat(resources.getById(UserRole.ADMIN, id.asLong()).getName()).startsWith(marker);
            var journal = new RelocationFixture(context, api);
            var query = RelocationJournalQuery.builder().storageId(manifest.get("recipientId").asLong())
                    .productId(manifest.get("resourceIds").get(0).asLong())
                    .perspective(RelocationJournalQuery.Perspective.RECEIVED).pageSize(100).build();
            assertThat(journal.getJournalTotalElements(query, UserRole.ADMIN))
                    .as("All twelve UI receipts were removed by original tracked cleanup").isZero();
            rows.add("- Повторний GET журналу: 12 UI-отримань видалено; записів продукту на recipient=0.");
            List<Long> ids = new ArrayList<>();
            for (var id : manifest.get("locationIds")) ids.add(id.asLong());
            Collections.reverse(ids); // children before parent
            for (Long id : ids) {
                inventory.clearStock(id);
                for (var resource : manifest.get("resourceIds"))
                    assertThat(inventory.getResourceStock(id, resource.asLong(), UserRole.ADMIN)).isZero();
                if (Boolean.TRUE.equals(storages.getById(UserRole.ADMIN,id).getActive()))
                    assertThat(storages.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN,id).getActive()).isFalse();
                rows.add("- Локація " + id + ": GET active=false; обидва власні залишки=0.");
            }
            for (var id : manifest.get("resourceIds")) {
                if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN,id.asLong()).getActive()))
                    assertThat(resources.deactivate(UserRole.ADMIN,id.asLong()).statusCode()).isBetween(200,299);
                assertThat(resources.getById(UserRole.ADMIN,id.asLong()).getActive()).isFalse();
                rows.add("- Ресурс " + id.asLong() + ": повторний GET active=false.");
            }
        }
        Files.writeString(Path.of(args[1]), "# Відновлення та перевірка cleanup\n\nERP dev. "
                + "ID з attachment Owned receipt data; перед змінами всі назви звірено з маркером " + marker
                + ".\n\n" + String.join("\n",rows) + "\n\nCleanup підтверджено.\n");
    }
}
