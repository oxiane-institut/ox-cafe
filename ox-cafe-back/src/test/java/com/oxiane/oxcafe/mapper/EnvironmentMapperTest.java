package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.Constants;
import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.model.Environment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class EnvironmentMapperTest {

    @Autowired
    private EnvironmentMapper mapper;

    @Test
    void shouldMapPayloadToEntity() {
        EnvironmentPayload payload = new EnvironmentPayload();
        payload.setName("Formation");
        payload.setStartdate("2024-12-01");
        payload.setStarttime("09:30");

        Environment entity = mapper.toEntity(payload);

        assertThat(entity.getStartDate()).isEqualTo(LocalDate.of(2024, 12, 1));
        assertThat(entity.getStartTime()).isEqualTo(LocalTime.of(9, 30));
        assertThat(entity.getName()).startsWith("Formation").hasSize(Constants.MAX_SIZE_ENVIRONMENT_NAME);
    }

    @Test
    void shouldMapEntityToDto() {
        Environment entity = new Environment();
        entity.setName("Formation-123");
        entity.setStartDate(LocalDate.of(2024, 12, 1));
        entity.setStartTime(LocalTime.of(9, 30));

        EnvironmentDTO dto = mapper.toDto(entity);

        assertThat(dto.getStartdate()).isEqualTo("2024-12-01");
        assertThat(dto.getStarttime()).isEqualTo("09:30");
        assertThat(dto.getName()).isEqualTo("Formation-123");
    }

    @Test
    void shouldTruncateNameIfTooLong() {
        String longName = "Formation-" + UUID.randomUUID().toString().replace("-", "");
        EnvironmentPayload payload = new EnvironmentPayload();
        payload.setName(longName);
        payload.setStartdate("2024-12-01");
        payload.setStarttime("09:30");

        Environment entity = mapper.toEntity(payload);

        assertThat(entity.getName()).hasSize(Constants.MAX_SIZE_ENVIRONMENT_NAME);
    }
}