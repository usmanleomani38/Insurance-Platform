package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.user.model.User;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEndorsementRequestDTO {

    private String name;
    @Digits(integer = 10, fraction = 0)
    private Long contact;
    private String address;
    @Min(18)
    private Integer age;

    public void mapToEntity(User user) {
        if (this.name != null) {
            user.setName(this.name);
        }
        if (this.contact != null) {
            user.setContact(this.contact);
        }
        if (this.address != null) {
            user.setAddress(this.address);
        }
        if (this.age != null) {
            user.setAge(this.age);
        }
    }
}