package com.example.mymechanic.service.impl;

import com.example.mymechanic.client.impl.WebSocketSender;
import com.example.mymechanic.dto.websocket.AssignmentDecisionMessage;
import com.example.mymechanic.dto.websocket.AssignmentMessage;
import com.example.mymechanic.events.AssignmentDecisionEvent;
import com.example.mymechanic.model.AcceptAssignment;
import com.example.mymechanic.model.AssignmentDecision;
import com.example.mymechanic.repository.AcceptAssignmentRepository;
import com.example.mymechanic.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
@RequiredArgsConstructor
@Slf4j
public class AssignmentServiceImpl implements AssignmentService {
    private final AcceptAssignmentRepository assignmentRepository;
    private final WebSocketSender webSocketSender;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    public void notifyNewAssignment(AssignmentMessage message) {
        log.info("New AcceptAssignment!!");
        log.info("AcceptAssignment:{}", message.getAssignmentId());
        System.out.println(message);

    }

    @Override
    public AssignmentDecision promptMechanic(AssignmentMessage message) {
        System.out.println("Do you accept AcceptAssignment with id :" + message.getMechanicId() + "? (y/n)");
        Scanner scanner = new Scanner(System.in);
        String decision = scanner.nextLine();

        AssignmentDecision assignmentDecision = "y".equalsIgnoreCase(decision)
                ? AssignmentDecision.ACCEPTED
                : AssignmentDecision.REJECTED;
        String note = null;
        if (assignmentDecision == AssignmentDecision.REJECTED) {
            System.out.println("Please enter reason for rejection:");
            note = scanner.nextLine();
        }
        eventPublisher.publishEvent(new AssignmentDecisionEvent(message, assignmentDecision, note));
        return assignmentDecision;
    }

    @EventListener
    public void handleAssignmentDecision(AssignmentDecisionEvent event) {
        AssignmentMessage message = event.getMessage();
        AssignmentDecision decision = event.getDecision();
        if (decision == AssignmentDecision.ACCEPTED) {
            acceptAssignment(message);
        } else if (decision == AssignmentDecision.REJECTED) {
            rejectAssignment(message, event.getNote());
        }
    }

    @Override
    public void acceptAssignment(AssignmentMessage message) {
        AcceptAssignment acceptAssignment = AcceptAssignment.builder()
                .repairOrderId(message.getRepairOrderId())
                .mechanicId(message.getMechanicId())
                .status("ASSIGNED")
                .startDate(message.getStartDate())
                .endDate(message.getEndDate())
                .plannedServices(message.getPlannedServices())
                .plannedItems(message.getPlannedItems())
                .build();
        AcceptAssignment savedAssignment = assignmentRepository.save(acceptAssignment);
        log.info(" Assignment saved:{}", savedAssignment.getAssignmentId());
        AssignmentDecisionMessage decisionMessage = AssignmentDecisionMessage.builder()
                .assignmentId(message.getAssignmentId())
                .mechanicId(savedAssignment.getMechanicId())
                .assignmentDecision(AssignmentDecision.ACCEPTED)
                .note(" Assignment ")
                .build();
        webSocketSender.send("/app/assignment/decision", decisionMessage);


    }

    @Override
    public void rejectAssignment(AssignmentMessage message, String note) {
        AssignmentDecisionMessage decisionMessage = AssignmentDecisionMessage.builder()
                .assignmentId(message.getAssignmentId())
                .mechanicId(message.getMechanicId())
                .assignmentDecision(AssignmentDecision.REJECTED)
                .note(note)
                .build();
        webSocketSender.send("/app/assignment/decision", decisionMessage);
    }
}
