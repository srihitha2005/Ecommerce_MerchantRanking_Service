package com.example.merchant_ranking_service.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sellers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Seller {

    @Id
    @Column(name = "user_id")
    private Long id;

    @Column(name = "store_name")
    private String storeName;

    @Column(name = "merchant_rating")
    private Double merchantRating;

    @Column(name = "total_orders_sold")
    private Long totalOrdersSold;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    @JsonIgnore // Prevents the infinite loop: Seller -> User -> Seller
    private User user;
}