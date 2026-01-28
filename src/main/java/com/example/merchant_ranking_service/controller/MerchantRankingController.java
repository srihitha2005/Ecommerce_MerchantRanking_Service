package com.example.merchant_ranking_service.controller;

import com.example.merchant_ranking_service.entity.Seller;
import com.example.merchant_ranking_service.service.MerchantRankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rankings")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class MerchantRankingController {

    private final MerchantRankingService rankingService;

    @PostMapping("/recalculate")
    public ResponseEntity<List<Seller>> triggerRecalculation() {
        List<Seller> updatedSellers = rankingService.recalculateMerchantRankings();
        return ResponseEntity.ok(updatedSellers);
    }

    @GetMapping
    public ResponseEntity<List<Seller>> getAllRankings() {
        // Just returns current state without recalculating
        return ResponseEntity.ok(rankingService.getAllSellers());
    }
}