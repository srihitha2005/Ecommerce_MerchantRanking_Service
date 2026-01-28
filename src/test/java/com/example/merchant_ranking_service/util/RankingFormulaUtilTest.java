//package com.example.merchant_ranking_service.util;
//
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class RankingFormulaUtilTest {
//
//    @Test
//    void calculateMerchantRating_zeroOrders() {
//        double rating = RankingFormulaUtil.calculateMerchantRating(0);
//        assertEquals(1.0, rating);
//    }
//
//    @Test
//    void calculateMerchantRating_smallOrders() {
//        double rating = RankingFormulaUtil.calculateMerchantRating(10);
//        assertTrue(rating > 2.0);
//    }
//
//    @Test
//    void calculateMerchantRating_largeOrders() {
//        double rating = RankingFormulaUtil.calculateMerchantRating(1000);
//        assertTrue(rating > 6.0);
//    }
//
//    @Test
//    void calculateMerchantRating_monotonicIncrease() {
//        double low = RankingFormulaUtil.calculateMerchantRating(5);
//        double high = RankingFormulaUtil.calculateMerchantRating(50);
//        assertTrue(high > low);
//    }
//}
