package com.example.InsurancePlatform.auth.authservice;

import com.example.InsurancePlatform.user.model.Role;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.auth.config.JwtConfig;
import com.example.InsurancePlatform.auth.jwtResponseDTO.JwtResponse;
import com.example.InsurancePlatform.user.dto.LoginRequest;
import com.example.InsurancePlatform.auth.jwtservice.JwtService;
import com.example.InsurancePlatform.user.repo.UserRepo;
import com.example.InsurancePlatform.auth.userDetailService.CustomUserDetails;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtConfig jwtConfig;
    private final UserRepo userRepo;
    private final  PasswordEncoder passwordEncoder;


    public ResponseEntity<JwtResponse> validate(LoginRequest request, HttpServletResponse response) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Get User details after successful authentication
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        Role role = user.getRole();

        // 1. Generate Tokens (FIXED TYPO)
        var accessToken = jwtService.generateAccessToken(request.getEmail(), role);
        var refreshToken = jwtService.generateRefreshToken(request.getEmail(), role);

        // 2. Set Refresh Token as HTTP-Only Cookie
        var cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setPath("/api/auth/refresh"); // Use the actual refresh endpoint path

        // 3. Set MaxAge (FIXED CONVERSION: MS to SECONDS)
        // MaxAge must be set in seconds (int)
        cookie.setMaxAge((int) (jwtConfig.getRefreshTokenExpiration() / 1000));

        // cookie.setSecure(true); // Uncomment in production over HTTPS
        response.addCookie(cookie);

        // 4. Return Access Token in the response body
        return ResponseEntity.ok(new JwtResponse(accessToken));
    }

    // Called from the AuthController @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> validateRefreshToken(String refreshToken) {
        if (jwtService.validateToken(refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        else {
            // 1. Extract user details from the valid Refresh Token
            var email = jwtService.getEmailFromToken(refreshToken);
            var role = jwtService.getRoleFromToken(refreshToken); // Must extract role for new token

            // 2. Generate a new Access Token (FIXED SIGNATURE)
            var accessToken = jwtService.generateAccessToken(email, role);

            return ResponseEntity.ok(new JwtResponse(accessToken));
        }
    }
}