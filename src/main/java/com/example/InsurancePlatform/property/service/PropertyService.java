package com.example.InsurancePlatform.property.service;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.property.dto.PropertyInsuranceResponseDTO;
import com.example.InsurancePlatform.property.dto.PropertyPolicyRequestDTO;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.property.model.Property;
import com.example.InsurancePlatform.property.repo.PropertyRepo;
import com.example.InsurancePlatform.policy.repo.PolicyRepo;
import com.example.InsurancePlatform.user.repo.UserRepo;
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
public class PropertyService {

    private final UserRepo userRepo;
    private final PolicyRepo policyRepo;
    private final PropertyRepo propertyRepo;
    private final JavaMailSender mailSender;


    // Property Policies
    public List<PropertyInsuranceResponseDTO> getCurrentUserPropertyPolicies() {

        User user = getCurrentUser();
        List<PropertyInsuranceResponseDTO> responseList = new ArrayList<>();

        for (Policy policy : user.getPolicies()) {
            if (!policy.isDeleted()) {
                Property property = policy.getProperty();
                if (property != null)
                    responseList.add(PropertyInsuranceResponseDTO.fromEntities(user, policy, property));
            }
        }
        return responseList;

    }

    @Transactional
    public PropertyInsuranceResponseDTO createPropertyInsurance(PropertyPolicyRequestDTO request) {
        User existingUser = getCurrentUser();
        Policy savedPolicy = policyRepo.save(request.toPolicyEntity(existingUser));
        Property savedProperty = propertyRepo.save(request.toPropertyEntity(savedPolicy));

       return PropertyInsuranceResponseDTO.fromEntities(existingUser, savedPolicy, savedProperty);

    }

    public String deletePropertyPolicyById(Long id) {

        Policy policy = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Policy with id " + id + " not found!"));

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


    public PropertyInsuranceResponseDTO getPropertyPolicyById(Long id) {

        Policy response = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Property policy not found with id: " + id));

        Property property = response.getProperty();
        User user = response.getUser();
        return PropertyInsuranceResponseDTO.fromEntities(user, response, property);
    }
}
