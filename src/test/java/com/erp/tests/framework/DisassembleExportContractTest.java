package com.erp.tests.framework;

import com.erp.models.response.DisassembleItemResponse;
import com.erp.models.response.SimpleEntityResponse;
import com.erp.utils.assertions.DisassembleExportAssertions;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Checks the oracle rejects stale, foreign, duplicated and numerically incorrect export data. */
public class DisassembleExportContractTest {
    private final DisassembleItemResponse expected = DisassembleItemResponse.builder()
            .date(LocalDate.of(2026, 11, 23)).amount(2.5).notes("Коментар")
            .itemForDisassemble(SimpleEntityResponse.builder().name("Ресурс").build())
            .storage(SimpleEntityResponse.builder().name("Тестова локація").build()).build();

    private byte[] workbook(String mutation) throws Exception {
        try (var workbook = new XSSFWorkbook(); var bytes = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Розбирання");
            var header = sheet.createRow(0);
            var titles = List.of("Дата", "Локація", "Продукт", "Категорія продукту", "Об'єм", "Примітки");
            for (int i = 0; i < titles.size(); i++) header.createCell(i).setCellValue(titles.get(i));
            int count = mutation.equals("empty") ? 0 : mutation.equals("duplicate") ? 2 : 1;
            for (int i = 1; i <= count; i++) {
                var row = sheet.createRow(i);
                row.createCell(0).setCellValue(mutation.equals("date") ? "22.11.2026" : "23.11.2026");
                row.createCell(1).setCellValue(mutation.equals("location") ? "Чужа локація" : "Тестова локація");
                row.createCell(2).setCellValue(mutation.equals("resource") ? "Чужий ресурс" : "Ресурс");
                row.createCell(3).setCellValue(mutation.equals("category") ? "Інша категорія" : "Категорія");
                if (mutation.equals("text amount")) row.createCell(4).setCellValue("2.5");
                else row.createCell(4).setCellValue(mutation.equals("amount") ? 4.0 : 2.5);
                row.createCell(5).setCellValue(mutation.equals("notes") ? "Змінений коментар" : "Коментар");
            }
            if (mutation.equals("missing header")) header.removeCell(header.getCell(5));
            if (mutation.equals("optional columns")) {
                header.createCell(6).setCellValue("Тех. карта");
                header.createCell(7).setCellValue("Партія");
                sheet.getRow(1).createCell(6).setCellValue("Додаткові дані");
                sheet.getRow(1).createCell(7).setCellValue("Тестова партія");
            }
            workbook.write(bytes);
            return bytes.toByteArray();
        }
    }

    @Test
    public void acceptsAgreedSixColumnsWithoutBatchOrTechMap() throws Exception {
        DisassembleExportAssertions.assertRecords(workbook("valid"), List.of(expected), "Категорія");
    }

    @Test
    public void acceptsOptionalColumnsAlongsideRequiredBusinessData() throws Exception {
        DisassembleExportAssertions.assertRecords(workbook("optional columns"), List.of(expected), "Категорія");
    }

    @DataProvider
    public Object[][] corruptExports() {
        return new Object[][] {{"empty"}, {"duplicate"}, {"date"}, {"location"}, {"resource"},
                {"category"}, {"amount"}, {"text amount"}, {"notes"}, {"missing header"}};
    }

    @Test(dataProvider = "corruptExports")
    public void rejectsCorruptOrUnfilteredExport(String mutation) throws Exception {
        byte[] bytes = workbook(mutation);
        assertThatThrownBy(() -> DisassembleExportAssertions.assertRecords(bytes, List.of(expected), "Категорія"))
                .isInstanceOf(AssertionError.class);
    }
}
