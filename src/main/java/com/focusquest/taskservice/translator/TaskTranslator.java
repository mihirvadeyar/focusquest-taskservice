package com.focusquest.taskservice.translator;

import com.focusquest.taskservice.model.*;
import com.focusquest.taskservice.util.TaskUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskTranslator {

    public static Task translateTaskRequest(TaskRequest taskRequest, String userEmail){
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setCategory(taskRequest.getCategory());
        task.setDescription(taskRequest.getDescription());
        task.setFrequency(taskRequest.getFrequency());
        task.setCreatedAt(LocalDateTime.now());
        task.setStatus(TaskStatus.PENDING);
        task.setUserEmail(userEmail);
        return task;
    }

    public static EnumResponse createEnumResponse(){
        EnumResponse enumResponse = new EnumResponse();

        enumResponse.setTaskStatusList(TaskUtil.getEnumValues(TaskStatus.class));
        enumResponse.setTaskCategoryList(TaskUtil.getEnumValues(TaskCategory.class));
        enumResponse.setTaskFrequencyList(TaskUtil.getEnumValues(TaskFrequency.class));

        return enumResponse;
    }

    public static TaskLog createTaskCompletionLog(TaskCompletionRequest taskCompletionRequest, Task task){
        TaskLog taskLog = new TaskLog();
        taskLog.setTaskId(task.getId());
        taskLog.setCreatedAt(LocalDateTime.now());
        taskLog.setDateCompleted(LocalDate.now());
        taskLog.setUserEmail(task.getUserEmail());
        taskLog.setTimeSpent(taskCompletionRequest.getTimeSpent());
        taskLog.setStreak(task.getStreak());
        taskLog.setNotes(taskCompletionRequest.getNotes());
        return taskLog;
    }

}
