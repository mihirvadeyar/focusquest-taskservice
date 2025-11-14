package com.focusquest.taskservice.util;

import com.focusquest.taskservice.model.Task;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class TaskUtil {

    public static <E extends Enum<E>> List<String> getEnumValues(Class<E> enumClass) {
        return Arrays.stream(enumClass.getEnumConstants())
                .map(Enum::name)
                .toList();
    }

    /** Helper method to compute the next due date based on lastCompletedDate and frequency */
    public static LocalDate calculateNextDueDate(Task task) {
        return switch (task.getFrequency()) {
            case DAILY -> task.getLastCompletedDate().plusDays(1);
            case WEEKLY -> task.getLastCompletedDate().plusWeeks(1);
            case MONTHLY -> task.getLastCompletedDate().plusMonths(1);
            default -> task.getLastCompletedDate();
        };
    }
}
