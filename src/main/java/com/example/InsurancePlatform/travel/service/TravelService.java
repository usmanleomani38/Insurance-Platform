package com.example.InsurancePlatform.travel.service;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.travel.dto.TravelInsuranceResponseDTO;
import com.example.InsurancePlatform.travel.dto.TravelPolicyRequestDTO;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.policy.repo.PolicyRepo;
import com.example.InsurancePlatform.travel.model.Travel;
import com.example.InsurancePlatform.travel.repo.TravelRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static com.example.InsurancePlatform.commonutil.Methods.getCurrentUser;
import static com.example.InsurancePlatform.commonutil.Constants.BODY;
import static com.example.InsurancePlatform.commonutil.Constants.SUBJECT;

@Service
@RequiredArgsConstructor
public class TravelService {


    private final PolicyRepo policyRepo;
    private final TravelRepo travelRepo;
    private final JavaMailSender mailSender;


    // Travel Policies
    public List<TravelInsuranceResponseDTO> getCurrentUserTravelPolicies() {
        User user = getCurrentUser();
        List<TravelInsuranceResponseDTO> responseList = new ArrayList<>();

        for (Policy policy : user.getPolicies()) {
            if (!policy.isDeleted()) {
                Travel travel = policy.getTravel();
                if (travel != null)
                    responseList.add(TravelInsuranceResponseDTO.fromEntities(user, policy, travel));
            }
        }
        return responseList;
    }

    @Transactional
    public TravelInsuranceResponseDTO createTravelInsurance(TravelPolicyRequestDTO request) {

        User existingUser = getCurrentUser();
        Policy savedPolicy = policyRepo.save(request.toPolicyEntity(existingUser));
        Travel savedTravel = travelRepo.save(request.toEntity(savedPolicy));

       return TravelInsuranceResponseDTO.fromEntities(existingUser, savedPolicy, savedTravel);

    }

    public String deleteTravelPolicyById(Long id) {
        Policy policy = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Policy id " + id + " not found!"));

        policy.setDeletionRequested(true);
        policyRepo.save(policy);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("Admin@gmail.com");
        message.setTo(getCurrentUser().getEmail());
        message.setSubject(SUBJECT);
        message.setText(BODY);
        mailSender.send(message);
        return "Policy deletion request sent for Admin approval.";

    }

    public TravelInsuranceResponseDTO getTravelPolicyById(Long id) {

        Policy policy = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Travel policy not found with id: " + id));

        Travel travel = policy.getTravel();
        User user = policy.getUser();
        return TravelInsuranceResponseDTO.fromEntities(user, policy, travel);

    }

}
