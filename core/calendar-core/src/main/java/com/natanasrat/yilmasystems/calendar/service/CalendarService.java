package com.natanasrat.yilmasystems.calendar.service;

import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendar;
import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendarCode;
import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendarOverride;
import com.natanasrat.yilmasystems.calendar.model.holiday.FloatingHolidayDate;
import com.natanasrat.yilmasystems.calendar.model.holiday.calendar.HolidayCalendar;
import com.natanasrat.yilmasystems.calendar.model.holiday.calendar.HolidayCalendarCode;
import com.natanasrat.yilmasystems.calendar.model.holiday.PublicHoliday;
import com.natanasrat.yilmasystems.calendar.model.holiday.PublicHolidayCode;
import com.natanasrat.yilmasystems.calendar.port.workingday.WorkingDayPort;
import com.natanasrat.yilmasystems.calendar.service.workingday.WorkingDayCalculator;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class CalendarService implements WorkingDayPort {

    private final Map<PublicHolidayCode, PublicHoliday> holidays = new ConcurrentHashMap<>();
    private final List<FloatingHolidayDate> floatingDates = new CopyOnWriteArrayList<>();
    private final Map<HolidayCalendarCode, HolidayCalendar> holidayCalendars = new ConcurrentHashMap<>();
    private final Map<FactoryCalendarCode, FactoryCalendar> factoryCalendars = new ConcurrentHashMap<>();
    private final List<FactoryCalendarOverride> overrides = new CopyOnWriteArrayList<>();

    public void registerHoliday(PublicHoliday holiday) {
        Objects.requireNonNull(holiday, "holiday cannot be null");
        holidays.put(holiday.getCode(), holiday);
    }

    public void registerFloatingDate(FloatingHolidayDate floatingDate) {
        Objects.requireNonNull(floatingDate, "floatingDate cannot be null");
        floatingDates.add(floatingDate);
    }

    public void registerHolidayCalendar(HolidayCalendar holidayCalendar) {
        Objects.requireNonNull(holidayCalendar, "holidayCalendar cannot be null");
        holidayCalendars.put(holidayCalendar.getCode(), holidayCalendar);
    }

    public void registerFactoryCalendar(FactoryCalendar factoryCalendar) {
        Objects.requireNonNull(factoryCalendar, "factoryCalendar cannot be null");
        factoryCalendars.put(factoryCalendar.getCode(), factoryCalendar);
    }

    public void registerOverride(FactoryCalendarOverride override) {
        Objects.requireNonNull(override, "override cannot be null");
        overrides.add(override);
    }

    @Override
    public boolean isWorkingDay(FactoryCalendarCode factoryCalendarCode, LocalDate date) {
        FactoryCalendar factoryCalendar = resolveFactoryCalendar(factoryCalendarCode);
        HolidayCalendar holidayCalendar = factoryCalendar.getHolidayCalendarCode()
                .map(holidayCalendars::get)
                .orElse(null);
        return WorkingDayCalculator.isWorkingDay(
                date, factoryCalendar, holidayCalendar, holidays.values(), floatingDates, overrides
        );
    }

    @Override
    public LocalDate addWorkingDays(FactoryCalendarCode factoryCalendarCode, LocalDate startDate, int workingDaysToAdd) {
        FactoryCalendar factoryCalendar = resolveFactoryCalendar(factoryCalendarCode);
        HolidayCalendar holidayCalendar = factoryCalendar.getHolidayCalendarCode()
                .map(holidayCalendars::get)
                .orElse(null);
        return WorkingDayCalculator.addWorkingDays(
                startDate, workingDaysToAdd, factoryCalendar, holidayCalendar, holidays.values(), floatingDates, overrides
        );
    }

    private FactoryCalendar resolveFactoryCalendar(FactoryCalendarCode code) {
        Objects.requireNonNull(code, "factoryCalendarCode cannot be null");
        FactoryCalendar calendar = factoryCalendars.get(code);
        if (calendar == null) {
            throw new IllegalStateException("FactoryCalendar not registered: " + code.value());
        }
        return calendar;
    }
}
