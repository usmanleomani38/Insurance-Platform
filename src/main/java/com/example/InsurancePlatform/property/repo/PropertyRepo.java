package com.example.InsurancePlatform.property.repo;

import com.example.InsurancePlatform.property.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepo extends JpaRepository<Property, Long> {

}
