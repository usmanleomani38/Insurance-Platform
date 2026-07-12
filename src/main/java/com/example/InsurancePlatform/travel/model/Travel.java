package com.example.InsurancePlatform.travel.model;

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
public class Travel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String passportNo;
    private String destinationCountry;
    private String nationality;
    private LocalDate travelDate;

    @OneToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;
}
