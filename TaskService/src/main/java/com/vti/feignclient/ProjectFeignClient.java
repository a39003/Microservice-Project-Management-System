package com.vti.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vti.dto.ProjectDto;

@FeignClient(name = "ProjectService", path = "/api/v1", configuration = FeignConfig.class)
public interface ProjectFeignClient {

    @GetMapping("/projects/{id}")
    ProjectDto getProjectById(@PathVariable("id") short id);
}
