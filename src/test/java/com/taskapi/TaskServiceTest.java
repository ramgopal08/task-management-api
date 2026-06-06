package com.taskapi;

import com.taskapi.exception.ResourceNotFoundException;
import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;
import com.taskapi.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task sampleTask;

    @BeforeEach
    void setUp() {
        sampleTask = new Task();
        sampleTask.setId(1L);
        sampleTask.setTitle("Test Task");
        sampleTask.setPriority(Task.Priority.HIGH);
        sampleTask.setStatus(Task.Status.TODO);
    }

    @Test
    void getAllTasks_ReturnsAllTasks() {
        when(taskRepository.findAll()).thenReturn(List.of(sampleTask));
        List<Task> result = taskService.getAllTasks();
        assertEquals(1, result.size());
        assertEquals("Test Task", result.get(0).getTitle());
    }

    @Test
    void getTaskById_ValidId_ReturnsTask() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));
        Task result = taskService.getTaskById(1L);
        assertNotNull(result);
        assertEquals("Test Task", result.getTitle());
    }

    @Test
    void getTaskById_InvalidId_ThrowsException() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(99L));
    }

    @Test
    void createTask_SavesAndReturnsTask() {
        when(taskRepository.save(sampleTask)).thenReturn(sampleTask);
        Task result = taskService.createTask(sampleTask);
        assertNotNull(result);
        assertEquals("Test Task", result.getTitle());
        verify(taskRepository, times(1)).save(sampleTask);
    }

    @Test
    void deleteTask_ValidId_DeletesTask() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));
        taskService.deleteTask(1L);
        verify(taskRepository, times(1)).delete(sampleTask);
    }

    @Test
    void updateStatus_ValidId_UpdatesStatus() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));
        when(taskRepository.save(any(Task.class))).thenReturn(sampleTask);
        Task result = taskService.updateStatus(1L, Task.Status.DONE);
        assertEquals(Task.Status.DONE, result.getStatus());
    }
}
