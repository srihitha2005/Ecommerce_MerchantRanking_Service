package com.example.merchant_ranking_service.service;

import com.example.merchant_ranking_service.entity.Seller;
import com.example.merchant_ranking_service.repository.SellerRepository;
import com.example.merchant_ranking_service.util.RankingFormulaUtil;
import lombok.Getter;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Getter
public class MerchantRankingServiceImpl implements MerchantRankingService {

    private final SellerRepository sellerRepository;

    @Override
    @Transactional
    public List<Seller> recalculateMerchantRankings() {
        // 1. Fetch all merchants from Neon
        List<Seller> sellers = sellerRepository.findAll();

        // 2. Apply the ranking logic to each
        for (Seller seller : sellers) {
            long ordersSold = (seller.getTotalOrdersSold() == null) ? 0 : seller.getTotalOrdersSold();

            // Your AI-influenced or logic-based formula
            double calculatedRating = RankingFormulaUtil.calculateMerchantRating(ordersSold);

            seller.setMerchantRating(calculatedRating);
        }

        // 3. Save updates and return the list to the controller
        return sellerRepository.saveAll(sellers);
    }
    @Override
    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }
}