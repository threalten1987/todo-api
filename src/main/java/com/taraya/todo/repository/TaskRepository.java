package com.taraya.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taraya.todo.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
