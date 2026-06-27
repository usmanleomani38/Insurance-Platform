package com.example.SpringSecurity2.motor.service;

import com.example.SpringSecurity2.policy.Model.Policy;
import com.example.SpringSecurity2.user.model.User;
import com.example.SpringSecurity2.motor.dto.MotorInsuranceResponseDTO;
import com.example.SpringSecurity2.motor.dto.MotorPolicyRequestDTO;
import com.example.SpringSecurity2.motor.model.Motor;
import com.example.SpringSecurity2.motor.repo.MotorRepo;
import com.example.SpringSecurity2.policy.repo.PolicyRepo;
import com.example.SpringSecurity2.user.repo.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static com.example.SpringSecurity2.commonutil.Methods.getCurrentUser;
import static com.example.SpringSecurity2.commonutil.Constants.BODY;
import static com.example.SpringSecurity2.commonutil.Constants.SUBJECT;

@Service
@RequiredArgsConstructor
public class MotorService {

   private final PolicyRepo policyRepo;
   private final UserRepo userRepo;
   private final MotorRepo motorRepo;
   private final JavaMailSender mailSender;


    @Transactional
    public MotorInsuranceResponseDTO createMotorInsurance(MotorPolicyRequestDTO request) {

        User existingUser = getCurrentUser();
        Policy savedPolicy = policyRepo.save(request.toPolicyEntity(existingUser));
        Motor savedMotor = motorRepo.save(request.toMotorEntity(savedPolicy));

        return MotorInsuranceResponseDTO.fromEntities(existingUser, savedPolicy, savedMotor);

    }

    // Motor Policies
    public List<MotorInsuranceResponseDTO> getCurrentUserMotorPolicies() {

        User user = getCurrentUser();
        List<MotorInsuranceResponseDTO> responseList = new ArrayList<>();

        for (Policy policy : user.getPolicies()) {
            if (!policy.isDeleted()) {
                Motor motor = policy.getMotor();
                if (motor != null)
                    responseList.add(MotorInsuranceResponseDTO.fromEntities(user, policy, motor));
            }
        }

        return responseList;
    }

    public String deleteMotorPolicyById(Long id) {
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


    public MotorInsuranceResponseDTO getMotorPolicyById(Long id) {

        Policy response = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Motor policy not found with id: " + id));

        Motor motor = response.getMotor();
        User user = response.getUser();
        return MotorInsuranceResponseDTO.fromEntities(user, response, motor);

    }
}
