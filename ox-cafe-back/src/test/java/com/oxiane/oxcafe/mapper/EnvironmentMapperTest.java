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

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.utils.PasswordGenerator;
import com.oxiane.oxcafe.utils.UserContextService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(SpringExtension.class)
@SpringBootTest
class EnvironmentMapperTest {

    @Autowired
    private EnvironmentMapper environmentMapper;

    @Test
    void shouldMapEnvironmentToDTO() {
        Environment env = new Environment();
        env.setId(1L);
        env.setName("TestEnv");
        env.setRequesterPassword("secret");
        env.setTrainerName("John Doe");
        env.setRequesterEmail("requester@example.com");
        env.setTrainerEmail("trainer@example.com");
        env.setTrainerPassword("password");
        env.setDuration(90);
        env.setDurationUnit("MINUTES");
        env.setType("training");
        env.setStatus(Environment.Status.COMPLETING);
        env.setTrainees(Collections.emptyList());
        env.setRequesterName("Requester Name");

        // Ajout des champs date/heure
        env.setStartDate(LocalDate.of(2025, 6, 4));
        env.setStartTime(LocalTime.of(14, 30));

        EnvironmentDTO dto = environmentMapper.toDto(env);

        assertNotNull(dto);
        assertEquals("Training 04-06-25 JDO", dto.getName());
        assertEquals("secret", dto.getRequesterPassword());
        assertEquals("John Doe", dto.getTrainerName());
        assertEquals("trainer@example.com", dto.getTrainerEmail());
        assertEquals("password", dto.getTrainerPassword());
        assertEquals(90, dto.getDuration());
        assertEquals("MINUTES", dto.getDurationUnit());
        assertEquals("training", dto.getType());
        assertEquals(Environment.Status.COMPLETING, dto.getStatus());
        assertEquals("Requester Name", dto.getRequesterName());

        // Vérification du mapping date/time
        assertEquals("2025-06-04", dto.getStartdate());
        assertEquals("14:30", dto.getStarttime());
    }

    @Test
    void shouldReturnNullWhenEnvironmentIsNull() {
        assertNull(environmentMapper.toDto(null));
    }

    @Test
    void shouldMapPayloadToEnvironmentEntity() {
        // Préparer un payload
        EnvironmentPayload payload = new EnvironmentPayload();
        payload.setName(" test env ");  // à nettoyer par fixEnvironmentName
        payload.setStartdate("2025-06-04");
        payload.setStarttime("14:30");
        payload.setTrainees(Collections.emptyList());

        // Mock des méthodes statiques
        try (MockedStatic<PasswordGenerator> passwordMock = Mockito.mockStatic(PasswordGenerator.class);
             MockedStatic<UserContextService> securityMock = Mockito.mockStatic(UserContextService.class)) {

            passwordMock.when(() -> PasswordGenerator.generatePasswordFromEmail("user@example.com"))
                    .thenReturn("pass123");
            securityMock.when(UserContextService::getCurrentUserEmail).thenReturn("user@example.com");
            securityMock.when(UserContextService::getCurrentName).thenReturn("user name");

            Environment env = environmentMapper.toEntity(payload);

            assertNotNull(env);

            assertTrue(env.getName().startsWith(" test env"));

            // Dates converties
            assertEquals(LocalDate.of(2025, 6, 4), env.getStartDate());
            assertEquals(LocalTime.of(14, 30), env.getStartTime());

            // Passwords générés
            assertEquals("pass123", env.getRequesterPassword());

            // Infos user
            assertEquals("user@example.com", env.getRequesterEmail());

            assertEquals("user name", env.getRequesterName());

            // Champs ignorés (id et status)
            assertNull(env.getId());
            assertNull(env.getStatus());

            // Trainees traités par addTraineesPassword (ici liste vide)
            assertNotNull(env.getTrainees());
            assertTrue(env.getTrainees().isEmpty());
        }
    }
}
