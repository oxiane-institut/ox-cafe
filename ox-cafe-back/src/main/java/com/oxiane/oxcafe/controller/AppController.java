package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.service.PlatformService;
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

    private final PlatformService platform;
    @Value("${app.version}")
    private String appVersion;

    @Value("${spring.profiles.active}")
    private String activeProfil;

    public AppController(PlatformService platform) {
        this.platform = platform;
    }

    @GetMapping("/version")
    @Operation(
            summary = "Get OXCafe and platform versions",
            description = "Receives OXCafe information and plateform information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Get releases to display")
    })

    public ResponseEntity<String> getOxCafePlateformVersion() {
        String oxCafePlateformVersions = "OxCafe v" + appVersion + " (" + activeProfil + ")";

        String platformVersion = platform.getVersion().orElse("");
        platformVersion = (platformVersion.isEmpty() ? "" : " - " + platformVersion);

        return ResponseEntity.ok(oxCafePlateformVersions + platformVersion);
    }
}
