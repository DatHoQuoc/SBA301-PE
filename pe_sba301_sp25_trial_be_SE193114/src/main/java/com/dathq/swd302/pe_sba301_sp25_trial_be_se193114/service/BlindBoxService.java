package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.service;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.BlindBoxRequest;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.BlindBoxResponse;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.BlindBox;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.mapper.BlindBoxMapper;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository.BlindBoxRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlindBoxService {

    private final BlindBoxRepository blindBoxRepository;
    private final BlindBoxMapper blindBoxMapper;

    public BlindBoxService(BlindBoxRepository blindBoxRepository,BlindBoxMapper blindBoxMapper){
        this.blindBoxRepository = blindBoxRepository;
        this.blindBoxMapper = blindBoxMapper;
    }

    public List<BlindBoxResponse> getAllBlindBoxes(){
        List<BlindBox> blindBoxes = blindBoxRepository.findAllOrderByIdDesc();
        return blindBoxes.stream()
                .map(blindBoxMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteBlindBox(Integer id) {
        blindBoxRepository.deleteById(id);
    }

    @Transactional
    public BlindBoxResponse createBlindBox(BlindBoxRequest request){
        BlindBox blindBox = blindBoxMapper.toEntity(request);
        BlindBox savedBlindBox = blindBoxRepository.save(blindBox);
        return blindBoxMapper.toResponse(savedBlindBox);
    }
}
