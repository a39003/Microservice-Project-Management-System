package com.vti.feignclient;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vti.dto.UserDto;

@FeignClient(name = "UserService", path = "/api/v1", configuration = FeignConfig.class)
public interface UserFeignClient {

    @GetMapping("/users/{id}")
    UserDto getUserById(@PathVariable("id") short id);
}
