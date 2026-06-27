package com.example.SpringSecurity2.policy.Model;

import com.example.SpringSecurity2.medical.model.Medical;
import com.example.SpringSecurity2.motor.model.Motor;
import com.example.SpringSecurity2.policyhistory.model.EndorsementRequest;
import com.example.SpringSecurity2.property.model.Property;
import com.example.SpringSecurity2.travel.model.Travel;
import com.example.SpringSecurity2.user.model.User;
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
