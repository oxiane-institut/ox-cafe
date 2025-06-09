package com.oxiane.oxcafe.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public class DateMapper {

    private static final DateTimeFormatter DATE_FORMATTER_WITH_DASHES = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER_WITH_COLON = DateTimeFormatter.ofPattern("HH:mm");

    @Named("stringToLocalDate")
    public LocalDate stringToLocalDate(String date) {
        return date != null ? LocalDate.parse(date, DATE_FORMATTER_WITH_DASHES) : null;
    }

    @Named("stringToLocalTime")
    public LocalTime stringToLocalTime(String time) {
        return time != null ? LocalTime.parse(time, TIME_FORMATTER_WITH_COLON) : null;
    }

    @Named("localDateToString")
    public String localDateToString(LocalDate date) {
        return date != null ? date.format(DATE_FORMATTER_WITH_DASHES) : null;
    }

    @Named("localTimeToString")
    public String localTimeToString(LocalTime time) {
        return time != null ? time.format(TIME_FORMATTER_WITH_COLON) : null;
    }
}