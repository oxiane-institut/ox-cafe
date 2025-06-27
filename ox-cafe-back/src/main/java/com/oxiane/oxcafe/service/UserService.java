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
package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.UserSettingsDTO;
import com.oxiane.oxcafe.mapper.UserSettingsMapper;
import com.oxiane.oxcafe.service.platforms.Platform;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final Platform platform;
    private final UserSettingsMapper userSettingsMapper;

    public UserService(Platform platform, UserSettingsMapper userSettingsMapper) {
        this.platform = platform;
        this.userSettingsMapper = userSettingsMapper;
    }

    public UserSettingsDTO getSettings() {
        return userSettingsMapper.toDTO(platform.getCurrentUserSettings());
    }
}
