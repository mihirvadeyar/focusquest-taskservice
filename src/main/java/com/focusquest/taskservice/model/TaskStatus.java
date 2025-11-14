package com.focusquest.taskservice.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum TaskStatus {
    PENDING(false),
    COMPLETED(true),
    PAST_DUE(false),
    PARTIALLY_COMPLETED(true);

    private final boolean completed;

    TaskStatus(boolean completed) {
        this.completed = completed;
    }

    public boolean isCompleted() {
        return completed;
    }
}
