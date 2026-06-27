package com.example.SpringSecurity2.policyhistory.repo;

import com.example.SpringSecurity2.policyhistory.model.PolicyHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyHistoryRepo extends JpaRepository<PolicyHistory,Integer> {
}
