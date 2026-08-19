package com.taraya.todo.mapper;

import com.taraya.todo.dto.TaskRequest;
import com.taraya.todo.dto.TaskResponse;
import com.taraya.todo.model.Task;

public class TaskMapper {

    public static Task toTask(TaskRequest taskRequest) {
        return Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .build();
    }

    public static TaskResponse toTaskResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .build();
    }
}
