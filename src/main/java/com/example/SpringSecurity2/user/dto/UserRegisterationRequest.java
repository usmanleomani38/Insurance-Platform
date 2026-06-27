package com.example.SpringSecurity2.user.dto;

import com.example.SpringSecurity2.user.model.Role;
import com.example.SpringSecurity2.user.model.User;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRegisterationRequest {

     private String email;
     private String password;
     private Role role;

     private String name;
     private Long contact;
     private String address;
     private Integer age;


        public User toUserEntity() {
            return User.builder()
                    .name(this.name)
                    .email(this.email)
                    .contact(this.contact)
                    .address(this.address)
                    .age(this.age)
                    .build();
        }
}

