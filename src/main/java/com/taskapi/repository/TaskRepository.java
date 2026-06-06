package com.taskapi.repository;

import com.taskapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(Task.Status status);
    List<Task> findByPriority(Task.Priority priority);
    List<Task> findByAssignedToIgnoreCase(String assignedTo);

    @Query("SELECT t FROM Task t WHERE t.dueDate < :today AND t.status != 'DONE' AND t.status != 'CANCELLED'")
    List<Task> findOverdueTasks(LocalDate today);

    List<Task> findByTitleContainingIgnoreCase(String keyword);
    long countByStatus(Task.Status status);
}
