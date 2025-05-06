package com.oxiane.oxcafe.service.platforms;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestBodyDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URL;

@Service
public class OkHttpCoderService {

    @Value("${admincoder.basetoken}")
    private String basetoken;

    private final OkHttpClient client;
    private static final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    public OkHttpCoderService(@Qualifier("platformHttpClient") OkHttpClient client) {
        this.client = client;
    }

    public EnvironmentCreationResponseDTO createWorkspace(EnvironmentCreationRequestBodyDTO dto, URL url) throws IOException, ApiException {
        String jsonBody = mapper.writeValueAsString(dto);

        RequestBody body = RequestBody.create(jsonBody, MediaType.get("application/json"));

        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .addHeader("Coder-Session-Token", basetoken)
                .build();

        try (Response response = client.newCall(request).execute()) {
            int code = response.code();
            String bodyStr = response.body() != null ? response.body().string() : "";

            if (response.isSuccessful()) {
                return mapper.readValue(bodyStr, EnvironmentCreationResponseDTO.class);
            } else {
                throw new ApiException(code, bodyStr);
            }
        }
    }
}
