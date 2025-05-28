package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.dto.TraineeDTO;
import com.oxiane.oxcafe.model.Trainee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {TraineeEnvironmentMapper.class})
public interface TraineeMapper {
    TraineeDTO toDto(Trainee trainee);
}

