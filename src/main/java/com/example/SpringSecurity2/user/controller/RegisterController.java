package com.example.SpringSecurity2.user.controller;

import com.example.SpringSecurity2.user.dto.UserRegisterationRequest;
import com.example.SpringSecurity2.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/register")
@RequiredArgsConstructor
public class RegisterController {

        private final UserService userService;

        @PostMapping()
        public ResponseEntity<?> registerUser(@RequestBody UserRegisterationRequest request) {
                return userService.registerNewUser(request);

        }
}

