package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SystemAccounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SystemAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountID;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false)
    private Integer role;

    @Column(nullable = false)
    private Boolean isActive;
}
