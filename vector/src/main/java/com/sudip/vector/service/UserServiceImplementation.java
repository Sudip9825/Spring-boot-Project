package com.sudip.vector.service;

import com.sudip.vector.dto.RegisterUserRequest;
import com.sudip.vector.entity.User;
import com.sudip.vector.exception.DoublicateException;
import com.sudip.vector.repository.UserRepository;
import jdk.jshell.spi.ExecutionControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service

public class UserServiceImplementation implements UserServicee{
    @Autowired
    private UserRepository userRepository;
    public User saveUser(RegisterUserRequest registerUserDto) {
        User user = new User();

        user.setFirstName(registerUserDto.getFirstName());
        user.setLastName(registerUserDto.getLastName());

        boolean existsByUsername = userRepository.existsByUsername(registerUserDto.getUsername());
        if(existsByUsername){
            throw new DoublicateException("Username already exists");
        }
        user.setUsername(registerUserDto.getUsername());


        boolean existsByEmail = userRepository.existsByEmail(registerUserDto.getEmail());
        if (existsByEmail ) {
            throw new DoublicateException("Email already exists");
        }

        user.setEmail(registerUserDto.getEmail());

        boolean existsByPhone = userRepository.existsByPhone(registerUserDto.getPhone());
        if (existsByPhone ) {
            throw new DoublicateException("Phone already exists");
        }
        user.setPhone(registerUserDto.getPhone());
        user.setPassword(registerUserDto.getPassword());
        return userRepository.save(user);
    }

}
