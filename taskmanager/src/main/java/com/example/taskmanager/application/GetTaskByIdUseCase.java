package com.example.taskmanager.application;

import com.example.taskmanager.application.output.TaskOutput;
import com.example.taskmanager.domain.TaskId;
import com.example.taskmanager.domain.TaskNotFoundException;
import com.example.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {
    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(TaskId id) {
        return repository.findById(id).map(TaskOutput::from).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
