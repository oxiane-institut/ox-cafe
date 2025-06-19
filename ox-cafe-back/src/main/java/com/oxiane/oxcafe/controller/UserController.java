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
package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.coder.UserSettingsDTO;
import com.oxiane.oxcafe.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
// @PreAuthorize("isAuthenticated()")
@Tag(name = "User", description = "Endpoints to manage authenticated user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/settings")
    @Operation(
            summary = "Specific user preferences for OX-Cafe",
            description = "Returns Specific user-data for OX-Cafe"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Public user preferences")
    })
    public ResponseEntity<UserSettingsDTO> getUserPreferences() {
        UserSettingsDTO userSettingsDto = new UserSettingsDTO(userService.getCurrentUserTrigram());
        return ResponseEntity.ok(userSettingsDto);
    }
}
