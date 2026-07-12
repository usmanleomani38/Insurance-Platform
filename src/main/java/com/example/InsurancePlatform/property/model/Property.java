package com.example.InsurancePlatform.property.model;


import com.example.InsurancePlatform.policy.Model.Policy;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String addressLine1;
    private String city;
    private String country;
    private Integer postalCode;


    @OneToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;
}
