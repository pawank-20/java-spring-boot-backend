package com.example.slow.task;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    private void validateId(String id) {
        if (id == null || !id.matches("[0-9a-fA-F]{24}")) {
            throw new InvalidTaskIdException(id);
        }
    }

    public Task create(String title, String priority, String ownerUsername) {
        // MongoDB generates the ID when save() inserts the document.
        Task savedTask = taskRepository.save(new Task(null, title, priority, ownerUsername));
        log.info("Created task with id {}", savedTask.id);
        return savedTask;
    }

    public List<Task> findAll(String ownerUsername) {
        return taskRepository.findAllByOwnerUsername(ownerUsername);
    }

    /** @throws InvalidTaskIdException if the id is malformed
     *  @throws TaskNotFoundException if no task with this id belongs to the owner */
    public Task findById(String id, String ownerUsername) {
        validateId(id);
        return taskRepository
                .findByIdAndOwnerUsername(id, ownerUsername)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task update(String id, String title, String priority, String ownerUsername) {
        Task task = findById(id, ownerUsername);
        task.title = title;
        task.priority = priority;
        return taskRepository.save(task);
    }

    public void delete(String id, String ownerUsername) {
        taskRepository.delete(findById(id, ownerUsername));
    }
}
