package com.example.merchant_ranking_service.util;
public class RankingFormulaUtil {

    private RankingFormulaUtil() {
    }

    /**
     * Merchant Ranking Formula (Phase 1)
     *
     * Goals:
     * - Reward sales volume
     * - Prevent extreme jumps
     * - Keep stable rankings
     *
     * Formula:
     * score = log10(totalOrdersSold + 1) * 2.0 + 1.0
     */
    public static double calculateMerchantRating(long totalOrdersSold) {

        final double ORDER_WEIGHT = 2.0;
        final double BASE_REPUTATION = 1.0;

        return (Math.log10(totalOrdersSold + 1) * ORDER_WEIGHT)
                + BASE_REPUTATION;
    }
}