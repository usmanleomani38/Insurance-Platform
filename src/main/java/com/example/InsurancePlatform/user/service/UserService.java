package com.example.InsurancePlatform.user.service;

import com.example.InsurancePlatform.exeptionhandler.ApiResponse;
import com.example.InsurancePlatform.exeptionhandler.Status;
import com.example.InsurancePlatform.user.dto.PasswordUpdateRequestDTO;
import com.example.InsurancePlatform.user.dto.UserRegisterationRequest;
import com.example.InsurancePlatform.user.dto.UserUpdateRequestDTO;
import com.example.InsurancePlatform.user.dto.UpdatedUserResponseDTO;
import com.example.InsurancePlatform.user.model.Role;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.user.repo.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.example.InsurancePlatform.commonutil.Methods.getCurrentUserEmail;

@Service
@RequiredArgsConstructor
public class UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;

    @Transactional
    public ResponseEntity<ApiResponse<?>>registerNewUser(UserRegisterationRequest request) {

        if (request.getEmail() == null || request.getEmail().trim().isEmpty()
                || request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            ApiResponse<?> response = ApiResponse.builder()
                    .status(Status.ERROR)
                    .message("Email and Password are Required!")
                    .build();

            return ResponseEntity.badRequest().body(response);
        }

        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
           ApiResponse<?> response = ApiResponse.builder()
                   .status(Status.ERROR)
                   .message("Email address is already registered.")
                   .build();

            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        User newUser = request.toUserEntity();
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(hashedPassword);

        if (request.getRole() == null)
            newUser.setRole(Role.USER);
         else
            newUser.setRole(request.getRole());

        newUser.setCreatedAt(LocalDateTime.now());
        userRepo.save(newUser);

        ApiResponse<?> response = ApiResponse.builder()
                .status( Status.SUCCESS)
                .message("User registered successfully! Role: "+newUser.getRole())
                .build();

        return ResponseEntity.ok(response);
    }



    public ResponseEntity<ApiResponse<User>> getMyProfile() {
        String email = getCurrentUserEmail();

        System.out.println("ProfileService DEBUG: Attempting to fetch profile for email: " + email);

        User userProfile = userRepo.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Authenticated user credentials not found for email: " + email));

        ApiResponse<User> response = ApiResponse.<User>builder()
                .status(Status.SUCCESS)
                .message("Profile fetched successfully")
                .data(userProfile)
                .build();
        return ResponseEntity.ok(response);
    }



    public ResponseEntity<ApiResponse<?>> updateMyProfile(UserUpdateRequestDTO updateDTO) {
        User userProfile = userRepo.findByEmail(getCurrentUserEmail())
                .orElseThrow(() -> new EntityNotFoundException("Authenticated user credentials not found"));

        if (userProfile == null) {
            throw new UnsupportedOperationException("Only user profiles can be updated via this endpoint.");
        }

        if (updateDTO.getName() != null && !updateDTO.getName().trim().isEmpty()) {
            userProfile.setName(updateDTO.getName());
        }
        if (updateDTO.getContact() != null) {
            userProfile.setContact(updateDTO.getContact());
        }
        if (updateDTO.getAddress() != null && !updateDTO.getAddress().trim().isEmpty()) {
            userProfile.setAddress(updateDTO.getAddress());
        }
        if (updateDTO.getAge() != null) {
            userProfile.setAge(updateDTO.getAge());
        }
        userProfile.setUpdatedAt(LocalDateTime.now());
        User updatedUser = userRepo.save(userProfile);

        ApiResponse<UpdatedUserResponseDTO> response = ApiResponse.<UpdatedUserResponseDTO>builder()
                .status(Status.SUCCESS)
                .message("Profile updated successfully")
                .data(UpdatedUserResponseDTO.toDto(updatedUser))
                .build();
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ApiResponse<?>> updateMyPassword(PasswordUpdateRequestDTO passwordUpdateDTO) {
        User user = userRepo.findByEmail(getCurrentUserEmail())
                .orElseThrow(() -> new EntityNotFoundException("User not found with this email"));

        ApiResponse<?> response;
        if (passwordEncoder.matches(passwordUpdateDTO.getCurrentPassword(), user.getPassword())) {
            user.setPassword(passwordEncoder.encode(passwordUpdateDTO.getNewPassword()));
            user.setUpdatedAt(LocalDateTime.now());
            userRepo.save(user);
                     response = ApiResponse.builder()
                    .status(Status.SUCCESS)
                    .message("Password updated successfully!")
                    .build();
        }
        else {
            response = ApiResponse.builder()
                    .status(Status.FORBIDDEN)
                    .message("Current password is incorrect!")
                    .build();

        }
        return ResponseEntity.ok(response);
    }
}
