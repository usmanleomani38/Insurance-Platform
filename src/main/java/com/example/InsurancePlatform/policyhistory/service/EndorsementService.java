package com.example.InsurancePlatform.policyhistory.service;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.policy.repo.PolicyRepo;
import com.example.InsurancePlatform.policyhistory.dto.*;
import com.example.InsurancePlatform.policyhistory.model.*;
import com.example.InsurancePlatform.policyhistory.repo.EndorsementRequestRepo;
import com.example.InsurancePlatform.policyhistory.repo.PolicyHistoryRepo;
import com.example.InsurancePlatform.user.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EndorsementService {

    private final EndorsementRequestRepo requestRepo;
    private final PolicyRepo policyRepo;
    private final PolicyHistoryRepo historyRepo;
    private final ObjectMapper objectMapper;

    @Transactional
    public void createRequest(EndorsementRequestDTO dto, User currentUser) throws Exception {

        EndorsementRequest req = new EndorsementRequest();

        req.setPolicy(policyRepo.findById(dto.getPolicyId())
                .orElseThrow(() -> new RuntimeException("Policy not found")));
        req.setUser(currentUser);
        req.setType(dto.getEndorsementType());
        req.setStatus(EndorsementStatus.PENDING);
        req.setRequestedAt(LocalDateTime.now());
        req.setRequestedBy(currentUser.getName());
        req.setPayload(objectMapper.writeValueAsString(dto));
        requestRepo.save(req);
    }

    @Transactional
    public ResponseEntity<?> approveEndorsement(Long requestId, String adminUsername) throws Exception {
        EndorsementRequest req = requestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        Policy policy = req.getPolicy();

        String oldDataJson = objectMapper.writeValueAsString(policy);

        EndorsementRequestDTO mainDto = objectMapper.readValue(req.getPayload(), EndorsementRequestDTO.class);

        switch (req.getType()) {
            case PERSONAL_INFO_CHANGE -> mainDto.toUserDTO().mapToEntity(policy.getUser());
            case MOTOR_DETAIL_CHANGE -> mainDto.toMotorDTO().mapToEntity(policy.getMotor());
            case MEDICAL_DETAIL_CHANGE -> mainDto.toMedicalDTO().mapToEntity(policy.getMedical());
            case TRAVEL_DETAIL_CHANGE -> mainDto.toTravelDTO().mapToEntity(policy.getTravel());
            case PROPERTY_DETAIL_CHANGE -> mainDto.toPropertyDTO().mapToEntity(policy.getProperty());
            case POLICY_DETAIL_CHANGE -> mainDto.toPolicyDTO().mapToEntity(policy);
        }

        PolicyHistory history = new PolicyHistory();
        history.setPolicy(policy);
        history.setAction("ENDORSEMENT_APPROVED (" + req.getType() + ")");
        history.setOldValue(oldDataJson);
        history.setNewValue(req.getPayload());
        history.setTimestamp(LocalDateTime.now());
        history.setModifiedBy(adminUsername);
        historyRepo.save(history);

        req.setStatus(EndorsementStatus.APPROVED);
        req.setApprovedBy(adminUsername);
        req.setActionedAt(LocalDateTime.now());


        policyRepo.save(policy);
        requestRepo.save(req);
        return null;
    }

    @Transactional
    public void rejectEndorsement(Long requestId, String adminUsername, String remarks) {
        EndorsementRequest req = requestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        req.setStatus(EndorsementStatus.REJECTED);
        req.setApprovedBy(adminUsername);
        req.setAdminRemarks(remarks);
        req.setActionedAt(LocalDateTime.now());
        requestRepo.save(req);
    }

    public ResponseEntity<?> requestMotorEndorsement(Long policyId, Long userId, @Valid MotorEndorsementRequestDTO dto) {
        return null;
    }

    public ResponseEntity<?> requestMedicalEndorsement(Long policyId, Long userId, @Valid MedicalEndorsementRequestDTO dto) {
        return null;
    }

    public ResponseEntity<?> requestPropertyEndorsement(Long policyId, Long userId, @Valid PropertyEndorsementRequestDTO dto) {
        return null;
    }

    public ResponseEntity<?> requestTravelEndorsement(Long policyId, Long userId, @Valid TravelEndorsementRequestDTO dto) {
        return null;
    }

    public ResponseEntity<?> requestPolicyEndorsement(Long policyId, Long userId, @Valid PolicyEndorsementRequestDTO dto) {
        return null;

    }

    public void requestUserEndorsement(Long userId,  UserEndorsementRequestDTO dto) {

    }

    public ResponseEntity<?> getPendingEndorsements() {
        return null;

    }
}