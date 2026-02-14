package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 11, message = "Name must be greater than 10 characters")
    private String name;

    @NotNull(message = "CategoryID is required")
    private Integer categoryID;

    @NotBlank(message = "Rarity is required")
    private String rarity;

    @NotNull(message = "Price is required")
    private BigDecimal price;

    @NotNull(message = "Stock is required")
    @Min(value = 1, message = "Stock must be at least 1")
    @Max(value = 100, message = "Stock must be at most 100")
    private Integer stock;
}
