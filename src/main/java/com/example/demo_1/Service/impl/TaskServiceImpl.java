package com.example.demo_1.Service.impl;



import com.example.demo_1.Model.dto.CreateTaskDTO;
import com.example.demo_1.Model.dto.UpdateTaskDTO;
import com.example.demo_1.Responsitory.TaskRepository;
import com.example.demo_1.Service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.demo_1.Model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.server.ResponseStatusException;


import java.time.LocalDateTime;


@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task getById(Integer id) {
        return taskRepository.findById(id).orElse(null);
    }

    @Override
    public void create(CreateTaskDTO data) {
        Assert.notNull(data, "cannot be null");

        Task newTask = convertFrom(data);
        taskRepository.save(newTask);
    }

    public Task convertFrom(CreateTaskDTO data) {
        Task task = new Task();
        task.setRequirementName(data.getRequirementName());
        task.setTaskTypeId(data.getTaskTypeId());
        task.setDate(data.getDate());
        task.setPlanFrom(data.getPlanFrom());
        task.setPlanTo(data.getPlanTo());
        task.setAssignee(data.getAssignee());
        task.setReviewer(data.getReviewer());
        return task;
    }

    @Override
    public void update(Integer id, UpdateTaskDTO data) {
        Assert.notNull(id, "ID không được null");
        Assert.notNull(data, "Dữ liệu không được null");

        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task không tồn tại"));

        // Giả sử bạn đã có các setter
        existing.setRequirementName(data.getRequirementName());
        existing.setTaskTypeId(data.getTaskTypeId());
        existing.setDate(data.getDate());
        existing.setPlanFrom(data.getPlanFrom());
        existing.setPlanTo(data.getPlanTo());
        existing.setAssignee(data.getAssignee());
        existing.setReviewer(data.getReviewer());
        existing.setUpdatedAt(LocalDateTime.now());

        taskRepository.save(existing);
    }


    @Override
    public void delete(Integer id) {
        Assert.notNull(id, "id cannot be null");

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        taskRepository.delete(task);
    }

    @Override
    public Page<Task> paginate(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }
}
