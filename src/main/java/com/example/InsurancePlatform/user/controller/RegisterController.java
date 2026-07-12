package com.example.InsurancePlatform.user.controller;

import com.example.InsurancePlatform.user.dto.UserRegisterationRequest;
import com.example.InsurancePlatform.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

