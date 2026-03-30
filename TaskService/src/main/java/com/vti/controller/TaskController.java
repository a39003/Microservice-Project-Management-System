package com.vti.controller;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vti.dto.ProjectDto;
import com.vti.dto.TaskDto;
import com.vti.dto.UserDto;
import com.vti.entity.Task;
import com.vti.feignclient.ProjectFeignClient;
import com.vti.feignclient.UserFeignClient;
import com.vti.form.TaskFormForCreating;
import com.vti.form.TaskFormForUpdate;
import com.vti.rabbitmqClient.service.RabbitMQSender;
import com.vti.service.ITaskService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping(value = "api/v1/tasks")
@CrossOrigin("*")
public class TaskController {

    @Autowired
    private ITaskService taskService;

    @Autowired
	private ModelMapper modelMapper;

    @Autowired
    private UserFeignClient userFeignClient;

    @Autowired
    private ProjectFeignClient projectFeignClient;

    @Autowired
    private RabbitMQSender rabbitMQSender;


@GetMapping
public ResponseEntity<?> getAllTask() {

    List<Task> listTask = taskService.getAllTask();
    List<TaskDto> listTaskDtos = new ArrayList<>();

    for (Task task : listTask) {

        // gọi User Service
        UserDto user = userFeignClient.getUserById(task.getUserID().shortValue());
        ProjectDto project = projectFeignClient.getProjectById(task.getProjectsID().shortValue());



        TaskDto taskDto = new TaskDto();
        taskDto.setTaskId(task.getTasksID());
        taskDto.setTitle(task.getTitle());
        taskDto.setDescription(task.getDescription());
        taskDto.setStatus(task.getStatus());
        taskDto.setDueDate(task.getDueDate());
        taskDto.setCreatedAt(task.getCreatedAt());


        taskDto.setUserId(user);
        taskDto.setProject(project);

        listTaskDtos.add(taskDto);
    }

    return new ResponseEntity<>(listTaskDtos, HttpStatus.OK);
}


    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getAllTaskById(@PathVariable(name = "id") Short id) {
 
    Task task = taskService.getAllTaskById(id);
    UserDto user = userFeignClient.getUserById(task.getUserID());
    ProjectDto project = projectFeignClient.getProjectById(task.getProjectsID());

  
    TaskDto taskDto = new TaskDto();
    taskDto.setTaskId(task.getTasksID());
    taskDto.setTitle(task.getTitle());
    taskDto.setDescription(task.getDescription());
    taskDto.setStatus(task.getStatus());
    taskDto.setDueDate(task.getDueDate());
    taskDto.setCreatedAt(task.getCreatedAt());
    taskDto.setUserId(user);
    taskDto.setProject(project);

    return new ResponseEntity<>(taskDto, HttpStatus.OK);

    }


    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody TaskFormForCreating form) {
        
        Task task = taskService.createTask(form);

        rabbitMQSender.sendTaskCreatedEvent(task);

        return new ResponseEntity<Task>(task, HttpStatus.CREATED);
        
    }


    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateTask(@Valid @RequestBody TaskFormForUpdate formUpdate, HttpServletRequest request, @PathVariable(name = "id") @NotNull(message = "Id không được để trống") @Positive(message = "Id phải > 0") short id) {
        Task task = taskService.updateTask(id, formUpdate, request);

        return new ResponseEntity<>(task, HttpStatus.OK);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteTask( HttpServletRequest request, @PathVariable(name = "id") @NotNull(message = "Id không được để trống") @Positive(message = "Id phải > 0") short id){
        taskService.deleteTask(id, request);
        return new ResponseEntity<String>("Delete successfully!", HttpStatus.OK);
    }

}
