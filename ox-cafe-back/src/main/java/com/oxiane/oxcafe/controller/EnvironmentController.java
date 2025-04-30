package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.model.EnvironmentDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/environments")
public class EnvironmentController {

    @PostMapping
    public ResponseEntity<?> createEnvironment(@Valid @RequestBody EnvironmentDTO environmentDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(environmentDTO);
    }
}
