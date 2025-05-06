package com.oxiane.oxcafe.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class DateMapperTest {

    private DateMapper dateMapper;

    @BeforeEach
    void setUp() {
        dateMapper = new DateMapper();
    }

    @Test
    void shouldConvertValidStringToLocalDate() {
        String dateStr = "2024-05-02";  // Format yyyy-MM-dd
        LocalDate expectedDate = LocalDate.of(2024, 5, 2);
        assertEquals(expectedDate, dateMapper.stringToLocalDate(dateStr));
    }

    @Test
    void shouldConvertValidStringToLocalTimeWithColonFormat() {
        String timeStr = "09:30";  // Format HH:mm
        LocalTime expectedTime = LocalTime.of(9, 30);
        assertEquals(expectedTime, dateMapper.stringToLocalTime(timeStr));
    }

    @Test
    void shouldConvertLocalDateToString() {
        LocalDate date = LocalDate.of(2024, 5, 2);
        String expectedDateStr = "2024-05-02";
        assertEquals(expectedDateStr, dateMapper.localDateToString(date));
    }

    @Test
    void shouldConvertLocalTimeToString() {
        LocalTime time = LocalTime.of(9, 30);
        String expectedTimeStr = "09:30";
        assertEquals(expectedTimeStr, dateMapper.localTimeToString(time));
    }

    @Test
    void shouldReturnNullForNullDateInput() {
        assertNull(dateMapper.stringToLocalDate(null));
        assertNull(dateMapper.stringToLocalTime(null));
        assertNull(dateMapper.localDateToString(null));
        assertNull(dateMapper.localTimeToString(null));
    }
}