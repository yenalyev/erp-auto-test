package com.erp.fixtures;

import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.LocalFixtureEnvironment;
import com.erp.utils.helpers.DatabaseHelper;
import com.erp.utils.helpers.FaitaUsageOracle;
import com.erp.utils.helpers.FaitaUsageOracle.*;
import io.qameta.allure.Step;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import java.time.*;
import java.util.*;

/** Read-only primary source oracle. Does not insert events, alter mappings, import or refresh views. */
public class PlanFaitaSourceFixture implements AutoCloseable {
    public record UsageKey(LocalDate date, Long storageId, long resourceId, String kind) { }
    public record DailyKey(LocalDate date, Long storageId, long resourceId, String group) { }
    public record ResourceInfo(long categoryId, String unit) { }
    public record ResourceLabel(String name, String category) { }
    public record Snapshot(String from, String to, String capturedAt, String readOnly, String sourceSignature,
                           long rawEvents, long compositeEvents, long nonUnitMultiplierEvents, long kyivShiftedEvents,
                           long nullQuantities, Set<Long> pmRoots, Set<Long> sbsRoots,
                           Map<Long,ResourceInfo> resources, Map<UsageKey,BigDecimal> primaryMapped,
                           Map<UsageKey,BigDecimal> ammoView, Map<DailyKey,BigDecimal> primaryDaily,
                           Map<DailyKey,BigDecimal> dailyView, List<Map<String,Object>> examples,
                           Map<Long,ResourceLabel> labels) { }
    private final DatabaseHelper helper;
    private final Connection connection;

    public PlanFaitaSourceFixture() {
        boolean devDatabase = "dev".equals(System.getProperty("env"))
                && "https://dev.cukerochka.sbs".equals(ConfigProvider.getBaseUrl())
                && ConfigProvider.getDbUrl().contains("candyshop-db.dev.cukerochka.sbs");
        if (!devDatabase && !LocalFixtureEnvironment.isIsolatedLocal()) {
            throw new IllegalStateException("Primary FAITA audit requires the ERP dev database or its isolated local copy");
        }
        helper=new DatabaseHelper(); connection=helper.getConnection();
    }

    @Step("Прочитати первинні FAITA-події й матеріалізовані шари в READ ONLY snapshot: {from} — {to}")
    public Snapshot capture(LocalDate from, LocalDate to) throws Exception {
        connection.setReadOnly(true); connection.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ); connection.setAutoCommit(false);
        try {
            String readOnly, capturedAt;
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT current_setting('transaction_read_only'),now()::text")) {
                rs.next();readOnly=rs.getString(1);capturedAt=rs.getString(2);
                if(!"on".equals(readOnly)) throw new IllegalStateException("Primary source connection must be READ ONLY");
            }
            var pm=roots("ПМ 414");var sbs=roots("СБС без ПМ 414");
            Map<Long,Long> parents=new HashMap<>();
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT id,parent_id FROM public.storage")) { while(rs.next()) parents.put(rs.getLong(1),nullableLong(rs,2)); }
            Map<String,Long> storageAliases=new HashMap<>();
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT faita_name,storage_id FROM faita.storage_alias")) { while(rs.next()) storageAliases.put(rs.getString(1),nonzero(nullableLong(rs,2))); }
            Map<Long,String> ammunitionNames=new HashMap<>();
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT ammunition_id,ammunition_name FROM faita.ammunition")) { while(rs.next()) ammunitionNames.put(rs.getLong(1),rs.getString(2)); }
            Map<Long,Alias> byId=new HashMap<>(); Map<String,Alias> byPart=new HashMap<>();
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT name,resource_id,ammunition_id,multiplier,match_by_name FROM faita.resource_alias_with_ammo")) {
                while(rs.next()) {
                    Alias a=new Alias(nonzero(nullableLong(rs,2)),rs.getBigDecimal(4));Long id=nullableLong(rs,3);
                    if(id!=null) byId.put(id,a);
                    if(rs.getBoolean(5)) byPart.put(rs.getString(1).trim().toLowerCase(Locale.ROOT),a);
                }
            }
            Map<Long,Long> initiators=new HashMap<>();
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT initiator_id,resource_id FROM faita.resource_alias_with_initiators")) { while(rs.next()) { Long id=nullableLong(rs,1);if(id!=null) initiators.put(id,nonzero(nullableLong(rs,2))); } }
            Map<Long,ResourceInfo> resources=new LinkedHashMap<>();
            Map<Long,ResourceLabel> labels=new LinkedHashMap<>();
            try(var s=connection.createStatement();var rs=s.executeQuery("SELECT r.id,r.category_id,u.name,r.name,c.name FROM public.resource r LEFT JOIN public.measurement_unit u ON u.id=r.unit_id LEFT JOIN public.resource_category c ON c.id=r.category_id ORDER BY r.id")) {
                while(rs.next()) {
                    resources.put(rs.getLong(1),new ResourceInfo(rs.getLong(2),rs.getString(3)));
                    labels.put(rs.getLong(1),new ResourceLabel(rs.getString(4),rs.getString(5)));
                }
            }
            Mapping mapping=new Mapping(ammunitionNames,byId,byPart,initiators);
            Map<UsageKey,BigDecimal> primaryMapped=new LinkedHashMap<>(); Map<DailyKey,BigDecimal> primaryDaily=new LinkedHashMap<>();
            List<Map<String,Object>> examples=new ArrayList<>();Set<String> exampleKinds=new HashSet<>();
            MessageDigest rawDigest=MessageDigest.getInstance("SHA-256");
            long events=0,composites=0,multiplied=0,shifted=0,nullQuantities=0;
            try(var s=connection.prepareStatement("SELECT event_id,event_date_time,ammo_id,initiator_id,ammo_qty,unit_name FROM faita.ammo_agg_v3 WHERE event_date_time>=? AND event_date_time<? ORDER BY event_id")) {
                s.setObject(1,utcStart(from));s.setObject(2,utcStart(to.plusDays(1)));s.setFetchSize(2000);s.setQueryTimeout(120);
                try(var rs=s.executeQuery()) {
                    while(rs.next()) {
                        events++; long id=rs.getLong(1);LocalDateTime utc=rs.getObject(2,LocalDateTime.class);
                        Long ammo=nullableLong(rs,3),initiator=nullableLong(rs,4);BigDecimal quantity=rs.getBigDecimal(5);String unit=rs.getString(6);
                        if(quantity==null) {quantity=BigDecimal.ZERO;nullQuantities++;}
                        LocalDate date=FaitaUsageOracle.kyivDate(utc); if(!date.equals(utc.toLocalDate())) shifted++;
                        boolean composite=!FaitaUsageOracle.parts(ammunitionNames.get(ammo)).isEmpty();
                        if(composite) composites++;
                        Long storage=storageAliases.get(unit);String group=FaitaUsageOracle.group(storage,parents,pm,sbs);
                        rawDigest.update((id+"|"+utc+"|"+ammo+"|"+initiator+"|"+quantity+"|"+unit+"\n").getBytes(StandardCharsets.UTF_8));
                        boolean multiplier=false;
                        for(var contribution:FaitaUsageOracle.contributions(ammo,initiator,quantity,mapping)) {
                            var key=new UsageKey(date,storage,contribution.resourceId(),contribution.kind());
                            primaryMapped.merge(key,contribution.amount(),BigDecimal::add);
                            if(resources.containsKey(contribution.resourceId())) primaryDaily.merge(new DailyKey(date,storage,contribution.resourceId(),group),contribution.amount(),BigDecimal::add);
                            if(contribution.kind().equals("AMMO") && contribution.amount().compareTo(quantity)!=0) multiplier=true;
                            String exampleKey=group+"/"+contribution.kind()+"/"+(!date.equals(utc.toLocalDate()))+"/"+composite+"/"+(contribution.amount().compareTo(quantity)!=0);
                            if(exampleKinds.add(exampleKey)) {
                                Map<String,Object> example=new LinkedHashMap<>();example.put("eventId",id);example.put("utc",utc.toString());example.put("kyivDate",date.toString());
                                example.put("storageId",storage);example.put("group",group);example.put("kind",contribution.kind());example.put("resourceId",contribution.resourceId());example.put("rawQuantity",quantity);example.put("mappedAmount",contribution.amount());example.put("composite",composite);examples.add(example);
                            }
                        }
                        if(multiplier) multiplied++;
                    }
                }
            }
            Map<UsageKey,BigDecimal> ammoView=new LinkedHashMap<>();
            for(String kind:List.of("AMMO","INITIATOR")) {
                String resource=kind.equals("AMMO")?"resource_id":"initiator_resource_id";
                String amount=kind.equals("AMMO")?"resource_amount":"ammo_qty";
                try(var s=connection.prepareStatement("SELECT event_date,storage_id,"+resource+",sum("+amount+") FROM faita.vw_ammo_usage WHERE event_date>=? AND event_date<=? AND "+resource+" IS NOT NULL GROUP BY event_date,storage_id,"+resource)) {
                    s.setObject(1,from);s.setObject(2,to);s.setQueryTimeout(120);
                    try(var rs=s.executeQuery()) {while(rs.next()) ammoView.put(new UsageKey(rs.getObject(1,LocalDate.class),nullableLong(rs,2),rs.getLong(3),kind),zero(rs.getBigDecimal(4)));}
                }
            }
            Map<DailyKey,BigDecimal> dailyView=new LinkedHashMap<>();
            try(var s=connection.prepareStatement("SELECT date,storageid,resourceid,unitgroup,sum(amount) FROM analytics.vw_faita_by_day WHERE date>=? AND date<=? GROUP BY date,storageid,resourceid,unitgroup")) {
                s.setObject(1,from);s.setObject(2,to);s.setQueryTimeout(120);
                try(var rs=s.executeQuery()) {while(rs.next()) dailyView.put(new DailyKey(rs.getObject(1,LocalDate.class),nullableLong(rs,2),rs.getLong(3),rs.getString(4)),zero(rs.getBigDecimal(5)));}
            }
            // Include independently mapped/grouped values in the signature to detect mapping/filter edits.
            primaryDaily.entrySet().stream().sorted(Comparator.comparing(e->e.getKey().toString())).forEach(e->rawDigest.update((e.getKey()+"="+e.getValue().stripTrailingZeros()+"\n").getBytes(StandardCharsets.UTF_8)));
            primaryDaily.keySet().stream().map(DailyKey::resourceId).distinct().sorted().forEach(id->rawDigest.update((id+"="+resources.get(id)+"\n").getBytes(StandardCharsets.UTF_8)));
            return new Snapshot(from.toString(),to.toString(),capturedAt,readOnly,HexFormat.of().formatHex(rawDigest.digest()),events,composites,multiplied,shifted,nullQuantities,pm,sbs,resources,primaryMapped,ammoView,primaryDaily,dailyView,examples,labels);
        } finally { connection.rollback(); }
    }

    private Set<Long> roots(String name) throws SQLException {
        Set<Long> result=new LinkedHashSet<>();
        try(var s=connection.prepareStatement("SELECT include_ids FROM public.business_unit_filter WHERE name=?")) {
            s.setString(1,name);try(var rs=s.executeQuery()) { if(!rs.next()) throw new IllegalStateException("Missing business-unit filter "+name);
                for(String part:rs.getString(1).split(",")) if(part.trim().matches("[0-9]+")) result.add(Long.valueOf(part.trim())); }
        }
        if(result.isEmpty()) throw new IllegalStateException("Missing numeric roots for "+name);
        return result;
    }
    private static LocalDateTime utcStart(LocalDate date) {return date.atStartOfDay(ZoneId.of("Europe/Kyiv")).withZoneSameInstant(ZoneOffset.UTC).toLocalDateTime();}
    private static Long nullableLong(ResultSet rs,int index) throws SQLException {long v=rs.getLong(index);return rs.wasNull()?null:v;}
    private static Long nonzero(Long v) {return v==null||v==0?null:v;}
    private static BigDecimal zero(BigDecimal v) {return v==null?BigDecimal.ZERO:v;}
    @Override public void close() {helper.closeConnection();}
}
