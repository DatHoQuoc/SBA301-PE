package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.mapper;
import java.time.LocalDate;

import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.BlindBoxRequest;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.BlindBoxResponse;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.BlindBox;
import org.springframework.stereotype.Component;

@Component
public class BlindBoxMapper {
    public BlindBoxResponse toResponse(BlindBox blindBox) {
        BlindBoxResponse response = new BlindBoxResponse();
        response.setBlindBoxID(blindBox.getBlindBoxID());
        response.setName(blindBox.getName());
        response.setCategoryID(blindBox.getCategoryID());
        response.setCategoryName(blindBox.getCategory() != null ? blindBox.getCategory().getCategoryName() : null);
        response.setRarity(blindBox.getRarity());
        response.setPrice(blindBox.getPrice());
        response.setReleaseDate(blindBox.getReleaseDate());
        response.setStock(blindBox.getStock());
        return response;
    }

    public BlindBox toEntity(BlindBoxRequest request) {
        BlindBox blindBox = new BlindBox();
        blindBox.setName(request.getName());
        blindBox.setCategoryID(request.getCategoryID());
        blindBox.setRarity(request.getRarity());
        blindBox.setPrice(request.getPrice());
        blindBox.setReleaseDate(LocalDate.now());
        blindBox.setStock(request.getStock());
        return blindBox;
    }
}
