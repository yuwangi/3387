package com.lescmp.demo.controller;

import com.lescmp.demo.dto.ApiResponse;
import com.lescmp.demo.dto.LoginRequest;
import com.lescmp.demo.entity.User;
import com.lescmp.demo.repository.UserRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow all origins for simplicity in dev/Docker
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ApiResponse<String> login(@Valid @RequestBody LoginRequest request) {
        log.info("Login attempt for user: {}", request.getUsername());
        
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // In a real app we should use BCrypt, but req says: "username,password匹配" with the DB. 
            // Comparing plain or hashed depending on how it's stored. 
            // We will match passwords exactly out of simplicity as requested.
            if (user.getPassword().equals(request.getPassword())) {
                log.info("User {} login successful.", request.getUsername());
                return ApiResponse.success("登录成功", null);
            }
        }
        
        log.warn("User {} login failed. Invalid credentials.", request.getUsername());
        return ApiResponse.error(401, "用户名或密码错误");
    }
}
