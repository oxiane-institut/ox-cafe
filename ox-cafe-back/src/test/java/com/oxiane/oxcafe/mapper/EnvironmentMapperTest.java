package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.model.Environment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class EnvironmentMapperTest {

    @Autowired
    private EnvironmentMapper environmentMapper;

    @Test
    void shouldMapDtoToEntityCorrectly() {
        // GIVEN
        EnvironmentDTO dto = new EnvironmentDTO();
        dto.setRequesterEmail("requester@example.com");
        dto.setTrainerName("John Doe");
        dto.setTrainerEmail("trainer@example.com");
        dto.setPassword("securepassword");
        dto.setStartdate("2025-05-07");
        dto.setStarttime("14:30");
        dto.setDuration(90);
        dto.setDurationUnit("minutes");
        dto.setType("formation");
        dto.setName("training-session-name");
        dto.setTrainees(List.of("trainee1@example.com", "trainee2@example.com"));

        // WHEN
        Environment entity = environmentMapper.toEntity(dto);

        // THEN
        assertThat(entity).isNotNull();
        assertThat(entity.getRequesterEmail()).isEqualTo("requester@example.com");
        assertThat(entity.getTrainerName()).isEqualTo("John Doe");
        assertThat(entity.getTrainerEmail()).isEqualTo("trainer@example.com");
        assertThat(entity.getPassword()).isEqualTo("securepassword");
        assertThat(entity.getStartDate()).isEqualTo(LocalDate.of(2025, 5, 7));
        assertThat(entity.getStartTime()).isEqualTo(LocalTime.of(14, 30));
        assertThat(entity.getDuration()).isEqualTo(90);
        assertThat(entity.getDurationUnit()).isEqualTo("minutes");
        assertThat(entity.getType()).isEqualTo("formation");
        assertThat(entity.getName()).startsWith("training-session-name".substring(0, Math.min(30, "training-session-name".length())));
        assertThat(entity.getTrainees()).containsExactly("trainee1@example.com", "trainee2@example.com");
    }

    @Test
    void shouldMapEntityToDtoCorrectly() {
        // GIVEN
        Environment entity = new Environment();
        entity.setRequesterEmail("requester@example.com");
        entity.setTrainerName("John Doe");
        entity.setTrainerEmail("trainer@example.com");
        entity.setPassword("securepassword");
        entity.setStartDate(LocalDate.of(2025, 5, 7));
        entity.setStartTime(LocalTime.of(14, 30));
        entity.setDuration(90);
        entity.setDurationUnit("minutes");
        entity.setType("formation");
        entity.setName("training-session-name");
        entity.setTrainees(List.of("trainee1@example.com", "trainee2@example.com"));

        // WHEN
        EnvironmentDTO dto = environmentMapper.toDto(entity);

        // THEN
        assertThat(dto).isNotNull();
        assertThat(dto.getRequesterEmail()).isEqualTo("requester@example.com");
        assertThat(dto.getTrainerName()).isEqualTo("John Doe");
        assertThat(dto.getTrainerEmail()).isEqualTo("trainer@example.com");
        assertThat(dto.getPassword()).isEqualTo("securepassword");
        assertThat(dto.getStartdate()).isEqualTo("2025-05-07");
        assertThat(dto.getStarttime()).isEqualTo("14:30");
        assertThat(dto.getDuration()).isEqualTo(90);
        assertThat(dto.getDurationUnit()).isEqualTo("minutes");
        assertThat(dto.getType()).isEqualTo("formation");
        assertThat(dto.getName()).isEqualTo("training-session-name");
        assertThat(dto.getTrainees()).containsExactly("trainee1@example.com", "trainee2@example.com");
    }
}