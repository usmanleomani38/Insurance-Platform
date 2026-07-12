package com.example.InsurancePlatform.motor.model;


import com.example.InsurancePlatform.policy.Model.Policy;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Motor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String carModel;
    private String carNumberPlate;
    private String licenceNo;
    private LocalDate licenceExpiryDate;

    @OneToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;

}
