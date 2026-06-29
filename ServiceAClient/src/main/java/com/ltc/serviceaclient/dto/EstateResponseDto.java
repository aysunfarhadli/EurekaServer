package com.ltc.serviceaclient.dto;

import com.ltc.serviceaclient.model.enumeration.StatusEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EstateResponseDto {

    @Schema(description = "Estate id", example = "1")
    Long id;

    @Schema(description = "Estate name", example = "Sea View Apartment")
    String name;

    @Schema(description = "Estate price", example = "150000.0")
    Double price;

    @Schema(description = "Estate status", example = "EMPTY")
    StatusEntity status;
}
