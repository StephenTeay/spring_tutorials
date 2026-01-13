package com.teay.task;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
private final TaskService taskService;


    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping(value = "/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskRequest request){
       Task createdTask = taskService.createTask(request);
       return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping(value ="/users/{id}/tasks")
    public ResponseEntity<List<Task>> listAllUserTask(@PathVariable Long id){
        List<Task> tasks = taskService.findAllUserTask(id);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping(value="/tasks/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(@PathVariable Long id){
        return ResponseEntity.ok(taskService.updateTask(id));
    }
}
