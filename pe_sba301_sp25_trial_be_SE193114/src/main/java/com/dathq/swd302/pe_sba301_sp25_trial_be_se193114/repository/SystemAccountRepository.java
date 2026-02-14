package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.SystemAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemAccountRepository extends JpaRepository<SystemAccount, Integer>{
    Optional<SystemAccount> findByEmail(String email);
    Optional<SystemAccount> findByEmailAndIsActiveTrue(String email);
}
