package com.vti.form;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class ProjectFormForCreating {

  
    private String name;
    private String description;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    
    private Short createdBy;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createdAt;
}
