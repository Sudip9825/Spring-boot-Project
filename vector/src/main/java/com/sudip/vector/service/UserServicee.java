package com.sudip.vector.service;

import com.sudip.vector.dto.RegisterUserRequest;
import com.sudip.vector.entity.User;
import org.springframework.beans.factory.annotation.Autowired;

public interface UserServicee {

    User
    saveUser(RegisterUserRequest registerUserDto);
}
