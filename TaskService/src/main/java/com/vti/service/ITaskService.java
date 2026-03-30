package com.vti.service;

import java.util.List;

import com.vti.entity.Task;
import com.vti.form.TaskFormForCreating;
import com.vti.form.TaskFormForUpdate;

import jakarta.servlet.http.HttpServletRequest;


public interface ITaskService {

    List<Task> getAllTask();

    Task getAllTaskById(Short id);

    Task createTask(TaskFormForCreating form);

    Task updateTask(short id,
            TaskFormForUpdate formUpdate, HttpServletRequest request);

    void deleteTask(short id, HttpServletRequest request);


}
