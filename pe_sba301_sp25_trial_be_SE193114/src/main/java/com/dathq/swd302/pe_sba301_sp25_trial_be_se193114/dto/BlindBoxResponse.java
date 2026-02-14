package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxResponse {
    private Integer blindBoxID;
    private String name;
    private Integer categoryID;
    private String categoryName;
    private String rarity;
    private BigDecimal price;
    private LocalDate releaseDate;
    private Integer stock;
}
