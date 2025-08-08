package com.example.mymechanic.service;

import com.example.mymechanic.model.AssignmentDecision;
import com.example.mymechanic.dto.websocket.AssignmentMessage;

public interface AssignmentService {
    void notifyNewAssignment(AssignmentMessage message);

    AssignmentDecision promptMechanic(AssignmentMessage message);

    void acceptAssignment(AssignmentMessage assignmentId);

    void rejectAssignment(AssignmentMessage message,String note);

}
