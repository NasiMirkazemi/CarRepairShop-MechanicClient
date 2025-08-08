package com.example.mymechanic.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemDetailDto {
    @NotNull(message = "Item ID is required")
    private Integer itemId;

    @NotNull(message = "Item name is required")
    @Size(min = 2, max = 100, message = "Item name must be between 2 and 100 characters")
    private String itemName;

    @NotNull(message = "Item price is required")
    @Min(value = 0, message = "Item price must be 0 or greater")
    private Integer itemPrice;

}
