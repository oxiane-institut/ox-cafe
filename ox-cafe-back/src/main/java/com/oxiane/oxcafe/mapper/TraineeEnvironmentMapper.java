package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.dto.TraineeEnvironmentDTO;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TraineeEnvironmentMapper {
    TraineeEnvironmentDTO toDto(TraineeEnvironment traineeEnvironment);
}
