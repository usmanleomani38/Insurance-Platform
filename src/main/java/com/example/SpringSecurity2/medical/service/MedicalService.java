package com.example.SpringSecurity2.medical.service;

import com.example.SpringSecurity2.policy.Model.Policy;
import com.example.SpringSecurity2.user.model.User;
import com.example.SpringSecurity2.medical.dto.MedicalInsuranceResponseDTO;
import com.example.SpringSecurity2.medical.dto.MedicalPolicyRequestDTO;
import com.example.SpringSecurity2.medical.model.Medical;
import com.example.SpringSecurity2.medical.repo.MedicalRepo;
import com.example.SpringSecurity2.policy.repo.PolicyRepo;
import com.example.SpringSecurity2.user.repo.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import static com.example.SpringSecurity2.commonutil.Methods.getCurrentUser;
import static com.example.SpringSecurity2.commonutil.Constants.BODY;
import static com.example.SpringSecurity2.commonutil.Constants.SUBJECT;


@Service
@RequiredArgsConstructor
public class MedicalService {

    private final UserRepo userRepo;
    private final MedicalRepo medicalRepo;
    private final PolicyRepo policyRepo;
    private JavaMailSender mailSender;

    public List<MedicalInsuranceResponseDTO> getCurrentUserMedicalPolicies() {
        User user = getCurrentUser();
        List<MedicalInsuranceResponseDTO> responseList = new ArrayList<>();

        for (Policy policy : user.getPolicies()) {
            Medical medical = policy.getMedical();
            if (medical != null)
                responseList.add(MedicalInsuranceResponseDTO.fromEntities(user, policy, medical));
        }

        return responseList;
    }
    @Transactional
    public MedicalInsuranceResponseDTO createMedicalInsurance(MedicalPolicyRequestDTO request) {
        User existingUser = getCurrentUser();
        Policy savedPolicy = policyRepo.save(request.toPolicyEntity(existingUser));
        Medical savedMedical = medicalRepo.save(request.toMedicalEntity(savedPolicy));

        return MedicalInsuranceResponseDTO.fromEntities(existingUser, savedPolicy, savedMedical);
    }

    public String deleteMedicalPolicyById(Long id) {
        Policy policy = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Policy with id " + id + " not found!"));

        policy.setDeletionRequested(true);
        policyRepo.save(policy);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("Admin@gmail.com");
        message.setTo(getCurrentUser().getEmail());
        message.setSubject(SUBJECT);
        message.setText(BODY);
        message.setSentDate(new Date());
        mailSender.send(message);

        return "Policy deletion request sent for Admin approval.";

    }

    public MedicalInsuranceResponseDTO getMedicalPolicyById(Long id) {

        Policy response = policyRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Medical policy not found with id: " + id
                ));

        Medical medical = response.getMedical();
        User user = response.getUser();
        return MedicalInsuranceResponseDTO.fromEntities(user, response, medical);
    }
}
