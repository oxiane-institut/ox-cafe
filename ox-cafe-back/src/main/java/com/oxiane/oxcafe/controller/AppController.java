package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.service.Platform;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Tag(name = "OXCafe", description = "Endpoints to manage oxCafe information")
public class AppController {

    private final Platform platform;

    public AppController(Platform platform) {
        this.platform = platform;
    }

    @Value("${app.version}")
    private String appVersion;

    @GetMapping("/version")
    @Operation(
            summary = "Get OXCafe and platform versions",
            description = "Receives OXCafe information and plateform information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Get releases to display")
    })

    public ResponseEntity<String> getOxCafePlateformVersion() {
        String oxCafeVersion = "OxCafe v" + appVersion;

        String platformVersion = platform.getVersion().orElse("");
        platformVersion = (platformVersion.isEmpty() ? "":" - " + platformVersion);

        return ResponseEntity.ok(oxCafeVersion + platformVersion);
    }
}
