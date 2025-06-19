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

class TrigramGeneratorTest {

    @Test
    void shouldGenerateFromSingleWord() {
        assertEquals("JEA", TrigramGenerator.generateTrigram("Jean"));
        assertEquals("AL", TrigramGenerator.generateTrigram("Al")); // < 3 lettres
    }

    @Test
    void shouldGenerateFromTwoWords() {
        assertEquals("JDU", TrigramGenerator.generateTrigram("Jean Dubois"));
        assertEquals("MPE", TrigramGenerator.generateTrigram("Marie Pé")); // accents supprimés
    }

    @Test
    void shouldGenerateFromThreeOrMoreWords() {
        assertEquals("JPD", TrigramGenerator.generateTrigram("Jean Pierre Dupont"));
        assertEquals("JPD", TrigramGenerator.generateTrigram("Jean Pierre Dupont Martin"));
    }

    @Test
    void shouldHandleAccentsAndSpecialChars() {
        assertEquals("MJO", TrigramGenerator.generateTrigram("María José"));
        assertEquals("JDU", TrigramGenerator.generateTrigram("Jean-Pïerre Dubois!"));
    }

    @Test
    void shouldIgnoreNonLettersAndNormalize() {
        assertEquals("ABC", TrigramGenerator.generateTrigram("a.b@c"));
        assertEquals("XYZ", TrigramGenerator.generateTrigram("x y z 123"));
    }

    @Test
    void shouldReturnEmptyForNullOrEmptyInput() {
        assertEquals("", TrigramGenerator.generateTrigram(null));
        assertEquals("", TrigramGenerator.generateTrigram(""));
        assertEquals("", TrigramGenerator.generateTrigram("   "));
    }

    @Test
    void shouldBeCaseInsensitive() {
        assertEquals("ABC", TrigramGenerator.generateTrigram("a b c"));
        assertEquals("ABC", TrigramGenerator.generateTrigram("A B C"));
    }

    @Test
    void shouldNotCrashOnShortWords() {
        assertEquals("A", TrigramGenerator.generateTrigram("a"));
        assertEquals("AB", TrigramGenerator.generateTrigram("a b"));
    }
}
