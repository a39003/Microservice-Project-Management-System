package com.vti.form;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TaskFormForCreating {
    private String title;
    private String description;
    private Short projectsID;
    private Short userID;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dueDate;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createdAt;
}
