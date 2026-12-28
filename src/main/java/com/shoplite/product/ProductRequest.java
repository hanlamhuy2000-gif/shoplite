package com.shoplite.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProductRequest(@NotBlank @Size(max = 50) String sku, @NotBlank @Size(max = 200) String name,
                             @NotNull @PositiveOrZero Long price,
                             @NotNull Long categoryId, @NotNull @PositiveOrZero Integer stock) {
}
