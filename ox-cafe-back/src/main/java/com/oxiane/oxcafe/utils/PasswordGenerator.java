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

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PasswordGenerator {
    private static final int PASSWORD_LENGTH = 10;
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String ALL = UPPER + LOWER + DIGITS;

    private PasswordGenerator() {
    }

    public static String generatePasswordFromEmail(String email) {
        byte[] seed = hashEmail(email);
        Random random = new Random(ByteBuffer.wrap(seed).getLong());

        StringBuilder password = new StringBuilder();
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            password.append(ALL.charAt(random.nextInt(ALL.length())));
        }

        return ensureComplexity(password, random);
    }

    private static byte[] hashEmail(String email) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return digest.digest(email.toLowerCase().trim().getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    private static String ensureComplexity(StringBuilder password, Random random) {
        boolean hasUpper = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLower = password.chars().anyMatch(Character::isLowerCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);

        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < password.length(); i++) {
            positions.add(i);
        }
        Collections.shuffle(positions, random);

        int posIndex = 0;
        if (!hasUpper) {
            password.setCharAt(positions.get(posIndex++), 'A');
        }
        if (!hasLower) {
            password.setCharAt(positions.get(posIndex++), 'b');
        }
        if (!hasDigit) {
            password.setCharAt(positions.get(posIndex++), '3');
        }

        return password.toString();
    }
}