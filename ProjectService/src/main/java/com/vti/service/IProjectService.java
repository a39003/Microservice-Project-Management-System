package com.vti.service;

import java.util.List;


import com.vti.entity.Project;
import com.vti.form.ProjectFormForCreating;
import com.vti.form.ProjectFormForUpdate;


public interface IProjectService {

    List<Project> getAllProject();

    Project getAllProjectById(Short id);

    Project createProject(ProjectFormForCreating form);

    Project updateProject(short id, ProjectFormForUpdate formUpdate);

    void deleteProject(short id);

}
