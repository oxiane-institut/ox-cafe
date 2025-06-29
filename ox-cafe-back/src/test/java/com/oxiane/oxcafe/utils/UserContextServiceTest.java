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
package com.oxiane.oxcafe.utils;

import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserContextServiceTest {

    @AfterEach
    void clearContext() {
        SecurityContextHolder.clearContext();
    }

    private void mockAuthentication(UserDTO user, String token, List<String> roles) {
        var authorities = roles.stream().map(r -> new SimpleGrantedAuthority("ROLE_" + r.toUpperCase())).toList();
        var auth = new UsernamePasswordAuthenticationToken(user, token, authorities);
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

    @Test
    void shouldReturnCurrentUserEmailAndUsername() {
        UserDTO user = new UserDTO();
        user.setUsername("john.doe");
        user.setEmail("john.doe@example.com");

        mockAuthentication(user, "myToken", List.of("USER"));

        assertEquals("john.doe@example.com", UserContextService.getCurrentUserEmail());
        assertEquals("john.doe", UserContextService.getCurrentUsername());
    }

    @Test
    void shouldThrowExceptionWhenNoAuthenticatedUser() {
        SecurityContextHolder.clearContext();

        IllegalStateException ex = assertThrows(IllegalStateException.class, UserContextService::getCurrentUsername);
        assertEquals("Aucun utilisateur authentifié", ex.getMessage());
    }

    @Test
    void shouldReturnCurrentUserToken() {
        UserDTO user = new UserDTO();
        user.setUsername("tokenuser");
        user.setEmail("tokenuser@example.com");

        mockAuthentication(user, "abc123token", List.of());

        assertEquals("abc123token", UserContextService.getCurrentUserToken());
    }

    @Test
    void shouldReturnTrueWhenUserHasRole() {
        UserDTO user = new UserDTO();
        user.setUsername("admin");
        user.setEmail("admin@example.com");

        mockAuthentication(user, "irrelevant", List.of("ADMIN", "USER"));

        assertTrue(UserContextService.hasRole("ADMIN"));
        assertTrue(UserContextService.hasRole("user")); // casse-insensible
        assertFalse(UserContextService.hasRole("DEV"));
    }

    @Test
    void shouldReturnNullTokenWhenAuthenticationIsNull() {
        SecurityContextHolder.clearContext();
        assertNull(UserContextService.getCurrentUserToken());
    }
}