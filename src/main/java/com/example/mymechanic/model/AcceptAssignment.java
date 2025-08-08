package com.example.mymechanic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class AcceptAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer assignmentId;
    private Integer repairOrderId;
    private Integer mechanicId;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    @ElementCollection
    private List<String> plannedServices;// Descriptions of planned services
    @ElementCollection
    private List<String> plannedItems;

}
