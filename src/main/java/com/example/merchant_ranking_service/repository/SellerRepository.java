package com.example.merchant_ranking_service.repository;

import com.example.merchant_ranking_service.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerRepository extends JpaRepository<Seller, Long> {
}
