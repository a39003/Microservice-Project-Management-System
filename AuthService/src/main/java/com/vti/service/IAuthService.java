package com.vti.service;

import com.vti.entity.User;
import com.vti.form.AuthRequest;
import com.vti.form.RegisterRequest;

public interface IAuthService  {

    public String login(AuthRequest request);

    public User register(RegisterRequest request);

}
