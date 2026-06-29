package com.ltc.servicebclient.mapper;

import com.ltc.servicebclient.dto.CustomerRequestDto;
import com.ltc.servicebclient.dto.CustomerResponseDto;
import com.ltc.servicebclient.model.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    CustomerEntity toEntity(CustomerRequestDto dto);

    CustomerResponseDto toResponse(CustomerEntity entity);

    List<CustomerResponseDto> toResponseList(List<CustomerEntity> entities);

    @Mapping(target = "id", ignore = true)
    void updateEntity(CustomerRequestDto dto, @MappingTarget CustomerEntity entity);
}
