package com.example.SpringSecurity2.property.repo;

import com.example.SpringSecurity2.property.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepo extends JpaRepository<Property, Long> {

}
