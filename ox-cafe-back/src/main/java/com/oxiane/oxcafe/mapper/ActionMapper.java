package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.dto.ActionDTO;
import com.oxiane.oxcafe.model.Action;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ActionMapper {
    ActionDTO toDto(Action action);
}
