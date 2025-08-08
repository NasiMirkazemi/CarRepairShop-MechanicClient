package com.example.mymechanic.events;

import com.example.mymechanic.dto.websocket.AssignmentMessage;
import com.example.mymechanic.model.AssignmentDecision;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignmentDecisionEvent {
    private AssignmentMessage message;
    private AssignmentDecision decision;
    private  String note;

}
