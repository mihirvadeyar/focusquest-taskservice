package com.focusquest.taskservice.controller;

import com.focusquest.taskservice.model.*;
import com.focusquest.taskservice.service.TaskService;
import com.focusquest.taskservice.translator.TaskTranslator;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/task")
public class TaskController {
    @Autowired
    private TaskService taskService;

    public TaskController(){
    }



    @PostMapping("/user/create")
    public Task createTask(@RequestBody TaskRequest taskRequest, HttpServletRequest request) {
        String userEmail = request.getAttribute("userEmail").toString();
        Task taskToCreate = TaskTranslator.translateTaskRequest(taskRequest, userEmail);
        Task createdTask = taskService.createTask(taskToCreate);
        return createdTask;
    }

    @GetMapping("/user/get")
    public List<Task> getAllTasks(HttpServletRequest request){
        String userEmail = request.getAttribute("userEmail").toString();
        List<Task> tasks = taskService.getTasksForUser(userEmail);
        return tasks;
    }

    @GetMapping("/user/enums")
    public EnumResponse getEnums(HttpServletRequest request){
        return taskService.getEnums();

    }

    @PostMapping("/user/complete")
    public Task completeTask(@RequestBody TaskCompletionRequest taskCompletionRequest, HttpServletRequest request){
        Task completedTask = taskService.completeTask(taskCompletionRequest);
        TaskLog taskLog = TaskTranslator.createTaskCompletionLog(taskCompletionRequest, completedTask);
        taskService.logTaskCompletion(taskLog);

        return completedTask;
    }

}
