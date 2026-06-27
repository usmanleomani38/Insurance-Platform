package com.example.SpringSecurity2.travel.controller;

import com.example.SpringSecurity2.exeptionhandler.ApiResponse;
import com.example.SpringSecurity2.exeptionhandler.Status;
import com.example.SpringSecurity2.travel.dto.TravelInsuranceResponseDTO;
import com.example.SpringSecurity2.travel.dto.TravelInsuranceResponseDTO;
import com.example.SpringSecurity2.travel.dto.TravelPolicyRequestDTO;
import com.example.SpringSecurity2.travel.service.TravelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/travel")
@RequiredArgsConstructor
public class TravelController {

    private final TravelService travelService;

    @GetMapping("/policies")
    public ResponseEntity<ApiResponse<List<TravelInsuranceResponseDTO>>> getCurrentUserTravelPolicies() {

        ApiResponse<List<TravelInsuranceResponseDTO>> response =
                 ApiResponse.<List<TravelInsuranceResponseDTO>>builder()
                         .status(Status.SUCCESS)
                         .message("Travel policies retrieved successfully.")
                         .data(travelService.getCurrentUserTravelPolicies())
                         .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<TravelInsuranceResponseDTO>> createTravelInsurance(
            @RequestBody TravelPolicyRequestDTO request,
            UriComponentsBuilder uriBuilder) {

        TravelInsuranceResponseDTO dto = travelService.createTravelInsurance(request);
        ApiResponse<TravelInsuranceResponseDTO> response =
                 ApiResponse.<TravelInsuranceResponseDTO>builder()
                         .status(Status.CREATED)
                         .message("Travel policy created successfully.")
                         .data(dto)
                         .build();

        URI uri = uriBuilder
                .path("/travel/{id}")
                .buildAndExpand(dto.getPolicyId())
                .toUri();

        return ResponseEntity.created(uri).body(response);

    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<?> deleteTravelPolicyById(@PathVariable Long id) {

        String message = travelService.deleteTravelPolicyById(id);

        ApiResponse<String> response = ApiResponse.<String>builder()
                .status(Status.NO_CONTENT)
                .message(message)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/find/{id}")
    ResponseEntity<ApiResponse<TravelInsuranceResponseDTO>> getTravelPolicyById(@PathVariable Long id) {

        ApiResponse<TravelInsuranceResponseDTO> apiResponse =
                ApiResponse.<TravelInsuranceResponseDTO>builder()
                        .status(Status.SUCCESS)
                        .message("Travel policy fetched successfully")
                        .data(travelService.getTravelPolicyById(id))
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

}
