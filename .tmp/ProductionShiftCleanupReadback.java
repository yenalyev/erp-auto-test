import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.AuthService;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;

class ProductionShiftCleanupReadback {
    public static void main(String[] arguments) {
        var endpoint = ConfigProvider.getBackendUrl();
        if (!endpoint.equals("https://dev.cukerochka.sbs/server")) {
            throw new IllegalStateException("Unexpected ERP endpoint: " + endpoint);
        }
        var provider = new PlaywrightSessionProvider(endpoint);
        var auth = new AuthService(endpoint);
        auth.setPlaywrightSessionProvider(provider);
        try {
            var api = new ApiExecutor(new SessionClient(), auth);
            for (String storageId : arguments) {
                var response = api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, storageId);
                var active = response.jsonPath().getBoolean("active");
                System.out.printf("READBACK storageId=%s status=%d active=%s%n", storageId, response.statusCode(), active);
                if (response.statusCode() != 200 || active) {
                    throw new AssertionError("Storage archive verification failed: " + storageId);
                }
            }
        } finally {
            provider.close();
        }
    }
}
