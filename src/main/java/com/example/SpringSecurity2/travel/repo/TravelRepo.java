package com.example.SpringSecurity2.travel.repo;

import com.example.SpringSecurity2.travel.model.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TravelRepo extends JpaRepository<Travel, Long> {
}
