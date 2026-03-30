package com.vti.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vti.dto.ProjectDto;
import com.vti.dto.UserDto;
import com.vti.entity.Task;
import com.vti.entity.TaskStatus;
import com.vti.exception.ResourceNotFoundException;
import com.vti.feignclient.ProjectFeignClient;
import com.vti.feignclient.UserFeignClient;
import com.vti.form.TaskFormForCreating;
import com.vti.form.TaskFormForUpdate;
import com.vti.reponsitory.ITaskReponsitory;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class TaskService implements ITaskService {

    @Autowired
    public ITaskReponsitory taskReponsitory;

    @Autowired
    private UserFeignClient userFeignClient;

    @Autowired
    private ProjectFeignClient projectFeignClient;

    @Override
    public List<Task> getAllTask() {
       return taskReponsitory.findAll();
    }

    @Override
    public Task getAllTaskById(Short id) {
        // TODO Auto-generated method stub
        return taskReponsitory.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
    }

    @Override
    public Task createTask(TaskFormForCreating form) {
        Task task = new Task();


        short userID = form.getUserID();
        short projectID = form.getProjectsID();

        // Sử dụng Feign lấy dư liệu User từ UserService
        UserDto userResponseEntity = userFeignClient.getUserById(userID);
        ProjectDto projectResponseEntity = projectFeignClient.getProjectById(projectID);
        System.out.println("Response From Feignclient Department Info **********************");
        System.out.println("Response From Feignclient Department Info **********************");
        System.out.println(userResponseEntity);
        System.out.println(projectResponseEntity);


        // User user = new User();
        // user.setId(userResponseEntity.getBody().getId());
        // user.setUsername(userResponseEntity.getBody().getUsername());

        UserDto userDto = userFeignClient.getUserById(userID);
        ProjectDto projectDto = projectFeignClient.getProjectById(projectID);
            
         if (userDto == null) {
        throw new RuntimeException("User not found");
        }

        if (projectDto == null) {
        throw new RuntimeException("Project not found");
        }

        task.setTitle(form.getTitle());
        task.setDescription(form.getDescription());
        task.setDueDate(form.getDueDate());
        task.setStatus(TaskStatus.TODO);
        task.setUserID(userID);
        task.setProjectsID(projectID);
        task.setCreatedAt(form.getCreatedAt());

        Task taskNew = taskReponsitory.save(task);

        return taskNew;
    }

    @Override
    public Task updateTask(short id, TaskFormForUpdate formUpdate, HttpServletRequest request) {
        String role = request.getHeader("role");
        Short currentUserId = Short.parseShort(request.getHeader("userId"));

        Task task = taskReponsitory.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        // ===== USER =====
        if ("USER".equals(role)) {

            // chỉ sửa task của mình
            if (!task.getUserID().equals(currentUserId.shortValue())) {
                throw new RuntimeException("Không phải task của bạn");
            }

            // chỉ update status
            task.setStatus(formUpdate.getStatus());
        }

        // ===== MANAGER / ADMIN =====
        else {
            task.setTitle(formUpdate.getTitle());
            task.setDescription(formUpdate.getDescription());
            task.setStatus(formUpdate.getStatus());
            task.setDueDate(formUpdate.getDueDate());
        }

        return taskReponsitory.save(task);
    }

    @Override
    public void deleteTask(short id, HttpServletRequest request) {
        String role = request.getHeader("role");

        if ("USER".equals(role)) {
            throw new RuntimeException("User không được xóa task");
        }
        taskReponsitory.deleteById(id);
    }

}
