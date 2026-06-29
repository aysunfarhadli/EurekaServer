package com.ltc.servicebclient.dto;

import com.ltc.servicebclient.model.enumeration.CustomerType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CustomerResponseDto {

    @Schema(description = "Customer id", example = "1")
    Long id;

    @Schema(description = "Customer full name", example = "Aysun Farhadli")
    String fullName;

    @Schema(description = "Customer email", example = "aysun@example.com")
    String email;

    @Schema(description = "Customer type", example = "BUYER")
    CustomerType type;
}
