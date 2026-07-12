package com.example.InsurancePlatform.motor.repo;

import com.example.InsurancePlatform.motor.model.Motor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MotorRepo extends JpaRepository<Motor, Long> {
}
