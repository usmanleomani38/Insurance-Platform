package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.policy.Model.Policy;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PolicyEndorsementRequestDTO {

    @NotNull
    @Future
    private LocalDate endDate;


    public void mapToEntity(Policy policy) {
        if (this.endDate != null) {
            policy.setEndDate(this.endDate);
        }
    }
}