package com.vti.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vti.entity.RoleName;
import com.vti.entity.User;
import com.vti.exception.ResourceNotFoundException;
import com.vti.form.UserFormForCreating;
import com.vti.form.UserFormForUpdateting;
import com.vti.repository.IUserRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserService implements IUserService {

    @Autowired
    private IUserRepository userRepository;

    @Override
    public List<User> getAllUser() {
        // TODO Auto-generated method stub
        return userRepository.findAll();
    }

    @Override
    public User getAllUserById(Short id) {
        // TODO Auto-generated method stub
         return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
    }

    @Override
    public User createNewUser(UserFormForCreating forCreating) {
        // TODO Auto-generated method stub
        User user = new User();
        user.setEmail(forCreating.getEmail());
        user.setUsername(forCreating.getUsername());
        user.setPassword(forCreating.getPassword());
        user.setRole(RoleName.USER);    
        User user_New = userRepository.save(user);
        return user_New;
    }

    @Override
    public User updateUser(short id, UserFormForUpdateting forUpdateting) {
        User user = userRepository.getById(id);

        user.setUsername(forUpdateting.getUsername());
        user.setEmail(forUpdateting.getEmail());
        user.setRole(forUpdateting.getRole());
        
        User user_update = userRepository.save(user);
        return user_update;
    }

    @Override
    public void deleteUser(short id) {
        userRepository.deleteById(id);
    }

}
