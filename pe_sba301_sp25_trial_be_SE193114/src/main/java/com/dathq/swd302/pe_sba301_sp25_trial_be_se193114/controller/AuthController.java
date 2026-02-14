package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.controller;

import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.LoginRequest;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.LoginResponse;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse response = authService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}
