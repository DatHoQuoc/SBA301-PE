package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String email;
    private String username;
    private Integer role;
}
