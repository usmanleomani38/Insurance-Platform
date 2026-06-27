package com.example.SpringSecurity2.medical.repo;

import com.example.SpringSecurity2.medical.model.Medical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalRepo extends JpaRepository<Medical, Long> {
}