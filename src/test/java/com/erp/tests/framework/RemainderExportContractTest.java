package com.erp.tests.framework;

import com.erp.utils.assertions.RemainderExportAssertions;
import com.erp.utils.assertions.RemainderExportAssertions.ExpectedRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Local checks that the export oracle catches missing columns and metadata on the wrong stock row. */
public class RemainderExportContractTest {
    private static final List<ExpectedRow> EXPECTED = List.of(
            new ExpectedRow("loc", "same-resource", "Локація", "ПМ без Цукрарня", new BigDecimal("2.25"), "шт", "БЧ"),
            new ExpectedRow("crew", "same-resource", "Екіпаж", "СБС без ПМ", new BigDecimal("3.25"), "шт", "БЧ"));

    @Test
    public void acceptsCorrectRowsWithReorderedColumns() throws Exception {
        RemainderExportAssertions.assertMatches(workbook("valid"), EXPECTED);
    }

    @DataProvider
    public Object[][] corruptions() {
        return new Object[][] {{"missing-header"}, {"duplicate-header"}, {"swapped-kind"},
                {"swapped-affiliation"}, {"duplicate-row"}, {"foreign-row"}, {"missing-row"},
                {"text-amount"}, {"wrong-amount"}};
    }

    @Test(dataProvider = "corruptions")
    public void rejectsCorruptedExport(String corruption) throws Exception {
        byte[] bytes = workbook(corruption);
        assertThatThrownBy(() -> RemainderExportAssertions.assertMatches(bytes, EXPECTED))
                .isInstanceOfAny(AssertionError.class, IllegalArgumentException.class);
    }

    private static byte[] workbook(String corruption) throws Exception {
        try (var book = new XSSFWorkbook(); var output = new ByteArrayOutputStream()) {
            var sheet = book.createSheet("Залишок");
            // New metadata before legacy fields makes index-based assertions fail in the positive control.
            var headers = new ArrayList<>(List.of("Приналежність", "Тип локації"));
            headers.addAll(RemainderExportAssertions.LEGACY_HEADERS);
            if (corruption.equals("missing-header")) headers.set(1, "kind");
            if (corruption.equals("duplicate-header")) headers.add("Тип локації");
            var header = sheet.createRow(0);
            for (int i = 0; i < headers.size(); i++) header.createCell(i).setCellValue(headers.get(i));
            for (int i = 0; i < EXPECTED.size(); i++) {
                if (corruption.equals("missing-row") && i == 1) continue;
                var item = EXPECTED.get(i);
                var row = sheet.createRow(i + 1);
                row.createCell(0).setCellValue(corruption.equals("swapped-affiliation")
                        ? EXPECTED.get(1 - i).affiliation() : item.affiliation());
                row.createCell(1).setCellValue(corruption.equals("swapped-kind")
                        ? EXPECTED.get(1 - i).kind() : item.kind());
                row.createCell(2).setCellValue(item.storage());
                row.createCell(3).setCellValue(item.resource());
                if (corruption.equals("text-amount")) row.createCell(4).setCellValue(item.amount().toPlainString());
                else row.createCell(4).setCellValue(corruption.equals("wrong-amount") ? 999 : item.amount().doubleValue());
                row.createCell(5).setCellValue(item.unit());
                row.createCell(6).setCellValue("");
                row.createCell(7).setCellValue("");
                row.createCell(8).setCellValue(item.category());
            }
            if (corruption.equals("duplicate-row") || corruption.equals("foreign-row")) {
                var row = sheet.createRow(3);
                for (int i = 0; i < 9; i++) row.createCell(i).setCellValue(sheet.getRow(1).getCell(i).toString());
                if (corruption.equals("foreign-row")) row.getCell(2).setCellValue("unexpected-location");
            }
            book.write(output);
            return output.toByteArray();
        }
    }
}
