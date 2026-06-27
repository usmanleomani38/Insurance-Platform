package com.example.SpringSecurity2.policyhistory.repo;

import com.example.SpringSecurity2.policyhistory.model.EndorsementRequest;
import com.example.SpringSecurity2.policyhistory.model.EndorsementStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface EndorsementRequestRepo extends JpaRepository<EndorsementRequest,Long> {
    Collection<Object> findByStatus(EndorsementStatus endorsementStatus);
}
