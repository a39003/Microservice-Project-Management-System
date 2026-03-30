package com.vti.entity;

import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;

import com.vti.dto.UserDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Table(name = "`Projects`", catalog = "Project_db")
@Data
public class Project {

    @Column(name = "ProjectsID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short projectId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "start_date")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "end_date")
    @Temporal(TemporalType.DATE)
    private Date endDate;

    // @ManyToOne
    // @JoinColumn(name = "created_by")
    @Column(name = "created_by")
    private Short createdBy;

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
    private Date createdAt;


}
