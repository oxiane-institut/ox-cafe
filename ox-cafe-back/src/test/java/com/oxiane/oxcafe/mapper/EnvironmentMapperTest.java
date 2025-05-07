package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.model.Environment;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class EnvironmentMapperTest {

    private final EnvironmentMapper environmentMapper = Mappers.getMapper(EnvironmentMapper.class);
    private final DateMapper dateMapper = new DateMapper();

    @Test
    void shouldConvertValidEnvironmentDTOToEnvironment() {
        EnvironmentDTO dto = getEnvironmentDTO();

        Environment environment = environmentMapper.toEntity(dto);

        assertNotNull(environment);
        assertEquals("frederic.lanic@outlook.fr", environment.getRequesterEmail());
        assertEquals("John Doe", environment.getTrainerName());
        assertEquals("trainer@outlook.fr", environment.getTrainerEmail());
        assertEquals("password123", environment.getPassword());
        assertEquals(LocalDate.of(2024, 5, 2), environment.getStartDate());
        assertEquals(LocalTime.of(9, 30), environment.getStartTime());
        assertEquals(1, environment.getDuration());
        assertEquals("days", environment.getDurationUnit());
        assertEquals("java-8", environment.getType());
        assertEquals("VVD_20250502_0930", environment.getName());
        assertEquals(3, environment.getTrainees().size());
        assertTrue(environment.getTrainees().contains("trainee1@example.com"));
        assertTrue(environment.getTrainees().contains("trainee2@example.com"));
        assertTrue(environment.getTrainees().contains("trainee3@example.com"));
    }

    @NotNull
    private static EnvironmentDTO getEnvironmentDTO() {
        EnvironmentDTO dto = new EnvironmentDTO();
        dto.setRequesterEmail("frederic.lanic@outlook.fr");
        dto.setTrainerName("John Doe");
        dto.setTrainerEmail("trainer@outlook.fr");
        dto.setPassword("password123");
        dto.setStartdate("20240502");
        dto.setStarttime("0930");
        dto.setDuration(1);
        dto.setDurationUnit("days");
        dto.setType("java-8");
        dto.setName("VVD_20250502_0930");
        dto.setTrainees(Arrays.asList("trainee1@example.com", "trainee2@example.com", "trainee3@example.com"));
        return dto;
    }

    @Test
    void shouldConvertValidStringToLocalDate() {
        String dateStr = "2024-05-02";
        LocalDate expectedDate = LocalDate.of(2024, 5, 2);
        assertEquals(expectedDate, dateMapper.stringToLocalDate(dateStr));
    }

    @Test
    void shouldConvertValidStringToLocalTime() {
        String timeStr = "09:30";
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
}