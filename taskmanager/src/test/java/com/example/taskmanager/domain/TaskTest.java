package com.example.taskmanager.domain;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test
    void shouldCreatePendingTaskWithDescription() {
        Task task = new Task("Study Spring Boot", Optional.of("Review the course"));

        assertNotNull(task.getId());
        assertEquals("Study Spring Boot", task.getTitle());
        assertEquals(Optional.of("Review the course"), task.getDescription());
        assertEquals(TaskStatus.PENDING, task.getStatus());
    }

    @Test
    void shouldCreateTaskWithoutDescription() {
        Task task = new Task("Write tests", Optional.empty());

        assertTrue(task.getDescription().isEmpty());
        assertEquals(TaskStatus.PENDING, task.getStatus());
    }

    @Test
    void shouldRejectNullTitle() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Task(null, Optional.empty()));

        assertEquals("Title must not be null", exception.getMessage());
    }

    @Test
    void shouldChangeTaskStatus() {
        Task task = new Task("Write tests", Optional.empty());

        task.setStatus(TaskStatus.IN_PROGRESS);
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());

        task.setStatus(TaskStatus.COMPLETED);
        assertEquals(TaskStatus.COMPLETED, task.getStatus());
    }
}
