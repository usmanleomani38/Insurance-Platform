package com.example.SpringSecurity2.user.controller;


import com.example.SpringSecurity2.exeptionhandler.ApiResponse;
import com.example.SpringSecurity2.user.model.User;
import com.example.SpringSecurity2.user.dto.PasswordUpdateRequestDTO;
import com.example.SpringSecurity2.user.dto.UserUpdateRequestDTO;
import com.example.SpringSecurity2.user.service.UserService;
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
