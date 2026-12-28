package com.example.tasktracker.service;

import com.example.tasktracker.Task;
import com.example.tasktracker.TaskRequest;
import com.example.tasktracker.TaskValidator;
import com.example.tasktracker.ValidationException;
import com.example.tasktracker.repository.TaskRepository;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> findAll() {
        return repository.findAll();
    }

    public Optional<Task> findById(String id) {
        return repository.findById(id);
    }

    public Task create(TaskRequest request) throws ValidationException {
        TaskValidator.validate(request);
        return repository.create(request);
    }

    public Optional<Task> update(String id, TaskRequest request) throws ValidationException {
        TaskValidator.validate(request);
        return repository.update(id, request);
    }

    public boolean delete(String id) {
        return repository.delete(id);
    }
}
