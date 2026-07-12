package com.example.InsurancePlatform.travel.repo;

import com.example.InsurancePlatform.travel.model.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TravelRepo extends JpaRepository<Travel, Long> {
}
