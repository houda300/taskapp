package com.example.taskapp;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    public List<Task> findAll() {
        return tasks.values().stream().sorted(Comparator.comparing(Task::id)).toList();
    }
    public Task create(String title) {
        long id = seq.incrementAndGet();
        Task t = new Task(id, title, false);
        tasks.put(id, t);
        return t;
    }
    public Optional<Task> toggle(Long id) {
        return Optional.ofNullable(tasks.computeIfPresent(id, (k, t) -> new Task(k, t.title(), !t.done())));
    }
    public boolean delete(Long id) { return tasks.remove(id) != null; }
}
