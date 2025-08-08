package com.example.mymechanic.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TotalHoursForWorkLog {
    private Integer workLogId;
    private double totalHours;
    private String workLogStatus;

}
