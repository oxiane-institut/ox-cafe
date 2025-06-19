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

import com.oxiane.oxcafe.service.platforms.Platform;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.oxiane.oxcafe.Constants.PARENT_WORKSPACE_NAME;

@RestController
@RequestMapping("/api/public")
@Tag(name = "OX-Cafe", description = "Endpoints to manage OX-Cafe information")
public class AppController {

    private final Platform platform;
    @Value("${app.version}")
    private String appVersion;

    @Value("${app.name}")
    private String appName;

    @Value("${spring.profiles.active}")
    private String activeProfil;

    public AppController(Platform platform) {
        this.platform = platform;
    }

    @GetMapping("/versions")
    @Operation(
            summary = "Get OX-Cafe and platform versions",
            description = "Receives OX-Cafe information and platform information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Get releases to display")
    })
    public ResponseEntity<String> getOXCafePlatformReleases() {
        String oxCafeRelease = appName + " v" + appVersion + " (" + activeProfil + ")";
        String platformRelease = platform.getReleases(PARENT_WORKSPACE_NAME);

        return ResponseEntity.ok(oxCafeRelease + " - " + platformRelease);
    }

    @GetMapping("/version")
    @Operation(
            summary = "Get OX-Cafe version",
            description = "Receives OX-Cafe information "
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Get releases to display")
    })

    public ResponseEntity<String> getOXCafeReleases() {
        return ResponseEntity.ok("Ox-Cafe v" + appVersion);
    }

    @GetMapping("/ping")
    @Operation(
            summary = "Ping OX-Cafe",
            description = "Returns 'Im in !!' if OX-Cafe is working"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Im in !!")
    })
    public ResponseEntity<String> publicPing() {
        return ResponseEntity.ok("Im in !!");
    }
}
