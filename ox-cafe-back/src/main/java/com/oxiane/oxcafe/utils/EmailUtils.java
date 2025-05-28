package com.oxiane.oxcafe.utils;

import java.util.Arrays;
import java.util.stream.Collectors;

public class EmailUtils {

    private EmailUtils() {
    }

    public static String formatEmailPrefixWithSpaces(String emailPrefix) {
        return Arrays.stream(emailPrefix.split("\\."))
                .map(s -> s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }
}
