package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.property.model.Property;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PropertyEndorsementRequestDTO {

    private String addressLine1;
    private String city;
    private String country;
    private Integer postalCode;

    public void mapToEntity(Property property) {
        if (this.addressLine1 != null) {
            property.setAddressLine1(this.addressLine1);
        }
        if (this.city != null) {
            property.setCity(this.city);
        }
        if (this.country != null) {
            property.setCountry(this.country);
        }
        if (this.postalCode != null) {
            property.setPostalCode(this.postalCode);
        }
    }
}