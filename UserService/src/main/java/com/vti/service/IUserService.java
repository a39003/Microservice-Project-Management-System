package com.vti.service;

import java.util.List;

import com.vti.entity.User;
import com.vti.form.UserFormForCreating;
import com.vti.form.UserFormForUpdateting;



public interface IUserService {

    List<User> getAllUser();

    User getAllUserById(Short id);

    User createNewUser(UserFormForCreating forCreating);

    User updateUser(short id, UserFormForUpdateting forUpdateting);

    void deleteUser(short id);
}
