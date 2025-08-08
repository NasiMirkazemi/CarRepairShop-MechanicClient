package com.example.mymechanic.dto;

import com.example.mymechanic.annotation.ValidSource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkLogDto {

    private Integer workLogId;
    private Integer mechanicId;
    @NotNull(message = "Assignment ID must not be null")
    private Integer assignmentId;
   // @ValidSource
    private String workLogSource;

    private String workLogStatus;

    private String description;
    @Valid
    private List<ServiceDetailDto> performedService = new ArrayList<>();

    @Valid
    private List<ItemDetailDto> usedItem = new ArrayList<>();

}
