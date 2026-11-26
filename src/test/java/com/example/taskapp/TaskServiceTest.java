package com.example.taskapp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    @Test void createToggleDelete() {
        TaskService s = new TaskService();
        Task t = s.create("Test");
        assertEquals(1, s.findAll().size());
        assertTrue(s.toggle(t.id()).get().done());
        assertTrue(s.delete(t.id()));
        assertTrue(s.findAll().isEmpty());
    }
}
