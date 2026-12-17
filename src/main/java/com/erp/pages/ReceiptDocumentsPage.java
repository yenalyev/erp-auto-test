package com.erp.pages;

import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import io.qameta.allure.Step;
import java.util.*;
import java.nio.file.*;

/** Native chooser, DataTransfer, downloads and editor actions on the shared documents control. */
public class ReceiptDocumentsPage extends BasePage {
    private static final String PREFIX="relocation-input-documents";
    public ReceiptDocumentsPage(Page page) { super(page); }
    @Step("Open receipt form") public RelocationCreateInputPage open() {
        page.navigate(ConfigProvider.getBaseUrl()+RelocationCreateInputPage.PATH);
        return new RelocationCreateInputPage(page).waitForLoaded();
    }
    @Step("Open receipt editor {id}") public void edit(long id) {
        // The real journal action passes its saved snapshot in React Router state.
        // A direct URL has no snapshot and cannot load this editor.
        journal();row(id).waitFor();
        String prefix="relocation-row-"+id;
        var edit=row(id).getByTestId(prefix+"-edit");
        if(edit.isVisible()) edit.click();
        else {
            row(id).getByTestId(prefix+"-more").press("Enter");
            page.getByRole(AriaRole.MENUITEM).and(page.getByTestId(prefix+"-edit")).press("Enter");
        }
        page.waitForURL("**/relocation/update-input/"+id+"**");
        page.getByTestId(PREFIX+"-add").waitFor();
    }
    public Locator add() { return page.getByTestId(PREFIX+"-add"); }
    public Locator dropzone() { return page.getByTestId(PREFIX+"-dropzone"); }
    public Locator save() { return page.getByTestId("relocation-input-submit"); }
    public Locator counter() { return page.getByText(java.util.regex.Pattern.compile("^Разом:.*50 МБ$")); }
    public Locator remove(String name) { return page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Прибрати "+name).setExact(true)); }
    public Locator badge(String name) { return dropzone().locator("span[title]").filter(new Locator.FilterOptions().setHasText(name)); }
    public int count() { return dropzone().getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName(java.util.regex.Pattern.compile("^Прибрати "))).count(); }
    @Step("Select documents with native multiple file chooser") public void choose(List<UploadFile> files) {
        var chooser=page.waitForFileChooser(()->add().click());
        if(files.stream().mapToLong(f->f.bytes().length).sum()<=50L*1024*1024) {
            chooser.setFiles(files.stream().map(f->new FilePayload(f.name(),f.mimeType(),f.bytes())).toArray(FilePayload[]::new));return;
        }
        Path dir=null;var paths=new ArrayList<Path>();
        try {
            dir=Files.createTempDirectory("receipt-documents-");
            for(var file:files) { var path=dir.resolve(Path.of(file.name()).getFileName());Files.write(path,file.bytes());paths.add(path); }
            chooser.setFiles(paths.toArray(Path[]::new));
        } catch(java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
        finally { try { for(var p:paths) Files.deleteIfExists(p);if(dir!=null) Files.deleteIfExists(dir); } catch(java.io.IOException e) { throw new java.io.UncheckedIOException(e); } }
    }
    @Step("Drop documents on actual React drop target") public void drop(List<UploadFile> files) {
        var transfer=page.evaluateHandle("""
          files => { const dt=new DataTransfer();
            for(const f of files) dt.items.add(new File([new Uint8Array(f.size)],f.name,{type:f.type}));
            return dt; }
          """,files.stream().map(f->Map.of("name",f.name(),"type",f.mimeType(),"size",f.bytes().length)).toList());
        try { dropzone().dispatchEvent("drop",Map.of("dataTransfer",transfer)); } finally { transfer.dispose(); }
    }
    public void journal() { new ReceivedJournalPage(page).open(1920); }
    public Locator row(long id) { return page.getByTestId("relocation-row-"+id); }
    public Locator button(long id) { return page.getByTestId("relocation-row-"+id+"-files"); }
    public Locator dialog(long id) { return page.getByTestId("relocation-row-"+id+"-files-dialog"); }
    public Locator download(long id,long file) { return page.getByTestId("relocation-row-"+id+"-files-dialog-file-"+file+"-download"); }
    public Locator openFile(long id,long file) { return page.getByTestId("relocation-row-"+id+"-files-dialog-file-"+file+"-open"); }
    public Locator zip(long id) { return page.getByTestId("relocation-row-"+id+"-files-dialog-zip"); }
}
