package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.Constants;
import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.model.Environment;
import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.UUID;

@Mapper(componentModel = "spring", uses = DateMapper.class)
public interface EnvironmentMapper {
    @Mapping(source = "startdate", target = "startDate", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "starttime", target = "startTime", qualifiedByName = "stringToLocalTime")
    @Mapping(source = "name", target = "name", qualifiedByName = "fixName")
    Environment toEntity(EnvironmentPayload dto);

    @Mapping(source = "startDate", target = "startdate", qualifiedByName = "localDateToString")
    @Mapping(source = "startTime", target = "starttime", qualifiedByName = "localTimeToString")
    EnvironmentDTO toDto(Environment entity);

    @Named("fixName")
    static String fixName(@NotNull String name) {
        if (name.length() >= Constants.MAX_SIZE_ENVIRONMENT_NAME) return name.substring(0, Constants.MAX_SIZE_ENVIRONMENT_NAME);
        return generateFixedName(name);
    }

    private static String generateFixedName(String base) {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return (base + "-" + uuid).substring(0, Constants.MAX_SIZE_ENVIRONMENT_NAME);
    }

}