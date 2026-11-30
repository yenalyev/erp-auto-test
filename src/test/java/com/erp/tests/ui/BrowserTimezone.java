package com.erp.tests.ui;

import com.erp.utils.helpers.BusinessCalendar;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Browser time zone for a UI test class that exercises a specific calendar. */
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface BrowserTimezone {
    String KYIV = BusinessCalendar.KYIV_TIMEZONE;
    String UTC = "UTC";

    String value();
}
