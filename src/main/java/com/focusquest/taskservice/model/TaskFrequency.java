package com.focusquest.taskservice.model;

public enum TaskFrequency {
    ONCE(false),
    DAILY(true),
    WEEKLY(true),
    MONTHLY(true);

    private final boolean recurring;

    TaskFrequency(boolean recurring) {
        this.recurring = recurring;
    }

    public boolean isRecurring() {
        return recurring;
    }
}

