package com.example.demo_1.Controller;

import com.example.demo_1.Model.dto.CreateTaskDTO;
import com.example.demo_1.Model.dto.UpdateTaskDTO;
import com.example.demo_1.Service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import com.example.demo_1.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Integer id) {
        return taskService.getById(id);
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody CreateTaskDTO task) {
        Map<String, String> errorMap = task.validate();
        if (!errorMap.isEmpty()) {
            return ResponseEntity.badRequest().body(errorMap);
        }
        taskService.create(task);
        return ResponseEntity.ok().body(null);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Integer id, @RequestBody UpdateTaskDTO task) {
        Map<String, String> errorMap = task.validate();
        if (!errorMap.isEmpty()) {
            return ResponseEntity.badRequest().body(errorMap);
        }
        taskService.update(id, task);
        return ResponseEntity.ok().body(null);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Integer id) {
        taskService.delete(id);
    }

    @GetMapping("")
    public Page<Task> getTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return taskService.paginate(pageable);
    }
}
