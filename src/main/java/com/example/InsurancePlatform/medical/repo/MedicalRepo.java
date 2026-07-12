package com.example.InsurancePlatform.medical.repo;

import com.example.InsurancePlatform.medical.model.Medical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalRepo extends JpaRepository<Medical, Long> {
}