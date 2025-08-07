package com.example.demo_1.Service;

import com.example.demo_1.Model.dto.CreateTaskDTO;
import com.example.demo_1.Model.dto.UpdateTaskDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.demo_1.Model.Task;


public interface TaskService {

    public Page<Task> paginate(Pageable pageable);

    public Task getById(Integer id);

    public void create(CreateTaskDTO data);

    public void update(Integer id, UpdateTaskDTO data);

    public void delete(Integer id);
}
