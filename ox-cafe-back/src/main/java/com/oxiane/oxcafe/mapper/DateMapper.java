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