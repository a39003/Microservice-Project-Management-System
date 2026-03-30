package com.vti.form;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.vti.entity.TaskStatus;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TaskFormForUpdate {
    private String title;
    private String description;

    private TaskStatus status;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dueDate;
}
