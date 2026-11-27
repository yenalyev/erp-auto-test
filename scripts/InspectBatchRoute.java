import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import java.nio.file.*;
import java.util.*;

/** Read-only deployed route probe; does not create ERP records. */
public class InspectBatchRoute {
    public static void main(String[] args) throws Exception {
        if (!"dev".equals(System.getProperty("env"))) throw new IllegalStateException("dev only");
        try (var provider = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(provider);
            var cookies = auth.getSessionForUser(ConfigProvider.getAdminUsername(), ConfigProvider.getAdminPassword());
            try (var context = provider.getBrowser().newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true))) {
                String domain = java.net.URI.create(ConfigProvider.getBaseUrl()).getHost();
                for (var entry : cookies.entrySet()) context.addCookies(List.of(new Cookie(entry.getKey(), entry.getValue()).setDomain(domain).setPath("/")));
                Page page = context.newPage();
                page.navigate(ConfigProvider.getBaseUrl() + "/batch-inspector");
                page.waitForCondition(() -> page.getByLabel("Номер партії",new Page.GetByLabelOptions().setExact(true)).count()>0
                        || page.url().endsWith("/production"),new Page.WaitForConditionOptions().setTimeout(15000));
                page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Path.of(args[0])));
                String result = "URL="+page.url()+"\nBatch input count="+page.getByLabel("Номер партії",new Page.GetByLabelOptions().setExact(true)).count();
                Files.writeString(Path.of(args[1]),"# Inspector route under ADMIN\n\n```text\n"+result+"\n```\n");
                System.out.println(result);
            }
        }
    }
}
