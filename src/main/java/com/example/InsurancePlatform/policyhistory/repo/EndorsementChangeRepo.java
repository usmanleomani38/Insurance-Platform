package com.example.InsurancePlatform.policyhistory.repo;

import com.example.InsurancePlatform.policyhistory.model.EndorsementChange;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EndorsementChangeRepo extends JpaRepository<EndorsementChange,Long> {

}
