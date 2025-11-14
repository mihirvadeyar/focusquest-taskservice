package com.focusquest.taskservice.model;

import java.util.List;

public class EnumResponse {

    private List<String> taskStatusList;

    private List<String> taskCategoryList;

    private List<String> taskFrequencyList;

    public List<String> getTaskStatusList() {
        return taskStatusList;
    }

    public void setTaskStatusList(List<String> taskStatusList) {
        this.taskStatusList = taskStatusList;
    }

    public List<String> getTaskCategoryList() {
        return taskCategoryList;
    }

    public void setTaskCategoryList(List<String> taskCategoryList) {
        this.taskCategoryList = taskCategoryList;
    }

    public List<String> getTaskFrequencyList() {
        return taskFrequencyList;
    }

    public void setTaskFrequencyList(List<String> taskFrequencyList) {
        this.taskFrequencyList = taskFrequencyList;
    }
}
