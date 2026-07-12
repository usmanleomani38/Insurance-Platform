package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.policyhistory.model.EndorsementType;
import com.example.InsurancePlatform.policyhistory.model.EndorsementStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EndorsementResponseDTO {

    private Long requestId;
    private Long policyId;
    private EndorsementType type;
    private EndorsementStatus status;
    private LocalDateTime requestedAt;

    // Sabse important: Badlav ki list
    private List<FieldChangeDetail> changes;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FieldChangeDetail {
        private String fieldName;
        private String oldValue;
        private String newValue;
    }
}