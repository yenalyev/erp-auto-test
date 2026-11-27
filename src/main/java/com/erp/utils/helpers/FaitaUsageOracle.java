package com.erp.utils.helpers;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;

/** Independent in-memory reconstruction from imported raw FAITA events, never analytics views. */
public final class FaitaUsageOracle {
    public record Alias(Long resourceId, BigDecimal multiplier) { }
    public record Part(int ordinal, String name) { }
    public record Contribution(long resourceId, String kind, BigDecimal amount) { }
    public record Mapping(Map<Long,String> ammunitionNames, Map<Long,Alias> ammoById,
                          Map<String,Alias> ammoByPartName, Map<Long,Long> initiators) { }
    private FaitaUsageOracle() { }

    public static LocalDate kyivDate(LocalDateTime utc) {
        return utc.atOffset(ZoneOffset.UTC).atZoneSameInstant(ZoneId.of("Europe/Kyiv")).toLocalDate();
    }

    public static String group(Long storageId, Map<Long,Long> parents, Set<Long> pmRoots, Set<Long> sbsRoots) {
        if (storageId != null && pmRoots.contains(storageId)) return "PM";
        Long parent=storageId==null?null:parents.get(storageId);
        return parent!=null && sbsRoots.contains(parent) ? "SBS" : "OTHER";
    }

    public static List<Part> parts(String name) {
        if (name==null || !name.contains("+")) return List.of();
        List<Part> parts=new ArrayList<>();
        String[] split=name.split("\\+",-1);
        for(int i=0;i<split.length;i++) if(!split[i].trim().isEmpty()) parts.add(new Part(i+1,split[i].trim()));
        return parts;
    }

    public static List<Contribution> contributions(Long ammunitionId, Long initiatorId, BigDecimal quantity, Mapping mapping) {
        List<Contribution> result=new ArrayList<>();
        List<Part> parts=parts(ammunitionId==null?null:mapping.ammunitionNames().get(ammunitionId));
        if(parts.isEmpty()) {
            addAmmo(result,ammunitionId==null?null:mapping.ammoById().get(ammunitionId),quantity);
            addInitiator(result,initiatorId==null?null:mapping.initiators().get(initiatorId),quantity);
        } else {
            for(Part part:parts) {
                addAmmo(result,mapping.ammoByPartName().get(part.name().toLowerCase(Locale.ROOT)),quantity);
                if(part.ordinal()==1) addInitiator(result,initiatorId==null?null:mapping.initiators().get(initiatorId),quantity);
            }
        }
        return result;
    }

    private static void addAmmo(List<Contribution> result, Alias alias, BigDecimal quantity) {
        if(alias!=null && alias.resourceId()!=null && alias.resourceId()>0)
            result.add(new Contribution(alias.resourceId(),"AMMO",quantity.multiply(alias.multiplier())));
    }
    private static void addInitiator(List<Contribution> result, Long resourceId, BigDecimal quantity) {
        if(resourceId!=null && resourceId>0) result.add(new Contribution(resourceId,"INITIATOR",quantity));
    }
}
