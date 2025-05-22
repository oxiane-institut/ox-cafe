package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreatedEventDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coder-callback")
@Tag(name = "Coder", description = "Endpoints to manage environments data from coder")
public class CoderController {
    @PutMapping("/{name}")
    @Operation(
            summary = "Callback for environment creation confirmation",
            description = "Receives information from a third-party system when the named environment has been successfully created."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Environment successfully registered"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    public ResponseEntity<?> createdCallback(@PathVariable String name, @Valid @RequestBody EnvironmentCreatedEventDTO environmentCreatedEventDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }

        // @TODO : add data to environment JIRA OXI-83
        System.out.println("name:" + name);
        System.out.println(environmentCreatedEventDTO);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
