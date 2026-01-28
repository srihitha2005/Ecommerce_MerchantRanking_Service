//package com.example.merchant_ranking_service.service;
//
//import com.example.merchant_ranking_service.entity.Seller;
//import com.example.merchant_ranking_service.repository.SellerRepository;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentCaptor;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class MerchantRankingServiceImplTest {
//
//    private final SellerRepository sellerRepository = mock(SellerRepository.class);
//    private final MerchantRankingServiceImpl service =
//            new MerchantRankingServiceImpl(sellerRepository);
//
//    @Test
//    void recalculateMerchantRankings_updatesRatings() {
//
//        Seller seller1 = new Seller();
//        seller1.setUserId(1L);
//        seller1.setTotalOrdersSold(0L);
//
//        Seller seller2 = new Seller();
//        seller2.setUserId(2L);
//        seller2.setTotalOrdersSold(100L);
//
//        when(sellerRepository.findAll())
//                .thenReturn(List.of(seller1, seller2));
//
//        service.recalculateMerchantRankings();
//
//        ArgumentCaptor<List<Seller>> captor =
//                ArgumentCaptor.forClass(List.class);
//
//        verify(sellerRepository).saveAll(captor.capture());
//
//        List<Seller> savedSellers = captor.getValue();
//
//        assertEquals(2, savedSellers.size());
//        assertTrue(savedSellers.get(1).getMerchantRating()
//                > savedSellers.get(0).getMerchantRating());
//    }
//
//    @Test
//    void recalculateMerchantRankings_handlesNullOrders() {
//
//        Seller seller = new Seller();
//        seller.setUserId(3L);
//        seller.setTotalOrdersSold(null);
//
//        when(sellerRepository.findAll())
//                .thenReturn(List.of(seller));
//
//        service.recalculateMerchantRankings();
//
//        verify(sellerRepository).saveAll(anyList());
//        assertNotNull(seller.getMerchantRating());
//    }
//}