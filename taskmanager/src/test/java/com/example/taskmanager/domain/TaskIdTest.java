package com.example.taskmanager.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskIdTest {
    @Test
    void shouldGenerateUniqueIds() {
        TaskId first = new TaskId();
        TaskId second = new TaskId();

        assertNotNull(first.id());
        assertNotEquals(first, second);
    }

    @Test
    void shouldUseProvidedUuidAndCompareByValue() {
        UUID uuid = UUID.randomUUID();

        TaskId first = new TaskId(uuid);
        TaskId second = new TaskId(uuid);

        assertEquals(uuid, first.id());
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldRejectNullUuid() {
        assertThrows(IllegalArgumentException.class, () -> new TaskId(null));
    }
}
