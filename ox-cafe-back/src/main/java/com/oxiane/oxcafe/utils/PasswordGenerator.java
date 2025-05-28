package com.oxiane.oxcafe.utils;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final int PASSWORD_LENGTH = 10;

    private PasswordGenerator() {
    }

    public static String generatePassword() {
        SecureRandom random = new SecureRandom();
        List<Character> passwordChars = new ArrayList<>();

        // Ensure at least one of each required character type
        passwordChars.add(UPPER.charAt(random.nextInt(UPPER.length())));
        passwordChars.add(DIGITS.charAt(random.nextInt(DIGITS.length())));
        passwordChars.add(LOWER.charAt(random.nextInt(LOWER.length())));

        // Fill the rest with random characters from all sets
        String all = UPPER + LOWER + DIGITS;
        for (int i = 3; i < PASSWORD_LENGTH; i++) {
            passwordChars.add(all.charAt(random.nextInt(all.length())));
        }

        // Shuffle to randomize character positions
        Collections.shuffle(passwordChars, random);

        // Convert to String
        StringBuilder password = new StringBuilder();
        for (char c : passwordChars) {
            password.append(c);
        }

        return password.toString();
    }

}
