/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.oxiane.oxcafe.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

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