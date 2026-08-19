package com.taraya.todo.service;

import java.util.List;

import com.taraya.todo.dto.TaskRequest;
import com.taraya.todo.dto.TaskResponse;

public interface TaskService {
    List<TaskResponse> getAllTasks();

    TaskResponse getTaskById(Long id);

    TaskResponse createTask(TaskRequest taskRequest);

    TaskResponse updateTask(Long id, TaskRequest taskRequest);

    void deleteTask(Long id);
}
