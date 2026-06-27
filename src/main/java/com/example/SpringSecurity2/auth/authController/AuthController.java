package com.example.SpringSecurity2.auth.authController;

import com.example.SpringSecurity2.auth.authservice.AuthService;
import com.example.SpringSecurity2.auth.jwtResponseDTO.JwtResponse;
import com.example.SpringSecurity2.user.dto.LoginRequest;
import com.example.SpringSecurity2.user.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request, HttpServletResponse response) {
        return authService.validate(request, response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refreshAccessToken(@CookieValue(name = "refreshToken", required = false) String refreshToken) {
        if (refreshToken == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return authService.validateRefreshToken(refreshToken);
    }
}
