package com.example.SpringSecurity2.exeptionhandler;

import com.example.SpringSecurity2.motor.dto.MotorInsuranceResponseDTO;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private Status status;
    private String message;
    private T data;

    public ApiResponse(Status status, String message) {
        this.status = status;
        this.message = message;
    }

}
