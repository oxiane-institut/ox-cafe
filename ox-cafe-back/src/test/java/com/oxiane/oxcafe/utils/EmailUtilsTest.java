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

import static org.junit.jupiter.api.Assertions.assertEquals;

class EmailUtilsTest {

    @Test
    void shouldFormatEmailPrefixWithSpaces() {
        assertEquals("John Doe", EmailUtils.formatEmailPrefixWithSpaces("john.doe"));
        assertEquals("Jane", EmailUtils.formatEmailPrefixWithSpaces("jane"));
        assertEquals("", EmailUtils.formatEmailPrefixWithSpaces(""));
        assertEquals("John  Doe", EmailUtils.formatEmailPrefixWithSpaces("john..doe")); // double point
    }

    @Test
    void shouldConvertToUserName() {
        assertEquals("johndoe", EmailUtils.convertToUserName("john.doe@example.com"));
        assertEquals("janedoe123", EmailUtils.convertToUserName("jane.doe123@domain.org"));
        assertEquals("username", EmailUtils.convertToUserName("user_name@domain.org"));
        assertEquals("dash", EmailUtils.convertToUserName("dash!@domain.org"));
    }
}
