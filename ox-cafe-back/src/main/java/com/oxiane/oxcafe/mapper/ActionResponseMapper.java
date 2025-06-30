package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.dto.ActionResponseDTO;
import com.oxiane.oxcafe.model.ActionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ActionResponseMapper {
    ActionResponseMapper INSTANCE = Mappers.getMapper(ActionResponseMapper.class);

    ActionResponseDTO toDto(ActionResponse actionResponse);

}