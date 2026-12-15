package com.example.slow.task;

/** Thrown when a task does not exist or is not owned by the caller. */
public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String id) {
        super("Task not found: " + id);
    }
}
