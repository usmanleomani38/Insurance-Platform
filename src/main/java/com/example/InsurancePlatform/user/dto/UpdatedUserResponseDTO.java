package com.example.InsurancePlatform.user.dto;

import com.example.InsurancePlatform.user.model.User;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdatedUserResponseDTO {

    private String name;
    private Long contact;
    private String address;
    private Integer age;
    private LocalDateTime UpdatedAt;

    public static UpdatedUserResponseDTO toDto(User user) {

        return UpdatedUserResponseDTO.builder()
                .name(user.getName())
                .address(user.getAddress())
                .contact(user.getContact())
                .age(user.getAge())
                .UpdatedAt(user.getUpdatedAt())
                .build();

    }


}
