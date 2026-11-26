import com.erp.api.clients.*;
import com.erp.fixtures.LowValueWriteOffFixture;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;

/** Recover only exact manifests extracted from this invocation's redacted successful responses. */
public class RecoverMshpFormArtifacts {
    public static void main(String[] args) throws Exception {
        List<String> recovered = new ArrayList<>();
        try (var provider = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(provider);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (String path : args) {
                System.setProperty("mshp.recovery", path);
                new LowValueWriteOffFixture(new GlobalTestContext(), api).recoverPreviousRun();
                recovered.add(Path.of(path).getFileName().toString());
            }
        } finally { System.clearProperty("mshp.recovery"); }
        System.out.println("Recovered exact own manifests: " + recovered);
    }
}
