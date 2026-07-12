package com.example.InsurancePlatform.policyhistory.repo;

import com.example.InsurancePlatform.policyhistory.model.EndorsementRequest;
import com.example.InsurancePlatform.policyhistory.model.EndorsementStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface EndorsementRequestRepo extends JpaRepository<EndorsementRequest,Long> {
    Collection<Object> findByStatus(EndorsementStatus endorsementStatus);
}
