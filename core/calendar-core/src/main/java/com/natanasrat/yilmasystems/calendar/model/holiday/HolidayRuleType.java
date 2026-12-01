package com.natanasrat.yilmasystems.calendar.model.holiday;

/**
 * Date calculation rule for a PublicHoliday:
 * - FIXED_DATE: Same Gregorian MonthDay every year (e.g. Mar 2 Adwa Victory Day)
 * - FLOATING_DATE: Explicit year-by-year dates in FloatingHolidayDate (e.g. Fasika, Eid al-Fitr, Eid al-Adha)
 * - NTH_WEEKDAY: Nth weekday of a month (e.g. 4th Thursday of November, or -1 for last Monday of May)
 */
public enum HolidayRuleType {
    FIXED_DATE,
    FLOATING_DATE,
    NTH_WEEKDAY
}
