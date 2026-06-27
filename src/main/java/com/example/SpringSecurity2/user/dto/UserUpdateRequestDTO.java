package com.example.SpringSecurity2.user.dto;

import com.example.SpringSecurity2.user.model.User;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserUpdateRequestDTO {

    private String name;
    private Long contact;
    private String address;
    private Integer age;

    public static User toEntity(UserUpdateRequestDTO requestDTO) {
        return User.builder()
                .name(requestDTO.name)
                .contact(requestDTO.contact)
                .address(requestDTO.address)
                .age(requestDTO.age)
                .build();
    }

}
