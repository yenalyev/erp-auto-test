package com.erp.tests.functional.analytics;

import com.erp.utils.assertions.RemainderExportAssertions;
import com.erp.utils.helpers.DatabaseHelper;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.Step;
import org.testng.SkipException;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Historical rows predate the test suite. Resolve their keys at runtime, without modifying the ledger. */
public final class StockBackfill {
    public static final LocalDate DAY = LocalDate.of(2026, 11, 1);
    public static final BigDecimal REFERENCE_AMOUNT = BigDecimal.valueOf(11886);

    public record Key(String storage, String resource) {}
    public record Item(long storageId, long resourceId, Key key, BigDecimal current, BigDecimal movement,
                       BigDecimal original, BigDecimal delta) {
        public BigDecimal expected() { return current.subtract(movement); }
        public boolean wasCorrect() { return original.add(delta).compareTo(expected()) == 0; }
        public String ids() { return storageId + "/" + resourceId; }
    }

    private StockBackfill() {}

    private static Connection connection(DatabaseHelper db) throws SQLException {
        if (db == null) throw new SkipException("Потрібні історичні дані й -Duse.database=true");
        return db.getValidatedConnection();
    }

    @Step("Відновити вибірку V257 та підсумувати рух від опівночі за Києвом")
    static List<Item> candidates(DatabaseHelper db) throws Exception {
        List<Item> items = new ArrayList<>();
        try (var stream = StockBackfill.class.getResourceAsStream("/sql/stock-backfill-november.sql");
             var statement = connection(db).prepareStatement(new String(
                     Objects.requireNonNull(stream).readAllBytes(), StandardCharsets.UTF_8));
             var rs = statement.executeQuery()) {
            while (rs.next()) {
                items.add(new Item(rs.getLong(1), rs.getLong(2),
                        new Key(rs.getString(3).strip(), rs.getString(4).strip()), rs.getBigDecimal(5),
                        rs.getBigDecimal(6), rs.getBigDecimal(7), rs.getBigDecimal(8)));
            }
        }
        if (items.isEmpty()) throw new SkipException("Відсутня історична вибірка V257 за " + DAY);
        assertThat(items).extracting(Item::key).doesNotHaveDuplicates();
        return items;
    }

    public static Item reference(DatabaseHelper db) throws Exception {
        var found = candidates(db).stream()
                .filter(i -> i.key().equals(new Key("ПМ Алькатрас", "Саморіз 2х7мм"))).toList();
        if (found.isEmpty()) throw new SkipException("Немає контрольної пари V257");
        assertThat(found).hasSize(1);
        return found.getFirst();
    }

    @Step("Прочитати назви контрагентів, перевірити відсутність неоднозначних назв")
    public static Set<String> externalNames(DatabaseHelper db) throws SQLException {
        Set<String> names = new HashSet<>();
        try (var stmt = connection(db).prepareStatement("""
                select trim(name), bool_or(relation <> 'EXTERNAL') from storage
                group by trim(name) having bool_or(relation = 'EXTERNAL')
                """); var rows = stmt.executeQuery()) {
            while (rows.next()) {
                assertThat(rows.getBoolean(2)).as("Назва EXTERNAL однозначна у XLSX").isFalse();
                names.add(rows.getString(1));
            }
        }
        assertThat(names).isNotEmpty();
        return names;
    }

    @Step("Прочитати числові залишки з кожного рядка XLSX")
    public static Map<Key, List<BigDecimal>> workbook(byte[] bytes) {
        var rows = RemainderExportAssertions.rows(bytes);
        var values = XlsxWorkbookReader.numericColumnValues(bytes, "Залишок", "Кількість");
        assertThat(values).hasSize(rows.size() - 1).isNotEmpty();
        int storage = rows.getFirst().indexOf("Склад");
        int resource = rows.getFirst().indexOf("Назва");
        Map<Key, List<BigDecimal>> result = new HashMap<>();
        for (int i = 1; i < rows.size(); i++) {
            var row = rows.get(i);
            var key = new Key(row.get(storage), row.get(resource));
            result.computeIfAbsent(key, ignored -> new ArrayList<>()).add(values.get(i - 1));
        }
        return result;
    }
}
