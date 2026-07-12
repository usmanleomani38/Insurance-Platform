package com.example.InsurancePlatform.policy.repo;


import com.example.InsurancePlatform.policy.Model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PolicyRepo extends JpaRepository<Policy, Long> {

    @Query("SELECT p FROM Policy p JOIN FETCH p.user WHERE p.deletionRequested = true")
    //List<Policy> findByDeletionRequestedTrue();
    List<Policy> findPendingPoliciesWithUser();
}
