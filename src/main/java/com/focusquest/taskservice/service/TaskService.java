package com.focusquest.taskservice.service;

import com.focusquest.taskservice.model.*;
import com.focusquest.taskservice.repository.TaskLogRepository;
import com.focusquest.taskservice.repository.TaskRepository;
import com.focusquest.taskservice.translator.TaskTranslator;
import com.focusquest.taskservice.util.TaskUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskLogRepository taskLogRepository;
    public Task createTask(Task task) {
        Task createdTask = taskRepository.save(task);
        return createdTask;
    }

    public List<Task> getTasksForUser(String userEmail) {
        List<Task> tasks = taskRepository.findByUserEmail(userEmail);
        refreshRecurringTasks(tasks);
        return tasks;
    }

    public EnumResponse getEnums() {
        return TaskTranslator.createEnumResponse();
    }

    public void refreshRecurringTasks(List<Task> tasks) {
        List<Task> tasksToUpdate = tasks.stream()
                .filter(task -> task.getFrequency().isRecurring() && task.getStatus().isCompleted())
                .filter(task -> !LocalDate.now().isBefore(TaskUtil.calculateNextDueDate(task)))
                .peek(task -> task.setStatus(TaskStatus.PENDING))
                .toList();

        if (!tasksToUpdate.isEmpty()) {
            taskRepository.saveAll(tasksToUpdate);
        }
    }

    public Task completeTask(TaskCompletionRequest taskCompletionRequest){
        Task taskToComplete = taskRepository.findById(taskCompletionRequest.getTaskId())
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if(taskToComplete.getLastCompletedDate() == null || !LocalDate.now().isAfter(TaskUtil.calculateNextDueDate(taskToComplete)))
            taskToComplete.setStreak(taskToComplete.getStreak() + 1);
        taskToComplete.setStatus(taskCompletionRequest.getTaskStatus());
        taskToComplete.setLastCompletedDate(LocalDate.now());

        return taskRepository.save(taskToComplete);
    }

    public TaskLog logTaskCompletion(TaskLog taskLog){
        return taskLogRepository.save(taskLog);

    }
}
