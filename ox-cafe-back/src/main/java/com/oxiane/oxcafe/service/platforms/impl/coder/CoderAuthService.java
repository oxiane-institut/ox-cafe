/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.security.AuthRequestDTO;
import com.oxiane.oxcafe.dto.coder.security.CoderAuthResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class CoderAuthService {

    private final CoderApiClient coderApiClient;

    public CoderAuthService(CoderApiClient coderApiClient) {
        this.coderApiClient = coderApiClient;
    }

    CoderAuthResponseDTO authenticate(String email, String password, String workspace) {
        AuthRequestDTO authRequestDTO = new AuthRequestDTO(email, password);
        return coderApiClient.authentification(authRequestDTO, workspace);
    }
}
