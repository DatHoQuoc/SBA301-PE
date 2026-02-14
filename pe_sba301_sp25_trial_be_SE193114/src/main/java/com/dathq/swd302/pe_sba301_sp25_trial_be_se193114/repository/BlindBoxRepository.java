package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.BlindBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlindBoxRepository extends JpaRepository<BlindBox, Integer>{
    @Query("SELECT b FROM BlindBox b ORDER BY b.blindBoxID DESC")
    List<BlindBox> findAllOrderByIdDesc();
}
