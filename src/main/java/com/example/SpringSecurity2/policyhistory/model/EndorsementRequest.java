package com.example.SpringSecurity2.policyhistory.model;

import com.example.SpringSecurity2.policy.Model.Policy;
import com.example.SpringSecurity2.user.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EndorsementRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    private Policy policy;

    @Column(columnDefinition = "TEXT")
    private String payload;

    @Enumerated(EnumType.STRING)
    private EndorsementType type;

    @Enumerated(EnumType.STRING)
    private EndorsementStatus status;

    @NotNull
    private String requestedBy;
    @NotNull
    private String approvedBy;
    private LocalDateTime requestedAt;

    private LocalDateTime actionedAt;

    private String adminRemarks;

    @OneToMany(mappedBy = "endorsementRequest", cascade = CascadeType.ALL)
    private List<EndorsementChange> endorsementChange;
}