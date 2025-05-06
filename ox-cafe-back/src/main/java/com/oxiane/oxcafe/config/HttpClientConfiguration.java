package com.oxiane.oxcafe.config;

import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HttpClientConfiguration {
    @Bean("platformHttpClient")
    public OkHttpClient platformHttpClient() {
        return new OkHttpClient();
    }
}
