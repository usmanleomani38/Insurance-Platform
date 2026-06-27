package com.example.SpringSecurity2.property.controller;

import com.example.SpringSecurity2.exeptionhandler.ApiResponse;
import com.example.SpringSecurity2.exeptionhandler.Status;
import com.example.SpringSecurity2.property.dto.PropertyInsuranceResponseDTO;
import com.example.SpringSecurity2.property.dto.PropertyInsuranceResponseDTO;
import com.example.SpringSecurity2.property.dto.PropertyPolicyRequestDTO;
import com.example.SpringSecurity2.property.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/property")
public class PropertyController {

   private final PropertyService propertyService;

    @GetMapping("/policies")
    public ResponseEntity<ApiResponse<List<PropertyInsuranceResponseDTO>>> getCurrentUserPropertyPolicies() {

        ApiResponse<List<PropertyInsuranceResponseDTO>> response = ApiResponse.<List<PropertyInsuranceResponseDTO>>builder()
                .status(Status.SUCCESS)
                .message("Property policies retrieved successfully.")
                .data(propertyService.getCurrentUserPropertyPolicies())
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<PropertyInsuranceResponseDTO>> createPropertyInsurance(
            @RequestBody PropertyPolicyRequestDTO request,
            UriComponentsBuilder uriBuilder) {

        PropertyInsuranceResponseDTO dto = propertyService.createPropertyInsurance(request);
        ApiResponse<PropertyInsuranceResponseDTO> response = ApiResponse.<PropertyInsuranceResponseDTO>builder()
                .status(Status.CREATED)
                .message("Property policy created successfully.")
                .data(dto)
                .build();

        URI uri = uriBuilder
                .path("/property/{id}")
                .buildAndExpand(dto.getPolicyId())
                .toUri();

        return ResponseEntity.created(uri).body(response);

    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<ApiResponse<String>> deletePropertyPolicyById(@PathVariable Long id) {

        String message =  propertyService.deletePropertyPolicyById(id);
        ApiResponse<String> response = ApiResponse.<String>builder()
                .status(Status.PENDING)
                .message(message)
                .build();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/find/{id}")
    ResponseEntity<ApiResponse<PropertyInsuranceResponseDTO>> getPropertyPolicyById(@PathVariable Long id) {

        ApiResponse<PropertyInsuranceResponseDTO> apiResponse =
                ApiResponse.<PropertyInsuranceResponseDTO>builder()
                        .status(Status.SUCCESS)
                        .message("Property policy fetched successfully")
                        .data(propertyService.getPropertyPolicyById(id))
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

}
