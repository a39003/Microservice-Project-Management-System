package com.vti.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vti.dto.UserDto;
import com.vti.entity.User;
import com.vti.form.UserFormForCreating;
import com.vti.form.UserFormForUpdateting;
import com.vti.service.IUserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(value = "api/v1/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private IUserService userService;

    @Autowired
	private ModelMapper modelMapper;


    @GetMapping
    public ResponseEntity<?> getAllUser() {
        List<User> ListUser = userService.getAllUser();

        List<UserDto> lisUserDtos = ListUser.stream().map(user -> modelMapper.map(user, UserDto.class)).toList();
        return new ResponseEntity<>(lisUserDtos, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getAllUserById(@PathVariable(name = "id") Short id) {
 
        User user = userService.getAllUserById(id);
        UserDto userDto = modelMapper.map(user, UserDto.class);
        return new ResponseEntity<>(userDto, HttpStatus.OK);

    }

    @PostMapping()
    public ResponseEntity<?> createNewUser(@Valid @RequestBody UserFormForCreating forCreating) {
        User user = userService.createNewUser(forCreating);
        UserDto userDto = modelMapper.map(user, UserDto.class);
        return new ResponseEntity<>(userDto, HttpStatus.OK);

    } 

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateUser(@Valid @RequestBody UserFormForUpdateting forUpdateting,
                                 @PathVariable(name = "id") @NotNull(message = "Id không được để trống") @Positive(message = "Id phải > 0") short id){
        User user = userService.updateUser(id, forUpdateting);      
        UserDto userDto = modelMapper.map(user, UserDto.class);                      
                                    return new ResponseEntity<>(userDto, HttpStatus.OK);

    }



    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteUser( @PathVariable(name = "id") @NotNull(message = "Id không được để trống") @Positive(message = "Id phải > 0") short id){
        userService.deleteUser(id);
        return new ResponseEntity<String>("Delete successfully!", HttpStatus.OK);
    }

}
