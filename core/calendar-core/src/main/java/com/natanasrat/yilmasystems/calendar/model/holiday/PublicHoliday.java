package com.natanasrat.yilmasystems.calendar.model.holiday;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.MonthDay;
import java.time.temporal.TemporalAdjusters;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

/**
 * Core Public Holiday definition.
 * Localized names live in i18n.PublicHolidayText.
 */
public final class PublicHoliday {

    private final PublicHolidayCode code;
    private final HolidayRuleType ruleType;
    private final HolidayClass holidayClass;
    private final MonthDay fixedMonthDay;
    private final Month nthMonth;
    private final DayOfWeek nthDayOfWeek;
    private final Integer nthWeek;

    private PublicHoliday(
            PublicHolidayCode code,
            HolidayRuleType ruleType,
            HolidayClass holidayClass,
            MonthDay fixedMonthDay,
            Month nthMonth,
            DayOfWeek nthDayOfWeek,
            Integer nthWeek
    ) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.ruleType = Objects.requireNonNull(ruleType, "ruleType cannot be null");
        this.holidayClass = Objects.requireNonNull(holidayClass, "holidayClass cannot be null");
        this.fixedMonthDay = fixedMonthDay;
        this.nthMonth = nthMonth;
        this.nthDayOfWeek = nthDayOfWeek;
        this.nthWeek = nthWeek;
    }

    public static PublicHoliday fixed(PublicHolidayCode code, HolidayClass holidayClass, MonthDay monthDay) {
        Objects.requireNonNull(monthDay, "monthDay cannot be null for FIXED_DATE");
        return new PublicHoliday(code, HolidayRuleType.FIXED_DATE, holidayClass, monthDay, null, null, null);
    }

    public static PublicHoliday floating(PublicHolidayCode code, HolidayClass holidayClass) {
        return new PublicHoliday(code, HolidayRuleType.FLOATING_DATE, holidayClass, null, null, null, null);
    }

    public static PublicHoliday nthWeekday(
            PublicHolidayCode code,
            HolidayClass holidayClass,
            Month month,
            DayOfWeek dayOfWeek,
            int nthWeek
    ) {
        Objects.requireNonNull(month, "month cannot be null for NTH_WEEKDAY");
        Objects.requireNonNull(dayOfWeek, "dayOfWeek cannot be null for NTH_WEEKDAY");
        if (nthWeek == 0 || nthWeek < -1 || nthWeek > 5) {
            throw new IllegalArgumentException("nthWeek must be 1..5 or -1 (last): " + nthWeek);
        }
        return new PublicHoliday(code, HolidayRuleType.NTH_WEEKDAY, holidayClass, null, month, dayOfWeek, nthWeek);
    }

    public PublicHolidayCode getCode() { return code; }
    public HolidayRuleType getRuleType() { return ruleType; }
    public HolidayClass getHolidayClass() { return holidayClass; }
    public Optional<MonthDay> getFixedMonthDay() { return Optional.ofNullable(fixedMonthDay); }
    public Optional<Month> getNthMonth() { return Optional.ofNullable(nthMonth); }
    public Optional<DayOfWeek> getNthDayOfWeek() { return Optional.ofNullable(nthDayOfWeek); }
    public Optional<Integer> getNthWeek() { return Optional.ofNullable(nthWeek); }

    public Optional<LocalDate> resolveDateForYear(int year, Collection<FloatingHolidayDate> floatingDates) {
        return switch (ruleType) {
            case FIXED_DATE -> Optional.of(fixedMonthDay.atYear(year));
            case NTH_WEEKDAY -> Optional.of(
                    LocalDate.of(year, nthMonth, 1)
                            .with(TemporalAdjusters.dayOfWeekInMonth(nthWeek, nthDayOfWeek))
            );
            case FLOATING_DATE -> floatingDates == null
                    ? Optional.empty()
                    : floatingDates.stream()
                    .filter(f -> f.holidayCode().equals(code) && f.year() == year)
                    .map(FloatingHolidayDate::date)
                    .findFirst();
        };
    }

    @Override
    public String toString() {
        return "PublicHoliday[code=" + code.value() + ", rule=" + ruleType + ", class=" + holidayClass + "]";
    }
}
