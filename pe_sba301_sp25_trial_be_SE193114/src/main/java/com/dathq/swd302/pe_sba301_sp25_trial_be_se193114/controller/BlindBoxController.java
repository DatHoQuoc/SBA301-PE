package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.controller;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.BlindBoxRequest;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.dto.BlindBoxResponse;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.service.BlindBoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/blindboxes")
public class BlindBoxController {

    private final BlindBoxService blindBoxService;

    public BlindBoxController(BlindBoxService service){
        this.blindBoxService = service;
    }
    @GetMapping("/list")
    public ResponseEntity<List<BlindBoxResponse>> getAllBlindBoxes(){
        List<BlindBoxResponse> blindBoxes = blindBoxService.getAllBlindBoxes();
        return ResponseEntity.ok(blindBoxes);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_1')")
    public ResponseEntity<Void> deleteBlindBox(@PathVariable Integer id){
        blindBoxService.deleteBlindBox(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_1')")
    public ResponseEntity<BlindBoxResponse> createBlindBox(@Valid @RequestBody BlindBoxRequest request) {
        BlindBoxResponse response = blindBoxService.createBlindBox(request);
        return ResponseEntity.ok(response);
    }
}
