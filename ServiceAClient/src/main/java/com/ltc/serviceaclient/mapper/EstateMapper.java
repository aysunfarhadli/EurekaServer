package com.ltc.serviceaclient.mapper;

import com.ltc.serviceaclient.dto.EstateRequestDto;
import com.ltc.serviceaclient.dto.EstateResponseDto;
import com.ltc.serviceaclient.model.EstateEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EstateMapper {

    @Mapping(target = "id", ignore = true)
    EstateEntity toEntity(EstateRequestDto dto);

    EstateResponseDto toResponse(EstateEntity entity);

    List<EstateResponseDto> toResponseList(List<EstateEntity> entities);

    @Mapping(target = "id", ignore = true)
    void updateEntity(EstateRequestDto dto, @MappingTarget EstateEntity entity);
}
