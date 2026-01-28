package com.example.merchant_ranking_service.job;

import com.example.merchant_ranking_service.service.MerchantRankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MerchantRankingJob {

    private final MerchantRankingService merchantRankingService;

    /**
     * Runs every day at 2 AM
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void runMerchantRankingJob() {
        merchantRankingService.recalculateMerchantRankings();
    }
}