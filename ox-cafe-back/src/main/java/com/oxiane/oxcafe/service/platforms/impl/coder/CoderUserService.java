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

import com.oxiane.oxcafe.dto.coder.CreateUserRequestWithOrgsDTO;
import com.oxiane.oxcafe.dto.coder.elements.RolesDTO;
import com.oxiane.oxcafe.dto.coder.elements.UpdateRolesDTO;
import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainer;
import com.oxiane.oxcafe.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CoderUserService {

    private final CoderAuthService coderAuthService;

    private final CoderApiClient coderApiClient;

    public CoderUserService(CoderAuthService coderAuthService, CoderApiClient coderApiClient) {
        this.coderAuthService = coderAuthService;
        this.coderApiClient = coderApiClient;
    }

    String getInitiatorCoderToken(Environment environment) {
        return coderAuthService.authenticate(environment.getRequesterEmail(), environment.getRequesterPassword(), environment.getName())
                .getSession_token();
    }

    private Optional<UserDTO> creationUserInCoder(User user, String workspaceName, String token) {
        CreateUserRequestWithOrgsDTO trainerUserDTO = new CreateUserRequestWithOrgsDTO.Builder()
                .email(user.getEmail())
                .name(user.getName())
                .organizationIds(List.of("00000000-0000-0000-0000-000000000000"))
                .loginType("password")
                .password(user.getPassword())
                .userStatus("active")
                .username(user.getUsername())
                .build();

        return coderApiClient.createNewUser(trainerUserDTO, workspaceName, token);
    }

    void manageTrainerInCoder(Trainer trainer, String workspaceName, String token) {
        UserDTO trainerUserDTO = createUserInCoder(trainer, workspaceName, token);

        updateRolesByUserName(List.of("owner"), trainerUserDTO.getUsername(), workspaceName, token);
    }

    UserDTO createUserInCoder(User user, String workspaceName, String token) {
        return getUserByUserName(user.getUsername(), workspaceName, token)
                .or(() -> creationUserInCoder(user, workspaceName, token))
                .orElseThrow(() -> new IllegalStateException("Unable to find or create trainer user"));
    }

    private Optional<UserDTO> getUserByUserName(String username, String workspaceName, String token) {
        return coderApiClient.getUserByUserName(username, workspaceName, token);
    }

    private void updateRolesByUserName(List<String> newRoles, String username, String workspaceName, String token) {
        List<String> mutableRoles = new ArrayList<>(newRoles);
        Optional<RolesDTO> userRolesDTO = coderApiClient.getRolesByUserName(username, workspaceName, token);
        userRolesDTO.orElseThrow().getRoles().forEach(mutableRoles::remove);

        if (!mutableRoles.isEmpty()) {
            UpdateRolesDTO rolesDTO = new UpdateRolesDTO.Builder()
                    .roles(mutableRoles)
                    .build();
            coderApiClient.updateRolesByUserName(rolesDTO, username, workspaceName, token);
        }
    }
}
