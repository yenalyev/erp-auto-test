import com.erp.enums.UserRole;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import java.nio.file.*;
import java.util.*;

/** Read-only browser diagnosis of the deployed journal; location ID is supplied by the caller. */
public class RelocationResponsiveProbe {
    public static void main(String[] args) throws Exception {
        System.setProperty("env","dev");
        try(var provider=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var role=UserRole.ADMIN;
            var cookies=provider.getSession(role.getUsername(),role.getPassword());
            try(var context=provider.getBrowser().newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true))) {
                var domain=java.net.URI.create(ConfigProvider.getBaseUrl()).getHost();
                context.addCookies(cookies.entrySet().stream().map(e->new Cookie(e.getKey(),e.getValue()).setDomain(domain).setPath("/")).toList());
                String id=Long.valueOf(args[0]).toString();
                context.addInitScript("localStorage.setItem('selectedStorageId','"+id+"');localStorage.setItem('selectedStorageId:"+role.getUsername()+"','"+id+"');");
                var page=context.newPage(); page.setViewportSize(1536,1000); page.setDefaultTimeout(10000);
                page.onRequest(r->{ if(java.net.URI.create(r.url()).getPath().endsWith("/api/v1/relocations")) System.out.println("JOURNAL "+r.url()); });
                page.navigate(ConfigProvider.getBaseUrl()+"/relocations");
                page.getByRole(AriaRole.TAB,new Page.GetByRoleOptions().setName("В дорозі")).waitFor();
                page.waitForLoadState(LoadState.NETWORKIDLE);
                var panel=page.getByRole(AriaRole.TABPANEL);
                if(args.length>3) {
                    for(int width:new int[]{1920,1536,1280,1024,768,375}) {
                        page.setViewportSize(width,1000);
                        panel.getByText(args[3],new Locator.GetByTextOptions().setExact(true)).waitFor();
                        Files.writeString(Path.of(args[2]+"-"+width+"-panel.html"),panel.evaluate("e=>e.outerHTML").toString());
                        page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Path.of(args[2]+"-"+width+".png")));
                        if(width==1024) {
                            var expand=panel.locator("button[data-testid$='-expand']").first();
                            expand.click();
                            Files.writeString(Path.of(args[2]+"-details.html"),panel.evaluate("e=>e.outerHTML").toString());
                            expand.click();
                        }
                    }
                    page.setViewportSize(1920,1000);
                    page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Колонки").setExact(true)).click();
                    Files.writeString(Path.of(args[2]+"-columns.html"),page.getByRole(AriaRole.MENU).evaluate("e=>e.outerHTML").toString());
                    return;
                }
                Files.writeString(Path.of(args[2]+"-panel.html"),panel.evaluate("e=>e.outerHTML").toString());
                var field=page.locator("label").filter(new Locator.FilterOptions().setHasText(java.util.regex.Pattern.compile("^Кому\\s*$"))).locator("..");
                field.locator("button").first().click();
                var popover=page.locator("[data-radix-popper-content-wrapper] [data-state='open']").last();
                popover.locator("input").fill(args[1]);
                Files.writeString(Path.of(args[2]+"-picker.html"),popover.evaluate("e=>e.outerHTML").toString());
                var option=popover.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName(args[1]).setExact(true));
                System.out.println("OPTION count="+option.count());
                System.out.println("OPTION html="+option.evaluate("e=>e.outerHTML"));
                option.click();
                page.waitForTimeout(1000);
                System.out.println("AFTER field="+field.innerText());
                page.keyboard().press("Escape");
                Files.writeString(Path.of(args[2]+"-selected.html"),panel.evaluate("e=>e.outerHTML").toString());
                page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Path.of(args[2]+".png")));
            }
        }
    }
}
