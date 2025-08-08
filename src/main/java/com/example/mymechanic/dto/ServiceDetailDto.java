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
public class ServiceDetailDto {
    @NotNull(message = "Service ID is required")
    private Integer serviceId;

    @NotNull(message = "Service name is required")
    @Size(min = 2, max = 100, message = "Service name must be between 2 and 100 characters")
    private String serviceName;

    @NotNull(message = "Service price is required")
    @Min(value = 0, message = "Service price must be 0 or greater")
    private Integer servicePrice;

}
