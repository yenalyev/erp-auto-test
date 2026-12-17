package com.erp.pages;

import com.erp.api.clients.SessionClient.UploadFile;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import java.util.List;

/** User actions on the defect document block and journal attachment dialog. */
public class DefectAttachmentsPage extends BasePage {
    private static final String PREFIX = "defect-form-attachments";
    public DefectAttachmentsPage(Page page) { super(page); }
    public Locator addButton() { return page.getByTestId(PREFIX + "-add"); }
    public Locator input() { return page.getByTestId(PREFIX + "-input"); }
    public Locator dropzone() { return page.getByTestId(PREFIX + "-dropzone"); }
    public Locator remove(String name) {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати " + name).setExact(true));
    }
    public void choose(List<UploadFile> files) {
        FileChooser chooser = page.waitForFileChooser(() -> addButton().click());
        if (files.stream().mapToLong(f -> f.bytes().length).sum() <= 50L * 1024 * 1024) {
            chooser.setFiles(files.stream().map(f -> new FilePayload(f.name(), f.mimeType(), f.bytes()))
                    .toArray(FilePayload[]::new));
            return;
        }
        // Playwright caps in-memory chooser buffers at 50 MB; disk paths exercise the real UI beyond it.
        java.nio.file.Path directory = null;
        var paths = new java.util.ArrayList<java.nio.file.Path>();
        try {
            directory = java.nio.file.Files.createTempDirectory("defect-attachment-upload-");
            for (var file : files) {
                var path = directory.resolve(java.nio.file.Path.of(file.name()).getFileName());
                java.nio.file.Files.write(path, file.bytes()); paths.add(path);
            }
            chooser.setFiles(paths.toArray(java.nio.file.Path[]::new));
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        } finally {
            try {
                for (var path : paths) java.nio.file.Files.deleteIfExists(path);
                if (directory != null) java.nio.file.Files.deleteIfExists(directory);
            } catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
        }
    }
    public void drop(List<UploadFile> files) {
        // Native File/DataTransfer payload delivered to the actual React drop target.
        var transfer = page.evaluateHandle("""
            files => { const dt = new DataTransfer();
              for (const f of files) dt.items.add(new File([new Uint8Array(f.size)], f.name, {type:f.type}));
              return dt; }
            """, files.stream().map(f -> java.util.Map.of("name", f.name(), "type", f.mimeType(), "size", f.bytes().length)).toList());
        try { dropzone().dispatchEvent("drop", java.util.Map.of("dataTransfer", transfer)); }
        finally { transfer.dispose(); }
    }
    public int badgeCount() { return dropzone().getByRole(AriaRole.BUTTON,
            new Locator.GetByRoleOptions().setName(java.util.regex.Pattern.compile("Прибрати .*"))).count(); }
    public Locator badge(String name) { return dropzone().locator("span[title]")
            .filter(new Locator.FilterOptions().setHas(page.getByText(name, new Page.GetByTextOptions().setExact(true)))); }
    public Locator rowButton(long id) { return page.getByTestId("defect-row-" + id + "-attachments"); }
    public Locator dialog() { return page.getByRole(AriaRole.DIALOG); }
    public String text() { return page.locator("body").innerText(); }
    public Locator save() { return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
            .setName(java.util.regex.Pattern.compile("^Зберегти(?: зміни)?$"))); }
    public Download download(Runnable action) { return page.waitForDownload(new Page.WaitForDownloadOptions().setTimeout(10000), action); }
}
