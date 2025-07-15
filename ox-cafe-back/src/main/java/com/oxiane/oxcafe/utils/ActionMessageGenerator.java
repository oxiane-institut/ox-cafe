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

public class ActionMessageGenerator {
    private ActionMessageGenerator() {
    }

    public static String generateMessage(boolean environmentActionPerformed, boolean allPerformedTraineeVMs) {
        if (environmentActionPerformed) {
            if (allPerformedTraineeVMs) {
                return "Les états de l'environnement et de toutes les VM stagiaires vont évoluer.";
            } else {
                return "L’état de l'environnement évolue, sans impact sur certaines VM stagiaires.";
            }
        } else {
            if (allPerformedTraineeVMs) {
                return "L’état de l'environnement reste inchangé, et toutes les VM stagiaires vont évoluer.";
            } else {
                return "L’état de l'environnement et de certaines VM stagiaires restent inchangés.";
            }
        }
    }
}
