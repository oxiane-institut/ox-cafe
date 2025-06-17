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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordGeneratorTest {

    @Test
    void testGeneratePasswordFromEmail_lengthAndComplexity() {
        String email = "test@example.com";
        String password = PasswordGenerator.generatePasswordFromEmail(email);

        assertEquals(10, password.length(), "Password length should be 10");

        assertTrue(password.chars().anyMatch(Character::isUpperCase), "Password should have uppercase letter");
        assertTrue(password.chars().anyMatch(Character::isLowerCase), "Password should have lowercase letter");
        assertTrue(password.chars().anyMatch(Character::isDigit), "Password should have digit");
    }

    @Test
    void testGeneratePasswordFromEmail_deterministic() {
        String email = "user@example.com";

        String pw1 = PasswordGenerator.generatePasswordFromEmail(email);
        String pw2 = PasswordGenerator.generatePasswordFromEmail(email);

        assertEquals(pw1, pw2, "Passwords generated from the same email should be identical");
    }

    @Test
    void testGeneratePasswordFromEmail_differentEmails() {
        String email1 = "user1@example.com";
        String email2 = "user2@example.com";

        String pw1 = PasswordGenerator.generatePasswordFromEmail(email1);
        String pw2 = PasswordGenerator.generatePasswordFromEmail(email2);

        // On espère que c'est différent (fortement probable)
        assertNotEquals(pw1, pw2, "Passwords generated from different emails should be different");
    }
}