package com.example.InsurancePlatform.policy.Model;

import com.example.InsurancePlatform.medical.model.Medical;
import com.example.InsurancePlatform.motor.model.Motor;
import com.example.InsurancePlatform.policyhistory.model.EndorsementRequest;
import com.example.InsurancePlatform.property.model.Property;
import com.example.InsurancePlatform.travel.model.Travel;
import com.example.InsurancePlatform.user.model.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyId;
    private float policyPremium;
    private LocalDate startDate;
    private LocalDate endDate;


    private boolean isDeleted = false;
    private boolean deletionRequested = false;

    @ManyToOne
    @JoinColumn(name = "user_id",
            referencedColumnName = "userId",
            foreignKey = @ForeignKey(name = "user_policies"))
    @JsonIgnore
    private User user;

    @OneToOne(mappedBy = "policy", cascade = CascadeType.ALL)
    @JsonIgnore
    private Motor motor;

    @OneToOne(mappedBy = "policy",cascade = CascadeType.ALL)
    @JsonIgnore
    private Travel travel;

    @OneToOne(mappedBy = "policy",cascade = CascadeType.ALL)
    @JsonIgnore
    private Medical medical;

    @OneToOne(mappedBy = "policy",cascade = CascadeType.ALL)
    @JsonIgnore
    private Property property;

    @OneToMany(mappedBy = "policy")
    private List<EndorsementRequest> endorsementRequests;
}
