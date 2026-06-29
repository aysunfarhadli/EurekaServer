package com.ltc.servicebclient.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Read-only view of an Estate fetched from ServiceAClient via Eureka discovery.
 */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EstateView {

    @Schema(description = "Estate id", example = "1")
    Long id;

    @Schema(description = "Estate name", example = "Sea View Apartment")
    String name;

    @Schema(description = "Estate price", example = "150000.0")
    Double price;

    @Schema(description = "Estate status", example = "EMPTY")
    String status;
}
