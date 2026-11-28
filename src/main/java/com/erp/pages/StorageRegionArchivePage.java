package com.erp.pages;

import com.erp.fixtures.StorageRegionArchiveFixture.Scenario;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import io.qameta.allure.Step;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class StorageRegionArchivePage extends BasePage {
    public StorageRegionArchivePage(Page page) { super(page); }
    public Locator card() { return page.getByTestId("storage-regions-card"); }
    public Locator dialog() { return page.getByTestId("storage-archive-dialog"); }

    @Step("UI: відкрити картку локації {id}")
    public StorageRegionArchivePage open(long id) {
        navigateTo(ConfigProvider.getBaseUrl() + "/storage/" + id, "Картка локації");
        card().waitFor();
        return this;
    }

    @Step("UI: рядок регіону {region}, ролі й посилання")
    public void assertRegion(long region, String mode, String... roles) {
        Locator link = card().getByTestId("storage-regions-row-" + region + "-link");
        assertThat(link).hasCount(1);
        assertThat(link).hasAttribute("href", "/storage-regions/" + region);
        Locator row = link.locator("xpath=ancestor::tr[1]");
        for (String role : roles) assertThat(row).containsText(role);
        assertThat(card().getByTestId("storage-regions-row-" + region + "-access-mode"))
                .hasAttribute("title", mode);
    }

    @Step("UI: лише Одержувач, точна назва регіону {region}")
    public void assertRecipientRegion(long region, String name, String mode) {
        assertRegion(region, mode, "Одержувач");
        Locator link = card().getByTestId("storage-regions-row-" + region + "-link");
        assertThat(link).hasText(name);
        Locator row = link.locator("xpath=ancestor::tr[1]");
        assertThat(row).not().containsText("Учасник");
        assertThat(row).not().containsText("Локація");
    }

    @Step("UI: клік назви регіону {region} відкриває його картку")
    public void openRegion(long region, String name) {
        card().getByTestId("storage-regions-row-" + region + "-link").click();
        String regionPath = "/storage-regions/" + region;
        page.waitForURL(url -> regionPath.equals(URI.create(url).getPath()),
                new Page.WaitForURLOptions().setWaitUntil(WaitUntilState.COMMIT));
        assertThat(page.locator("h1")).containsText(name);
    }

    @Step("UI: відкрити архівування через {entry}")
    public void openArchive(Scenario s, String entry) {
        long id = s.target().getId();
        switch (entry) {
            case "card" -> { open(id); page.getByTestId("storage-view-archive").click(); }
            case "list", "hierarchy" -> {
                navigateTo(ConfigProvider.getBaseUrl() + "/storage?name="
                        + java.net.URLEncoder.encode(s.target().getName(), java.nio.charset.StandardCharsets.UTF_8)
                        + "&view=" + entry, "Список локацій " + entry);
                boolean fromList = entry.equals("list");
                String rowId = (fromList ? "storage-row-" : "storage-hierarchy-") + id;
                Locator menu = page.getByTestId(rowId + "-menu");
                if (fromList) {
                    Locator row = page.getByTestId(rowId);
                    row.waitFor();
                    assertThat(row).containsText(s.target().getName());
                    // Radix handles ArrowDown as an explicit open action on the table row trigger.
                    menu.press("ArrowDown");
                } else {
                    menu.click();
                }
                assertThat(menu).hasAttribute("aria-expanded", "true");
                Locator archive = page.getByTestId(rowId + "-archive");
                assertThat(archive).isVisible();
                archive.click();
            }
            case "fly" -> {
                navigateTo(ConfigProvider.getBaseUrl() + "/fly-points/close/" + id, "Закриття точки");
                page.getByTestId("fly-point-close-confirm-archive").click();
            }
            case "crew" -> {
                navigateTo(ConfigProvider.getBaseUrl() + "/fly-points/close/" + s.parent().getId() + "/crews", "Закриття точки: екіпажі");
                page.getByTestId("fly-point-close-crew-" + id + "-archive").click();
            }
            default -> throw new IllegalArgumentException(entry);
        }
        dialog().waitFor();
        dialog().getByTestId("storage-archive-region-" + s.firstRegion()).waitFor();
    }

    @Step("UI: скасувати архівування")
    public void cancel() {
        page.getByTestId("storage-archive-cancel").click();
        assertThat(dialog()).hasCount(0);
    }

    @Step("UI: підтвердити архівування, scope={scope}")
    public void submit(long id, String scope) {
        page.getByTestId(scope.equals("UNENROLL_ALL") ? "storage-archive-scope-unenroll" : "storage-archive-scope-keep").click();
        var response = page.waitForResponse(r -> r.request().method().equals("DELETE")
                        && r.url().contains("/storages/" + id + "?"),
                () -> page.getByTestId("storage-archive-submit").click());
        assertThat(response.status()).isEqualTo(200);
        assertThat(response.url()).contains("regionUnenrollmentScope=" + scope);
        assertThat(dialog()).hasCount(0);
    }
}
