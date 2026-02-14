package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.service;

import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.SystemAccount;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository.SystemAccountRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{

    private final SystemAccountRepository systemAccountRepository;

    public UserDetailsServiceImpl(SystemAccountRepository systemAccountRepository) {
        this.systemAccountRepository = systemAccountRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        SystemAccount account = systemAccountRepository.findByEmailAndIsActiveTrue(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return new User(
                account.getEmail(),
                account.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + account.getRole()))
        );
    }
}
