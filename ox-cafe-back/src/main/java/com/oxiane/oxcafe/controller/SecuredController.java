package com.oxiane.oxcafe.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/secure")
@PreAuthorize("hasRole('OWNER')")
public class SecuredController {

    @GetMapping("/hello")
    public String hello() {
        System.out.println(">>> Hello endpoint reached");
        return "Hello OWNER!";
    }
}