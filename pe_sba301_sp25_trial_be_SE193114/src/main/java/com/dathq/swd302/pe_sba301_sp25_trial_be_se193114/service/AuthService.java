package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.service;

import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.LoginRequest;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.LoginResponse;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.SystemAccount;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository.SystemAccountRepository;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.token.TokenService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final SystemAccountRepository systemAccountRepository;

    public AuthService(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider, SystemAccountRepository accountRepository) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.systemAccountRepository = accountRepository;
    }

    public LoginResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = tokenProvider.generateToken(authentication);

        SystemAccount account = systemAccountRepository.findByEmailAndIsActiveTrue(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new LoginResponse(token, account.getEmail(), account.getUsername(), account.getRole());
    }
}
