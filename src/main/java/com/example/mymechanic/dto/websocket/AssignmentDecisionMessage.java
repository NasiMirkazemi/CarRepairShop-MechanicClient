package com.example.mymechanic.dto.websocket;

import com.example.mymechanic.model.AssignmentDecision;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignmentDecisionMessage {
    private Integer assignmentId;
    private Integer mechanicId;
    private AssignmentDecision assignmentDecision;
    private String note;
}
