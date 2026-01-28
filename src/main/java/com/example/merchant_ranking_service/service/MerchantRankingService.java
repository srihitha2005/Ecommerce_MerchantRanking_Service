package com.example.merchant_ranking_service.service;


import com.example.merchant_ranking_service.entity.Seller;
import java.util.List;

public interface MerchantRankingService {
    List<Seller> recalculateMerchantRankings();
    List<Seller> getAllSellers(); // Added this
}