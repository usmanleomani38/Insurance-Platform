package com.example.InsurancePlatform.policyhistory.repo;

import com.example.InsurancePlatform.policyhistory.model.PolicyHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyHistoryRepo extends JpaRepository<PolicyHistory,Integer> {
}
