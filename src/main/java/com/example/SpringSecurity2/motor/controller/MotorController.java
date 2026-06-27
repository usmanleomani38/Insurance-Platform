package com.example.SpringSecurity2.motor.controller;

import com.example.SpringSecurity2.exeptionhandler.ApiResponse;
import com.example.SpringSecurity2.exeptionhandler.Status;
import com.example.SpringSecurity2.motor.dto.MotorInsuranceResponseDTO;
import com.example.SpringSecurity2.motor.dto.MotorInsuranceResponseDTO;
import com.example.SpringSecurity2.motor.dto.MotorPolicyRequestDTO;
import com.example.SpringSecurity2.motor.service.MotorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/motor")
@RequiredArgsConstructor
public class MotorController {

 private final MotorService motorService;


    @GetMapping("/policies")
    public ResponseEntity<ApiResponse<List<MotorInsuranceResponseDTO>>> getCurrentUserMotorPolicies() {

        ApiResponse<List<MotorInsuranceResponseDTO>> response =
                ApiResponse.<List<MotorInsuranceResponseDTO>>builder()
                        .status(Status.SUCCESS)
                        .message("Motor policies retrieved successfully.")
                        .data(motorService.getCurrentUserMotorPolicies())
                        .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<MotorInsuranceResponseDTO>> createMotorInsurance(
            @RequestBody MotorPolicyRequestDTO request,
            UriComponentsBuilder uriBuilder) {

        MotorInsuranceResponseDTO dto = motorService.createMotorInsurance(request);
        ApiResponse<MotorInsuranceResponseDTO> response =
                ApiResponse.<MotorInsuranceResponseDTO>builder()
                        .status(Status.SUCCESS)
                        .message("Motor policy created successfully.")
                        .data(dto)
                        .build();

       URI uri = uriBuilder
                .path("/motor/{id}")
                .buildAndExpand(dto.getPolicyId())
                .toUri();

        return ResponseEntity.created(uri).body(response);

    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<ApiResponse<String>> deleteMotorPolicyById(@PathVariable Long id) {

        String message =  motorService.deleteMotorPolicyById(id);
        ApiResponse<String> response = ApiResponse.<String>builder()
                .status(Status.PENDING)
                .message(message)
                .data("Policy ID: " + id)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/find/{id}")
    ResponseEntity<ApiResponse<MotorInsuranceResponseDTO>> getMotorPolicyById(@PathVariable Long id) {

        ApiResponse<MotorInsuranceResponseDTO> apiResponse =
                ApiResponse.<MotorInsuranceResponseDTO>builder()
                        .status(Status.SUCCESS)
                        .message("Motor policy fetched successfully")
                        .data(motorService.getMotorPolicyById(id))
                        .build();

        return ResponseEntity.ok(apiResponse);
    }
}
