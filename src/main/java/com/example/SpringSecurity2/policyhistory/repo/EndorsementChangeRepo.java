package com.example.SpringSecurity2.policyhistory.repo;

import com.example.SpringSecurity2.policyhistory.model.EndorsementChange;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EndorsementChangeRepo extends JpaRepository<EndorsementChange,Long> {

}
