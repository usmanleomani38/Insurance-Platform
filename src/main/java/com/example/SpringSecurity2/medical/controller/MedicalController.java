package com.example.SpringSecurity2.medical.controller;

import com.example.SpringSecurity2.exeptionhandler.ApiResponse;
import com.example.SpringSecurity2.exeptionhandler.Status;
import com.example.SpringSecurity2.medical.dto.MedicalInsuranceResponseDTO;
import com.example.SpringSecurity2.medical.dto.MedicalPolicyRequestDTO;
import com.example.SpringSecurity2.medical.dto.MedicalInsuranceResponseDTO;
import com.example.SpringSecurity2.medical.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/medical")
@RequiredArgsConstructor
public class MedicalController {

   private final MedicalService medicalService;


    @GetMapping("/policies")
    public ResponseEntity<ApiResponse<List<MedicalInsuranceResponseDTO>>> getCurrentUserMedicalPolicies() {


        ApiResponse<List<MedicalInsuranceResponseDTO>>
                response = ApiResponse.<List<MedicalInsuranceResponseDTO>>builder()
                .status(Status.SUCCESS)
                .message("Medical policies retrieved successfully.")
                .data(medicalService.getCurrentUserMedicalPolicies())
                .build();
        return ResponseEntity.ok(response);
    }


    @PostMapping("/create")
    public ResponseEntity<ApiResponse<MedicalInsuranceResponseDTO>> createMedicalInsurance(
            @RequestBody MedicalPolicyRequestDTO request,
            UriComponentsBuilder uriBuilder) {

        MedicalInsuranceResponseDTO dto = medicalService.createMedicalInsurance(request);
        ApiResponse<MedicalInsuranceResponseDTO> response = ApiResponse.<MedicalInsuranceResponseDTO>builder()
                .status(Status.SUCCESS)
                .message("Medical policy created successfully.")
                .data(dto)
                .build();

        URI uri = uriBuilder
                .path("/medical/{id}")
                .buildAndExpand(dto.getPolicyId())
                .toUri();

        return ResponseEntity.created(uri).body(response);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> deleteMedicalPolicyById(@PathVariable Long id) {

        ApiResponse<String> response = ApiResponse.<String>builder()
                        .status(Status.PENDING)
                        .message(medicalService.deleteMedicalPolicyById(id))
                        .data("Policy ID: " + id)
                        .build();
        return ResponseEntity.ok(response);

    }

    @GetMapping("/find/{id}")
    ResponseEntity<ApiResponse<MedicalInsuranceResponseDTO>> getMedicalPolicyById(@PathVariable Long id) {


        ApiResponse<MedicalInsuranceResponseDTO>
                apiResponse = ApiResponse.<MedicalInsuranceResponseDTO>builder()
                .status(Status.SUCCESS)
                .message("Medical policy fetched successfully")
                .data(medicalService.getMedicalPolicyById(id))
                .build();
        return ResponseEntity.ok(apiResponse);

    }
}
