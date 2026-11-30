package com.erp.utils.helpers;

import java.time.LocalDate;
import java.time.ZoneId;

public final class BusinessCalendar {
    public static final String KYIV_TIMEZONE = "Europe/Kyiv";
    public static final ZoneId KYIV = ZoneId.of(KYIV_TIMEZONE);

    private BusinessCalendar() {}

    public static LocalDate today() {
        return LocalDate.now(KYIV);
    }
}
