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
import com.vti.dto.UserDto;
import com.vti.entity.Project;
import com.vti.feignclient.UserFeignClient;
import com.vti.form.ProjectFormForCreating;
import com.vti.form.ProjectFormForUpdate;
import com.vti.service.IProjectService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping(value = "api/v1/projects")
@CrossOrigin("*")
public class ProjectController {


    @Autowired
    private IProjectService projectService;

    @Autowired
	private ModelMapper modelMapper;

    @Autowired
    private UserFeignClient userFeignClient;



@GetMapping
public ResponseEntity<?> getAllProject() {

    List<Project> listProject = projectService.getAllProject();
    List<ProjectDto> listProjectDtos = new ArrayList<>();

    for (Project project : listProject) {

        // 👇 gọi User Service
        UserDto user = userFeignClient.getUserById(project.getCreatedBy().shortValue());

        ProjectDto projectDto = new ProjectDto();
        projectDto.setId(project.getProjectId());
        projectDto.setName(project.getName());
        projectDto.setDescription(project.getDescription());
        projectDto.setStartDate(project.getStartDate());
        projectDto.setEndDate(project.getEndDate());
        projectDto.setCreatedAt(project.getCreatedAt());

        // 👇 gán cả user
        projectDto.setCreatedBy(user);

        listProjectDtos.add(projectDto);
    }

    return new ResponseEntity<>(listProjectDtos, HttpStatus.OK);
}


    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getAllProjectById(@PathVariable(name = "id") Short id) {
 
    Project project = projectService.getAllProjectById(id);
    UserDto user = userFeignClient.getUserById(project.getCreatedBy());

  
    ProjectDto projectDto = new ProjectDto();
    projectDto.setId(project.getProjectId());
    projectDto.setName(project.getName());
    projectDto.setDescription(project.getDescription());
    projectDto.setStartDate(project.getStartDate());
    projectDto.setEndDate(project.getEndDate());
    projectDto.setCreatedAt(project.getCreatedAt());
    projectDto.setCreatedBy(user);

    return new ResponseEntity<>(projectDto, HttpStatus.OK);

    }


    @PostMapping
    public ResponseEntity<?> createProject(@RequestBody ProjectFormForCreating form) {
        
        Project project = projectService.createProject(form);

        return new ResponseEntity<Project>(project, HttpStatus.CREATED);
        
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateProject(@Valid @RequestBody ProjectFormForUpdate formUpdate, @PathVariable(name = "id") @NotNull(message = "Id không được để trống") @Positive(message = "Id phải > 0") short id) {
        Project project = projectService.updateProject(id, formUpdate);

        return new ResponseEntity<>(project, HttpStatus.OK);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteProject( @PathVariable(name = "id") @NotNull(message = "Id không được để trống") @Positive(message = "Id phải > 0") short id){
        projectService.deleteProject(id);
        return new ResponseEntity<String>("Delete successfully!", HttpStatus.OK);
    }
}
