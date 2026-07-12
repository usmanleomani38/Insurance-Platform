package com.example.InsurancePlatform.user.controller;


import com.example.InsurancePlatform.exeptionhandler.ApiResponse;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.user.dto.PasswordUpdateRequestDTO;
import com.example.InsurancePlatform.user.dto.UserUpdateRequestDTO;
import com.example.InsurancePlatform.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ProfileController {


    @Autowired
    private UserService userService;

    @GetMapping("/get-profile")
    public ResponseEntity<ApiResponse<User>> getMyProfile() {
        return userService.getMyProfile();

    }


    @PutMapping("/update-profile")
    public ResponseEntity<ApiResponse<?>> updateMyProfile(@RequestBody UserUpdateRequestDTO updateDTO) {
       return userService.updateMyProfile(updateDTO);

    }

    @PutMapping("/update-password")
    public ResponseEntity<ApiResponse<?>> updateMyPassword(@RequestBody PasswordUpdateRequestDTO passwordUpdateDTO) {
        return userService.updateMyPassword(passwordUpdateDTO);
    }

}
