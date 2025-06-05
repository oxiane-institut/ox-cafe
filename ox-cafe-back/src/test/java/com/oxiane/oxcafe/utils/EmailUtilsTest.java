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
        assertEquals("john-doe", EmailUtils.convertToUserName("john.doe@example.com"));
        assertEquals("jane-doe123", EmailUtils.convertToUserName("jane.doe123@domain.org"));
        assertEquals("user-name", EmailUtils.convertToUserName("user_name@domain.org"));
        assertEquals("dash-", EmailUtils.convertToUserName("dash!@domain.org"));
    }
}
