package com.example.InsurancePlatform.policyhistory.adminController;

import com.example.InsurancePlatform.policyhistory.service.EndorsementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/endorsements")
@RequiredArgsConstructor
public class AdminControllerForDecisionMaking {

    private final EndorsementService endorsementService;


    @GetMapping("/pending")
    public ResponseEntity<?> getPendingEndorsements() {
        return endorsementService.getPendingEndorsements();
    }


    @PutMapping("/{endorsementId}/approve")
    public ResponseEntity<?> approveEndorsement(
            @PathVariable Long endorsementId,
            @RequestParam String adminName) throws Exception {

        return endorsementService.approveEndorsement(endorsementId, adminName);

    }


    @PutMapping("/{endorsementId}/reject")
    public ResponseEntity<?> rejectEndorsement(
            @PathVariable Long endorsementId,
            @RequestParam String adminName,
            @RequestParam String remarks) {

           endorsementService.rejectEndorsement(
                endorsementId, adminName, remarks);
           return null;
    }
}

