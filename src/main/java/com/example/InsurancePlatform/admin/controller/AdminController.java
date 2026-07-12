package com.example.InsurancePlatform.admin.controller;

import com.example.InsurancePlatform.exeptionhandler.ApiResponse;
import com.example.InsurancePlatform.admin.service.AdminService;
import com.example.InsurancePlatform.exeptionhandler.Status;
import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.medical.dto.MedicalInsuranceResponseDTO;
import com.example.InsurancePlatform.motor.dto.MotorInsuranceResponseDTO;
import com.example.InsurancePlatform.property.dto.PropertyInsuranceResponseDTO;
import com.example.InsurancePlatform.travel.dto.TravelInsuranceResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/motor-policies")
    public ResponseEntity<ApiResponse<List<MotorInsuranceResponseDTO>>> getAllMotorPolicies() {
        adminService.getAllMotorPoliciesForAllUsers();
        ApiResponse<List<MotorInsuranceResponseDTO>> response = ApiResponse.<List<MotorInsuranceResponseDTO>>builder()
                .message("Policies Fetched Successfully")
                .status(Status.SUCCESS)
                .data(adminService.getAllMotorPoliciesForAllUsers())
                .build();
        return ResponseEntity.ok(response);

    }
    @GetMapping("/travel-policies")
    public ResponseEntity<ApiResponse<List<TravelInsuranceResponseDTO>>> getAllTravelPolicies() {

        ApiResponse<List<TravelInsuranceResponseDTO>> response = ApiResponse.<List<TravelInsuranceResponseDTO>>builder()
                .message("Policies Fetched Successfully")
                .status(Status.SUCCESS)
                .data(adminService.getAllTravelPoliciesForAllUsers())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/medical-policies")
    public ResponseEntity<ApiResponse<List<MedicalInsuranceResponseDTO>>> getAllMedicalPolicies() {

        ApiResponse<List<MedicalInsuranceResponseDTO>> response = ApiResponse.<List<MedicalInsuranceResponseDTO>>builder()
                .message("Policies Fetched Successfully")
                .status(Status.SUCCESS)
                .data(adminService.getAllMedicalPoliciesForAllUsers())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/property-policies")
    public ResponseEntity<ApiResponse<List<PropertyInsuranceResponseDTO>>> getAllPropertyPolicies() {

        ApiResponse<List<PropertyInsuranceResponseDTO>> response = ApiResponse.<List<PropertyInsuranceResponseDTO>>builder()
                .message("Policies Fetched Successfully")
                .status(Status.SUCCESS)
                .data(adminService.getAllPropertyPoliciesForAllUsers())
                .build();
        return ResponseEntity.ok(response);
    }

    // End Points for Policies or approval or Rejection


    @GetMapping("/pending-requests")
    public ResponseEntity<ApiResponse<List<Policy>>> getPendingRequests() {

        ApiResponse<List<Policy>> response = ApiResponse.<List<Policy>>builder()
                .message("Policies Fetched Successfully")
                .status(Status.SUCCESS)
                .data(adminService.getPendingDeletionRequests())
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/approve/{id}")

    public ResponseEntity<ApiResponse<String>> approvePolicyDeletion(@PathVariable Long id) {

         String message = adminService.approveDeletion(id);
         Status status = message != null ? Status.SUCCESS : Status.NO_CONTENT;
         ApiResponse<String> response = ApiResponse.<String>builder()
                 .status(status)
                 .message(message)
                 .data("Policy ID: " + id)
                 .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/reject/{id}")
    public ResponseEntity<ApiResponse<String>> rejectPolicyDeletion(@PathVariable Long id) {

        String message = adminService.rejectDeletion(id);
        Status status = message != null ? Status.SUCCESS : Status.NO_CONTENT;
        ApiResponse<String> response = ApiResponse.<String>builder()
                .status(status)
                .message(message)
                .data("Policy ID: " + id)
                .build();

        return ResponseEntity.ok(response);
    }

}
