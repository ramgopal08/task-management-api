package com.taskapi.service;

import com.taskapi.exception.ResourceNotFoundException;
import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() { return taskRepository.findAll(); }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    public Task createTask(Task task) { return taskRepository.save(task); }

    public Task updateTask(Long id, Task updated) {
        Task existing = getTaskById(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setPriority(updated.getPriority());
        existing.setStatus(updated.getStatus());
        existing.setDueDate(updated.getDueDate());
        existing.setAssignedTo(updated.getAssignedTo());
        return taskRepository.save(existing);
    }

    public Task updateStatus(Long id, Task.Status status) {
        Task task = getTaskById(id);
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.delete(getTaskById(id));
    }

    public List<Task> getByStatus(Task.Status status) { return taskRepository.findByStatus(status); }
    public List<Task> getByPriority(Task.Priority priority) { return taskRepository.findByPriority(priority); }
    public List<Task> getOverdueTasks() { return taskRepository.findOverdueTasks(LocalDate.now()); }
    public List<Task> searchTasks(String keyword) { return taskRepository.findByTitleContainingIgnoreCase(keyword); }

    public Map<String, Long> getStats() {
        return Map.of(
            "total", taskRepository.count(),
            "todo", taskRepository.countByStatus(Task.Status.TODO),
            "inProgress", taskRepository.countByStatus(Task.Status.IN_PROGRESS),
            "done", taskRepository.countByStatus(Task.Status.DONE)
        );
    }
}
