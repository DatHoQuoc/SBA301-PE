package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "BlindBoxes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindBox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer blindBoxID;

    @Column(length = 255)
    private String name;

    @Column(nullable = false)
    private Integer categoryID;

    @Column(length = 50)
    private String rarity;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private LocalDate releaseDate;

    private Integer stock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoryID", insertable = false, updatable = false)
    private BlindBoxCategory category;
}
