package com.erp.tests.framework;

import com.erp.utils.helpers.FaitaUsageOracle;
import com.erp.utils.helpers.FaitaUsageOracle.*;
import org.testng.annotations.Test;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

public class FaitaUsageOracleTest {
    @Test public void pmTakesPriorityOverItsSbsParent() {
        assertThat(FaitaUsageOracle.group(100L,Map.of(100L,200L),Set.of(100L),Set.of(200L))).isEqualTo("PM");
    }
    @Test public void sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside() {
        var parents=Map.of(300L,200L,301L,300L);
        assertThat(FaitaUsageOracle.group(300L,parents,Set.of(100L),Set.of(200L))).isEqualTo("SBS");
        assertThat(FaitaUsageOracle.group(301L,parents,Set.of(100L),Set.of(200L))).isEqualTo("OTHER");
        assertThat(FaitaUsageOracle.group(null,parents,Set.of(100L),Set.of(200L))).isEqualTo("OTHER");
    }
    @Test public void compositeUsesEachPartMultiplierAndOneInitiator() {
        var mapping=new Mapping(Map.of(1L," A + B "),Map.of(1L,new Alias(99L,BigDecimal.TEN)),
                Map.of("a",new Alias(10L,new BigDecimal("1.5")),"b",new Alias(11L,new BigDecimal("0.25"))),Map.of(2L,12L));
        assertThat(FaitaUsageOracle.contributions(1L,2L,new BigDecimal("3"),mapping)).containsExactly(
                new Contribution(10L,"AMMO",new BigDecimal("4.5")),new Contribution(12L,"INITIATOR",new BigDecimal("3")),new Contribution(11L,"AMMO",new BigDecimal("0.75")));
    }
    @Test public void simpleUsesIdMappingAndIgnoresNameOnlyAliases() {
        var mapping=new Mapping(Map.of(1L,"A"),Map.of(1L,new Alias(10L,new BigDecimal("2.5"))),Map.of("a",new Alias(99L,BigDecimal.TEN)),Map.of());
        assertThat(FaitaUsageOracle.contributions(1L,null,new BigDecimal("2"),mapping)).containsExactly(new Contribution(10L,"AMMO",new BigDecimal("5.0")));
        assertThat(FaitaUsageOracle.contributions(null,null,BigDecimal.ONE,mapping)).isEmpty();
    }
    @Test public void zeroAndNullResourceMappingsDoNotCreatePhantomUsage() {
        var mapping=new Mapping(Map.of(),Map.of(1L,new Alias(0L,BigDecimal.ONE),2L,new Alias(null,BigDecimal.ONE)),Map.of(),Map.of(3L,0L));
        assertThat(FaitaUsageOracle.contributions(1L,3L,BigDecimal.ONE,mapping)).isEmpty();
        assertThat(FaitaUsageOracle.contributions(2L,null,BigDecimal.ONE,mapping)).isEmpty();
    }
    @Test public void utcBoundaryUsesKyivCalendarDateInSummerAndWinter() {
        assertThat(FaitaUsageOracle.kyivDate(LocalDateTime.parse("2026-08-31T21:30:00"))).isEqualTo(LocalDate.parse("2026-09-01"));
        assertThat(FaitaUsageOracle.kyivDate(LocalDateTime.parse("2026-09-30T21:30:00"))).isEqualTo(LocalDate.parse("2026-10-01"));
        assertThat(FaitaUsageOracle.kyivDate(LocalDateTime.parse("2026-12-31T22:30:00"))).isEqualTo(LocalDate.parse("2027-01-01"));
    }
}
