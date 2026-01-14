package com.teay.task;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Create a new Task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task created successfully"),
    })
    @PostMapping(value = "/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskRequest request){
       Task createdTask = taskService.createTask(request);
       return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @Operation(summary = "Fetch All Users Task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tasks Fetched Successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping(value ="/users/{id}/tasks")
    public ResponseEntity<List<Task>> listAllUserTask(@PathVariable Long id){
        List<Task> tasks = taskService.findAllUserTask(id);
        return ResponseEntity.ok(tasks);
    }
    @Operation(summary = "Update Task Status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tasks Status Updated Successfully"),
            @ApiResponse(responseCode = "404", description = "Task does not exist")
    })
    @PutMapping(value="/tasks/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(@PathVariable Long id){
        return ResponseEntity.ok(taskService.updateTask(id));
    }
    @Operation(summary = "Delete User Task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tasks Deleted Successfully"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @DeleteMapping(value="/tasks/{id}")
    public ResponseEntity deleteTask (@PathVariable Long id){
       return ResponseEntity.ok(taskService.deleteTask(id));
    }
}
