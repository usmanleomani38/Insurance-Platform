package com.example.SpringSecurity2.motor.repo;

import com.example.SpringSecurity2.motor.model.Motor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MotorRepo extends JpaRepository<Motor, Long> {
}
