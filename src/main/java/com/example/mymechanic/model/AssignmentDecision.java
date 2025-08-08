package com.example.mymechanic.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public enum AssignmentDecision {
    ACCEPTED(1),
    REJECTED(0);
    private int value;

    AssignmentDecision(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
