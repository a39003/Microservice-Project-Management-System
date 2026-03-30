package com.vti.reponsitory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.vti.entity.Task;

public interface ITaskReponsitory extends JpaRepository<Task, Short>, JpaSpecificationExecutor<Task> {

}
