package com.example.SpringSecurity2.admin.service;

import com.example.SpringSecurity2.medical.dto.MedicalInsuranceResponseDTO;
import com.example.SpringSecurity2.medical.model.Medical;
import com.example.SpringSecurity2.motor.dto.MotorInsuranceResponseDTO;
import com.example.SpringSecurity2.motor.model.Motor;
import com.example.SpringSecurity2.policy.Model.Policy;
import com.example.SpringSecurity2.policy.repo.PolicyRepo;
import com.example.SpringSecurity2.property.dto.PropertyInsuranceResponseDTO;
import com.example.SpringSecurity2.property.model.Property;
import com.example.SpringSecurity2.travel.dto.TravelInsuranceResponseDTO;
import com.example.SpringSecurity2.travel.model.Travel;
import com.example.SpringSecurity2.user.model.User;
import com.example.SpringSecurity2.user.repo.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

        private final UserRepo userRepo;
        private final PolicyRepo policyRepo;


        public List<MotorInsuranceResponseDTO> getAllMotorPoliciesForAllUsers() {

            List<User> allUsers = userRepo.findAll();
            List<MotorInsuranceResponseDTO> responseList = new ArrayList<>();

            for (User user : allUsers) {
                for (Policy policy : user.getPolicies()) {
                    Motor motor = policy.getMotor();
                    if (motor != null) {
                        responseList.add(MotorInsuranceResponseDTO.fromEntities(user, policy, motor));
                    }
                }
            }
             responseList.sort(Comparator.comparing(MotorInsuranceResponseDTO::getStartDate).reversed());
            return responseList;
        }

        // Get All Travel Policies
        public List<TravelInsuranceResponseDTO> getAllTravelPoliciesForAllUsers() {

            List<User> allUsers = userRepo.findAll();
            List<TravelInsuranceResponseDTO> responseList = new ArrayList<>();

            for (User user : allUsers) {
                for (Policy policy : user.getPolicies()) {
                    Travel travel = policy.getTravel();
                    if (travel != null) {
                        responseList.add(TravelInsuranceResponseDTO.fromEntities(user, policy, travel));
                    }
                }
            }
            responseList.sort(Comparator.comparing(TravelInsuranceResponseDTO::getStartDate).reversed());

            return responseList;
        }

        // Gat All Medical Policies
        public List<MedicalInsuranceResponseDTO> getAllMedicalPoliciesForAllUsers() {

            List<User> allUsers = userRepo.findAll();
            List<MedicalInsuranceResponseDTO> responseList = new ArrayList<>();

            for (User user : allUsers) {
                for (Policy policy : user.getPolicies()) {
                    Medical medical = policy.getMedical();
                    if (medical != null) {
                        responseList.add(MedicalInsuranceResponseDTO.fromEntities(user, policy, medical));
                    }
                }
            }
            responseList.sort(Comparator.comparing(MedicalInsuranceResponseDTO::getStartDate).reversed());
            return responseList;
        }

        // Get All Property policies
        public List<PropertyInsuranceResponseDTO> getAllPropertyPoliciesForAllUsers() {

            List<User> allUsers = userRepo.findAll();
            List<PropertyInsuranceResponseDTO> responseList = new ArrayList<>();

            for (User user : allUsers) {
                for (Policy policy : user.getPolicies()) {
                    Property property = policy.getProperty();
                    if (property != null) {
                        responseList.add(PropertyInsuranceResponseDTO.fromEntities(user, policy, property));
                    }
                }
            }
            responseList.sort(Comparator.comparing(PropertyInsuranceResponseDTO::getStartDate).reversed());
            return responseList;
        }

        // Service Methods for Policy Approval or Rejection

        public List<Policy> getPendingDeletionRequests() {

            List<Policy> pendingPolicies = policyRepo.findPendingPoliciesWithUser();
            List<Policy> response;
            if (!pendingPolicies.isEmpty())
                response =  pendingPolicies;
            else
                return response = List.of();
            return response;
        }


        //  Approval
        @Transactional
        public String approveDeletion(Long policyId) {

            Policy policy = policyRepo.findById(policyId)
                    .orElseThrow(() -> new EntityNotFoundException("Policy not found with ID: " + policyId));

            if (!policy.isDeletionRequested())
                throw new IllegalStateException("Deletion was not requested for policy ID: " + policyId);

            policy.setDeleted(true);
            policy.setDeletionRequested(false);
            policyRepo.save(policy);
            return "Policy Deletion Request Approved!";

        }

        //  Rejection
        @Transactional
        public String rejectDeletion(Long policyId) {

            Policy policy = policyRepo.findById(policyId)
                    .orElseThrow(() -> new EntityNotFoundException("Policy not found with ID: " + policyId));

            if (!policy.isDeletionRequested())
                throw new IllegalStateException("Deletion was not requested for policy ID: " + policyId);

            policy.setDeletionRequested(false);

            policyRepo.save(policy);
            return "Policy deletion request has been rejected.";

        }

    }


