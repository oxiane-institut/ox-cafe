package com.oxiane.oxcafe.mapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class MapperInjectionTest {

    @Autowired
    private EnvironmentMapper environmentMapper;

    @Test
    void testInjection() {
        assertNotNull(environmentMapper);
    }
}
