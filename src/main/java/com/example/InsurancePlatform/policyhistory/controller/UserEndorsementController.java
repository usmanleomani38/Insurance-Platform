package com.example.InsurancePlatform.policyhistory.controller;

import com.example.InsurancePlatform.policyhistory.dto.*;
import com.example.InsurancePlatform.policyhistory.service.EndorsementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserEndorsementController {


    private final EndorsementService endorsementService;

    @PatchMapping("/profile/endorsement")
    public ResponseEntity<?> requestUserEndorsement(
            @RequestBody @Valid UserEndorsementRequestDTO dto,
            @RequestParam Long userId) {

        endorsementService.requestUserEndorsement(userId, dto);
        return ResponseEntity.ok("User endorsement submitted");
    }

    @PatchMapping("/policies/{policyId}/endorsement")
    public ResponseEntity<?> requestPolicyEndorsement(
            @PathVariable Long policyId,
            @RequestBody @Valid PolicyEndorsementRequestDTO dto,
            @RequestParam Long userId) {

        return endorsementService.requestPolicyEndorsement(policyId, userId, dto);

    }

    @PostMapping("/{policyId}/motor/endorsement")
    public ResponseEntity<?> requestMotorEndorsement(
            @PathVariable Long policyId,
            @RequestBody @Valid MotorEndorsementRequestDTO dto,
            @RequestParam Long userId) {

        return endorsementService.requestMotorEndorsement(policyId, userId, dto);

    }


    @PatchMapping("/policies/{policyId}/medical/endorsement")
    public ResponseEntity<?> requestMedicalEndorsement(
            @PathVariable Long policyId,
            @RequestBody @Valid MedicalEndorsementRequestDTO dto,
            @RequestParam Long userId) {

        return endorsementService.requestMedicalEndorsement(policyId, userId, dto);

    }


    @PatchMapping("/policies/{policyId}/property/endorsement")
    public ResponseEntity<?> requestPropertyEndorsement(
            @PathVariable Long policyId,
            @RequestBody @Valid PropertyEndorsementRequestDTO dto,
            @RequestParam Long userId) {

        return endorsementService.requestPropertyEndorsement(policyId, userId, dto);

    }

    @PatchMapping("/policies/{policyId}/travel/endorsement")
    public ResponseEntity<?> requestTravelEndorsement(
            @PathVariable Long policyId,
            @RequestBody @Valid TravelEndorsementRequestDTO dto,
            @RequestParam Long userId) {

        return endorsementService.requestTravelEndorsement(policyId, userId, dto);

    }
}
