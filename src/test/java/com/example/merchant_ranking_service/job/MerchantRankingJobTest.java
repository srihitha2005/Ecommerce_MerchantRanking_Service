//package com.example.merchant_ranking_service.job;
//import com.example.merchant_ranking_service.service.MerchantRankingService;
//import org.junit.jupiter.api.Test;
//
//import static org.mockito.Mockito.*;
//
//class MerchantRankingJobTest {
//
//    private final MerchantRankingService rankingService =
//            mock(MerchantRankingService.class);
//
//    private final MerchantRankingJob job =
//            new MerchantRankingJob(rankingService);
//
//    @Test
//    void runMerchantRankingJob_triggersService() {
//
//        job.runMerchantRankingJob();
//
//        verify(rankingService, times(1))
//                .recalculateMerchantRankings();
//    }
//}
