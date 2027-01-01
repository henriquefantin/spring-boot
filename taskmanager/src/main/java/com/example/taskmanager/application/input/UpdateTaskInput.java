package com.example.taskmanager.application.input;

import com.example.taskmanager.domain.TaskStatus;

import java.util.Optional;

public record UpdateTaskInput(
        Optional<String> title,
        Optional<String> description,
        Optional<TaskStatus> status
) {

}
