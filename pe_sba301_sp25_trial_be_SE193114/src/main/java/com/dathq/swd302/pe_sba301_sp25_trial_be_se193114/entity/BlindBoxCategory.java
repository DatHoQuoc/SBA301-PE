package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "BlindBoxCategories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryID;

    @Column(length = 255)
    private String categoryName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 50)
    private String rarityLevel;

    @Column(length = 100)
    private String priceRange;
}
