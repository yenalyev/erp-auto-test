import com.erp.enums.UserRole;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Cookie;
import java.nio.file.*;
public class Invoice7212Probe {
 public static void main(String[] args) throws Exception {
  System.setProperty("env", "dev");
  try(var provider=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl());
      var context=provider.getBrowser().newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true))) {
   var cookies=provider.getSession(UserRole.ADMIN.getUsername(),UserRole.ADMIN.getPassword());
   String domain=java.net.URI.create(ConfigProvider.getBaseUrl()).getHost();
   context.addCookies(cookies.entrySet().stream().map(e->new Cookie(e.getKey(),e.getValue()).setDomain(domain).setPath("/")).toList());
   var response=context.request().get(ConfigProvider.getBackendUrl()+"/api/v1/relocation-invoices/7212?storageId=15142");
   Files.writeString(Path.of(".tmp/invoice7212-before.json"),response.text());
   System.out.println("INVOICE_GET "+response.status()+" "+response.text());
   if(args.length>0 && args[0].equals("info")) {
    var info=context.request().get(ConfigProvider.getBackendUrl()+"/actuator/info");
    System.out.println("BUILD_INFO "+info.status()+" "+info.text());
    Files.writeString(Path.of(".tmp/invoice7212-build-info.json"),info.text());
    return;
   }
   var page=context.newPage();
   page.navigate("https://dev.cukerochka.sbs/relocation-invoices/7212/edit?storageId=15142");
   page.getByTestId("relocation-invoice-form-generate").waitFor();
   System.out.println("UI_TEXT "+page.locator("body").innerText());
   Files.writeString(Path.of(".tmp/invoice7212-dom.html"),page.content());
   if(args.length>0 && args[0].equals("generate")) {
    page.onResponse(r->{if(r.url().contains("/api/v1/relocation-invoices") && !r.request().method().equals("GET")) {
     try {String details=r.request().method()+" "+r.url()+"\nSTATUS "+r.status()+"\nREQUEST "+r.request().postData()+"\nRESPONSE "+r.text()+"\n";
      System.out.println(details); Files.writeString(Path.of(".tmp/invoice7212-mutations.txt"),details,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
     }catch(Exception e){throw new RuntimeException(e);}
    }});
    page.getByTestId("relocation-invoice-form-generate").click();
    page.waitForTimeout(3000);
    System.out.println("AFTER_UI "+page.locator("body").innerText());
    page.screenshot(new Page.ScreenshotOptions().setPath(Path.of(".tmp/invoice7212-after.png")).setFullPage(true));
    var after=context.request().get(ConfigProvider.getBackendUrl()+"/api/v1/relocation-invoices/7212?storageId=15142");
    Files.writeString(Path.of(".tmp/invoice7212-after.json"),after.text());
    System.out.println("AFTER_GET "+after.status()+" "+after.text());
   }
  }
 }
}
