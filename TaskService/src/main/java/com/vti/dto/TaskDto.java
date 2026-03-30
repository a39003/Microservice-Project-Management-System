package com.vti.dto;


import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.vti.entity.TaskStatus;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@NoArgsConstructor
@Getter
@Setter
@ToString
public class TaskDto {
    private Short taskId;
    private String title;
    private String description;
    private TaskStatus status;
    private ProjectDto project;
    private UserDto userId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dueDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createdAt;
}
