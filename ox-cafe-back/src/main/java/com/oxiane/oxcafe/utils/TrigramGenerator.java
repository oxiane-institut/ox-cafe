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

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;

public class TrigramGenerator {

    private TrigramGenerator() {
    }

    public static String generateTrigram(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }

        // Normalisation des accents
        String normalized = Normalizer.normalize(name, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toUpperCase()
                .replaceAll("[^A-Z\\s]", ""); // Garder uniquement lettres A-Z et espaces

        // Séparation en mots propres
        List<String> words = Arrays.stream(normalized.trim().split("\\s+"))
                .filter(w -> !w.isEmpty())
                .toList();

        if (words.size() == 1) {
            return words.getFirst().substring(0, Math.min(3, words.getFirst().length()));
        } else if (words.size() == 2) {
            String part1 = words.get(0).substring(0, 1);
            String part2 = words.get(1).substring(0, Math.min(2, words.get(1).length()));
            return part1 + part2;
        } else {
            return words.get(0).charAt(0)
                    + words.get(1).substring(0, 1)
                    + words.get(2).charAt(0);
        }
    }
}
