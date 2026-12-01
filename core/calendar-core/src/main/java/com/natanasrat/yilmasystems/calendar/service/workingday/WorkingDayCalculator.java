package com.natanasrat.yilmasystems.calendar.service.workingday;

import com.natanasrat.yilmasystems.calendar.model.factory.CalendarOverrideType;
import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendar;
import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendarOverride;
import com.natanasrat.yilmasystems.calendar.model.holiday.FloatingHolidayDate;
import com.natanasrat.yilmasystems.calendar.model.holiday.calendar.HolidayCalendar;
import com.natanasrat.yilmasystems.calendar.model.holiday.HolidayClass;
import com.natanasrat.yilmasystems.calendar.model.holiday.PublicHoliday;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Objects;

/**
 * Stateless working-day evaluator and business-day arithmetic helper
 * using FactoryCalendar, HolidayCalendar, PublicHoliday, FloatingHolidayDate, and overrides.
 */
public final class WorkingDayCalculator {

    private WorkingDayCalculator() {}

    public static boolean isWorkingDay(
            LocalDate date,
            FactoryCalendar factoryCalendar,
            HolidayCalendar holidayCalendar,
            Collection<PublicHoliday> holidays,
            Collection<FloatingHolidayDate> floatingDates,
            Collection<FactoryCalendarOverride> overrides
    ) {
        Objects.requireNonNull(date, "date cannot be null");
        Objects.requireNonNull(factoryCalendar, "factoryCalendar cannot be null");

        if (!factoryCalendar.coversYear(date.getYear())) {
            throw new IllegalArgumentException(
                    "Date " + date + " is outside factory calendar range "
                            + factoryCalendar.getValidFromYear() + ".." + factoryCalendar.getValidToYear()
            );
        }

        if (overrides != null) {
            boolean hasSpecialWorking = false;
            for (FactoryCalendarOverride ov : overrides) {
                if (ov.factoryCalendarCode().equals(factoryCalendar.getCode()) && ov.appliesTo(date)) {
                    if (ov.type() == CalendarOverrideType.COMPANY_SHUTDOWN) {
                        return false;
                    }
                    if (ov.type() == CalendarOverrideType.SPECIAL_WORKING_DAY) {
                        hasSpecialWorking = true;
                    }
                }
            }
            if (hasSpecialWorking) {
                return true;
            }
        }

        if (!factoryCalendar.getWorkingDays().contains(date.getDayOfWeek())) {
            return false;
        }

        if (holidayCalendar != null
                && holidays != null
                && factoryCalendar.getHolidayCalendarCode().isPresent()
                && factoryCalendar.getHolidayCalendarCode().get().equals(holidayCalendar.getCode())
                && holidayCalendar.coversYear(date.getYear())) {
            for (PublicHoliday holiday : holidays) {
                if (holiday.getHolidayClass() == HolidayClass.FULL_DAY
                        && holidayCalendar.getHolidayCodes().contains(holiday.getCode())) {
                    LocalDate resolved = holiday.resolveDateForYear(date.getYear(), floatingDates).orElse(null);
                    if (date.equals(resolved)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public static LocalDate addWorkingDays(
            LocalDate startDate,
            int workingDaysToAdd,
            FactoryCalendar factoryCalendar,
            HolidayCalendar holidayCalendar,
            Collection<PublicHoliday> holidays,
            Collection<FloatingHolidayDate> floatingDates,
            Collection<FactoryCalendarOverride> overrides
    ) {
        Objects.requireNonNull(startDate, "startDate cannot be null");
        if (workingDaysToAdd == 0) {
            return startDate;
        }
        int step = workingDaysToAdd > 0 ? 1 : -1;
        int remaining = Math.abs(workingDaysToAdd);
        LocalDate cursor = startDate;
        while (remaining > 0) {
            cursor = cursor.plusDays(step);
            if (isWorkingDay(cursor, factoryCalendar, holidayCalendar, holidays, floatingDates, overrides)) {
                remaining--;
            }
        }
        return cursor;
    }
}
