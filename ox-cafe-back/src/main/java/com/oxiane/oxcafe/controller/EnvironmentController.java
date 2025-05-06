package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.service.EnvironmentService;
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
public class EnvironmentController {

    @Autowired
    private EnvironmentService environmentService;

    @PostMapping
    public ResponseEntity<?> createEnvironment(@Valid @RequestBody EnvironmentDTO environmentDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }

        EnvironmentDTO returnEnvironmentDTO = environmentService.createEnvironment(environmentDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(returnEnvironmentDTO);
    }
}
