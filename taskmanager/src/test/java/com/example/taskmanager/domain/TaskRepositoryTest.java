package com.example.taskmanager.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

// Every implementation of TaskRepository can reuse these contract tests.
public abstract class TaskRepositoryTest {
    private TaskRepository repository;

    protected abstract TaskRepository createRepository();

    @BeforeEach
    protected void setUp() {
        repository = createRepository();
    }

    @Test
    protected void shouldSaveAndReturnTask() {
        Task task = new Task("Study Spring Boot", Optional.empty());

        Task saved = repository.save(task);

        assertNotNull(saved);
        assertEquals(task.getId(), saved.getId());
        assertEquals(task.getTitle(), saved.getTitle());
    }

    @Test
    protected void shouldFindTaskById() {
        Task task = new Task("Write tests", Optional.of("Use JUnit"));
        repository.save(task);

        Task found = repository.findById(task.getId()).orElseThrow();

        assertEquals(task.getId(), found.getId());
        assertEquals(task.getTitle(), found.getTitle());
        assertEquals(task.getDescription(), found.getDescription());
        assertEquals(task.getStatus(), found.getStatus());
    }

    @Test
    protected void shouldReturnEmptyWhenTaskDoesNotExist() {
        assertTrue(repository.findById(new TaskId()).isEmpty());
    }

    @Test
    protected void shouldFindAllTasks() {
        Task first = new Task("First task", Optional.empty());
        Task second = new Task("Second task", Optional.empty());
        repository.save(first);
        repository.save(second);

        List<TaskId> ids = repository.findAll().stream()
                .map(Task::getId)
                .toList();

        assertEquals(2, ids.size());
        assertTrue(ids.containsAll(List.of(first.getId(), second.getId())));
    }

    @Test
    protected void shouldReturnEmptyListWhenRepositoryIsEmpty() {
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    protected void shouldUpdateTaskWithSameId() {
        Task task = new Task("Original title", Optional.empty());
        repository.save(task);

        Task updated = new Task("Updated title", Optional.of("New description"));
        updated.setId(task.getId());
        updated.setStatus(TaskStatus.COMPLETED);
        repository.save(updated);

        Task found = repository.findById(task.getId()).orElseThrow();
        assertEquals("Updated title", found.getTitle());
        assertEquals(Optional.of("New description"), found.getDescription());
        assertEquals(TaskStatus.COMPLETED, found.getStatus());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    protected void shouldDeleteOnlyRequestedTask() {
        Task task = new Task("Delete me", Optional.empty());
        Task other = new Task("Keep me", Optional.empty());
        repository.save(task);
        repository.save(other);

        repository.delete(task.getId());

        assertTrue(repository.findById(task.getId()).isEmpty());
        assertTrue(repository.findById(other.getId()).isPresent());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    protected void shouldIgnoreDeletingUnknownTask() {
        assertDoesNotThrow(() -> repository.delete(new TaskId()));
        assertTrue(repository.findAll().isEmpty());
    }
}
