package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.Constants;
import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.utils.PasswordGenerator;
import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", uses = {TraineeMapper.class, DateMapper.class})
public interface EnvironmentMapper {
    @Named("fixEnvironmentName")
    static String fixEnvironmentName(@NotNull String name) {
        if (name.length() >= Constants.MAX_SIZE_ENVIRONMENT_NAME)
            return name.substring(0, Constants.MAX_SIZE_ENVIRONMENT_NAME);
        return generateEnvironmentFixedName(name);
    }

    private static String generateEnvironmentFixedName(String base) {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return (base + "-" + uuid).substring(0, Constants.MAX_SIZE_ENVIRONMENT_NAME);
    }

    @Named("addTraineesPassword")
    static List<Trainee> addTraineesPassword(List<String> emails) {
        if (emails == null) return List.of();
        return emails.stream()
                .map(email -> new Trainee(email, PasswordGenerator.generatePasswordFromEmail(email)))
                .toList();
    }

    @Mapping(source = "startdate", target = "startDate", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "starttime", target = "startTime", qualifiedByName = "stringToLocalTime")
    @Mapping(source = "trainees", target = "trainees", qualifiedByName = "addTraineesPassword")
    @Mapping(source = "name", target = "name", qualifiedByName = "fixEnvironmentName")
    @Mapping(target = "requesterPassword", expression = "java(com.oxiane.oxcafe.utils.PasswordGenerator.generatePasswordFromEmail(com.oxiane.oxcafe.utils.SecurityUtils.getCurrentUserEmail()))")
    @Mapping(target = "trainerPassword", expression = "java(com.oxiane.oxcafe.utils.PasswordGenerator.generatePasswordFromEmail(dto.getTrainerEmail()))")
    @Mapping(target = "requesterEmail", expression = "java(com.oxiane.oxcafe.utils.SecurityUtils.getCurrentUserEmail())")
    @Mapping(target = "requesterUsername", expression = "java(com.oxiane.oxcafe.utils.SecurityUtils.getCurrentUsername())")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "url", ignore = true)
    @Mapping(target = "platformRelease", ignore = true)
    @Mapping(target = "platformId", ignore = true)
    Environment toEntity(EnvironmentPayload dto);

    @Mapping(source = "startDate", target = "startdate", qualifiedByName = "localDateToString")
    @Mapping(source = "startTime", target = "starttime", qualifiedByName = "localTimeToString")
    @Mapping(source = "requesterPassword", target = "requesterPassword")
    @Mapping(source = "url", target = "url")
    @Mapping(source = "platformRelease", target = "platformRelease")
    EnvironmentDTO toDto(Environment entity);
}