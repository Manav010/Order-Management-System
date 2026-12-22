package com.manavcodes.product_service.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "Product name is Required ")
        @Size(max = 150 , message = "Product name cannot exceed 150 characters")
        String name,

        @NotBlank(message = "sku name is Required " )
        @Size(max = 50 ,message = "sku cannot exceed 50 characters" )
        String sku,

        @NotBlank(message = "description is Required " )
        @Size(max = 1000 ,message = "description cannot exceed 1000 characters" )
        String description,

        @NotNull(message = "price is Required " )
        @DecimalMin(value="0.01",message = "Price must be grater than zero")
        @Digits(integer = 10, fraction = 2, message = "Price must have upto 10 integers digits and 2 decimal places")
        BigDecimal price,

        @NotNull(message = "stockQuantity is Required " )
        @PositiveOrZero(message = "quantity can not be negative")
        Integer stockQuantity
) {
}
