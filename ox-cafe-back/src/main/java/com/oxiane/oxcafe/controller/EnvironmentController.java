package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.service.EnvironmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/environments")
@Tag(name = "Environments", description = "Endpoints pour gérer les environnements")
public class EnvironmentController {

    @Autowired
    private EnvironmentService environmentService;

    @PostMapping
    @Operation(
            summary = "Crée un nouvel environnement",
            description = "Crée un environnemnt depuis les informations contenus dans le DTO"
    )
    public ResponseEntity<?> createEnvironment(@Valid @RequestBody EnvironmentDTO environmentDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }

        EnvironmentDTO returnEnvironmentDTO = environmentService.createEnvironment(environmentDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(returnEnvironmentDTO);
    }
}
