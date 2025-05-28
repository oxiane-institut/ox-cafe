package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.Constants;
import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.oxiane.oxcafe.utils.PasswordGenerator.generatePassword;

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
                .map(email -> new Trainee(email, generatePassword()))
                .toList();
    }

    @Named("removeTokenParameter")
    static Map<String, String> removeTokenParameter(Map<String, String> original) {
        if (original == null) return null;

        return original.entrySet().stream()
                .filter(entry -> !"environmentToken".equals(entry.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Mapping(source = "startdate", target = "startDate", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "starttime", target = "startTime", qualifiedByName = "stringToLocalTime")
    @Mapping(source = "trainees", target = "trainees", qualifiedByName = "addTraineesPassword")
    @Mapping(source = "name", target = "name", qualifiedByName = "fixEnvironmentName")
    @Mapping(target = "requesterPassword", expression = "java(com.oxiane.oxcafe.utils.PasswordGenerator.generatePassword())")
    @Mapping(target = "trainerPassword", expression = "java(com.oxiane.oxcafe.utils.PasswordGenerator.generatePassword())")
    @Mapping(target = "platformParams", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Environment toEntity(EnvironmentPayload dto);

    @Mapping(source = "startDate", target = "startdate", qualifiedByName = "localDateToString")
    @Mapping(source = "startTime", target = "starttime", qualifiedByName = "localTimeToString")
    @Mapping(source = "platformParams", target = "platformParams", qualifiedByName = "removeTokenParameter")
    EnvironmentDTO toDto(Environment entity);
}