package com.vti.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.vti.entity.Project;

public interface IProjectRepository extends JpaRepository<Project, Short>, JpaSpecificationExecutor<Project> {

}
