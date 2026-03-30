package com.vti.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;


import com.vti.dto.UserDto;
import com.vti.entity.Project;

import com.vti.exception.ResourceNotFoundException;
import com.vti.feignclient.UserFeignClient;
import com.vti.form.ProjectFormForCreating;
import com.vti.form.ProjectFormForUpdate;
import com.vti.repository.IProjectRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class ProjectService implements IProjectService {

    @Autowired
    private IProjectRepository projectRepository;

    @Autowired
    private UserFeignClient userFeignClient;





    @Override
    public List<Project> getAllProject() {
       
       return projectRepository.findAll();
    }

    @Override
    public Project getAllProjectById(Short id) {
        // TODO Auto-generated method stub
        return projectRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
    }

    @Override
    public Project createProject(ProjectFormForCreating form) {
        Project project = new Project();


        short userID = form.getCreatedBy();

        // Sử dụng Feign lấy dư liệu User từ UserService
        UserDto userResponseEntity = userFeignClient.getUserById(userID);
        System.out.println("Response From Feignclient Department Info **********************");
        System.out.println("Response From Feignclient Department Info **********************");
        System.out.println(userResponseEntity);


        // User user = new User();
        // user.setId(userResponseEntity.getBody().getId());
        // user.setUsername(userResponseEntity.getBody().getUsername());

        UserDto userDto = userFeignClient.getUserById(userID);
            
         if (userDto == null) {
        throw new RuntimeException("User not found");
        }


        project.setName(form.getName());
        project.setDescription(form.getDescription());
        project.setStartDate(form.getStartDate());
        project.setEndDate(form.getEndDate());
        project.setCreatedBy(userID);
        project.setCreatedAt(form.getCreatedAt());

        Project projectNew = projectRepository.save(project);

        return projectNew;

    }

    @Override
    public Project updateProject(short id, ProjectFormForUpdate formUpdate) {
        Project project = projectRepository.getById(id);

        project.setName(formUpdate.getName());
        project.setDescription(formUpdate.getDescription());
        project.setStartDate(formUpdate.getStartDate());
        project.setEndDate(formUpdate.getEndDate());

        Project project_Update = projectRepository.save(project);
        return project_Update;
    }

    @Override
    public void deleteProject(short id) {
       projectRepository.deleteById(id);
    }

}
