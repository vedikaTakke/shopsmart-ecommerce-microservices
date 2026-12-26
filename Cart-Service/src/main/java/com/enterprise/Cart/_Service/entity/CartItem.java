package com.enterprise.Cart._Service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(
        name = "cart_item",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_cart_product",
                        columnNames = {"cart_id","product_id"}

                )
        }
)
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private int quantity;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;



    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;
}
