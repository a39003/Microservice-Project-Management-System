package com.vti.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vti.authen.JwtUtil;
import com.vti.entity.RoleName;
import com.vti.entity.User;
import com.vti.form.AuthRequest;
import com.vti.form.RegisterRequest;
import com.vti.repository.IUserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AuthService implements IAuthService {

    @Autowired
    private IUserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public String login(AuthRequest request) {
        User user_login = userRepository.findByUsername(request.getUsername());
        if (user_login == null) {
            throw new RuntimeException("User not found");
        }

        if (!passwordEncoder.matches(request.getPassword(), user_login.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        //neeus đăng nhập thành công, tọa token và trả về
        String token = jwtUtil.generateToken(user_login.getUsername());


        return token;

    }


    @Override
    public User register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }


        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(RoleName.USER);

        User userRegister = userRepository.save(user);


        return userRegister;
    }


}
