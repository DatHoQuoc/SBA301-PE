package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository;

import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.BlindBoxCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxCategoryRepository extends JpaRepository<BlindBoxCategory, Integer> {

}
